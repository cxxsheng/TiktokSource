package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.push.utils.PluginUtil;
import com.huawei.hms.support.log.HMSLog;
import java.net.URISyntaxException;

/* loaded from: classes3.dex */
public class r {
    public static void a(Context context, Intent intent) {
        try {
            if (context != null && intent != null) {
                String action = intent.getAction();
                if ("com.huawei.intent.action.PUSH".equals(action) || "com.huawei.push.msg.NOTIFY_MSG".equals(action) || "com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action)) {
                    byte[] byteArrayExtra = intent.getByteArrayExtra("selfshow_info");
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("selfshow_token");
                    if (byteArrayExtra != null && byteArrayExtra2 != null && byteArrayExtra.length != 0 && byteArrayExtra2.length != 0) {
                        a(context, intent, byteArrayExtra, byteArrayExtra2);
                        return;
                    } else {
                        HMSLog.i("PushSelfShowLog", "self show info or token is null.");
                        return;
                    }
                }
                return;
            }
            HMSLog.d("PushSelfShowLog", "enter SelfShowReceiver receiver, context or intent is null");
        } catch (RuntimeException e) {
            HMSLog.e("PushSelfShowLog", "onReceive RuntimeException.", e);
        } catch (Exception unused) {
            HMSLog.d("PushSelfShowLog", "onReceive Exception.");
        }
    }

    public static void a(Context context, Intent intent, m mVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive a selfshow message, the cmd type is ");
        sb.append(mVar.i());
        HMSLog.i("PushSelfShowLog", StringBuilderCache.release(sb));
        if (!s.a(mVar.i())) {
            return;
        }
        long jA = d.a(mVar.c());
        if (jA == 0) {
            new n(context, mVar).start();
            return;
        }
        HMSLog.d("PushSelfShowLog", "waiting...");
        intent.setPackage(context.getPackageName());
        d.a(context, intent, jA);
    }

    public static void a(Context context, Intent intent, byte[] bArr, byte[] bArr2) throws URISyntaxException {
        String stringExtra = intent.getStringExtra("selfshow_event_id");
        int intExtra = intent.getIntExtra("selfshow_notify_id", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get notifyId:");
        sb.append(intExtra);
        HMSLog.i("PushSelfShowLog", StringBuilderCache.release(sb));
        m mVar = new m(bArr, bArr2);
        if (!mVar.z()) {
            HMSLog.d("PushSelfShowLog", "parseMessage failed");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onReceive the msg id = ");
        sb2.append(mVar.p());
        sb2.append(",and cmd is ");
        sb2.append(mVar.i());
        sb2.append(",and the eventId is ");
        sb2.append(stringExtra);
        HMSLog.i("PushSelfShowLog", StringBuilderCache.release(sb2));
        if (stringExtra == null) {
            a(context, intent, mVar);
        } else {
            a(context, intent, stringExtra, mVar, intExtra);
        }
    }

    public static void a(Context context, Intent intent, String str, m mVar, int i) throws URISyntaxException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive a selfshow user handle message eventId = ");
        sb.append(str);
        HMSLog.d("PushSelfShowLog", StringBuilderCache.release(sb));
        if (!GeckoXAdapter.INVALID_BUCKET_ID.equals(str)) {
            d.a(context, intent);
        } else {
            d.a(context, i);
        }
        if (ProfileManager.VERSION.equals(str)) {
            new s(context, mVar).c();
            PluginUtil.onNotificationClicked(context, mVar.p(), mVar.b());
        } else if ("2".equals(str)) {
            j.a(context, mVar.p(), mVar.b(), "2");
        } else {
            HMSLog.d("PushSelfShowLog", "other event");
        }
    }
}
