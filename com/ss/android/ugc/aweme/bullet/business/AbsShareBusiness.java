package com.ss.android.ugc.aweme.bullet.business;

import X.C1549630qJq;
import X.InterfaceC1555200qSp;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bullet.IBulletMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class AbsShareBusiness extends BulletBusinessService.Business implements InterfaceC1555200qSp {
    public List<WebShareMode> LIZIZ;
    public WebSharePackage LIZJ;
    public final List<String> LIZLLL;
    public String LJ;
    public boolean LJFF;
    public String LJI;
    public String LJII;

    @Override // X.InterfaceC1555200qSp
    public void LJFF(String str) {
    }

    public abstract void LJIIJJI();

    @Override // X.InterfaceC1555200qSp
    public void setWebView(WebView webView) {
    }

    @Override // X.InterfaceC1555200qSp
    public final void LIZ() {
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.15qJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJJI();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0qJq] */
    @Override // X.InterfaceC1555200qSp
    public final C1549630qJq LJI() {
        final IBulletBusiness bulletBusiness = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(bulletBusiness, "bulletBusiness");
        return new Object(bulletBusiness, this) { // from class: X.0qJq
            public final IBulletMonitor LIZ;
            public final InterfaceC1555200qSp LIZIZ;

            {
                Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
                Intrinsics.checkNotNullParameter(this, "shareBusiness");
                this.LIZ = bulletBusiness;
                this.LIZIZ = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
            @android.webkit.JavascriptInterface
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void showSource(java.lang.String r19, java.lang.String r20) throws org.json.JSONException {
                /*
                    r18 = this;
                    java.lang.String r8 = "1"
                    java.lang.String r7 = "org/json/JSONException"
                    java.lang.String r3 = "c.s.a.u.aw.bul.inj2"
                    java.lang.String r9 = "title"
                    r6 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r9)
                    java.lang.String r0 = "html"
                    r1 = r20
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r2 = 0
                    boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L29
                    if (r0 != 0) goto L34
                    org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L29
                    r5.<init>(r1)     // Catch: org.json.JSONException -> L29
                    java.lang.String r0 = "source"
                    java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r5, r0)     // Catch: org.json.JSONException -> L27
                    goto L35
                L27:
                    r1 = move-exception
                    goto L2b
                L29:
                    r1 = move-exception
                    r5 = r2
                L2b:
                    java.lang.String r0 = "sso"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r7, r8)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
                    goto L35
                L34:
                    r5 = r2
                L35:
                    org.json.JSONObject r4 = new org.json.JSONObject
                    r4.<init>()
                    r4.put(r9, r6)     // Catch: org.json.JSONException -> L4e
                    java.lang.String r1 = "container"
                    java.lang.String r0 = "bullet"
                    r4.put(r1, r0)     // Catch: org.json.JSONException -> L4e
                    java.lang.String r0 = "invoke_source"
                    if (r2 != 0) goto L4a
                    java.lang.String r2 = "web"
                L4a:
                    r4.put(r0, r2)     // Catch: org.json.JSONException -> L4e
                    goto L57
                L4e:
                    r1 = move-exception
                    java.lang.String r0 = "rh5jsbe"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r7, r8)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
                L57:
                    r7 = r18
                    com.ss.android.ugc.aweme.bullet.IBulletMonitor r0 = r7.LIZ
                    com.bytedance.ies.bullet.service.base.IMonitorReportService r3 = r0.getMonitor()
                    if (r3 == 0) goto La1
                    com.bytedance.ies.bullet.service.base.ReportInfo r9 = new com.bytedance.ies.bullet.service.base.ReportInfo
                    java.lang.String r10 = "webview_safe_log"
                    r11 = 0
                    java.lang.Boolean r15 = java.lang.Boolean.FALSE
                    r12 = r11
                    r13 = r11
                    r14 = r11
                    r16 = r11
                    r17 = r11
                    r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
                    org.json.JSONObject r8 = new org.json.JSONObject
                    r8.<init>()
                    java.lang.String r1 = "trigger"
                    java.lang.String r0 = "abs_share_business_jsb"
                    r8.put(r1, r0)
                    java.util.Iterator r2 = r4.keys()
                    java.lang.String r0 = "keys(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                L87:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L9b
                    java.lang.Object r1 = r2.next()
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.Object r0 = r4.opt(r1)
                    r8.put(r1, r0)
                    goto L87
                L9b:
                    r9.setCategory(r8)
                    r3.report(r9)
                La1:
                    X.0qSp r0 = r7.LIZIZ
                    r0.LIZJ(r6, r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1549630qJq.showSource(java.lang.String, java.lang.String):void");
            }
        };
    }

    @Override // X.InterfaceC1555200qSp
    public final void LJIIIIZZ(boolean z) {
        this.LJFF = z;
    }

    @Override // X.InterfaceC1555200qSp
    public final void LJII(WebView webView) {
        if (webView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "javascript: function getMetaContent(name) {            var item = document.getElementsByTagName('meta')[name];            if (item != null) {            return item.getAttribute('content');}            else {return null}        }        function getAwemeMetaDatas() {        var aweme = new Object();        aweme.source = 'native';        aweme.title = getMetaContent('aweme:title');        aweme.desc = getMetaContent('aweme:description');        aweme.image = getMetaContent('aweme:image');        aweme.hint = getMetaContent('aweme:hint');        aweme.uiExtra = getMetaContent('aweme:ui_extra');        aweme.msgTrack = getMetaContent('aweme:msg_track');        aweme.bgUrl = getMetaContent('aweme:bg_url');        aweme.aweType = getMetaContent('aweme:awe_type');        aweme.url = getMetaContent('aweme:url');        aweme.urlV2 = getMetaContent('aweme:url_v2');        aweme.urlV2Version = getMetaContent('aweme:url_v2_version');        aweme.innerUrl = getMetaContent('aweme:innerUrl');        aweme.qrcode = getMetaContent('aweme:qrcode');        aweme.shareitems = getMetaContent('aweme:shareitems');        aweme.sharetips = getMetaContent('aweme:share:tips');        return JSON.stringify(aweme);        }        window.local_obj.showSource(window.__title__, getAwemeMetaDatas());");
        }
    }

    @Override // X.InterfaceC1555200qSp
    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZJ = null;
            this.LJ = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsShareBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        ArrayList arrayListLIZ = Lists.LIZ("copylink", "qrcode", "browser", "refresh");
        Intrinsics.checkNotNullExpressionValue(arrayListLIZ, "newArrayList(...)");
        this.LIZLLL = arrayListLIZ;
    }

    public final void LJIIJ(String channelKey) {
        String str;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        HashMap map = new HashMap();
        map.put("enter_from", "h5_page");
        map.put("platform", channelKey);
        String url = "";
        map.put("previous_page", "");
        map.put("group_id", "");
        String url2 = null;
        if (TextUtils.isEmpty(null)) {
            str = "";
        } else {
            str = UGCMonitor.TYPE_ARTICLE;
        }
        map.put("webview_type", str);
        WebSharePackage webSharePackage = this.LIZJ;
        if (webSharePackage != null) {
            url2 = webSharePackage.getUrl();
        }
        if (TextUtils.isEmpty(url2)) {
            String str2 = this.LJ;
            if (str2 != null) {
                url = str2;
            }
        } else {
            WebSharePackage webSharePackage2 = this.LIZJ;
            Intrinsics.checkNotNull(webSharePackage2);
            url = webSharePackage2.getUrl();
        }
        map.put("url", url);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("h5_share", map, "com.ss.android.ugc.aweme.bullet.business.AbsShareBusiness", "com.ss.android.ugc.aweme.bullet.business.AbsShareBusiness", "mobShare", "(Ljava/lang/String;)V", "0");
    }

    public static String LJIIIZ(JSONObject jSONObject, String str) {
        String strOptString;
        if (jSONObject == null || (strOptString = jSONObject.optString(str)) == null || TextUtils.equals(strOptString, "null")) {
            return null;
        }
        return strOptString;
    }

    @Override // X.InterfaceC1555200qSp
    public final void LIZJ(String title, JSONObject jSONObject) {
        String value;
        JSONObject jSONObject2;
        String url;
        List list;
        WebSharePackage webSharePackage;
        Bundle extras;
        StringParam title2;
        Intrinsics.checkNotNullParameter(title, "title");
        BDXPageModel uiModel = this.LIZ.getUiModel();
        String str = "";
        if (uiModel == null || (title2 = uiModel.getTitle()) == null || (value = title2.getValue()) == null) {
            value = "";
        }
        WebSharePackage.Companion companion = WebSharePackage.Companion;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (jSONObject == null) {
            jSONObject2 = new JSONObject();
        } else {
            jSONObject2 = jSONObject;
        }
        String str2 = this.LJ;
        if (str2 != null) {
            str = str2;
        }
        this.LIZJ = companion.parseWebInfo(applicationContext, title, jSONObject2, str, value);
        String strLJIIIZ = LJIIIZ(jSONObject, "qrcode");
        this.LJII = LJIIIZ(jSONObject, "sharetips");
        this.LIZIZ = (List) GsonProtectorUtils.fromJson(new Gson(), LJIIIZ(jSONObject, "aweme:shareChannels"), new TypeToken<List<? extends WebShareMode>>() { // from class: X.101G
        }.getType());
        if (TextUtils.isEmpty(strLJIIIZ) || (!TextUtils.equals(ProfileManager.VERSION, strLJIIIZ) && !TextUtils.equals(strLJIIIZ, "true"))) {
            ((ArrayList) this.LIZLLL).remove("qrcode");
        }
        this.LJI = LJIIIZ(jSONObject, "innerUrl");
        WebSharePackage webSharePackage2 = this.LIZJ;
        String url2 = null;
        if (webSharePackage2 != null) {
            url = webSharePackage2.getUrl();
        } else {
            url = null;
        }
        if (!TextUtils.isEmpty(this.LJI)) {
            url = this.LJI;
        } else if (!TextUtils.isEmpty(this.LJ)) {
            url = this.LJ;
        }
        WebSharePackage webSharePackage3 = this.LIZJ;
        if (webSharePackage3 != null) {
            url2 = webSharePackage3.getUrl();
        }
        if (!TextUtils.equals(url, url2) && (webSharePackage = this.LIZJ) != null && (extras = webSharePackage.getExtras()) != null) {
            extras.putString("url_for_im_share", url);
        }
        String strLJIIIZ2 = LJIIIZ(jSONObject, "shareitems");
        if (strLJIIIZ2 != null && (list = (List) GsonProtectorUtils.fromJson(new Gson(), strLJIIIZ2, new TypeToken<List<? extends String>>() { // from class: X.01md
        }.getType())) != null) {
            ((ArrayList) this.LIZLLL).clear();
            ((ArrayList) this.LIZLLL).addAll(list);
        }
        LIZ();
    }
}
