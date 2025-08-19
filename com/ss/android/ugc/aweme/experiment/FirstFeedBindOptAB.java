package com.ss.android.ugc.aweme.experiment;

import X.C0UON;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("first_feed_bind_opt_ab")
/* loaded from: classes13.dex */
public final class FirstFeedBindOptAB {
    public static final FirstFeedBindOptAB LIZ = new FirstFeedBindOptAB();

    @Group(isDefault = true, value = "default")
    public static final C0UON LIZIZ = new C0UON();
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(486));
        LIZJ = lazy;
        LIZLLL = ((C0UON) lazy.getValue()).LIZIZ();
    }
}
