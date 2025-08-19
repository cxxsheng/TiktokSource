package com.bytedance.minigame.merge.appbase.helper;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class AlertDialogHelper {
    public static void focusable(Window window) {
        if (window == null) {
            return;
        }
        setNavBarVisibility(window, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
    }

    public static void unfocused(Window window) {
        if (window == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8, 8);
    }

    public static DialogStyle getAdjustMultiPermissionDialogStyle(Context context) {
        int iDip2Px;
        if (ResUtils.getResources().getConfiguration().orientation == 2) {
            iDip2Px = (int) UIUtils.dip2Px(context, ResUtils.getInteger(R.integer.__res_0x7f0b009c));
        } else {
            iDip2Px = -1;
        }
        return new DialogStyle(iDip2Px, (int) (DevicesUtil.getScreenHeight(context) * 0.75f));
    }

    public static class DialogStyle {
        public final int maxHeight;
        public final int maxWidth;

        public DialogStyle(int i, int i2) {
            this.maxWidth = i;
            this.maxHeight = i2;
        }
    }

    public static int[] getAdjustWidthAndHeight(Context context, boolean z) {
        Context hostApplication;
        boolean z2;
        int integer;
        float f;
        int integer2;
        if (context == null || (hostApplication = context.getApplicationContext()) == null) {
            hostApplication = HostAppInfoUtil.getHostApplication();
        }
        float fPx2dip = UIUtils.px2dip(hostApplication, DevicesUtil.getScreenWidth(hostApplication)) / ResUtils.getInteger(R.integer.__res_0x7f0b009a);
        if (ResUtils.getResources().getConfiguration().orientation == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            integer = ResUtils.getInteger(R.integer.__res_0x7f0b0099);
        } else {
            integer = (int) (ResUtils.getInteger(R.integer.__res_0x7f0b0099) * fPx2dip);
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        if (z2) {
            integer2 = UIUtils.px2dip(hostApplication, DevicesUtil.getScreenHeight(hostApplication) * f);
        } else {
            integer2 = (int) (ResUtils.getInteger(R.integer.__res_0x7f0b0098) * fPx2dip);
        }
        return new int[]{integer, integer2};
    }

    public static void setNavBarVisibility(Window window, boolean z) {
        int i;
        if (window == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            int id = childAt.getId();
            if (id != -1 && "navigationBarBackground".equals(viewGroup.getResources().getResourceEntryName(id))) {
                if (z) {
                    i = 0;
                } else {
                    i = 4;
                }
                childAt.setVisibility(i);
            }
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewGroup, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewGroup) & (-4611));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewGroup, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewGroup) | 4610);
        }
    }

    public static void adjustDialogViewSize(final Context context, final View view, boolean z) {
        int[] adjustWidthAndHeight = getAdjustWidthAndHeight(context, z);
        int i = adjustWidthAndHeight[0];
        final int i2 = adjustWidthAndHeight[1];
        view.getLayoutParams().width = (int) UIUtils.dip2Px(context, i);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iDip2Px = (int) UIUtils.dip2Px(context, i2);
                if (view.getMeasuredHeight() > iDip2Px) {
                    view.getLayoutParams().height = iDip2Px;
                    view.requestLayout();
                }
            }
        });
    }
}
