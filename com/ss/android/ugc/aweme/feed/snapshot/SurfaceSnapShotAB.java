package com.ss.android.ugc.aweme.feed.snapshot;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("surface_snapshot_ab")
/* loaded from: classes.dex */
public final class SurfaceSnapShotAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SurfaceSnapShotAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB$enable$2
        /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
            /*
                r5 = this;
                int r1 = android.os.Build.VERSION.SDK_INT
                r0 = 24
                r3 = 0
                if (r1 < r0) goto L57
                com.ss.android.ugc.aweme.feed.snapshot.SnapShotOptConfig r0 = com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB.LIZ()
                boolean r0 = r0.getEnable()
                if (r0 == 0) goto L57
                java.lang.String r0 = "ab_repo_cold_boot"
                X.01Uv r4 = X.C385001Uv.LJ(r0)
                java.lang.String r2 = "player_enable_surface_surfaceview"
                java.lang.String r1 = "com/ss/android/ugc/aweme/player/ab/abs/PlayerAbEnableSurfaceViewExp"
                java.lang.String r0 = "ExpGroup1"
                int r1 = r4.LIZJ(r3, r2, r1, r0)
                r0 = 1
                if (r1 != r0) goto L57
                java.lang.Boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isSessionStartOrPrepareSynchronized()
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L57
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB.LIZLLL
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto L57
                com.ss.android.ugc.aweme.feed.snapshot.SnapShotOptConfig r0 = com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB.LIZ()
                boolean r0 = r0.getCompatibleHome()
                if (r0 != 0) goto L56
                com.ss.android.ugc.aweme.service.BootHomeStyleService$Companion r0 = com.ss.android.ugc.aweme.service.BootHomeStyleService.LIZ
                r0.getClass()
                com.ss.android.ugc.aweme.service.BootHomeStyleService r0 = com.ss.android.ugc.aweme.service.BootHomeStyleService.Companion.LIZ()
                boolean r0 = r0.LIZJ()
                if (r0 != 0) goto L57
            L56:
                r3 = 1
            L57:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB$enable$2.invoke():java.lang.Object");
        }
    });

    @Group(isDefault = true)
    public static final SnapShotOptConfig LIZIZ = new SnapShotOptConfig();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SurfaceSnapShotAB$config$2) new Function0<SnapShotOptConfig>() { // from class: com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ SnapShotOptConfig invoke() {
            SnapShotOptConfig snapShotOptConfig = (SnapShotOptConfig) C385001Uv.LJ("ab_repo_cold_boot").LJII("surface_snapshot_ab", "com/ss/android/ugc/aweme/feed/snapshot/SurfaceSnapShotAB", SnapShotOptConfig.class, SurfaceSnapShotAB.LIZIZ, "ExpGroup1");
            if (snapShotOptConfig == null) {
                return new SnapShotOptConfig();
            }
            return snapShotOptConfig;
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(282));

    public static final SnapShotOptConfig LIZ() {
        return (SnapShotOptConfig) LIZJ.getValue();
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
