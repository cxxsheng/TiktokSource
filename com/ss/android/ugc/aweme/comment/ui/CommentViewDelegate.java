package com.ss.android.ugc.aweme.comment.ui;

import X.AbstractC1044100dAT;
import X.AbstractC1045160dCB;
import X.C0XH9;
import X.C1037980d0b;
import X.C1040090d40;
import X.C1041300d5x;
import X.C1042830d8Q;
import X.C1043270d98;
import X.C1043750d9u;
import X.C1043790d9y;
import X.C1044120dAV;
import X.C1044470dB4;
import X.C1044480dB5;
import X.C1044570dBE;
import X.C1044620dBJ;
import X.C1044690dBQ;
import X.C1044760dBX;
import X.C1044780dBZ;
import X.C1044910dBm;
import X.C1044980dBt;
import X.C1045080dC3;
import X.C1045260dCL;
import X.C1045480dCh;
import X.C1045850dDI;
import X.C1045880dDL;
import X.C1047100dFJ;
import X.C1047160dFP;
import X.C1050390dKc;
import X.C1051100dLl;
import X.C1052020dNF;
import X.C1052960dOl;
import X.C1053000dOp;
import X.C1056400dUJ;
import X.C1063240dfL;
import X.C10XR;
import X.C150600b7;
import X.C2304211F1c;
import X.C244600qH;
import X.C819590Vyk;
import X.InterfaceC1038370d1E;
import X.InterfaceC1040120d43;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentRVModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionLeaveTriggerEnum;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.popview.OnCommentListShowTrigger;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS200S1100000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

@Deprecated(message = "后续会移除，功能主要迁移到[CommentListPanelUiModule],如果要使用，请用相关的Ability")
/* loaded from: classes18.dex */
public final class CommentViewDelegate implements C0XH9<Comment>, InterfaceC1038370d1E {
    public final Context a;
    public final Fragment b;
    public final RecyclerView c;
    public final CommentListRecyclerViewModel d;
    public String e;
    public CommentOrientationViewModel f;
    public final C1043750d9u g;
    public boolean h;
    public boolean i;
    public final WeakHandler j;
    public final C1044760dBX k;
    public final CommentRVModule l;

    /* renamed from: m, reason: collision with root package name */
    public final C1044480dB5 f9016m;
    public final C1044980dBt n;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Comment> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    public final BaseCommentAdapter<ICommentItem> LIZIZ() {
        RecyclerView.Adapter adapter = this.c.getAdapter();
        if (adapter instanceof BaseCommentAdapter) {
            return (BaseCommentAdapter) adapter;
        }
        return null;
    }

    public final List<ICommentItem> LIZJ() {
        return this.d.bl1().LIZ;
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        LJIIL(new ArrayList());
    }

    public final Aweme LIZ() {
        CommentRoot<?> commentRootLLLZ;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ = LIZIZ();
        if (baseCommentAdapterLIZIZ != null && (commentRootLLLZ = baseCommentAdapterLIZIZ.LLLZ()) != null) {
            return C1052020dNF.LIZIZ(commentRootLLLZ);
        }
        return null;
    }

