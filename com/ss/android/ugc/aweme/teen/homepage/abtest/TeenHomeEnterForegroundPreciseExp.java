package com.ss.android.ugc.aweme.teen.homepage.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey(preciseExperiment = true, value = "teen_home_enter_foreground_to_recommend_precise")
/* loaded from: classes17.dex */
public final class TeenHomeEnterForegroundPreciseExp {
    public static final TeenHomeEnterForegroundPreciseExp LIZ = new TeenHomeEnterForegroundPreciseExp();

    @Group(isDefault = true, value = "不开启")
    public static final TeenHomeEnterForegroundConfig LIZIZ = new TeenHomeEnterForegroundConfig(false, 0.0d);
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;
    public static final double LJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(861));
        LIZJ = lazy;
        if (((TeenHomeEnterForegroundConfig) lazy.getValue()).getEnable() && ((TeenHomeEnterForegroundConfig) lazy.getValue()).getDurationMinutes() > 0.0d) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        ((TeenHomeEnterForegroundConfig) lazy.getValue()).getDurationMinutes();
        LJ = ((TeenHomeEnterForegroundConfig) lazy.getValue()).getDurationMinutes() * 60000;
    }
}
