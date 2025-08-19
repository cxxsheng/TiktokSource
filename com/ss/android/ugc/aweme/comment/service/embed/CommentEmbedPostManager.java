package com.ss.android.ugc.aweme.comment.service.embed;

import X.C0VSS;
import X.C1047160dFP;
import X.C1049880dJn;
import X.C1050070dK6;
import X.C1050190dKI;
import X.C1050790dLG;
import X.C1051840dMx;
import X.C1053000dOp;
import X.C1069870dq2;
import X.C1680806bL;
import X.C197301121g;
import X.C602602Gn;
import X.InterfaceC1050040dK3;
import X.InterfaceC1050100dK9;
import X.InterfaceC1050280dKR;
import X.InterfaceC1051320dM7;
import X.InterfaceC1051330dM8;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS143S0400000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS75S1000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentEmbedPostManager implements InterfaceC1050280dKR, InterfaceC1051320dM7 {
    public final C1051840dMx LIZ;
    public final CommentEmbedDataCenter LIZIZ;
    public final Fragment LIZJ;
    public final RecyclerView LIZLLL;
    public final InterfaceC1050040dK3 LJ;
    public final InterfaceC1050100dK9 LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1051320dM7
    public final void onShow() {
    }

    public final int[] LJ() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView.LayoutManager layoutManager = this.LIZLLL.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
            iFindLastVisibleItemPosition = -1;
        }
        return new int[]{iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition};
    }

    @Override // X.InterfaceC1050280dKR
    public final void t(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        DefaultCommentEmbedInputController defaultCommentEmbedInputController = (DefaultCommentEmbedInputController) this.LJI.getValue();
        defaultCommentEmbedInputController.getClass();
        ((InterfaceC1051330dM8) defaultCommentEmbedInputController.LIZLLL.getValue()).LIZIZ().LIZ(comment);
    }

    @Override // X.InterfaceC1051320dM7
    public final void LIZIZ(Comment comment) {
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        boolean z = !c1047160dFP.isDuringPosting(comment);
        if (z) {
            LJFF(comment);
        }
        if (!c1047160dFP.isRetrying(comment)) {
            c1047160dFP.setPosting(comment);
        }
        if (!z) {
            int position = c1047160dFP.getPosition(comment);
            RecyclerView.Adapter adapter = this.LIZLLL.getAdapter();
            if (position >= 0 && adapter != null) {
                adapter.notifyItemChanged(position, CmtVhUiUpdateEvent.POST_STATUS);
            }
        }
    }

    public final boolean LJI(final Function0<Unit> function0) {
        String aid;
        if (!AccountProxyService.userService().isLogin()) {
            Context context = this.LIZJ.getContext();
            String strLIZIZ = C1050790dLG.LIZIZ(this.LIZ);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", "");
            Aweme aweme = this.LIZ.LIZJ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c0vss.LIZ.putString("group_id", aid);
            AccountProxyService.showLogin(context, strLIZIZ, "reply_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0L3m
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    RecyclerView recyclerView = this.a.LIZLLL;
                    final Function0<Unit> function02 = function0;
                    TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0Jar
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function02.invoke();
                        }
                    }, 200L);
                }
            });
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1051320dM7
    public final void LIZLLL(CommentResponse commentResponse) {
        Comment comment;
        List<Object> items;
        int iLIZ;
        int iLIZ2;
        if (commentResponse != null && (comment = commentResponse.comment) != null) {
            C1047160dFP c1047160dFP = C1047160dFP.LIZ;
            if (!c1047160dFP.isDuringPosting(comment)) {
                LJFF(comment);
            }
            c1047160dFP.setComment(comment);
            c1047160dFP.setPosted(comment);
            comment.setCommentType(309);
            CommentEmbedDataCenter commentEmbedDataCenter = this.LIZIZ;
            String groupId = String.valueOf(comment.getGroupId());
            commentEmbedDataCenter.getClass();
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            C1049880dJn c1049880dJn = commentEmbedDataCenter.LIZIZ;
            c1049880dJn.getClass();
            List<Comment> list = c1049880dJn.LIZ.get(groupId);
            if (list != null && (iLIZ2 = C602602Gn.LIZ(list, new ALambdaS908S0100000_24(comment, 236))) != -1) {
                list.set(iLIZ2, comment);
            }
            C1050190dKI c1050190dKILIZ = this.LJFF.LIZ(comment);
            RecyclerView.Adapter adapter = this.LIZLLL.getAdapter();
            if (adapter != null && (iLIZ = C602602Gn.LIZ((items = this.LJ.getItems()), new ALambdaS908S0100000_24(comment, 241))) >= 0 && iLIZ < items.size()) {
                List<? extends Object> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
                mutableList.set(iLIZ, c1050190dKILIZ);
                this.LJ.LLILIL(mutableList);
                adapter.notifyItemChanged(iLIZ);
            }
            c1047160dFP.remove(comment);
        }
    }

    public final void LJFF(Comment comment) {
        RecyclerView.Adapter adapter;
        if (comment == null || (adapter = this.LIZLLL.getAdapter()) == null) {
            return;
        }
        List<Object> items = this.LJ.getItems();
        if (!items.isEmpty()) {
            Integer numValueOf = Integer.valueOf(C602602Gn.LIZ(items, new ALambdaS497S0200000_24(this, comment, 51)));
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            int size = -1;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue() + 1;
                AFLambdaS382S0000000_24 predicate = AFLambdaS382S0000000_24.get$arr$(49);
                Intrinsics.checkNotNullParameter(predicate, "predicate");
                int size2 = items.size();
                while (true) {
                    if (iIntValue >= size2) {
                        break;
                    }
                    if (((Boolean) predicate.invoke(items.get(iIntValue))).booleanValue()) {
                        size = iIntValue;
                        break;
                    }
                    iIntValue++;
                }
                Integer numValueOf2 = Integer.valueOf(size);
                if (numValueOf2.intValue() >= 0) {
                    size = numValueOf2.intValue();
                } else {
                    size = items.size();
                }
            }
            Integer numValueOf3 = Integer.valueOf(size);
            int iIntValue2 = numValueOf3.intValue();
            if (iIntValue2 > 0 && iIntValue2 <= items.size()) {
                int iIntValue3 = numValueOf3.intValue();
                List<? extends Object> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
                mutableList.add(iIntValue3, this.LJFF.LIZ(comment));
                this.LJ.LLILIL(mutableList);
                adapter.notifyItemInserted(iIntValue3);
                this.LIZLLL.scrollToPosition(iIntValue3 + 1);
                C1047160dFP.LIZ.setPosition(comment, iIntValue3);
                CommentEmbedDataCenter commentEmbedDataCenter = this.LIZIZ;
                String groupId = String.valueOf(comment.getGroupId());
                commentEmbedDataCenter.getClass();
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                C1050070dK6 c1050070dK6LIZIZ = commentEmbedDataCenter.LIZIZ(groupId);
                if (c1050070dK6LIZIZ != null) {
                    c1050070dK6LIZIZ.LIZLLL++;
                }
                C1049880dJn c1049880dJn = commentEmbedDataCenter.LIZIZ;
                c1049880dJn.getClass();
                List<Comment> arrayList = c1049880dJn.LIZ.get(groupId);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    c1049880dJn.LIZ.put(groupId, arrayList);
                }
                arrayList.add(comment);
            }
        }
    }

    public CommentEmbedPostManager(C1051840dMx commentEmbedParam, CommentEmbedDataCenter commentEmbedDataCenter) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        Intrinsics.checkNotNullParameter(commentEmbedDataCenter, "commentEmbedDataCenter");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = commentEmbedDataCenter;
        this.LIZJ = commentEmbedParam.LIZ;
        this.LIZLLL = commentEmbedParam.LIZIZ;
        this.LJ = commentEmbedParam.LJ;
        this.LJFF = commentEmbedParam.LJFF;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 341));
    }

    @Override // X.InterfaceC1051320dM7
    public final void LLJJLIIIJLLLLLLLZ(int i, String str) {
        RecyclerView.Adapter adapter;
        Comment fakeComment;
        List<CommentImageStruct> imageList;
        if (str != null && (adapter = this.LIZLLL.getAdapter()) != null && (fakeComment = C1047160dFP.LIZ.getFakeComment(str)) != null && (imageList = fakeComment.getImageList()) != null && !imageList.isEmpty()) {
            Iterator<T> it = imageList.iterator();
            while (it.hasNext()) {
                ((CommentImageStruct) it.next()).setUploadProgress(i);
            }
            int position = C1047160dFP.LIZ.getPosition(fakeComment);
            if (position >= 0) {
                adapter.notifyItemChanged(position, CmtVhUiUpdateEvent.IMAGE_PROGRESS);
            }
        }
    }

    @Override // X.InterfaceC1051320dM7
    public final void LIZ(Comment comment, Exception exc) {
        int i;
        String fakeId;
        RecyclerView.Adapter adapter;
        List<Object> items;
        int iLIZ;
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if (!c1047160dFP.isDuringPosting(comment)) {
            LJFF(comment);
        }
        c1047160dFP.setFailed(comment);
        boolean z = false;
        if (C1047160dFP.LJI(comment)) {
            i = 0;
        } else {
            i = R.string.__res_0x7f11169d;
        }
        Context context = this.LIZLLL.getContext();
        int i2 = LJ()[0];
        int i3 = LJ()[1];
        int position = c1047160dFP.getPosition(comment);
        if (position == -1 || i2 < 0 || i3 < 0 || position < i2 || position > i3) {
            z = true;
        }
        if (C1069870dq2.LIZJ(context, exc, i, z)) {
            c1047160dFP.remove(comment);
            if (comment != null && (fakeId = comment.getFakeId()) != null) {
                String groupId = String.valueOf(comment.getGroupId());
                if (!TextUtils.isEmpty(fakeId) && (adapter = this.LIZLLL.getAdapter()) != null && (iLIZ = C602602Gn.LIZ((items = this.LJ.getItems()), new ALambdaS75S1000000_24(fakeId, 4))) >= 0) {
                    List<? extends Object> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
                    mutableList.remove(iLIZ);
                    this.LJ.LLILIL(mutableList);
                    C1680806bL.LIZ(adapter, items, mutableList);
                    CommentEmbedDataCenter commentEmbedDataCenter = this.LIZIZ;
                    commentEmbedDataCenter.getClass();
                    Intrinsics.checkNotNullParameter(groupId, "groupId");
                    C1049880dJn c1049880dJn = commentEmbedDataCenter.LIZIZ;
                    c1049880dJn.getClass();
                    List<Comment> list = c1049880dJn.LIZ.get(groupId);
                    if (list != null) {
                        C197301121g.LIZIZ(list, new ALambdaS75S1000000_24(fakeId, 2));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int position2 = c1047160dFP.getPosition(comment);
        RecyclerView.Adapter adapter2 = this.LIZLLL.getAdapter();
        if (position2 < 0 || adapter2 == null) {
            return;
        }
        adapter2.notifyItemChanged(position2, CmtVhUiUpdateEvent.POST_STATUS);
    }

    @Override // X.InterfaceC1050280dKR
    public final void LIZJ(Comment comment, User user, CommentMobParameters commentMobParameters) {
        if (comment == null) {
            return;
        }
        if (C1047160dFP.LIZ.isDuringPostingAndRetryOrToast(comment, this.LIZJ.getContext(), new ALambdaS549S0200000_24(this, comment, 29))) {
            C1053000dOp.LJI("CommentEmbedPostManager: Cannot comment because it is during posting");
            return;
        }
        ALambdaS143S0400000_24 aLambdaS143S0400000_24 = new ALambdaS143S0400000_24(this, comment, user, commentMobParameters, 0);
        if (!LJI(aLambdaS143S0400000_24)) {
            return;
        }
        aLambdaS143S0400000_24.invoke();
    }
}
