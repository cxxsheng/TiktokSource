package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("search_card_author_comment_adjust_type")
/* loaded from: classes18.dex */
public final class SearchMixCardCommentOptimize {
    public static final SearchMixCardCommentOptimize INSTANCE = new SearchMixCardCommentOptimize();

    @Group("头像放大，昵称加粗，评论区'查看表情'改为蓝色")
    public static final int LIZ = 1;

    @Group("头像放大，昵称加粗，评论区'查看表情'改为蓝色，外露评论面板点赞位置调整")
    public static final int LIZIZ = 2;

    @Group("新实验  实验组1，UI修改，点赞不变")
    public static final int LIZJ = 3;

    @Group("新实验 实验组2，UI修改，点赞结构改变")
    public static final int LIZLLL = 4;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(288));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(285));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(284));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(286));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(287));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(283));

    public static int LIZ() {
        return ((Number) LJ.getValue()).intValue();
    }

    public final boolean getEnable() {
        return ((Boolean) LJIIIZ.getValue()).booleanValue();
    }

    public final boolean getEnableCommentExp() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }
}
