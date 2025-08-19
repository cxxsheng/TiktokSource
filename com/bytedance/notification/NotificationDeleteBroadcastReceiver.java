package com.bytedance.notification;

import X.C0HAY;
import X.C0HZA;
import X.C451440HgJ;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NotificationDeleteBroadcastReceiver extends BroadcastReceiver {
    public static boolean LIZ;
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static String LIZIZ() {
        if (ToolUtils.LJJIIZ(C0HAY.LIZ)) {
            return ".pushsdk.notification.delete.action.smp";
        }
        return ".pushsdk.notification.delete.action";
    }

    public static synchronized void LIZLLL() {
        BroadcastReceiver notificationDeleteBroadcastReceiver;
        if (LIZ) {
            return;
        }
        Application application = C0HAY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(application.getPackageName());
        sb.append(LIZIZ());
        IntentFilter intentFilter = new IntentFilter(StringBuilderCache.release(sb));
        if (ToolUtils.LJJIIZ(C0HAY.LIZ)) {
            notificationDeleteBroadcastReceiver = new SmpNotificationDeleteBroadcastReceiver();
        } else {
            notificationDeleteBroadcastReceiver = new NotificationDeleteBroadcastReceiver();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register ");
        sb2.append(LIZIZ());
        sb2.append(" -->");
        sb2.append(notificationDeleteBroadcastReceiver);
        C0HZA.LIZIZ("NotificationDeleteBroadcastReceiver", StringBuilderCache.release(sb2));
        PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(application, notificationDeleteBroadcastReceiver, intentFilter);
        LIZ = true;
    }

    public boolean LIZJ(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".pushsdk.notification.delete.action");
        return TextUtils.equals(str, StringBuilderCache.release(sb));
    }

    public final void LIZ(Context context, Intent intent) {
        Bundle extras;
        JSONObject jSONObject;
        String stringExtra;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (LIZJ(context, intent.getAction()) && (extras = intent.getExtras()) != null) {
            String string = extras.getString("msg_type", "notification");
            if (TextUtils.equals(string, "notification")) {
                String stringExtra2 = intent.getStringExtra("group");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    C451440HgJ c451440HgJLIZ = C451440HgJ.LIZ();
                    c451440HgJLIZ.getClass();
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on notification delete , group is ");
                        sb.append(stringExtra2);
                        C0HZA.LIZIZ("NotificationGroupHelper", StringBuilderCache.release(sb));
                        synchronized (c451440HgJLIZ.LIZIZ) {
                            Integer num = (Integer) ((ConcurrentHashMap) c451440HgJLIZ.LIZIZ).get(stringExtra2);
                            if (num == null || num.intValue() == 0) {
                                num = 1;
                            }
                            ((ConcurrentHashMap) c451440HgJLIZ.LIZIZ).put(stringExtra2, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                }
                long longExtra = intent.getLongExtra("msg_id", -1L);
                try {
                    stringExtra = intent.getStringExtra(MiPushMessage.KEY_EXTRA);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.no.NotificationDeleteBroadcastReceiver", "com_bytedance_notification_NotificationDeleteBroadcastReceiver__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                    jSONObject = new JSONObject(stringExtra);
                } else {
                    jSONObject = null;
                }
                C0HZA.LIZIZ("NotificationDeleteBroadcastReceiver", "on notification delete , msgId is " + longExtra);
                PushServiceManager.get().getPushExternalService().onNotificationDelete(longExtra, jSONObject);
                return;
            }
            if (TextUtils.equals(string, "summary_notification")) {
                String stringExtra3 = intent.getStringExtra("group");
                C0HZA.LIZIZ("NotificationDeleteBroadcastReceiver", "on summary notification delete , group is " + stringExtra3);
                C451440HgJ c451440HgJLIZ2 = C451440HgJ.LIZ();
                c451440HgJLIZ2.getClass();
                if (!TextUtils.isEmpty(stringExtra3)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on summary notification delete , group is ");
                    sb2.append(stringExtra3);
                    C0HZA.LIZIZ("NotificationGroupHelper", StringBuilderCache.release(sb2));
                    ((ConcurrentHashMap) c451440HgJLIZ2.LIZ).put(stringExtra3, Boolean.FALSE);
                }
            }
        }
    }
}
