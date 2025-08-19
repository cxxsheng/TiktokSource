package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C01RS;
import X.C1BXN;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("message_reach_groupon_migrate_config")
/* loaded from: classes.dex */
public final class MsgReachGrouponConfig {

    @Group(isDefault = true, value = "不开启")
    public static final C01RS LIZ = new C01RS(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<C01RS>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01RS invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C01RS c01rs = MsgReachGrouponConfig.LIZ;
            C01RS c01rs2 = (C01RS) c385001UvLJ.LJII("message_reach_groupon_migrate_config", "com/ss/android/ugc/aweme/homepage/touch/ab/MsgReachGrouponConfig", C01RS.class, c01rs, "ExpGroup3");
            if (c01rs2 != null) {
                return c01rs2;
            }
            return c01rs;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MsgReachGrouponConfig$isGroupBuyTabExist$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig$isGroupBuyTabExist$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(C1BXN.LIZIZ.z7());
        }
    });

    public static boolean LIZIZ() {
        return ((C01RS) LIZIZ.getValue()).LIZIZ();
    }

    public static boolean LIZ() {
        if (LIZIZ() && ((C01RS) LIZIZ.getValue()).LIZ() && ((Boolean) LIZJ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
