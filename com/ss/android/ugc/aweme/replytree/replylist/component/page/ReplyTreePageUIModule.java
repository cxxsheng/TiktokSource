package com.ss.android.ugc.aweme.replytree.replylist.component.page;

import X.C1042830d8Q;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1045850dDI;
import X.C1047180dFR;
import X.C1047430dFq;
import X.C1047770dGO;
import X.C1047810dGS;
import X.C1047850dGW;
import X.C1053000dOp;
import X.C1056400dUJ;
import X.C1063240dfL;
import X.InterfaceC1044810dBc;
import X.InterfaceC1045950dDS;
import X.InterfaceC1049520dJD;
import X.InterfaceC374110Ees;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replytree.CommentReplyTreeLayout;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.replytree.replylist.component.page.ReplyTreePageUIModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReplyTreePageUIModule extends UIModule<C1047850dGW, C1047770dGO> {
    public final C1047810dGS e;
    public ViewGroup f;
    public CommentReplyTreeLayout g;
    public ReplyTreeListFragment h;
    public CommentNestedLayout i;
    public View j;
    public View k;
    public C1045850dDI l;

    /* renamed from: m, reason: collision with root package name */
    public long f11964m;
    public CommentColorViewModel n;

    public final C1045850dDI LJJIIJ() {
        FragmentActivity fragmentActivity;
        if (this.l == null && (fragmentActivity = this.e.LIZIZ) != null) {
            this.l = C1042830d8Q.LIZIZ(fragmentActivity);
        }
        return this.l;
    }

    public final void LJJIIZI() {
        String str;
        Comment comment;
        CommentRoot<?> commentRoot;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyTreeFragment：slide right hide：aid = ");
        C1045850dDI c1045850dDI = this.l;
        String cid = null;
        if (c1045850dDI != null && (commentRoot = c1045850dDI.a) != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("first cid = ");
        C1045850dDI c1045850dDI2 = this.l;
        if (c1045850dDI2 != null && (comment = c1045850dDI2.j) != null) {
            cid = comment.getCid();
        }
        sb.append(cid);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        CommentReplyTreeLayout commentReplyTreeLayout = this.g;
        if (commentReplyTreeLayout != null) {
            commentReplyTreeLayout.LJ(true);
        }
        CommentNestedLayout commentNestedLayout = this.i;
        if (commentNestedLayout != null) {
            commentNestedLayout.LIZ(false);
        }
        CommentNestedLayout commentNestedLayout2 = this.i;
        if (commentNestedLayout2 != null) {
            commentNestedLayout2.LJIJJ(true);
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ReplyTreePageUIModule_hideLayout");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0dGR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CommentNestedLayout commentNestedLayout3 = this.a.i;
                if (commentNestedLayout3 != null) {
                    commentNestedLayout3.setAlpha(1.0f);
                }
            }
        }, 260L);
        LJJIIJZLJL("click_close");
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees s) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    public final void LJJIJ(boolean z) {
        String str;
        ReplyTreeListFragment replyTreeListFragment;
        ViewGroup.LayoutParams layoutParams;
        int iDp2px;
        Comment comment;
        CommentRoot<?> commentRoot;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyTreeFragment：slide left show：aid = ");
        C1045850dDI c1045850dDI = this.l;
        String cid = null;
        if (c1045850dDI != null && (commentRoot = c1045850dDI.a) != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("first cid = ");
        C1045850dDI c1045850dDI2 = this.l;
        if (c1045850dDI2 != null && (comment = c1045850dDI2.j) != null) {
            cid = comment.getCid();
        }
        sb.append(cid);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        CommentReplyTreeLayout commentReplyTreeLayout = this.g;
        if (commentReplyTreeLayout != null) {
            commentReplyTreeLayout.setX(commentReplyTreeLayout.l);
            commentReplyTreeLayout.setY(commentReplyTreeLayout.f11960m);
        }
        if (this.f11964m == 0) {
            this.f11964m = System.currentTimeMillis();
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            C1045850dDI c1045850dDILJJIIJ = LJJIIJ();
            if (c1045850dDILJJIIJ != null) {
                iDp2px = (int) c1045850dDILJJIIJ.f2847m;
            } else {
                iDp2px = UnitUtils.dp2px(500.0d);
            }
            layoutParams.height = iDp2px;
        }
        CommentReplyTreeLayout commentReplyTreeLayout2 = this.g;
        if (commentReplyTreeLayout2 != null) {
            commentReplyTreeLayout2.setVisibility(0);
        }
        CommentReplyTreeLayout commentReplyTreeLayout3 = this.g;
        if (commentReplyTreeLayout3 != null) {
            commentReplyTreeLayout3.LIZ(true);
        }
        final CommentNestedLayout commentNestedLayout = this.i;
        if (commentNestedLayout != null) {
            commentNestedLayout.LIZ(true);
            Handler handler = commentNestedLayout.getHandler();
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: X.0dGT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        commentNestedLayout.LJIJJ(false);
                    }
                }, 260L);
            }
        }
        if (z && (replyTreeListFragment = this.h) != null) {
            replyTreeListFragment.CV();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r6) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.replytree.replylist.component.page.ReplyTreePageUIModule.LJJII(android.view.View):void");
    }

    public final void LJJIIJZLJL(String closeType) {
        String str;
        String cid;
        CommentRoot<?> commentRoot;
        String enterFrom;
        String uid;
        String str2;
        CommentRoot<?> commentRoot2;
        User userLIZIZ;
        VideoCommentPageParam videoCommentPageParam;
        Comment comment;
        CommentViewDelegate commentViewDelegate;
        C1045850dDI c1045850dDI;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Comment comment2;
        CommentRoot<?> commentRoot3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyTreeFragment：hide finishing and reset data：aid = ");
        C1045850dDI c1045850dDI2 = this.l;
        if (c1045850dDI2 != null && (commentRoot3 = c1045850dDI2.a) != null) {
            str = commentRoot3.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("first cid = ");
        C1045850dDI c1045850dDI3 = this.l;
        if (c1045850dDI3 != null && (comment2 = c1045850dDI3.j) != null) {
            cid = comment2.getCid();
        } else {
            cid = null;
        }
        sb.append(cid);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ReplyTreePageUIModule_hideFinishing");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0dDk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1045160dCB abstractC1045160dCB;
                RecyclerView.Adapter adapter;
                BaseAdapter baseAdapter;
                ReplyTreeListFragment replyTreeListFragment = this.a.h;
                if (replyTreeListFragment != null) {
                    RecyclerView recyclerView = replyTreeListFragment.c;
                    if (recyclerView != null) {
                        adapter = recyclerView.getAdapter();
                    } else {
                        adapter = null;
                    }
                    if ((adapter instanceof BaseCommentAdapter) && (baseAdapter = (BaseAdapter) adapter) != null) {
                        baseAdapter.clearData();
                    }
                }
                C1045850dDI c1045850dDILJJIIJ = this.a.LJJIIJ();
                if (c1045850dDILJJIIJ != null) {
                    c1045850dDILJJIIJ.a = null;
                    c1045850dDILJJIIJ.Zk1(null);
                    c1045850dDILJJIIJ.c = null;
                    CommentListRecyclerViewModel commentListRecyclerViewModel = c1045850dDILJJIIJ.d;
                    if (commentListRecyclerViewModel != null && (abstractC1045160dCB = commentListRecyclerViewModel.h) != null) {
                        C1045760dD9 event = C1045760dD9.LIZIZ;
                        Intrinsics.checkNotNullParameter(event, "event");
                        abstractC1045160dCB.LIZJ(event);
                    }
                    c1045850dDILJJIIJ.f = false;
                    c1045850dDILJJIIJ.g = false;
                    c1045850dDILJJIIJ.l = false;
                    c1045850dDILJJIIJ.h = null;
                    c1045850dDILJJIIJ.i = null;
                    c1045850dDILJJIIJ.j = null;
                }
            }
        }, 600L);
        C1045850dDI c1045850dDI4 = this.l;
        if (c1045850dDI4 != null && (mutableLiveData2 = c1045850dDI4.q) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        C1045850dDI c1045850dDI5 = this.l;
        if (c1045850dDI5 != null && (mutableLiveData = c1045850dDI5.p) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        ReplyTreeListFragment replyTreeListFragment = this.h;
        if (replyTreeListFragment != null) {
            if (C1047430dFq.LIZ() && (c1045850dDI = replyTreeListFragment.l) != null) {
                comment = c1045850dDI.j;
            } else {
                comment = null;
            }
            replyTreeListFragment.ah0(comment);
            if (C1044770dBY.LIZ) {
                InterfaceC1044810dBc interfaceC1044810dBcXV = replyTreeListFragment.xV();
                if (interfaceC1044810dBcXV != null) {
                    interfaceC1044810dBcXV.Nk0(false);
                }
            } else {
                C1047180dFR c1047180dFR = replyTreeListFragment.o;
                if (c1047180dFR != null && (commentViewDelegate = c1047180dFR.LJIIIZ) != null) {
                    commentViewDelegate.LJIIIIZZ(false);
                }
            }
            C1045850dDI c1045850dDIZV = replyTreeListFragment.zV();
            if (c1045850dDIZV != null) {
                c1045850dDIZV.f = false;
            }
            InterfaceC1049520dJD interfaceC1049520dJD = replyTreeListFragment.vV().G;
            if (interfaceC1049520dJD != null) {
                interfaceC1049520dJD.wd();
            }
            FragmentActivity activity = replyTreeListFragment.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1063240dfL.LIZ(activity).s.setValue(Boolean.FALSE);
        }
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f11964m;
        C1045850dDI c1045850dDILJJIIJ = LJJIIJ();
        if (c1045850dDILJJIIJ != null) {
            commentRoot = c1045850dDILJJIIJ.a;
        } else {
            commentRoot = null;
        }
        C1045850dDI c1045850dDILJJIIJ2 = LJJIIJ();
        if (c1045850dDILJJIIJ2 != null && (videoCommentPageParam = c1045850dDILJJIIJ2.b) != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1045850dDI c1045850dDILJJIIJ3 = LJJIIJ();
        if (c1045850dDILJJIIJ3 != null && (commentRoot2 = c1045850dDILJJIIJ3.a) != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("close_method", closeType);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        eventMapBuilderNewBuilder.appendParam("panel_type", "comment_tree");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_sub_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "sendCloseReplyTreeEvent", "(Ljava/lang/String;JLcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        this.f11964m = 0L;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        FragmentActivity fragmentActivityRequireActivity = this.e.LIZ.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        commentServiceLLLL.LLJJIJIL(fragmentActivityRequireActivity, new AudioCommentPlayStateModel(1, null, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplyTreePageUIModule(C1047770dGO viewModel, C1047810dGS pageContext) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.e = pageContext;
        C1056400dUJ.LIZLLL(InterfaceC1045950dDS.class, new InterfaceC1045950dDS() { // from class: X.0dGK
            @Override // X.InterfaceC1045950dDS
            public final void hide() {
                this.a.LJJIIZI();
            }

            @Override // X.InterfaceC1045950dDS
            public final void show() {
                this.a.LJJIJ(true);
            }

            @Override // X.InterfaceC1045950dDS
            public final void Ls(boolean z) {
                String str;
                Comment comment;
                CommentRoot<?> commentRoot;
                final ReplyTreePageUIModule replyTreePageUIModule = this.a;
                replyTreePageUIModule.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReplyTreeFragment：other downward hide：aid = ");
                C1045850dDI c1045850dDI = replyTreePageUIModule.l;
                String cid = null;
                if (c1045850dDI != null && (commentRoot = c1045850dDI.a) != null) {
                    str = commentRoot.LIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append("first cid = ");
                C1045850dDI c1045850dDI2 = replyTreePageUIModule.l;
                if (c1045850dDI2 != null && (comment = c1045850dDI2.j) != null) {
                    cid = comment.getCid();
                }
                sb.append(cid);
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                if (z) {
                    CommentReplyTreeLayout commentReplyTreeLayout = replyTreePageUIModule.g;
                    if (commentReplyTreeLayout != null) {
                        commentReplyTreeLayout.LIZLLL(true);
                    }
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "ReplyTreePageUIModule_downwardHideByOther");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0dGQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CommentNestedLayout commentNestedLayout = replyTreePageUIModule.i;
                            if (commentNestedLayout != null) {
                                commentNestedLayout.setAlpha(1.0f);
                                commentNestedLayout.setX(commentNestedLayout.f9027t);
                            }
                        }
                    }, 200L);
                } else {
                    CommentReplyTreeLayout commentReplyTreeLayout2 = replyTreePageUIModule.g;
                    if (commentReplyTreeLayout2 != null) {
                        commentReplyTreeLayout2.setVisibility(8);
                    }
                    CommentNestedLayout commentNestedLayout = replyTreePageUIModule.i;
                    if (commentNestedLayout != null) {
                        commentNestedLayout.setAlpha(1.0f);
                        commentNestedLayout.setX(commentNestedLayout.f9027t);
                    }
                    CommentReplyTreeLayout commentReplyTreeLayout3 = replyTreePageUIModule.g;
                    if (commentReplyTreeLayout3 != null) {
                        commentReplyTreeLayout3.setVisibility(0);
                    }
                }
                replyTreePageUIModule.LJJIIJZLJL("click_outside");
            }
        }, pageContext.LIZ);
    }
}
