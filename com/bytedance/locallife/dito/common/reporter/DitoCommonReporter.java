package com.bytedance.locallife.dito.common.reporter;

import X.AbstractC1913470zmg;
import X.C1507350pDe;
import X.C16O2;
import X.C1906390zbG;
import X.C1909880zgt;
import X.C1910160zhL;
import X.C1912680zlP;
import X.C1913300zmP;
import X.C1913500zmj;
import X.C1913680zn1;
import X.InterfaceC1293750jf8;
import X.InterfaceC1906730zbo;
import X.InterfaceC1912690zlQ;
import X.InterfaceC1913620zmv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.log.ReportType;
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
public final class DitoCommonReporter extends AbstractC1913470zmg {
    public static final DitoCommonReporter LIZ = new DitoCommonReporter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(236));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(237));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(239));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(238));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(235));

    public static boolean LJIIL() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static final class CheckException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LJFF(JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZJ("dito_decode_diff", params);
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LJI(JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZJ("dito_decode_result", params);
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LJIIJJI(C1913500zmj error) {
        Intrinsics.checkNotNullParameter(error, "error");
        super.LJIIJJI(error);
        Dito dito = Dito.LIZ;
        InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
        if (interfaceC1906730zboLJFF != null) {
            ((C1913300zmP) interfaceC1906730zboLJFF).LIZIZ();
        }
    }

    @Override // X.AbstractC1913470zmg
    public final boolean LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual(eventName, "dito_page_parse_cost")) {
            return ((Boolean) LIZLLL.getValue()).booleanValue();
        }
        if (Intrinsics.areEqual(eventName, "lynx_model_decode_cost")) {
            return ((Boolean) LJ.getValue()).booleanValue();
        }
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    @Override // X.AbstractC1913470zmg
    public final void LJIIIIZZ(C1913500zmj error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.LIZ.LIZIZ().compareTo(ReportType.WARNING) <= 0) {
            return;
        }
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("dito_exception", error.LIZJ);
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LJII(C1913500zmj error) {
        StackTraceElement[] stackTrace;
        Intrinsics.checkNotNullParameter(error, "error");
        Dito dito = Dito.LIZ;
        Intrinsics.checkNotNullParameter(dito, "<this>");
        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL = C1912680zlP.LIZLLL(dito);
        if (interfaceC1912690zlQLIZLLL != null) {
            interfaceC1912690zlQLIZLLL.LIZIZ();
            C1507350pDe c1507350pDe = C1507350pDe.LIZ;
            if (c1507350pDe != null) {
                for (String str : error.LIZJ.keySet()) {
                    c1507350pDe.LIZ(str, error.LIZJ.get(str));
                }
                c1507350pDe.LIZ("EventName", "dito");
                c1507350pDe.LIZ("event", "dito");
                String str2 = error.LIZJ.get("dito_page_entity_id");
                if (str2 == null) {
                    str2 = "";
                }
                c1507350pDe.LIZ("dito_page_entity_id", str2);
                CheckException checkException = new CheckException(error.LIZ.getType());
                Throwable th = error.LIZLLL;
                if (th != null && (stackTrace = th.getStackTrace()) != null) {
                    checkException.setStackTrace(stackTrace);
                }
                c1507350pDe.LIZIZ(checkException, error.LIZ.getType(), error.LIZJ);
                c1507350pDe.LIZLLL("EventName");
                c1507350pDe.LIZLLL("event");
                Iterator<T> it = error.LIZJ.keySet().iterator();
                while (it.hasNext()) {
                    c1507350pDe.LIZLLL((String) it.next());
                }
            }
        }
        if (LJIIL()) {
            Dito dito2 = Dito.LIZ;
            InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
            if (interfaceC1293750jf8LJII != null) {
                ((C1906390zbG) interfaceC1293750jf8LJII).LIZ("dito_exception", new JSONObject(error.LIZJ), null);
            }
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LIZIZ(DitoViewModel ditoViewModel, C1909880zgt ditoParams) {
        InterfaceC1293750jf8 interfaceC1293750jf8LJII;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dito_scene", ditoParams.LIZ), TuplesKt.to("dito_biz_code", String.valueOf(ditoParams.LJIIJJI.get("dito_biz_code"))));
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII2 = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII2 != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII2).LIZIZ("dito_page_create", mapMutableMapOf);
        }
        if (LJIIL() && (interfaceC1293750jf8LJII = C1912680zlP.LJII()) != null) {
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZ("dito_page_create", new JSONObject(mapMutableMapOf), null);
        }
    }

    public final void LJIILIIL(InterfaceC1913620zmv pageKey, C16O2 c16o2) throws JSONException {
        boolean z;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII != null) {
            JSONObject jSONObject = new JSONObject();
            if (c16o2 != null) {
                z = true;
            } else {
                z = false;
            }
            try {
                jSONObject.put("is_hit", z);
                jSONObject.put("page_key", pageKey.LIZ());
                if (c16o2 != null) {
                    lValueOf = Long.valueOf(System.currentTimeMillis() - c16o2.LIZJ);
                } else {
                    lValueOf = null;
                }
                jSONObject.put("cache_time", lValueOf);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.rep7.dit18", "rcaditpagusa", "java/lang/Exception", ProfileManager.VERSION);
            }
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZJ("dito_cache_page_usage", jSONObject);
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LIZJ(DitoFragment ditoFragment, C1909880zgt ditoParams) {
        int iIntValue;
        Map<String, String> mapEmptyMap;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Intrinsics.checkNotNullParameter(ditoFragment, "ditoFragment");
        try {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LOADING", "SUCCESS", "FAILED"});
            Pair<Integer, Integer> value = ditoFragment.PV().LJJLL().getValue();
            if (value != null) {
                iIntValue = value.getFirst().intValue();
            } else {
                iIntValue = 0;
            }
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("dito_scene", ditoParams.LIZ), TuplesKt.to("dito_biz_code", String.valueOf(ditoParams.LJIIJJI.get("dito_biz_code"))), TuplesKt.to("page_status", (String) listListOf.get(iIntValue)), TuplesKt.to("lifecycle_time", Long.valueOf(System.currentTimeMillis() - ditoFragment.d)));
            DitoPageInfo ditoPageInfo = ditoFragment.eW().f;
            if (ditoPageInfo == null || (mapEmptyMap = ditoPageInfo.getGlobalTrackParamsStrMap()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            JSONObject jSONObject = new JSONObject(MapsKt__MapsKt.plus(mapMapOf, mapEmptyMap));
            Dito dito = Dito.LIZ;
            InterfaceC1293750jf8 interfaceC1293750jf8LJII2 = C1912680zlP.LJII();
            if (interfaceC1293750jf8LJII2 != null) {
                ((C1906390zbG) interfaceC1293750jf8LJII2).LIZJ("dito_page_destroy", jSONObject);
            }
            LIZ.getClass();
            if (LJIIL() && (interfaceC1293750jf8LJII = C1912680zlP.LJII()) != null) {
                ((C1906390zbG) interfaceC1293750jf8LJII).LIZ("dito_page_destroy", jSONObject, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.rep7.dit18", "ditpagdesr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LIZLLL(String str, String str2, DitoPageInfo ditoPageInfo) {
        InterfaceC1293750jf8 interfaceC1293750jf8LJII;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("dito_scene", str), TuplesKt.to("dito_biz_code", str2), TuplesKt.to("dito_instance_id", ditoPageInfo.getId()), TuplesKt.to("dito_page_key", ditoPageInfo.getPageKey()), TuplesKt.to("dito_page_name", ditoPageInfo.getName()));
        Map<String, String> globalTrackParamsStrMap = ditoPageInfo.getGlobalTrackParamsStrMap();
        if (globalTrackParamsStrMap == null) {
            globalTrackParamsStrMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, String> mapPlus = MapsKt__MapsKt.plus(mapMapOf, globalTrackParamsStrMap);
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII2 = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII2 != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII2).LIZIZ("dito_page_will_show", mapPlus);
        }
        if (LJIIL() && (interfaceC1293750jf8LJII = C1912680zlP.LJII()) != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZ("dito_page_will_show", new JSONObject(mapPlus), null);
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LJIIJ(Map<String, Integer> params, String str, DitoPageInfo ditoPageInfo) throws JSONException {
        String id;
        String pageKey;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.isEmpty()) {
            JSONObject jSONObjectLJI = C1910160zhL.LJI(params);
            String name = null;
            if (ditoPageInfo != null) {
                try {
                    id = ditoPageInfo.getId();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.rep7.dit18", "reportViewCreateCountEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                id = null;
            }
            jSONObjectLJI.put("dito_instance_id", id);
            if (ditoPageInfo != null) {
                pageKey = ditoPageInfo.getPageKey();
            } else {
                pageKey = null;
            }
            jSONObjectLJI.put("dito_page_key", pageKey);
            if (ditoPageInfo != null) {
                name = ditoPageInfo.getName();
            }
            jSONObjectLJI.put("dito_page_name", name);
            jSONObjectLJI.put("dito_scene", str);
            Dito dito = Dito.LIZ;
            InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
            if (interfaceC1293750jf8LJII != null) {
                ((C1906390zbG) interfaceC1293750jf8LJII).LIZJ("dito_view_create_count", jSONObjectLJI);
            }
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LJIIIZ(String eventName, Map<String, String> params, Object obj, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIIIZ(eventName, params, obj, ditoViewModel);
        if (!LIZ(eventName)) {
            return;
        }
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ(eventName, params);
        }
    }

    @Override // X.AbstractC1913470zmg
    public final void LJ(Map category, Map metrics, C1913680zn1 stats, DitoViewModel ditoViewModel) {
        InterfaceC1293750jf8 interfaceC1293750jf8LJII;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(stats, "stats");
        super.LJ(category, metrics, stats, ditoViewModel);
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII2 = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII2 != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII2).LIZ("dito_component_statics", new JSONObject(category), new JSONObject(metrics));
        }
        if (((Boolean) LIZIZ.getValue()).booleanValue() && (interfaceC1293750jf8LJII = C1912680zlP.LJII()) != null) {
            Map mapPlus = MapsKt__MapsKt.plus(category, metrics);
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapPlus.size()));
            for (Map.Entry entry : mapPlus.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("dito_component_statics", linkedHashMap);
        }
    }
}
