package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor;

import X.AbstractC1045040dBz;
import X.C08TW;
import X.C1042140d7J;
import X.C1044780dBZ;
import X.C1045200dCF;
import X.C1045480dCh;
import X.C1045510dCk;
import X.C1047160dFP;
import X.C1047880dGZ;
import X.C410370FwG;
import X.InterfaceC1045630dCw;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS74S0201000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class DefaultCommentRealTreeInsertProcessor extends AbstractC1045040dBz implements InterfaceC1045630dCw {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultCommentRealTreeInsertProcessor(CommentListRecyclerViewModel commentListViewModel) {
        super(commentListViewModel);
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
    }

    @Override // X.InterfaceC1045630dCw
    public final void LIZ(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1045480dCh) {
            LJI((C1045480dCh) event);
        } else {
            if (!(event instanceof C1045510dCk)) {
                return;
            }
            LJIIIIZZ((C1045510dCk) event);
        }
    }

    public final void LJIIIIZZ(C1045510dCk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<ICommentItem> list = LJ().LIZ;
        CommentPublishTipsItem commentPublishTipsItem = event.LIZJ;
        if (AbstractC1045040dBz.LIZIZ(commentPublishTipsItem.LIZ(), LJ().LIZ) != -1) {
            this.LIZ.ll1(new ALambdaS247S0300000_24((List) list, (List<? extends ICommentItem>) this, (DefaultCommentRealTreeInsertProcessor) commentPublishTipsItem, (CommentPublishTipsItem) 13));
        }
    }

    public final void LJIIJ(CommentItemViewState commentItemViewState) {
        String fakeId;
        Comment comment = commentItemViewState.getComment();
        if (comment != null && comment.getCommentType() == 1) {
            CommentListRecyclerViewModel commentListRecyclerViewModel = this.LIZ;
            Comment comment2 = commentItemViewState.getComment();
            if (comment2 != null) {
                fakeId = comment2.getFakeId();
            } else {
                fakeId = null;
            }
            commentListRecyclerViewModel.yq(fakeId);
            commentItemViewState.LJJIL(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C1045480dCh r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.comment.model.Comment r5 = r8.LIZIZ
            java.lang.String r0 = "comment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = X.C03BX.LIZ(r5)
            X.0dCB r0 = r7.LIZJ
            boolean r0 = r0.LJIILIIL(r5)
            r4 = 2
            r6 = 1
            if (r0 == 0) goto Lec
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r0 = r7.LJ()
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r3 = r0.LIZ
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r2 = new com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            r2.<init>(r5)
            r7.LJIIJ(r2)
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Lea
            int r0 = r3.size()
            if (r0 != r4) goto L7f
            boolean r0 = X.C1044780dBZ.LJIIZILJ(r3)
            if (r0 == 0) goto L46
            boolean r0 = X.C1044780dBZ.LJIILLIIL(r3)
            if (r0 != 0) goto L6e
            boolean r0 = X.C1044780dBZ.LJIILIIL(r3)
            if (r0 != 0) goto L6e
        L46:
            boolean r0 = X.C1044780dBZ.LJIIIZ(r3)
            if (r0 == 0) goto L52
            boolean r0 = X.C1044780dBZ.LJIIJ(r3)
            if (r0 != 0) goto L6e
        L52:
            boolean r0 = X.C1044780dBZ.LJIIZILJ(r3)
            if (r0 == 0) goto L5e
            boolean r0 = X.C1044780dBZ.LJIIIZ(r3)
            if (r0 != 0) goto L6e
        L5e:
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r1 = r7.LIZIZ
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r1.LJIJJ
            if (r0 != 0) goto L6e
            com.ss.android.ugc.aweme.comment.model.CommentHintInfo r0 = r1.LJIJJLI
            if (r0 != 0) goto L6e
            boolean r0 = X.C1044780dBZ.LJI(r3)
            if (r0 == 0) goto L7f
        L6e:
            X.0dFP r0 = X.C1047160dFP.LIZ
            r0.setPosition(r5, r4)
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel r5 = r7.LIZ
            kotlin.jvm.internal.ALambdaS74S0201000_24 r1 = new kotlin.jvm.internal.ALambdaS74S0201000_24
            r0 = 1
            r1.<init>(r3, r4, r2, r0)
            r5.ll1(r1)
        L7e:
            return
        L7f:
            int r0 = r3.size()
            if (r0 != r4) goto L93
            boolean r0 = X.C1044780dBZ.LJIILL(r3)
            if (r0 != 0) goto L91
            boolean r0 = X.C1044780dBZ.LJIILJJIL(r3)
            if (r0 == 0) goto L93
        L91:
            r4 = 1
            goto L6e
        L93:
            int r0 = r3.size()
            if (r0 != r6) goto Lc4
            boolean r0 = X.C1044780dBZ.LJIILLIIL(r3)
            if (r0 != 0) goto L91
            boolean r0 = X.C1044780dBZ.LJIIZILJ(r3)
            if (r0 != 0) goto L91
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r7.LIZIZ
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r0.LJIJJ
            if (r0 != 0) goto L91
            boolean r0 = X.C1044780dBZ.LJI(r3)
            if (r0 != 0) goto L91
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r7.LIZIZ
            com.ss.android.ugc.aweme.comment.model.CommentHintInfo r0 = r0.LJIJJLI
            if (r0 != 0) goto L91
            boolean r0 = X.C1044780dBZ.LJIIIZ(r3)
            if (r0 == 0) goto Lc4
            boolean r0 = X.C1044780dBZ.LJIIJ(r3)
            if (r0 != 0) goto Lc4
            goto L91
        Lc4:
            int r1 = r3.size()
            r0 = 3
            if (r1 != r0) goto Lea
            boolean r0 = X.C1044780dBZ.LJIIZILJ(r3)
            if (r0 == 0) goto Lea
            boolean r0 = X.C1044780dBZ.LJIILL(r3)
            if (r0 != 0) goto Ldd
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r7.LIZIZ
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r0.LJIJJ
            if (r0 == 0) goto Lea
        Ldd:
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r7.LIZIZ
            com.ss.android.ugc.aweme.comment.model.CommentHintInfo r0 = r0.LJIJJLI
            if (r0 != 0) goto L6e
            boolean r0 = X.C1044780dBZ.LJIILJJIL(r3)
            if (r0 == 0) goto Lea
            goto L6e
        Lea:
            r4 = 0
            goto L6e
        Lec:
            if (r1 != r6) goto Lf2
            r7.LJII(r5)
            return
        Lf2:
            if (r1 != r4) goto L7e
            r7.LJIIIZ(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor.LJI(X.0dCh):void");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [boolean, int] */
    public void LJII(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        List<ICommentItem> list = LJ().LIZ;
        CommentItemViewState commentItemViewState = new CommentItemViewState(comment);
        VideoCommentPageParam videoCommentPageParamLJII = this.LIZ.g.LJII();
        if (videoCommentPageParamLJII != null && videoCommentPageParamLJII.isFromPreload()) {
            LJIIJ(commentItemViewState);
        }
        ?? LJIILLIIL = C1044780dBZ.LJIILLIIL(list);
        int i = LJIILLIIL;
        if (C1044780dBZ.LJIIZILJ(list)) {
            i = LJIILLIIL + 1;
        }
        int i2 = i;
        if (C1044780dBZ.LJIILIIL(list)) {
            i2 = i + 1;
        }
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ICommentItem) it.next()).getViewType() == 400) {
                    i2++;
                    break;
                }
            }
        }
        int i3 = i2;
        if (C1044780dBZ.LJIIIZ(list)) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (C1044780dBZ.LJIIJ(list)) {
            i4 = i3 + 1;
        }
        int i5 = i4;
        if (C1044780dBZ.LJI(list)) {
            i5 = i4 + 1;
        }
        CommentListVMData commentListVMData = this.LIZIZ;
        int i6 = i5;
        if (commentListVMData.LJIJJ != null) {
            i6 = i5 + 1;
        }
        int i7 = i6;
        if (commentListVMData.LJIJJLI != null) {
            i7 = i6 + 1;
        }
        this.LIZ.ll1(new ALambdaS74S0201000_24((List) list, (List<? extends ICommentItem>) i7, (int) commentItemViewState, (CommentItemViewState) 0));
        C1047160dFP.LIZ.setPosition(comment, i7);
    }

    public void LJIIIZ(Comment comment) {
        Boolean boolValueOf;
        CommentItemViewState commentItemViewState;
        C1045200dCF c1045200dCFLJFF;
        Comment comment2;
        Object next;
        CommentReplyButtonStruct commentReplyButtonStruct;
        Intrinsics.checkNotNullParameter(comment, "comment");
        int iLIZJ = LIZJ(C1047880dGZ.LJ(comment));
        if (iLIZJ >= 0) {
            Ref.IntRef intRef = new Ref.IntRef();
            int iLJFF = LJFF(iLIZJ, CollectionsKt__CollectionsJVMKt.listOf(2));
            intRef.element = iLJFF;
            String cid = null;
            if ((iLJFF - iLIZJ) - 1 >= 0) {
                Iterator<T> it = LJ().LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        ICommentItem iCommentItem = (ICommentItem) next;
                        if ((iCommentItem instanceof CommentReplyButtonStruct) && Intrinsics.areEqual(((CommentReplyButtonStruct) iCommentItem).LJI(), comment.getReplyId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if ((next instanceof CommentReplyButtonStruct) && (commentReplyButtonStruct = (CommentReplyButtonStruct) next) != null) {
                    commentReplyButtonStruct.LIZ(1);
                    commentReplyButtonStruct.LJJ(commentReplyButtonStruct.LJIIIZ() + 1);
                }
            }
            int i = C1042140d7J.LIZIZ;
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null) {
                boolValueOf = Boolean.valueOf(commentViewHolderParam.LJI());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                CommentListRecyclerViewModel commentListRecyclerViewModel = this.LIZ;
                String replyId = comment.getReplyId();
                if (replyId != null && (c1045200dCFLJFF = commentListRecyclerViewModel.h.LJFF(replyId)) != null && (comment2 = c1045200dCFLJFF.LIZ) != null) {
                    cid = comment2.getCid();
                }
                ICommentItem iCommentItemFw = commentListRecyclerViewModel.fw(cid);
                if ((iCommentItemFw instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItemFw) != null) {
                    commentItemViewState.LJJIIZ(2);
                    this.LIZ.ll1(new ALambdaS38S0001000_24(iLIZJ, 10));
                }
            }
            this.LIZ.ll1(new ALambdaS497S0200000_24(intRef, comment, 38));
            C1047160dFP.LIZ.setPosition(comment, intRef.element);
            return;
        }
        this.LIZJ.LJIIZILJ(comment);
    }

    public final int LJFF(int i, List<Integer> commentTypes) {
        Intrinsics.checkNotNullParameter(commentTypes, "commentTypes");
        if (!C410370FwG.LIZ(commentTypes)) {
            int i2 = i + 1;
            int size = LJ().LIZ.size();
            while (true) {
                if (i2 >= size) {
                    break;
                }
                if (!commentTypes.contains(Integer.valueOf(LJ().LIZ.get(i2).getViewType()))) {
                    if (i2 >= 0) {
                        return i2;
                    }
                } else {
                    i2++;
                }
            }
        }
        return LJ().LIZ.size();
    }
}
