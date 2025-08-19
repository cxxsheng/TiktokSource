package com.bytedance.kmp.gamecp.api;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class GameCpInitializer {
    public static final GameCpInitializer INSTANCE = new GameCpInitializer();
    public static boolean mHasInit;

    public final void init() {
        Object objCreateFailure;
        synchronized (this) {
            if (!mHasInit) {
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.kmp.gamecp.impl.GameCpInitializerImpl", true, INSTANCE.getClass().getClassLoader()).getDeclaredMethod("ensureInitialized", new Class[0]), null, new Object[0]) != null) {
                        mHasInit = true;
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.km.g.api.GameCpInitializer", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        }
    }
}
