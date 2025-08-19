package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.AbstractC1045160dCB;
import X.C0HUT;
import X.C0W1N;
import X.C1006140cBF;
import X.C1037980d0b;
import X.C1040250d4G;
import X.C1040310d4M;
import X.C1041120d5f;
import X.C1041290d5w;
import X.C1041470d6E;
import X.C1042830d8Q;
import X.C1043210d92;
import X.C1043620d9h;
import X.C1043750d9u;
import X.C1043910dAA;
import X.C1044760dBX;
import X.C1044770dBY;
import X.C1044780dBZ;
import X.C1045850dDI;
import X.C1046610dEW;
import X.C1048340dHJ;
import X.C1049960dJv;
import X.C1052020dNF;
import X.C1054590dRO;
import X.C1054620dRR;
import X.C1054640dRT;
import X.C1064290dh2;
import X.C1064340dh7;
import X.C1289380jY5;
import X.C2178201A6l;
import X.C508550JqE;
import X.C819590Vyk;
import X.InterfaceC1038170d0u;
import X.InterfaceC1040120d43;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044810dBc;
import X.InterfaceC1050370dKa;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListDiggListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class CommentListDiggListener implements InterfaceC1038170d0u, InterfaceC1050370dKa {
    public final FragmentActivity a;
    public final Fragment b;
    public final C1043750d9u c;
    public CommentRoot<?> d;
    public VideoCommentPageParam e;
    public final LifecycleOwner f;
    public CommentDiggPresenter g;
    public C1049960dJv h;
    public User i;
    public String j;
    public boolean k;

    public final VideoCommentPageParam LJJIIZ() {
        VideoCommentPageParam videoCommentPageParam = this.e;
        if (videoCommentPageParam == null) {
            return this.c.b.getValue();
        }
        return videoCommentPageParam;
    }

    @Override // X.InterfaceC1038170d0u
    public final void LJIL(C1040310d4M c1040310d4M) {
        CommentListRecyclerViewModel commentListRecyclerViewModel;
        String sessionId;
        CommentListRecyclerViewModel commentListRecyclerViewModel2;
        AbstractC1045160dCB abstractC1045160dCB;
        String sessionId2;
        AbstractC1045160dCB abstractC1045160dCBS50;
        CommentVHHelper.LIZIZ(this.b);
        if (C1044770dBY.LIZ) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1043210d92.getClass();
            InterfaceC1043310d9C interfaceC1043310d9CLIZ = C1043210d92.LIZ(lifecycleOwner);
            if (interfaceC1043310d9CLIZ != null) {
                List listLIZ = C1040250d4G.LIZ(c1040310d4M);
                LifecycleOwner lifecycleOwner2 = this.b;
                if (lifecycleOwner2 == null) {
                    lifecycleOwner2 = this.a;
                }
                c1043210d92.getClass();
                InterfaceC1043310d9C interfaceC1043310d9CLIZ2 = C1043210d92.LIZ(lifecycleOwner2);
                if (interfaceC1043310d9CLIZ2 != null && (abstractC1045160dCBS50 = interfaceC1043310d9CLIZ2.s50()) != null) {
                    sessionId2 = abstractC1045160dCBS50.getSessionId();
                } else {
                    sessionId2 = null;
                }
                interfaceC1043310d9CLIZ.v6(new C1041470d6E(null, listLIZ, c1040310d4M, sessionId2));
                return;
            }
            return;
        }
        CommentViewDelegate commentViewDelegate = this.c.F;
        if (commentViewDelegate == null || (commentListRecyclerViewModel = commentViewDelegate.d) == null) {
            return;
        }
        List listLIZ2 = C1040250d4G.LIZ(c1040310d4M);
        CommentViewDelegate commentViewDelegate2 = this.c.F;
        if (commentViewDelegate2 != null && (commentListRecyclerViewModel2 = commentViewDelegate2.d) != null && (abstractC1045160dCB = commentListRecyclerViewModel2.h) != null) {
            sessionId = abstractC1045160dCB.getSessionId();
        } else {
            sessionId = null;
        }
        commentListRecyclerViewModel.cl1(new C1041470d6E(null, listLIZ2, c1040310d4M, sessionId));
    }

    @Override // X.InterfaceC1050370dKa
    public final void yz(CommentDiggResponse commentDiggResponse) throws JSONException {
        String str;
        Object next;
        ICommentItem iCommentItemLIZ;
        Comment comment;
        boolean zBooleanValue;
        CommentRoot<?> commentRootLLLZ;
        String strYk1;
        String enterFrom;
        Comment comment2;
        String str2;
        String enterFrom2;
        boolean zIsHotPlayer;
        String fromGroupId;
        FeedLiveShareParams feedLiveShareParams;
        Comment comment3;
        CommentRoot<?> commentRoot;
        Aweme awemeLIZIZ;
        String city;
        String eventType;
        String str3;
        C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
        CommentRoot<?> commentRoot2 = this.d;
        String str4 = "";
        if (commentRoot2 == null || (str = commentRoot2.LIZ) == null) {
            str = "";
        }
        C1046610dEW c1046610dEW = new C1046610dEW("CommentListDiggViewModel onDiggSuccess", str);
        Map<String, String> map = c1046610dEW.LIZ;
        CommentRoot<?> commentRoot3 = this.d;
        if (commentRoot3 != null && (str3 = commentRoot3.LIZIZ) != null) {
            str4 = str3;
        }
        map.put("serviceId", str4);
        c1064290dh2.LIZ("commentlog_action_digg", c1046610dEW);
        String str5 = null;
        C1289380jY5.LJI("like", UGCMonitor.EVENT_COMMENT, null);
        boolean z = false;
        if (C1044770dBY.LIZ) {
            C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1041120d5f.getClass();
            InterfaceC1044810dBc interfaceC1044810dBcLIZ = C1041120d5f.LIZ(lifecycleOwner);
            if (interfaceC1044810dBcLIZ != null) {
                interfaceC1044810dBcLIZ.T40(commentDiggResponse, null);
            }
        } else {
            CommentViewDelegate commentViewDelegate = this.c.F;
            if (commentViewDelegate != null) {
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ = commentViewDelegate.LIZIZ();
                if (baseCommentAdapterLIZIZ != null && (commentRootLLLZ = baseCommentAdapterLIZIZ.LLLZ()) != null && C1052020dNF.LJIILJJIL(commentRootLLLZ) && Intrinsics.areEqual(commentDiggResponse.getCid(), "10")) {
                    commentViewDelegate.LJ(true);
                }
                Iterator<T> it = commentViewDelegate.LIZJ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) next), commentDiggResponse.getCid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ICommentItem iCommentItem = (ICommentItem) next;
                if (iCommentItem instanceof CommentItemViewState) {
                    CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItem;
                    Boolean boolLJJLIIJ = commentDiggResponse.LJJLIIJ();
                    if (boolLJJLIIJ != null) {
                        zBooleanValue = boolLJJLIIJ.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    commentItemViewState.LJJIIZI(zBooleanValue);
                }
                C1044760dBX c1044760dBX = commentViewDelegate.k;
                String cid = commentDiggResponse.getCid();
                if (!c1044760dBX.im().isEmpty() && (iCommentItemLIZ = C1044780dBZ.LIZ(cid, c1044760dBX.im())) != null && (iCommentItemLIZ instanceof CommentItemViewState) && (comment = ((CommentItemViewState) iCommentItemLIZ).getComment()) != null) {
                    new C1043620d9h(comment, CmtVhUiUpdateEvent.DIGG, ((CommentListRecyclerViewModel) c1044760dBX.a).h.getSessionId()).LIZ();
                }
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
                if (baseCommentAdapterLJJIIJ != null) {
                    baseCommentAdapterLJJIIJ.LLZILL(cid);
                }
                commentViewDelegate.f9016m.LJIIIIZZ(commentDiggResponse);
            }
        }
        if (Intrinsics.areEqual(this.j, ProfileManager.VERSION) && (commentRoot = this.d) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && (city = awemeLIZIZ.getCity()) != null && TextUtils.equals(city, C1006140cBF.LIZJ())) {
            VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
            if (videoCommentPageParamLJJIIZ != null) {
                eventType = videoCommentPageParamLJJIIZ.getEventType();
            } else {
                eventType = null;
            }
            if (TextUtils.equals(eventType, "homepage_hot") && C0W1N.LIZIZ.LIZIZ().booleanValue() && C0HUT.LIZJ.LIZ(AccountProxyService.userService().getCurUser().getUid()).booleanValue()) {
                DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f1183aa, 1).show();
            }
        }
        C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
        if (c1048340dHJLIZ != null) {
            strYk1 = c1048340dHJLIZ.Yk1();
        } else {
            strYk1 = null;
        }
        if (Intrinsics.areEqual(this.j, ProfileManager.VERSION) && this.k) {
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.a);
            if (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f) {
                str2 = "comment_tree";
            } else {
                str2 = null;
            }
            VideoCommentPageParam videoCommentPageParamLJJIIZ2 = LJJIIZ();
            VideoCommentPageParam videoCommentPageParamLJJIIZ3 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ3 != null) {
                enterFrom2 = videoCommentPageParamLJJIIZ3.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            CommentRoot<?> commentRoot4 = this.d;
            String cid2 = commentDiggResponse.getCid();
            User user = this.i;
            VideoCommentPageParam videoCommentPageParamLJJIIZ4 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ4 != null) {
                zIsHotPlayer = videoCommentPageParamLJJIIZ4.isHotPlayer();
            } else {
                zIsHotPlayer = false;
            }
            VideoCommentPageParam videoCommentPageParamLJJIIZ5 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ5 != null) {
                fromGroupId = videoCommentPageParamLJJIIZ5.getFromGroupId();
            } else {
                fromGroupId = null;
            }
            VideoCommentPageParam videoCommentPageParamLJJIIZ6 = LJJIIZ();
            if (videoCommentPageParamLJJIIZ6 != null) {
                feedLiveShareParams = videoCommentPageParamLJJIIZ6.getFeedLiveShareParams();
            } else {
                feedLiveShareParams = null;
            }
            C1040310d4M value = this.c.i.getValue();
            if (value != null) {
                comment3 = value.LIZ;
            } else {
                comment3 = null;
            }
            C1040310d4M value2 = this.c.i.getValue();
            if (value2 != null) {
                str5 = value2.LIZIZ;
            }
            C1040310d4M value3 = this.c.i.getValue();
            if (value3 != null) {
                z = value3.LIZJ;
            }
            CommentStatisticsPart2.LJI(new C1054620dRR(videoCommentPageParamLJJIIZ2, enterFrom2, commentRoot4, cid2, true, user, zIsHotPlayer, fromGroupId, feedLiveShareParams, comment3, str2, strYk1, str5, z));
            return;
        }
        if (!Intrinsics.areEqual(this.j, "2")) {
            return;
        }
        VideoCommentPageParam videoCommentPageParamLJJIIZ7 = LJJIIZ();
        if (videoCommentPageParamLJJIIZ7 != null) {
            enterFrom = videoCommentPageParamLJJIIZ7.getEnterFrom();
        } else {
            enterFrom = null;
        }
        CommentRoot<?> commentRoot5 = this.d;
        C1040310d4M value4 = this.c.i.getValue();
        if (value4 != null) {
            comment2 = value4.LIZ;
        } else {
            comment2 = null;
        }
        VideoCommentPageParam videoCommentPageParamLJJIIZ8 = LJJIIZ();
        C1040310d4M value5 = this.c.i.getValue();
        if (value5 != null) {
            str5 = value5.LIZIZ;
        }
        C1040310d4M value6 = this.c.i.getValue();
        if (value6 != null) {
            z = value6.LIZJ;
        }
        C1054590dRO.LJII(new C1054640dRT(enterFrom, commentRoot5, comment2, videoCommentPageParamLJJIIZ8, str5, z, null, null, 192));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListDiggListener(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.c = c1043750d9uLIZIZ;
        activity = fragment != 0 ? fragment : activity;
        this.f = activity;
        this.h = new C1049960dJv();
        this.j = GeckoXAdapter.INVALID_BUCKET_ID;
        EventBusWrapper.register(this);
        c1043750d9uLIZIZ.a.observe(activity, new C508550JqE(new ALambdaS908S0100000_24(this, 294)));
        c1043750d9uLIZIZ.b.observe(activity, new C508550JqE(new ALambdaS908S0100000_24(this, 295)));
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0d9f
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                CommentListDiggListener commentListDiggListener = this.a;
                CommentDiggPresenter commentDiggPresenter = commentListDiggListener.g;
                if (commentDiggPresenter != null) {
                    commentDiggPresenter.unbind();
                }
                commentListDiggListener.g = null;
                EventBusWrapper.unregister(commentListDiggListener);
                this.a.f.getLifecycle().removeObserver(this);
            }
        });
    }

    @Override // X.InterfaceC1050370dKa
    public final void p6(Exception exc, String str) throws JSONException {
        String str2;
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        int i;
        String cid;
        String str3;
        String strYk1;
        String enterFrom;
        boolean zIsHotPlayer;
        String fromGroupId;
        FeedLiveShareParams feedLiveShareParams;
        Comment comment;
        String str4;
        C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
        CommentRoot<?> commentRoot = this.d;
        String str5 = "";
        if (commentRoot == null || (str2 = commentRoot.LIZ) == null) {
            str2 = "";
        }
        C1046610dEW c1046610dEW = new C1046610dEW("CommentListDiggViewModel onDiggFailed", str2);
        c1046610dEW.LIZ.put("exceptionType", String.valueOf(C2178201A6l.LIZ(this.a, exc)));
        Map<String, String> map = c1046610dEW.LIZ;
        CommentRoot<?> commentRoot2 = this.d;
        if (commentRoot2 != null && (str4 = commentRoot2.LIZIZ) != null) {
            str5 = str4;
        }
        map.put("serviceId", str5);
        c1064290dh2.LIZ("commentlog_action_digg", c1046610dEW);
        String str6 = null;
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(this.a, exc), "like", UGCMonitor.EVENT_COMMENT, null);
        boolean z = false;
        if (C1044770dBY.LIZ) {
            C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
            LifecycleOwner lifecycleOwner = this.b;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.a;
            }
            c1041120d5f.getClass();
            InterfaceC1044810dBc interfaceC1044810dBcLIZ = C1041120d5f.LIZ(lifecycleOwner);
            if (interfaceC1044810dBcLIZ != null) {
                interfaceC1044810dBcLIZ.p6(exc, str);
            }
        } else {
            CommentViewDelegate commentViewDelegate = this.c.F;
            if (commentViewDelegate != null && (baseCommentAdapterLJJIIJ = (c1044760dBX = commentViewDelegate.k).LJJIIJ()) != null) {
                List<ICommentItem> list = ((CommentListModuleState) c1044760dBX.a.bl1()).LIZ;
                int size = list.size();
                int i2 = 0;
                while (true) {
                    i = R.string.__res_0x7f112497;
                    if (i2 >= size) {
                        break;
                    }
                    ICommentItem iCommentItem = list.get(i2);
                    if (iCommentItem instanceof InterfaceC1040120d43) {
                        InterfaceC1040120d43 interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItem;
                        Comment comment2 = interfaceC1040120d43.getComment();
                        if (comment2 != null) {
                            cid = comment2.getCid();
                        } else {
                            cid = null;
                        }
                        if (TextUtils.equals(str, cid)) {
                            Comment comment3 = interfaceC1040120d43.getComment();
                            if (comment3 != null && comment3.isUserDigged()) {
                                i = R.string.__res_0x7f11b4dc;
                            }
                            baseCommentAdapterLJJIIJ.notifyItemChanged(i2, CmtVhUiUpdateEvent.DIGG_FAILED);
                        }
                    }
                    i2++;
                }
                C819590Vyk.LJFF(c1044760dBX.f, exc, i);
            }
        }
        if (Intrinsics.areEqual(this.j, ProfileManager.VERSION)) {
            VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.a);
            if (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f) {
                str3 = "comment_tree";
            } else {
                str3 = null;
            }
            C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
            if (c1048340dHJLIZ != null) {
                strYk1 = c1048340dHJLIZ.Yk1();
            } else {
                strYk1 = null;
            }
            if (videoCommentPageParamLJJIIZ != null) {
                enterFrom = videoCommentPageParamLJJIIZ.getEnterFrom();
            } else {
                enterFrom = null;
            }
            CommentRoot<?> commentRoot3 = this.d;
            User user = this.i;
            if (videoCommentPageParamLJJIIZ != null) {
                zIsHotPlayer = videoCommentPageParamLJJIIZ.isHotPlayer();
                fromGroupId = videoCommentPageParamLJJIIZ.getFromGroupId();
                feedLiveShareParams = videoCommentPageParamLJJIIZ.getFeedLiveShareParams();
            } else {
                zIsHotPlayer = false;
                fromGroupId = null;
                feedLiveShareParams = null;
            }
            C1040310d4M value = this.c.i.getValue();
            if (value != null) {
                comment = value.LIZ;
            } else {
                comment = null;
            }
            C1040310d4M value2 = this.c.i.getValue();
            if (value2 != null) {
                str6 = value2.LIZIZ;
            }
            C1040310d4M value3 = this.c.i.getValue();
            if (value3 != null) {
                z = value3.LIZJ;
            }
            CommentStatisticsPart2.LJI(new C1054620dRR(videoCommentPageParamLJJIIZ, enterFrom, commentRoot3, null, false, user, zIsHotPlayer, fromGroupId, feedLiveShareParams, comment, str3, strYk1, str6, z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e5  */
    @Override // X.InterfaceC1038170d0u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.comment.model.Comment r11, int r12, X.C1040310d4M r13) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListDiggListener.LIZLLL(com.ss.android.ugc.aweme.comment.model.Comment, int, X.0d4M):void");
    }
}
