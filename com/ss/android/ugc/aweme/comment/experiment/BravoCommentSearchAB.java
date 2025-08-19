package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("bravo_comment_search")
/* loaded from: classes18.dex */
public final class BravoCommentSearchAB {
    public static final BravoCommentSearchAB INSTANCE = new BravoCommentSearchAB();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS322S0000000_24.get$arr$(76));

    public final boolean getEnabled() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
