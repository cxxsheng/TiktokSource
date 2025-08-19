package com.ss.android.ugc.aweme.bullet.business;

import X.C1549160qJ5;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PlayableBusiness extends BulletBusinessService.Business {
    public boolean LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.LIZIZ = true;
    }

    public final void LJIIIZ(boolean z, boolean z2) {
        Integer value;
        ISchemaModel kitModel = this.LIZ.getKitModel();
        if ((kitModel instanceof C1549160qJ5) && (value = ((C1549160qJ5) kitModel).LJJJJLI.getValue()) != null && value.intValue() == 1) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_mute", z);
                jSONObject.put("endcard_show", z2);
                IWebJsBridge webJsBridge = this.LIZ.getWebJsBridge();
                if (webJsBridge != null) {
                    webJsBridge.sendJsEvent("endcard_control_event", jSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.pla133", "senjsefoendcarcon10", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
