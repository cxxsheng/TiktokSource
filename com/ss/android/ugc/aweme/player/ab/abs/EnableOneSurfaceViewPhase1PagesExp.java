package com.ss.android.ugc.aweme.player.ab.abs;

import X.C01QD;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_one_surface_view_phase1_pages")
/* loaded from: classes.dex */
public final class EnableOneSurfaceViewPhase1PagesExp {
    public static final Lazy LIZ = PlayerJatoExpKt.LIZJ(null, (EnableOneSurfaceViewPhase1PagesExp$expValue$2) new Function0<C01QD>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01QD invoke() {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = EnableOneSurfaceViewPhase1PagesExp.LIZ;
            return (C01QD) aBManager.getValueSafely(true, "enable_one_surface_view_phase1_pages", 31744, C01QD.class, null);
        }
    });

    @JvmStatic
    public static final boolean LIZ(final String str) {
        Object objInvoke = Boolean.FALSE;
        try {
            objInvoke = new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp$isEnable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    List<String> listLIZ;
                    boolean zContains = false;
                    if (!TextUtils.isEmpty(str)) {
                        Lazy lazy = EnableOneSurfaceViewPhase1PagesExp.LIZ;
                        C01QD c01qd = (C01QD) EnableOneSurfaceViewPhase1PagesExp.LIZ.getValue();
                        if (c01qd != null && (listLIZ = c01qd.LIZ()) != null) {
                            zContains = CollectionsKt___CollectionsKt.contains(listLIZ, str);
                        }
                    }
                    return Boolean.valueOf(zContains);
                }
            }.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.ab.abs5.ena1", "safg", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) objInvoke).booleanValue();
    }
}
