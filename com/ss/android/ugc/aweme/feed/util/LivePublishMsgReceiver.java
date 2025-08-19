package com.ss.android.ugc.aweme.feed.util;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;
import kotlin.jvm.internal.ALambdaS2S2201000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class LivePublishMsgReceiver {
    public Activity LIZ;

    public LivePublishMsgReceiver(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
    }

    @Subscribe
    public final void onReceivedMsgEvent(ReceivedMsgEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJ == 1017 && event.LIZLLL == 1) {
            try {
                byte[] bArr = event.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(bArr, "getPayload(...)");
                JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                int iOptInt = jSONObject.optInt("status_code");
                String strOptString = jSONObject.optString("cover_url");
                String strOptString2 = jSONObject.optString("aweme_id");
                jSONObject.optString("user_id");
                if (this.LIZ != null) {
                    IExternalService.Companion.loadPlugin().then(new ALambdaS2S2201000_12(iOptInt, this, strOptString2, strOptString, jSONObject, 0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.uti.liv540", "orec3mse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
