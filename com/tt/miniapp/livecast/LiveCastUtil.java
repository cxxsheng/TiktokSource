package com.tt.miniapp.livecast;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes4.dex */
public final class LiveCastUtil {
    public static final LiveCastUtil INSTANCE = new LiveCastUtil();

    @JvmStatic
    public static final long fpsToIntervalMs(int i) {
        if (i <= 0) {
            return 20L;
        }
        return MathKt__MathJVMKt.roundToLong(1000.0d / i);
    }

    private final void openDefaultSetting(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @JvmStatic
    public static final void openNotificationPolicySetting(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 26) {
            INSTANCE.openDefaultSetting(context);
            return;
        }
        Intent intent = new Intent("android.settings.ZEN_MODE_PRIORITY_SETTINGS");
        intent.putExtra("start_only_for_android", true);
        intent.addFlags(268435456);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.liv7.liv542", "opnot2polset", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.i("LiveCastUtil", "openNotificationPolicySetting", th);
            INSTANCE.openDefaultSetting(context);
        }
    }

    @JvmStatic
    public static final Chain<Rect> getLiveCastRect(BdpAppContext bdpAppContext, boolean z) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS163S0110000_11(bdpAppContext, z, 9));
    }

    @JvmStatic
    public static final int intervalMsToFps(int i, long j) {
        return (int) Math.round(((i * 1.0d) * TimeUnit.SECONDS.toMillis(1L)) / j);
    }

    @JvmStatic
    public static final Rect getLiveCastRectInternal(Context context, View view, View view2, boolean z) {
        int statusBarHeight;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        int i = iArr[1];
        if (z) {
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr2);
            statusBarHeight = iArr2[1] + view2.getHeight();
        } else {
            statusBarHeight = UIUtils.getStatusBarHeight(context);
        }
        if (i < statusBarHeight) {
            i += statusBarHeight - i;
        }
        return new Rect(iArr[0], i, view.getWidth(), view.getHeight());
    }
}
