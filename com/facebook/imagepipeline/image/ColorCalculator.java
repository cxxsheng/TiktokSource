package com.facebook.imagepipeline.image;

import X.C1664940tJp;
import X.C1678730tg4;
import android.graphics.Bitmap;
import androidx.palette.graphics.Palette;
import androidx.palette.graphics.Target;
import com.facebook.common.logging.FLog;
import java.util.ArrayList;

/* loaded from: classes28.dex */
public final class ColorCalculator {

    public enum PhotoBgColorStyle {
        DEFAULT,
        MUTED,
        VIBRANT,
        DARK_MUTED,
        DARK_VIBRANT,
        LIGHT_MUTED,
        LIGHT_VIBRANT
    }

    public static Integer LIZ(Palette.Builder builder, PhotoBgColorStyle photoBgColorStyle) {
        Palette.Swatch mutedSwatch;
        Integer numValueOf;
        if (photoBgColorStyle != null) {
            switch (C1678730tg4.LIZ[photoBgColorStyle.ordinal()]) {
                case 1:
                    builder.LIZ(Target.LJIIIIZZ);
                    mutedSwatch = builder.generate().getMutedSwatch();
                    break;
                case 2:
                    builder.LIZ(Target.LJFF);
                    mutedSwatch = builder.generate().getVibrantSwatch();
                    break;
                case 3:
                    builder.LIZ(Target.LJIIIZ);
                    mutedSwatch = builder.generate().getDarkMutedSwatch();
                    break;
                case 4:
                    builder.LIZ(Target.LJI);
                    mutedSwatch = builder.generate().getDarkVibrantSwatch();
                    break;
                case 5:
                    builder.LIZ(Target.LJII);
                    mutedSwatch = builder.generate().getLightMutedSwatch();
                    break;
                case 6:
                    builder.LIZ(Target.LJ);
                    mutedSwatch = builder.generate().getLightVibrantSwatch();
                    break;
            }
            if (mutedSwatch != null && (numValueOf = Integer.valueOf(mutedSwatch.getRgb())) != null) {
                return numValueOf;
            }
        }
        FLog.d("ColorCalculator", "使用dominantSwatch算色/非常规算法算色失败");
        return Integer.valueOf(builder.generate().getDominantSwatch().getRgb());
    }

    public static C1664940tJp getColorByAlgorithm(Bitmap bitmap, int i, int i2, PhotoBgColorStyle photoBgColorStyle) {
        if (bitmap != null && !bitmap.isRecycled() && i > 0) {
            try {
                int iMin = Math.min(i, bitmap.getHeight());
                Palette.Builder builderFrom = Palette.from(bitmap);
                builderFrom.LIZIZ();
                ((ArrayList) builderFrom.LJFF).clear();
                builderFrom.LIZLLL(0, bitmap.getWidth(), iMin);
                if (i2 > 0) {
                    builderFrom.LIZLLL = i2 * i2;
                    builderFrom.LJ = -1;
                }
                int iIntValue = LIZ(builderFrom, photoBgColorStyle).intValue();
                if (iMin == bitmap.getHeight()) {
                    return new C1664940tJp(iIntValue, iIntValue);
                }
                int height = bitmap.getHeight();
                builderFrom.LIZLLL(height - iMin, bitmap.getWidth(), height);
                return new C1664940tJp(iIntValue, LIZ(builderFrom, photoBgColorStyle).intValue());
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
