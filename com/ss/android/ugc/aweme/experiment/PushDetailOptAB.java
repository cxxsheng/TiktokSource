package com.ss.android.ugc.aweme.experiment;

import X.C1276020jCX;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("push_detail_opt_ab")
/* loaded from: classes21.dex */
public final class PushDetailOptAB {
    public static boolean LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C1276020jCX LIZIZ = new C1276020jCX();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(775));

    @JvmStatic
    public static final void LIZ() {
        C1276020jCX c1276020jCX;
        try {
            ABManager aBManager = ABManager.getInstance();
            c1276020jCX = LIZIZ;
            C1276020jCX c1276020jCX2 = (C1276020jCX) aBManager.getValueSafely(true, "push_detail_opt_ab", 31744, C1276020jCX.class, c1276020jCX);
            if (c1276020jCX2 != null) {
                c1276020jCX = c1276020jCX2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.pus49", "u", "java/lang/Throwable", ProfileManager.VERSION);
            c1276020jCX = LIZIZ;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("push_detail_opt_config", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("enable", c1276020jCX.LIZ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("pre_render", c1276020jCX.LJ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("pre_holder", c1276020jCX.LIZLLL());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("holder_count", c1276020jCX.LIZIZ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("holder_delay", c1276020jCX.LIZJ());
    }
}
