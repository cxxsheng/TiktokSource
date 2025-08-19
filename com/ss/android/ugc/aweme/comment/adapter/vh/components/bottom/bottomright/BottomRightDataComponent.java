package com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright;

import X.AbstractC1038310d18;
import X.C1033860ctx;
import X.C1038060d0j;
import X.C1038110d0o;
import X.C1038120d0p;
import X.C1038390d1G;
import X.C1040300d4L;
import X.C895003Uz;
import X.InterfaceC1029900cnZ;
import X.InterfaceC1038010d0e;
import X.InterfaceC1038070d0k;
import X.InterfaceC1038090d0m;
import X.InterfaceC1039280d2h;
import X.InterfaceC961310b0w;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.base.ElementComponentType;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.InteractiveViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForDiggBuryChain;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BottomRightDataComponent extends AbstractC1038310d18<C1038060d0j> implements InterfaceC1038070d0k {
    public final C1038120d0p LJI = new InterfaceC1038010d0e() { // from class: X.0d0p
        @Override // X.InterfaceC1038010d0e
        public final void LIZ(C1040310d4M c1040310d4M) {
            C644350P9a c644350P9a;
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.LIZ);
            if (vHSharedDataComponentLIZIZ != null) {
                c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
            } else {
                c644350P9a = null;
            }
            C1039670d3K.LJI(c644350P9a, c1040310d4M);
        }

        @Override // X.InterfaceC1038010d0e
        public final void LIZIZ(Comment comment, C1040310d4M c1040310d4M) {
            C644350P9a c644350P9a;
            VideoCommentPageParam videoCommentPageParamLJJIIZI;
            Intrinsics.checkNotNullParameter(comment, "comment");
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.LIZ);
            String eventType = null;
            if (vHSharedDataComponentLIZIZ != null) {
                c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
            } else {
                c644350P9a = null;
            }
            int adapterPosition = this.LIZ.LJIIJJI().getAdapterPosition();
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this.LIZ);
            if (vHSharedDataComponentLIZIZ2 != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ2.LJJIIZI()) != null) {
                eventType = videoCommentPageParamLJJIIZI.getEventType();
            }
            C1039670d3K.LJFF(c644350P9a, comment, adapterPosition, TextUtils.equals(eventType, "comment_board"), c1040310d4M);
        }
    };
    public final C1038110d0o LJII = new InterfaceC1038090d0m() { // from class: X.0d0o
        @Override // X.InterfaceC1038090d0m
        public final void LIZ(Comment comment) {
            C644350P9a c644350P9a;
            Intrinsics.checkNotNullParameter(comment, "comment");
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.LIZ);
            if (vHSharedDataComponentLIZIZ != null) {
                c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
            } else {
                c644350P9a = null;
            }
            C1039670d3K.LJ(c644350P9a, comment, this.LIZ.LJIIJJI().getAdapterPosition());
        }
    };
    public final C1033860ctx LJIIIIZZ = new InterfaceC1029900cnZ() { // from class: X.0ctx
        @Override // X.InterfaceC1029900cnZ
        public final void LIZ(Comment comment) {
            C644350P9a c644350P9a;
            Intrinsics.checkNotNullParameter(comment, "comment");
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.LIZ);
            if (vHSharedDataComponentLIZIZ != null) {
                c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
            } else {
                c644350P9a = null;
            }
            C1039670d3K.LIZJ(c644350P9a, comment);
        }
    };
    public final InteractiveViewModel LJIIIZ = new InteractiveViewModel(0);
    public Comment LJIIJ;

    @Override // X.AbstractC1038310d18
    public final ElementComponentType LJJI() {
        return ElementComponentType.UNDEFINED;
    }

    @Override // X.InterfaceC1038070d0k
    public final InteractiveViewModel Z8() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1038070d0k
    public final C1033860ctx a9() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1038070d0k
    public final C1038120d0p b9() {
        return this.LJI;
    }

    @Override // X.InterfaceC1038070d0k
    public final C1038110d0o c9() {
        return this.LJII;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJI(Object obj) {
        if (CommentFeatureSettingsForDiggBuryChain.LIZ() && (obj instanceof C1038060d0j)) {
            return (C1038060d0j) obj;
        }
        return null;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        C1038060d0j state = (C1038060d0j) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState = state.LIZ;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        boolean z = !Intrinsics.areEqual(this.LJIIJ, comment);
        this.LJIIJ = comment;
        if (z) {
            this.LJIIIZ.LIZ(new C1040300d4L(state.LIZIZ, state.LIZJ, this, state.LIZ, null));
        }
    }

    @Override // X.AbstractC1038310d18
    public final View LJJ(View itemView, RecyclerView.ViewHolder holder) {
        InterfaceC1039280d2h interfaceC1039280d2h;
        Object context;
        LifecycleOwner lifecycleOwner;
        InterfaceC1039280d2h interfaceC1039280d2h2;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (CommentFeatureSettingsForDiggBuryChain.LIZ()) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h2 = vHSharedDataComponentLIZIZ.LJII) != null && (fragment = interfaceC1039280d2h2.getFragment()) != null) {
                C895003Uz.LIZIZ(fragment, new ALambdaS855S0100000_24(this, 231));
            } else {
                VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ2 != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ2.LJII) != null && (context = interfaceC1039280d2h.getContext()) != null) {
                    if (context instanceof LifecycleOwner) {
                        lifecycleOwner = (LifecycleOwner) context;
                    } else {
                        lifecycleOwner = null;
                    }
                    C895003Uz.LIZIZ(lifecycleOwner, new ALambdaS855S0100000_24(this, 232));
                }
            }
        }
        super.LJJ(itemView, holder);
        return null;
    }
}
