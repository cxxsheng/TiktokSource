package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C01SN;
import X.C376701Rq;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("message_reach_exp_config")
/* loaded from: classes.dex */
public final class MsgReachFrameConfigAB {

    @Group(isDefault = true, value = "不开启")
    public static final C376701Rq LIZ = new C376701Rq(false, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MsgReachFrameConfigAB$config$2) new Function0<C376701Rq>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C376701Rq invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
            C376701Rq c376701Rq2 = (C376701Rq) c385001UvLJ.LJII("message_reach_exp_config", "com/ss/android/ugc/aweme/homepage/touch/ab/MsgReachFrameConfigAB", C376701Rq.class, c376701Rq, "ExpGroup2");
            if (c376701Rq2 != null) {
                return c376701Rq2;
            }
            return c376701Rq;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MsgReachFrameConfigAB$enableTopTabs$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB$enableTopTabs$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (((Boolean) MsgReachFollowAB.LIZ.getValue()).booleanValue()) {
                linkedHashSet.add("homepage_follow");
            }
            if (((Boolean) MsgReachLiveAB.LIZ.getValue()).booleanValue()) {
                linkedHashSet.add("homepage_tablive");
            }
            if (MsgReachLeftSideBarAB.LIZ()) {
                linkedHashSet.add(MsgReachLeftSideBarAB.LIZIZ);
            }
            if (((Boolean) MsgReachMLChannelAB.LIZ.getValue()).booleanValue()) {
                linkedHashSet.add("homepage_mediumvideo");
            }
            if (MsgReachGrouponConfig.LIZIZ()) {
                linkedHashSet.add("homepage_groupon");
            }
            linkedHashSet.addAll((Set) MsgReachTopBarScenesAB.LIZIZ.getValue());
            return linkedHashSet;
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MsgReachFrameConfigAB$enableBottomTabs$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB$enableBottomTabs$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Set<String> set = MsgReachBottomBarScenesAB.LIZ;
            linkedHashSet.addAll((Set) MsgReachBottomBarScenesAB.LIZIZ.getValue());
            return linkedHashSet;
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((MsgReachFrameConfigAB$enableTabs$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB$enableTabs$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll((Set) MsgReachFrameConfigAB.LIZJ.getValue());
            linkedHashSet.addAll((Set) MsgReachFrameConfigAB.LIZLLL.getValue());
            return linkedHashSet;
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB$enable$2
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
            /*
                r2 = this;
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB.LIZIZ
                java.lang.Object r0 = r0.getValue()
                X.01Rq r0 = (X.C376701Rq) r0
                boolean r0 = r0.LIZ()
                if (r0 == 0) goto L24
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB.LJ
                java.lang.Object r0 = r0.getValue()
                java.util.Set r0 = (java.util.Set) r0
                boolean r0 = r0.isEmpty()
                r1 = 1
                r0 = r0 ^ 1
                if (r0 == 0) goto L24
            L1f:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                return r0
            L24:
                r1 = 0
                goto L1f
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB$enable$2.invoke():java.lang.Object");
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static boolean LIZIZ(String str, MsgReachTabType tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (str != null && LIZ()) {
            if (MsgReachBottomBarCompatibleAB.LIZ()) {
                int i = C01SN.LIZ[tabType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return false;
                    }
                    return ((Set) LIZLLL.getValue()).contains(str);
                }
                return ((Set) LIZJ.getValue()).contains(str);
            }
            return ((Set) LJ.getValue()).contains(str);
        }
        return false;
    }
}
