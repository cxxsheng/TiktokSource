package com.ss.android.ugc.aweme.music.v2.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("music_detail_page_style_optimized")
/* loaded from: classes22.dex */
public final class MusicDetailPageStyleOptimized {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(432));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(429));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(430));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(431));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(433));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(434));

    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static final boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static final boolean LIZLLL() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static final boolean LJ() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static int LJFF() {
        return ABManager.getInstance().getIntValue(true, "music_detail_page_style_optimized", 31744, 0);
    }
}
