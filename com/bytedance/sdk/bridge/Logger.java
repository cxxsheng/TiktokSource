package com.bytedance.sdk.bridge;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.api.BridgeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class Logger {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Logger INSTANCE;
    public static final Lazy bridgeService$delegate;

    private final BridgeService getBridgeService() {
        Lazy lazy = bridgeService$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (BridgeService) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Logger.class), "bridgeService", "getBridgeService()Lcom/bytedance/sdk/bridge/api/BridgeService;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        INSTANCE = new Logger();
        bridgeService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(138));
    }

    public final void d(String str, String str2) {
        Boolean boolIsDebug;
        BridgeConfig bridgeConfig = BridgeManager.INSTANCE.getBridgeConfig();
        if (bridgeConfig != null) {
            boolIsDebug = bridgeConfig.isDebug();
        } else {
            boolIsDebug = null;
        }
        Intrinsics.areEqual(boolIsDebug, Boolean.TRUE);
    }

    public final void e(String str, String str2) {
        Boolean boolIsDebug;
        BridgeConfig bridgeConfig = BridgeManager.INSTANCE.getBridgeConfig();
        if (bridgeConfig != null) {
            boolIsDebug = bridgeConfig.isDebug();
        } else {
            boolIsDebug = null;
        }
        Intrinsics.areEqual(boolIsDebug, Boolean.TRUE);
    }

    public final void w(String str, String str2) {
        Boolean boolIsDebug;
        BridgeConfig bridgeConfig = BridgeManager.INSTANCE.getBridgeConfig();
        if (bridgeConfig != null) {
            boolIsDebug = bridgeConfig.isDebug();
        } else {
            boolIsDebug = null;
        }
        Intrinsics.areEqual(boolIsDebug, Boolean.TRUE);
    }

    public final void reportError(String str, String str2) {
        Unit unit;
        try {
            BridgeService bridgeService = INSTANCE.getBridgeService();
            if (bridgeService != null) {
                String strC = O.C("BridgeReport_", str);
                if (str2 == null) {
                    str2 = "";
                }
                bridgeService.reportErrorInfo(strC, str2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.br.Logger", "rer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
