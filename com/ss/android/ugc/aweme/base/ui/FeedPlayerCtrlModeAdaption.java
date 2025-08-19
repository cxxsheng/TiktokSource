package com.ss.android.ugc.aweme.base.ui;

import X.C773910UHi;
import X.C901003Xh;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedPlayerCtrlModeAdaption {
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

    @JvmStatic
    public static final ColorStyle LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (TiktokSkinHelper.isNightMode()) {
            return ColorStyle.DARK;
        }
        return ColorStyle.LIGHT;
    }

    public static void LIZIZ(FeedAnchorLayout tagLayout) {
        Intrinsics.checkNotNullParameter(tagLayout, "tagLayout");
        Activity activity = tagLayout.f;
        if (activity != null && (activity instanceof FragmentActivity)) {
            LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagLayout, R.id.t5__res_0x7f0a8427), activity, LIZ((FragmentActivity) activity));
        }
    }

    public static void LIZJ(View view, Context context, ColorStyle colorStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        int i = C773910UHi.LIZ[colorStyle.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (view != null) {
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
                }
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
                if (view != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(C901003Xh.LIZ(4.0f));
                    gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    view.setBackground(gradientDrawable);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
        if (view == null) {
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(C901003Xh.LIZ(4.0f));
        gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        view.setBackground(gradientDrawable2);
    }
}
