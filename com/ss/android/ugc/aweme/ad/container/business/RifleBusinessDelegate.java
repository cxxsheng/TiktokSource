package com.ss.android.ugc.aweme.ad.container.business;

import X.C1544500qBZ;
import X.C1549650qJs;
import X.InterfaceC1549640qJr;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.business.IRifleBusinessDelegate;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RifleBusinessDelegate implements IRifleBusinessDelegate {
    public static volatile RifleBusinessDelegate LIZ;

    public static RifleBusinessDelegate LIZIZ() {
        if (LIZ == null) {
            synchronized (RifleBusinessDelegate.class) {
                if (LIZ == null) {
                    LIZ = new RifleBusinessDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.business.IRifleBusinessDelegate
    public final void LIZ(InterfaceC1549640qJr interfaceC1549640qJr, SSWebView sSWebView, String str) throws JSONException {
        AdWebStatRifleBusiness adWebStatRifleBusiness;
        IHostContextDepend iHostContextDepend;
        Context applicationContext;
        if (interfaceC1549640qJr != null && (adWebStatRifleBusiness = (AdWebStatRifleBusiness) interfaceC1549640qJr.get(AdWebStatRifleBusiness.class)) != null) {
            C1549650qJs c1549650qJs = adWebStatRifleBusiness.LIZIZ;
            long jLIZIZ = adWebStatRifleBusiness.LIZIZ();
            JSONObject extJson = adWebStatRifleBusiness.LIZJ();
            JSONObject adExtraData = adWebStatRifleBusiness.LIZ();
            c1549650qJs.getClass();
            Intrinsics.checkNotNullParameter(extJson, "extJson");
            Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
            if (sSWebView != null && !TextUtils.isEmpty(str)) {
                if (c1549650qJs.LIZ == null) {
                    c1549650qJs.LIZ = null;
                }
                if (!TextUtils.isEmpty(sSWebView.getOriginalUrl())) {
                    TextUtils.equals(sSWebView.getOriginalUrl(), str);
                }
                if (jLIZIZ > 0) {
                    try {
                        extJson.put("is_ad_event", ProfileManager.VERSION);
                        extJson.put("tag", "draw_ad");
                        adExtraData.put("present_url", c1549650qJs.LIZ);
                        adExtraData.put("next_url", str);
                        adExtraData.put("container_type", "bullet");
                        extJson.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adExtraData));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bu.web17", "trySendJump", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (C1544500qBZ.LIZIZ != null && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
                        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                        Intrinsics.checkNotNull(iAppLogDepend);
                        iAppLogDepend.onEventV1(applicationContext, "ad_wap_stat", "umeng", "jump_page", String.valueOf(jLIZIZ), 0L, extJson);
                    }
                }
                c1549650qJs.LIZ = str;
            }
        }
    }
}
