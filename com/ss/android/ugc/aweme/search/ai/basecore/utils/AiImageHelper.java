package com.ss.android.ugc.aweme.search.ai.basecore.utils;

import X.C1206180hNt;
import X.C1206200hNv;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ScaleType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class AiImageHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ImageRatioState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImageRatioState[] $VALUES;
        public static final ImageRatioState High;
        public static final ImageRatioState Low;
        public static final ImageRatioState Same;

        public static EnumEntries<ImageRatioState> getEntries() {
            return $ENTRIES;
        }

        public static ImageRatioState[] values() {
            return (ImageRatioState[]) $VALUES.clone();
        }

        static {
            ImageRatioState imageRatioState = new ImageRatioState("Same", 0);
            Same = imageRatioState;
            ImageRatioState imageRatioState2 = new ImageRatioState("High", 1);
            High = imageRatioState2;
            ImageRatioState imageRatioState3 = new ImageRatioState("Low", 2);
            Low = imageRatioState3;
            ImageRatioState[] imageRatioStateArr = {imageRatioState, imageRatioState2, imageRatioState3};
            $VALUES = imageRatioStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imageRatioStateArr);
        }

        public static ImageRatioState valueOf(String str) {
            return (ImageRatioState) Enum.valueOf(ImageRatioState.class, str);
        }

        public ImageRatioState(String str, int i) {
        }
    }

    public static C1206180hNt LIZIZ(SizeF imageSize, SizeF containerSize, ScaleType scaleType) {
        ImageRatioState imageRatioState;
        Size sizeLIZ;
        Intrinsics.checkNotNullParameter(imageSize, "imageSize");
        Intrinsics.checkNotNullParameter(containerSize, "containerSize");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        float height = imageSize.getHeight();
        float width = imageSize.getWidth();
        if (height != 0.0f && width != 0.0f) {
            float height2 = containerSize.getHeight();
            float width2 = containerSize.getWidth();
            if (height2 != 0.0f && width2 != 0.0f) {
                float f = width / height;
                float f2 = width2 / height2;
                if (f > f2) {
                    imageRatioState = ImageRatioState.High;
                } else if (f < f2) {
                    imageRatioState = ImageRatioState.Low;
                } else {
                    imageRatioState = ImageRatioState.Same;
                }
                int i = C1206200hNv.LIZ[scaleType.ordinal()];
                if (i == 1 || i != 2) {
                    sizeLIZ = LIZ(imageRatioState, width2, height2, width, height);
                } else {
                    int i2 = C1206200hNv.LIZIZ[imageRatioState.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            width2 = (height2 / height) * width;
                        }
                    } else {
                        height2 = (width2 / width) * height;
                    }
                    sizeLIZ = new Size(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, width2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, height2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                return new C1206180hNt(imageRatioState, sizeLIZ);
            }
            return null;
        }
        return null;
    }

    public static Size LIZ(ImageRatioState imageRatioState, float f, float f2, float f3, float f4) {
        if (C1206200hNv.LIZIZ[imageRatioState.ordinal()] != 1) {
            f2 = f4 * (f / f3);
        } else {
            f = f3 * (f2 / f4);
        }
        return new Size(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
