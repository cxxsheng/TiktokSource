package com.bytedance.android.shopping.anchorv3.commentv2.base;

import X.C15PC;
import X.C15PO;
import X.C15PQ;
import android.content.Context;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;

/* loaded from: classes38.dex */
public class BaseCommentLogic<State extends C15PC> extends C15PO<State> {
    public C15PQ LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((BaseCommentLogic) this, 26));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((BaseCommentLogic) this, 25));

    public final Context LJFF() {
        return (Context) this.LJ.getValue();
    }

    public final CommentViewModelV2 LJI() {
        return (CommentViewModelV2) this.LIZLLL.getValue();
    }
}
