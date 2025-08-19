package com.ss.android.ugc.aweme.ruler_adapter_impl;

import X.AbstractC714502js;
import X.C0HJB;
import X.C1249880iWN;
import X.C373701Qm;
import X.C385001Uv;
import X.C709802j7;
import X.C714302jq;
import X.C714802jv;
import X.C715102jy;
import X.C715302k0;
import X.C715402k1;
import X.C715502k2;
import X.C721202kx;
import X.C721502l0;
import X.C722002l5;
import X.C722602lB;
import X.C722702lC;
import X.InterfaceC714602jt;
import X.InterfaceC715802k5;
import X.InterfaceC719002kb;
import X.InterfaceC721702l2;
import X.InterfaceC721802l3;
import X.InterfaceC721902l4;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.func.FunctionManager;
import com.bytedance.express.util.ThreadTimeUtil;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.hardcode.ApiControlFuse;
import com.bytedance.hardcode.ApiControlGuard;
import com.bytedance.hardcode.AppJump;
import com.bytedance.hardcode.Bpea;
import com.bytedance.hardcode.ExportedComposeMgr;
import com.bytedance.hardcode.Guard;
import com.bytedance.hardcode.GuardFuse;
import com.bytedance.hardcode.HttpDetectionRules;
import com.bytedance.hardcode.NetworkCommonParams;
import com.bytedance.hardcode.RouterControl;
import com.bytedance.hardcode.RouterRiskInspect;
import com.bytedance.hardcode.RouterSceneDetect;
import com.bytedance.hardcode.RouterWebSafety;
import com.bytedance.hardcode.TransmissionDetectionRules;
import com.bytedance.hardcode.Zijieapi;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.models.ExprException;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.bytedance.ruler.utils.AsyncExecutorKt;
import com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator;
import com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator;
import com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator;
import com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator;
import com.bytedance.timon.ruler.hardcode.GuardV2HardCodeValidator;
import com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService;
import com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl;
import com.ss.android.ugc.aweme.ruler_adapter_impl.WriteSettingsToLocalTask;
import com.ss.android.ugc.aweme.ruler_adapter_impl.config.GeckoInitBridgeConfigInitTask;
import com.ss.android.ugc.aweme.ruler_adapter_impl.config.Providers;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import defpackage.c4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class RulerServiceImpl implements IRulerService {
    public static volatile RulerServiceImpl LIZ;

    public static RulerServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (RulerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RulerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final JsonObject LIZIZ() {
        return c4.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final JsonObject LIZLLL() {
        return C714802jv.LIZ();
    }

    public static IRulerService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRulerService.class, false);
        if (serviceFromMap != null) {
            return (IRulerService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final Map<String, String> LIZ() {
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        HashMap<String, String> map = C373701Qm.LIZ;
        HashMap map2 = (HashMap) c385001UvLJ.LJII("compliance_page_map", "com/ss/android/ugc/aweme/ruler_adapter_impl/CompliancePageMapSettings", HashMap.class, map, "ExpGroup2");
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final void LJI() {
        boolean asBoolean;
        JsonElement jsonElement;
        JsonObject jsonObjectLIZIZ = c4.LIZIZ();
        if (jsonObjectLIZIZ != null && (jsonElement = jsonObjectLIZIZ.get("enable_rule_hardcode_stability")) != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        C715402k1.LIZ = asBoolean;
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final void LIZJ() {
        boolean asBoolean;
        JsonElement jsonElement;
        JsonObject jsonObjectLIZIZ = c4.LIZIZ();
        if (jsonObjectLIZIZ != null && (jsonElement = jsonObjectLIZIZ.get("enable_rule_hardcode")) != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        C715502k2.LIZ = asBoolean;
        if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
            AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.store.HardCodeStrategyStore$updateRuleHardCode$$inlined$runInBackground$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (C715502k2.LIZ) {
                        Set<Map.Entry<String, InterfaceC715802k5>> setEntrySet = C721502l0.LIZJ.entrySet();
                        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "hardCodeValidators.entries");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC715802k5) ((Map.Entry) it.next()).getValue()).LIZIZ();
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            TransmitHandler transmitHandler = C0HJB.LIZ;
            C0HJB.LIZ(0L, new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.store.HardCodeStrategyStore$updateRuleHardCode$$inlined$runInBackground$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (C715502k2.LIZ) {
                        Set<Map.Entry<String, InterfaceC715802k5>> setEntrySet = C721502l0.LIZJ.entrySet();
                        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "hardCodeValidators.entries");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC715802k5) ((Map.Entry) it.next()).getValue()).LIZIZ();
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final void LJFF() {
        ParamGetterInitializer.LIZ();
        C721202kx.LJIJJ = true;
        final GuardV2HardCodeValidator guardV2HardCodeValidator = new GuardV2HardCodeValidator();
        C721202kx.LJIIL("guard", new InterfaceC715802k5(guardV2HardCodeValidator) { // from class: X.02k3
            public final C029I LIZ;

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return "";
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                return "";
            }

            {
                this.LIZ = guardV2HardCodeValidator;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                Map<String, Func> map3;
                Object objCreateFailure;
                Object objInvoke;
                Boolean bool;
                long jNanoTime = System.nanoTime();
                C722502lA c722502lA = new C722502lA(0);
                if (!map2.isEmpty()) {
                    HashMap map4 = new HashMap();
                    map4.putAll(map2);
                    map4.putAll(FunctionManager.LIZIZ.LIZ);
                    map3 = map4;
                } else {
                    map3 = FunctionManager.LIZIZ.LIZ;
                }
                this.LIZ.LIZIZ();
                C029I c029i = this.LIZ;
                c029i.LIZIZ();
                List listLIZLLL = c029i.LIZLLL(map);
                c722502lA.LIZLLL = System.nanoTime() - jNanoTime;
                if (listLIZLLL.isEmpty()) {
                    C722102l6 c722102l6 = new C722102l6(309, "ruleSetArray is empty", null, c722502lA, null, null, null, null, 1004);
                    c722102l6.LJIIJJI = true;
                    return c722102l6;
                }
                long jNanoTime2 = System.nanoTime();
                C027W c5781027c = new C5781027c(new C02AP(), map, map3);
                if (C721202kx.LJ) {
                    InterfaceC715702k4 interfaceC715702k4 = C721202kx.LJI;
                    if (interfaceC715702k4 == null) {
                        Intrinsics.throwNpe();
                    }
                    c5781027c = interfaceC715702k4.LIZ();
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    List<RuleHardCodeModel> list = this.LIZ.LIZJ().get(it.next());
                    if (list != null) {
                        linkedHashSet.addAll(list);
                    }
                }
                C722102l6 c722102l62 = new C722102l6(0, null, listLIZLLL, c722502lA, map, null, null, null, 966);
                c722102l62.LJIIJJI = true;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel = (RuleHardCodeModel) it2.next();
                    try {
                        objInvoke = ruleHardCodeModel.f.invoke(c5781027c);
                        bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(objInvoke, bool)) {
                            try {
                                c722102l62.LJIIIZ.add(new C722402l9(0, null, ruleHardCodeModel, null, ruleHardCodeModel.LIZIZ(), 10));
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.rul3.validate.HardCodeValidator", "executeStrategy", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (!Intrinsics.areEqual(objInvoke, bool) || !this.LIZ.LIZ()) {
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                    }
                }
                c722502lA.LJFF = System.nanoTime() - jNanoTime2;
                return c722102l62;
            }
        });
        final GuardFuseHardCodeValidator guardFuseHardCodeValidator = new GuardFuseHardCodeValidator();
        C721202kx.LJIIL("guard_fuse", new InterfaceC715802k5(guardFuseHardCodeValidator) { // from class: X.02k3
            public final C029I LIZ;

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return "";
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                return "";
            }

            {
                this.LIZ = guardFuseHardCodeValidator;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                Map<String, Func> map3;
                Object objCreateFailure;
                Object objInvoke;
                Boolean bool;
                long jNanoTime = System.nanoTime();
                C722502lA c722502lA = new C722502lA(0);
                if (!map2.isEmpty()) {
                    HashMap map4 = new HashMap();
                    map4.putAll(map2);
                    map4.putAll(FunctionManager.LIZIZ.LIZ);
                    map3 = map4;
                } else {
                    map3 = FunctionManager.LIZIZ.LIZ;
                }
                this.LIZ.LIZIZ();
                C029I c029i = this.LIZ;
                c029i.LIZIZ();
                List listLIZLLL = c029i.LIZLLL(map);
                c722502lA.LIZLLL = System.nanoTime() - jNanoTime;
                if (listLIZLLL.isEmpty()) {
                    C722102l6 c722102l6 = new C722102l6(309, "ruleSetArray is empty", null, c722502lA, null, null, null, null, 1004);
                    c722102l6.LJIIJJI = true;
                    return c722102l6;
                }
                long jNanoTime2 = System.nanoTime();
                C027W c5781027c = new C5781027c(new C02AP(), map, map3);
                if (C721202kx.LJ) {
                    InterfaceC715702k4 interfaceC715702k4 = C721202kx.LJI;
                    if (interfaceC715702k4 == null) {
                        Intrinsics.throwNpe();
                    }
                    c5781027c = interfaceC715702k4.LIZ();
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    List<RuleHardCodeModel> list = this.LIZ.LIZJ().get(it.next());
                    if (list != null) {
                        linkedHashSet.addAll(list);
                    }
                }
                C722102l6 c722102l62 = new C722102l6(0, null, listLIZLLL, c722502lA, map, null, null, null, 966);
                c722102l62.LJIIJJI = true;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel = (RuleHardCodeModel) it2.next();
                    try {
                        objInvoke = ruleHardCodeModel.f.invoke(c5781027c);
                        bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(objInvoke, bool)) {
                            try {
                                c722102l62.LJIIIZ.add(new C722402l9(0, null, ruleHardCodeModel, null, ruleHardCodeModel.LIZIZ(), 10));
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.rul3.validate.HardCodeValidator", "executeStrategy", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (!Intrinsics.areEqual(objInvoke, bool) || !this.LIZ.LIZ()) {
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                    }
                }
                c722502lA.LJFF = System.nanoTime() - jNanoTime2;
                return c722102l62;
            }
        });
        final BpeaHardCodeValidator bpeaHardCodeValidator = new BpeaHardCodeValidator();
        C721202kx.LJIIL("bpea", new InterfaceC715802k5(bpeaHardCodeValidator) { // from class: X.02k3
            public final C029I LIZ;

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return "";
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                return "";
            }

            {
                this.LIZ = bpeaHardCodeValidator;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                Map<String, Func> map3;
                Object objCreateFailure;
                Object objInvoke;
                Boolean bool;
                long jNanoTime = System.nanoTime();
                C722502lA c722502lA = new C722502lA(0);
                if (!map2.isEmpty()) {
                    HashMap map4 = new HashMap();
                    map4.putAll(map2);
                    map4.putAll(FunctionManager.LIZIZ.LIZ);
                    map3 = map4;
                } else {
                    map3 = FunctionManager.LIZIZ.LIZ;
                }
                this.LIZ.LIZIZ();
                C029I c029i = this.LIZ;
                c029i.LIZIZ();
                List listLIZLLL = c029i.LIZLLL(map);
                c722502lA.LIZLLL = System.nanoTime() - jNanoTime;
                if (listLIZLLL.isEmpty()) {
                    C722102l6 c722102l6 = new C722102l6(309, "ruleSetArray is empty", null, c722502lA, null, null, null, null, 1004);
                    c722102l6.LJIIJJI = true;
                    return c722102l6;
                }
                long jNanoTime2 = System.nanoTime();
                C027W c5781027c = new C5781027c(new C02AP(), map, map3);
                if (C721202kx.LJ) {
                    InterfaceC715702k4 interfaceC715702k4 = C721202kx.LJI;
                    if (interfaceC715702k4 == null) {
                        Intrinsics.throwNpe();
                    }
                    c5781027c = interfaceC715702k4.LIZ();
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    List<RuleHardCodeModel> list = this.LIZ.LIZJ().get(it.next());
                    if (list != null) {
                        linkedHashSet.addAll(list);
                    }
                }
                C722102l6 c722102l62 = new C722102l6(0, null, listLIZLLL, c722502lA, map, null, null, null, 966);
                c722102l62.LJIIJJI = true;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel = (RuleHardCodeModel) it2.next();
                    try {
                        objInvoke = ruleHardCodeModel.f.invoke(c5781027c);
                        bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(objInvoke, bool)) {
                            try {
                                c722102l62.LJIIIZ.add(new C722402l9(0, null, ruleHardCodeModel, null, ruleHardCodeModel.LIZIZ(), 10));
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.rul3.validate.HardCodeValidator", "executeStrategy", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (!Intrinsics.areEqual(objInvoke, bool) || !this.LIZ.LIZ()) {
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                    }
                }
                c722502lA.LJFF = System.nanoTime() - jNanoTime2;
                return c722102l62;
            }
        });
        final NetworkCommonParamsHardCodeValidator networkCommonParamsHardCodeValidator = new NetworkCommonParamsHardCodeValidator();
        C721202kx.LJIIL("network_common_params", new InterfaceC715802k5(networkCommonParamsHardCodeValidator) { // from class: X.02k3
            public final C029I LIZ;

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return "";
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                return "";
            }

            {
                this.LIZ = networkCommonParamsHardCodeValidator;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                Map<String, Func> map3;
                Object objCreateFailure;
                Object objInvoke;
                Boolean bool;
                long jNanoTime = System.nanoTime();
                C722502lA c722502lA = new C722502lA(0);
                if (!map2.isEmpty()) {
                    HashMap map4 = new HashMap();
                    map4.putAll(map2);
                    map4.putAll(FunctionManager.LIZIZ.LIZ);
                    map3 = map4;
                } else {
                    map3 = FunctionManager.LIZIZ.LIZ;
                }
                this.LIZ.LIZIZ();
                C029I c029i = this.LIZ;
                c029i.LIZIZ();
                List listLIZLLL = c029i.LIZLLL(map);
                c722502lA.LIZLLL = System.nanoTime() - jNanoTime;
                if (listLIZLLL.isEmpty()) {
                    C722102l6 c722102l6 = new C722102l6(309, "ruleSetArray is empty", null, c722502lA, null, null, null, null, 1004);
                    c722102l6.LJIIJJI = true;
                    return c722102l6;
                }
                long jNanoTime2 = System.nanoTime();
                C027W c5781027c = new C5781027c(new C02AP(), map, map3);
                if (C721202kx.LJ) {
                    InterfaceC715702k4 interfaceC715702k4 = C721202kx.LJI;
                    if (interfaceC715702k4 == null) {
                        Intrinsics.throwNpe();
                    }
                    c5781027c = interfaceC715702k4.LIZ();
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    List<RuleHardCodeModel> list = this.LIZ.LIZJ().get(it.next());
                    if (list != null) {
                        linkedHashSet.addAll(list);
                    }
                }
                C722102l6 c722102l62 = new C722102l6(0, null, listLIZLLL, c722502lA, map, null, null, null, 966);
                c722102l62.LJIIJJI = true;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel = (RuleHardCodeModel) it2.next();
                    try {
                        objInvoke = ruleHardCodeModel.f.invoke(c5781027c);
                        bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(objInvoke, bool)) {
                            try {
                                c722102l62.LJIIIZ.add(new C722402l9(0, null, ruleHardCodeModel, null, ruleHardCodeModel.LIZIZ(), 10));
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.rul3.validate.HardCodeValidator", "executeStrategy", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (!Intrinsics.areEqual(objInvoke, bool) || !this.LIZ.LIZ()) {
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                    }
                }
                c722502lA.LJFF = System.nanoTime() - jNanoTime2;
                return c722102l62;
            }
        });
        final ApiControlGuardHardCodeValidator apiControlGuardHardCodeValidator = new ApiControlGuardHardCodeValidator();
        C721202kx.LJIIL("api_control_guard", new InterfaceC715802k5(apiControlGuardHardCodeValidator) { // from class: X.02k3
            public final C029I LIZ;

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return "";
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                return "";
            }

            {
                this.LIZ = apiControlGuardHardCodeValidator;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                Map<String, Func> map3;
                Object objCreateFailure;
                Object objInvoke;
                Boolean bool;
                long jNanoTime = System.nanoTime();
                C722502lA c722502lA = new C722502lA(0);
                if (!map2.isEmpty()) {
                    HashMap map4 = new HashMap();
                    map4.putAll(map2);
                    map4.putAll(FunctionManager.LIZIZ.LIZ);
                    map3 = map4;
                } else {
                    map3 = FunctionManager.LIZIZ.LIZ;
                }
                this.LIZ.LIZIZ();
                C029I c029i = this.LIZ;
                c029i.LIZIZ();
                List listLIZLLL = c029i.LIZLLL(map);
                c722502lA.LIZLLL = System.nanoTime() - jNanoTime;
                if (listLIZLLL.isEmpty()) {
                    C722102l6 c722102l6 = new C722102l6(309, "ruleSetArray is empty", null, c722502lA, null, null, null, null, 1004);
                    c722102l6.LJIIJJI = true;
                    return c722102l6;
                }
                long jNanoTime2 = System.nanoTime();
                C027W c5781027c = new C5781027c(new C02AP(), map, map3);
                if (C721202kx.LJ) {
                    InterfaceC715702k4 interfaceC715702k4 = C721202kx.LJI;
                    if (interfaceC715702k4 == null) {
                        Intrinsics.throwNpe();
                    }
                    c5781027c = interfaceC715702k4.LIZ();
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    List<RuleHardCodeModel> list = this.LIZ.LIZJ().get(it.next());
                    if (list != null) {
                        linkedHashSet.addAll(list);
                    }
                }
                C722102l6 c722102l62 = new C722102l6(0, null, listLIZLLL, c722502lA, map, null, null, null, 966);
                c722102l62.LJIIJJI = true;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel = (RuleHardCodeModel) it2.next();
                    try {
                        objInvoke = ruleHardCodeModel.f.invoke(c5781027c);
                        bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(objInvoke, bool)) {
                            try {
                                c722102l62.LJIIIZ.add(new C722402l9(0, null, ruleHardCodeModel, null, ruleHardCodeModel.LIZIZ(), 10));
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.rul3.validate.HardCodeValidator", "executeStrategy", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (!Intrinsics.areEqual(objInvoke, bool) || !this.LIZ.LIZ()) {
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                    }
                }
                c722502lA.LJFF = System.nanoTime() - jNanoTime2;
                return c722102l62;
            }
        });
        final ApiControlFuseHardCodeValidator apiControlFuseHardCodeValidator = new ApiControlFuseHardCodeValidator();
        C721202kx.LJIIL("api_control_fuse", new InterfaceC715802k5(apiControlFuseHardCodeValidator) { // from class: X.02k3
            public final C029I LIZ;

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return "";
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                return "";
            }

            {
                this.LIZ = apiControlFuseHardCodeValidator;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                Map<String, Func> map3;
                Object objCreateFailure;
                Object objInvoke;
                Boolean bool;
                long jNanoTime = System.nanoTime();
                C722502lA c722502lA = new C722502lA(0);
                if (!map2.isEmpty()) {
                    HashMap map4 = new HashMap();
                    map4.putAll(map2);
                    map4.putAll(FunctionManager.LIZIZ.LIZ);
                    map3 = map4;
                } else {
                    map3 = FunctionManager.LIZIZ.LIZ;
                }
                this.LIZ.LIZIZ();
                C029I c029i = this.LIZ;
                c029i.LIZIZ();
                List listLIZLLL = c029i.LIZLLL(map);
                c722502lA.LIZLLL = System.nanoTime() - jNanoTime;
                if (listLIZLLL.isEmpty()) {
                    C722102l6 c722102l6 = new C722102l6(309, "ruleSetArray is empty", null, c722502lA, null, null, null, null, 1004);
                    c722102l6.LJIIJJI = true;
                    return c722102l6;
                }
                long jNanoTime2 = System.nanoTime();
                C027W c5781027c = new C5781027c(new C02AP(), map, map3);
                if (C721202kx.LJ) {
                    InterfaceC715702k4 interfaceC715702k4 = C721202kx.LJI;
                    if (interfaceC715702k4 == null) {
                        Intrinsics.throwNpe();
                    }
                    c5781027c = interfaceC715702k4.LIZ();
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    List<RuleHardCodeModel> list = this.LIZ.LIZJ().get(it.next());
                    if (list != null) {
                        linkedHashSet.addAll(list);
                    }
                }
                C722102l6 c722102l62 = new C722102l6(0, null, listLIZLLL, c722502lA, map, null, null, null, 966);
                c722102l62.LJIIJJI = true;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel = (RuleHardCodeModel) it2.next();
                    try {
                        objInvoke = ruleHardCodeModel.f.invoke(c5781027c);
                        bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(objInvoke, bool)) {
                            try {
                                c722102l62.LJIIIZ.add(new C722402l9(0, null, ruleHardCodeModel, null, ruleHardCodeModel.LIZIZ(), 10));
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.rul3.validate.HardCodeValidator", "executeStrategy", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (!Intrinsics.areEqual(objInvoke, bool) || !this.LIZ.LIZ()) {
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                    }
                }
                c722502lA.LJFF = System.nanoTime() - jNanoTime2;
                return c722102l62;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final void LJ() {
        ParamGetterInitializer.LIZ();
        C721202kx.LJIJJ = true;
        final ApiControlFuse apiControlFuse = new ApiControlFuse();
        C721202kx.LJIIL("api_control_fuse", new InterfaceC715802k5(apiControlFuse) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = apiControlFuse;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LJ(java.lang.String r9, java.util.Map r10, com.google.gson.JsonObject r11) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final ApiControlGuard apiControlGuard = new ApiControlGuard();
        C721202kx.LJIIL("api_control_guard", new InterfaceC715802k5(apiControlGuard) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = apiControlGuard;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final Guard guard = new Guard();
        C721202kx.LJIIL("guard", new InterfaceC715802k5(guard) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = guard;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final GuardFuse guardFuse = new GuardFuse();
        C721202kx.LJIIL("guard_fuse", new InterfaceC715802k5(guardFuse) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = guardFuse;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final Bpea bpea = new Bpea();
        C721202kx.LJIIL("bpea", new InterfaceC715802k5(bpea) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = bpea;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final NetworkCommonParams networkCommonParams = new NetworkCommonParams();
        C721202kx.LJIIL("network_common_params", new InterfaceC715802k5(networkCommonParams) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = networkCommonParams;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final TransmissionDetectionRules transmissionDetectionRules = new TransmissionDetectionRules();
        C721202kx.LJIIL("transmission_detection_rules", new InterfaceC715802k5(transmissionDetectionRules) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = transmissionDetectionRules;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final HttpDetectionRules httpDetectionRules = new HttpDetectionRules();
        C721202kx.LJIIL("http_detection_rules", new InterfaceC715802k5(httpDetectionRules) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = httpDetectionRules;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final RouterControl routerControl = new RouterControl();
        C721202kx.LJIIL("router_control", new InterfaceC715802k5(routerControl) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = routerControl;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final RouterRiskInspect routerRiskInspect = new RouterRiskInspect();
        C721202kx.LJIIL("router_risk_inspect", new InterfaceC715802k5(routerRiskInspect) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = routerRiskInspect;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final RouterWebSafety routerWebSafety = new RouterWebSafety();
        C721202kx.LJIIL("router_web_safety", new InterfaceC715802k5(routerWebSafety) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = routerWebSafety;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final RouterSceneDetect routerSceneDetect = new RouterSceneDetect();
        C721202kx.LJIIL("router_scene_detect", new InterfaceC715802k5(routerSceneDetect) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = routerSceneDetect;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final AppJump appJump = new AppJump();
        C721202kx.LJIIL("app_jump", new InterfaceC715802k5(appJump) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = appJump;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final ExportedComposeMgr exportedComposeMgr = new ExportedComposeMgr();
        C721202kx.LJIIL("exported_compose_mgr", new InterfaceC715802k5(exportedComposeMgr) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = exportedComposeMgr;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
        final Zijieapi zijieapi = new Zijieapi();
        C721202kx.LJIIL("zijieapi", new InterfaceC715802k5(zijieapi) { // from class: X.02k8
            public final AbstractC716202k9 LIZ;

            @Override // X.InterfaceC715802k5
            public final String LIZJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC715802k5
            public final String getSignature() {
                this.LIZ.LJII();
                return "478a0ad82c2f9203e713d7554d1a59cb";
            }

            @Override // X.InterfaceC715802k5
            public final void LIZ() {
                for (Map.Entry<String, Object> entry : this.LIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    entry.getValue().getClass();
                    C02AQ.LIZIZ(new C716302kA(value, key));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC715802k5
            public final void LIZIZ() {
                HashMap<String, RuleHardCodeModel> map;
                HashMap<String, RuleHardCodeModel> map2;
                Iterator<RuleHardCodeModel> it = this.LIZ.LJFF().iterator();
                while (it.hasNext()) {
                    RuleHardCodeModel next = it.next();
                    String strLIZ = next.LIZ();
                    if (strLIZ != null && (map2 = C716402kB.LIZIZ.LIZ) != null) {
                        map2.put(strLIZ, next);
                    }
                }
                Collection<RuleHardCodeModel> collectionValues = this.LIZ.LIZLLL().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "validator.policies.values");
                for (C719402kf c719402kf : collectionValues) {
                    String strLIZ2 = c719402kf.LIZ();
                    if (strLIZ2 != null && (map = C716402kB.LIZIZ.LIZ) != 0) {
                        map.put(strLIZ2, c719402kf);
                    }
                }
            }

            {
                this.LIZ = zijieapi;
            }

            @Override // X.InterfaceC715802k5
            public final C722102l6 LIZLLL(Map<String, ?> map, Map<String, ? extends Func> map2) {
                C027W c027wLIZ;
                int iIntValue;
                String string;
                String string2;
                String string3;
                Object objInvoke;
                HashMap map3;
                Set<Map.Entry<String, JsonElement>> setEntrySet;
                String string4;
                String string5;
                String string6;
                Function1<C027W, Object> function1;
                Object objInvoke2;
                JsonElement jsonElementLIZIZ;
                JsonObject asJsonObject;
                JsonElement jsonElement;
                InterfaceC715702k4 interfaceC715702k4;
                C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
                if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                    c027wLIZ = c5781027c;
                }
                ArrayList arrayList = new ArrayList();
                Object obj = map.get("api_id");
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                ArrayList<String> arrayList2 = this.LIZ.LIZIZ().get(Integer.valueOf(iIntValue));
                if (arrayList2 != null) {
                    Iterator<String> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        RuleHardCodeModel ruleHardCodeModel = this.LIZ.LJIIIZ().get(next);
                        if (ruleHardCodeModel != null) {
                            try {
                                function1 = ruleHardCodeModel.f;
                            } catch (ExprException e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("code", String.valueOf(e.getErrorCode()));
                                    String strLIZ = ruleHardCodeModel.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    linkedHashMap.put("expr", strLIZ);
                                    if (e.getStackTrace().length <= 0) {
                                        string6 = "";
                                    } else {
                                        string6 = e.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string6, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap.put("stack", string6);
                                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    linkedHashMap.put("custom_message", message);
                                    EventCenter.LIZIZ(map, linkedHashMap);
                                }
                            } catch (ClassCastException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/ClassCastException", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("code", String.valueOf(316));
                                    String strLIZ2 = ruleHardCodeModel.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    linkedHashMap2.put("expr", strLIZ2);
                                    if (e2.getStackTrace().length <= 0) {
                                        string5 = "";
                                    } else {
                                        string5 = e2.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string5, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap2.put("stack", string5);
                                    linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e2.toString());
                                    linkedHashMap2.put("custom_message", "class cast exception");
                                    EventCenter.LIZIZ(map, linkedHashMap2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.rul3.validate.HardCodeV2Validator", "selectStrategy", "java/lang/Exception", ProfileManager.VERSION);
                                if (ruleHardCodeModel != null) {
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                    linkedHashMap3.put("code", String.valueOf(315));
                                    String strLIZ3 = ruleHardCodeModel.LIZ();
                                    if (strLIZ3 == null) {
                                        strLIZ3 = "";
                                    }
                                    linkedHashMap3.put("expr", strLIZ3);
                                    if (e3.getStackTrace().length <= 0) {
                                        string4 = "";
                                    } else {
                                        string4 = e3.getStackTrace()[0].toString();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(string4, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                                    linkedHashMap3.put("stack", string4);
                                    linkedHashMap3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e3.toString());
                                    linkedHashMap3.put("custom_message", "rule hardcode model normal exception");
                                    EventCenter.LIZIZ(map, linkedHashMap3);
                                }
                            }
                            if (function1 != null && (objInvoke2 = function1.invoke(c027wLIZ)) != null) {
                                if (((Boolean) objInvoke2).booleanValue()) {
                                    RuleHardCodeModel ruleHardCodeModel2 = this.LIZ.LJIIIZ().get(next);
                                    if (ruleHardCodeModel2 != null && (jsonElementLIZIZ = ruleHardCodeModel2.LIZIZ()) != null && (asJsonObject = jsonElementLIZIZ.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("strategy")) != null) {
                                        arrayList.add(jsonElement.getAsString());
                                    }
                                    if (this.LIZ.LJI()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (C721202kx.LJIJI) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        ArrayList<String> arrayList3 = this.LIZ.LJIIIIZZ().get(str);
                        JsonObject jsonObjectLJIIJJI = this.LIZ.LJIIJJI();
                        if (jsonObjectLJIIJJI == null) {
                            map3 = null;
                        } else {
                            map3 = new HashMap();
                            ArrayList arrayList4 = new ArrayList();
                            map3.put(str, arrayList4);
                            JsonObject asJsonObject2 = jsonObjectLJIIJJI.getAsJsonObject(str);
                            if (asJsonObject2 != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!LJ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (LJ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList4.add(key);
                                    }
                                }
                            }
                        }
                        if (arrayList3 != null) {
                            Iterator<T> it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel3 = this.LIZ.LIZLLL().get(it4.next());
                                if (ruleHardCodeModel3 != null) {
                                    if (map3 != null && map3.get(str) != null) {
                                        Object obj2 = map3.get(str);
                                        if (obj2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                        if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, ruleHardCodeModel3.getKey())) {
                                        }
                                    }
                                    if (!linkedHashSet.contains(ruleHardCodeModel3)) {
                                        linkedHashSet.add(ruleHardCodeModel3);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<String> arrayList5 = this.LIZ.LJIIIIZZ().get(it5.next());
                        if (arrayList5 != null) {
                            Iterator<String> it6 = arrayList5.iterator();
                            while (it6.hasNext()) {
                                RuleHardCodeModel ruleHardCodeModel4 = this.LIZ.LIZLLL().get(it6.next());
                                if (ruleHardCodeModel4 != null) {
                                    linkedHashSet.add(ruleHardCodeModel4);
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    RuleHardCodeModel ruleHardCodeModel5 = (RuleHardCodeModel) it7.next();
                    try {
                        try {
                            try {
                                objInvoke = ruleHardCodeModel5.f.invoke(c027wLIZ);
                            } catch (ExprException e4) {
                                e = e4;
                            } catch (ClassCastException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (ExprException e7) {
                        e = e7;
                    } catch (ClassCastException e8) {
                        e = e8;
                    }
                    if (objInvoke != null) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            arrayList6.add(new C722402l9(0, null, ruleHardCodeModel5, null, ruleHardCodeModel5.LIZIZ(), 10));
                            if (this.LIZ.LJ()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        } catch (ExprException e9) {
                            e = e9;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "com/bytedance/ruler/base/models/ExprException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("code", String.valueOf(e.getErrorCode()));
                            String strLIZ4 = ruleHardCodeModel5.LIZ();
                            if (strLIZ4 == null) {
                                strLIZ4 = "";
                            }
                            linkedHashMap4.put("expr", strLIZ4);
                            if (e.getStackTrace().length <= 0) {
                                string3 = "";
                            } else {
                                string3 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string3, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap4.put("stack", string3);
                            linkedHashMap4.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap4.put("custom_message", message2);
                            EventCenter.LIZIZ(map, linkedHashMap4);
                        } catch (ClassCastException e10) {
                            e = e10;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            linkedHashMap5.put("code", String.valueOf(316));
                            String strLIZ5 = ruleHardCodeModel5.LIZ();
                            if (strLIZ5 == null) {
                                strLIZ5 = "";
                            }
                            linkedHashMap5.put("expr", strLIZ5);
                            if (e.getStackTrace().length <= 0) {
                                string2 = "";
                            } else {
                                string2 = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string2, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap5.put("stack", string2);
                            linkedHashMap5.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap5.put("custom_message", "class cast exception");
                            EventCenter.LIZIZ(map, linkedHashMap5);
                        } catch (Exception e11) {
                            e = e11;
                            CatcherTrace.reportThrowable(e, "c.b.rul3.validate.HardCodeV2Validator", "executeRules", "java/lang/Exception", ProfileManager.VERSION);
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            linkedHashMap6.put("code", String.valueOf(315));
                            String strLIZ6 = ruleHardCodeModel5.LIZ();
                            if (strLIZ6 == null) {
                                strLIZ6 = "";
                            }
                            linkedHashMap6.put("expr", strLIZ6);
                            if (e.getStackTrace().length <= 0) {
                                string = "";
                            } else {
                                string = e.getStackTrace()[0].toString();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(string, "if(e.stackTrace.size > 0…get(0).toString() else \"\"");
                            linkedHashMap6.put("stack", string);
                            linkedHashMap6.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                            linkedHashMap6.put("custom_message", "rule hardcode model normal exception");
                            EventCenter.LIZIZ(map, linkedHashMap6);
                        }
                    }
                }
                C722102l6 c722102l6 = new C722102l6(0, null, arrayList, null, map, null, arrayList6, null, 854);
                c722102l6.LIZJ = LIZJ();
                return c722102l6;
            }

            public static boolean LJ(String v, Map v2, JsonObject v3) {
                /*
                    r3 = 0
                    if (r11 == 0) goto L24
                    com.google.gson.JsonObject r1 = r11.getAsJsonObject(r9)
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = "condition_re_map"
                    com.google.gson.JsonObject r3 = r1.getAsJsonObject(r0)
                Lf:
                    java.lang.String r5 = "include"
                    r8 = 0
                    r4 = 1
                    if (r3 == 0) goto L69
                    java.util.Set r0 = r3.entrySet()
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L26
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L24:
                    r1 = r3
                    goto Lf
                L26:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L5e
                    java.util.Iterator r2 = r0.iterator()
                    r1 = 0
                L31:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L5f
                    java.lang.Object r0 = r2.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    com.google.gson.JsonElement r0 = r3.get(r0)
                    if (r0 == 0) goto L5c
                    com.google.gson.JsonPrimitive r0 = r0.getAsJsonPrimitive()
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.getAsBoolean()
                    if (r0 != r4) goto L5c
                    return r4
                L5c:
                    r1 = 1
                    goto L31
                L5e:
                    r1 = 0
                L5f:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto L68
                    if (r1 != 0) goto L68
                    r8 = 1
                L68:
                    return r8
                L69:
                    if (r1 == 0) goto Ld2
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto L7c
                    boolean r0 = r0.isEmpty()
                    if (r0 != r4) goto L7c
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    return r0
                L7c:
                    java.util.Set r0 = r1.entrySet()
                    if (r0 == 0) goto Ld2
                    java.util.Iterator r7 = r0.iterator()
                    r6 = 0
                L87:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto Ld3
                    java.lang.Object r3 = r7.next()
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r1 = r3.getValue()
                    java.lang.String r0 = "_condition.value"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    com.google.gson.JsonArray r0 = r1.getAsJsonArray()
                    if (r0 == 0) goto L87
                    java.util.Iterator r2 = r0.iterator()
                La8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L87
                    java.lang.Object r1 = r2.next()
                    com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    java.lang.String r1 = r1.getAsString()
                    java.lang.Object r0 = r3.getKey()
                    java.lang.Object r0 = r10.get(r0)
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld0
                    return r4
                Ld0:
                    r6 = 1
                    goto La8
                Ld2:
                    r6 = 0
                Ld3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
                    if (r0 == 0) goto Ldc
                    if (r6 != 0) goto Ldc
                    r8 = 1
                Ldc:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C716102k8.LJ(java.lang.String, java.util.Map, com.google.gson.JsonObject):boolean");
            }
        });
    }

    public static void LJIIIZ(JsonObject jsonObject) {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        boolean asBoolean;
        boolean asBoolean2;
        List list;
        JsonObject asJsonObject2;
        JsonArray asJsonArray;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        if (jsonObject != null && (jsonElement = jsonObject.get("space_config")) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            Set<String> setKeySet = asJsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                JsonObject asJsonObject3 = asJsonObject.get(str).getAsJsonObject();
                boolean asBoolean3 = false;
                if (asJsonObject3 != null && (jsonElement4 = asJsonObject3.get("fff")) != null) {
                    asBoolean = jsonElement4.getAsBoolean();
                } else {
                    asBoolean = false;
                }
                JsonObject asJsonObject4 = asJsonObject.get(str).getAsJsonObject();
                if (asJsonObject4 != null && (jsonElement3 = asJsonObject4.get("select_cache")) != null) {
                    asBoolean2 = jsonElement3.getAsBoolean();
                } else {
                    asBoolean2 = true;
                }
                JsonObject asJsonObject5 = asJsonObject.get(str).getAsJsonObject();
                if (asJsonObject5 != null && (jsonElement2 = asJsonObject5.get("rule_fff")) != null) {
                    asBoolean3 = jsonElement2.getAsBoolean();
                }
                JsonElement jsonElement5 = asJsonObject.get(str);
                if (jsonElement5 != null && (asJsonObject2 = jsonElement5.getAsJsonObject()) != null && (asJsonArray = asJsonObject2.getAsJsonArray("report_params")) != null) {
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), asJsonArray.toString(), (Class<Object>) List.class);
                    Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    list = (List) objFromJson;
                } else {
                    list = null;
                }
                C722002l5 c722002l5 = new C722002l5(asBoolean, asBoolean2, asBoolean3, list);
                Intrinsics.checkNotNull(str);
                C721202kx.LJIJJLI.put(str, c722002l5);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ruler_adapter_api.IRulerService
    public final void init(final Context context) throws JSONException {
        boolean asBoolean;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!c4.LIZJ()) {
            return;
        }
        C721202kx.LJJI = System.nanoTime();
        C721202kx.LJJII = ThreadTimeUtil.currentThreadTimeMicro();
        ParamGetterInitializer.LIZ();
        EventCenter.LIZJ("com.bytedance.ruler.RulerSDK.init", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl.init.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final Context context2 = context;
                final RulerServiceImpl rulerServiceImpl = this;
                C721202kx.LJ(new C722602lB(new Function1<C722702lC, Unit>() { // from class: com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl.init.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C722702lC c722702lC) {
                        boolean asBoolean2;
                        Long lValueOf;
                        JsonObject asJsonObject;
                        boolean asBoolean3;
                        boolean asBoolean4;
                        boolean asBoolean5;
                        boolean asBoolean6;
                        boolean z;
                        boolean z2;
                        boolean asBoolean7;
                        JsonElement jsonElement2;
                        JsonElement jsonElement3;
                        JsonElement jsonElement4;
                        JsonElement jsonElement5;
                        JsonElement jsonElement6;
                        JsonElement jsonElement7;
                        JsonElement jsonElement8;
                        JsonElement jsonElement9;
                        JsonElement jsonElement10;
                        JsonElement jsonElement11;
                        JsonElement jsonElement12;
                        JsonElement jsonElement13;
                        C722702lC RulerConfig = c722702lC;
                        Intrinsics.checkNotNullParameter(RulerConfig, "$this$RulerConfig");
                        Context context3 = context2;
                        RulerServiceImpl rulerServiceImpl2 = rulerServiceImpl;
                        try {
                            RulerConfig.LIZIZ = new InterfaceC721902l4() { // from class: X.02lD
                                @Override // X.InterfaceC721902l4
                                public final void d(String tag, String message) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    ALog.d(tag, message);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void i(String tag, String message) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    ALog.i(tag, message);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void v(String tag, String message) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    ALog.v(tag, message);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void e(String tag, String message, Throwable th) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    ALog.e(tag, message, th);
                                }

                                @Override // X.InterfaceC721902l4
                                public final void w(String tag, String message, Throwable th) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    ALog.w(tag, message, th);
                                }
                            };
                            RulerConfig.LIZLLL = new InterfaceC721702l2() { // from class: X.02lE
                                @Override // X.InterfaceC721702l2
                                public final void log(String eventName, JSONObject jSONObject) {
                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, jSONObject, "com.ss.android.ugc.aweme.ruler_adapter_impl.RulerAppLogImpl", "com.ss.android.ugc.aweme.ruler_adapter_impl.RulerAppLogImpl", "log", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                                }
                            };
                            RulerConfig.LJ = new InterfaceC721802l3() { // from class: X.02lF
                                @Override // X.InterfaceC721802l3
                                public final void LIZ(JSONObject jSONObject) {
                                    TerminalMonitor.monitorStatusRate("bridge_intercept_by_privacy", 0, jSONObject);
                                }

                                @Override // X.InterfaceC721802l3
                                public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                                    Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                                    MonitorUtils.monitorEvent(serviceName, jSONObject, jSONObject3, jSONObject2);
                                }
                            };
                            RulerConfig.LJFF = c4.LIZ();
                            JsonObject jsonObjectLIZIZ = c4.LIZIZ();
                            boolean asBoolean8 = true;
                            if (jsonObjectLIZIZ != null && (jsonElement13 = jsonObjectLIZIZ.get("enable_precache_cel")) != null) {
                                asBoolean2 = jsonElement13.getAsBoolean();
                            } else {
                                asBoolean2 = true;
                            }
                            RulerConfig.LJIIJ = asBoolean2;
                            JsonObject jsonObjectLIZIZ2 = c4.LIZIZ();
                            if (jsonObjectLIZIZ2 != null && (jsonElement12 = jsonObjectLIZIZ2.get("main_thread_lock_time")) != null) {
                                jsonElement12.getAsLong();
                            }
                            JsonObject jsonObjectLIZIZ3 = c4.LIZIZ();
                            String asString = null;
                            if (jsonObjectLIZIZ3 != null && (jsonElement11 = jsonObjectLIZIZ3.get("sync_cache_delay")) != null) {
                                lValueOf = Long.valueOf(jsonElement11.getAsLong());
                            } else {
                                lValueOf = null;
                            }
                            RulerConfig.LIZ = lValueOf;
                            JsonObject jsonObjectLIZIZ4 = c4.LIZIZ();
                            if (jsonObjectLIZIZ4 != null && (jsonElement10 = jsonObjectLIZIZ4.get("global_sample_rate")) != null) {
                                asJsonObject = jsonElement10.getAsJsonObject();
                            } else {
                                asJsonObject = null;
                            }
                            RulerConfig.LJIIL = asJsonObject;
                            JsonObject jsonObjectLIZIZ5 = c4.LIZIZ();
                            if (jsonObjectLIZIZ5 != null && (jsonElement9 = jsonObjectLIZIZ5.get("enable_disk_cache")) != null) {
                                asBoolean3 = jsonElement9.getAsBoolean();
                            } else {
                                asBoolean3 = true;
                            }
                            RulerConfig.LJIILIIL = asBoolean3;
                            JsonObject jsonObjectLIZIZ6 = c4.LIZIZ();
                            if (jsonObjectLIZIZ6 != null && (jsonElement8 = jsonObjectLIZIZ6.get("enable_simplify_set_select")) != null) {
                                asBoolean4 = jsonElement8.getAsBoolean();
                            } else {
                                asBoolean4 = true;
                            }
                            RulerConfig.LJIIJJI = asBoolean4;
                            JsonObject jsonObjectLIZIZ7 = c4.LIZIZ();
                            if (jsonObjectLIZIZ7 != null && (jsonElement7 = jsonObjectLIZIZ7.get("enable_instruction_list")) != null) {
                                asBoolean5 = jsonElement7.getAsBoolean();
                            } else {
                                asBoolean5 = true;
                            }
                            RulerConfig.LJIILL = asBoolean5;
                            boolean asBoolean9 = false;
                            RulerConfig.LJII = false;
                            RulerConfig.LJIIIIZZ = c4.LIZJ();
                            JsonObject jsonObjectLIZIZ8 = c4.LIZIZ();
                            if (jsonObjectLIZIZ8 != null && (jsonElement6 = jsonObjectLIZIZ8.get("enable_app_log")) != null) {
                                asBoolean6 = jsonElement6.getAsBoolean();
                            } else {
                                asBoolean6 = true;
                            }
                            RulerConfig.LJIIIZ = asBoolean6;
                            RulerConfig.LJIILJJIL = c4.LIZLLL();
                            if (SettingsManager.getInstance().getIntValue("enable_thread_opt", 0) == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            RulerConfig.LJIILLIIL = z;
                            RulerConfig.LIZJ = new InterfaceC719002kb() { // from class: X.02lg
                                @Override // X.InterfaceC719002kb
                                public final synchronized InterfaceC724002lP LIZ(final String source) {
                                    Intrinsics.checkNotNullParameter(source, "source");
                                    return new InterfaceC724002lP(source) { // from class: X.02lh
                                        public final Keva LIZ;

                                        @Override // X.InterfaceC724002lP
                                        public final boolean LIZ() {
                                            return false;
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final Map<String, ?> getAll() {
                                            Map<String, ?> all = null;
                                            try {
                                                Keva keva = this.LIZ;
                                                if (keva == null) {
                                                    return null;
                                                }
                                                all = keva.getAll();
                                                return all;
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.sto3", "gal", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                return all;
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void clear() {
                                            Unit unit;
                                            try {
                                                Keva keva = this.LIZ;
                                                if (keva != null) {
                                                    keva.clear();
                                                    unit = Unit.INSTANCE;
                                                } else {
                                                    unit = null;
                                                }
                                                Result.m1866constructorimpl(unit);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.sto3", "cle", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final byte[] getBytes(String str) {
                                            throw new UnsupportedOperationException("get bytes not supported");
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(source, "source");
                                            try {
                                                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(source, 1);
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.sto3", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final String getString(String key) {
                                            Intrinsics.checkNotNullParameter(key, "key");
                                            String string = null;
                                            try {
                                                Keva keva = this.LIZ;
                                                if (keva == null) {
                                                    return null;
                                                }
                                                string = keva.getString(key, null);
                                                return string;
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.sto3", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                return string;
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void remove(String key) {
                                            Unit unit;
                                            Intrinsics.checkNotNullParameter(key, "key");
                                            try {
                                                Keva keva = this.LIZ;
                                                if (keva != null) {
                                                    keva.erase(key);
                                                    unit = Unit.INSTANCE;
                                                } else {
                                                    unit = null;
                                                }
                                                Result.m1866constructorimpl(unit);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.sto3", "rem", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void putBytes(String str, byte[] bArr) {
                                            throw new UnsupportedOperationException("put bytes not supported");
                                        }

                                        @Override // X.InterfaceC724002lP
                                        public final void putString(String key, String value) {
                                            Unit unit;
                                            Intrinsics.checkNotNullParameter(key, "key");
                                            Intrinsics.checkNotNullParameter(value, "value");
                                            try {
                                                Keva keva = this.LIZ;
                                                if (keva != null) {
                                                    keva.storeString(key, value);
                                                    unit = Unit.INSTANCE;
                                                } else {
                                                    unit = null;
                                                }
                                                Result.m1866constructorimpl(unit);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.sto3", "putString", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    };
                                }
                            };
                            context3.getApplicationContext();
                            RulerConfig.getClass();
                            if (SettingsManager.getInstance().getIntValue("enable_rule_black_list", 1) == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            RulerConfig.LJIIZILJ = z2;
                            JsonObject jsonObjectLIZIZ9 = c4.LIZIZ();
                            rulerServiceImpl2.getClass();
                            RulerServiceImpl.LJIIIZ(jsonObjectLIZIZ9);
                            JsonObject jsonObjectLIZIZ10 = c4.LIZIZ();
                            if (jsonObjectLIZIZ10 != null && (jsonElement5 = jsonObjectLIZIZ10.get("enable_trie")) != null) {
                                asBoolean7 = jsonElement5.getAsBoolean();
                            } else {
                                asBoolean7 = false;
                            }
                            C721202kx.LJIL = asBoolean7;
                            JsonObject jsonObjectLIZIZ11 = c4.LIZIZ();
                            if (jsonObjectLIZIZ11 != null && (jsonElement4 = jsonObjectLIZIZ11.get("const_pool_optimize")) != null) {
                                asBoolean8 = jsonElement4.getAsBoolean();
                            }
                            C721202kx.LJIILIIL = asBoolean8;
                            JsonObject jsonObjectLIZIZ12 = c4.LIZIZ();
                            if (jsonObjectLIZIZ12 != null && (jsonElement3 = jsonObjectLIZIZ12.get("ab_tag")) != null) {
                                asString = jsonElement3.getAsString();
                            }
                            C721202kx.LJIIJJI(asString);
                            JsonObject jsonObjectLIZIZ13 = c4.LIZIZ();
                            if (jsonObjectLIZIZ13 != null && (jsonElement2 = jsonObjectLIZIZ13.get("enable_quick_executor")) != null) {
                                asBoolean9 = jsonElement2.getAsBoolean();
                            }
                            C721202kx.LJIIZILJ = asBoolean9;
                            Result.m1866constructorimpl(C721202kx.LJJIIJ);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.RulerServiceImpl$init$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        return Unit.INSTANCE;
                    }
                }));
                return Unit.INSTANCE;
            }
        });
        JsonObject jsonObjectLIZIZ = c4.LIZIZ();
        if (jsonObjectLIZIZ != null && (jsonElement = jsonObjectLIZIZ.get("enable_jobs_collecting")) != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = true;
        }
        C721202kx.LJIIL = asBoolean;
        C721202kx.LJIILLIIL = C709802j7.LIZIZ();
        EventCenter.LIZJ("com.ss.android.ugc.aweme.ruler_adapter_impl.StrategyCenterInitializer.init", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl.init.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:107:0x0271  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0271 A[EDGE_INSN: B:136:0x0271->B:107:0x0271 BREAK  A[LOOP:2: B:83:0x01e7->B:86:0x01f1]] */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01c0 A[Catch: all -> 0x0279, TryCatch #0 {all -> 0x0279, blocks: (B:14:0x0057, B:16:0x005b, B:19:0x0066, B:21:0x006e, B:23:0x0076, B:24:0x007f, B:25:0x0084, B:26:0x0085, B:28:0x0099, B:30:0x00a3, B:32:0x00b2, B:33:0x00cd, B:35:0x00d5, B:37:0x00db, B:39:0x00ec, B:41:0x00f8, B:43:0x0103, B:45:0x010d, B:46:0x0111, B:48:0x0115, B:50:0x011d, B:52:0x012c, B:54:0x0130, B:55:0x013d, B:57:0x0141, B:58:0x0156, B:60:0x015c, B:61:0x016d, B:62:0x0174, B:64:0x0178, B:66:0x0180, B:67:0x019a, B:69:0x01a0, B:71:0x01a8, B:73:0x01b8, B:75:0x01c0, B:77:0x01cc, B:79:0x01d5, B:82:0x01e0, B:84:0x01e9, B:86:0x01f1, B:87:0x01f4, B:89:0x0207, B:91:0x020d, B:92:0x0217, B:93:0x021c, B:94:0x021d, B:96:0x0225, B:97:0x022f, B:99:0x0233, B:100:0x023d, B:102:0x0241, B:103:0x0254, B:105:0x025a, B:106:0x026b), top: B:124:0x0057 }] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 703
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl.AnonymousClass2.invoke():java.lang.Object");
            }
        });
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.02jw
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                final RulerServiceImpl rulerServiceImpl = this.a;
                Task.callInBackground(new Callable() { // from class: X.02ky
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Object objCreateFailure;
                        boolean asBoolean2;
                        boolean asBoolean3;
                        String asString;
                        JsonElement jsonElement2;
                        JsonObject asJsonObject;
                        JsonElement jsonElement3;
                        JsonElement jsonElement4;
                        JsonElement jsonElement5;
                        JsonElement jsonElement6;
                        RulerServiceImpl rulerServiceImpl2 = rulerServiceImpl;
                        try {
                            C721202kx.LJIILJJIL(c4.LIZ());
                            C721202kx.LJII = c4.LIZJ();
                            JsonObject jsonObjectLIZIZ2 = c4.LIZIZ();
                            boolean asBoolean4 = true;
                            if (jsonObjectLIZIZ2 != null && (jsonElement6 = jsonObjectLIZIZ2.get("enable_app_log")) != null) {
                                asBoolean2 = jsonElement6.getAsBoolean();
                            } else {
                                asBoolean2 = true;
                            }
                            C721202kx.LJIIIIZZ.LIZIZ = asBoolean2;
                            c4.LIZLLL();
                            C721202kx.LJIIJJI.getClass();
                            JsonObject jsonObjectLIZIZ3 = c4.LIZIZ();
                            if (jsonObjectLIZIZ3 != null && (jsonElement5 = jsonObjectLIZIZ3.get("const_pool_optimize")) != null) {
                                asBoolean3 = jsonElement5.getAsBoolean();
                            } else {
                                asBoolean3 = true;
                            }
                            C721202kx.LJIILIIL = asBoolean3;
                            JsonObject jsonObjectLIZIZ4 = c4.LIZIZ();
                            objCreateFailure = null;
                            if (jsonObjectLIZIZ4 != null && (jsonElement4 = jsonObjectLIZIZ4.get("ab_tag")) != null) {
                                asString = jsonElement4.getAsString();
                            } else {
                                asString = null;
                            }
                            C721202kx.LJIIJJI(asString);
                            JsonObject jsonObjectLIZIZ5 = c4.LIZIZ();
                            if (jsonObjectLIZIZ5 != null && (jsonElement3 = jsonObjectLIZIZ5.get("enable_instruction_list")) != null) {
                                asBoolean4 = jsonElement3.getAsBoolean();
                            }
                            C721202kx.LJIILL = asBoolean4;
                            JsonObject jsonObjectLIZIZ6 = c4.LIZIZ();
                            rulerServiceImpl2.getClass();
                            RulerServiceImpl.LJIIIZ(jsonObjectLIZIZ6);
                            if (C721202kx.LJIILL) {
                                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                                transaction.add((LegoTask) new WriteSettingsToLocalTask());
                                transaction.commit();
                            }
                            JsonObject jsonObjectLIZIZ7 = c4.LIZIZ();
                            if (jsonObjectLIZIZ7 != null && (jsonElement2 = jsonObjectLIZIZ7.get("global_sample_rate")) != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                                C721202kx.LJIILIIL(asJsonObject);
                                objCreateFailure = asJsonObject;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.RulerServiceImpl$init$3$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        return Result.m1865boximpl(objCreateFailure);
                    }
                });
            }
        });
        C721202kx.LJII();
        AtomicLong atomicLong = C1249880iWN.LIZ;
        ALog.d("LynxBridgeHook", "bridge checker init");
        C714302jq c714302jq = C714302jq.LIZLLL;
        c714302jq.LIZ(C715302k0.LIZIZ);
        c714302jq.LIZ(C715102jy.LIZIZ);
        c714302jq.LIZ(new AbstractC714502js() { // from class: X.02jz
            @Override // X.AbstractC714502js
            public final int LIZ() {
                return Providers.GeckoUpdate.getValue();
            }
        });
        InterfaceC714602jt interfaceC714602jt = new InterfaceC714602jt() { // from class: X.0iWL
            @Override // X.InterfaceC714602jt
            public final void LIZ(JsonObject config) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(config, "config");
                try {
                    JsonArray asJsonArray = config.getAsJsonArray("webview_block_list");
                    if (asJsonArray != null) {
                        ALog.d("LynxBridgeHook", "onWebViewConfig Update = " + asJsonArray);
                        C1249850iWK.LIZLLL.LIZ(BridgeCallContext.ContainerType.WebView, C1249880iWN.LIZIZ(C1249880iWN.LIZIZ, asJsonArray, C0A9P.class));
                    }
                    JsonArray asJsonArray2 = config.getAsJsonArray("lynx_block_list");
                    if (asJsonArray2 != null) {
                        ALog.d("LynxBridgeHook", "onLynxConfig Update = " + asJsonArray2);
                        C1249850iWK.LIZLLL.LIZ(BridgeCallContext.ContainerType.Lynx, C1249880iWN.LIZIZ(C1249880iWN.LIZIZ, asJsonArray2, C0A9P.class));
                    }
                    JsonArray asJsonArray3 = config.getAsJsonArray("jsb_param_report_list");
                    if (asJsonArray3 != null) {
                        ALog.d("LynxBridgeHook", "jsb_param_report_list Update = " + asJsonArray3);
                        List listLIZIZ = C1249880iWN.LIZIZ(C1249880iWN.LIZIZ, asJsonArray3, C1249940iWT.class);
                        HashMap<String, C1249940iWT> map = new HashMap<>();
                        Iterator it = ((ArrayList) listLIZIZ).iterator();
                        while (it.hasNext()) {
                            C1249940iWT c1249940iWT = (C1249940iWT) it.next();
                            List<String> listLIZ = c1249940iWT.LIZ();
                            if (listLIZ != null) {
                                Iterator<T> it2 = listLIZ.iterator();
                                while (it2.hasNext()) {
                                    map.put((String) it2.next(), c1249940iWT);
                                }
                            }
                        }
                        synchronized (C1249850iWK.LIZLLL) {
                            C1249850iWK.LIZJ = map;
                        }
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.con1.InitKt$bridgeCheckerInit$1", "ou", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ALog.d("LynxBridgeHook", "onUpdateError " + thM1869exceptionOrNullimpl);
                }
            }
        };
        ArrayList<InterfaceC714602jt> arrayList = C714302jq.LIZIZ;
        synchronized (arrayList) {
            if (!arrayList.contains(interfaceC714602jt)) {
                arrayList.add(interfaceC714602jt);
            }
        }
        C1249880iWN.LIZ();
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.02jx
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                C1249880iWN.LIZ();
            }
        });
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new GeckoInitBridgeConfigInitTask());
        transaction.commit();
    }
}
