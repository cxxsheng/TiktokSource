package com.bytedance.notification;

import X.C0HZA;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.notification.PushNotificationButtonInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NotificationButtonClickBroadcastReceiver extends BroadcastReceiver {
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

    public final void LIZJ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", i);
            jSONObject.put("button_info", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.no.NotificationButtonClickBroadcastReceiver", "reportClick", "org/json/JSONException", ProfileManager.VERSION);
            C0HZA.LJ(getClass().getSimpleName(), e.getMessage());
        }
        PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_notification_button_click", jSONObject);
    }

    public final void LIZIZ(int i, PushNotificationButtonInfo pushNotificationButtonInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", i);
            jSONObject.put("button_info", pushNotificationButtonInfo.toJsonForEventV3());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.no.NotificationButtonClickBroadcastReceiver", "reportClick", "org/json/JSONException", ProfileManager.VERSION);
            C0HZA.LJ(getClass().getSimpleName(), e.getMessage());
        }
        PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_notification_button_click", jSONObject);
    }

    public final void LIZ(Context context, Intent intent) throws JSONException {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        try {
            PushNotificationButtonInfo pushNotificationButtonInfo = (PushNotificationButtonInfo) intent.getParcelableExtra("button_info");
            int intExtra = intent.getIntExtra("id", 0);
            String stringExtra = intent.getStringExtra("tag");
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null && Build.VERSION.SDK_INT >= 26) {
                notificationManager.cancel(stringExtra, intExtra);
            }
            if (pushNotificationButtonInfo == null) {
                LIZJ(intExtra, "null");
                return;
            }
            C0HZA.LIZIZ(getClass().getSimpleName(), "onReceive() id: " + intExtra + "Toast: " + pushNotificationButtonInfo.mButtonToast);
            String str = pushNotificationButtonInfo.mButtonToast;
            if (str != null && !str.isEmpty()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 1));
            }
            LIZIZ(intExtra, pushNotificationButtonInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.no.NotificationButtonClickBroadcastReceiver", "com_bytedance_notification_NotificationButtonClickBroadcastReceiver__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            C0HZA.LJ(getClass().getSimpleName(), e.getMessage());
            LIZJ(0, "error");
        }
    }
}
