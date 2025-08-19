package com.ss.android.ugc.aweme.longvideoplus.abtest;

import X.C20301414Oz;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("long_video_plus_feed_style_new_exp_opt")
/* loaded from: classes37.dex */
public final class LongVideoStyleOptExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C20301414Oz LIZ = new C20301414Oz(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(464));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(465));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(466));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(467));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }
}
