package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel;
import com.ss.android.ugc.aweme.miniapp_api.depend.IAdDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class b implements IAdDepend {
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IAdDepend
    public final AdSiteOpenHandler createAdSiteOpenHandler() {
        return new AdSiteOpenHandler() { // from class: X.19Hr
            public final void LIZ(AdSiteOpenModel adSiteOpenModel) {
                if (adSiteOpenModel != null && adSiteOpenModel.dxppModel != null) {
                    String str = "microapp_landing_page";
                    if (!TextUtils.isEmpty("microapp_landing_page")) {
                        AdSiteDxppModel adSiteDxppModel = adSiteOpenModel.dxppModel;
                        if (!TextUtils.isEmpty(adSiteDxppModel.eventTag)) {
                            str = adSiteOpenModel.dxppModel.eventTag;
                        }
                        adSiteDxppModel.eventTag = str;
                    }
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler
            public final boolean tryOpenAdLandPage(Context context, JSONObject jSONObject) {
                if (jSONObject != null) {
                    TextUtils.isEmpty("microapp_landing_page");
                }
                String str = C12KF.LIZ;
                if (context == null || jSONObject == null) {
                    return false;
                }
                return MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend().openAdLandPage(context, jSONObject);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler
            public final boolean tryOpenMarket(Context context, AdSiteOpenModel adSiteOpenModel) {
                LIZ(adSiteOpenModel);
                String str = adSiteOpenModel.schema;
                AdSiteDxppModel adSiteDxppModel = adSiteOpenModel.dxppModel;
                String str2 = C12KF.LIZ;
                if (context != null && !TextUtils.isEmpty(str) && adSiteDxppModel != null) {
                    return C12KF.LJFF(context, str, adSiteDxppModel.eventTag, adSiteDxppModel.cid, adSiteDxppModel.logExtra, adSiteDxppModel.extra, adSiteDxppModel.downloadUrl, adSiteDxppModel.openUrl);
                }
                return false;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler
            public final boolean tryOpenMicroApp(Context context, AdSiteOpenModel adSiteOpenModel) {
                LIZ(adSiteOpenModel);
                String str = adSiteOpenModel.schema;
                AdSiteDxppModel adSiteDxppModel = adSiteOpenModel.dxppModel;
                String str2 = C12KF.LIZ;
                if (context != null && !TextUtils.isEmpty(str) && adSiteDxppModel != null) {
                    return C12KF.LJI(context, str, adSiteDxppModel.extra, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adSiteDxppModel.toJson()), adSiteDxppModel.eventTag);
                }
                return false;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler
            public final boolean tryOpenQuickApp(Context context, AdSiteOpenModel adSiteOpenModel) {
                LIZ(adSiteOpenModel);
                String str = adSiteOpenModel.schema;
                AdSiteDxppModel adSiteDxppModel = adSiteOpenModel.dxppModel;
                String str2 = C12KF.LIZ;
                if (context != null && !TextUtils.isEmpty(str) && adSiteDxppModel != null && !C12KF.LIZIZ(str)) {
                    return C12KF.LJII(context, str, adSiteDxppModel.eventTag, adSiteDxppModel.logExtra, adSiteDxppModel.cid, adSiteDxppModel.extra);
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean tryOpenSchema(android.content.Context r21, com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel r22) {
                /*
                    r20 = this;
                    r0 = r22
                    r1 = r20
                    r1.LIZ(r0)
                    java.lang.String r8 = r0.schema
                    com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel r2 = r0.dxppModel
                    java.lang.String r0 = X.C12KF.LIZ
                    r7 = r21
                    if (r7 == 0) goto La7
                    boolean r0 = android.text.TextUtils.isEmpty(r8)
                    if (r0 != 0) goto La7
                    if (r2 == 0) goto La7
                    boolean r0 = X.C12KF.LIZIZ(r8)
                    if (r0 != 0) goto La7
                    boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r8)
                    java.lang.String r6 = "snssdk"
                    if (r0 != 0) goto L50
                    android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.lang.Exception -> L44
                    java.lang.String r1 = r0.getScheme()     // Catch: java.lang.Exception -> L44
                    java.lang.String r0 = "sslocal"
                    boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L44
                    if (r0 != 0) goto L3f
                    java.lang.String r0 = "localsdk"
                    boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L44
                    if (r0 == 0) goto L50
                L3f:
                    java.lang.String r3 = r8.replace(r1, r6)     // Catch: java.lang.Exception -> L44
                    goto L51
                L44:
                    r5 = move-exception
                    java.lang.String r4 = "java/lang/Exception"
                    java.lang.String r3 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.min.bd.se.ad.bdp21"
                    java.lang.String r0 = "trcon1sch"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
                L50:
                    r3 = r8
                L51:
                    java.lang.String r1 = r3.toLowerCase()
                    java.lang.String r0 = "http"
                    boolean r0 = r1.startsWith(r0)
                    if (r0 != 0) goto L6b
                    boolean r0 = r3.startsWith(r6)
                    if (r0 == 0) goto L9a
                    java.lang.String r0 = "webview"
                    boolean r0 = r3.contains(r0)
                    if (r0 == 0) goto L9a
                L6b:
                    boolean r0 = android.text.TextUtils.isEmpty(r8)
                    if (r0 != 0) goto La7
                    java.lang.String r0 = r2.webUrl
                    boolean r0 = android.text.TextUtils.equals(r8, r0)
                    if (r0 == 0) goto L98
                    java.lang.String r9 = r2.webTitle
                L7b:
                    java.lang.String r10 = r2.downloadUrl
                    java.lang.String r11 = r2.packageName
                    java.lang.String r12 = r2.appName
                    int r13 = r2.downloadMode
                    int r14 = r2.autoOpen
                    java.lang.String r15 = r2.eventTag
                    long r0 = r2.cid
                    java.lang.String r3 = r2.logExtra
                    org.json.JSONObject r2 = r2.extra
                    r16 = r0
                    r18 = r3
                    r19 = r2
                    boolean r0 = X.C12KF.LJ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19)
                    return r0
                L98:
                    r9 = 0
                    goto L7b
                L9a:
                    java.lang.String r9 = r2.eventTag
                    long r11 = r2.cid
                    java.lang.String r10 = r2.logExtra
                    org.json.JSONObject r13 = r2.extra
                    boolean r0 = X.C12KF.LJII(r7, r8, r9, r10, r11, r13)
                    return r0
                La7:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21556419Hr.tryOpenSchema(android.content.Context, com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel):boolean");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IAdDepend
    public final AdTrackUrlsHandler createAdTrackUrlsHandler() {
        return new AdTrackUrlsHandler() { // from class: X.19Hx
            @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler
            public final void adTrackUrls(List<String> list, JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                C21557119Hy c21557119Hy = new C21557119Hy();
                c21557119Hy.LIZ = jSONObject.optLong("value");
                c21557119Hy.LIZIZ = jSONObject.optString("log_extra");
                c21557119Hy.LIZJ = jSONObject.optString("label");
                MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend().track(c21557119Hy.LIZJ, list, Long.valueOf(c21557119Hy.LIZ), c21557119Hy.LIZIZ);
            }
        };
    }
}
