package io.noties.markwon;

import X.C1GA6;
import X.C1GA7;
import X.InterfaceC2298131Eqe;
import X.InterfaceC2299411Esi;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.AsyncDrawableLoader;
import io.noties.markwon.image.ImageSizeResolver;

/* loaded from: classes46.dex */
public class MarkwonConfiguration {
    public final AsyncDrawableLoader LIZ;
    public final InterfaceC2299411Esi LIZIZ;
    public final InterfaceC2298131Eqe LIZJ;
    public final C1GA6 LIZLLL;
    public final ImageSizeResolver LJ;
    public final MarkwonSpansFactory LJFF;
    public final MarkwonTheme theme;

    public MarkwonTheme theme() {
        return this.theme;
    }

    public static class Builder {
        public MarkwonTheme LIZ;
        public AsyncDrawableLoader LIZIZ;
        public InterfaceC2299411Esi LIZJ;
        public InterfaceC2298131Eqe LIZLLL;
        public C1GA7 LJ;
        public MarkwonSpansFactory LJFF;
        public ImageSizeResolver imageSizeResolver;

        public Builder asyncDrawableLoader(AsyncDrawableLoader asyncDrawableLoader) {
            this.LIZIZ = asyncDrawableLoader;
            return this;
        }

        public Builder imageSizeResolver(ImageSizeResolver imageSizeResolver) {
            this.imageSizeResolver = imageSizeResolver;
            return this;
        }
    }

    public MarkwonConfiguration(Builder builder) {
        this.theme = builder.LIZ;
        this.LIZ = builder.LIZIZ;
        this.LIZIZ = builder.LIZJ;
        this.LIZJ = builder.LIZLLL;
        this.LIZLLL = builder.LJ;
        this.LJ = builder.imageSizeResolver;
        this.LJFF = builder.LJFF;
    }
}
