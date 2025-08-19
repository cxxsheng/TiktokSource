package com.bytedance.ies.cutsame.effectfetcher;

import X.C1278830jH4;
import X.C2317401Fgd;
import android.content.Context;
import android.os.Build;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.effectmanager.common.listener.IMonitorService;
import com.ss.android.ugc.effectmanager.effect.bridge.EffectFetcher;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.android.vesdk.VESDK;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EffectManagerSingleton {
    public static final EffectManagerSingleton LIZ = new EffectManagerSingleton();
    public static Function0<? extends IEffectNetWorker> LIZIZ = AFLambdaS337S0000000_39.get$arr$(265);
    public static final Map<String, EffectConfiguration> LIZJ = new LinkedHashMap();
    public static final Map<String, EffectManager> LIZLLL = new LinkedHashMap();
    public static Function1<? super EffectConfiguration.Builder, Unit> LJ;

    public final EffectManager LIZ(Context context, String str) {
        EffectFetcher effectFetcher;
        EffectManager effectManager = new EffectManager();
        C2317401Fgd c2317401Fgd = C2317401Fgd.LIZ;
        IEffectNetWorker net2 = LIZIZ.invoke();
        synchronized (c2317401Fgd) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(net2, "net");
            C2317401Fgd.LIZ(net2, context);
            effectFetcher = DownloadableModelSupport.getInstance().getEffectFetcher();
            Intrinsics.checkNotNullExpressionValue(effectFetcher, "getInstance().effectFetcher");
        }
        effectManager.init(LIZJ(context, str, effectFetcher));
        return effectManager;
    }

    public final synchronized EffectManager LIZLLL(Context context, String region) {
        EffectManager effectManagerLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(region, "region");
        Map<String, EffectManager> map = LIZLLL;
        effectManagerLIZ = (EffectManager) ((LinkedHashMap) map).get(region);
        if (effectManagerLIZ == null) {
            effectManagerLIZ = LIZ(context, region);
            map.put(region, effectManagerLIZ);
        }
        return effectManagerLIZ;
    }

    public final synchronized EffectConfiguration LIZJ(Context context, String region, EffectFetcher effectFetcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(region, "region");
        String string = context.getString(R.string.__res_0x7f112a66);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(if (is…R.string.effect_api_host)");
        Map<String, EffectConfiguration> map = LIZJ;
        EffectConfiguration effectConfiguration = (EffectConfiguration) ((LinkedHashMap) map).get(region);
        if (effectConfiguration != null && !Intrinsics.areEqual(effectConfiguration.getEffectFetcher(), effectFetcher)) {
            return LIZIZ(context, string, region, effectFetcher);
        }
        EffectConfiguration effectConfigurationLIZIZ = (EffectConfiguration) ((LinkedHashMap) map).get(region);
        if (effectConfigurationLIZIZ == null) {
            effectConfigurationLIZIZ = LIZIZ(context, string, region, effectFetcher);
        }
        return effectConfigurationLIZIZ;
    }

    public static EffectConfiguration LIZIZ(Context context, String str, String str2, EffectFetcher effectFetcher) {
        EffectConfiguration.Builder builder = new EffectConfiguration.Builder();
        builder.channel("test");
        builder.sdkVersion(VESDK.getEffectSDKVer());
        builder.appID("1775");
        builder.appVersion("9.7.0");
        builder.accessKey("0051d530508b11e9b441ed975323ebf8");
        builder.platform("android");
        builder.deviceType(Build.MODEL);
        builder.deviceId("0");
        builder.effectDir(new File(TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.EFFECT_MANAGER)));
        builder.JsonConverter(C1278830jH4.LIZ);
        builder.effectNetWorker(LIZIZ.invoke());
        builder.hosts(CollectionsKt__CollectionsKt.mutableListOf(new Host(str)));
        builder.context(context);
        builder.retryCount(3);
        builder.region(str2);
        builder.effectFetcher(effectFetcher);
        builder.monitorService(new IMonitorService() { // from class: X.0bFs
            @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
            public final void monitorCommonLog(String str3, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorCommonLog: ");
                sb.append((Object) str3);
                sb.append(", ");
                sb.append(jSONObject);
                C1113830eyw.LIZ("cutdemo.EffectManager", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
            public final void monitorCommonLog(String str3, String str4, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorCommonLog: ");
                sb.append((Object) str3);
                sb.append(", ");
                sb.append((Object) str4);
                sb.append(", ");
                sb.append(jSONObject);
                C1113830eyw.LIZ("cutdemo.EffectManager", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
            public final void monitorDirectOnTimer(String str3, String str4, float f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorStatusAndDuration: ");
                sb.append((Object) str3);
                sb.append(", ");
                sb.append((Object) str4);
                sb.append(' ');
                sb.append(f);
                C1113830eyw.LIZ("cutdemo.EffectManager", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
            public final void monitorOnTimer(String str3, String str4, float f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorOnTimer: ");
                sb.append((Object) str3);
                sb.append(", ");
                sb.append((Object) str4);
                sb.append(' ');
                sb.append(f);
                C1113830eyw.LIZ("cutdemo.EffectManager", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
            public final void monitorStatusRate(String str3, int i, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorStatusRate: ");
                sb.append((Object) str3);
                sb.append(", ");
                sb.append(i);
                sb.append(", ");
                sb.append(jSONObject);
                C1113830eyw.LIZ("cutdemo.EffectManager", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
            public final void monitorStatusAndDuration(String str3, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorStatusAndDuration: ");
                sb.append((Object) str3);
                sb.append(", ");
                sb.append(i);
                sb.append(' ');
                sb.append(jSONObject);
                sb.append(", ");
                sb.append(jSONObject2);
                C1113830eyw.LIZ("cutdemo.EffectManager", StringBuilderCache.release(sb));
            }
        });
        Function1<? super EffectConfiguration.Builder, Unit> function1 = LJ;
        if (function1 != null) {
            function1.invoke(builder);
        }
        EffectConfiguration it = builder.build();
        if (effectFetcher != null) {
            Map<String, EffectConfiguration> map = LIZJ;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            map.put(str2, it);
        }
        Intrinsics.checkNotNullExpressionValue(it, "Builder()\n            .c…          }\n            }");
        return it;
    }
}
