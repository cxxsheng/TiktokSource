package com.huawei.updatesdk.service.otaupdate;

import O.O;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public abstract class a {
    public static void a(Context context, BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver == null || context == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
        } catch (IllegalArgumentException e) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("ActivityUtil", O.C("unregisterReceiver error:", e.toString()));
        }
    }

    public static void a(Context context, IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        if (intentFilter == null || broadcastReceiver == null || a(context)) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
        } catch (IllegalArgumentException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerReceiver error:");
            sb.append(e.toString());
            com.huawei.updatesdk.a.a.b.a.a.a.d("ActivityUtil", StringBuilderCache.release(sb));
        }
    }

    public static boolean a(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity has bean finished, cannot instance:");
        sb.append(activity);
        com.huawei.updatesdk.a.a.b.a.a.a.d("ActivityUtil", StringBuilderCache.release(sb));
        return true;
    }
}
