package com.tt.miniapp.report.pagetimeline;

import X.C0IX7;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RouteIdData {
    public String appId;
    public final Lazy collectEvent$delegate;
    public boolean curInForeground;
    public JSONArray data;
    public final AtomicBoolean enableReportLaunchFp;
    public boolean enableReportLaunchLcp;
    public final ArrayList<JsRuntime.JsFileResult> firstExecuteXPluginService;
    public long firstExistTime;
    public long firstPauseTime;
    public final ArrayList<C0IX7> firstReadXPlugin;
    public String firstVideoId;
    public boolean hasDestroyed;
    public boolean hasEnterBackground;
    public boolean hasFirstExitReport;
    public boolean hasFirstPopupReport;
    public boolean hasFirstSendRoute;
    public boolean hasReportLaunchLcp;
    public boolean hasReportLcp;
    public boolean isCollectEnd;
    public boolean isLoadFailed;
    public boolean isResume;
    public long lastChangeTimestamp;
    public long lastResumeTime;
    public int launchRouteCount;
    public String launchRouteId;
    public final GroupConfig lcpTimeoutGroup;
    public HashSet<String> nativeComponentList;
    public boolean needReportXPluginFirstLoadInfo;
    public int pauseCount;
    public final GroupConfig readyTimeoutGroup;
    public RenderType renderType;
    public Long renderViewReadyTimestamp;
    public final LinkedList<Pair<Integer, JSONObject>> reportCacheList;
    public final String routeId;
    public String routePath;
    public long routeStartTime;
    public final LinkedHashMap<String, String> routeToPageMap;
    public RouteType routeType;
    public long stayDuration;
    public List<PageTimeline.WebRewriteApiRecord> webRewriteApiRecords;

    public final HashSet<String> getNativeComponentList() {
        return this.nativeComponentList;
    }

    public final List<PageTimeline.WebRewriteApiRecord> getWebRewriteApiRecords() {
        return this.webRewriteApiRecords;
    }

    public final HashMap<String, CollectData> getCollectEvent() {
        return (HashMap) this.collectEvent$delegate.getValue();
    }

    public final boolean isLaunchRoute() {
        if (!Intrinsics.areEqual(this.routeType, RouteType.ColdBoot.INSTANCE) && !Intrinsics.areEqual(this.routeType, RouteType.WarmBoot.INSTANCE) && !Intrinsics.areEqual(this.routeType, RouteType.History.INSTANCE)) {
            return false;
        }
        return true;
    }

    public final void setWebRewriteApiRecords(List<PageTimeline.WebRewriteApiRecord> list) {
        this.webRewriteApiRecords = list;
    }

    public final void setNativeComponentList(HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.nativeComponentList = hashSet;
    }

    public RouteIdData(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.routeId = routeId;
        BdpTask.Companion companion = BdpTask.Companion;
        this.readyTimeoutGroup = companion.produceGroup();
        this.lcpTimeoutGroup = companion.produceGroup();
        this.appId = "";
        this.data = new JSONArray();
        this.reportCacheList = new LinkedList<>();
        this.curInForeground = true;
        this.firstVideoId = "";
        this.routeToPageMap = new LinkedHashMap<>();
        this.collectEvent$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(609));
        this.enableReportLaunchFp = new AtomicBoolean(false);
        this.launchRouteId = "";
        this.launchRouteCount = 1;
        this.routePath = "";
        this.firstReadXPlugin = new ArrayList<>();
        this.firstExecuteXPluginService = new ArrayList<>();
        this.nativeComponentList = new HashSet<>();
    }

    public final void putCollectEvent(String name, JSONObject obj) {
        CollectData collectData;
        String strOptString;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(obj, "obj");
        synchronized (getCollectEvent()) {
            collectData = getCollectEvent().get(name);
            if (collectData == null) {
                collectData = new CollectData(new JSONArray());
                getCollectEvent().put(name, collectData);
            }
        }
        JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(obj));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("common");
        jSONObject.remove("collectName");
        jSONObject.remove("common");
        collectData.jsonArr.put(jSONObject);
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    collectData.commonObj.put(next, jSONObjectOptJSONObject.get(next));
                }
            }
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("na_diagnose_type")) != null && strOptString.length() > 0) {
                collectData.needFlushData = true;
            }
        }
    }
}
