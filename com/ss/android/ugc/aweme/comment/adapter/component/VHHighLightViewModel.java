package com.ss.android.ugc.aweme.comment.adapter.component;

import X.C1038850d20;
import X.C1040850d5E;
import X.C1041750d6g;
import X.C1043380d9J;
import X.C1043400d9L;
import X.C1059710dZe;
import X.InterfaceC1041790d6k;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.adapter.component.VHHighLightViewModel;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentAnimManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VHHighLightViewModel extends C1038850d20 {
    public final InterfaceC1041790d6k g;
    public final Lazy h;

    public final CommentAnimManager ml1() {
        return (CommentAnimManager) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void Yk1() {
        C1059710dZe.LIZ(this.g.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0dAW
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                CommentItemViewState commentItemViewState;
                String cid;
                String strMu;
                String fakeId;
                String strMu2;
                String fakeId2;
                String strMu3;
                RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                if (viewHolder instanceof AbstractC1040100d41) {
                    VHHighLightViewModel vHHighLightViewModel = this.LIZ;
                    AbstractC1040100d41 abstractC1040100d41 = (AbstractC1040100d41) viewHolder;
                    vHHighLightViewModel.getClass();
                    ICommentItem iCommentItem = abstractC1040100d41.d;
                    String str = null;
                    if ((iCommentItem instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem) != null && commentItemViewState.LJIL() && vHHighLightViewModel.ml1() != null && vHHighLightViewModel.ml1().LJ != 2 && abstractC1040100d41.c != null && vHHighLightViewModel.g.LIZJ() != null) {
                        InterfaceC1043310d9C interfaceC1043310d9CLIZJ = vHHighLightViewModel.g.LIZJ();
                        CommentRoot<?> commentRootLJIIJJI = vHHighLightViewModel.g.LJIIJJI();
                        if (vHHighLightViewModel.ml1().LIZ) {
                            Comment comment = abstractC1040100d41.c;
                            if (comment != null) {
                                fakeId2 = comment.getFakeId();
                            } else {
                                fakeId2 = null;
                            }
                            if (interfaceC1043310d9CLIZJ != null) {
                                strMu3 = interfaceC1043310d9CLIZJ.Mu();
                            } else {
                                strMu3 = null;
                            }
                            if (TextUtils.equals(fakeId2, strMu3)) {
                                CommentAnimManager commentAnimManagerMl1 = vHHighLightViewModel.ml1();
                                View itemView = abstractC1040100d41.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                commentAnimManagerMl1.LIZ(itemView);
                            }
                        } else {
                            CommentAnimManager commentAnimManagerMl12 = vHHighLightViewModel.ml1();
                            View itemView2 = abstractC1040100d41.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                            commentAnimManagerMl12.LIZ(itemView2);
                        }
                        Comment comment2 = abstractC1040100d41.c;
                        if (comment2 != null) {
                            cid = comment2.getCid();
                        } else {
                            cid = null;
                        }
                        if (interfaceC1043310d9CLIZJ != null) {
                            strMu = interfaceC1043310d9CLIZJ.Mu();
                        } else {
                            strMu = null;
                        }
                        if (!TextUtils.equals(cid, strMu)) {
                            Comment comment3 = abstractC1040100d41.c;
                            if (comment3 != null) {
                                fakeId = comment3.getFakeId();
                            } else {
                                fakeId = null;
                            }
                            if (interfaceC1043310d9CLIZJ != null) {
                                strMu2 = interfaceC1043310d9CLIZJ.Mu();
                            } else {
                                strMu2 = null;
                            }
                            if (!TextUtils.equals(fakeId, strMu2)) {
                                return;
                            }
                        }
                        if (vHHighLightViewModel.ml1().LJ == 0) {
                            CommentAnimManager commentAnimManagerMl13 = vHHighLightViewModel.ml1();
                            ((ValueAnimator) commentAnimManagerMl13.LJFF.getValue()).start();
                            commentAnimManagerMl13.LJ = 1;
                            if (commentRootLJIIJJI != null) {
                                str = commentRootLJIIJJI.LIZ;
                            }
                            C2304211F1c.LIZLLL("HIGHLIGHT_TARGET_COMMENT", str);
                        }
                    }
                }
            }
        });
        C1059710dZe.LIZ(this.g.getAdapter(), C1041750d6g.class, new Consumer() { // from class: X.0dAX
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                RecyclerView.ViewHolder viewHolder = ((C1041750d6g) obj).LIZIZ;
                if (viewHolder instanceof AbstractC1040100d41) {
                    CommentAnimManager commentAnimManagerMl1 = this.LIZ.ml1();
                    View itemView = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    commentAnimManagerMl1.getClass();
                    if (((ArrayList) commentAnimManagerMl1.LIZLLL).remove(itemView)) {
                        itemView.setBackgroundColor(commentAnimManagerMl1.LIZJ);
                    }
                }
            }
        });
        CustomEventDispatcherKt.LIZ(this.g.zd(), C1043380d9J.class, new Consumer() { // from class: X.0dAY
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                if (((C1043380d9J) obj).LIZ.getCommentType() == 1) {
                    this.LIZ.ml1().LIZ = true;
                    this.LIZ.ml1().LJ = 0;
                }
            }
        });
        CustomEventDispatcherKt.LIZ(this.g.zd(), C1043400d9L.class, new Consumer() { // from class: X.0dAZ
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.LIZ.ml1().LJ = 0;
            }
        });
    }

    public VHHighLightViewModel(InterfaceC1041790d6k adapterContext) {
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        this.g = adapterContext;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 210));
    }
}
