package com.bytedance.bdp.app.miniapp.lynx.optimize;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.ConfigCache;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfig;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestConfig;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.ies.bullet.prefetchv2.PrefetchTask;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.prefetchv2.SchemaModel;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DynamicContainerOptimizer {
    public static final ConcurrentHashMap<Uri, SchemaModel> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpPool.postIOQuickly(new ALambdaS878S0100000_47(appContext, 33));
    }

    public static void LIZIZ(Uri uri, final IKitViewService kitView) {
        JSONObject body;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(kitView, "kitView");
        PrefetchConfig bySchemaUri = ConfigCache.INSTANCE.getBySchemaUri(uri);
        if (bySchemaUri != null && bySchemaUri.checkValid()) {
            if (!bySchemaUri.getJson().optBoolean("use_first_frame", false)) {
                BdpLogger.d("DynamicContainerOptimizer", "tryFirstFrameOpt  use_first_frame==false");
                return;
            }
            JSONArray jSONArrayOptJSONArray = bySchemaUri.getJson().optJSONArray("template_data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            HashMap map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    map.put(jSONObjectOptJSONObject.optString("url"), jSONObjectOptJSONObject.optString("template_key"));
                }
            }
            ConcurrentHashMap<Uri, SchemaModel> concurrentHashMap = LIZ;
            SchemaModel schemaModel = concurrentHashMap.get(uri);
            if (schemaModel == null) {
                ISchemaData iSchemaDataGenerateSchemaData = SchemaService.Companion.getInstance().generateSchemaData("default_bid", uri);
                Boolean value = new BooleanParam(iSchemaDataGenerateSchemaData, "enable_prefetch", Boolean.FALSE).getValue();
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                schemaModel = new SchemaModel(zBooleanValue, iSchemaDataGenerateSchemaData.getQueryItems().get("prefetch_business"), iSchemaDataGenerateSchemaData);
                schemaModel.setDevMode(Intrinsics.areEqual(iSchemaDataGenerateSchemaData.getQueryItems().get("__dev"), ProfileManager.VERSION));
                concurrentHashMap.put(uri, schemaModel);
            }
            for (PrefetchRequestConfig prefetchRequestConfig : bySchemaUri.getApis()) {
                if (map.containsKey(prefetchRequestConfig.getUrl())) {
                    final String str = (String) map.get(prefetchRequestConfig.getUrl());
                    PrefetchRequest prefetchRequestFrom = PrefetchRequest.Companion.from(prefetchRequestConfig, schemaModel, bySchemaUri);
                    if (str != null && str.length() != 0 && prefetchRequestFrom != null) {
                        PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
                        PrefetchResult cacheByRequest = prefetchV2.getCacheByRequest(prefetchRequestFrom);
                        if (cacheByRequest != null && (body = cacheByRequest.getBody()) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body)) != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 0) {
                            kitView.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("updateData templateKey=");
                            sb.append(str);
                            sb.append(" cache");
                            BdpLogger.d("DynamicContainerOptimizer", StringBuilderCache.release(sb));
                        } else {
                            PrefetchTask runningPrefetchTask = prefetchV2.getRunningPrefetchTask(prefetchRequestFrom);
                            if (runningPrefetchTask != null) {
                                runningPrefetchTask.observe(new PrefetchTask.Callback() { // from class: X.0KZn
                                    @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchTask.Callback
                                    public final void onFailure(PrefetchRequest request, Throwable throwable) {
                                        Intrinsics.checkNotNullParameter(request, "request");
                                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                                    }

                                    @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchTask.Callback
                                    public final void onSuccess(PrefetchRequest request, PrefetchResult result) {
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                                        Intrinsics.checkNotNullParameter(request, "request");
                                        Intrinsics.checkNotNullParameter(result, "result");
                                        JSONObject body2 = result.getBody();
                                        if (body2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body2)) != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2.length() > 0) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("updateData templateKey=");
                                            sb2.append(str);
                                            sb2.append(" runningPrefetchTask");
                                            BdpLogger.d("DynamicContainerOptimizer", StringBuilderCache.release(sb2));
                                            kitView.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)));
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
            return;
        }
        BdpLogger.d("DynamicContainerOptimizer", "tryFirstFrameOpt no config");
    }
}
