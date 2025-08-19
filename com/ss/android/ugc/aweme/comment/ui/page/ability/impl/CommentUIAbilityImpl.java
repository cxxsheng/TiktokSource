package com.ss.android.ugc.aweme.comment.ui.page.ability.impl;

import X.C1056960dVD;
import X.C1057280dVj;
import X.C1059960da3;
import X.InterfaceC1049030dIQ;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.comment.widget.CommentRecyclerView;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentUIAbilityImpl implements InterfaceC1049030dIQ {
    public final CommentListPageFragment a;
    public RecyclerView b;
    public CommentNestedLayout c;
    public View d;

    @Override // X.InterfaceC1049030dIQ
    public final CommentNestedLayout gh0() {
        return this.c;
    }

    @Override // X.InterfaceC1049030dIQ
    public final int dE0() {
        View view = this.d;
        if (view != null) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    public CommentUIAbilityImpl(CommentListPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        C1059960da3.LIZLLL(fragment, C1057280dVj.class, new ALambdaS908S0100000_24(this, 278));
    }

    @Override // X.InterfaceC1049030dIQ
    public final void LV(boolean z, boolean z2) {
        CommentRecyclerView commentRecyclerView;
        RecyclerView recyclerView = null;
        if (this.b == null) {
            View view = this.a.getView();
            if (view != null) {
                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
            }
            this.b = recyclerView;
        }
        RecyclerView recyclerView2 = this.b;
        if ((recyclerView2 instanceof CommentRecyclerView) && (commentRecyclerView = (CommentRecyclerView) recyclerView2) != null) {
            commentRecyclerView.setFullScreen$aweme_comment_release(z);
        }
        this.a.f.setCommentListFullScreen(z);
        this.a.xV(new C1056960dVD(z, z2));
    }
}
