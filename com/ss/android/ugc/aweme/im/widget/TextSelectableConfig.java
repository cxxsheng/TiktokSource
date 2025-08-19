package com.ss.android.ugc.aweme.im.widget;

import android.content.Context;
import android.graphics.Color;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TextSelectableConfig {
    static {
        new TextSelectableConfig();
    }

    @JvmStatic
    public static final int getCursorHandleSize() {
        return UnitUtils.dp2px(15.0d);
    }

    @JvmStatic
    public static final int getCursorHandleColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4);
    }

    @JvmStatic
    public static final int getSelectedTextBgColor(Context context, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061007);
        }
        return Color.argb(63, Color.red(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Color.green(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Color.blue(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
    }
}
