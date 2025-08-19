package com.bytedance.ies.ugc.aweme.dito;

import X.AbstractC1913480zmh;
import X.C1002310c54;
import X.C16O1;
import X.C1909870zgs;
import X.C1913510zmk;
import X.C1913670zn0;
import X.InterfaceC1913610zmu;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.log.ReportType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class AwemeDitoReporter extends AbstractC1913480zmh {
    public static final AwemeDitoReporter LIZ = new AwemeDitoReporter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(117));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(120));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(119));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(116));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(118));

    public static boolean LJIIJJI() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static final class CheckException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Override // X.AbstractC1913480zmh
    public final void LJFF(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1002310c54.LIZLLL("dito_decode_diff", params);
    }

    @Override // X.AbstractC1913480zmh
    public final void LJI(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1002310c54.LIZLLL("dito_decode_result", params);
    }

    @Override // X.AbstractC1913480zmh
    public final void LJIIJ(C1913510zmk error) {
        Intrinsics.checkNotNullParameter(error, "error");
        super.LJIIJ(error);
    }

    @Override // X.AbstractC1913480zmh
    public final void LJIIIZ(C1913510zmk error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.LIZ.LIZIZ().compareTo(ReportType.WARNING) <= 0) {
            return;
        }
        C1002310c54.LIZJ("dito_exception", error.LIZJ);
    }

    @Override // X.AbstractC1913480zmh
    public final boolean LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual(eventName, "dito_page_parse_cost")) {
            return ((Boolean) LIZJ.getValue()).booleanValue();
        }
        if (Intrinsics.areEqual(eventName, "lynx_model_decode_cost")) {
            return ((Boolean) LIZLLL.getValue()).booleanValue();
        }
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    @Override // X.AbstractC1913480zmh
    public final void LJIIIIZZ(C1913510zmk error) {
        StackTraceElement[] stackTrace;
        Intrinsics.checkNotNullParameter(error, "error");
        for (String str : error.LIZJ.keySet()) {
            Npth.addTag(str, error.LIZJ.get(str));
        }
        Npth.addTag("EventName", "dito");
        Npth.addTag("event", "dito");
        String str2 = error.LIZJ.get("dito_page_entity_id");
        if (str2 == null) {
            str2 = "";
        }
        Npth.addTag("dito_page_entity_id", str2);
        CheckException checkException = new CheckException(error.LIZ.getType());
        Throwable th = error.LIZLLL;
        if (th != null && (stackTrace = th.getStackTrace()) != null) {
            checkException.setStackTrace(stackTrace);
        }
        Ensure.ensureNotReachHere(checkException, error.LIZ.getType(), error.LIZJ);
        Npth.removeTag("EventName");
        Npth.removeTag("event");
        Iterator<T> it = error.LIZJ.keySet().iterator();
        while (it.hasNext()) {
            Npth.removeTag((String) it.next());
        }
        if (LJIIJJI()) {
            ApmAgent.monitorEvent("dito_exception", new JSONObject(error.LIZJ), null, null);
        }
    }

    @Override // X.AbstractC1913480zmh
    public final void LIZIZ(DitoViewModel ditoViewModel, C1909870zgs ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dito_scene", ditoParams.LIZ), TuplesKt.to("dito_biz_code", String.valueOf(ditoParams.LJIIJJI.get("dito_biz_code"))));
        C1002310c54.LIZJ("dito_page_create", mapMutableMapOf);
        if (LJIIJJI()) {
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            ApmAgent.monitorEvent("dito_page_create", new JSONObject(mapMutableMapOf), null, null);
        }
    }

    public final void LJIIL(InterfaceC1913610zmu pageKey, C16O1 c16o1) throws JSONException {
        boolean z;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        JSONObject jSONObject = new JSONObject();
        if (c16o1 != null) {
            z = true;
        } else {
            z = false;
        }
        try {
            jSONObject.put("is_hit", z);
            jSONObject.put("page_key", pageKey.LIZ());
            if (c16o1 != null) {
                lValueOf = Long.valueOf(System.currentTimeMillis() - c16o1.LIZJ);
            } else {
                lValueOf = null;
            }
            jSONObject.put("cache_time", lValueOf);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.awe55", "rcaditpagusa", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1002310c54.LIZLLL("dito_cache_page_usage", jSONObject);
    }

    @Override // X.AbstractC1913480zmh
    public final void LIZJ(DitoFragment ditoFragment, C1909870zgs ditoParams) {
        int iIntValue;
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Intrinsics.checkNotNullParameter(ditoFragment, "ditoFragment");
        try {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LOADING", "SUCCESS", "FAILED"});
            Pair<Integer, Integer> value = ditoFragment.OV().LJJLJLI().getValue();
            if (value != null) {
                iIntValue = value.getFirst().intValue();
            } else {
                iIntValue = 0;
            }
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("dito_scene", ditoParams.LIZ), TuplesKt.to("dito_biz_code", String.valueOf(ditoParams.LJIIJJI.get("dito_biz_code"))), TuplesKt.to("page_status", (String) listListOf.get(iIntValue)), TuplesKt.to("lifecycle_time", Long.valueOf(System.currentTimeMillis() - ditoFragment.d)));
            DitoPageInfo ditoPageInfo = ditoFragment.cW().f;
            if (ditoPageInfo == null || (mapEmptyMap = ditoPageInfo.getGlobalTrackParamsStrMap()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            JSONObject jSONObject = new JSONObject(MapsKt__MapsKt.plus(mapMapOf, mapEmptyMap));
            C1002310c54.LIZLLL("dito_page_destroy", jSONObject);
            LIZ.getClass();
            if (LJIIJJI()) {
                ApmAgent.monitorEvent("dito_page_destroy", jSONObject, null, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.awe55", "ditpagdesr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC1913480zmh
    public final void LIZLLL(String str, String str2, DitoPageInfo ditoPageInfo) {
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("dito_scene", str), TuplesKt.to("dito_biz_code", str2), TuplesKt.to("dito_instance_id", ditoPageInfo.getId()), TuplesKt.to("dito_page_key", ditoPageInfo.getPageKey()), TuplesKt.to("dito_page_name", ditoPageInfo.getName()));
        Map<String, String> globalTrackParamsStrMap = ditoPageInfo.getGlobalTrackParamsStrMap();
        if (globalTrackParamsStrMap == null) {
            globalTrackParamsStrMap = MapsKt__MapsKt.emptyMap();
        }
        Map mapPlus = MapsKt__MapsKt.plus(mapMapOf, globalTrackParamsStrMap);
        C1002310c54.LIZJ("dito_page_will_show", mapPlus);
        if (LJIIJJI()) {
            ApmAgent.monitorEvent("dito_page_will_show", new JSONObject(mapPlus), null, null);
        }
    }

    @Override // X.AbstractC1913480zmh
    public final void LJII(String eventName, Map<String, String> params, Object obj, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJII(eventName, params, obj, ditoViewModel);
        if (!LIZ(eventName)) {
            return;
        }
        C1002310c54.LIZJ(eventName, params);
    }

    @Override // X.AbstractC1913480zmh
    public final void LJ(Map category, Map metrics, C1913670zn0 stats, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(stats, "stats");
        super.LJ(category, metrics, stats, ditoViewModel);
        ApmAgent.monitorEvent("dito_component_statics", new JSONObject(category), new JSONObject(metrics), null);
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            Map mapPlus = MapsKt__MapsKt.plus(category, metrics);
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapPlus.size()));
            for (Map.Entry entry : mapPlus.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            C1002310c54.LIZJ("dito_component_statics", linkedHashMap);
        }
    }
}
