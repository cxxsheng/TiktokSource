package com.bytedance.android.shopping.anchorv3.commentv2.taglist.list;

import X.C15PQ;
import X.C20556415Pb;
import Y.AObjectS179S0100000_42;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.anchorv3.commentv2.base.BaseCommentLogic;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;

/* loaded from: classes38.dex */
public final class CommentListLogic extends BaseCommentLogic<C20556415Pb> {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 35));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 36));

    @Override // X.C15PP
    public final void LIZ() {
        Fragment fragment;
        CommentViewModelV2 commentViewModelV2LJI;
        MutableLiveData adapterData;
        C15PQ c15pq = this.LIZJ;
        if (c15pq != null && (fragment = c15pq.LIZIZ) != null && (commentViewModelV2LJI = LJI()) != null && (adapterData = commentViewModelV2LJI.getAdapterData()) != null) {
            adapterData.observe(fragment, new AObjectS179S0100000_42(this, 36));
        }
    }
}
