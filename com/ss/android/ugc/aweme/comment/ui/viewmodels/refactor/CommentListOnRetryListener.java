package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C1037980d0b;
import X.C1043750d9u;
import X.C508620JqL;
import X.InterfaceC1039770d3U;
import X.InterfaceC1046730dEi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListOnRetryListener implements InterfaceC1039770d3U {
    public final FragmentActivity a;
    public final Fragment b;
    public final InterfaceC1046730dEi c;
    public final C1043750d9u d;
    public CommentRoot<?> e;
    public VideoCommentPageParam f;

    @Override // X.InterfaceC1039770d3U
    public final void LJIJJLI(Comment comment) {
        Fragment fragment = this.b;
        FragmentActivity fragmentActivity = this.a;
        VideoCommentPageParam value = this.f;
        if (value == null) {
            value = this.d.b.getValue();
        }
        CommentVHHelper.LIZLLL(comment, fragment, fragmentActivity, value, this.e, this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListOnRetryListener(FragmentActivity activity, Fragment fragment, InterfaceC1046730dEi interfaceC1046730dEi) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        this.c = interfaceC1046730dEi;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.d = c1043750d9uLIZIZ;
        activity = fragment != 0 ? fragment : activity;
        c1043750d9uLIZIZ.a.observe(activity, new C508620JqL(new ALambdaS908S0100000_24(this, 307)));
        c1043750d9uLIZIZ.b.observe(activity, new C508620JqL(new ALambdaS908S0100000_24(this, 308)));
    }
}
