package com.bytedance.locallife.aweme.groupon.guesslike.router;

import X.C1001660c41;
import X.C319820CYv;
import X.C967810bBQ;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.service.schema.IParam;
import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.locallife.aweme.groupon.api.IGuessLikeSaasSchemaHandleService;
import com.bytedance.locallife.aweme.groupon.experiment.LifeMallFeedsLynxTemplatePreloadExp;
import com.bytedance.locallife.aweme.groupon.guesslike.router.GuessLikeSaasRouterInterceptor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.TriggerAction;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class GuessLikeSaasRouterInterceptor implements IGuessLikeSaasSchemaHandleService {
    public static volatile GuessLikeSaasRouterInterceptor LIZIZ;
    public final C1001660c41 LIZ = new ISchemaInterceptor() { // from class: X.0c41
        public String LIZ = "";
        public boolean LIZIZ = true;

        @Override // com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
        public final String errorMessage() {
            return "ERROR";
        }

        @Override // com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
        public final String getName() {
            return "Guess_Like_Saas";
        }

        @Override // com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
        public final boolean convert(ISchemaMutableData schemaData) {
            Object obj;
            String str;
            Integer num;
            Intrinsics.checkNotNullParameter(schemaData, "schemaData");
            GuessLikeSaasRouterInterceptor guessLikeSaasRouterInterceptor = this.LIZJ;
            try {
                String string = schemaData.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C353401Ir.LIZ.getClass();
                C01KT c01ktLIZ = C353401Ir.LIZ(string);
                if (c01ktLIZ == null) {
                    return true;
                }
                String strLIZ = C500380Jd3.LIZ();
                Map<String, Object> mapEmptyMap = c01ktLIZ.LIZ;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Map mutableMap = MapsKt__MapsKt.toMutableMap(mapEmptyMap);
                mutableMap.put("session_id", strLIZ);
                Uri value = new UrlParam(schemaData, "url").getValue();
                if (value == null) {
                    return true;
                }
                final Uri uriBuild = value.buildUpon().appendQueryParameter("life_mall_extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mutableMap))).build();
                C422801dv c422801dv = C422801dv.LIZ;
                Map<String, Object> map = c01ktLIZ.LIZ;
                if (map != null) {
                    obj = map.get(Scene.SCENE_SERVICE);
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                try {
                    C422801dv.LIZ.getClass();
                    Map<C423701e4, Object> map2 = C422801dv.LIZJ;
                    if (map2.containsKey(new C423701e4(str, "enable_prefetch_data"))) {
                        Object obj2 = ((LinkedHashMap) map2).get(new C423701e4(str, "enable_prefetch_data"));
                        if (!(obj2 instanceof Integer)) {
                            obj2 = null;
                        }
                        num = (Integer) obj2;
                    } else {
                        JsonElement jsonElementLIZ = C422801dv.LIZ(str, "enable_prefetch_data");
                        if (jsonElementLIZ != null) {
                            Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0c42
                            }.getType());
                            if (!(objFromJson instanceof Integer)) {
                                objFromJson = null;
                            }
                            num = (Integer) objFromJson;
                        } else {
                            num = null;
                        }
                        map2.put(new C423701e4(str, "enable_prefetch_data"), num);
                    }
                    if (num != null && num.intValue() == 1) {
                        if (schemaData.getUrl().getQueryParameter("disable_auto_expose") != null) {
                            Intrinsics.checkNotNull(uriBuild);
                            guessLikeSaasRouterInterceptor.getClass();
                            GuessLikeSaasRouterInterceptor.LIZIZ(uriBuild, mutableMap);
                            this.LIZIZ = false;
                        } else if (this.LIZIZ && !Intrinsics.areEqual(this.LIZ, string)) {
                            this.LIZ = string;
                            Intrinsics.checkNotNull(uriBuild);
                            guessLikeSaasRouterInterceptor.getClass();
                            GuessLikeSaasRouterInterceptor.LIZIZ(uriBuild, mutableMap);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.ro.GuessLikeSaasRouterInterceptor$interceptor$1", "con1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                    } else {
                        throw new KotlinNothingValueException();
                    }
                }
                schemaData.addParam("url", new IParam() { // from class: X.0Ujq
                    @Override // com.bytedance.ies.bullet.service.schema.IParam
                    public final String valueToString() {
                        String string2 = uriBuild.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        return string2;
                    }
                }, true);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return true;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.ro.GuessLikeSaasRouterInterceptor$interceptor$1", "con1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return true;
            }
        }
    };

    public static GuessLikeSaasRouterInterceptor LIZ() {
        if (LIZIZ == null) {
            synchronized (GuessLikeSaasRouterInterceptor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GuessLikeSaasRouterInterceptor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.IGuessLikeSaasSchemaHandleService
    public final C1001660c41 getInterceptor() {
        return this.LIZ;
    }

    public static void LIZIZ(Uri uri, Map map) {
        List<C967810bBQ> listLIZJ;
        String str;
        JSONObject jSONObjectLIZJ;
        C319820CYv c319820CYv = (C319820CYv) LifeMallFeedsLynxTemplatePreloadExp.LIZ.getValue();
        if (c319820CYv != null) {
            listLIZJ = c319820CYv.LIZJ();
        } else {
            listLIZJ = null;
        }
        List<String> listLIZ = LifeMallFeedsLynxTemplatePreloadExp.LIZ(listLIZJ, TriggerAction.COLD_START);
        if (listLIZ != null) {
            for (String str2 : listLIZ) {
                if (str2 != null) {
                    PreloadV2.LIZ.getClass();
                    PreloadV2.LJFF(str2, "");
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str3 : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str3);
            if (queryParameter != null) {
                Intrinsics.checkNotNull(str3);
                linkedHashMap.put(str3, queryParameter);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        Object obj = linkedHashMap.get("trace_session_id");
        if ((obj instanceof String) && (str = (String) obj) != null && !linkedHashMap.containsKey("session_params") && (jSONObjectLIZJ = PoiServiceImpl.LLJJJJLIIL().LIZJ(str)) != null) {
            linkedHashMap.put("session_params", jSONObjectLIZJ);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GuessLikeSaasRouterInterceptor$prefetchData$1(linkedHashMap, null), 2, null);
    }
}
