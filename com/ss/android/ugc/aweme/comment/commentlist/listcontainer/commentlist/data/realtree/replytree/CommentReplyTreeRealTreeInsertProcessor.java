package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.replytree;

import X.C1047160dFP;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS74S0201000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentReplyTreeRealTreeInsertProcessor extends DefaultCommentRealTreeInsertProcessor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentReplyTreeRealTreeInsertProcessor(CommentListRecyclerViewModel commentListViewModel) {
        super(commentListViewModel);
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @Override // com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.aweme.comment.model.Comment r6) {
        /*
            r5 = this;
            java.lang.String r0 = "comment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = r6.getReplyCommentType()
            r4 = 0
            r0 = 304(0x130, float:4.26E-43)
            r3 = 0
            if (r1 != r0) goto L69
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r5.LIZIZ
            androidx.fragment.app.FragmentActivity r0 = r0.LJ()
            X.0dDI r1 = X.C1042830d8Q.LIZIZ(r0)
            if (r1 == 0) goto L72
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r1.b
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.comment.IHeaderViewDependency r0 = r0.getHeaderDependency()
            if (r0 == 0) goto L2b
            android.view.View r0 = r0.getCmtHeaderView(r4)
            if (r0 != 0) goto L72
        L2b:
            boolean r0 = r1.Yk1()
            if (r0 == 0) goto L72
            r2 = 0
        L32:
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r5.LIZIZ
            androidx.fragment.app.FragmentActivity r0 = r0.LJ()
            X.0dDI r1 = X.C1042830d8Q.LIZIZ(r0)
            if (r1 == 0) goto L66
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r1.b
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.comment.IHeaderViewDependency r0 = r0.getHeaderDependency()
            if (r0 == 0) goto L4e
            android.view.View r0 = r0.getCmtHeaderView(r4)
            if (r0 != 0) goto L66
        L4e:
            boolean r0 = r1.Yk1()
            if (r0 == 0) goto L66
        L54:
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel r2 = r5.LIZ
            kotlin.jvm.internal.ALambdaS126S0101000_24 r1 = new kotlin.jvm.internal.ALambdaS126S0101000_24
            r0 = 11
            r1.<init>(r3, r6, r0)
            r2.ll1(r1)
            X.0dFP r0 = X.C1047160dFP.LIZ
            r0.setPosition(r6, r3)
            return
        L66:
            int r3 = r2 + 1
            goto L54
        L69:
            java.lang.String r0 = r6.getReplyToReplyId()
            int r2 = r5.LIZJ(r0)
            goto L78
        L72:
            r0 = 302(0x12e, float:4.23E-43)
            int r2 = r5.LIZLLL(r0)
        L78:
            if (r2 >= 0) goto L32
            X.0dCB r0 = r5.LIZJ
            r0.LJIIZILJ(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.replytree.CommentReplyTreeRealTreeInsertProcessor.LJII(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor
    public final void LJIIIZ(Comment comment) {
        CommentReplyButtonStruct commentReplyButtonStruct;
        CommentReplyButtonStruct next;
        String cid;
        Intrinsics.checkNotNullParameter(comment, "comment");
        int iLIZJ = LIZJ(comment.getReplyToReplyId());
        if (iLIZJ >= 0) {
            Iterator it = LJ().LIZ.iterator();
            while (true) {
                commentReplyButtonStruct = null;
                if (it.hasNext()) {
                    next = it.next();
                    ICommentItem iCommentItem = (ICommentItem) next;
                    if (iCommentItem instanceof CommentReplyButtonStruct) {
                        String strLJI = ((CommentReplyButtonStruct) iCommentItem).LJI();
                        Comment commentLJ = this.LIZJ.LJ(comment);
                        if (commentLJ != null) {
                            cid = commentLJ.getCid();
                        } else {
                            cid = null;
                        }
                        if (Intrinsics.areEqual(strLJI, cid)) {
                            break;
                        }
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof CommentReplyButtonStruct) {
                commentReplyButtonStruct = next;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replyButtonStruct is ");
            sb.append(commentReplyButtonStruct);
            Log.i("commentlog_InsertCommentHandler", StringBuilderCache.release(sb));
            if (commentReplyButtonStruct != null) {
                commentReplyButtonStruct.LIZ(1);
                commentReplyButtonStruct.LJJ(commentReplyButtonStruct.LJIIIZ() + 1);
            }
            int iLJFF = LJFF(iLIZJ, CollectionsKt__CollectionsJVMKt.listOf(306));
            this.LIZ.ll1(new ALambdaS74S0201000_24((List) LJ().LIZ, (List<? extends ICommentItem>) iLJFF, (int) comment, (Comment) 2));
            C1047160dFP.LIZ.setPosition(comment, iLJFF);
            return;
        }
        this.LIZJ.LJIIZILJ(comment);
    }
}
