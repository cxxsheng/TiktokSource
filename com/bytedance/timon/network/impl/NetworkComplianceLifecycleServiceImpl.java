package com.bytedance.timon.network.impl;

import X.C1242710iKo;
import X.C1242720iKp;
import X.C1242730iKq;
import X.C1243360iLr;
import X.C1243460iM1;
import X.C1243510iM6;
import X.C1248890iUm;
import X.C21068087b;
import X.C833450Wg0;
import X.C974260bLp;
import X.InterfaceC1242740iKr;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.bytedance.timon.network.api.v2.service.INetworkCoreService;
import com.bytedance.timon.network.impl.config.NetConfigManager;
import com.bytedance.timon.network.impl.pipeline.TMNetworkHookPipeline;
import com.bytedance.timonbase.ITMBusinessService;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetworkComplianceLifecycleServiceImpl implements ITMLifecycleService, ITMBusinessService {
    public static volatile NetworkComplianceLifecycleServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(315));

    public static NetworkComplianceLifecycleServiceImpl LJJJIL() {
        if (LIZIZ == null) {
            synchronized (NetworkComplianceLifecycleServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NetworkComplianceLifecycleServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "network_control_config";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.LOW;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        if (TMEnv.LIZLLL) {
            return C1243360iLr.LIZ("init.network_control_config.enable", true);
        }
        return C833450Wg0.LIZ(this);
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        if (!C1242720iKp.LIZ && C1242710iKo.LIZ) {
            NetConfigManager netConfigManager = NetConfigManager.LIZJ;
            AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(18);
            netConfigManager.getClass();
            JsonObject jsonObjectLIZ = C1243460iM1.LIZ("network_control_config");
            if (!Intrinsics.areEqual(jsonObjectLIZ, NetConfigManager.LIZIZ)) {
                NetConfigManager.LIZIZ = jsonObjectLIZ;
                aFLambdaS385S0000000_27.invoke(jsonObjectLIZ);
            }
        }
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        boolean asBoolean;
        long asLong;
        Object objCreateFailure;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonArray asJsonArray;
        JsonArray asJsonArray2;
        JsonElement jsonElement3;
        Boolean boolValueOf;
        JsonElement jsonElement4;
        JsonPrimitive asJsonPrimitive;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("timon_network_service_v2");
        if (jsonObjectLIZ != null && (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("enable")) != null && asJsonPrimitive.getAsBoolean()) {
            C1242720iKp.LIZ = true;
            ((INetworkCoreService) this.LIZ.getValue()).init();
            return;
        }
        NetConfigManager.LIZJ.getClass();
        JsonObject jsonObject = NetConfigManager.LIZIZ;
        if (jsonObject == null) {
            JsonObject jsonObjectLIZ2 = C1243460iM1.LIZ("network_control_config");
            if (jsonObjectLIZ2 != null) {
                NetConfigManager.LIZIZ = jsonObjectLIZ2;
            }
            jsonObject = NetConfigManager.LIZIZ;
        }
        Object obj = null;
        if (jsonObject == null) {
            C1242710iKo.LIZIZ = 2;
        } else {
            C1242710iKo.LIZIZ = 1;
            JsonElement jsonElement5 = jsonObject.get("network_control_enable");
            if (jsonElement5 != null) {
                asBoolean = jsonElement5.getAsBoolean();
            } else {
                asBoolean = false;
            }
            C1242710iKo.LIZ = asBoolean;
            if (asBoolean) {
                JsonElement jsonElement6 = jsonObject.get("report_sample_rate");
                if (jsonElement6 != null) {
                    asLong = jsonElement6.getAsLong();
                } else {
                    asLong = 100000;
                }
                C1242710iKo.LIZJ = asLong;
                C21068087b.LIZIZ(jsonObject);
                C974260bLp.LIZ(C1243460iM1.LIZ("timon_network_webview_config"));
                ServiceManager.get();
                Set<INetworkComplianceApiService> services = MonsterSingleTon.com_bytedance_timon_network_api_INetworkComplianceApiService(false);
                Intrinsics.checkExpressionValueIsNotNull(services, "services");
                for (INetworkComplianceApiService iNetworkComplianceApiService : services) {
                    NetConfigManager netConfigManager = NetConfigManager.LIZJ;
                    String strLIZ = iNetworkComplianceApiService.LIZ();
                    netConfigManager.getClass();
                    JsonObject jsonObjectLIZ3 = NetConfigManager.LIZ(strLIZ);
                    if (jsonObjectLIZ3 != null && (jsonElement4 = jsonObjectLIZ3.get(iNetworkComplianceApiService.LIZIZ())) != null && jsonElement4.getAsBoolean()) {
                        iNetworkComplianceApiService.init();
                    } else if (Intrinsics.areEqual(iNetworkComplianceApiService.LIZ(), "timon_network_downlink_encryption") && (jsonObjectLIZ3 == null || (jsonElement3 = jsonObjectLIZ3.get(iNetworkComplianceApiService.LIZIZ())) == null || (boolValueOf = Boolean.valueOf(jsonElement3.getAsBoolean())) == null || boolValueOf.booleanValue())) {
                        iNetworkComplianceApiService.init();
                    }
                }
                try {
                    JsonElement jsonElement7 = jsonObject.get("aspect");
                    if (jsonElement7 != null && (asJsonArray2 = jsonElement7.getAsJsonArray()) != null) {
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
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.n.im.NetworkMonitorEnv", "ininn", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Set linkedHashSet = (Set) objCreateFailure;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                if (linkedHashSet.isEmpty()) {
                    linkedHashSet.add("ttnet");
                }
                NetConfigManager.LIZJ.getClass();
                JsonObject jsonObjectLIZ4 = C1243460iM1.LIZ("timon_network_additional_hook");
                if (jsonObjectLIZ4 != null && (jsonElement2 = jsonObjectLIZ4.get("switch")) != null && (asJsonArray = jsonElement2.getAsJsonArray()) != null) {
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
                TMNetworkHookPipeline tMNetworkHookPipeline = new TMNetworkHookPipeline();
                CopyOnWriteArrayList<InterfaceC1242740iKr> copyOnWriteArrayList = C1242730iKq.LIZ;
                if (!copyOnWriteArrayList.contains(tMNetworkHookPipeline)) {
                    copyOnWriteArrayList.add(tMNetworkHookPipeline);
                }
                NetConfigManager.LIZJ.getClass();
                JsonObject jsonObjectLIZ5 = C1243460iM1.LIZ("timon_network_enable_traffic_guard");
                if (jsonObjectLIZ5 != null && (jsonElement = jsonObjectLIZ5.get("enable")) != null && jsonElement.getAsBoolean()) {
                    C1242730iKq.LIZIZ = true;
                }
            }
        }
        if (C1242710iKo.LIZIZ != 2) {
            return;
        }
        C1242710iKo.LIZ = true;
        C1242710iKo.LIZJ = 0L;
        C21068087b.LIZIZ(null);
        ServiceManager.get();
        Set services2 = MonsterSingleTon.com_bytedance_timon_network_api_INetworkComplianceApiService(false);
        Intrinsics.checkExpressionValueIsNotNull(services2, "services");
        Iterator it5 = services2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            if (Intrinsics.areEqual(((INetworkComplianceApiService) next).LIZ(), "timon_network_downlink_encryption")) {
                obj = next;
                break;
            }
        }
        INetworkComplianceApiService iNetworkComplianceApiService2 = (INetworkComplianceApiService) obj;
        if (iNetworkComplianceApiService2 != null) {
            iNetworkComplianceApiService2.init();
        }
        C1248890iUm.LIZJ(CollectionsKt__CollectionsKt.emptyList());
        TMNetworkHookPipeline tMNetworkHookPipeline2 = new TMNetworkHookPipeline();
        CopyOnWriteArrayList<InterfaceC1242740iKr> copyOnWriteArrayList2 = C1242730iKq.LIZ;
        if (copyOnWriteArrayList2.contains(tMNetworkHookPipeline2)) {
            return;
        }
        copyOnWriteArrayList2.add(tMNetworkHookPipeline2);
    }
}
