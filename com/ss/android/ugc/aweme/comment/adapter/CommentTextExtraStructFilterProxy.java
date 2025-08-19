package com.ss.android.ugc.aweme.comment.adapter;

import X.InterfaceC861590XkI;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes15.dex */
public final class CommentTextExtraStructFilterProxy implements InterfaceC861590XkI {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(66));

    @Override // X.InterfaceC861590XkI
    public final boolean LIZ(TextExtraStruct textExtraStruct) {
        return ((CommonTextExtraFilter) this.LIZ.getValue()).LIZ(textExtraStruct);
    }
}
