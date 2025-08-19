package com.ss.android.ugc.aweme.header;

import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.comment.widgets.CommentHeaderViewAdapter;
import com.ss.android.ugc.aweme.dsp.social.MusicAndSearchTopBarPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicLinkCommentHeaderAdapter extends CommentHeaderViewAdapter<MusicLinkCommentHeaderView> {
    public static final /* synthetic */ int k = 0;

    @Override // com.ss.android.ugc.aweme.comment.widgets.CommentHeaderViewAdapter
    public final MusicLinkCommentHeaderView LJJ() {
        return new MusicLinkCommentHeaderView(MusicAndSearchTopBarPriority.UnKnow);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicLinkCommentHeaderAdapter(Context context, ViewGroup view, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, view, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
