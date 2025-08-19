package com.bytedance.minigame.merge.appbase.auth.util;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AuthDialogUtil {
    public static final AuthDialogUtil INSTANCE = new AuthDialogUtil();

    public static final class DialogStyle {
        public final int maxHeight;
        public final int maxWidth;

        public final int getMaxHeight() {
            return this.maxHeight;
        }

        public final int getMaxWidth() {
            return this.maxWidth;
        }

        public DialogStyle(int i, int i2) {
            this.maxWidth = i;
            this.maxHeight = i2;
        }
    }

    @JvmStatic
    public static final DialogStyle getAdjustMultiPermissionDialogStyle(Context context) {
        boolean z;
        int iDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iDip2Px = (int) UIUtils.dip2Px(context, context.getResources().getInteger(R.integer.__res_0x7f0b00c0));
        } else {
            iDip2Px = -1;
        }
        return new DialogStyle(iDip2Px, -1);
    }

    @JvmStatic
    public static final DialogStyle getAdjustSubscribeMsgPermissionDialogStyle(Context context) {
        boolean z;
        int iDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
            iDip2Px = (int) UIUtils.dip2Px(context, context.getResources().getInteger(R.integer.__res_0x7f0b00c0));
        } else {
            z = false;
            iDip2Px = -1;
        }
        int screenHeight = DevicesUtil.getScreenHeight(context);
        if (!z) {
            screenHeight = (int) (screenHeight * 0.75f);
        }
        return new DialogStyle(iDip2Px, screenHeight);
    }

    @JvmStatic
    public static final Dialog generatePermissionDialog(BdpAppContext context, Activity activity, View contentView, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        return generatePermissionDialog(context, activity, contentView, z, R.style.mgl_i_dialog);
    }

    @JvmStatic
    public static final Dialog generatePermissionDialog(BdpAppContext context, Activity activity, View contentView, boolean z, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Dialog dialog = new Dialog(activity, i);
        dialog.setContentView(contentView);
        dialog.setCanceledOnTouchOutside(z);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window != null) {
            String brand = DevicesUtil.getBrand();
            Intrinsics.checkNotNullExpressionValue(brand, "getBrand()");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = brand.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (TextUtils.equals(lowerCase, "huawei") && context.getAppInfo().isGame()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2822);
            }
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
        }
        return dialog;
    }
}
