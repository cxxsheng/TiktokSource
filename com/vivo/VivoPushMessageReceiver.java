package com.vivo;

import X.C0HTU;
import X.C0HZ3;
import X.C0HZA;
import X.C447780HaP;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.model.UnvarnishedMessage;
import com.vivo.push.sdk.OpenClientPushMessageReceiver;
import com.vv.VvPushAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class VivoPushMessageReceiver extends OpenClientPushMessageReceiver {
    public AsyncContext _async_context;
    public final TransmitHandler a;

    public VivoPushMessageReceiver() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VivoPushMessageReceiver_<init>_mHandler");
        this.a = transmitHandler;
    }

    @Override // com.vivo.push.sdk.OpenClientPushMessageReceiver, com.vivo.push.sdk.PushMessageCallback
    public void onReceiveRegId(final Context context, final String str) {
        this.a.post(new Runnable() { // from class: X.0HTV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveRegId token = ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                c447270HZa.getClass();
                C0HZA.LJI("VivoPushMessageReceiver", strRelease);
                VvPushAdapter.sendToken(context, str);
            }
        });
    }

    @Override // com.vivo.push.sdk.OpenClientPushMessageReceiver, com.vivo.push.sdk.PushMessageCallback
    public final void onNotificationMessageClicked(Context context, UPSNotificationMessage uPSNotificationMessage) {
        if (context != null && uPSNotificationMessage != null) {
            try {
                String skipContent = uPSNotificationMessage.getSkipContent();
                if (!TextUtils.isEmpty(skipContent)) {
                    String strLIZ = C0HZ3.LJIJJ().LIZ(VvPushAdapter.getVvPush(), skipContent.getBytes(), true);
                    if (TextUtils.isEmpty(strLIZ)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(strLIZ);
                    jSONObject.put("pass_through", 0);
                    C447780HaP c447780HaPLJIJJ = C0HZ3.LJIJJ();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    int vvPush = VvPushAdapter.getVvPush();
                    ((PushMsgHandler) c447780HaPLJIJJ.LIZIZ).LJII(context, vvPush, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0HTU.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.vivo.push.sdk.OpenClientPushMessageReceiver, com.vivo.push.sdk.BasePushMessageReceiver, com.vivo.push.sdk.PushMessageCallback
    public final void onTransmissionMessage(Context context, UnvarnishedMessage unvarnishedMessage) throws JSONException {
        super.onTransmissionMessage(context, unvarnishedMessage);
        C0HZA.LJI("VivoPushMessageReceiver", "onMessageReceived is called");
        if (unvarnishedMessage == null) {
            C0HZA.LJ("VivoPushMessageReceiver", "Received message entity is null!");
            return;
        }
        String message = unvarnishedMessage.getMessage();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get message: ");
        sb.append(message);
        C0HZA.LJI("VivoPushMessageReceiver", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(message)) {
            try {
                JSONObject jSONObject = new JSONObject(message);
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("android_payload"));
                jSONObject2.put("voip_params", jSONObject.optString("voip_params"));
                jSONObject2.put("push_show_type", jSONObject.optInt("push_show_type"));
                ((PushMsgHandler) C0HZ3.LJIJ()).LJ(null, VvPushAdapter.getVvPush(), jSONObject2, false);
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
