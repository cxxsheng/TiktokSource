package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("message_reach_left_sidebar_opt")
/* loaded from: classes.dex */
public final class MsgReachLeftSideBarAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachLeftSideBarAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = MsgReachLeftSideBarAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("message_reach_left_sidebar_opt", "com/ss/android/ugc/aweme/homepage/touch/ab/MsgReachLeftSideBarAB", "ExpGroup2", false));
        }
    });
    public static final String LIZIZ = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId();

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ(String str) {
        if (LIZ() && Intrinsics.areEqual(str, LIZIZ)) {
            return true;
        }
        return false;
    }
}
