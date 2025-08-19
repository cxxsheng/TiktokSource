package com.bytedance.live.richcontent.model.style;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ImageStyle {
    public final AdjustType LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final PlaceHolderType LJI;
    public final PlaceHolderType LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final AlignmentType LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final boolean LJIILLIIL;
    public final int LJIIZILJ;
    public final float LJIJ;
    public final int LJIJI;
    public final int LJIJJ;

    public enum AdjustType {
        ORIGIN,
        EXACTLY,
        SCALE,
        ADJUST_WIDTH,
        ADJUST_HEIGHT
    }

    public enum PlaceHolderType {
        EMPTY,
        TEXT,
        FIX_SIZE
    }

    public enum AlignmentType {
        CENTER_ALIGN_TO_LINE_CENTER(1),
        CENTER_ALIGN_TO_TEXT_CENTER(2),
        BOTTOM_ALIGN_TO_BASELINE(3),
        BOTTOM_ALIGN_TO_DESCENT(4),
        TOP_ALIGN_TO_ASCENT(6),
        TOP_ALIGN_TO_TOP(5);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        AlignmentType(int i) {
            this.value = i;
        }
    }

    public ImageStyle(AdjustType adjustType, int i, int i2, float f, int i3, int i4, PlaceHolderType placeHolderType, PlaceHolderType placeHolderType2, String str, int i5, int i6, AlignmentType alignmentType, int i7, int i8, int i9, int i10) {
        AdjustType adjustType2 = adjustType;
        int i11 = i2;
        int i12 = i;
        int i13 = i3;
        float f2 = f;
        PlaceHolderType placeHolderTypeWhenLoad = placeHolderType;
        int i14 = i4;
        String placeHolderText = str;
        PlaceHolderType placeHolderTypeWhenFailed = placeHolderType2;
        int i15 = i6;
        int i16 = i5;
        int i17 = i7;
        AlignmentType alignmentType2 = alignmentType;
        int i18 = i9;
        int i19 = i8;
        adjustType2 = (i10 & 1) != 0 ? AdjustType.ORIGIN : adjustType2;
        i12 = (i10 & 2) != 0 ? 0 : i12;
        i11 = (i10 & 4) != 0 ? 0 : i11;
        f2 = (i10 & 8) != 0 ? 0.0f : f2;
        i13 = (i10 & 16) != 0 ? 0 : i13;
        i14 = (i10 & 32) != 0 ? 0 : i14;
        placeHolderTypeWhenLoad = (i10 & 64) != 0 ? PlaceHolderType.EMPTY : placeHolderTypeWhenLoad;
        placeHolderTypeWhenFailed = (i10 & 128) != 0 ? PlaceHolderType.EMPTY : placeHolderTypeWhenFailed;
        placeHolderText = (i10 & 256) != 0 ? "" : placeHolderText;
        i16 = (i10 & 512) != 0 ? 0 : i16;
        i15 = (i10 & 1024) != 0 ? 0 : i15;
        alignmentType2 = (i10 & 2048) != 0 ? AlignmentType.CENTER_ALIGN_TO_LINE_CENTER : alignmentType2;
        i17 = (i10 & 4096) != 0 ? 0 : i17;
        i19 = (i10 & 16384) != 0 ? 0 : i19;
        i18 = (i10 & 1048576) != 0 ? 255 : i18;
        Intrinsics.checkNotNullParameter(adjustType2, "adjustType");
        Intrinsics.checkNotNullParameter(placeHolderTypeWhenLoad, "placeHolderTypeWhenLoad");
        Intrinsics.checkNotNullParameter(placeHolderTypeWhenFailed, "placeHolderTypeWhenFailed");
        Intrinsics.checkNotNullParameter(placeHolderText, "placeHolderText");
        Intrinsics.checkNotNullParameter(alignmentType2, "alignmentType");
        this.LIZ = adjustType2;
        this.LIZIZ = i12;
        this.LIZJ = i11;
        this.LIZLLL = f2;
        this.LJ = i13;
        this.LJFF = i14;
        this.LJI = placeHolderTypeWhenLoad;
        this.LJII = placeHolderTypeWhenFailed;
        this.LJIIIIZZ = placeHolderText;
        this.LJIIIZ = i16;
        this.LJIIJ = i15;
        this.LJIIJJI = alignmentType2;
        this.LJIIL = i17;
        this.LJIILIIL = 0;
        this.LJIILJJIL = i19;
        this.LJIILL = 0;
        this.LJIILLIIL = false;
        this.LJIIZILJ = 0;
        this.LJIJ = 0.0f;
        this.LJIJI = 0;
        this.LJIJJ = i18;
    }
}
