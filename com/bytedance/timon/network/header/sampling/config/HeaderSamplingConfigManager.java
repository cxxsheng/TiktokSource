package com.bytedance.timon.network.header.sampling.config;

import X.C1243720iMR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon.network.api.model.BaseNetworkMatchConfig;
import com.bytedance.timon.network.api.model.PathMatchType;
import com.bytedance.timon.network.header.sampling.config.HeaderSamplingConfig;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timonbase.TMInjection;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public final class HeaderSamplingConfigManager {
    public static HeaderSamplingConfig LIZ;
    public static boolean LIZIZ;

    public static void LIZ(JsonObject jsonObject) {
        Object objCreateFailure;
        JsonElement jsonElement;
        if (LIZ == null && jsonObject != null && (jsonElement = jsonObject.get("http_sampling_enable")) != null && !jsonElement.getAsBoolean()) {
            return;
        }
        try {
            GsonBuilder gsonBuilderNewBuilder = TMInjection.LIZ().newBuilder();
            gsonBuilderNewBuilder.registerTypeAdapter(PathMatchType.class, new JsonDeserializer<PathMatchType>() { // from class: com.bytedance.timon.network.header.sampling.config.HeaderSamplingConfigManager$assignConfig$1$gson$1
                @Override // com.google.gson.JsonDeserializer
                public final PathMatchType deserialize(JsonElement jsonElement2, Type type, JsonDeserializationContext jsonDeserializationContext) {
                    for (PathMatchType pathMatchType : PathMatchType.values()) {
                        int matchType = pathMatchType.getMatchType();
                        if (jsonElement2 != null && matchType == jsonElement2.getAsInt()) {
                            return pathMatchType;
                        }
                    }
                    return PathMatchType.PathMatchTypeAllEqual;
                }
            });
            LIZ = (HeaderSamplingConfig) gsonBuilderNewBuilder.create().fromJson((JsonElement) jsonObject, HeaderSamplingConfig.class);
            LIZIZ = true;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.n.he.sampling.con1.HeaderSamplingConfigManager", "assignConfig", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1243720iMR.LIZLLL("Timon-net-monitor-", "Read  downgradeConfig failed", thM1869exceptionOrNullimpl);
        }
    }

    public static HeaderSamplingConfig.HeaderSamplingPathConfig LIZIZ(String str, String str2) {
        List<HeaderSamplingConfig.HeaderSamplingPathConfig> listEmptyList;
        HeaderSamplingConfig.Condition condition;
        NetworkComplianceBusinessService networkComplianceBusinessServiceLIZ = NetworkComplianceBusinessServiceImpl.LIZ();
        HeaderSamplingConfig headerSamplingConfig = LIZ;
        if (headerSamplingConfig == null || (condition = headerSamplingConfig.getCondition()) == null || (listEmptyList = condition.getPath()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        BaseNetworkMatchConfig baseNetworkMatchConfigLJII = networkComplianceBusinessServiceLIZ.LJII(str2, str, listEmptyList);
        if (!(baseNetworkMatchConfigLJII instanceof HeaderSamplingConfig.HeaderSamplingPathConfig)) {
            baseNetworkMatchConfigLJII = null;
        }
        return (HeaderSamplingConfig.HeaderSamplingPathConfig) baseNetworkMatchConfigLJII;
    }
}
