package com.ss.android.ugc.pendant_base.pipeline.video;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class VideoPendantPosition {
    public static final Lazy LIZ;
    public static float LIZIZ;
    public static float LIZJ;
    public static final Lazy LIZLLL;
    public static float LJ;
    public static boolean LJFF;

    public static float LIZ() {
        return ((Number) LIZLLL.getValue()).floatValue();
    }

    static {
        float fDip2Px;
        float fQueryInitialPositionX;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(607));
        LIZ = lazy;
        if (((IGoldBoosterService) lazy.getValue()).isHomePageOhrPredict()) {
            fDip2Px = ((IGoldBoosterService) lazy.getValue()).queryInitialPositionY();
        } else {
            fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 128.0f);
        }
        LIZIZ = fDip2Px;
        if (((IGoldBoosterService) lazy.getValue()).isHomePageOhrPredict()) {
            fQueryInitialPositionX = ((IGoldBoosterService) lazy.getValue()).queryInitialPositionX();
        } else {
            fQueryInitialPositionX = 0.0f;
        }
        LIZJ = fQueryInitialPositionX;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(948));
        LJFF = true;
    }
}
