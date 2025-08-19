package com.ss.android.ugc.aweme.hybrid.monitor;

import X.AbstractC20310814Sp;
import X.C0WC6;
import X.C1527180pjd;
import X.C1546360qEZ;
import X.C19906912nw;
import X.C19907012nx;
import X.C19907112ny;
import X.C19907312o0;
import X.C1GZE;
import X.C1GZH;
import X.C1GZI;
import X.C1GZM;
import X.C1GZN;
import X.InterfaceC1546400qEd;
import X.InterfaceC20308614Rt;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.monitor.jsb2.MonitorJSBListener;
import com.ss.android.ugc.aweme.hybrid.monitor.utils.FetcherType;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class H5MonitorSession extends UnitAbstractSession implements InterfaceC1546400qEd {
    public final List<String> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public boolean LJIIL;
    public List<String> LJIILIIL;
    public MonitorJSBListener LJIILJJIL;

    @Override // X.AbstractC1551070qMA, X.InterfaceC1555080qSd
    public final void end() {
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1546400qEd
    public final void LIZ() {
        LJJIIJZLJL().goBack(LJJIIJ());
    }

    @Override // X.InterfaceC1546400qEd
    public final void LJIJI() {
        LJJIIJZLJL().reload(LJJIIJ());
    }

    public final WebView LJJIIJ() {
        return (WebView) this.LJIIIZ.getValue();
    }

    public final ITTLiveWebViewMonitorHelper LJJIIJZLJL() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ITTLiveWebViewMonitorHelper) value;
    }

    @Override // X.InterfaceC1546400qEd
    public final void LJIJ(boolean z) {
        this.LJIIL = z;
    }

    @Override // X.InterfaceC1546400qEd
    public final void LJIILIIL(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJIILIIL = list;
    }

    @Override // X.InterfaceC1546450qEi
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1GZE c1gze = (C1GZE) this.LJIIJ.getValue();
        if (c1gze != null) {
            c1gze.LIZIZ.LIZJ = SystemClock.uptimeMillis();
        }
    }

    @Override // X.InterfaceC1546400qEd
    public final void LJIIJ(String str) throws JSONException {
        Uri uri;
        String scheme;
        if (str != null && (uri = Uri.parse(str)) != null && !LJJIII(uri, "should_override_url_loading") && (scheme = uri.getScheme()) != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = scheme.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "http") || Intrinsics.areEqual(lowerCase, "https")) {
                C1GZN c1gzn = new C1GZN(uri, "resource_", null, 4);
                if (this.LJIIL) {
                    if (!this.LJIILIIL.isEmpty()) {
                        for (String str2 : this.LJIILIIL) {
                            String host = uri.getHost();
                            if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) str2, false, 2, (Object) null)) {
                                C1GZM c1gzmLJIL = LJIL();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("trigger", "should_override_url_loading");
                                C0WC6.LIZ(jSONObject, c1gzn.getFormatData());
                                LJJI(c1gzmLJIL, "hybrid_app_monitor_resource_load_event", jSONObject, null, null);
                                break;
                            }
                        }
                    } else {
                        C1GZM c1gzmLJIL2 = LJIL();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("trigger", "should_override_url_loading");
                        C0WC6.LIZ(jSONObject2, c1gzn.getFormatData());
                        LJJI(c1gzmLJIL2, "hybrid_app_monitor_resource_load_event", jSONObject2, null, null);
                        break;
                    }
                }
            }
        }
        LJJIIJZLJL().onLoadUrl(LJJIIJ(), str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJJIIZI(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Iterator<String> itKeys;
        JSONObject jSONObjectOptJSONObject3;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("navigation_id");
            String strOptString2 = jSONObject.optString("ev_type");
            if (strOptString2 != null) {
                int i = 4;
                Double dValueOf = null;
                Map map = null;
                switch (strOptString2.hashCode()) {
                    case -1077756671:
                        if (strOptString2.equals("memory")) {
                            C1GZM c1gzmLJIL = LJIL();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("navigation_id", strOptString);
                            LJJI(c1gzmLJIL, "hybrid_app_monitor_js_memory", jSONObject3, jSONObject.optJSONObject("event"), null);
                            break;
                        }
                        break;
                    case -270976012:
                        if (strOptString2.equals("performance_interval") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("event")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("navigation")) != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Double dValueOf2 = Double.valueOf(jSONObjectOptJSONObject2.optDouble(next, 0.0d));
                                if (dValueOf2.doubleValue() > 0.0d && !((ArrayList) this.LJIIIIZZ).contains(next)) {
                                    dValueOf2.doubleValue();
                                    List<String> list = this.LJIIIIZZ;
                                    Intrinsics.checkNotNull(next);
                                    ((ArrayList) list).add(next);
                                    C1GZM c1gzmLJIL2 = LJIL();
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("trigger", next);
                                    jSONObject4.put("navigation_id", strOptString);
                                    List<C19907012nx> list2 = C19907312o0.LIZ;
                                    LJJI(c1gzmLJIL2, "hybrid_app_monitor_h5_timeline_event", jSONObject4, C19907312o0.LIZIZ(next, jSONObjectOptJSONObject2, FetcherType.H5_TIMING), null);
                                }
                            }
                            break;
                        }
                        break;
                    case 101609:
                        if (strOptString2.equals("fps")) {
                            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("event");
                            if (jSONObjectOptJSONObject4 != null) {
                                dValueOf = Double.valueOf(jSONObjectOptJSONObject4.optDouble("fps"));
                            }
                            C1GZM c1gzmLJIL3 = LJIL();
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("navigation_id", strOptString);
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("fps", dValueOf);
                            LJJI(c1gzmLJIL3, "hybrid_app_monitor_js_fps", jSONObject5, jSONObject6, null);
                            break;
                        }
                        break;
                    case 1669986551:
                        if (strOptString2.equals("static_error")) {
                            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("event");
                            C1GZM c1gzmLJIL4 = LJIL();
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("navigation_id", strOptString);
                            if (jSONObjectOptJSONObject5 != null) {
                                Uri uri = Uri.parse(jSONObjectOptJSONObject5.optString("st_url"));
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                C0WC6.LIZ(jSONObject7, new C1GZN(uri, "resource_", null, 4).getFormatData());
                            }
                            LJJI(c1gzmLJIL4, "hybrid_app_monitor_load_resource_error", jSONObject7, null, null);
                            break;
                        }
                        break;
                    case 1837434847:
                        if (strOptString2.equals("static_performance") && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("event")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("resources")) != null) {
                            int length = jSONArrayOptJSONArray.length();
                            int i2 = 0;
                            while (i2 < length) {
                                JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray.optJSONObject(i2);
                                if (jSONObjectOptJSONObject6 != null) {
                                    String strOptString3 = jSONObjectOptJSONObject6.optString("name");
                                    C1GZM c1gzmLJIL5 = LJIL();
                                    JSONObject jSONObject8 = new JSONObject();
                                    jSONObject8.put("trigger", "on_load");
                                    jSONObject8.put("navigation_id", strOptString);
                                    Uri uri2 = Uri.parse(strOptString3);
                                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                                    C0WC6.LIZ(jSONObject8, new C1GZN(uri2, "resource_", map, i).getFormatData());
                                    List<C19907012nx> list3 = C19907312o0.LIZ;
                                    FetcherType type = FetcherType.H5_RESOURCE_TIMING;
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    C19907112ny c19907112nyLIZ = C19907312o0.LIZ(type);
                                    if (c19907112nyLIZ != null) {
                                        jSONObject2 = new JSONObject();
                                        Iterator<String> itKeys2 = jSONObjectOptJSONObject6.keys();
                                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                                        while (itKeys2.hasNext()) {
                                            String next2 = itKeys2.next();
                                            Long lValueOf = Long.valueOf(jSONObjectOptJSONObject6.optLong(next2));
                                            if (lValueOf.longValue() != 0) {
                                                lValueOf.longValue();
                                                Intrinsics.checkNotNull(next2);
                                                C19906912nw c19906912nwLIZ = c19907112nyLIZ.LIZ(next2, jSONObjectOptJSONObject6);
                                                if (c19906912nwLIZ != null) {
                                                    jSONObject2.put(c19906912nwLIZ.LIZ, c19906912nwLIZ.LIZIZ);
                                                }
                                            }
                                        }
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    LJJI(c1gzmLJIL5, "hybrid_app_monitor_load_resource_event", jSONObject8, jSONObject2, null);
                                }
                                i2++;
                                i = 4;
                                map = null;
                            }
                            break;
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0149 A[Catch: JSONException -> 0x01d1, TryCatch #0 {JSONException -> 0x01d1, blocks: (B:46:0x00d5, B:48:0x011c, B:50:0x0124, B:51:0x012a, B:53:0x0130, B:55:0x013e, B:57:0x0149, B:58:0x0164), top: B:83:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ed  */
    @Override // X.InterfaceC1546450qEi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewDetachedFromWindow(android.view.View r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hybrid.monitor.H5MonitorSession.onViewDetachedFromWindow(android.view.View):void");
    }

    @Override // X.InterfaceC1546450qEi
    public final void LJIIL(ApiRequest request, ApiResultException apiResultException) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        C1GZM c1gzmLJIL = LJIL();
        JSONObject jSONObject = new JSONObject();
        C0WC6.LIZ(jSONObject, request.getFormatData());
        if (apiResultException == null) {
            jSONObject.put(PushMessageHelper.ERROR_TYPE, "success");
        } else {
            C0WC6.LIZ(jSONObject, apiResultException.getFormatData());
        }
        LJJI(c1gzmLJIL, "hybrid_app_monitor_fetch_api_error", jSONObject, null, null);
        if (apiResultException != null) {
            C1527180pjd c1527180pjd = new C1527180pjd();
            c1527180pjd.LIZ = request.b;
            c1527180pjd.LIZIZ = request.a;
            c1527180pjd.LIZJ = -1;
            c1527180pjd.LIZLLL = -1;
            c1527180pjd.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(apiResultException.getFormatData());
            LJJIIJZLJL().handleFetchError(LJJIIJ(), c1527180pjd);
        }
    }

    public final boolean LJJIII(Uri uri, String str) throws JSONException {
        String scheme = uri.getScheme();
        if (scheme != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = scheme.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "file")) {
                C1GZM c1gzmLJIL = LJIL();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trigger", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("resource_url", String.valueOf(uri));
                LJJI(c1gzmLJIL, "hybrid_app_monitor_file_schema_event", jSONObject, jSONObject2, null);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1551070qMA, X.InterfaceC1555080qSd
    public final void LJIIJJI(String id, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        super.LJIIJJI(id, z);
        System.currentTimeMillis();
        C1GZE c1gze = (C1GZE) this.LJIIJ.getValue();
        if (c1gze != null && !C1GZE.LIZJ(LJIIZILJ().getUrl())) {
            c1gze.LIZIZ(c1gze, "detailClearWebViewData");
            c1gze.LIZIZ(c1gze, "detailEnableDomData");
        }
        C1GZE c1gze2 = (C1GZE) this.LJIIJ.getValue();
        if (c1gze2 != null) {
            String url = LJIIZILJ().getUrl();
            if (!C1GZE.LIZJ(url)) {
                C1GZH c1gzh = c1gze2.LIZIZ;
                c1gzh.LJFF = url;
                c1gzh.LJ = c1gze2.LJII;
                c1gzh.LJI = url;
                c1gzh.LJII = SystemClock.uptimeMillis();
                QmiHandler.removeCallbacks2(c1gze2.LJIIIZ, c1gze2.LJIIJJI);
                c1gze2.LJIIIZ.postDelayed(c1gze2.LJIIJJI, PageSessionHandleDelay.DEFAULT);
            }
        }
        LJJIIJZLJL().onLoadUrl(LJJIIJ(), LJIIZILJ().getUrl());
        C1GZN c1gznLJIIZILJ = LJIIZILJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "load_url");
        LJJI(c1gznLJIIZILJ, "hybrid_app_monitor_load_url_event", jSONObject, null, null);
        LJJIII(LJIIZILJ().b, "load_url");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5MonitorSession(Uri uri, C1546360qEZ providerFactory, Map<String, String> customCategories) {
        super(uri, providerFactory, customCategories);
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(customCategories, "customCategories");
        this.LJIIIIZZ = new ArrayList();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, ReportExperiment.MASK_REPORT));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 239));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 241));
        this.LJIILIIL = CollectionsKt__CollectionsKt.emptyList();
        new LinkedHashMap();
    }

    public final void LJIILL(String str, Integer num, JSONObject jSONObject, JSONObject jSONObject2) {
        InterfaceC20308614Rt interfaceC20308614Rt = (InterfaceC20308614Rt) this.LJ.LIZ(InterfaceC20308614Rt.class);
        if (interfaceC20308614Rt != null) {
            interfaceC20308614Rt.LJIILL(str, num, jSONObject, jSONObject2);
        }
        if (Intrinsics.areEqual("ttdouyin_webview_timing_monitor_custom_service", str)) {
            return;
        }
        try {
            LJJIIZI(jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.h5m", "mostaanddu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1546450qEi
    public final void LJIILJJIL(String serviceName, String triggerFrom, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        C1GZM c1gzmLJIL = LJIL();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("trigger", triggerFrom);
        if (jSONObject != null) {
            C0WC6.LIZ(jSONObject4, jSONObject);
        }
        LJJI(c1gzmLJIL, serviceName, jSONObject4, jSONObject2, jSONObject3);
    }

    @Override // com.ss.android.ugc.aweme.hybrid.monitor.UnitAbstractSession
    public final void LJJI(AbstractC20310814Sp identifier, String eventName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        try {
            LJJIIZ(identifier, eventName, jSONObject, jSONObject2, jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.h5m", "r", "java/lang/Exception", ProfileManager.VERSION);
            LJJII(identifier.getUrl(), "h5", e);
        }
    }

    public final void LJJIIZ(AbstractC20310814Sp abstractC20310814Sp, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        String str2;
        ITTLiveWebViewMonitorHelper iTTLiveWebViewMonitorHelperLJJIIJZLJL = LJJIIJZLJL();
        String url = abstractC20310814Sp.getUrl();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("type", "h5");
        if (this.LJ.LIZ(C1GZI.class) == null) {
            str2 = "origin";
        } else {
            str2 = "fallback";
        }
        jSONObject.put("is_fallback", str2);
        C1GZI c1gzi = (C1GZI) this.LJ.LIZ(C1GZI.class);
        if (c1gzi != null) {
            c1gzi.LJIILLIIL();
            c1gzi.LJIJJ();
        }
        C0WC6.LIZ(jSONObject, abstractC20310814Sp.getFormatData());
        C1GZI c1gzi2 = (C1GZI) this.LJ.LIZ(C1GZI.class);
        if (c1gzi2 != null) {
            C0WC6.LIZ(jSONObject, new C1GZN(c1gzi2.LJIIZILJ().b, "original_", null, 4).getFormatData());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject2 != null) {
            C0WC6.LIZ(jSONObject4, jSONObject2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObject3 != null) {
            C0WC6.LIZ(jSONObject5, jSONObject3);
        }
        iTTLiveWebViewMonitorHelperLJJIIJZLJL.LJ(null, url, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
        LJJIIJZLJL().LIZJ(null);
    }
}
