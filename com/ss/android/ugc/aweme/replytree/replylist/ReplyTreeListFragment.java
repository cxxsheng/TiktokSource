package com.ss.android.ugc.aweme.replytree.replylist;

import X.AbstractC1045160dCB;
import X.AbstractC1047660dGD;
import X.AbstractC1053660dPt;
import X.C05O9;
import X.C0G0D;
import X.C1038580d1Z;
import X.C1038930d28;
import X.C1041100d5d;
import X.C1041120d5f;
import X.C1042830d8Q;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044210dAe;
import X.C1044760dBX;
import X.C1044770dBY;
import X.C1045760dD9;
import X.C1045850dDI;
import X.C1047180dFR;
import X.C1047380dFl;
import X.C1047430dFq;
import X.C1047620dG9;
import X.C1047680dGF;
import X.C1047690dGG;
import X.C1047700dGH;
import X.C1047940dGf;
import X.C1047950dGg;
import X.C1051100dLl;
import X.C1053310dPK;
import X.C1054590dRO;
import X.C1054610dRQ;
import X.C1055180dSL;
import X.C1056400dUJ;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1075230dyg;
import X.C1289590jYQ;
import X.C21629419e5;
import X.C840703Ac;
import X.InterfaceC1043190d90;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044810dBc;
import X.InterfaceC1047300dFd;
import X.InterfaceC1047570dG4;
import X.InterfaceC1047640dGB;
import X.InterfaceC1048240dH9;
import X.InterfaceC1049260dIn;
import X.InterfaceC1049520dJD;
import X.InterfaceC1051350dMA;
import X.InterfaceC1056080dTn;
import X.InterfaceC1057810dWa;
import X.InterfaceC1068180dnJ;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyTreeDurationSetting;
import com.ss.android.ugc.aweme.comment.experiment.CommentUpdatePageParamSettings;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class ReplyTreeListFragment extends AbsFragment implements InterfaceC1056080dTn, InterfaceC1057810dWa, InterfaceC1048240dH9 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11962t = 0;
    public RecyclerView c;
    public View d;
    public ViewGroup e;
    public DmtTextView f;
    public CommentColorViewModel g;
    public View h;
    public ImageView j;
    public C1047680dGF k;
    public C1045850dDI l;

    /* renamed from: m, reason: collision with root package name */
    public long f11963m;
    public ConstraintLayout n;
    public C1047180dFR o;
    public Integer q;
    public C1055180dSL s;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 682));
    public final C1047620dG9 r = new InterfaceC1043190d90() { // from class: X.0dG9
        @Override // X.InterfaceC1043190d90
        public final int getContainerHeight() {
            RecyclerView recyclerView = this.a.c;
            if (recyclerView != null) {
                return recyclerView.getHeight();
            }
            return 0;
        }
    };

    @Override // X.InterfaceC1056080dTn
    public final void QM() {
    }

    @Override // X.InterfaceC1056080dTn
    public final void QP(InterfaceC2238708j8<C21629419e5> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1056080dTn
    public final void S5(ViewGroup viewGroup) {
    }

    @Override // X.InterfaceC1056080dTn
    public final ICommentInputManager V9() {
        return null;
    }

    @Override // X.InterfaceC1048240dH9
    public final LifecycleOwner getPageLifecycleOwner() {
        return this;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/replytree/replylist/ReplyTreeListFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReplyTreeListFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        return "";
    }

    @Override // X.InterfaceC1056080dTn
    public final boolean ji() {
        return false;
    }

    @Override // X.InterfaceC1056080dTn
    public final InterfaceC1068180dnJ mS() {
        return null;
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC1056080dTn
    public final void p4(ViewGroup viewGroup) {
    }

    @Override // X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return this.c;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1063530dfo.LIZLLL("comment_reply_tree");
        EventBusWrapper.unregister(this);
    }

    public final C1043750d9u vV() {
        return (C1043750d9u) this.p.getValue();
    }

    public final InterfaceC1044810dBc xV() {
        InterfaceC1044810dBc.J2.getClass();
        return C1041120d5f.LIZ(this);
    }

    @Override // X.InterfaceC1056080dTn
    public final boolean isShowing() {
        C1045850dDI c1045850dDIZV;
        if (!isVisible() || (c1045850dDIZV = zV()) == null || !c1045850dDIZV.f) {
            return false;
        }
        return true;
    }

    public final InterfaceC1047570dG4 wV() {
        InterfaceC1047570dG4.E2.getClass();
        InterfaceC1047570dG4 interfaceC1047570dG4 = (InterfaceC1047570dG4) C1056400dUJ.LIZ(InterfaceC1047570dG4.class, this);
        C1041100d5d.LIZ(this, interfaceC1047570dG4, "CommentListPanelUiAbility");
        return interfaceC1047570dG4;
    }

    public final C1045850dDI zV() {
        if (this.l == null && getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.l = C1042830d8Q.LIZIZ(activity);
        }
        return this.l;
    }

    public final boolean AV() {
        String eventType;
        VideoCommentPageParam videoCommentPageParam;
        if (C1038580d1Z.LIZ()) {
            C1045850dDI c1045850dDIZV = zV();
            if (c1045850dDIZV != null && (videoCommentPageParam = c1045850dDIZV.b) != null) {
                eventType = videoCommentPageParam.getEventType();
            } else {
                eventType = null;
            }
            if (TextUtils.equals(eventType, "comment_board")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
            audioCommentPlayStateModel.LJIIJJI();
            audioCommentPlayStateModel.LJIIJ();
            audioCommentPlayStateModel.LJIIIZ("jump_other_page");
            commentServiceLLLL.LLJJIJIL(activity, audioCommentPlayStateModel);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (isShowing()) {
            if (C1044770dBY.LIZ) {
                InterfaceC1047570dG4 interfaceC1047570dG4WV = wV();
                if (interfaceC1047570dG4WV != null) {
                    interfaceC1047570dG4WV.Uc0(false);
                }
            } else {
                C1047180dFR c1047180dFR = this.o;
                if (c1047180dFR != null) {
                    c1047180dFR.LJI(false);
                }
            }
            C1047680dGF c1047680dGF = this.k;
            if (c1047680dGF != null) {
                Iterator it = ((ArrayList) c1047680dGF.d).iterator();
                while (it.hasNext()) {
                    ((AbstractC1047660dGD) it.next()).LIZIZ();
                }
            }
        }
    }

    public final void BV() {
        InterfaceC1047300dFd interfaceC1047300dFd;
        long jLongValue;
        VideoCommentPageParam videoCommentPageParam;
        MutableLiveData<Long> mutableLiveData;
        Long value;
        VideoCommentPageParam videoCommentPageParam2;
        C1045850dDI c1045850dDIZV = zV();
        if ((c1045850dDIZV != null && (videoCommentPageParam2 = c1045850dDIZV.b) != null && videoCommentPageParam2.isForceHideKeyboard()) || (interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, this)) == null) {
            return;
        }
        C1045850dDI c1045850dDIZV2 = zV();
        if (c1045850dDIZV2 != null && (mutableLiveData = c1045850dDIZV2.n) != null && (value = mutableLiveData.getValue()) != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        C1045850dDI c1045850dDI = this.l;
        if (c1045850dDI != null) {
            videoCommentPageParam = c1045850dDI.b;
        } else {
            videoCommentPageParam = null;
        }
        interfaceC1047300dFd.Vw(jLongValue, videoCommentPageParam);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1063530dfo.LJ(activity, new C1063660dg1("comment_reply_tree", "jump_other_page"));
        }
        if (isShowing()) {
            if (C1044770dBY.LIZ) {
                InterfaceC1047570dG4 interfaceC1047570dG4WV = wV();
                if (interfaceC1047570dG4WV != null) {
                    interfaceC1047570dG4WV.Vi();
                }
            } else {
                C1047180dFR c1047180dFR = this.o;
                if (c1047180dFR != null) {
                    c1047180dFR.LJI(true);
                    int i = C1289590jYQ.LIZIZ;
                    FpsMonitorFactory.LIZ("transition_comment").LJII(1000L);
                }
            }
            C1047680dGF c1047680dGF = this.k;
            if (c1047680dGF != null) {
                Iterator it = ((ArrayList) c1047680dGF.d).iterator();
                while (it.hasNext()) {
                    ((AbstractC1047660dGD) it.next()).LIZJ();
                }
            }
        }
    }

    public final void uV() {
        VideoCommentPageParam videoCommentPageParam;
        InterfaceC1049520dJD interfaceC1049520dJD;
        String enterMethod;
        InterfaceC1051350dMA commentTrackNode;
        VideoCommentPageParam videoCommentPageParam2;
        VideoCommentPageParam videoCommentPageParam3;
        C1045850dDI c1045850dDIZV = zV();
        if (c1045850dDIZV != null && (videoCommentPageParam = c1045850dDIZV.b) != null && videoCommentPageParam.isForceOpenReply() && (interfaceC1049520dJD = vV().G) != null) {
            C1045850dDI c1045850dDIZV2 = zV();
            if (c1045850dDIZV2 == null || (videoCommentPageParam3 = c1045850dDIZV2.b) == null || (enterMethod = videoCommentPageParam3.getEnterMethod()) == null) {
                enterMethod = "";
            }
            C1053310dPK c1053310dPK = new C1053310dPK();
            C1045850dDI c1045850dDIZV3 = zV();
            if (c1045850dDIZV3 != null && (videoCommentPageParam2 = c1045850dDIZV3.b) != null) {
                commentTrackNode = videoCommentPageParam2.getCommentTrackNode();
            } else {
                commentTrackNode = null;
            }
            c1053310dPK.LJIILIIL = commentTrackNode;
            interfaceC1049520dJD.LJII(enterMethod, new CommentMobParameters(c1053310dPK), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment.CV():void");
    }

    @Override // X.InterfaceC1056080dTn
    public final void Nm(InterfaceC1049260dIn interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.InterfaceC1056080dTn
    public final void aP(C1075230dyg observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        MutableLiveData<Long> mutableLiveData;
        super.onActivityCreated(bundle);
        C1045850dDI c1045850dDIZV = zV();
        if (c1045850dDIZV != null && (mutableLiveData = c1045850dDIZV.n) != null) {
            mutableLiveData.observe(this, new C05O9(new ALambdaS908S0100000_24(this, 586)));
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1063530dfo.LJ(activity, new C1063660dg1("comment_reply_tree", "jump_other_page"));
        }
    }

    @Override // X.InterfaceC1056080dTn
    public final void WU(CommentResponse commentResponse) {
        String str;
        Comment comment;
        CommentRoot<?> commentRoot;
        if (C1044770dBY.LIZ) {
            InterfaceC1044810dBc interfaceC1044810dBcXV = xV();
            if (interfaceC1044810dBcXV != null) {
                interfaceC1044810dBcXV.xf(commentResponse);
            }
        } else {
            C1047180dFR c1047180dFR = this.o;
            if (c1047180dFR != null) {
                c1047180dFR.LJFF(commentResponse);
            }
        }
        Object[] objArr = new Object[2];
        C1045850dDI c1045850dDI = this.l;
        Comment commentM814clone = null;
        if (c1045850dDI != null && (commentRoot = c1045850dDI.a) != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        objArr[0] = str;
        if (commentResponse != null && (comment = commentResponse.comment) != null) {
            commentM814clone = comment.m814clone();
        }
        objArr[1] = commentM814clone;
        EventBusWrapper.post(new C1051100dLl(3, objArr));
    }

    public final void ah0(Comment comment) {
        vV().K = comment;
        if (getActivity() != null) {
            if (this.s == null && getActivity() != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                this.s = C1047380dFl.LIZ(activity);
            }
            C1055180dSL c1055180dSL = this.s;
            if (c1055180dSL != null) {
                c1055180dSL.c = comment;
            }
        }
    }

    @Subscribe
    public final void onCommentFeedCommentCountChange(C1047700dGH event) {
        String enterFrom;
        VideoCommentPageParam videoCommentPageParam;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1038580d1Z.LIZ()) {
            C1045850dDI c1045850dDIZV = zV();
            if (c1045850dDIZV != null && (videoCommentPageParam = c1045850dDIZV.b) != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (TextUtils.equals(enterFrom, "comment_board")) {
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1057810dWa
    public final void onCommentRootChange(CommentRoot<?> commentRoot) {
        C1047180dFR c1047180dFR;
        if (!C1044770dBY.LIZ && (c1047180dFR = this.o) != null) {
            c1047180dFR.LJIIIZ(commentRoot);
        }
        C1047680dGF c1047680dGF = this.k;
        if (c1047680dGF != null) {
            ((AbstractC1053660dPt) c1047680dGF.getMCmtContext()).d = commentRoot;
            C1038930d28 c1038930d28 = c1047680dGF.c;
            if (c1038930d28 != null) {
                c1038930d28.LJFF(new C1047940dGf(commentRoot));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        CommentRoot<?> commentRoot;
        VideoCommentPageParam videoCommentPageParam;
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX;
        C1038930d28 c1038930d28;
        super.onCreate(bundle);
        C1056400dUJ.LIZLLL(InterfaceC1043190d90.class, this.r, this);
        C1047680dGF c1047680dGF = new C1047680dGF(this, this);
        C1045850dDI c1045850dDIZV = zV();
        VideoCommentPageParam videoCommentPageParam2 = null;
        if (c1045850dDIZV != null) {
            commentRoot = c1045850dDIZV.a;
        } else {
            commentRoot = null;
        }
        ((AbstractC1053660dPt) c1047680dGF.getMCmtContext()).d = commentRoot;
        C1038930d28 c1038930d282 = c1047680dGF.c;
        if (c1038930d282 != null) {
            c1038930d282.LJFF(new C1047940dGf(commentRoot));
        }
        C1045850dDI c1045850dDIZV2 = zV();
        if (c1045850dDIZV2 != null) {
            videoCommentPageParam = c1045850dDIZV2.b;
        } else {
            videoCommentPageParam = null;
        }
        ((C1047690dGG) c1047680dGF.getMCmtContext()).LIZIZ(videoCommentPageParam);
        if (videoCommentPageParam != null && (c1038930d28 = c1047680dGF.c) != null) {
            c1038930d28.LJFF(new C1047950dGg(videoCommentPageParam, true));
        }
        this.k = c1047680dGF;
        if (!C1044770dBY.LIZ && (commentViewDelegate = vV().F) != null && (c1044760dBX = commentViewDelegate.k) != null) {
            C1045850dDI c1045850dDI = this.l;
            if (c1045850dDI != null) {
                videoCommentPageParam2 = c1045850dDI.b;
            }
            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
            if (baseCommentAdapterLJJIIJ != null) {
                baseCommentAdapterLJJIIJ.a(videoCommentPageParam2);
            }
        }
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    @Override // X.InterfaceC1056080dTn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sk(com.ss.android.ugc.aweme.comment.model.Comment r6) {
        /*
            r5 = this;
            java.lang.String r0 = "comment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0d9u r0 = r5.vV()
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.M
            r4 = 306(0x132, float:4.29E-43)
            r3 = 0
            if (r0 == 0) goto L9b
            int r0 = r0.getCommentType()
            if (r0 != r4) goto L9b
            r0 = 1
        L17:
            r1 = 305(0x131, float:4.27E-43)
            r2 = 0
            if (r0 != 0) goto L2a
            X.0d9u r0 = r5.vV()
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.M
            if (r0 == 0) goto L98
            int r0 = r0.getCommentType()
            if (r0 != r1) goto L98
        L2a:
            boolean r0 = X.C1045880dDL.LIZ()
            if (r0 != 0) goto L46
            X.0dDI r0 = r5.zV()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.b
            if (r0 == 0) goto L96
            java.lang.String r1 = r0.getEnterFrom()
        L3e:
            java.lang.String r0 = "comment_board"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L98
        L46:
            r6.setCommentType(r4)
            X.0d9u r0 = r5.vV()
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.M
            if (r0 == 0) goto L60
            X.0d9u r0 = r5.vV()
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.M
            if (r0 == 0) goto L5d
            int r3 = r0.getCommentType()
        L5d:
            r6.setReplyCommentType(r3)
        L60:
            boolean r0 = X.C1044770dBY.LIZ
            X.0dBc r1 = r5.xV()
            X.0dFR r0 = r5.o
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate r0 = r0.LJIIIZ
        L6c:
            X.C1044770dBY.LJIIIZ(r1, r0, r6)
            boolean r0 = X.C1044620dBJ.LJJJJJL(r6)
            if (r0 == 0) goto L93
            X.0dDI r0 = r5.l
            if (r0 == 0) goto L93
            androidx.lifecycle.MutableLiveData<java.lang.Long> r4 = r0.n
            if (r4 == 0) goto L93
            java.lang.Object r0 = r4.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L90
            long r2 = r0.longValue()
            r0 = 1
            long r2 = r2 + r0
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L90:
            r4.setValue(r2)
        L93:
            return
        L94:
            r0 = r2
            goto L6c
        L96:
            r1 = r2
            goto L3e
        L98:
            r4 = 305(0x131, float:4.27E-43)
            goto L46
        L9b:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment.sk(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    @Override // X.InterfaceC1056080dTn
    public final void Et(Comment comment, String method) {
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        CommentAdapterMobs commentAdapterMobsLLLLZLLLI;
        Intrinsics.checkNotNullParameter(method, "method");
        if (C1044770dBY.LIZ) {
            InterfaceC1044810dBc interfaceC1044810dBcXV = xV();
            if (interfaceC1044810dBcXV != null) {
                interfaceC1044810dBcXV.tf(comment, method);
                return;
            }
            return;
        }
        C1047180dFR c1047180dFR = this.o;
        if (c1047180dFR == null || (commentViewDelegate = c1047180dFR.LJIIIZ) == null || (c1044760dBX = commentViewDelegate.k) == null || (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) == null || (commentAdapterMobsLLLLZLLLI = baseCommentAdapterLJJIIJ.LLLLZLLLI()) == null) {
            return;
        }
        commentAdapterMobsLLLLZLLLI.LJIIIIZZ(comment, method, true);
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        CommentRoot<?> commentRoot;
        VideoCommentPageParam videoCommentPageParam;
        Integer numValueOf;
        CommentViewDelegate commentViewDelegate;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1045850dDI c1045850dDIZV = zV();
        if (c1045850dDIZV != null) {
            c1045850dDIZV.f = false;
        }
        if (AV()) {
            if (C1044770dBY.LIZ) {
                InterfaceC1044810dBc interfaceC1044810dBcXV = xV();
                if (interfaceC1044810dBcXV != null) {
                    interfaceC1044810dBcXV.Nk0(false);
                }
            } else {
                C1047180dFR c1047180dFR = this.o;
                if (c1047180dFR != null && (commentViewDelegate = c1047180dFR.LJIIIZ) != null) {
                    commentViewDelegate.LJIIIIZZ(false);
                }
            }
        }
        if (this.f11963m > 0) {
            C1045850dDI c1045850dDI = this.l;
            Integer numValueOf2 = null;
            if (c1045850dDI != null) {
                commentRoot = c1045850dDI.a;
                videoCommentPageParam = c1045850dDI.b;
            } else {
                commentRoot = null;
                videoCommentPageParam = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f11963m;
            C1044210dAe c1044210dAeLIZ = C840703Ac.LIZ(this);
            if (c1044210dAeLIZ != null) {
                numValueOf = Integer.valueOf(c1044210dAeLIZ.Yk1());
            } else {
                numValueOf = null;
            }
            int iLJI = C0G0D.LJI(numValueOf);
            C1044210dAe c1044210dAeLIZ2 = C840703Ac.LIZ(this);
            if (c1044210dAeLIZ2 != null) {
                numValueOf2 = Integer.valueOf(c1044210dAeLIZ2.Zk1());
            }
            int iLJI2 = C0G0D.LJI(numValueOf2);
            if (commentRoot != null && videoCommentPageParam != null) {
                String enterFrom = videoCommentPageParam.getEnterFrom();
                String str = "";
                if (enterFrom == null) {
                    enterFrom = "";
                }
                boolean zIsHotPlayer = videoCommentPageParam.isHotPlayer();
                int iIsLandscapeStatus = videoCommentPageParam.isLandscapeStatus();
                boolean zIsFirstVideoInLandscape = videoCommentPageParam.isFirstVideoInLandscape();
                int size = videoCommentPageParam.getConsumeIndexs().size();
                String closeCommentLandingPage = videoCommentPageParam.getCloseCommentLandingPage();
                boolean zIsCommentListFullScreen = videoCommentPageParam.isCommentListFullScreen();
                String enterMethod = videoCommentPageParam.getEnterMethod();
                if (enterMethod != null) {
                    str = enterMethod;
                }
                C1054590dRO.LJIIIZ(new C1054610dRQ(enterFrom, commentRoot, jCurrentTimeMillis, "", zIsHotPlayer, iIsLandscapeStatus, zIsFirstVideoInLandscape, size, iLJI, iLJI2, closeCommentLandingPage, zIsCommentListFullScreen, str, videoCommentPageParam.getMobExtra(), videoCommentPageParam.getCommentTrackNode(), null, null));
            }
        }
        this.f11963m = 0L;
        C1047680dGF c1047680dGF = this.k;
        if (c1047680dGF != null) {
            Iterator it = ((ArrayList) c1047680dGF.d).iterator();
            while (it.hasNext()) {
                ((AbstractC1047660dGD) it.next()).LIZIZ();
            }
        }
        if (((Boolean) CommentReplyTreeDurationSetting.LIZ.getValue()).booleanValue()) {
            if (C1044770dBY.LIZ) {
                InterfaceC1047570dG4 interfaceC1047570dG4WV = wV();
                if (interfaceC1047570dG4WV != null) {
                    interfaceC1047570dG4WV.Uc0(false);
                    return;
                }
                return;
            }
            C1047180dFR c1047180dFR2 = this.o;
            if (c1047180dFR2 == null) {
                return;
            }
            c1047180dFR2.LJI(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[PHI: r4
      0x0038: PHI (r4v1 X.0dDI) = (r4v0 X.0dDI), (r4v4 X.0dDI) binds: [B:10:0x0028, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1057810dWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentPageShow(android.app.Activity r9, java.lang.Integer r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment.onCommentPageShow(android.app.Activity, java.lang.Integer):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        String enterFrom;
        MutableLiveData<Long> mutableLiveData;
        MutableLiveData<Long> mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3;
        Comment comment;
        InterfaceC1049520dJD interfaceC1049520dJD;
        C1044760dBX c1044760dBX;
        C1047180dFR c1047180dFR;
        C1038930d28 c1038930d28;
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX2;
        VideoCommentPageParam videoCommentPageParam2;
        Integer withStingType;
        C1045850dDI c1045850dDI;
        boolean z2 = true;
        if (!z && (videoCommentPageParam == null || (withStingType = videoCommentPageParam.getWithStingType()) == null || withStingType.intValue() != 111 || (c1045850dDI = this.l) == null || !c1045850dDI.k)) {
            z2 = false;
        }
        boolean z3 = C1044770dBY.LIZ;
        Long value = null;
        if (!z3 && (commentViewDelegate = vV().F) != null && (c1044760dBX2 = commentViewDelegate.k) != null) {
            C1045850dDI c1045850dDI2 = this.l;
            if (c1045850dDI2 != null) {
                videoCommentPageParam2 = c1045850dDI2.b;
            } else {
                videoCommentPageParam2 = null;
            }
            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX2.LJJIIJ();
            if (baseCommentAdapterLJJIIJ != null) {
                baseCommentAdapterLJJIIJ.a(videoCommentPageParam2);
            }
        }
        if (((Boolean) CommentUpdatePageParamSettings.LIZ.getValue()).booleanValue()) {
            C1047680dGF c1047680dGF = this.k;
            if (c1047680dGF != null) {
                ((C1047690dGG) c1047680dGF.getMCmtContext()).LIZIZ(videoCommentPageParam);
                if (videoCommentPageParam != null && (c1038930d28 = c1047680dGF.c) != null) {
                    c1038930d28.LJFF(new C1047950dGg(videoCommentPageParam, z2));
                }
            }
            if (!z3 && (c1047180dFR = this.o) != null) {
                c1047180dFR.LJIIJ(videoCommentPageParam, z2);
            }
        }
        if (z2) {
            if (z3) {
                InterfaceC1043310d9C.F2.getClass();
                InterfaceC1043310d9C interfaceC1043310d9CLIZ = C1043210d92.LIZ(this);
                if (interfaceC1043310d9CLIZ != null) {
                    interfaceC1043310d9CLIZ.eM0();
                }
            } else {
                CommentViewDelegate commentViewDelegate2 = vV().F;
                if (commentViewDelegate2 != null && (c1044760dBX = commentViewDelegate2.k) != null) {
                    AbstractC1045160dCB abstractC1045160dCB = ((CommentListRecyclerViewModel) c1044760dBX.a).h;
                    C1045760dD9 event = C1045760dD9.LIZIZ;
                    abstractC1045160dCB.getClass();
                    Intrinsics.checkNotNullParameter(event, "event");
                    abstractC1045160dCB.LIZJ(event);
                }
            }
            C1045850dDI c1045850dDIZV = zV();
            if (c1045850dDIZV != null) {
                c1045850dDIZV.Zk1(videoCommentPageParam);
            }
            CV();
        } else {
            if (C1047430dFq.LIZ() && (interfaceC1049520dJD = vV().G) != null) {
                interfaceC1049520dJD.p5(false);
            }
            C1044770dBY.LIZIZ(xV(), vV().F, videoCommentPageParam);
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (TextUtils.equals(enterFrom, "comment_board") && C1038580d1Z.LIZ()) {
                C1045850dDI c1045850dDIZV2 = zV();
                if (c1045850dDIZV2 != null && (mutableLiveData3 = c1045850dDIZV2.n) != null) {
                    C1045850dDI c1045850dDIZV3 = zV();
                    if (c1045850dDIZV3 != null && (comment = c1045850dDIZV3.j) != null) {
                        value = Long.valueOf(comment.getReplyCommentTotal());
                    }
                    mutableLiveData3.setValue(value);
                }
            } else {
                C1045850dDI c1045850dDIZV4 = zV();
                if (c1045850dDIZV4 != null && (mutableLiveData = c1045850dDIZV4.n) != null) {
                    C1045850dDI c1045850dDIZV5 = zV();
                    if (c1045850dDIZV5 != null && (mutableLiveData2 = c1045850dDIZV5.n) != null) {
                        value = mutableLiveData2.getValue();
                    }
                    mutableLiveData.setValue(value);
                }
            }
        }
        BV();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00da  */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC1047640dGB interfaceC1047640dGB = (InterfaceC1047640dGB) C1056400dUJ.LIZ(InterfaceC1047640dGB.class, this);
        if (interfaceC1047640dGB != null) {
            interfaceC1047640dGB.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1047680dGF c1047680dGF = this.k;
        if (c1047680dGF != null) {
            return c1047680dGF.onCreateView(getContext(), inflater, viewGroup);
        }
        return null;
    }
}
