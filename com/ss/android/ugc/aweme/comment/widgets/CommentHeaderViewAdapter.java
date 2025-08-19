package com.ss.android.ugc.aweme.comment.widgets;

import X.C1032050cr2;
import X.C1050820dLJ;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt;
import com.ss.android.ugc.aweme.header.MusicLinkCommentHeaderView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class CommentHeaderViewAdapter<T extends AbsCommentHeaderViewExt> extends AbsCommentHeaderView {
    public T j;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIIJJI() {
    }

    public abstract MusicLinkCommentHeaderView LJJ();

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.NONE;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIILJJIL() {
        LJJI();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIILLIIL() {
        LJJI();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIIZILJ() {
        LJJI();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final View LJFF() {
        View view;
        AbsCommentHeaderViewExt absCommentHeaderViewExtLJJI = LJJI();
        if (absCommentHeaderViewExtLJJI != null) {
            view = absCommentHeaderViewExtLJJI.a;
        } else {
            view = null;
        }
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        AbsCommentHeaderViewExt absCommentHeaderViewExtLJJI = LJJI();
        if (absCommentHeaderViewExtLJJI != null) {
            absCommentHeaderViewExtLJJI.LIZLLL();
            return R.layout.__res_0x7f0d047e;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() throws Throwable {
        AbsCommentHeaderViewExt absCommentHeaderViewExtLJJI = LJJI();
        if (absCommentHeaderViewExtLJJI != null) {
            absCommentHeaderViewExtLJJI.LIZ(new C1032050cr2(LJIIIZ(), C1050820dLJ.LIZ(LIZLLL())), true);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() throws Throwable {
        AbsCommentHeaderViewExt absCommentHeaderViewExtLJJI = LJJI();
        if (absCommentHeaderViewExtLJJI != null) {
            absCommentHeaderViewExtLJJI.LIZ(new C1032050cr2(LJIIIZ(), C1050820dLJ.LIZ(LIZLLL())), false);
        }
        super.LJIJ();
    }

    public final T LJJI() {
        if (this.j == null) {
            MusicLinkCommentHeaderView musicLinkCommentHeaderViewLJJ = LJJ();
            Context context = this.a;
            ViewGroup viewGroup = this.b;
            InterfaceC1057970dWq interfaceC1057970dWq = this.c;
            musicLinkCommentHeaderViewLJJ.c = context;
            musicLinkCommentHeaderViewLJJ.d = viewGroup;
            musicLinkCommentHeaderViewLJJ.e = interfaceC1057970dWq;
            this.j = musicLinkCommentHeaderViewLJJ;
        }
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        AbsCommentHeaderViewExt absCommentHeaderViewExtLJJI = LJJI();
        if (absCommentHeaderViewExtLJJI != null) {
            absCommentHeaderViewExtLJJI.LJFF(v);
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentHeaderViewAdapter(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
