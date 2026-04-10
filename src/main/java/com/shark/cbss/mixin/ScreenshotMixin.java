package com.shark.cbss.mixin;

import com.shark.cbss.ClipboardUtil;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Screenshot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;

@Environment(EnvType.CLIENT)
@Mixin(value = Screenshot.class)
public abstract class ScreenshotMixin {

    @Redirect(method = "take", at = @At(value = "INVOKE", target = "Ljavax/imageio/ImageIO;write(Ljava/awt/image/RenderedImage;Ljava/lang/String;Ljava/io/File;)Z"))
    private static boolean onImageIOWrite(RenderedImage im, String formatName, File output) throws IOException {
        ClipboardUtil.copyImageToClipboard((BufferedImage) im);
        return ImageIO.write(im, formatName, output);
    }
}
