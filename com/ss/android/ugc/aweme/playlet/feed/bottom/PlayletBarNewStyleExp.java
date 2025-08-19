package com.ss.android.ugc.aweme.playlet.feed.bottom;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("playlet_bar_new_style")
/* loaded from: classes50.dex */
public final class PlayletBarNewStyleExp {

    @Group(isDefault = true, value = "线上对照")
    public static final PlayletBarNewStyleOptConfig LIZ = new PlayletBarNewStyleOptConfig(false, "", "", false, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(336));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(337));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(339));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(340));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(338));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(341));

    public static PlayletBarNewStyleOptConfig LIZ() {
        return (PlayletBarNewStyleOptConfig) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }
}
