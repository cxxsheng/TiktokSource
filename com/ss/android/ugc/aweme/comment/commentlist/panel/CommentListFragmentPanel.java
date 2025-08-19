package com.ss.android.ugc.aweme.comment.commentlist.panel;

import X.AbstractC1044100dAT;
import X.AbstractC1047660dGD;
import X.AbstractC1053660dPt;
import X.AbstractC1055530dSu;
import X.C1037980d0b;
import X.C1041130d5g;
import X.C1041280d5v;
import X.C1041300d5x;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044770dBY;
import X.C1047690dGG;
import X.C1049200dIh;
import X.C1053960dQN;
import X.C1054020dQT;
import X.C1056400dUJ;
import X.C2234501CQz;
import X.C840703Ac;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044830dBe;
import X.InterfaceC1047440dFr;
import X.InterfaceC1048240dH9;
import X.InterfaceC1061360dcJ;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentRVModule;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class CommentListFragmentPanel extends AbstractC1055530dSu<C1047690dGG> implements InterfaceC1047440dFr {
    public final Fragment a;
    public final InterfaceC1048240dH9 b;
    public VideoCommentPageParam c;
    public final List<AbstractC1047660dGD> d;
    public final C1054020dQT e;
    public final C1053960dQN f;
    public final C1049200dIh g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1047440dFr
    public final C1047690dGG Nc0() {
        return (C1047690dGG) getMCmtContext();
    }

    @Override // com.ss.android.ugc.aweme.arch.panel.BasePanel
    public final void onDestroy() {
        super.onDestroy();
        ((ArrayList) this.d).clear();
    }

    @Override // com.ss.android.ugc.aweme.arch.panel.BasePanel
    public final InterfaceC1061360dcJ buildCmtContext() {
        CommentColorMode colorMode;
        InterfaceC1048240dH9 interfaceC1048240dH9 = this.b;
        FragmentActivity activity = this.a.getActivity();
        Intrinsics.checkNotNull(activity);
        C1047690dGG c1047690dGG = new C1047690dGG(interfaceC1048240dH9, activity);
        FragmentActivity activity2 = this.a.getActivity();
        Intrinsics.checkNotNull(activity2);
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(activity2);
        if (commentColorViewModelLIZIZ == null || (colorMode = commentColorViewModelLIZIZ.Yk1()) == null) {
            colorMode = CommentColorMode.MODE_LIGHT;
        }
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        c1047690dGG.g = colorMode;
        FragmentActivity activity3 = this.a.getActivity();
        Intrinsics.checkNotNull(activity3);
        c1047690dGG.f = C1041300d5x.LIZ(activity3).dl1();
        Fragment fragment = this.a;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        c1047690dGG.e = fragment;
        c1047690dGG.j = 0;
        C1043750d9u commentListVM = C1037980d0b.LIZ(this.a);
        Intrinsics.checkNotNullParameter(commentListVM, "commentListVM");
        c1047690dGG.i = commentListVM;
        return c1047690dGG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        CommentViewDelegate commentViewDelegate;
        List<ICommentItem> listLIZJ;
        CommentViewDelegate commentViewDelegate2;
        CommentRVModule commentRVModule;
        int[] iArrLJ;
        int i;
        boolean z = C1044770dBY.LIZ;
        if (z) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            Fragment fragment = this.a;
            c1043210d92.getClass();
            InterfaceC1043310d9C interfaceC1043310d9CLIZ = C1043210d92.LIZ(fragment);
            if (interfaceC1043310d9CLIZ != null) {
                listLIZJ = interfaceC1043310d9CLIZ.im();
            } else {
                return;
            }
        } else {
            C1043750d9u c1043750d9u = ((C1047690dGG) getMCmtContext()).i;
            if (c1043750d9u != null && (commentViewDelegate = c1043750d9u.F) != null) {
                listLIZJ = commentViewDelegate.LIZJ();
            } else {
                return;
            }
        }
        int i2 = 0;
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            if (z) {
                C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
                Fragment fragment2 = this.a;
                c1041130d5g.getClass();
                InterfaceC1044830dBe interfaceC1044830dBeLIZ = C1041130d5g.LIZ(fragment2);
                if (interfaceC1044830dBeLIZ != null) {
                    iArrLJ = interfaceC1044830dBeLIZ.gJ0();
                } else {
                    return;
                }
            } else {
                C1043750d9u c1043750d9u2 = ((C1047690dGG) getMCmtContext()).i;
                if (c1043750d9u2 == null || (commentViewDelegate2 = c1043750d9u2.F) == null || (commentRVModule = commentViewDelegate2.l) == null) {
                    return;
                } else {
                    iArrLJ = commentRVModule.LJ();
                }
            }
            if (iArrLJ != null && (i = iArrLJ[0]) != -1) {
                List<ICommentItem> listSubList = listLIZJ.subList(i, RangesKt___RangesKt.coerceAtMost(iArrLJ[1] + 1, listLIZJ.size()));
                VideoCommentPageParam videoCommentPageParam = this.c;
                if (videoCommentPageParam != null) {
                    if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                        Iterator<T> it = listSubList.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (((ICommentItem) it.next()).getViewType() == 1 && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    videoCommentPageParam.setConsumeFirstLevelCommentFirstShowCount(i2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0513  */
    /* JADX WARN: Type inference failed for: r1v245 */
    /* JADX WARN: Type inference failed for: r1v250 */
    /* JADX WARN: Type inference failed for: r1v58, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.panel.CommentListFragmentPanel.LIZIZ():void");
    }

    @Override // X.InterfaceC1047440dFr
    public final void pg0(AbstractC1047660dGD absCmtListFragmentListener) {
        Intrinsics.checkNotNullParameter(absCmtListFragmentListener, "absCmtListFragmentListener");
        ((ArrayList) this.d).add(absCmtListFragmentListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0dAT, X.0dQT] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0dAT, X.0dQN] */
    public CommentListFragmentPanel(Fragment fragment, InterfaceC1048240dH9 pageOwner) {
        Serializable serializable;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        this.a = fragment;
        this.b = pageOwner;
        Bundle arguments = fragment.getArguments();
        VideoCommentPageParam videoCommentPageParam = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("id");
        } else {
            serializable = null;
        }
        VideoCommentPageParam videoCommentPageParam2 = (VideoCommentPageParam) serializable;
        if (videoCommentPageParam2 != null) {
            ((C1047690dGG) getMCmtContext()).LIZIZ(videoCommentPageParam2);
            videoCommentPageParam = videoCommentPageParam2;
        }
        this.c = videoCommentPageParam;
        this.d = new ArrayList();
        ?? r1 = new AbstractC1044100dAT<VideoCommentPageParam>() { // from class: X.0dQT
        };
        C1056400dUJ.LJ(C1054020dQT.class, r1, fragment);
        this.e = r1;
        ?? r12 = new AbstractC1044100dAT<CommentRoot<?>>() { // from class: X.0dQN
        };
        C1056400dUJ.LJ(C1053960dQN.class, r12, fragment);
        this.f = r12;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.ui.CommentListFragment");
        this.g = new C1049200dIh((CommentListFragment) fragment, this.c, (AbstractC1053660dPt) getMCmtContext(), C840703Ac.LIZ(fragment), new ALambdaS961S0100000_24(this, 17));
        C1056400dUJ.LIZLLL(InterfaceC1047440dFr.class, this, this.a);
    }

    @Override // X.AbstractC1055530dSu
    public final View onCreateView(Context context, LayoutInflater inflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (CommentInflateCommitter.LIZ(context, "comment_list")) {
            Activity activity = (Activity) context;
            Intrinsics.checkNotNull(activity);
            return CommentInflateCommitter.LIZIZ(R.layout.__res_0x7f0d0442, activity);
        }
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d0442, viewGroup, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ);
        return viewLIZIZ;
    }
}
