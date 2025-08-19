package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action;

import X.AbstractC1043660d9l;
import X.C08TW;
import X.C1043300d9B;
import X.C1043620d9h;
import X.C1043650d9k;
import X.C1043910dAA;
import X.C1044950dBq;
import X.C1044960dBr;
import X.C1045740dD7;
import X.C1046050dDc;
import X.C471400ITv;
import X.InterfaceC1040120d43;
import X.InterfaceC1045600dCt;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentLoginButtonStruct;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFieldChangeEventHandler implements InterfaceC1045600dCt {
    public final CommentListRecyclerViewModel LIZ;
    public final CommentListVMData LIZIZ;

    public final CommentListModuleState LIZIZ() {
        return this.LIZ.bl1();
    }

    public final void LIZJ(AbstractC1043660d9l abstractC1043660d9l) {
        Comment comment = abstractC1043660d9l.LIZIZ;
        Iterator<ICommentItem> it = LIZIZ().LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(C1043910dAA.LIZ(it.next()), comment.getCid())) {
                if (i >= 0) {
                    this.LIZ.ll1(new ALambdaS126S0101000_24(i, abstractC1043660d9l, 5));
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // X.InterfaceC1045600dCt
    public final void LIZ(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 0;
        if (event instanceof C1045740dD7) {
            Iterator<ICommentItem> it = LIZIZ().LIZ.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof CommentLoginButtonStruct) {
                    if (i >= 0) {
                        this.LIZ.ll1(new ALambdaS38S0001000_24(i, 6));
                        return;
                    }
                    return;
                }
                i++;
            }
            return;
        }
        if (event instanceof C1044960dBr) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
            C1046050dDc.LIZJ(mutableList, (CommentOrientationViewModel) this.LIZIZ.LJJ.getValue(), this.LIZIZ.LJII(), this.LIZIZ.LJFF(), this.LIZIZ.LJ());
            this.LIZ.ll1(new ALambdaS908S0100000_24(mutableList, (List<ICommentItem>) 189));
            return;
        }
        if (event instanceof C1044950dBq) {
            C1044950dBq c1044950dBq = (C1044950dBq) event;
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
            if (mutableList2 != null) {
                Iterator it2 = mutableList2.iterator();
                int i2 = 3;
                while (true) {
                    if (it2.hasNext() && i2 > 0) {
                        Integer numValueOf = Integer.valueOf(((ICommentItem) it2.next()).getViewType());
                        if (numValueOf != null && numValueOf.intValue() == 221) {
                            it2.remove();
                            break;
                        }
                        i2--;
                    } else {
                        break;
                    }
                }
            }
            this.LIZ.ll1(new ALambdaS497S0200000_24(mutableList2, (List<ICommentItem>) c1044950dBq, (C1044950dBq) 33));
            return;
        }
        if (event instanceof C471400ITv) {
            if (LIZIZ().LIZ.isEmpty()) {
                return;
            }
            List mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ().LIZ);
            ICommentItem iCommentItem = (ICommentItem) mutableList3.get(0);
            if ((iCommentItem instanceof InterfaceC1040120d43) && !(((InterfaceC1040120d43) iCommentItem).getComment() instanceof CommentStruct)) {
                event.getClass();
                mutableList3.add(0, new CommentItemViewState(null));
            }
            this.LIZ.ll1(new ALambdaS908S0100000_24(mutableList3, (List<ICommentItem>) 188));
            return;
        }
        if (!(event instanceof AbstractC1043660d9l)) {
            return;
        }
        AbstractC1043660d9l abstractC1043660d9l = (AbstractC1043660d9l) event;
        if (abstractC1043660d9l instanceof C1043620d9h) {
            LIZJ(abstractC1043660d9l);
        } else if (abstractC1043660d9l instanceof C1043300d9B) {
            LIZJ(abstractC1043660d9l);
        } else {
            if (!(abstractC1043660d9l instanceof C1043650d9k)) {
                return;
            }
            LIZJ(abstractC1043660d9l);
        }
    }

    public CommentFieldChangeEventHandler(CommentListRecyclerViewModel commentListViewModel, CommentListVMData commentListVMData) {
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
        Intrinsics.checkNotNullParameter(commentListVMData, "commentListVMData");
        this.LIZ = commentListViewModel;
        this.LIZIZ = commentListVMData;
    }
}
