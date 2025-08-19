package com.ss.android.ugc.aweme.lancet;

import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class KeepAliveLancet {
    public void onPause() {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(0)) {
            ALog.i("KeepAliveLancet", "Hook RedBadgeControlClient.onPause");
        } else {
            Origin.callVoid();
        }
    }

    public void onResume() {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(0)) {
            ALog.i("KeepAliveLancet", "Hook RedBadgeControlClient.onResume");
        } else {
            Origin.callVoid();
        }
    }

    public static void initTTWebView(Context context) {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(1)) {
            ALog.i("KeepAliveLancet", "Hook TTWebSdk.initTTWebView");
        } else {
            Origin.callVoid();
        }
    }

    public static void onProcessCameToBackground(Context context, String str) {
        if (ComplianceBusinessServiceImpl.LIZ().isForbiddenKeepAlive(5)) {
            ALog.i("KeepAliveLancet", "Hook FloatWindowService.onProcessCameToBackground");
        } else {
            Origin.callVoid();
        }
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        int iIntValue = ((Integer) Origin.call()).intValue();
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iIntValue;
    }
}
