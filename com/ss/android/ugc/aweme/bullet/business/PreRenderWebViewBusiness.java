package com.ss.android.ugc.aweme.bullet.business;

import X.C1504660p9J;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PreRenderWebViewBusiness extends BulletBusinessService.Business {
    public static final Map<Integer, String> LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to(2, "video_bottom_button"), TuplesKt.to(3, "video_mask_button"), TuplesKt.to(6, "comment_end_button"), TuplesKt.to(8, "profile_bottom_button"), TuplesKt.to(33, "ad_card"), TuplesKt.to(46, "ads_explain_clic"), TuplesKt.to(47, "ad_desc_label"), TuplesKt.to(26, "search_video_mask_button"));
    public int LIZIZ;
    public String LIZJ;

    public final void LJIIIZ() {
        this.LIZIZ = 0;
        IWebJsBridge webJsBridge = this.LIZ.getWebJsBridge();
        if (webJsBridge != null) {
            webJsBridge.sendJsEvent("webViewDidHide", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreRenderWebViewBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
    }

    public final void LJIIJ(String str) throws JSONException {
        this.LIZIZ = 2;
        IWebJsBridge webJsBridge = this.LIZ.getWebJsBridge();
        if (webJsBridge != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("clickFrom", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.pre141", "os", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            webJsBridge.sendJsEvent("webViewDidShow", jSONObject);
        }
        this.LIZJ = str;
    }

    public final void LJIIJJI(C1504660p9J c1504660p9J) throws JSONException {
        WebView webView;
        if (c1504660p9J != null && c1504660p9J.LIZIZ != null && (webView = this.LIZ.getWebView()) != null && c1504660p9J.LIZ == webView.hashCode()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appearanceState", this.LIZIZ);
            jSONObject.put("code", 1);
            jSONObject.put("preloadType", 1);
            jSONObject.put("clickFrom", this.LIZJ);
            BaseBridgeMethod.IReturn iReturn = c1504660p9J.LIZIZ;
            if (iReturn != null) {
                iReturn.onRawSuccess(jSONObject);
            }
        }
    }
}