    public final VideoCommentPageParam LIZLLL() {
        MutableLiveData<VideoCommentPageParam> mutableLiveData;
        C1043750d9u c1043750d9u = this.g;
        if (c1043750d9u != null && (mutableLiveData = c1043750d9u.b) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    public final boolean LJI() {
        C1045850dDI c1045850dDILIZIZ;
        Fragment fragment = this.b;
        if (fragment != null && fragment.getActivity() != null && (c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.b.getActivity())) != null) {
            return c1045850dDILIZIZ.f;
        }
        return false;
    }

    public final void LJIIJ() {
        MutableLiveData<C1043270d98> mutableLiveData;
        C1043750d9u c1043750d9u = this.g;
        if (c1043750d9u != null && (mutableLiveData = c1043750d9u.d) != null) {
            mutableLiveData.setValue(new C1043270d98(CommentListStatus.IDLE));
        }
    }

    public final void LJIILIIL() {
        if (this.k.LJJIIJ() != null && !C1044780dBZ.LJFF(LIZJ())) {
            LJIIL(LIZJ());
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        FragmentActivity fragmentActivity;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        C1044760dBX c1044760dBX = this.k;
        c1044760dBX.getClass();
        Context context = c1044760dBX.f;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (!C1040090d40.LIZ(fragmentActivity) && (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) != null) {
            baseCommentAdapterLJJIIJ.showLoadMoreLoading();
        }
    }

    public final void LJIILL() {
        Integer num;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ = LIZIZ();
        if (baseCommentAdapterLIZIZ == null) {
            return;
        }
        C1043750d9u c1043750d9u = this.d.g.LJIILL;
        if ((c1043750d9u != null && (num = c1043750d9u.Z) != null && num.intValue() == 0) || C1043790d9y.LIZLLL(this.g)) {
            return;
        }
        baseCommentAdapterLIZIZ.setShowFooter(true);
        baseCommentAdapterLIZIZ.LLLLLLLLLL();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        FragmentActivity fragmentActivity;
        C1043750d9u c1043750d9u;
        MutableLiveData<C1043270d98> mutableLiveData;
        Context context = this.a;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (!C1040090d40.LIZ(fragmentActivity) && (c1043750d9u = this.g) != null && (mutableLiveData = c1043750d9u.d) != null) {
            mutableLiveData.setValue(new C1043270d98(CommentListStatus.LOADING));
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = this.k.LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.showLoadMoreError();
        }
    }

    public final void LJIIIIZZ(boolean z) {
        C1044690dBQ c1044690dBQ;
        CommentAdapterMobs commentAdapterMobsLLLLZLLLI;
        C1044760dBX c1044760dBX = this.k;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.LLZLL(z);
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = c1044760dBX.LJJIIJ();
        if (baseCommentAdapterLJJIIJ2 != null && (commentAdapterMobsLLLLZLLLI = baseCommentAdapterLJJIIJ2.LLLLZLLLI()) != null) {
            commentAdapterMobsLLLLZLLLI.LJI(z);
        }
        if (!z && (c1044690dBQ = this.l.LJIIIIZZ) != null) {
            C10XR c10xr = c1044690dBQ.LIZ;
            if (c10xr != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
            }
            c1044690dBQ.LIZ = null;
            c1044690dBQ.LIZJ = null;
            c1044690dBQ.LIZLLL = null;
            c1044690dBQ.LIZIZ = null;
        }
    }

    public final void LJII(String str) {
        FragmentActivity fragmentActivity;
        String cid;
        Comment first;
        this.f9016m.LJII(str);
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = this.k.LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            baseCommentAdapterLJJIIJ.LLZLLIL(str);
        }
        LJIILIIL();
        Context context = this.a;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity);
            Pair<? extends Comment, Integer> pair = c1050390dKcLIZ.j;
            if (pair != null && (first = pair.getFirst()) != null) {
                cid = first.getCid();
            } else {
                cid = null;
            }
            if (Intrinsics.areEqual(cid, str)) {
                c1050390dKcLIZ.j = null;
            }
        }
        EventBusWrapper.post(new C1051100dLl(4, this.e));
    }

    public final void LJIIJJI(C1044910dBm c1044910dBm) {
        String str;
        CommentRoot<?> commentRootLLLZ;
        C1043750d9u c1043750d9u = this.g;
        FragmentActivity fragmentActivity = null;
        if (c1043750d9u != null && (str = c1043750d9u.f2843X) != null) {
            BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ = LIZIZ();
            if (baseCommentAdapterLIZIZ != null) {
                commentRootLLLZ = baseCommentAdapterLIZIZ.LLLZ();
            } else {
                commentRootLLLZ = null;
            }
            if (C1043790d9y.LIZIZ(LIZLLL(), commentRootLLLZ)) {
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                Context context = this.a;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                }
                CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL(fragmentActivity);
                if (commentColorModeLLIL == null) {
                    commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
                }
                C1043790d9y.LIZ(c1044910dBm, str, commentColorModeLLIL, new ALambdaS200S1100000_24(this, str, 2));
                return;
            }
        }
        c1044910dBm.LIZIZ = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f11226e);
    }

    public final void LJIIL(List<? extends ICommentItem> list) {
        CharSequence text;
        C1044760dBX c1044760dBX = this.k;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            if (list != null && C1044780dBZ.LJIIIIZZ(list)) {
                c1044760dBX.i.g.setValue(Boolean.TRUE);
                c1044760dBX.i.d.setValue(new C1043270d98(CommentListStatus.IDLE));
                C1044910dBm c1044910dBm = new C1044910dBm();
                if (C1045080dC3.LIZ(c1044760dBX.f)) {
                    text = c1044760dBX.f.getText(R.string.__res_0x7f11166e);
                } else {
                    text = C244600qH.LIZ;
                }
                c1044910dBm.LIZIZ = text;
                c1044760dBX.i.e.setValue(c1044910dBm);
                baseCommentAdapterLJJIIJ.setShowFooter(true);
                baseCommentAdapterLJJIIJ.LLLLLLLLLL();
                if (baseCommentAdapterLJJIIJ.getItemCount() > 0) {
                    baseCommentAdapterLJJIIJ.notifyItemChanged(baseCommentAdapterLJJIIJ.getItemCount() - 1);
                }
            } else {
                c1044760dBX.i.g.setValue(Boolean.FALSE);
                baseCommentAdapterLJJIIJ.setShowFooter(false);
                c1044760dBX.LJJIJ();
            }
        }
        this.h = true;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        C1044760dBX c1044760dBX = this.k;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            if (baseCommentAdapterLJJIIJ.isShowFooter()) {
                baseCommentAdapterLJJIIJ.setShowFooter(false);
            }
            if (exc instanceof ApiServerException) {
                c1044760dBX.LJJIJ();
                if (((ApiException) exc).getErrorCode() == 14) {
                    C819590Vyk.LJ(c1044760dBX.f, exc);
                }
            } else {
                c1044760dBX.i.d.setValue(new C1043270d98(CommentListStatus.ERROR));
            }
            c1044760dBX.i.Q = exc;
        }
        this.n.LIZIZ();
    }

    public final void LJ(boolean z) {
        LinkDiggData linkDiggData;
        LinkDiggData linkDiggData2;
        int i;
        Long lValueOf = null;
        if (z) {
            Aweme awemeLIZ = LIZ();
            if (awemeLIZ != null && (linkDiggData2 = awemeLIZ.linkDiggData) != null) {
                Long diggCount = linkDiggData2.getDiggCount();
                if (diggCount != null) {
                    long jLongValue = diggCount.longValue();
                    if (Intrinsics.areEqual(linkDiggData2.getUserDigged(), Boolean.TRUE)) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                    lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(jLongValue + i, 0L));
                }
                linkDiggData2.setDiggCount(lValueOf);
                Boolean userDigged = linkDiggData2.getUserDigged();
                Boolean bool = Boolean.FALSE;
                linkDiggData2.setUserDigged(Boolean.valueOf(Intrinsics.areEqual(userDigged, bool)));
                linkDiggData2.setUserBuried(bool);
                return;
            }
            return;
        }
        Aweme awemeLIZ2 = LIZ();
        if (awemeLIZ2 == null || (linkDiggData = awemeLIZ2.linkDiggData) == null) {
            return;
        }
        if (Intrinsics.areEqual(linkDiggData.getUserDigged(), Boolean.TRUE)) {
            Long diggCount2 = linkDiggData.getDiggCount();
            if (diggCount2 != null) {
                lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(diggCount2.longValue() - 1, 0L));
            }
            linkDiggData.setDiggCount(lValueOf);
        }
        Boolean userBuried = linkDiggData.getUserBuried();
        Boolean bool2 = Boolean.FALSE;
        linkDiggData.setUserBuried(Boolean.valueOf(Intrinsics.areEqual(userBuried, bool2)));
        linkDiggData.setUserDigged(bool2);
    }

    public final void LJFF(Comment comment) {
        CommentRoot<?> value;
        String uid;
        User user;
        String awemeId;
        int iFindFirstVisibleItemPosition;
        LinearLayoutManager linearLayoutManager;
        String uid2;
        String authorUid;
        MutableLiveData<CommentRoot<?>> mutableLiveData;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ = LIZIZ();
        if (baseCommentAdapterLIZIZ != null && comment != null && this.d.Cr0(comment.getCid()) < 0) {
            C1043750d9u c1043750d9u = this.g;
            if (c1043750d9u != null && (mutableLiveData = c1043750d9u.a) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            List<ICommentItem> listLIZJ = LIZJ();
            if (listLIZJ.isEmpty()) {
                User user2 = comment.getUser();
                if (user2 != null) {
                    uid2 = user2.getUid();
                } else {
                    uid2 = null;
                }
                Aweme awemeLIZIZ = C1052020dNF.LIZIZ(value);
                if (awemeLIZIZ != null) {
                    authorUid = awemeLIZIZ.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (Intrinsics.areEqual(uid2, authorUid)) {
                    this.i = false;
                }
            } else {
                for (ICommentItem iCommentItem : listLIZJ) {
                    if (iCommentItem instanceof InterfaceC1040120d43) {
                        Comment comment2 = ((InterfaceC1040120d43) iCommentItem).getComment();
                        if (comment2 != null && (user = comment2.getUser()) != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId()) && iCommentItem.getViewType() == 1) {
                            this.i = false;
                        }
                    }
                    this.i = true;
                }
            }
            baseCommentAdapterLIZIZ.LLZLI(comment);
            Long groupId = comment.getGroupId();
            if (groupId == null || (awemeId = groupId.toString()) == null) {
                awemeId = comment.getAwemeId();
            }
            C2304211F1c.LIZLLL("PUBLISH_COMMENT", awemeId);
            if (!LIZJ().isEmpty() && !C1044780dBZ.LJIIJJI(LIZJ()) && !C1044780dBZ.LJIIL(LIZJ())) {
                if (C1044620dBJ.LJJJIL(comment)) {
                    AbstractC1045160dCB abstractC1045160dCB = this.d.h;
                    C1045480dCh c1045480dCh = new C1045480dCh(comment, null, 6);
                    abstractC1045160dCB.getClass();
                    abstractC1045160dCB.LIZJ(c1045480dCh);
                } else {
                    RecyclerView.LayoutManager layoutManager = this.l.LIZ.getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    } else {
                        iFindFirstVisibleItemPosition = -1;
                    }
                    Rect rectLIZJ = this.l.LIZJ(iFindFirstVisibleItemPosition);
                    this.l.LJIIIIZZ(iFindFirstVisibleItemPosition, rectLIZJ);
                    this.l.LIZ.scrollToPosition(0);
                    AbstractC1045160dCB abstractC1045160dCB2 = this.d.h;
                    C1045480dCh c1045480dCh2 = new C1045480dCh(comment, null, 6);
                    abstractC1045160dCB2.getClass();
                    abstractC1045160dCB2.LIZJ(c1045480dCh2);
                    int iCr0 = this.d.Cr0(comment.getCid());
                    this.l.LJII(iCr0);
                    LJIILJJIL(iFindFirstVisibleItemPosition, iCr0, rectLIZJ);
                }
            } else {
                AbstractC1045160dCB abstractC1045160dCB3 = this.d.h;
                C1045480dCh c1045480dCh3 = new C1045480dCh(comment, null, 6);
                abstractC1045160dCB3.getClass();
                abstractC1045160dCB3.LIZJ(c1045480dCh3);
                LJIIJ();
                if (LIZJ().isEmpty()) {
                    this.l.LJII(0);
                }
            }
            LJIILL();
        }
    }

    public final void LJIIIZ(final Comment comment) {
        Activity currentActivity;
        Activity currentActivity2;
        int commentType;
        MutableLiveData<CommentRoot<?>> mutableLiveData;
        final BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        String fakeId;
        C1043750d9u c1043750d9u;
        MutableLiveData<VideoCommentPageParam> mutableLiveData2;
        Comment comment2;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2;
        CommentRoot<?> commentRootLLLZ;
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentRoot<?> value = null;
        int iHashCode = 0;
        if (C1044620dBJ.LJJJJJL(comment) && (baseCommentAdapterLJJIIJ2 = this.k.LJJIIJ()) != null && (commentRootLLLZ = baseCommentAdapterLJJIIJ2.LLLZ()) != null && commentRootLLLZ.LJ()) {
            Context currentActivity3 = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity3 == null) {
                currentActivity3 = AppContextManager.INSTANCE.getApplicationContext();
            }
            comment.setLabelText(currentActivity3.getString(R.string.__res_0x7f11070e));
            comment.setLabelType(1);
        }
        C1043750d9u c1043750d9u2 = this.g;
        if (c1043750d9u2 != null && (comment2 = c1043750d9u2.M) != null && C1044620dBJ.LJJJIL(comment2) && !TextUtils.isEmpty(comment.getReplyToReplyId())) {
            comment.setReplyId(comment2.getReplyId());
            User user = comment2.getUser();
            if (user != null) {
                comment.setReplyToUserName(UserNameUtils.LIZIZ(user, ""));
            }
        }
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if (!c1047160dFP.isDuringPosting(comment)) {
            LJFF(comment);
            LJIIJ();
            if (this.h && (c1043750d9u = this.g) != null && (mutableLiveData2 = c1043750d9u.b) != null && mutableLiveData2.getValue() != null) {
                if (C1047100dFJ.LJI(this.g.a.getValue())) {
                    C1044910dBm c1044910dBm = new C1044910dBm();
                    LJIIJJI(c1044910dBm);
                    Boolean bool = Boolean.FALSE;
                    c1044910dBm.LIZJ = bool;
                    c1044910dBm.LIZLLL = bool;
                    this.g.e.setValue(c1044910dBm);
                } else {
                    C1044910dBm c1044910dBm2 = new C1044910dBm();
                    LJIIJJI(new C1044910dBm());
                    this.g.e.setValue(c1044910dBm2);
                }
            }
        }
        c1047160dFP.setComment(comment);
        C1044760dBX c1044760dBX = this.k;
        c1044760dBX.getClass();
        Fragment fragment = c1044760dBX.g;
        if (((fragment != null && (currentActivity = fragment.getActivity()) != null) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) && (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) != null) {
            Iterator<ICommentItem> it = c1044760dBX.im().iterator();
            final int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ICommentItem next = it.next();
                if (next instanceof InterfaceC1040120d43) {
                    Comment comment3 = ((InterfaceC1040120d43) next).getComment();
                    if (comment3 != null) {
                        fakeId = comment3.getFakeId();
                    } else {
                        fakeId = null;
                    }
                    if (TextUtils.equals(fakeId, comment.getFakeId())) {
                        if (i >= 0) {
                            TimonTransmit.android_app_Activity_runOnUiThread(currentActivity, new Runnable() { // from class: X.0dAy
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (C1044620dBJ.LJJJJJL(comment)) {
                                        baseCommentAdapterLJJIIJ.notifyItemChanged(i);
                                    } else {
                                        baseCommentAdapterLJJIIJ.notifyItemChanged(i, CmtVhUiUpdateEvent.VIDEO);
                                    }
                                }
                            });
                        }
                    }
                }
                i++;
            }
        }
        if (C1044620dBJ.LJJJJJL(comment)) {
            CommentListRecyclerViewModel commentListRecyclerViewModel = this.d;
            C1044570dBE c1044570dBE = new C1044570dBE(comment, C1045880dDL.LIZ(), LJI());
            commentListRecyclerViewModel.getClass();
            commentListRecyclerViewModel.cl1(c1044570dBE);
            C1047160dFP.LIZ.remove(comment);
            Fragment fragment2 = this.b;
            if (((fragment2 != null && (currentActivity2 = fragment2.getActivity()) != null) || (currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity()) != null) && (currentActivity2 instanceof FragmentActivity)) {
                Comment commentM814clone = comment.m814clone();
                if (comment.getCommentType() != 305 && comment.getCommentType() != 306) {
                    commentType = comment.getCommentType();
                } else {
                    commentType = 2;
                }
                commentM814clone.setCommentType(commentType);
                C1043750d9u c1043750d9u3 = this.g;
                if (c1043750d9u3 != null && (mutableLiveData = c1043750d9u3.a) != null) {
                    value = mutableLiveData.getValue();
                }
                C1045260dCL.LIZ(new C1045480dCh(commentM814clone, value, 4));
                C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ((FragmentActivity) currentActivity2);
                Fragment fragment3 = this.b;
                if (fragment3 != null) {
                    iHashCode = fragment3.hashCode();
                }
                c1050390dKcLIZ.Zk1(commentM814clone, Integer.valueOf(iHashCode));
            }
        }
    }

    @Override // X.InterfaceC1038370d1E
    public final void mi(int i, boolean z) {
        CommentRVModule commentRVModule = this.l;
        if (z) {
            commentRVModule.LIZ.smoothScrollToPosition(i);
        } else {
            commentRVModule.LIZ.scrollToPosition(i);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Comment> list, boolean z) {
        if (list == null || this.k.LJJIIJ() == null) {
            return;
        }
        C1044760dBX c1044760dBX = this.k;
        c1044760dBX.getClass();
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            if (list.isEmpty()) {
                z = false;
            }
            C1043750d9u c1043750d9u = c1044760dBX.i;
            if ((c1043750d9u.Z != null && c1043750d9u.H0 > 0) || z) {
                baseCommentAdapterLJJIIJ.resetLoadMoreState();
            } else {
                baseCommentAdapterLJJIIJ.LLLLLLLLLL();
            }
        }
        if (!list.isEmpty()) {
            String awemeId = list.get(0).getAwemeId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentViewDelegate: onLoadMoreResult() => aid = ");
            sb.append(awemeId);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            this.n.LIZ(list, false);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(final List<Comment> list, boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        if (list == null) {
            return;
        }
        this.n.LIZJ(list);
        final boolean z2 = true;
        final boolean z3 = false;
        if (this.k.LJJIIJ() == null) {
            return;
        }
        C1044760dBX c1044760dBX = this.k;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            if (!C1043790d9y.LIZLLL(c1044760dBX.i)) {
                c1044760dBX.i.d.setValue(new C1043270d98(CommentListStatus.IDLE));
            }
            C1043750d9u c1043750d9u = c1044760dBX.i;
            if (c1043750d9u.Z != null && c1043750d9u.H0 > 0) {
                baseCommentAdapterLJJIIJ.LLLLJI();
            } else if (!z) {
                baseCommentAdapterLJJIIJ.setShowFooter(true);
                baseCommentAdapterLJJIIJ.LLLLLLLLLL();
            } else {
                baseCommentAdapterLJJIIJ.resetLoadMoreState();
            }
            if (C1052960dOl.LIZJ(c1044760dBX.i.b.getValue(), c1044760dBX.g) && z) {
                baseCommentAdapterLJJIIJ.setShowFooter(false);
            }
        }
        C1044480dB5 c1044480dB5 = this.f9016m;
        CommentIntentionStruct commentIntentionStruct = c1044480dB5.LIZLLL;
        if (commentIntentionStruct != null) {
            C1044470dB4.LIZ(commentIntentionStruct, CommentIntentionLeaveTriggerEnum.UserIgnore.getValue());
            c1044480dB5.LIZLLL = null;
        }
        if (C1044780dBZ.LJIIZILJ(LIZJ()) || C1044780dBZ.LJIIIZ(LIZJ())) {
            C1053000dOp.LJI("CommentViewDelegate#onRefreshResult: setDataAfterRefreshLoad");
            final CommentRVModule commentRVModule = this.l;
            TimonTransmit.android_view_View_postDelayed(commentRVModule.LIZ, new Runnable() { // from class: X.0dBl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1364110lUc c1364110lUc;
                    RecyclerView recyclerView = commentRVModule.LIZ;
                    if (z3) {
                        c1364110lUc = new C1364110lUc();
                    } else {
                        c1364110lUc = null;
                    }
                    recyclerView.setItemAnimator(c1364110lUc);
                }
            }, 0);
            final CommentRVModule commentRVModule2 = this.l;
            TimonTransmit.android_view_View_postDelayed(commentRVModule2.LIZ, new Runnable() { // from class: X.0dBl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1364110lUc c1364110lUc;
                    RecyclerView recyclerView = commentRVModule2.LIZ;
                    if (z2) {
                        c1364110lUc = new C1364110lUc();
                    } else {
                        c1364110lUc = null;
                    }
                    recyclerView.setItemAnimator(c1364110lUc);
                }
            }, 120);
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = this.k.LJJIIJ();
        if (baseCommentAdapterLJJIIJ2 != null) {
            baseCommentAdapterLJJIIJ2.LLZLLLL();
        }
        this.j.post(new Runnable() { // from class: X.0dUl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z4;
                FragmentActivity activity;
                MutableLiveData<VideoCommentPageParam> mutableLiveData2;
                VideoCommentPageParam value;
                CommentViewDelegate commentViewDelegate = this.a;
                List<Comment> list2 = list;
                commentViewDelegate.getClass();
                Context context = commentViewDelegate.a;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ((FragmentActivity) context);
                boolean zIsPortrait = true;
                if (list2 == null) {
                    z4 = true;
                } else {
                    Iterator<Comment> it = list2.iterator();
                    z4 = false;
                    boolean z5 = false;
                    while (true) {
                        if (it.hasNext()) {
                            int commentType = it.next().getCommentType();
                            if (commentType == 0 || commentType == 1 || commentType == 2 || (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f && (commentType == 304 || commentType == 305 || commentType == 306))) {
                                break;
                            } else {
                                z5 = true;
                            }
                        } else {
                            z4 = z5;
                            break;
                        }
                    }
                }
                Bundle bundle = new Bundle();
                if (commentViewDelegate.f == null) {
                    commentViewDelegate.f = C1041300d5x.LIZ((FragmentActivity) commentViewDelegate.a);
                }
                CommentOrientationViewModel commentOrientationViewModel = commentViewDelegate.f;
                if (commentOrientationViewModel != null) {
                    zIsPortrait = commentOrientationViewModel.isPortrait();
                }
                bundle.putBoolean("is_portrait", zIsPortrait);
                C1043750d9u c1043750d9u2 = commentViewDelegate.g;
                if (c1043750d9u2 != null && (mutableLiveData2 = c1043750d9u2.b) != null && (value = mutableLiveData2.getValue()) != null) {
                    bundle.putBoolean("force_open_reply", value.isForceOpenReply());
                }
                Lazy lazy = CommentListPageRouter.LIZIZ;
                bundle.putBoolean("is_comment_tab", CommentListPageRouter.LJFF(commentViewDelegate.a));
                bundle.putBoolean("is_comment_empty", z4);
                Fragment fragment = commentViewDelegate.b;
                if (fragment != null && (activity = fragment.getActivity()) != null) {
                    PopViewManager.LJIIIIZZ(activity, new String[]{"LongPressGuideRegistry"}, new ALambdaS855S0100000_24(bundle, 348));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, commentViewDelegate.a, activity), OnCommentListShowTrigger.LIZ);
                }
            }
        });
        C1043750d9u c1043750d9u2 = this.g;
        if (c1043750d9u2 != null && (mutableLiveData = c1043750d9u2.B) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public final void LJIILJJIL(int i, int i2, Rect rect) {
        Fragment fragment;
        if (i != -1 && rect != null && (fragment = this.b) != null) {
            if (i2 <= i) {
                i++;
            }
            AbstractC1044100dAT abstractC1044100dAT = (AbstractC1044100dAT) C1056400dUJ.LIZIZ(C1044120dAV.class, fragment);
            if (abstractC1044100dAT != null) {
                abstractC1044100dAT.LIZ(new Triple(Integer.valueOf(i), Integer.valueOf(rect.top), "post"));
            }
        }
    }

    public CommentViewDelegate(int i, FragmentActivity mContext, Fragment fragment, RecyclerView recyclerView, CommentListRecyclerViewModel commentListRecyclerViewModel) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(commentListRecyclerViewModel, "commentListRecyclerViewModel");
        this.a = mContext;
        this.b = fragment;
        this.c = recyclerView;
        this.d = commentListRecyclerViewModel;
        this.i = true;
        WeakHandler weakHandler = new WeakHandler(null);
        QmiHandler.setName2(weakHandler, "CommentViewDelegate_<init>_weakHandler");
        this.j = weakHandler;
        C1044760dBX c1044760dBX = new C1044760dBX(commentListRecyclerViewModel, mContext, fragment, i);
        this.k = c1044760dBX;
        this.l = new CommentRVModule(i, mContext, fragment, recyclerView, commentListRecyclerViewModel);
        this.f9016m = new C1044480dB5(mContext, fragment, c1044760dBX);
        this.n = new C1044980dBt(new ALambdaS855S0100000_24(this, 347), mContext, fragment);
        if (!(C150600b7.LIZ != 0)) {
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.f = C1041300d5x.LIZ(mContext);
        }
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(mContext);
        }
        this.g = c1043750d9uLIZIZ;
        c1044760dBX.LJJII(recyclerView);
        c1044760dBX.LJJIII(null);
    }
}
