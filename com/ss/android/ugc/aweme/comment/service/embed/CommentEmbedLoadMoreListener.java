package com.ss.android.ugc.aweme.comment.service.embed;

import X.C1050050dK4;
import X.C1050060dK5;
import X.C1050070dK6;
import X.C1050790dLG;
import X.C1051840dMx;
import X.C1054690dRY;
import X.C1680806bL;
import X.C602602Gn;
import X.InterfaceC1050130dKC;
import X.InterfaceC1050160dKF;
import X.InterfaceC1050200dKJ;
import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.vh.holders.embed.LoadMoreViewStateKt;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentEmbedLoadMoreListener implements InterfaceC1050130dKC {
    public final C1051840dMx LIZ;
    public final CommentEmbedDataCenter LIZIZ;
    public final Lazy LIZJ;

    public CommentEmbedLoadMoreListener(C1051840dMx commentEmbedParam, CommentEmbedDataCenter commentEmbedDataCenter) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        Intrinsics.checkNotNullParameter(commentEmbedDataCenter, "commentEmbedDataCenter");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = commentEmbedDataCenter;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 340));
    }

    @Override // X.InterfaceC1050130dKC
    public final void LIZ(C1050070dK6 commentLoadMore, C1050060dK5 holder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(commentLoadMore, "commentLoadMore");
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1050050dK4 c1050050dK4 = (C1050050dK4) this.LIZJ.getValue();
        c1050050dK4.getClass();
        RecyclerView.Adapter adapter = c1050050dK4.LIZJ.getAdapter();
        if (adapter != null) {
            List<Object> items = c1050050dK4.LJ.getItems();
            List<? extends Object> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
            Intrinsics.checkNotNullParameter(items, "items");
            int iLIZ = C602602Gn.LIZ(items, new ALambdaS908S0100000_24(commentLoadMore, 242));
            int i = iLIZ - 1;
            while (true) {
                if (-1 >= i) {
                    break;
                }
                Object obj = items.get(i);
                if (!(obj instanceof InterfaceC1050200dKJ) && !(obj instanceof InterfaceC1050160dKF)) {
                    mutableList.subList(i + 1, iLIZ).clear();
                    break;
                }
                i--;
            }
            c1050050dK4.LJ.LLILIL(mutableList);
            commentLoadMore.LIZLLL = 0;
            holder.LJJI(LoadMoreViewStateKt.LIZLLL.invoke(Integer.valueOf(commentLoadMore.LIZIZ)).intValue());
            C1680806bL.LIZ(adapter, items, mutableList);
        }
    }

    @Override // X.InterfaceC1050130dKC
    public final void LIZIZ(C1050070dK6 commentLoadMore, C1050060dK5 holder) throws Resources.NotFoundException {
        String aid;
        Intrinsics.checkNotNullParameter(commentLoadMore, "commentLoadMore");
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1050050dK4 c1050050dK4 = (C1050050dK4) this.LIZJ.getValue();
        c1050050dK4.getClass();
        int i = commentLoadMore.LIZIZ;
        String str = "";
        if (i == 0) {
            holder.LJJI(LoadMoreViewStateKt.LIZIZ.invoke().intValue());
            c1050050dK4.LIZ(c1050050dK4.LJI.LIZ(3, commentLoadMore.LJFF, ""), commentLoadMore, holder);
        } else if (i == 1) {
            holder.LJJI(LoadMoreViewStateKt.LIZIZ.invoke().intValue());
            c1050050dK4.LIZ(c1050050dK4.LJI.LIZ(10, commentLoadMore.LJFF, ""), commentLoadMore, holder);
        }
        Aweme aweme = this.LIZ.LIZJ;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        String strLIZIZ = C1050790dLG.LIZIZ(this.LIZ);
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        Integer num = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String str2 = commentLoadMore.LJFF;
        if (aweme != null && aweme.isAwemeFromXiGua()) {
            num = 1;
        }
        commentServiceLLLL.LLILIL(new C1054690dRY(str, aid, str2, num, false, "", 0, commentLoadMore.LJFF, Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), commentLoadMore.LJFF), C1050790dLG.LIZLLL(this.LIZ), null, null, null, commentLoadMore.LJFF, null, null, null, 0, null, null, null, C1050790dLG.LIZLLL(this.LIZ).getCommentTrackNode(), null, null, null, null, null, null, null, null, null, null, -2139136));
    }
}
