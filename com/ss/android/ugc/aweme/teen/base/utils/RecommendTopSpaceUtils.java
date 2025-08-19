package com.ss.android.ugc.aweme.teen.base.utils;

import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class RecommendTopSpaceUtils {
    public static final RecommendTopSpaceUtils INSTANCE;
    public static final Lazy LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;

    public final int getC2FakeTeenHomeTabLayoutMarginTop() {
        return LIZJ;
    }

    public final int getTeenHomeTabLayoutMarginTop() {
        return LIZIZ;
    }

    public final int getStatusBarHeight() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        RecommendTopSpaceUtils recommendTopSpaceUtils = new RecommendTopSpaceUtils();
        INSTANCE = recommendTopSpaceUtils;
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(540));
        int statusBarHeight = recommendTopSpaceUtils.getStatusBarHeight() + UnitUtils.dp2px(4);
        LIZIZ = statusBarHeight;
        LIZJ = statusBarHeight + UnitUtils.dp2px(3);
    }
}
