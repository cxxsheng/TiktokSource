package com.bytedance.ug.sdk.luckycat.impl.xbridge;

import X.C0WCE;
import X.C0WCF;
import X.C0WCG;
import X.C0WCH;
import X.C1155510g4A;
import X.C1160410gC4;
import X.C541650L6a;
import X.C818870Vxa;
import X.C823190WAw;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.xbridge.BridgeScheduleStrategy;
import com.google.gson.Gson;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class BridgeScheduleStrategy {
    public static final BridgeScheduleStrategy INSTANCE;
    public static final C823190WAw fallback;
    public static JSONObject settingsJson;
    public static C0WCE strategy;
    public static C541650L6a strategySettings;

    public final C541650L6a getStrategySettings() {
        return strategySettings;
    }

    static {
        BridgeScheduleStrategy bridgeScheduleStrategy = new BridgeScheduleStrategy();
        INSTANCE = bridgeScheduleStrategy;
        strategy = new C823190WAw();
        fallback = new C823190WAw();
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        C0WCF c0wcf = new C0WCG() { // from class: X.0WCF
            @Override // X.C0WCG
            public final void LIZ(JSONObject jSONObject) {
                BridgeScheduleStrategy.INSTANCE.tryUpdateSettings();
            }
        };
        C1155510g4A c1155510g4A = luckyCatSettingsManger.LIZ;
        synchronized (c1155510g4A.a) {
            ((CopyOnWriteArrayList) c1155510g4A.a).add(c0wcf);
        }
        bridgeScheduleStrategy.tryUpdateSettings();
    }

    public final void tryUpdateSettings() {
        JSONObject jSONObject;
        Object objCreateFailure;
        Integer numValueOf;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("bridge_async_execute");
        Integer numValueOf2 = null;
        if (objLJIIJ != null) {
            try {
                jSONObject = (JSONObject) objLJIIJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getBridgeScheduleStrategy", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            jSONObject = null;
        }
        synchronized (this) {
            if (Intrinsics.areEqual(settingsJson, jSONObject)) {
                return;
            }
            settingsJson = jSONObject;
            C541650L6a c541650L6a = strategySettings;
            try {
                objCreateFailure = (C541650L6a) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C541650L6a.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.xb.BridgeScheduleStrategy", "tryUpdateSettings", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            C541650L6a c541650L6a2 = strategySettings;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = c541650L6a2;
            }
            C541650L6a c541650L6a3 = (C541650L6a) objCreateFailure;
            strategySettings = c541650L6a3;
            if (c541650L6a3 != null) {
                numValueOf = Integer.valueOf(c541650L6a3.LIZIZ());
            } else {
                numValueOf = null;
            }
            if (c541650L6a != null) {
                numValueOf2 = Integer.valueOf(c541650L6a.LIZIZ());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                return;
            }
            strategy.destroy();
            C0WCE orCreateStrategy = INSTANCE.getOrCreateStrategy(c541650L6a3);
            orCreateStrategy.prepare();
            strategy = orCreateStrategy;
            C1160410gC4.LIZJ("BridgeThreadStrategy", "strategy = " + jSONObject);
        }
    }

    private final C0WCE getOrCreateStrategy(C541650L6a c541650L6a) {
        Integer numValueOf;
        if (c541650L6a != null && (numValueOf = Integer.valueOf(c541650L6a.LIZIZ())) != null) {
            if (numValueOf.intValue() == 1) {
                return new C0WCH(fallback);
            }
            if (numValueOf.intValue() == 2) {
                return new C0WCE() { // from class: X.0WAx
                    @Override // X.C0WCE
                    public final void destroy() {
                    }

                    @Override // X.C0WCE
                    public final void prepare() {
                    }

                    @Override // X.C0WCE
                    public final void LIZ(String str, Function0<Unit> function0) {
                        function0.invoke();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" run on lynxJs thread");
                        C1160410gC4.LIZJ("BridgeThreadStrategy", StringBuilderCache.release(sb));
                    }
                };
            }
        }
        return new C823190WAw();
    }

    public final void schedule(String str, Runnable runnable) {
        schedule(str, new ALambdaS851S0100000_20(runnable, 234));
    }

    public final void schedule(String str, Function0<Unit> function0) {
        C541650L6a c541650L6a = strategySettings;
        if (c541650L6a != null && c541650L6a.LIZ().contains(str)) {
            strategy.LIZ(str, function0);
        } else {
            fallback.LIZ(str, function0);
        }
    }
}
