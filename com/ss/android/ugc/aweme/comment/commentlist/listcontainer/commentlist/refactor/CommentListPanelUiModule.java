package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor;

import X.AbstractC1049810dJg;
import X.AbstractC1054570dRM;
import X.C03B7;
import X.C1037380czd;
import X.C1037980d0b;
import X.C1038650d1g;
import X.C1041120d5f;
import X.C1041130d5g;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044560dBD;
import X.C1046610dEW;
import X.C1047160dFP;
import X.C1047490dFw;
import X.C1047510dFy;
import X.C1054560dRL;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1064340dh7;
import X.C1064360dh9;
import X.C1289590jYQ;
import X.C1318760kJT;
import X.C19353610gt;
import X.C928630aAE;
import X.InterfaceC1039160d2V;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044810dBc;
import X.InterfaceC1044830dBe;
import X.InterfaceC1046730dEi;
import X.InterfaceC1047570dG4;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public abstract class CommentListPanelUiModule<VM extends StateViewModel<C1037380czd>> extends C1038650d1g<C1037380czd, VM> implements InterfaceC1039160d2V, InterfaceC1047570dG4 {
    public final FragmentActivity e;
    public final Fragment f;
    public CommentRoot<?> g;
    public final Lazy h;
    public RecyclerView i;
    public InterfaceC1046730dEi j;

    public void LJJIJIIJIL() {
        EventBusWrapper.unregister(this);
    }

    public RecyclerView getRecyclerView() {
        return this.i;
    }

    private final VideoCommentPageParam LJJIIJZLJL() {
        return LJJIIJ().b.getValue();
    }

    public final C1043750d9u LJJIIJ() {
        Fragment fragment = this.f;
        if (fragment != null) {
            return C1037980d0b.LIZ(fragment);
        }
        return C1037980d0b.LIZIZ(this.e);
    }

    public final InterfaceC1043310d9C LJJIIZI() {
        C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
        LifecycleOwner lifecycleOwner = this.f;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.e;
        }
        c1043210d92.getClass();
        return C1043210d92.LIZ(lifecycleOwner);
    }

    public final InterfaceC1044830dBe LJJIJ() {
        C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
        LifecycleOwner lifecycleOwner = this.f;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.e;
        }
        c1041130d5g.getClass();
        return C1041130d5g.LIZ(lifecycleOwner);
    }

    public final InterfaceC1044810dBc LJJIJIIJI() {
        C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
        LifecycleOwner lifecycleOwner = this.f;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.e;
        }
        c1041120d5f.getClass();
        return C1041120d5f.LIZ(lifecycleOwner);
    }

    @Override // X.InterfaceC1047570dG4
    public final void Vi() {
        Uc0(true);
        int i = C1289590jYQ.LIZIZ;
        FpsMonitorFactory.LIZ("transition_comment").LJII(1000L);
    }

    @Subscribe
    public final void onCommentSelfPublishEvent(C1047510dFy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public final void A1(CommentRoot<?> commentRoot) {
        this.g = commentRoot;
        LJJIIJ().a.setValue(commentRoot);
    }

    @Override // X.InterfaceC1047570dG4
    public final void Uc0(boolean z) {
        InterfaceC1044830dBe interfaceC1044830dBeLJJIJ;
        InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1044810dBcLJJIJIIJI != null) {
            interfaceC1044810dBcLJJIJIIJI.Nk0(z);
        }
        if (!z && (interfaceC1044830dBeLJJIJ = LJJIJ()) != null) {
            interfaceC1044830dBeLJJIJ.Vd0();
        }
    }

    private final void LJJIJL(Comment comment) {
        final int position;
        if (comment != null && (comment.getCommentType() == 225 || C1047160dFP.LJI(comment))) {
            InterfaceC1043310d9C interfaceC1043310d9CLJJIIZI = LJJIIZI();
            if (interfaceC1043310d9CLJJIIZI != null) {
                position = interfaceC1043310d9CLJJIIZI.fR(comment.getFakeId());
            } else {
                return;
            }
        } else {
            position = C1047160dFP.LIZ.getPosition(comment);
        }
        if (position >= 0) {
            TimonTransmit.android_app_Activity_runOnUiThread(this.e, new Runnable(this) { // from class: X.0dFk
                public CallbackRunnable _d_p;
                public final /* synthetic */ CommentListPanelUiModule<VM> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView = this.a.i;
                    RecyclerView.Adapter adapter = null;
                    if (recyclerView != null) {
                        adapter = recyclerView.getAdapter();
                    }
                    if ((adapter instanceof BaseCommentAdapter) && adapter != null) {
                        adapter.notifyItemChanged(position, CmtVhUiUpdateEvent.POST_STATUS);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1047570dG4
    public final void Af(Map<String, ? extends Comment> map) {
        if (map == null) {
            return;
        }
        Iterator it = ((HashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            dH((Comment) ((Map.Entry) it.next()).getValue());
        }
    }

    @Subscribe
    public final void onProfileFollowEvent(C928630aAE c928630aAE) {
        String authorUid;
        InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI;
        if (c928630aAE != null) {
            Object obj = c928630aAE.LIZIZ;
            if (obj instanceof User) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                User user = (User) obj;
                String uid = user.getUid();
                VideoCommentPageParam videoCommentPageParamLJJIIJZLJL = LJJIIJZLJL();
                if (videoCommentPageParamLJJIIJZLJL != null) {
                    authorUid = videoCommentPageParamLJJIIJZLJL.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (TextUtils.equals(uid, authorUid) && (interfaceC1044810dBcLJJIJIIJI = LJJIJIIJI()) != null) {
                    interfaceC1044810dBcLJJIJIIJI.mU(user);
                }
            }
        }
    }

    @Override // X.InterfaceC1047570dG4
    public final void dH(Comment comment) {
        InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI;
        if (comment == null) {
            return;
        }
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if (!c1047160dFP.isRetrying(comment)) {
            C1047160dFP.LJII(comment);
        }
        AbstractC1049810dJg abstractC1049810dJgLIZLLL = C1047160dFP.LIZLLL(comment);
        if (abstractC1049810dJgLIZLLL instanceof C1047490dFw) {
            abstractC1049810dJgLIZLLL.getClass();
        }
        boolean z = !c1047160dFP.isDuringPosting(comment);
        if (z && (!comment.getContainsFakeVideo()) && (interfaceC1044810dBcLJJIJIIJI = LJJIJIIJI()) != null) {
            interfaceC1044810dBcLJJIJIIJI.eB(comment);
        }
        if (!c1047160dFP.isRetrying(comment)) {
            c1047160dFP.setPosting(comment);
        }
        if (!z) {
            LJJIJL(comment);
        }
    }

    @Override // X.InterfaceC1047570dG4
    public final void LLJJLIIIJLLLLLLLZ(int i, String str) {
        List<CommentImageStruct> imageList;
        Comment fakeComment = C1047160dFP.LIZ.getFakeComment(str);
        if (fakeComment != null && (imageList = fakeComment.getImageList()) != null && imageList.size() != 0) {
            Iterator<T> it = imageList.iterator();
            while (it.hasNext()) {
                ((CommentImageStruct) it.next()).setUploadProgress(i);
            }
            InterfaceC1043310d9C interfaceC1043310d9CLJJIIZI = LJJIIZI();
            if (interfaceC1043310d9CLJJIIZI != null) {
                interfaceC1043310d9CLJJIIZI.v6(new C1044560dBD(fakeComment));
            }
        }
    }

    public final void LJJIJIL(final VideoCommentPageParam videoCommentPageParam, boolean z) {
        String groupId;
        if (videoCommentPageParam == null) {
            return;
        }
        VideoCommentPageParam videoCommentPageParamLJJIIJZLJL = LJJIIJZLJL();
        String str = "";
        if (videoCommentPageParamLJJIIJZLJL == null || (groupId = videoCommentPageParamLJJIIJZLJL.getGroupId()) == null) {
            groupId = "";
        }
        C1046610dEW c1046610dEW = new C1046610dEW(" start show comment list panel on pageparam ", groupId);
        c1046610dEW.LIZ.put("isResetFragment", String.valueOf(z));
        Map<String, String> map = c1046610dEW.LIZ;
        String enterFrom = videoCommentPageParam.getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        map.put("enter_from", str);
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_panel_show_list"), c1046610dEW);
        C1054560dRL.LIZ(videoCommentPageParam, new AbstractC1054570dRM(this) { // from class: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule$addTrackNode$1
            public final /* synthetic */ CommentListPanelUiModule<StateViewModel<C1037380czd>> a;

            {
                this.a = this;
            }

            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS298S0300000_24(params, (C03B7) this.a, (CommentListPanelUiModule<StateViewModel<C1037380czd>>) videoCommentPageParam, (VideoCommentPageParam) 9));
                c1060860dbVLIZ.LIZIZ = eventName;
                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.CLOSE_COMMENT);
            }
        });
        LJJIIJ().b.setValue(videoCommentPageParam);
        if (z) {
            C19353610gt.LIZJ("comment_list").LIZLLL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommentListPanelUiModule(FragmentActivity activity, Fragment fragment, VM viewModel) {
        C1318760kJT c1318760kJTYk1;
        super(viewModel);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = activity;
        this.f = fragment;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 293));
        EventBusWrapper.register(this);
        if (fragment != 0) {
            c1318760kJTYk1 = C1318760kJT.Yk1(ViewModelProviders.of(fragment), fragment);
        } else {
            c1318760kJTYk1 = C1318760kJT.Yk1(ViewModelProviders.of(activity), activity);
            Intrinsics.checkNotNullExpressionValue(c1318760kJTYk1, "let(...)");
        }
        LJJIIJ().D = c1318760kJTYk1;
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0dFm
            public final /* synthetic */ CommentListPanelUiModule<VM> a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LJJIJIIJIL();
            }

            {
                this.a = this;
            }
        });
        StateViewModel.jl1(InterfaceC1047570dG4.class, this, fragment != 0 ? fragment : activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d0  */
    @Override // X.InterfaceC1047570dG4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void eu0(java.lang.Exception r10, int r11, com.ss.android.ugc.aweme.comment.model.Comment r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule.eu0(java.lang.Exception, int, com.ss.android.ugc.aweme.comment.model.Comment, boolean):void");
    }
}
