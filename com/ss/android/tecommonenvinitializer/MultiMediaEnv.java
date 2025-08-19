package com.ss.android.tecommonenvinitializer;

import X.C1766480vxb;
import X.C1766490vxc;
import X.C1766510vxe;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.tecommonenvinitializer.MultiMediaEnvContext;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MultiMediaEnv {
    public static final C1766490vxc LIZ = new C1766490vxc();
    public static final List<String> LIZIZ;
    public static volatile int LIZJ;
    public static final Lazy<C1766480vxb> LIZLLL;
    public static WeakReference<Context> LJ;
    public static MultiMediaEnvContext.HostBuildType LJFF;

    static {
        Object objCreateFailure;
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.local_test.impl.LocalTest", "com.ss.android.ugc.sicily.localtest.api.LocalTestService"});
        LIZIZ = listListOf;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(83));
        LJFF = MultiMediaEnvContext.HostBuildType.OFFICIAL;
        if (LIZJ != 1) {
            if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                Iterator<T> it = listListOf.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    try {
                        objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) it.next());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.tecommonenvinitializer.MultiMediaEnv$Companion", "trySelfInitEnv", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        MultiMediaEnvContext.HostBuildType hostBuildType = MultiMediaEnvContext.HostBuildType.INTERNAL;
                        Intrinsics.checkNotNullParameter(hostBuildType, "<set-?>");
                        LJFF = hostBuildType;
                        C1766490vxc.LIZIZ().LIZ = true;
                        break;
                    }
                }
            }
            LJ = new WeakReference<>(C1766490vxc.LIZ());
            if (C1766510vxe.LJI && !C1766510vxe.LIZ) {
                C1766490vxc.LIZIZ().LIZIZ = true;
            }
            LIZJ = 2;
        }
    }
}
