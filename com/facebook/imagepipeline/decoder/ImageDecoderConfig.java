package com.facebook.imagepipeline.decoder;

import X.InterfaceC1886110z4Y;
import com.facebook.imageformat.ImageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class ImageDecoderConfig {
    public final Map<ImageFormat, InterfaceC1886110z4Y> mCustomImageDecoders;
    public final List<ImageFormat.FormatChecker> mCustomImageFormats;

    public Map<ImageFormat, InterfaceC1886110z4Y> getCustomImageDecoders() {
        return this.mCustomImageDecoders;
    }

    public List<ImageFormat.FormatChecker> getCustomImageFormats() {
        return this.mCustomImageFormats;
    }

    public static class Builder {
        public Map<ImageFormat, InterfaceC1886110z4Y> mCustomImageDecoders;
        public List<ImageFormat.FormatChecker> mCustomImageFormats;

        public ImageDecoderConfig build() {
            return new ImageDecoderConfig(this);
        }

        public Builder overrideDecoder(ImageFormat imageFormat, InterfaceC1886110z4Y interfaceC1886110z4Y) {
            if (this.mCustomImageDecoders == null) {
                this.mCustomImageDecoders = new HashMap();
            }
            this.mCustomImageDecoders.put(imageFormat, interfaceC1886110z4Y);
            return this;
        }

        public Builder addDecodingCapability(ImageFormat imageFormat, ImageFormat.FormatChecker formatChecker, InterfaceC1886110z4Y interfaceC1886110z4Y) {
            if (this.mCustomImageFormats == null) {
                this.mCustomImageFormats = new ArrayList();
            }
            this.mCustomImageFormats.add(formatChecker);
            overrideDecoder(imageFormat, interfaceC1886110z4Y);
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public ImageDecoderConfig(Builder builder) {
        this.mCustomImageDecoders = builder.mCustomImageDecoders;
        this.mCustomImageFormats = builder.mCustomImageFormats;
    }
}
