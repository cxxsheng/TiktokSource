package com.bytedance.android.shopping.commentv3.uitree.title;

import X.C15RP;
import X.C20556615Pd;
import X.C20559515Qg;
import Y.AObjectS179S0100000_42;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.commentv3.base.BaseCommentLogic;
import com.bytedance.android.shopping.commentv3.data.CommentDataCenter;
import kotlin.jvm.internal.ALambdaS926S0100000_42;

/* loaded from: classes38.dex */
public final class CommentTitleLogic extends BaseCommentLogic<C20556615Pd> {
    @Override // X.C15QW
    public final void LIZ() {
        Fragment fragment;
        C15RP c15rp;
        LJ(new ALambdaS926S0100000_42(this, 78));
        C20559515Qg c20559515Qg = this.LIZJ;
        if (c20559515Qg != null && (fragment = c20559515Qg.LIZIZ) != null && (c15rp = this.LIZLLL) != null) {
            AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 53);
            CommentDataCenter commentDataCenter = c15rp.LJFF;
            commentDataCenter.getClass();
            commentDataCenter.LJIJ.observe(fragment, aObjectS179S0100000_42);
        }
    }
}
