package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("comment_preload_opt_ab_v2")
/* loaded from: classes33.dex */
public final class CommentPreloadOptAB {
    public static final CommentPreloadOptAB LIZ = new CommentPreloadOptAB();

    @Group(isDefault = true, value = "default")
    public static final CommentPreloadConfig LIZIZ = new CommentPreloadConfig();
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;
    public static final long LJ;
    public static final long LJFF;
    public static final long LJI;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(188));
        LIZJ = lazy;
        LIZLLL = ((CommentPreloadConfig) lazy.getValue()).LIZIZ();
        LJ = ((CommentPreloadConfig) lazy.getValue()).LIZ();
        LJFF = ((CommentPreloadConfig) lazy.getValue()).LIZJ();
        LJI = ((CommentPreloadConfig) lazy.getValue()).LIZLLL();
    }
}
