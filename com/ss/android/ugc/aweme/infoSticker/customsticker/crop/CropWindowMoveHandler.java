package com.ss.android.ugc.aweme.infoSticker.customsticker.crop;

import X.C2183411AQm;
import X.C2183421AQn;
import android.graphics.PointF;
import android.graphics.RectF;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class CropWindowMoveHandler {
    public final Type LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final PointF LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type BOTTOM;
        public static final Type BOTTOM_LEFT;
        public static final Type BOTTOM_RIGHT;
        public static final Type IMAGE;
        public static final Type LEFT;
        public static final Type RIGHT;
        public static final Type TOP;
        public static final Type TOP_LEFT;
        public static final Type TOP_RIGHT;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("TOP_LEFT", 0);
            TOP_LEFT = type;
            Type type2 = new Type("TOP_RIGHT", 1);
            TOP_RIGHT = type2;
            Type type3 = new Type("BOTTOM_LEFT", 2);
            BOTTOM_LEFT = type3;
            Type type4 = new Type("BOTTOM_RIGHT", 3);
            BOTTOM_RIGHT = type4;
            Type type5 = new Type("LEFT", 4);
            LEFT = type5;
            Type type6 = new Type("TOP", 5);
            TOP = type6;
            Type type7 = new Type("RIGHT", 6);
            RIGHT = type7;
            Type type8 = new Type("BOTTOM", 7);
            BOTTOM = type8;
            Type type9 = new Type("IMAGE", 8);
            IMAGE = type9;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public final void LIZIZ(float f, float f2, RectF rectF, RectF rectF2) {
        if (f < 0.0f) {
            f /= 1.05f;
            this.LJFF.x -= f / 1.1f;
        }
        if (f < 16.0f) {
            f = 16.0f;
        }
        float f3 = rectF2.left;
        if (f < f3) {
            this.LJFF.x -= (f - f3) / 2.0f;
        }
        if (f - f3 < f2) {
            f = f3;
        }
        float f4 = rectF.right;
        float f5 = f4 - f;
        float f6 = this.LIZIZ;
        if (f5 < f6) {
            f = f4 - f6;
        }
        float f7 = f4 - f;
        float f8 = this.LIZLLL;
        if (f7 > f8) {
            f = f4 - f8;
        }
        if (f - f3 >= f2) {
            f3 = f;
        }
        rectF.left = f3;
    }

    public final void LIZLLL(float f, float f2, RectF rectF, RectF rectF2) {
        if (f < 0.0f) {
            f /= 1.05f;
            this.LJFF.y -= f / 1.1f;
        }
        if (f < 16.0f) {
            f = 16.0f;
        }
        float f3 = rectF2.top;
        if (f < f3) {
            this.LJFF.y -= (f - f3) / 2.0f;
        }
        if (f - f3 < f2) {
            f = f3;
        }
        float f4 = rectF.bottom;
        float f5 = f4 - f;
        float f6 = this.LIZJ;
        if (f5 < f6) {
            f = f4 - f6;
        }
        float f7 = f4 - f;
        float f8 = this.LJ;
        if (f7 > f8) {
            f = f4 - f8;
        }
        if (f - f3 >= f2) {
            f3 = f;
        }
        rectF.top = f3;
    }

    public CropWindowMoveHandler(Type type, C2183411AQm cropWindowHandler, float f, float f2) {
        float fCenterY;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cropWindowHandler, "cropWindowHandler");
        this.LIZ = type;
        this.LIZIZ = RangesKt___RangesKt.coerceAtLeast(cropWindowHandler.LIZLLL, cropWindowHandler.LJII / cropWindowHandler.LJIIJJI);
        this.LIZJ = RangesKt___RangesKt.coerceAtLeast(cropWindowHandler.LJ, cropWindowHandler.LJIIIIZZ / cropWindowHandler.LJIIL);
        this.LIZLLL = RangesKt___RangesKt.coerceAtMost(cropWindowHandler.LJFF, cropWindowHandler.LJIIIZ / cropWindowHandler.LJIIJJI);
        this.LJ = RangesKt___RangesKt.coerceAtMost(cropWindowHandler.LJI, cropWindowHandler.LJIIJ / cropWindowHandler.LJIIL);
        float fCenterX = 0.0f;
        PointF pointF = new PointF(0.0f, 0.0f);
        this.LJFF = pointF;
        RectF rectFLIZ = cropWindowHandler.LIZ();
        switch (C2183421AQn.LIZ[type.ordinal()]) {
            case 1:
                fCenterX = rectFLIZ.left - f;
                fCenterY = rectFLIZ.top;
                f4 = fCenterX;
                fCenterX = fCenterY - f2;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 2:
                fCenterX = rectFLIZ.right - f;
                fCenterY = rectFLIZ.top;
                f4 = fCenterX;
                fCenterX = fCenterY - f2;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 3:
                fCenterX = rectFLIZ.left - f;
                fCenterY = rectFLIZ.bottom;
                f4 = fCenterX;
                fCenterX = fCenterY - f2;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 4:
                fCenterX = rectFLIZ.right - f;
                fCenterY = rectFLIZ.bottom;
                f4 = fCenterX;
                fCenterX = fCenterY - f2;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 5:
                f3 = rectFLIZ.left;
                f4 = f3 - f;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 6:
                fCenterY = rectFLIZ.top;
                f4 = fCenterX;
                fCenterX = fCenterY - f2;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 7:
                f3 = rectFLIZ.right;
                f4 = f3 - f;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 8:
                fCenterY = rectFLIZ.bottom;
                f4 = fCenterX;
                fCenterX = fCenterY - f2;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            case 9:
                fCenterX = rectFLIZ.centerX() - f;
                fCenterY = rectFLIZ.centerY();
                f4 = fCenterX;
                fCenterX = fCenterY - f2;
                pointF.x = f4;
                pointF.y = fCenterX;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void LIZ(float f, float f2, int i, RectF rectF, RectF rectF2) {
        float f3 = i;
        if (f > f3) {
            f = ((f - f3) / 1.05f) + f3;
            this.LJFF.y -= (f - f3) / 1.1f;
        }
        float f4 = f3 - 16.0f;
        if (f > f4) {
            f = f4;
        }
        float f5 = rectF2.bottom;
        if (f > f5) {
            this.LJFF.y -= (f - f5) / 2.0f;
        }
        if (f5 - f < f2) {
            f = f5;
        }
        float f6 = rectF.top;
        float f7 = f - f6;
        float f8 = this.LIZJ;
        if (f7 < f8) {
            f = f6 + f8;
        }
        float f9 = f - f6;
        float f10 = this.LJ;
        if (f9 > f10) {
            f = f6 + f10;
        }
        if (f5 - f >= f2) {
            f5 = f;
        }
        rectF.bottom = f5;
    }

    public final void LIZJ(float f, float f2, int i, RectF rectF, RectF rectF2) {
        float f3 = i;
        if (f > f3) {
            f = ((f - f3) / 1.05f) + f3;
            this.LJFF.x -= (f - f3) / 1.1f;
        }
        float f4 = f3 - 16.0f;
        if (f > f4) {
            f = f4;
        }
        float f5 = rectF2.right;
        if (f > f5) {
            this.LJFF.x -= (f - f5) / 2.0f;
        }
        if (f5 - f < f2) {
            f = f5;
        }
        float f6 = rectF.left;
        float f7 = f - f6;
        float f8 = this.LIZIZ;
        if (f7 < f8) {
            f = f6 + f8;
        }
        float f9 = f - f6;
        float f10 = this.LIZLLL;
        if (f9 > f10) {
            f = f6 + f10;
        }
        if (f5 - f >= f2) {
            f5 = f;
        }
        rectF.right = f5;
    }
}
