package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C0O3W;
import X.C1037980d0b;
import X.C1042300d7Z;
import X.C1043750d9u;
import X.C508610JqK;
import X.InterfaceC1039730d3Q;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListOnReplyCollapseListener implements InterfaceC1039730d3Q {
    public final Fragment a;
    public final C1043750d9u b;
    public CommentRoot<?> c;

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListOnReplyCollapseListener(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.b = c1043750d9uLIZIZ;
        c1043750d9uLIZIZ.a.observe(fragment != 0 ? fragment : activity, new C508610JqK(new ALambdaS908S0100000_24(this, 306)));
    }

    @Override // X.InterfaceC1039730d3Q
    public final void LJJIIJZLJL(CommentReplyButtonStruct commentReplyButtonStruct, C1042300d7Z c1042300d7Z) {
        Comment commentLJFF;
        CommentVHHelper.LIZIZ(this.a);
        this.b.n.setValue(new Pair<>(commentReplyButtonStruct, c1042300d7Z));
        String strLIZIZ = C0O3W.LIZIZ(this.a);
        CommentRoot<?> commentRoot = this.c;
        if (commentReplyButtonStruct != null) {
            commentLJFF = commentReplyButtonStruct.LJFF();
        } else {
            commentLJFF = null;
        }
        CommentVHHelper.LIZ("footer_fold_tap", strLIZIZ, commentRoot, commentLJFF, false, null);
    }
}
