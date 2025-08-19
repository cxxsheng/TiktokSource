package com.ss.android.ugc.aweme.player.ab.abs;

import X.C01QE;
import X.C1FRX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS133S1000000_40;

@ABKey("player_page_enable_surface_view")
/* loaded from: classes36.dex */
public final class EnableSurfaceViewExp {

    @Group(isDefault = true, value = "关闭")
    public static final C01QE LIZ;
    public static final Lazy LIZIZ;

    static {
        C01QE c01qe;
        if (C1FRX.LIZ()) {
            c01qe = new C01QE(CollectionsKt__CollectionsJVMKt.listOf("homepage_mediumvideo"));
        } else {
            c01qe = null;
        }
        LIZ = c01qe;
        LIZIZ = PlayerJatoExpKt.LIZJ(c01qe, AFLambdaS338S0000000_40.get$arr$(743));
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        Object objInvoke = Boolean.FALSE;
        try {
            objInvoke = new ALambdaS133S1000000_40(str, 4).invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.ab.abs5.ena9", "saf", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) objInvoke).booleanValue();
    }
}
