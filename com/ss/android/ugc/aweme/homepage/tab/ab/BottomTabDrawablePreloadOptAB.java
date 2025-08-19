package com.ss.android.ugc.aweme.homepage.tab.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bottom_tab_drawable_preload_opt")
/* loaded from: classes.dex */
public final class BottomTabDrawablePreloadOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BottomTabDrawablePreloadOptAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.tab.ab.BottomTabDrawablePreloadOptAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = BottomTabDrawablePreloadOptAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("bottom_tab_drawable_preload_opt", "com/ss/android/ugc/aweme/homepage/tab/ab/BottomTabDrawablePreloadOptAB", "default", false));
        }
    });
}
