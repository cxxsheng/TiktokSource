package com.ss.android.ugc.aweme.comment.ui.list.ability.impl;

import X.C1057280dVj;
import X.C1059960da3;
import X.InterfaceC1054110dQc;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListUIAbilityImpl implements InterfaceC1054110dQc {
    public RecyclerView a;

    @Override // X.InterfaceC1054110dQc
    public final RecyclerView LJJLIIIJJIZ() {
        return this.a;
    }

    public CommentListUIAbilityImpl(CommentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1059960da3.LIZLLL(fragment, C1057280dVj.class, new ALambdaS908S0100000_24(this, 261));
    }
}
