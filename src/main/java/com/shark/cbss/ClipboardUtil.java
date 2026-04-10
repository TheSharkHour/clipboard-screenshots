package com.shark.cbss;

import org.jetbrains.annotations.NotNull;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ClipboardUtil {
    public static void copyImageToClipboard(BufferedImage image) {
        try {
            Process p = new ProcessBuilder("xclip", "-selection", "clipboard", "-t", "image/png").start();

            ImageIO.write(image, "png", p.getOutputStream());
            p.getOutputStream().close();
            p.waitFor();

        } catch (IOException | InterruptedException e) {
            ClipboardScreenshot.LOGGER.error("Failed to copy screenshot to clipboard!", e);
        }
    }

    private record TransferableImage(BufferedImage image) implements Transferable {
        @Override
            public DataFlavor[] getTransferDataFlavors() {
                return new DataFlavor[]{DataFlavor.imageFlavor};
            }

            @Override
            public boolean isDataFlavorSupported(DataFlavor dataFlavor) {
                return DataFlavor.imageFlavor.equals(dataFlavor);
            }

            @Override
            public @NotNull Object getTransferData(DataFlavor dataFlavor) throws UnsupportedFlavorException {
                if (!isDataFlavorSupported(dataFlavor)) throw new UnsupportedFlavorException(dataFlavor);
                return image;
            }
        }
}
