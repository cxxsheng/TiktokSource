package com.ss.android.ugc.aweme.comment.service.embed;

import X.C1047130dFM;
import X.C1049840dJj;
import X.C1049880dJn;
import X.C1050070dK6;
import X.C1051840dMx;
import X.InterfaceC1050100dK9;
import bolts.Task;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.ALambdaS54S1300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class CommentEmbedDataCenter {
    public final C1051840dMx LIZ;
    public final C1049880dJn LIZIZ;
    public final HashMap<String, Long> LIZJ;
    public final HashMap<String, C1050070dK6> LIZLLL;
    public final HashMap<String, Boolean> LJ;
    public final C1047130dFM LJFF;
    public final InterfaceC1050100dK9 LJI;

    public final C1050070dK6 LIZIZ(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        return this.LIZLLL.get(groupId);
    }

    public CommentEmbedDataCenter(C1051840dMx commentEmbedParam) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = new C1049880dJn();
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = new C1047130dFM(commentEmbedParam);
        this.LJI = commentEmbedParam.LJFF;
    }

    public final CommentEmbedDataFetcher<CommentItemList> LIZ(C1049840dJj params) {
        String str;
        final int i;
        long jLongValue;
        Intrinsics.checkNotNullParameter(params, "params");
        CommentRoot<?> commentRoot = params.LJIJJ;
        if (commentRoot != null && (str = commentRoot.LIZ) != null) {
            C1049880dJn c1049880dJn = this.LIZIZ;
            c1049880dJn.getClass();
            List<Comment> list = c1049880dJn.LIZ.get(str);
            C1050070dK6 c1050070dK6LIZIZ = LIZIZ(str);
            final boolean zBooleanValue = false;
            if (c1050070dK6LIZIZ != null) {
                i = c1050070dK6LIZIZ.LIZLLL;
            } else {
                i = 0;
            }
            if (list != null && !list.isEmpty() && i < list.size()) {
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = params.LIZJ + i;
                if (list.size() <= intRef.element) {
                    Boolean bool = this.LJ.get(str);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                } else {
                    zBooleanValue = true;
                }
                if (list.size() < intRef.element) {
                    intRef.element = list.size();
                }
                final List<Comment> listSubList = list.subList(i, intRef.element);
                if (c1050070dK6LIZIZ != null) {
                    c1050070dK6LIZIZ.LIZLLL = intRef.element;
                }
                CommentEmbedDataFetcher<CommentItemList> commentEmbedDataFetcher = new CommentEmbedDataFetcher<>(new Callable() { // from class: X.0dEM
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        CommentItemList commentItemList = new CommentItemList();
                        List<Comment> list2 = listSubList;
                        boolean z = zBooleanValue;
                        Ref.IntRef intRef2 = intRef;
                        int i2 = i;
                        commentItemList.items = list2;
                        commentItemList.hasMore = z;
                        commentItemList.total = intRef2.element - i2;
                        return commentItemList;
                    }
                }, null);
                commentEmbedDataFetcher.LIZJ = true;
                return commentEmbedDataFetcher;
            }
            Long l = this.LIZJ.get(str);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Task taskLIZJ = CommentApi.LIZJ(new C1049840dJj(params.LIZ, jLongValue, params.LIZJ, params.LIZLLL, params.LJ, params.LJFF, params.LJI, params.LJII, params.LJIIIIZZ, params.LJIIIZ, params.LJIIJ, params.LJIIJJI, params.LJIIL, params.LJIILIIL, params.LJIILJJIL, params.LJIILL, params.LJIILLIIL, params.LJIIZILJ, params.LJIJ, params.LJIJI, params.LJIJJ, params.LJIJJLI, params.LJIL, params.LJJ, params.LJJI, params.LJJIFFI, params.LJJII, params.LJJIII, params.LJJIIJ, params.LJJIIJZLJL, params.LJJIIZ, params.LJJIIZI, params.LJJIJ, params.LJJIJIIJI, params.LJJIJIIJIL, params.LJJIJIL, params.LJJIJL, params.LJJIJLIJ, params.LJJIL), null);
            if (taskLIZJ != null) {
                CommentEmbedDataFetcher<CommentItemList> commentEmbedDataFetcher2 = new CommentEmbedDataFetcher<>(null, taskLIZJ);
                commentEmbedDataFetcher2.LIZJ(new ALambdaS54S1300000_24((List) list, (List<? extends Comment>) this, (CommentEmbedDataCenter) str, (String) c1050070dK6LIZIZ, (C1050070dK6) 1));
                return commentEmbedDataFetcher2;
            }
        }
        return null;
    }
}
