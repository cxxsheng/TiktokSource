package com.ss.android.ugc.aweme.comment.commentfeed;

import X.AbstractC1023460cdB;
import X.C1037980d0b;
import X.C1043750d9u;
import X.C1047690dGG;
import X.C1052860dOb;
import X.C1056400dUJ;
import X.C508390Jpy;
import X.InterfaceC1047420dFp;
import X.InterfaceC374430EfO;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.model.CmtFeedLoadConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtFeedSyncDataDelegate implements InterfaceC374430EfO {
    public final FragmentActivity LIZ;
    public CommentRoot<?> LIZIZ;
    public final Lazy LIZJ;
    public final LifecycleOwner LIZLLL;
    public boolean LJ;
    public CmtFeedLoadConfig LJFF;
    public Comment LJI;
    public List<? extends Aweme> LJII;
    public int LJIIIIZZ;

    @Override // X.InterfaceC374430EfO
    public final boolean isLoading() {
        return this.LJ;
    }

    @Override // X.InterfaceC374430EfO
    public final CmtFeedLoadConfig LIZ() {
        return LIZIZ();
    }

    public final void LIZJ() {
        InterfaceC1047420dFp interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, this.LIZLLL);
        if (interfaceC1047420dFp != null) {
            interfaceC1047420dFp.HM();
        }
        this.LJIIIIZZ = 0;
        this.LJ = false;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0G80] */
    public final CmtFeedLoadConfig LIZIZ() {
        CmtFeedLoadConfig cmtFeedLoadConfig;
        CommentFetchPresenter commentFetchPresenterKa1;
        ?? model;
        CommentItemList commentItemList;
        if (this.LJFF == null) {
            InterfaceC1047420dFp interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, this.LIZLLL);
            if (interfaceC1047420dFp == null || (commentFetchPresenterKa1 = interfaceC1047420dFp.ka1()) == null || (model = commentFetchPresenterKa1.getModel()) == 0 || (commentItemList = (CommentItemList) model.getData()) == null || (cmtFeedLoadConfig = commentItemList.LJJLIIJ()) == null) {
                cmtFeedLoadConfig = new CmtFeedLoadConfig(0, 5, 2, 20);
            }
            this.LJFF = cmtFeedLoadConfig;
        }
        return this.LJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC374430EfO
    public final boolean hasMore() {
        InterfaceC1047420dFp interfaceC1047420dFp;
        CommentFetchPresenter commentFetchPresenterKa1;
        AbstractC1023460cdB abstractC1023460cdB;
        int iLIZJ;
        CmtFeedLoadConfig cmtFeedLoadConfigLIZIZ = LIZIZ();
        if (cmtFeedLoadConfigLIZIZ != null && cmtFeedLoadConfigLIZIZ.LIZ() == 0 && C1052860dOb.LIZJ(this.LIZ, (C1047690dGG) this.LIZJ.getValue()) && (interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, this.LIZLLL)) != null && (commentFetchPresenterKa1 = interfaceC1047420dFp.ka1()) != null && (abstractC1023460cdB = (AbstractC1023460cdB) commentFetchPresenterKa1.getModel()) != null && abstractC1023460cdB.isHasMore()) {
            int i = this.LJIIIIZZ;
            CmtFeedLoadConfig cmtFeedLoadConfigLIZIZ2 = LIZIZ();
            if (cmtFeedLoadConfigLIZIZ2 != null) {
                iLIZJ = cmtFeedLoadConfigLIZIZ2.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (i <= iLIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0dNE] */
    @Override // X.InterfaceC374430EfO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g7(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentfeed.CmtFeedSyncDataDelegate.g7(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CmtFeedSyncDataDelegate(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 264));
        activity = fragment != 0 ? fragment : activity;
        this.LIZLLL = activity;
        c1043750d9uLIZIZ.a.observe(activity, new C508390Jpy(new ALambdaS908S0100000_24(this, 163)));
        c1043750d9uLIZIZ.b.observe(activity, new C508390Jpy(new ALambdaS908S0100000_24(this, 164)));
    }
}
