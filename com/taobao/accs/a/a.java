package com.taobao.accs.a;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.i;

/* loaded from: classes3.dex */
public class a {
    public static final String TAG = "a";

    public static void a(Context context, Intent intent) {
        if (context != null && intent != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                if (i.a(applicationContext)) {
                    ALog.i(TAG, "dispatchIntent bind service start", "intent", intent.toString());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent, new b(intent, applicationContext), 1);
                    return;
                } else {
                    ALog.i(TAG, "dispatchIntent start service ", new Object[0]);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(applicationContext, intent);
                    return;
                }
            } catch (Throwable th) {
                ALog.e(TAG, "dispatchIntent method call with exception ", th, new Object[0]);
                return;
            }
        }
        ALog.e(TAG, "dispatchIntent context or intent is null", new Object[0]);
    }
}
