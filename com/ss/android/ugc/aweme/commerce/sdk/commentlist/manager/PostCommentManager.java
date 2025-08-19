package com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager;

import X.AbstractC1051800dMt;
import X.C0VSS;
import X.C1046450dEG;
import X.C1047160dFP;
import X.C1050850dLM;
import X.C1051640dMd;
import X.C1051720dMl;
import X.C1051730dMm;
import X.C1053000dOp;
import X.C1680806bL;
import X.C21629419e5;
import X.InterfaceC1051330dM8;
import X.InterfaceC1052840dOZ;
import X.InterfaceC2238708j8;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.list.ICommentPostingManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PostCommentManager implements InterfaceC2238708j8<C21629419e5> {
    public final Fragment a;
    public final C1046450dEG b;
    public Comment c;
    public Long d;
    public Long e;
    public RecyclerView f;
    public final ICommentPostingManager g;
    public String h;
    public final Lazy i;

    public final int[] LIZ() {
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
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

    public final void LIZIZ(Comment comment) {
        C1046450dEG c1046450dEG;
        CommentListAdapter commentListAdapter;
        int iLIZJ;
        if (comment == null || (c1046450dEG = this.b) == null || (commentListAdapter = c1046450dEG.d) == null || ((ArrayList) commentListAdapter.d).isEmpty()) {
            return;
        }
        if (comment.getCommentType() == 2) {
            iLIZJ = LIZJ(commentListAdapter, comment);
        } else {
            iLIZJ = LIZJ(commentListAdapter, comment);
        }
        this.g.setPosition(comment, iLIZJ);
    }

    public final void LJ(Comment comment) {
        CommentListAdapter commentListAdapter;
        if (comment == null) {
            return;
        }
        ((InterfaceC1051330dM8) ((InputControllerBravo) this.i.getValue()).LJ.getValue()).hideKeyboard();
        boolean z = !this.g.isDuringPosting(comment);
        if (z) {
            LIZIZ(comment);
        }
        if (!this.g.isRetrying(comment)) {
            this.g.setPosting(comment);
        }
        if (!z) {
            int position = this.g.getPosition(comment);
            C1046450dEG c1046450dEG = this.b;
            if (c1046450dEG != null) {
                commentListAdapter = c1046450dEG.d;
            } else {
                commentListAdapter = null;
            }
            if (position >= 0 && commentListAdapter != null) {
                commentListAdapter.notifyItemChanged(position, CmtVhUiUpdateEvent.POST_STATUS);
            }
        }
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Context context;
        Fragment fragment = this.a;
        Integer numValueOf = null;
        if (fragment != null && (context = fragment.getContext()) != null) {
            if (c21629419e5 != null) {
                numValueOf = Integer.valueOf(c21629419e5.LIZ);
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    if (!NetworkStateManager.getInstance().LIZ()) {
                        DuxToast.showText(context, "当前无网络，请稍后再试");
                    }
                } else if (numValueOf.intValue() == 1 && !NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(context, "当前无网络，请稍后再试");
                }
            }
        }
    }

    public final void LJFF(CommentResponse commentResponse) {
        Comment comment;
        List<AbstractC1051800dMt> list;
        C1051640dMd c1051640dMd;
        List<C1051720dMl> list2;
        Long id;
        C1051640dMd c1051640dMd2;
        CommentListAdapter commentListAdapter;
        if (commentResponse != null && (comment = commentResponse.comment) != null) {
            if (!this.g.isDuringPosting(comment)) {
                LIZIZ(comment);
            }
            this.g.setComment(comment);
            this.g.setPosted(comment);
            C1050850dLM c1050850dLM = new C1050850dLM(comment);
            C1046450dEG c1046450dEG = this.b;
            if (c1046450dEG != null && (commentListAdapter = c1046450dEG.d) != null) {
                ArrayList arrayList = (ArrayList) commentListAdapter.d;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    AbstractC1051800dMt abstractC1051800dMt = (AbstractC1051800dMt) arrayList.get(i);
                    if ((abstractC1051800dMt instanceof C1050850dLM) && TextUtils.equals(((C1050850dLM) abstractC1051800dMt).LIZ.getFakeId(), comment.getFakeId())) {
                        arrayList.set(i, c1050850dLM);
                        commentListAdapter.notifyItemChanged(i);
                        break;
                    }
                    i++;
                }
            }
            C1046450dEG c1046450dEG2 = this.b;
            if (c1046450dEG2 != null && (c1051640dMd2 = c1046450dEG2.a) != null) {
                list = c1051640dMd2.LIZ;
            } else {
                list = null;
            }
            LJII(list, c1050850dLM);
            C1046450dEG c1046450dEG3 = this.b;
            if (c1046450dEG3 != null && (c1051640dMd = c1046450dEG3.a) != null && (list2 = c1051640dMd.LIZIZ) != null) {
                Iterator<C1051720dMl> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C1051720dMl next = it.next();
                    PromotionProductCommentDTO promotionProductCommentDTO = next.LIZ;
                    if (promotionProductCommentDTO != null) {
                        id = promotionProductCommentDTO.getId();
                    } else {
                        id = null;
                    }
                    if (Intrinsics.areEqual(id, c1050850dLM.LIZ.getGroupId())) {
                        LJII(next.LIZIZ, c1050850dLM);
                        break;
                    }
                }
            }
            this.g.remove(comment);
        }
    }

    public PostCommentManager(Fragment fragment, C1046450dEG c1046450dEG) {
        this.a = fragment;
        this.b = c1046450dEG;
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJLIIIJILLIZJL();
        this.g = C1047160dFP.LIZ;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 421));
    }

    public static void LJII(List list, C1050850dLM c1050850dLM) {
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC1051800dMt abstractC1051800dMt = (AbstractC1051800dMt) list.get(i);
                if ((abstractC1051800dMt instanceof C1050850dLM) && TextUtils.equals(((C1050850dLM) abstractC1051800dMt).LIZ.getFakeId(), c1050850dLM.LIZ.getFakeId())) {
                    list.set(i, c1050850dLM);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        r4 = ((java.util.ArrayList) r9.d).size();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter r9, com.ss.android.ugc.aweme.comment.model.Comment r10) {
        /*
            r8 = this;
            java.lang.Long r0 = r10.getGroupId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r5 = 0
            int r3 = r9.LLLLJI(r5, r0)
            int r4 = r3 + 1
            java.util.List<X.0dMt> r0 = r9.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.size()
        L17:
            if (r4 >= r2) goto L23
            int r1 = r9.getBasicItemViewType(r4)
            r0 = 307(0x133, float:4.3E-43)
            if (r1 == r0) goto L90
            if (r4 >= 0) goto L2b
        L23:
            java.util.List<X.0dMt> r0 = r9.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r4 = r0.size()
        L2b:
            if (r3 < 0) goto L93
            X.0dEG r0 = r8.b
            if (r0 == 0) goto L77
            X.0dMd r2 = r0.a
            if (r2 == 0) goto L77
            java.lang.Long r0 = r10.getGroupId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r0 = r4 - r3
            int r7 = r0 + (-1)
            java.lang.String r0 = "cid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0dMl r6 = r2.LIZLLL(r1)
            if (r6 == 0) goto L77
            if (r7 < 0) goto L77
            X.0dMh r5 = r6.LIZJ
            if (r5 == 0) goto L63
            int r0 = r5.LJI
            int r0 = r0 + 1
            r5.LJIIIZ(r0)
            long r2 = r5.LIZLLL()
            r0 = 1
            long r2 = r2 + r0
            r5.LJIIJJI(r2)
        L63:
            java.util.List<X.0dMt> r2 = r6.LIZIZ
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r0 = r2.size()
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r7, r0)
            X.0dLM r0 = new X.0dLM
            r0.<init>(r10)
            r2.add(r1, r0)
        L77:
            X.0dLM r1 = new X.0dLM
            r1.<init>(r10)
            java.util.List<X.0dMt> r0 = r9.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r4, r1)
            r9.notifyItemInserted(r4)
            androidx.recyclerview.widget.RecyclerView r1 = r8.f
            if (r1 == 0) goto L8f
            int r0 = r4 + 1
            r1.scrollToPosition(r0)
        L8f:
            return r4
        L90:
            int r4 = r4 + 1
            goto L17
        L93:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager.LIZJ(com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter, com.ss.android.ugc.aweme.comment.model.Comment):int");
    }

    public final void LIZLLL(Comment comment, Exception exc) {
        Context context;
        CommentListAdapter commentListAdapter;
        if (!this.g.isDuringPosting(comment)) {
            LIZIZ(comment);
        }
        this.g.setFailed(comment);
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        RecyclerView recyclerView = this.f;
        CommentListAdapter commentListAdapter2 = null;
        String fakeId = null;
        if (recyclerView != null) {
            context = recyclerView.getContext();
        } else {
            context = null;
        }
        int i = LIZ()[0];
        boolean z = true;
        int i2 = LIZ()[1];
        int position = this.g.getPosition(comment);
        if (position != -1 && i >= 0 && i2 >= 0 && position >= i && position <= i2) {
            z = false;
        }
        if (commentServiceLLLL.LJIIZILJ(context, exc, 0, z)) {
            this.g.remove(comment);
            C1046450dEG c1046450dEG = this.b;
            if (c1046450dEG != null && (commentListAdapter = c1046450dEG.d) != null) {
                if (comment != null) {
                    fakeId = comment.getFakeId();
                }
                if (!TextUtils.isEmpty(fakeId)) {
                    int size = ((ArrayList) commentListAdapter.d).size();
                    for (int i3 = 0; i3 < size; i3++) {
                        AbstractC1051800dMt abstractC1051800dMt = (AbstractC1051800dMt) ((ArrayList) commentListAdapter.d).get(i3);
                        if ((abstractC1051800dMt instanceof C1050850dLM) && Intrinsics.areEqual(((C1050850dLM) abstractC1051800dMt).LIZ.getFakeId(), fakeId)) {
                            ArrayList arrayList = new ArrayList(commentListAdapter.d);
                            ((ArrayList) commentListAdapter.d).remove(i3);
                            C1680806bL.LIZ(commentListAdapter, arrayList, commentListAdapter.d);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        int position2 = this.g.getPosition(comment);
        C1046450dEG c1046450dEG2 = this.b;
        if (c1046450dEG2 != null) {
            commentListAdapter2 = c1046450dEG2.d;
        }
        if (position2 < 0 || commentListAdapter2 == null) {
            return;
        }
        commentListAdapter2.notifyItemChanged(position2, CmtVhUiUpdateEvent.POST_STATUS);
    }

    public final void LJI(Comment comment, CommentMobParameters commentMobParameters, String str) {
        Context context;
        List<C1051720dMl> list;
        VideoCommentPageParam videoCommentPageParam;
        C1051640dMd c1051640dMd;
        Context context2;
        ICommentPostingManager iCommentPostingManager = this.g;
        Fragment fragment = this.a;
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate = null;
        String aid = null;
        commentHostAwemePlayerDelegate = null;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        if (iCommentPostingManager.isDuringPostingAndRetryOrToast(comment, context, new ALambdaS549S0200000_24(this, comment, 50))) {
            C1053000dOp.LJI("Cannot comment because it is during posting");
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            C1046450dEG c1046450dEG = this.b;
            if (c1046450dEG != null) {
                Fragment fragment2 = this.a;
                if (fragment2 != null) {
                    context2 = fragment2.getContext();
                } else {
                    context2 = null;
                }
                String enterFrom = c1046450dEG.getEnterFrom();
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", "");
                Aweme aweme = c1046450dEG.c;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                c0vss.LIZ.putString("group_id", aid);
                AccountProxyService.showLogin(context2, enterFrom, "reply_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0dMz
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                    }
                });
                return;
            }
            return;
        }
        C1046450dEG c1046450dEG2 = this.b;
        if (c1046450dEG2 != null && (c1051640dMd = c1046450dEG2.a) != null) {
            list = c1051640dMd.LIZIZ;
        } else {
            list = null;
        }
        this.c = comment;
        this.h = null;
        if (str != null) {
            this.h = str;
        }
        InputControllerBravo inputControllerBravo = (InputControllerBravo) this.i.getValue();
        C1046450dEG c1046450dEG3 = this.b;
        if (c1046450dEG3 != null && (videoCommentPageParam = c1046450dEG3.e) != null) {
            commentHostAwemePlayerDelegate = videoCommentPageParam.getCommentHostAwemePlayerDelegate();
        }
        inputControllerBravo.LIZ(comment, commentMobParameters, commentHostAwemePlayerDelegate, Boolean.valueOf(C1051730dMm.LIZ(list, comment, this.d)));
    }
}
