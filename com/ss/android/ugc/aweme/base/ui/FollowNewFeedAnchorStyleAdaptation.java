package com.ss.android.ugc.aweme.base.ui;

import X.C773920UHj;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FollowNewFeedAnchorStyleAdaptation {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ColorStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ColorStyle[] $VALUES;
        public static final ColorStyle DARK;
        public static final ColorStyle LIGHT;

        public static EnumEntries<ColorStyle> getEntries() {
            return $ENTRIES;
        }

        public static ColorStyle[] values() {
            return (ColorStyle[]) $VALUES.clone();
        }

        static {
            ColorStyle colorStyle = new ColorStyle("DARK", 0);
            DARK = colorStyle;
            ColorStyle colorStyle2 = new ColorStyle("LIGHT", 1);
            LIGHT = colorStyle2;
            ColorStyle[] colorStyleArr = {colorStyle, colorStyle2};
            $VALUES = colorStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(colorStyleArr);
        }

        public static ColorStyle valueOf(String str) {
            return (ColorStyle) Enum.valueOf(ColorStyle.class, str);
        }

        public ColorStyle(String str, int i) {
        }
    }

    public static float LIZ(float f) {
        return f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static void LIZIZ(ImageView imageView, String darkColorRes, String lightColorRes) {
        Intrinsics.checkNotNullParameter(darkColorRes, "darkColorRes");
        Intrinsics.checkNotNullParameter(lightColorRes, "lightColorRes");
        int i = C773920UHj.LIZ[ColorStyle.DARK.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (imageView != null) {
                    imageView.setImageDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightColorRes)));
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(darkColorRes)));
    }

    public static void LIZJ(TextView textView, Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i3 = C773920UHj.LIZ[ColorStyle.DARK.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (textView == null) {
            return;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
    }
}
