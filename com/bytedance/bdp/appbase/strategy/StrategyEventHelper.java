package com.bytedance.bdp.appbase.strategy;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StrategyEventHelper {
    public static final StrategyEventHelper INSTANCE = new StrategyEventHelper();

    public final void reportInferenceResult(AppInfo appInfo, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(appInfo, jSONObject, 39));
    }

    public final void reportBusinessEvent(AppInfo appInfo, JSONObject kvJSONObject) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(kvJSONObject, "kvJSONObject");
        BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(appInfo, kvJSONObject, 38));
    }

    public final boolean isMuteWithLog(String str, String str2, long j, StrategyError strategyError) {
        if (strategyError == null || strategyError.getCode() != StrategyError.ErrorCode.METHOD_NOT_IMPLEMENTED.getCode()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[result: ");
        sb.append(str);
        sb.append(", duration: ");
        sb.append(System.currentTimeMillis() - j);
        sb.append("ms]");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stop report ");
        sb2.append(str2);
        sb2.append(" for ");
        sb2.append(strategyError);
        BdpLogger.w("StrategyEventHelper", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
        return true;
    }

    public final void reportConsistencyResult(final long j, final boolean z, final String str, final String str2, final SchemaInfo schemaInfo, final MetaInfo metaInfo, final StrategyError strategyError, final String str3, final JSONObject jSONObject, final PitayaPackageInfo pitayaPackageInfo, final JSONObject jSONObject2) {
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.strategy.StrategyEventHelper.reportConsistencyResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                StrategyManager.Strategy strategy;
                String name;
                String schema;
                String domain;
                Integer numValueOf;
                Integer numValueOf2;
                String summary;
                if (!StrategyEventHelper.INSTANCE.isMuteWithLog("not consistent", "mp_page_consistency_detection", j, strategyError)) {
                    PitayaPackageInfo pitayaPackageInfo2 = pitayaPackageInfo;
                    List<String> list = null;
                    if (pitayaPackageInfo2 != null) {
                        strategy = pitayaPackageInfo2.getStrategy();
                    } else {
                        strategy = null;
                    }
                    BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_page_consistency_detection", schemaInfo, metaInfo);
                    if (strategy == null || (name = strategy.getName()) == null) {
                        PitayaPackageInfo pitayaPackageInfo3 = pitayaPackageInfo;
                        if (pitayaPackageInfo3 != null) {
                            name = pitayaPackageInfo3.LIZIZ;
                        } else {
                            name = null;
                        }
                    }
                    builder.kv("strategy", name);
                    int i = 0;
                    if (strategy != null && strategy.getEnable()) {
                        i = 1;
                    }
                    builder.kv("strategy_enable", Integer.valueOf(i));
                    builder.kv("success", Integer.valueOf(z ? 1 : 0));
                    builder.kv("check_rules_version", str);
                    builder.kv("spu_id", str2);
                    builder.kv("failed_rules", jSONObject);
                    builder.kv("local_time_ms", Long.valueOf(System.currentTimeMillis()));
                    SchemaInfo schemaInfo2 = schemaInfo;
                    if (schemaInfo2 != null) {
                        schema = schemaInfo2.toSchema();
                    } else {
                        schema = null;
                    }
                    builder.kv("schema", schema);
                    StrategyError strategyError2 = strategyError;
                    if (strategyError2 != null) {
                        domain = strategyError2.getDomain();
                    } else {
                        domain = null;
                    }
                    builder.kv("error_domain", domain);
                    StrategyError strategyError3 = strategyError;
                    if (strategyError3 != null) {
                        numValueOf = Integer.valueOf(strategyError3.getCode());
                    } else {
                        numValueOf = null;
                    }
                    builder.kv("error_code", numValueOf);
                    StrategyError strategyError4 = strategyError;
                    if (strategyError4 != null) {
                        numValueOf2 = Integer.valueOf(strategyError4.LIZJ);
                    } else {
                        numValueOf2 = null;
                    }
                    builder.kv("error_subcode", numValueOf2);
                    StringBuilder sb = StringBuilderCache.get();
                    StrategyError strategyError5 = strategyError;
                    if (strategyError5 != null) {
                        summary = strategyError5.getSummary();
                    } else {
                        summary = null;
                    }
                    sb.append(summary);
                    sb.append("; ");
                    sb.append(str3);
                    builder.kv("error_msg", StringBuilderCache.release(sb));
                    StrategyError strategyError6 = strategyError;
                    if (strategyError6 != null) {
                        list = strategyError6.LJ;
                    }
                    builder.kv("error_stacks", list);
                    builder.kv("duration", Long.valueOf(System.currentTimeMillis() - j));
                    builder.addKVJsonObject(jSONObject2);
                    builder.build().flush();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void reportInferenceResult(final long j, final String result, final boolean z, TaskConfig taskConfig, final SchemaInfo schemaInfo, final MetaInfo metaInfo, final StrategyError strategyError, final JSONObject jSONObject, final PitayaPackageInfo pitayaPackageInfo, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.strategy.StrategyEventHelper.reportInferenceResult.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                StrategyManager.Strategy strategy;
                String name;
                String str;
                String domain;
                Integer numValueOf;
                Integer numValueOf2;
                String summary;
                if (!StrategyEventHelper.INSTANCE.isMuteWithLog(result, "mp_strategy_inference_result", j, strategyError)) {
                    PitayaPackageInfo pitayaPackageInfo2 = pitayaPackageInfo;
                    List<String> list = null;
                    if (pitayaPackageInfo2 != null) {
                        strategy = pitayaPackageInfo2.getStrategy();
                    } else {
                        strategy = null;
                    }
                    BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_strategy_inference_result", schemaInfo, metaInfo);
                    if (strategy == null || (name = strategy.getName()) == null) {
                        PitayaPackageInfo pitayaPackageInfo3 = pitayaPackageInfo;
                        if (pitayaPackageInfo3 != null) {
                            name = pitayaPackageInfo3.LIZIZ;
                        } else {
                            name = null;
                        }
                    }
                    builder.kv("strategy", name);
                    int i = 0;
                    if (strategy != null && strategy.getEnable()) {
                        i = 1;
                    }
                    builder.kv("strategy_enable", Integer.valueOf(i));
                    builder.kv("result", result);
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    builder.kv("success", str);
                    StrategyError strategyError2 = strategyError;
                    if (strategyError2 != null) {
                        domain = strategyError2.getDomain();
                    } else {
                        domain = null;
                    }
                    builder.kv("error_domain", domain);
                    StrategyError strategyError3 = strategyError;
                    if (strategyError3 != null) {
                        numValueOf = Integer.valueOf(strategyError3.getCode());
                    } else {
                        numValueOf = null;
                    }
                    builder.kv("error_code", numValueOf);
                    StrategyError strategyError4 = strategyError;
                    if (strategyError4 != null) {
                        numValueOf2 = Integer.valueOf(strategyError4.LIZJ);
                    } else {
                        numValueOf2 = null;
                    }
                    builder.kv("error_subcode", numValueOf2);
                    StrategyError strategyError5 = strategyError;
                    if (strategyError5 != null) {
                        summary = strategyError5.getSummary();
                    } else {
                        summary = null;
                    }
                    builder.kv("error_msg", summary);
                    StrategyError strategyError6 = strategyError;
                    if (strategyError6 != null) {
                        list = strategyError6.LJ;
                    }
                    builder.kv("error_stacks", list);
                    builder.kv("input", jSONObject2);
                    builder.kv("output", jSONObject);
                    builder.kv("duration", Long.valueOf(System.currentTimeMillis() - j));
                    builder.addKVJsonObject(jSONObject3);
                    builder.build().flush();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
