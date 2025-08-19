package com.bytedance.android.monitorV2.webview;

import X.C1103410ei8;
import X.C1546900qFR;
import X.C1552330qOC;
import X.C1905120zZD;
import X.C1GVW;
import X.C1GWA;
import X.C1GX9;
import X.C1GYC;
import X.C1GYT;
import X.C2337701GVx;
import X.C2338421GYr;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.util.ActivityUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.util.NavigationUtil;
import com.bytedance.android.monitorV2.util.TouchUtil;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.service.IWebNavigationInfoCollector;
import com.bytedance.android.monitorV2.webview.ttweb.TTUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class NavigationDataManager {
    public static final Lazy<IWebNavigationInfoCollector> LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(78));
    public final WebViewDataManager LIZ;
    public String LIZIZ;
    public final long LIZJ;
    public String LIZLLL;
    public JSONObject LJ;
    public boolean LJFF;
    public final C1GWA LJI;
    public ContainerBase LJII;
    public ContainerInfo LJIIIIZZ;
    public final C1546900qFR LJIIIZ;
    public final C1GX9 LJIIJ;
    public volatile String LJIIJJI;
    public BidInfo.BidConfig LJIIL;
    public volatile boolean LJIILIIL;
    public final Function3<String, BidInfo.BidConfig, String, Unit> LJIILJJIL;
    public final String LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public long LJIJI;
    public volatile boolean LJIJJ;
    public final String LJIJJLI;
    public final int LJIL;
    public final C2337701GVx LJJ;
    public final C1GYC LJJI;
    public final C1552330qOC LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public int LJJIIJ;
    public Function1<? super JSONObject, Unit> LJJIIJZLJL;
    public final Lazy LJJIIZ;

    public final CommonEvent LIZJ() {
        return (CommonEvent) this.LJJIIZ.getValue();
    }

    public final void LJIIIZ() {
        LIZJ().LJII = this.LJII;
        LIZJ().LJIILLIIL = this.LJIIIIZZ;
        LIZJ().LJII(this.LJI);
        this.LJJI.LIZ = this.LJJ.LJFF;
        LIZJ().LJIILL = this.LJJI;
        LIZJ().LIZLLL();
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jsonObject;
        JSONObject jsonObject2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("nativeBase", LIZJ().getNativeBase().toJsonObject());
        BaseNativeInfo nativeInfo = LIZJ().getNativeInfo();
        JSONObject jsonObject3 = null;
        if (nativeInfo != null) {
            jsonObject = nativeInfo.toJsonObject();
        } else {
            jsonObject = null;
        }
        jSONObject.put("nativeInfo", jsonObject);
        jSONObject.put("jsInfo", LIZJ().LJIIZILJ);
        jSONObject.put("jsBase", LIZJ().LJI);
        ContainerInfo containerInfo = LIZJ().LJIILLIIL;
        if (containerInfo != null) {
            jsonObject2 = containerInfo.toJsonObject();
        } else {
            jsonObject2 = null;
        }
        jSONObject.put("containerInfo", jsonObject2);
        ContainerBase containerBase = LIZJ().LJII;
        if (containerBase != null) {
            jsonObject3 = containerBase.toJsonObject();
        }
        jSONObject.put("containerBase", jsonObject3);
        return jSONObject;
    }

    public final void LIZLLL() {
        if (this.LIZIZ == null || this.LJIJJ) {
            return;
        }
        this.LJIJJ = true;
        C2337701GVx c2337701GVx = this.LJJ;
        c2337701GVx.getClass();
        c2337701GVx.LJIIJJI = System.currentTimeMillis();
        LJIIIZ();
        MonitorLog.i("NavigationDataManager", "clearNavigationData");
        LJIIIIZZ();
        LJIIIZ();
        this.LJIIJ.LIZJ(LIZJ());
        IWebNavigationInfoCollector iWebNavigationInfoCollectorLIZ = C1GYT.LIZ();
        if (iWebNavigationInfoCollectorLIZ != null) {
            iWebNavigationInfoCollectorLIZ.onEventEnqueue(LIZJ());
        }
        this.LJIIJ.LIZIZ.LIZLLL();
        this.LJJIIJZLJL = null;
    }

    public final void LJIIIIZZ() {
        Long lValueOf;
        Long lValueOf2;
        boolean z;
        C1905120zZD c1905120zZD;
        WebViewDataManager webViewDataManager = this.LIZ;
        webViewDataManager.getClass();
        JSONObject jSONObject = new JSONObject();
        C2338421GYr c2338421GYr = webViewDataManager.LJIIJ.get(WebViewLifeState.ATTACHED);
        Long lValueOf3 = null;
        if (c2338421GYr != null) {
            lValueOf = Long.valueOf(c2338421GYr.LIZ);
        } else {
            lValueOf = null;
        }
        JsonUtils.safePut(jSONObject, "attach_ts", lValueOf);
        C2338421GYr c2338421GYr2 = webViewDataManager.LJIIJ.get(WebViewLifeState.DETACHED);
        if (c2338421GYr2 != null) {
            lValueOf2 = Long.valueOf(c2338421GYr2.LIZ);
        } else {
            lValueOf2 = null;
        }
        JsonUtils.safePut(jSONObject, "detach_ts", lValueOf2);
        C2338421GYr c2338421GYr3 = webViewDataManager.LJIIJ.get(WebViewLifeState.CREATED);
        if (c2338421GYr3 != null) {
            lValueOf3 = Long.valueOf(c2338421GYr3.LIZ);
        }
        JsonUtils.safePut(jSONObject, "container_init_ts", lValueOf3);
        boolean z2 = false;
        if (webViewDataManager.LJIIJJI > 1) {
            z = true;
        } else {
            z = false;
        }
        JsonUtils.safePut(jSONObject, "container_reuse", Boolean.valueOf(z));
        JsonUtils.safePut(jSONObject, "web_version", webViewDataManager.LJIILL);
        C1GWA c1gwa = this.LJI;
        c1gwa.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JsonUtils.safePut(c1gwa.LIZJ, next, JsonUtils.safeOptObj(jSONObject, next));
        }
        C1GWA c1gwa2 = this.LJI;
        c1gwa2.containerType = this.LJIILL;
        c1gwa2.LIZIZ = this.LJIILLIIL;
        c1gwa2.url = this.LIZIZ;
        c1gwa2.clickStart = TouchUtil.getLastTouchTime();
        C1GWA c1gwa3 = this.LJI;
        c1gwa3.LIZ = this.LJIJI;
        c1gwa3.navigationId = this.LJIJJLI;
        JSONObject jSONObject2 = new JSONObject();
        WebView webViewLIZLLL = this.LIZ.LIZLLL();
        if (webViewLIZLLL != null) {
            IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
            Intrinsics.checkNotNull(webViewMonitorHelper, "null cannot be cast to non-null type com.bytedance.android.monitorV2.webview.WebViewMonitorHelper");
            if (((WebViewMonitorHelper) webViewMonitorHelper).LJIILIIL() && TTUtils.LIZ(webViewLIZLLL)) {
                z2 = true;
            }
            jSONObject2.put("use_ttweb_hook", z2);
            jSONObject2.put("webview_type", this.LJIILLIIL);
        }
        c1gwa3.addContext(jSONObject2);
        WebView webViewLIZLLL2 = this.LIZ.LIZLLL();
        if (webViewLIZLLL2 != null) {
            C1GWA c1gwa4 = this.LJI;
            Context context = webViewLIZLLL2.getContext();
            c1gwa4.getClass();
            Activity activityByContext = ActivityUtil.getActivityByContext(context);
            if (activityByContext != null) {
                HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
                if (hybridMultiMonitor.LIZJ && (c1905120zZD = hybridMultiMonitor.LIZLLL) != null) {
                    c1905120zZD.LIZ(activityByContext);
                }
                c1gwa4.nativePage = activityByContext.getClass().getName();
            }
        }
    }

    public final void LJFF(CustomEvent customEvent) {
        Intrinsics.checkNotNullParameter(customEvent, "customEvent");
        this.LJIIJ.LIZJ(customEvent);
        IWebNavigationInfoCollector iWebNavigationInfoCollectorLIZ = C1GYT.LIZ();
        if (iWebNavigationInfoCollectorLIZ != null) {
            iWebNavigationInfoCollectorLIZ.onEventEnqueue(customEvent);
        }
    }

    public final void LIZ(JSONObject json) {
        long jLongValue;
        long jLongValue2;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(json, "json");
        C2337701GVx c2337701GVx = this.LJJ;
        c2337701GVx.getClass();
        c2337701GVx.LIZLLL = new JSONObject();
        c2337701GVx.LJ = new JSONObject();
        JsonUtils.deepCopy(c2337701GVx.LIZLLL, json.optJSONObject("jsBase"));
        JsonUtils.deepCopy(c2337701GVx.LJ, json.optJSONObject("jsInfo"));
        if (!this.LJIJJ) {
            LIZJ().LJI = json.optJSONObject("jsBase");
            LIZJ().LJIIZILJ = json.optJSONObject("jsInfo");
            JSONObject jSONObject = LIZJ().LJIIZILJ;
            if (jSONObject != null) {
                ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 131);
                C1103410ei8 c1103410ei8 = new C1103410ei8(jSONObject);
                Long lLIZJ = c1103410ei8.LIZJ(0L, "actual_fmp");
                if (lLIZJ != null) {
                    jLongValue = lLIZJ.longValue();
                } else {
                    jLongValue = 0;
                }
                this.LJJII = jLongValue;
                if (jLongValue == 0) {
                    Long lLIZJ2 = c1103410ei8.LIZJ(0L, "fmp");
                    if (lLIZJ2 != null) {
                        jLongValue = lLIZJ2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    this.LJJIII = jLongValue;
                }
                Long lLIZJ3 = c1103410ei8.LIZJ(0L, "timing.navigationStart");
                if (lLIZJ3 != null) {
                    jLongValue2 = lLIZJ3.longValue();
                } else {
                    jLongValue2 = 0;
                }
                if (jLongValue == 0 || jLongValue2 == 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = jLongValue2 + jLongValue;
                }
                aLambdaS935S0100000_51.invoke(Long.valueOf(jCurrentTimeMillis));
            }
            LIZJ().LIZLLL();
            JSONObject jSONObject2 = LIZJ().LJIIZILJ;
            if (jSONObject2 != null && jSONObject2.has("actual_fmp")) {
                this.LJIIIZ.LIZ(4);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("coverPerf ");
            sb.append(LIZJ().hashCode());
            MonitorLog.i("NavigationDataManager", StringBuilderCache.release(sb));
        }
    }

    public final boolean LJ(String str) {
        List listSplit$default;
        if (!this.LJIJ) {
            return false;
        }
        try {
            String host = Uri.parse(str).getHost();
            if (host != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) host, new String[]{"."}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            String strRelease = "";
            if (listSplit$default != null) {
                int size = listSplit$default.size();
                if (size >= 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) listSplit$default.get(size - 2));
                    sb.append('.');
                    sb.append((String) listSplit$default.get(size - 1));
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
                }
            }
            if (strRelease.length() > 0 && HybridMultiMonitor.getInstance().getHybridSettingManager().getHostWhiteSet().contains(strRelease)) {
                this.LJIJ = true;
                return true;
            }
            this.LJIJ = false;
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.nav4", "ishoswhili", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            this.LJIJ = false;
            return false;
        }
    }

    public NavigationDataManager(WebViewDataManager webViewDataManager) throws JSONException {
        ContainerInfo containerInfoByView;
        ContainerBase containerBaseByView;
        Intrinsics.checkNotNullParameter(webViewDataManager, "webViewDataManager");
        this.LIZ = webViewDataManager;
        this.LIZJ = System.currentTimeMillis();
        this.LIZLLL = "";
        this.LJ = new JSONObject();
        C1GWA c1gwa = new C1GWA();
        this.LJI = c1gwa;
        this.LJIIIZ = new C1546900qFR(c1gwa);
        this.LJIIJ = new C1GX9(this);
        String DEFAULT = BidInfo.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.LJIIJJI = DEFAULT;
        this.LJIIL = new BidInfo.BidConfig(BidInfo.DEFAULT);
        this.LJIILJJIL = new ALambdaS1033S0100000_51(this, 6);
        this.LJIILL = "web";
        this.LJIILLIIL = "web";
        this.LJIJ = true;
        this.LJIJJLI = NavigationUtil.generateID();
        this.LJIL = 15;
        this.LJJ = new C2337701GVx(c1gwa);
        this.LJJI = new C1GYC();
        this.LJJIFFI = new C1552330qOC(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"res_loader_perf_template", "res_loader_perf", "jsbPerf"}));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 154));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildNewNavigation cache new url : ");
        sb.append(this.LIZIZ);
        MonitorLog.d("NavigationDataManager", StringBuilderCache.release(sb));
        try {
            WebView webViewLIZLLL = webViewDataManager.LIZLLL();
            if (webViewLIZLLL != null) {
                if (TTWebSdk.isTTWebView(webViewLIZLLL)) {
                    this.LJIILLIIL = "ttweb";
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web18", "isttwev", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Map map = MapsKt__MapsKt.toMap(this.LIZ.LJIILJJIL);
        for (String str : map.keySet()) {
            Integer num = (Integer) map.get(str);
            if (num != null) {
                JsonUtils.safePut(this.LJI.LIZLLL, str, Integer.valueOf(num.intValue()));
            }
        }
        WebView webViewLIZLLL2 = this.LIZ.LIZLLL();
        ContainerInfo containerInfo = null;
        this.LJII = (webViewLIZLLL2 == null || (containerBaseByView = ContainerDataCache.INSTANCE.getContainerBaseByView(webViewLIZLLL2)) == null) ? null : containerBaseByView;
        WebView webViewLIZLLL3 = this.LIZ.LIZLLL();
        if (webViewLIZLLL3 != null && (containerInfoByView = ContainerDataCache.INSTANCE.getContainerInfoByView(webViewLIZLLL3)) != null) {
            containerInfo = containerInfoByView;
        }
        this.LJIIIIZZ = containerInfo;
        LJIIIIZZ();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationDataManager(WebViewDataManager webViewDataManager, String url) {
        this(webViewDataManager);
        Intrinsics.checkNotNullParameter(webViewDataManager, "webViewDataManager");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZIZ = url;
        this.LJI.url = url;
    }

    public final void LJI(String str, JSONObject jSONObject) {
        String str2;
        if (str != null) {
            CommonEvent commonEvent = new CommonEvent(str);
            commonEvent.LIZIZ();
            Map<String, Object> map = commonEvent.LJ;
            IWebViewMonitorHelper.Config configLIZJ = this.LIZ.LIZJ();
            if (configLIZJ != null) {
                str2 = configLIZJ.LJI;
            } else {
                str2 = null;
            }
            map.put("config_bid", str2);
            commonEvent.LJII(this.LJI);
            commonEvent.LJIIZILJ = JsonUtils.safeOptJsonObj(jSONObject, "jsInfo");
            commonEvent.LJI = JsonUtils.safeOptJsonObj(jSONObject, "jsBase");
            this.LJIIJ.LIZJ(commonEvent);
            IWebNavigationInfoCollector iWebNavigationInfoCollectorLIZ = C1GYT.LIZ();
            if (iWebNavigationInfoCollectorLIZ != null) {
                iWebNavigationInfoCollectorLIZ.onEventEnqueue(commonEvent);
            }
            this.LJIIIZ.LIZIZ(commonEvent);
            this.LJIIIZ.LIZJ(commonEvent, 0, "");
        }
        this.LJJ.LIZ(str);
    }

    public final void LJII(CommonEvent event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual("blank", event.getEventType())) {
            JsonUtils.safePut(jSONObject, "enter_page_time", this.LIZJ);
        }
        event.LJII(this.LJI);
        String eventType = event.getEventType();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        event.LJIILL = new C1GVW(eventType, jSONObject);
        this.LJIIJ.LIZJ(event);
        IWebNavigationInfoCollector iWebNavigationInfoCollectorLIZ = C1GYT.LIZ();
        if (iWebNavigationInfoCollectorLIZ != null) {
            iWebNavigationInfoCollectorLIZ.onEventEnqueue(event);
        }
        this.LJIIIZ.LIZIZ(event);
        this.LJJ.LIZ(event.getEventType());
        this.LJJIFFI.LIZ(event);
    }
}
