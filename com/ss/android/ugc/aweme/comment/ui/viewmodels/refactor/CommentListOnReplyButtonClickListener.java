package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C0O3W;
import X.C1037980d0b;
import X.C1042300d7Z;
import X.C1043750d9u;
import X.C1059010dYW;
import X.C1059020dYX;
import X.C508600JqJ;
import X.InterfaceC1039710d3O;
import X.InterfaceC1051350dMA;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListOnReplyButtonClickListener implements InterfaceC1039710d3O {
    public final Fragment a;
    public final C1043750d9u b;
    public CommentRoot<?> c;
    public VideoCommentPageParam d;

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListOnReplyButtonClickListener(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.b = c1043750d9uLIZIZ;
        activity = fragment != 0 ? fragment : activity;
        c1043750d9uLIZIZ.a.observe(activity, new C508600JqJ(new ALambdaS908S0100000_24(this, 304)));
        c1043750d9uLIZIZ.b.observe(activity, new C508600JqJ(new ALambdaS908S0100000_24(this, 305)));
    }

    @Override // X.InterfaceC1039710d3O
    public final void LJIILLIIL(CommentReplyButtonStruct commentReplyButtonStruct, C1042300d7Z c1042300d7Z) {
        String eventType;
        Comment commentLJFF;
        CommentVHHelper.LIZIZ(this.a);
        VideoCommentPageParam value = this.d;
        if ((value == null && (value = this.b.b.getValue()) == null) || (eventType = value.getEventType()) == null) {
            eventType = "";
        }
        CommentRoot<?> commentRoot = this.c;
        VideoCommentPageParam value2 = this.d;
        if (value2 == null) {
            value2 = this.b.b.getValue();
        }
        C1059010dYW.LIZIZ(false, "replylist", false, eventType, new C1059020dYX(value2, commentRoot), false, true, 32);
        this.b.k.setValue(new Pair<>(commentReplyButtonStruct, c1042300d7Z));
        String strLIZIZ = C0O3W.LIZIZ(this.a);
        CommentRoot<?> commentRoot2 = this.c;
        InterfaceC1051350dMA commentTrackNode = null;
        if (commentReplyButtonStruct != null) {
            commentLJFF = commentReplyButtonStruct.LJFF();
        } else {
            commentLJFF = null;
        }
        VideoCommentPageParam value3 = this.d;
        if (value3 != null || (value3 = this.b.b.getValue()) != null) {
            commentTrackNode = value3.getCommentTrackNode();
        }
        CommentVHHelper.LIZ("footer_unfold_tap", strLIZIZ, commentRoot2, commentLJFF, false, commentTrackNode);
    }
}
