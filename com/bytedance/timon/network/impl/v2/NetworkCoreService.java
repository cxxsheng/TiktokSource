package com.bytedance.timon.network.impl.v2;

import X.C1095740eVl;
import X.C1243460iM1;
import X.C1243540iM9;
import X.C1248890iUm;
import X.C21068087b;
import X.C974260bLp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.v2.service.INetworkCoreService;
import com.bytedance.timon.network.impl.config.NetConfigManager;
import com.bytedance.timonbase.report.TMMetric;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.TimonPipeline;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class NetworkCoreService implements INetworkCoreService {
    public static volatile NetworkCoreService LIZLLL;
    public final long LIZ = 100000;
    public long LIZIZ;
    public boolean LIZJ;

    public static NetworkCoreService LJ() {
        if (LIZLLL == null) {
            synchronized (NetworkCoreService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new NetworkCoreService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.timon.network.api.v2.service.INetworkCoreService
    public final TimonNetworkFrame LIZJ() {
        return TimonNetworkFrame.LJIIIZ;
    }

    public static INetworkCoreService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkCoreService.class, false);
        if (serviceFromMap != null) {
            return (INetworkCoreService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.bytedance.timon.network.api.v2.service.INetworkCoreService
    public final boolean LIZ() {
        long j = this.LIZIZ;
        if (j == 0) {
            return false;
        }
        if (j != 1 && Random.Default.nextDouble(0.0d, Math.abs(j)) > 1.0d) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.timon.network.api.v2.service.INetworkCoreService
    public final void init() throws JSONException {
        boolean asBoolean;
        long asLong;
        Object objCreateFailure;
        JsonElement jsonElement;
        JsonArray asJsonArray;
        JsonArray asJsonArray2;
        String str;
        TimonPipeline timonPipeline;
        Set<String> setKeySet;
        Object objCreateFailure2;
        NetConfigManager.LIZJ.getClass();
        JsonObject jsonObject = NetConfigManager.LIZIZ;
        if (jsonObject == null) {
            JsonObject jsonObjectLIZ = C1243460iM1.LIZ("network_control_config");
            if (jsonObjectLIZ != null) {
                NetConfigManager.LIZIZ = jsonObjectLIZ;
            }
            jsonObject = NetConfigManager.LIZIZ;
            if (jsonObject == null) {
                return;
            }
        }
        JsonElement jsonElement2 = jsonObject.get("network_control_enable");
        if (jsonElement2 != null) {
            asBoolean = jsonElement2.getAsBoolean();
        } else {
            asBoolean = false;
        }
        this.LIZJ = asBoolean;
        TimonNetworkFrame.LJIIIZ.getClass();
        TimonNetworkFrame.LJIIIIZZ = asBoolean;
        if (!this.LIZJ) {
            return;
        }
        JsonElement jsonElement3 = jsonObject.get("report_sample_rate");
        if (jsonElement3 != null) {
            asLong = jsonElement3.getAsLong();
        } else {
            asLong = this.LIZ;
        }
        this.LIZIZ = asLong;
        C21068087b.LIZIZ(jsonObject);
        JsonObject asJsonObject = jsonObject.getAsJsonObject("network_control_traffic_restrict");
        Object obj = null;
        if (asJsonObject != null && (setKeySet = asJsonObject.keySet()) != null) {
            for (String key : setKeySet) {
                try {
                    JsonElement jsonElement4 = asJsonObject.get(key);
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement4, "subConfig[key]");
                    objCreateFailure2 = Integer.valueOf(jsonElement4.getAsInt());
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.n.im.v2.RestrictTraffic", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                Integer num = (Integer) objCreateFailure2;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Map<String, Integer> map = C1095740eVl.LIZIZ;
                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                    map.put(key, Integer.valueOf(iIntValue));
                }
            }
        }
        C1095740eVl.LIZ = true;
        TimonNetworkFrame timonNetworkFrame = TimonNetworkFrame.LJIIIZ;
        timonNetworkFrame.getClass();
        C1243540iM9 c1243540iM9 = new C1243540iM9(null, 7);
        HashMap<String, IDataProvider<Input>> map2 = timonNetworkFrame.LIZ;
        ServiceManager.get();
        Set<IDataProvider> setCom_bytedance_timonbase_v2_kit_providers_IDataProvider = MonsterSingleTon.com_bytedance_timonbase_v2_kit_providers_IDataProvider(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_bytedance_timonbase_v2_kit_providers_IDataProvider, "ServiceManager.get().get…DataProvider::class.java)");
        for (IDataProvider iDataProvider : setCom_bytedance_timonbase_v2_kit_providers_IDataProvider) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iDataProvider.LIZ().getValue());
            sb.append("_provider_");
            sb.append(iDataProvider.getKey());
            c1243540iM9.LIZIZ(StringBuilderCache.release(sb));
            if (iDataProvider.LIZ() == HookType.NETWORK || iDataProvider.LIZ() == HookType.ALL) {
                try {
                    Result.m1866constructorimpl((IDataProvider) map2.put(iDataProvider.getKey(), iDataProvider));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.timonbase.v2.ki.AbsBusinessFrame", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            c1243540iM9.LIZ();
        }
        ServiceManager.get();
        Set<ITimonSystem> setCom_bytedance_timonbase_v2_kit_ITimonSystem = MonsterSingleTon.com_bytedance_timonbase_v2_kit_ITimonSystem(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_bytedance_timonbase_v2_kit_ITimonSystem, "ServiceManager.get().get…ITimonSystem::class.java)");
        for (ITimonSystem iTimonSystem : setCom_bytedance_timonbase_v2_kit_ITimonSystem) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iTimonSystem.LIZ().getValue());
            sb2.append("_system_");
            sb2.append(iTimonSystem.name());
            c1243540iM9.LIZIZ(StringBuilderCache.release(sb2));
            if (iTimonSystem.LIZ() == HookType.NETWORK) {
                iTimonSystem.LIZJ();
                synchronized (timonNetworkFrame) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iTimonSystem.domain().getValue());
                    sb3.append('_');
                    sb3.append(iTimonSystem.stage().getValue());
                    sb3.append('_');
                    if (iTimonSystem.LIZLLL()) {
                        str = "ASYNC";
                    } else {
                        str = "SYNC";
                    }
                    sb3.append(str);
                    String strRelease = StringBuilderCache.release(sb3);
                    if (timonNetworkFrame.LJFF.containsKey(strRelease)) {
                        Object obj2 = ((LinkedHashMap) timonNetworkFrame.LJFF).get(strRelease);
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        timonPipeline = (TimonPipeline) obj2;
                    } else {
                        timonPipeline = new TimonPipeline(strRelease, false);
                        timonNetworkFrame.LIZ(timonPipeline, iTimonSystem.stage(), iTimonSystem.LIZLLL());
                        timonNetworkFrame.LJFF.put(strRelease, timonPipeline);
                    }
                    timonPipeline.LJFF(iTimonSystem);
                }
            }
            c1243540iM9.LIZ();
        }
        TMMetric.LJ(c1243540iM9, HookType.NETWORK.getValue());
        NetConfigManager.LIZJ.getClass();
        C974260bLp.LIZ(C1243460iM1.LIZ("timon_network_webview_config"));
        try {
            JsonElement jsonElement5 = jsonObject.get("aspect");
            if (jsonElement5 != null && (asJsonArray2 = jsonElement5.getAsJsonArray()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray2, 10));
                Iterator<JsonElement> it = asJsonArray2.iterator();
                while (it.hasNext()) {
                    JsonElement it2 = it.next();
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    arrayList.add(it2.getAsString());
                }
                objCreateFailure = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.tim.n.im.v2.NetworkCoreService", "startNetworkHook", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Set linkedHashSet = (Set) obj;
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
        }
        if (linkedHashSet.isEmpty()) {
            linkedHashSet.add("ttnet");
        }
        NetConfigManager.LIZJ.getClass();
        JsonObject jsonObjectLIZ2 = C1243460iM1.LIZ("timon_network_additional_hook");
        if (jsonObjectLIZ2 != null && (jsonElement = jsonObjectLIZ2.get("switch")) != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<JsonElement> it3 = asJsonArray.iterator();
            while (it3.hasNext()) {
                JsonElement it4 = it3.next();
                Intrinsics.checkExpressionValueIsNotNull(it4, "it");
                String asString = it4.getAsString();
                if (asString != null) {
                    arrayList2.add(asString);
                }
            }
            linkedHashSet.addAll(arrayList2);
        }
        if (C974260bLp.LIZJ) {
            linkedHashSet.add("webview");
        }
        C1248890iUm.LIZJ(CollectionsKt___CollectionsKt.toList(linkedHashSet));
    }

    @Override // com.bytedance.timon.network.api.v2.service.INetworkCoreService
    public final JsonObject LIZIZ(String str) {
        NetConfigManager.LIZJ.getClass();
        return NetConfigManager.LIZ(str);
    }
}
