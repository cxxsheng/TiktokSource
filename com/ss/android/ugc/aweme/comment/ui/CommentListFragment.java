package com.ss.android.ugc.aweme.comment.ui;

import X.AbstractC1047660dGD;
import X.AbstractC1053660dPt;
import X.AbstractC1053890dQG;
import X.C1037970d0a;
import X.C1037980d0b;
import X.C1038560d1X;
import X.C1038950d2A;
import X.C1039050d2K;
import X.C1041280d5v;
import X.C1041290d5w;
import X.C1043430d9O;
import X.C1043750d9u;
import X.C1043930dAC;
import X.C1044320dAp;
import X.C1044330dAq;
import X.C1046400dEB;
import X.C1047690dGG;
import X.C1047940dGf;
import X.C1048210dH6;
import X.C1048340dHJ;
import X.C1048690dHs;
import X.C1049230dIk;
import X.C1049250dIm;
import X.C1051100dLl;
import X.C1052020dNF;
import X.C1052750dOQ;
import X.C1052830dOY;
import X.C1052960dOl;
import X.C1053000dOp;
import X.C1053110dP0;
import X.C1053550dPi;
import X.C1053590dPm;
import X.C1053600dPn;
import X.C1053610dPo;
import X.C1053680dPv;
import X.C1053730dQ0;
import X.C1053740dQ1;
import X.C1053780dQ5;
import X.C1053800dQ7;
import X.C1053810dQ8;
import X.C1053820dQ9;
import X.C1053900dQH;
import X.C1053930dQK;
import X.C1054070dQY;
import X.C1054090dQa;
import X.C1054100dQb;
import X.C1054440dR9;
import X.C1056400dUJ;
import X.C1056630dUg;
import X.C1056650dUi;
import X.C1057130dVU;
import X.C1057280dVj;
import X.C1058850dYG;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1065710djK;
import X.C1075230dyg;
import X.C1289380jY5;
import X.C1404830mYI;
import X.C19353610gt;
import X.C2033807rB;
import X.C21629419e5;
import X.C2304211F1c;
import X.C959360axn;
import X.InterfaceC1038710d1m;
import X.InterfaceC1038990d2E;
import X.InterfaceC1039000d2F;
import X.InterfaceC1039100d2P;
import X.InterfaceC1041800d6l;
import X.InterfaceC1043530d9Y;
import X.InterfaceC1046730dEi;
import X.InterfaceC1047300dFd;
import X.InterfaceC1047640dGB;
import X.InterfaceC1048000dGl;
import X.InterfaceC1048220dH7;
import X.InterfaceC1048230dH8;
import X.InterfaceC1048240dH9;
import X.InterfaceC1048310dHG;
import X.InterfaceC1049030dIQ;
import X.InterfaceC1049220dIj;
import X.InterfaceC1049260dIn;
import X.InterfaceC1049520dJD;
import X.InterfaceC1052770dOS;
import X.InterfaceC1054110dQc;
import X.InterfaceC1054140dQf;
import X.InterfaceC1054240dQp;
import X.InterfaceC1056080dTn;
import X.InterfaceC1057080dVP;
import X.InterfaceC1057810dWa;
import X.InterfaceC1068180dnJ;
import X.InterfaceC20123613hn;
import X.InterfaceC2238708j8;
import Y.ACallableS2S1200100_24;
import Y.ACallableS411S0100000_24;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.abtest.InputBarIconOptAB;
import com.ss.android.ugc.aweme.comment.commentlist.panel.CommentListFragmentPanel;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentListFragmentEventTimeExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentSinglePushGuideExperiment;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.RiskModel;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.list.ability.impl.CommentListUIAbilityImpl;
import com.ss.android.ugc.aweme.comment.ui.list.monitor.CloseCommentMobMonitor;
import com.ss.android.ugc.aweme.comment.ui.list.monitor.CommentPushGuideMonitor;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentListFragment extends C1058850dYG implements InterfaceC1048240dH9, InterfaceC1056080dTn, InterfaceC1057810dWa, InterfaceC1046730dEi {

    /* renamed from: J, reason: collision with root package name */
    public static long f9012J;
    public static boolean K;
    public C1053600dPn A;
    public boolean C;
    public final CloseCommentMobMonitor E;
    public final C1049230dIk F;
    public C1049250dIm G;
    public final C1053730dQ0 H;
    public boolean I;
    public boolean e;
    public CommentRoot<?> f;
    public CommentListFragmentPanel g;
    public C1038950d2A h;
    public CommentRoot<?> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9013m;
    public C1043750d9u n;
    public InterfaceC2238708j8<C21629419e5> o;
    public boolean p;
    public ICommentListPageContainer q;
    public boolean r;
    public long s;
    public boolean u;
    public ViewGroup v;
    public ViewGroup w;
    public RecyclerView x;
    public C1052750dOQ y;
    public C1056650dUi z;
    public VideoCommentPageParam j = new VideoCommentPageParam("", "", 0, CommentListScene.UNKNOWN);

    /* renamed from: t, reason: collision with root package name */
    public boolean f9014t = true;
    public boolean B = true;
    public final C1053610dPo D = new C1053610dPo(this);

    @Override // X.InterfaceC1048240dH9
    public final LifecycleOwner getPageLifecycleOwner() {
        return this;
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/CommentListFragment";
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC1046730dEi
    public final void rj(Comment comment, CommentMobParameters commentMobParameters) {
    }

    @Override // X.InterfaceC1056080dTn
    public final ICommentInputManager V9() {
        C1043750d9u c1043750d9uXV = xV();
        if (c1043750d9uXV != null) {
            return c1043750d9uXV.G;
        }
        return null;
    }

    public final String getAwemeId() {
        String groupId = this.j.getGroupId();
        if (groupId == null) {
            return "";
        }
        return groupId;
    }

    @Override // X.InterfaceC1056080dTn
    public final InterfaceC1068180dnJ mS() {
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            return this.E.LIZ;
        }
        return this.F;
    }

    @Override // X.InterfaceC1046730dEi
    public final InterfaceC1048000dGl zt() {
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            return this.E.LIZ;
        }
        return this.F;
    }

    @Deprecated(message = "耦合度治理后删除")
    public final void CV() {
        CommentNestedLayout commentNestedLayoutLIZ;
        FragmentActivity activity = getActivity();
        if (activity != null && (commentNestedLayoutLIZ = C1048690dHs.LIZ(activity)) != null) {
            commentNestedLayoutLIZ.setInterceptTouchDelegate(null);
        }
        C1052960dOl.LJI("CommentListFragment: removeNestedLayoutInterceptListener");
    }

    @Override // X.InterfaceC1056080dTn
    public final void QM() {
        this.j.forceRefresh(true);
        this.j.setHintCids(null);
        uE0(this.j);
    }

    @Override // X.InterfaceC1056080dTn
    public final boolean isShowing() {
        ICommentListPageContainer iCommentListPageContainer;
        if (!getUserVisibleHint() || !isVisible() || (iCommentListPageContainer = this.q) == null || !iCommentListPageContainer.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (!CommentListFragmentEventTimeExp.LIZ()) {
            EventBusWrapper.unregister(this);
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1053110dP0.LIZ = true;
            C1063530dfo.LIZLLL("comment_list");
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            InterfaceC1054110dQc interfaceC1054110dQc = (InterfaceC1054110dQc) C1056400dUJ.LIZ(InterfaceC1054110dQc.class, this);
            if (interfaceC1054110dQc != null) {
                return interfaceC1054110dQc.LJJLIIIJJIZ();
            }
            return null;
        }
        return this.x;
    }

    public final void tQ0() {
        LifecycleOwner lifecycleOwnerRy;
        ICommentListPageContainer iCommentListPageContainer = this.q;
        if (iCommentListPageContainer != null) {
            lifecycleOwnerRy = iCommentListPageContainer.Ry();
        } else {
            lifecycleOwnerRy = null;
        }
        InterfaceC1057080dVP interfaceC1057080dVP = (InterfaceC1057080dVP) C1056400dUJ.LIZ(InterfaceC1057080dVP.class, lifecycleOwnerRy);
        if (interfaceC1057080dVP != null) {
            interfaceC1057080dVP.SW(true, false);
        }
    }

    public final C1043750d9u xV() {
        C1043750d9u c1043750d9u;
        if (this.n == null) {
            if (isAdded()) {
                c1043750d9u = (C1043750d9u) ViewModelProviders.of(this).get(C1043750d9u.class);
            } else {
                c1043750d9u = null;
            }
            this.n = c1043750d9u;
        }
        return this.n;
    }

    public final InterfaceC1043530d9Y zV() {
        InterfaceC1041800d6l interfaceC1041800d6l = (InterfaceC1041800d6l) C1056400dUJ.LIZ(InterfaceC1041800d6l.class, this);
        if (interfaceC1041800d6l != null) {
            return interfaceC1041800d6l.zd();
        }
        return null;
    }

    @Override // X.InterfaceC1046730dEi
    public final boolean KJ() {
        InterfaceC1049030dIQ interfaceC1049030dIQ;
        CommentNestedLayout commentNestedLayoutGh0;
        ICommentListPageContainer iCommentListPageContainer = this.q;
        if (iCommentListPageContainer == null || (interfaceC1049030dIQ = (InterfaceC1049030dIQ) C1056400dUJ.LIZ(InterfaceC1049030dIQ.class, iCommentListPageContainer.Ry())) == null || (commentNestedLayoutGh0 = interfaceC1049030dIQ.gh0()) == null) {
            return false;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            if (commentNestedLayoutGh0.G == null || !commentNestedLayoutGh0.H0) {
                return false;
            }
        } else if (commentNestedLayoutGh0.E == null || !commentNestedLayoutGh0.H0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        String strI71;
        InterfaceC1039000d2F interfaceC1039000d2F = (InterfaceC1039000d2F) C1056400dUJ.LIZ(InterfaceC1039000d2F.class, this);
        if (interfaceC1039000d2F == null || (strI71 = interfaceC1039000d2F.I71()) == null) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1116ae);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return strI71;
    }

    @Override // X.InterfaceC1056080dTn
    public final boolean ji() {
        ICommentListPageContainer iCommentListPageContainer;
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            return isShowing();
        }
        if (!getUserVisibleHint() || !isVisible() || ((iCommentListPageContainer = this.q) != null && !iCommentListPageContainer.isShowing())) {
            return false;
        }
        return true;
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        FragmentActivity activity;
        super.onResume();
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ() && (activity = getActivity()) != null) {
            C1063530dfo.LJ(activity, new C1063660dg1("comment_list", "jump_other_page"));
        }
        if (isShowing()) {
            Vi();
        }
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        if (isShowing()) {
            BV("other_type");
            if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
                C1053600dPn c1053600dPn = this.A;
                if (c1053600dPn != null && c1053600dPn.LJI != 3) {
                    c1053600dPn.LIZJ = 0L;
                    c1053600dPn.LIZLLL = 0L;
                    TransmitHandler transmitHandler = c1053600dPn.LJ;
                    if (transmitHandler != null) {
                        QmiHandler.removeCallbacks2(transmitHandler, c1053600dPn.LJFF);
                    }
                    c1053600dPn.LJI = 0;
                }
                this.B = false;
                PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_BROWSER_COMMENT_LIST);
            }
        }
        super.onStop();
    }

    @Deprecated(message = "耦合度治理后删除")
    public final void AV() {
        String str;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        CommentRoot<?> commentRoot = this.k;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        CommentListState commentListState = new CommentListState(1);
        activity.hashCode();
        commentListState.LIZJ = str;
        commentListState.LIZLLL = str;
        C1057130dVU.LIZ(commentListState);
        C1053900dQH c1053900dQH = ((C1053930dQK) ViewModelProviders.of(activity).get(C1053930dQK.class)).a;
        int i = c1053900dQH.LIZIZ + 1;
        c1053900dQH.LIZIZ = i;
        if (i == 1) {
            c1053900dQH.LIZ.setValue(Boolean.TRUE);
        }
        Task.callInBackground(new Callable() { // from class: X.0duk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                OlderGuideManager.LIZ.LJI("COMMENT");
                return Unit.INSTANCE;
            }
        });
        this.l = true;
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("video_id", getAwemeId());
        bcmParams.put("author_id", this.j.getAuthorUid());
        BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via((Fragment) this), bcmParams, false);
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1053680dPv.LIZ(getActivity());
            CV();
            C1052750dOQ c1052750dOQ = this.y;
            if (c1052750dOQ != null) {
                AccountProxyService.get().removeLoginOrLogoutListener(c1052750dOQ);
                this.y = null;
            }
            C1049230dIk c1049230dIk = this.F;
            if (c1049230dIk != null) {
                Iterator it = ((ArrayList) c1049230dIk.LIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1049220dIj) it.next()).onDestroy();
                }
            }
            C1049230dIk c1049230dIk2 = this.F;
            if (c1049230dIk2 != null) {
                ((ArrayList) c1049230dIk2.LIZ).clear();
            }
            C1049250dIm c1049250dIm = this.G;
            if (c1049250dIm != null) {
                ((ArrayList) c1049250dIm.LIZIZ).clear();
            }
            this.z = null;
        }
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
            audioCommentPlayStateModel.LJIIJJI();
            audioCommentPlayStateModel.LJIIJ();
            audioCommentPlayStateModel.LJIIIZ("jump_other_page");
            commentServiceLLLL.LLJJIJIL(activity, audioCommentPlayStateModel);
            C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "info");
            C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "publish");
            C19353610gt.LIZIZ("comment_list");
        }
    }

    public final void onShow() {
        this.c.LJIIJ(C1054070dQY.LIZ);
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ() && !this.l) {
            if (getActivity() == null) {
                return;
            } else {
                AV();
            }
        }
        if (CommentListFragmentEventTimeExp.LIZ() && !this.C) {
            this.C = true;
            EventBusWrapper.register(this);
        }
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            Iterator it = ((ArrayList) commentListFragmentPanel.d).iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1049230dIk c1049230dIk = this.F;
            if (c1049230dIk != null) {
                c1049230dIk.LIZLLL();
            }
            C2304211F1c.LIZLLL("SHOW_COMMENT_LIST", getAwemeId());
        }
        Vi();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0dQ0] */
    public CommentListFragment() {
        List listMutableListOf;
        CloseCommentMobMonitor closeCommentMobMonitor = new CloseCommentMobMonitor();
        this.E = closeCommentMobMonitor;
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1056400dUJ.LIZLLL(InterfaceC1041800d6l.class, new InterfaceC1041800d6l() { // from class: X.0d9P
                public final C1043430d9O a = new C1043430d9O();
                public ViewGroup b;
                public ViewGroup c;

                @Override // X.InterfaceC1041800d6l
                public final ViewGroup S8() {
                    return this.c;
                }

                @Override // X.InterfaceC1041800d6l
                public final ViewGroup w5() {
                    return this.b;
                }

                @Override // X.InterfaceC1041800d6l
                public final C1043430d9O zd() {
                    return this.a;
                }

                @Override // X.InterfaceC1041800d6l
                public final void S5(ViewGroup viewGroup) {
                    this.b = viewGroup;
                }

                @Override // X.InterfaceC1041800d6l
                public final void p4(ViewGroup viewGroup) {
                    this.c = viewGroup;
                }
            }, this);
            C1056400dUJ.LIZLLL(InterfaceC1054110dQc.class, new CommentListUIAbilityImpl(this), this);
            closeCommentMobMonitor.LIZ(this);
        }
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1053550dPi(), new C1053740dQ1(), new CommentPushGuideMonitor(), C1053780dQ5.LIZ);
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1053550dPi());
        }
        Iterator it = listMutableListOf.iterator();
        while (it.hasNext()) {
            ((InterfaceC1054140dQf) it.next()).LIZ(this);
        }
        this.F = new C1049230dIk();
        this.H = new InterfaceC1048230dH8() { // from class: X.0dQ0
            @Override // X.InterfaceC1048230dH8
            public final boolean isShowing() {
                return this.a.isShowing();
            }

            @Override // X.InterfaceC1048230dH8
            public final void ZX0() {
                CommentListFragment commentListFragment = this.a;
                ICommentListPageContainer iCommentListPageContainer = commentListFragment.q;
                if (iCommentListPageContainer != null) {
                    Intrinsics.checkNotNull(commentListFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.list.ICommentListPageItem");
                    iCommentListPageContainer.Lo(commentListFragment);
                }
            }

            @Override // X.InterfaceC1048230dH8
            public final void hide() {
                LifecycleOwner lifecycleOwnerRy;
                ICommentListPageContainer iCommentListPageContainer = this.a.q;
                if (iCommentListPageContainer != null) {
                    lifecycleOwnerRy = iCommentListPageContainer.Ry();
                } else {
                    lifecycleOwnerRy = null;
                }
                InterfaceC1057080dVP interfaceC1057080dVP = (InterfaceC1057080dVP) C1056400dUJ.LIZ(InterfaceC1057080dVP.class, lifecycleOwnerRy);
                if (interfaceC1057080dVP != null) {
                    interfaceC1057080dVP.hide();
                }
            }

            @Override // X.InterfaceC1048230dH8
            public final void tQ0() {
                LifecycleOwner lifecycleOwnerRy;
                ICommentListPageContainer iCommentListPageContainer = this.a.q;
                if (iCommentListPageContainer != null) {
                    lifecycleOwnerRy = iCommentListPageContainer.Ry();
                } else {
                    lifecycleOwnerRy = null;
                }
                InterfaceC1057080dVP interfaceC1057080dVP = (InterfaceC1057080dVP) C1056400dUJ.LIZ(InterfaceC1057080dVP.class, lifecycleOwnerRy);
                if (interfaceC1057080dVP != null) {
                    interfaceC1057080dVP.SW(true, false);
                }
            }
        };
    }

    public final void Vi() {
        InterfaceC1043530d9Y interfaceC1043530d9YZV = zV();
        if (interfaceC1043530d9YZV != null) {
            ((C1043430d9O) interfaceC1043530d9YZV).LIZIZ(C1054100dQb.LIZ);
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "CommentListFragment visible to user");
            if (!this.p) {
                Task.call(new ACallableS411S0100000_24(this, 9), ThreadPoolHelper.getBackgroundExecutor());
                this.p = true;
            }
            if (this.B) {
                if (CommentSinglePushGuideExperiment.LIZ().LIZ() && this.A == null) {
                    this.A = new C1053600dPn(CommentSinglePushGuideExperiment.LIZ().LIZJ() * 1000, new ALambdaS855S0100000_24(this, 345));
                }
                C1053600dPn c1053600dPn = this.A;
                if (c1053600dPn != null) {
                    c1053600dPn.LIZIZ();
                }
            }
        }
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            Iterator it = ((ArrayList) commentListFragmentPanel.d).iterator();
            while (it.hasNext()) {
                ((AbstractC1047660dGD) it.next()).LIZJ();
            }
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1065710djK.LIZ.LJIIIZ(UGCMonitor.EVENT_COMMENT);
            C1043750d9u c1043750d9uXV = xV();
            Boolean bool = null;
            if (c1043750d9uXV != null && c1043750d9uXV.T != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentListVM: before reset isOriginFeedPlaying=");
                C1043750d9u c1043750d9uXV2 = xV();
                if (c1043750d9uXV2 != null) {
                    bool = c1043750d9uXV2.T;
                }
                sb.append(bool);
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                RecyclerView recyclerView = this.x;
                if (recyclerView != null) {
                    TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0d9Z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1053000dOp.LJI("CommentListVM: reset isOriginFeedPlaying");
                            C1043750d9u c1043750d9uXV3 = this.a.xV();
                            if (c1043750d9uXV3 != null) {
                                c1043750d9uXV3.T = null;
                            }
                        }
                    }, 500L);
                }
            }
        }
    }

    @Override // X.InterfaceC1056080dTn
    @Deprecated(message = "耦合度治理后删除")
    public final void S5(ViewGroup viewGroup) {
        this.v = viewGroup;
    }

    @Override // X.InterfaceC1056080dTn
    @Deprecated(message = "耦合度治理后删除")
    public final void p4(ViewGroup viewGroup) {
        this.w = viewGroup;
    }

    @Override // X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.q = commentListPageContainer;
    }

    @Override // X.InterfaceC1056080dTn
    public final void QP(InterfaceC2238708j8<C21629419e5> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
        C1043750d9u c1043750d9uXV = xV();
        if (c1043750d9uXV != null) {
            c1043750d9uXV.I = listener;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        if (z) {
            onDismiss("other_type");
        } else {
            onShow();
        }
        super.onHiddenChanged(z);
    }

    @Override // X.InterfaceC1056080dTn
    public final void aP(C1075230dyg observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            CloseCommentMobMonitor closeCommentMobMonitor = this.E;
            closeCommentMobMonitor.getClass();
            closeCommentMobMonitor.LIZ.LJ(observer);
        } else {
            C1049230dIk c1049230dIk = this.F;
            if (c1049230dIk == null) {
                return;
            }
            c1049230dIk.LJ(observer);
        }
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "耦合度治理后删除")
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!this.f9013m && !CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            AV();
        }
        this.f9013m = true;
    }

    @Override // X.C1058850dYG, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C1043750d9u c1043750d9uXV = xV();
        if (c1043750d9uXV != null && (mutableLiveData = c1043750d9uXV.w) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Subscribe
    public final void onEvent(C1056630dUg c1056630dUg) {
        Intent intent;
        if (c1056630dUg != null && (intent = c1056630dUg.LIZ) != null && intent.getBooleanExtra("publish_not_jump_tab", false)) {
            return;
        }
        tQ0();
    }

    @Override // X.InterfaceC1056080dTn
    public final void sk(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        InterfaceC1048310dHG interfaceC1048310dHG = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, this);
        if (interfaceC1048310dHG != null) {
            interfaceC1048310dHG.v9(comment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1(CommentRoot<?> commentRoot) {
        C1038950d2A c1038950d2A;
        C1047690dGG c1047690dGG;
        this.k = commentRoot;
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            ((AbstractC1053660dPt) commentListFragmentPanel.getMCmtContext()).d = commentRoot;
            commentListFragmentPanel.f.LIZ(commentRoot);
        }
        C1038950d2A c1038950d2A2 = this.h;
        if (c1038950d2A2 != null && (c1047690dGG = c1038950d2A2.LJ) != null) {
            c1047690dGG.d = commentRoot;
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ() && (c1038950d2A = this.h) != null) {
            c1038950d2A.LJI(new C1047940dGf(commentRoot));
        }
    }

    @Deprecated(message = "耦合度治理后删除")
    public final void FV(VideoCommentPageParam videoCommentPageParam) {
        FragmentActivity activity;
        long jLongValue;
        if (videoCommentPageParam == null) {
            return;
        }
        Object obj = videoCommentPageParam.getExtra().get("aweme_first_frame_time");
        if ((obj instanceof Long) && (activity = getActivity()) != null) {
            C1053820dQ9 c1053820dQ9LIZ = C1053800dQ7.LIZ(activity);
            Long l = (Long) obj;
            if (l != null) {
                c1053820dQ9LIZ.getClass();
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            c1053820dQ9LIZ.a = jLongValue;
        }
    }

    @Override // X.InterfaceC1056080dTn
    public final void Nm(InterfaceC1049260dIn interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            CloseCommentMobMonitor closeCommentMobMonitor = this.E;
            closeCommentMobMonitor.getClass();
            C1049250dIm c1049250dIm = closeCommentMobMonitor.LIZIZ;
            if (c1049250dIm != null && !((ArrayList) c1049250dIm.LIZIZ).contains(interceptor)) {
                ((ArrayList) c1049250dIm.LIZIZ).add(interceptor);
                return;
            }
            return;
        }
        C1049250dIm c1049250dIm2 = this.G;
        if (c1049250dIm2 == null || ((ArrayList) c1049250dIm2.LIZIZ).contains(interceptor)) {
            return;
        }
        ((ArrayList) c1049250dIm2.LIZIZ).add(interceptor);
    }

    @Override // X.InterfaceC1056080dTn
    public final void WU(CommentResponse commentResponse) {
        Comment commentM814clone;
        Comment comment;
        InterfaceC1048310dHG interfaceC1048310dHG = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, this);
        if (interfaceC1048310dHG != null) {
            interfaceC1048310dHG.xf(commentResponse);
        }
        Object[] objArr = new Object[2];
        objArr[0] = getAwemeId();
        if (commentResponse != null && (comment = commentResponse.comment) != null) {
            commentM814clone = comment.m814clone();
        } else {
            commentM814clone = null;
        }
        objArr[1] = commentM814clone;
        EventBusWrapper.post(new C1051100dLl(3, objArr));
    }

    @Subscribe
    public final void onEvent(C1404830mYI c1404830mYI) {
        String str;
        if (c1404830mYI != null) {
            str = c1404830mYI.LIZ;
        } else {
            str = null;
        }
        if (!TextUtils.equals(str, "comment_board") && !IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(getActivity())) {
            this.I = isShowing();
            tQ0();
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        C1043430d9O c1043430d9OZd;
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            InterfaceC1041800d6l interfaceC1041800d6l = (InterfaceC1041800d6l) C1056400dUJ.LIZ(InterfaceC1041800d6l.class, this);
            if (interfaceC1041800d6l != null && (c1043430d9OZd = interfaceC1041800d6l.zd()) != null) {
                c1043430d9OZd.LIZIZ(new AbstractC1053890dQG() { // from class: X.0dQX
                });
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C1063530dfo.LJ(activity, new C1063660dg1("comment_list", "jump_other_page"));
    }

    @Deprecated(message = "耦合度治理后删除")
    public final void wV(VideoCommentPageParam videoCommentPageParam) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1056650dUi c1056650dUi = this.z;
            if (c1056650dUi == null) {
                this.z = new C1056650dUi(activity, videoCommentPageParam);
            } else if (videoCommentPageParam != null) {
                c1056650dUi.LIZIZ = videoCommentPageParam;
            }
            CommentNestedLayout commentNestedLayoutLIZ = C1048690dHs.LIZ(activity);
            if (commentNestedLayoutLIZ != null) {
                commentNestedLayoutLIZ.setInterceptTouchDelegate(this.z);
            }
            C1052960dOl.LJI("CommentListFragment: addNestedLayoutInterceptListener");
        }
    }

    public final void BV(final String str) {
        InterfaceC1043530d9Y interfaceC1043530d9YZV = zV();
        if (interfaceC1043530d9YZV != null) {
            ((C1043430d9O) interfaceC1043530d9YZV).LIZIZ(new AbstractC1053890dQG(str) { // from class: X.0dQS
                {
                    Intrinsics.checkNotNullParameter(str, "closeType");
                }
            });
        }
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            Iterator it = ((ArrayList) commentListFragmentPanel.d).iterator();
            while (it.hasNext()) {
                ((AbstractC1047660dGD) it.next()).LIZIZ();
            }
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "CommonListFragment hide to user");
            if (this.p) {
                this.p = false;
                Task.call(new ACallableS411S0100000_24(this, str, 8), ThreadPoolHelper.getBackgroundExecutor());
            }
            C1053600dPn c1053600dPn = this.A;
            if (c1053600dPn != null) {
                c1053600dPn.LIZ();
            }
            C1065710djK.LIZ.LJII(UGCMonitor.EVENT_COMMENT);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void EV(boolean z) {
        boolean z2;
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            if (z && !C1037970d0a.LIZ(this.j)) {
                z2 = true;
            } else {
                z2 = false;
            }
            AbstractC1053660dPt abstractC1053660dPt = (AbstractC1053660dPt) commentListFragmentPanel.getMCmtContext();
            Boolean boolValueOf = Boolean.valueOf(z2);
            abstractC1053660dPt.getClass();
            LifecycleOwner lifecycleOwner = abstractC1053660dPt.a.getPageLifecycleOwner();
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            C2033807rB c2033807rBLIZ = C1038560d1X.LIZ(lifecycleOwner);
            if (c2033807rBLIZ != null) {
                if (((LinkedHashMap) c2033807rBLIZ.a).get("is_show_title") == null) {
                    c2033807rBLIZ.a.put("is_show_title", new C1048210dH6(boolValueOf));
                } else {
                    Object obj = ((LinkedHashMap) c2033807rBLIZ.a).get("is_show_title");
                    Intrinsics.checkNotNull(obj);
                    C1048210dH6 c1048210dH6 = (C1048210dH6) obj;
                    c1048210dH6.LIZIZ = boolValueOf;
                    MutableLiveData<Object> mutableLiveData = c1048210dH6.LIZ;
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(boolValueOf);
                    }
                }
            }
            InterfaceC1038990d2E interfaceC1038990d2E = (InterfaceC1038990d2E) C1056400dUJ.LIZ(InterfaceC1039000d2F.class, commentListFragmentPanel.b.getPageLifecycleOwner());
            if (interfaceC1038990d2E != null) {
                interfaceC1038990d2E.v6(new C1039050d2K(z2));
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentRootChange(CommentRoot<?> commentRoot) {
        FragmentActivity activity;
        this.f = commentRoot;
        A1(commentRoot);
        InterfaceC1043530d9Y interfaceC1043530d9YZV = zV();
        if (interfaceC1043530d9YZV != null) {
            ((C1043430d9O) interfaceC1043530d9YZV).LIZIZ(new AbstractC1053890dQG() { // from class: X.0dQW
            });
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C1053820dQ9 c1053820dQ9LIZ = C1053800dQ7.LIZ(activity2);
            c1053820dQ9LIZ.a = 0L;
            c1053820dQ9LIZ.b = 0L;
            c1053820dQ9LIZ.e = true;
            c1053820dQ9LIZ.c = 0L;
            c1053820dQ9LIZ.d = 0L;
            c1053820dQ9LIZ.f = true;
            c1053820dQ9LIZ.g = true;
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ() && (activity = getActivity()) != null) {
            ((ArrayList) C1044320dAp.LIZ).clear();
            C1044320dAp.LIZIZ = false;
            ((LinkedHashMap) C1044330dAq.LIZ).clear();
            RiskModel.Companion.getClass();
            RiskModel.Companion.LIZ(activity).al1(true);
            C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
            if (c1048340dHJLIZ != null) {
                c1048340dHJLIZ.d = false;
                c1048340dHJLIZ.e = false;
            }
        }
    }

    public final void onDismiss(String str) {
        this.c.LJIIJ(new C1053810dQ8(str));
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1063530dfo.LIZLLL = false;
            this.l = false;
        }
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            Iterator it = ((ArrayList) commentListFragmentPanel.d).iterator();
            while (it.hasNext()) {
                ((AbstractC1047660dGD) it.next()).LIZ();
            }
        }
        int i = C1043930dAC.LIZ;
        C1043930dAC.LIZJ(getActivity(), this.k);
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1049230dIk c1049230dIk = this.F;
            if (c1049230dIk != null) {
                c1049230dIk.LIZJ(str);
            }
            C2304211F1c.LIZJ("SHOW_COMMENT_LIST", getAwemeId());
        }
        BV(str);
        if (CommentListFragmentEventTimeExp.LIZ() && this.C) {
            this.C = false;
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final void onEvent(C959360axn c959360axn) {
        if (c959360axn == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerRy = null;
        if (c959360axn.LIZ == 1) {
            ICommentListPageContainer iCommentListPageContainer = this.q;
            if (iCommentListPageContainer != null) {
                lifecycleOwnerRy = iCommentListPageContainer.Ry();
            }
            InterfaceC1057080dVP interfaceC1057080dVP = (InterfaceC1057080dVP) C1056400dUJ.LIZ(InterfaceC1057080dVP.class, lifecycleOwnerRy);
            if (interfaceC1057080dVP != null) {
                interfaceC1057080dVP.hide();
                return;
            }
            return;
        }
        if (!this.I) {
            return;
        }
        this.I = false;
        ICommentListPageContainer iCommentListPageContainer2 = this.q;
        if (iCommentListPageContainer2 != null) {
            lifecycleOwnerRy = iCommentListPageContainer2.Ry();
        }
        InterfaceC1057080dVP interfaceC1057080dVP2 = (InterfaceC1057080dVP) C1056400dUJ.LIZ(InterfaceC1057080dVP.class, lifecycleOwnerRy);
        if (interfaceC1057080dVP2 == null) {
            return;
        }
        interfaceC1057080dVP2.show();
    }

    @Override // X.C1058850dYG, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isAdded()) {
            if (z) {
                if (this.r && !this.j.isForceHideKeyboard()) {
                    this.r = false;
                    Vw(this.s, null);
                }
                C1049230dIk c1049230dIk = this.F;
                if (c1049230dIk != null) {
                    c1049230dIk.LIZLLL();
                }
                Vi();
                return;
            }
            C1049230dIk c1049230dIk2 = this.F;
            if (c1049230dIk2 != null) {
                c1049230dIk2.LIZJ("other_type");
            }
            BV("other_type");
            if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
                return;
            }
            C19353610gt.LIZIZ("comment_list");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0124  */
    @Override // X.C1058850dYG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.CommentListFragment.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uE0(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r6) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.CommentListFragment.uE0(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam):void");
    }

    @Override // X.C1058850dYG
    public final void vV(View view) {
        String str;
        MutableLiveData<String> mutableLiveData;
        InterfaceC1049520dJD interfaceC1049520dJD;
        InterfaceC1049520dJD interfaceC1049520dJD2;
        CommentColorViewModel commentColorViewModelLIZIZ;
        C1053590dPm c1053590dPm;
        Intrinsics.checkNotNullParameter(view, "view");
        C1056400dUJ.LIZLLL(InterfaceC1048230dH8.class, this.H, this);
        C1056400dUJ.LIZLLL(InterfaceC1038710d1m.class, new InterfaceC1038710d1m() { // from class: X.0dQE
            @Override // X.InterfaceC1038710d1m
            public final InterfaceC1046730dEi Fq0() {
                return this.a;
            }

            @Override // X.InterfaceC1038710d1m
            @Deprecated(message = "耦合度治理后删除")
            public final ViewGroup S8() {
                return this.a.w;
            }

            @Override // X.InterfaceC1038710d1m
            @Deprecated(message = "耦合度治理后删除")
            public final ViewGroup w5() {
                return this.a.v;
            }
        }, this);
        C1056400dUJ.LIZLLL(InterfaceC1052770dOS.class, new InterfaceC1052770dOS() { // from class: X.0dOT
            @Override // X.InterfaceC1052770dOS
            public final void uE0(VideoCommentPageParam pageParam) {
                Intrinsics.checkNotNullParameter(pageParam, "pageParam");
                this.a.uE0(pageParam);
            }
        }, this);
        C1056400dUJ.LIZLLL(InterfaceC1048220dH7.class, new InterfaceC1048220dH7() { // from class: X.0dQP
            @Override // X.InterfaceC1048220dH7
            public final void I61(long j, VideoCommentPageParam videoCommentPageParam) {
                this.a.Vw(j, videoCommentPageParam);
            }
        }, this);
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            commentListFragmentPanel.onViewCreated(view);
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            FragmentActivity activity = getActivity();
            if (activity != null && ((Boolean) InputBarIconOptAB.LIZ.getValue()).booleanValue() && (c1053590dPm = (C1053590dPm) ((ConcurrentHashMap) C1053680dPv.LIZ).get(activity)) != null) {
                c1053590dPm.LIZJ = false;
            }
            this.x = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        }
        C1038950d2A c1038950d2A = this.h;
        if (c1038950d2A != null) {
            c1038950d2A.LJIIIIZZ(view);
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ() && (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(getActivity())) != null && (this.j.isSlidesDetail() || this.j.isSearchAiOriginal() || this.j.getCommentListScene() == CommentListScene.LONG_ARTICLE)) {
            commentColorViewModelLIZIZ.cl1(CommentColorMode.MODE_LIGHT_OR_DARK);
        }
        C1043750d9u c1043750d9uXV = xV();
        if (c1043750d9uXV != null) {
            c1043750d9uXV.I = this.o;
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ixe);
            C1043750d9u c1043750d9uXV2 = xV();
            if (c1043750d9uXV2 != null && (interfaceC1049520dJD2 = c1043750d9uXV2.G) != null) {
                interfaceC1049520dJD2.zd(new InterfaceC1054240dQp() { // from class: X.0dQO
                    @Override // X.InterfaceC1054240dQp
                    public final int LIZ() {
                        ViewGroup viewGroup2 = viewGroup;
                        Intrinsics.checkNotNull(viewGroup2);
                        return viewGroup2.getHeight();
                    }
                });
            }
            Object obj = this.j.getExtra().get("im_group_share_to_comment");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            C1043750d9u c1043750d9uXV3 = xV();
            if (c1043750d9uXV3 != null && (interfaceC1049520dJD = c1043750d9uXV3.G) != null) {
                interfaceC1049520dJD.Ld(str);
            }
            this.j.getExtra().remove("im_group_share_to_comment");
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                C1037980d0b.LIZIZ(activity2).E = false;
            }
            try {
                final InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("comment_list");
                if (interfaceC20123613hnLIZJ.isValid()) {
                    final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cGy
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            if (viewTreeObserver.isAlive()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                            }
                            interfaceC20123613hnLIZJ.LIZLLL();
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.com139", "obsfirdra", "java/lang/Exception", ProfileManager.VERSION);
                C19353610gt.LIZIZ("comment_list");
            }
            C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(getActivity());
            if (c1048340dHJLIZIZ != null && (mutableLiveData = c1048340dHJLIZIZ.a) != null) {
                mutableLiveData.setValue("on_view_create");
            }
            if (this.j.getNotLoginParam().isShowLoginGuide()) {
                wV(this.j);
                if (this.y == null) {
                    C1052750dOQ c1052750dOQ = new C1052750dOQ(this);
                    AccountProxyService.get().addLoginOrLogoutListener(c1052750dOQ);
                    this.y = c1052750dOQ;
                    C1052960dOl.LJI("CommentListFragment: initLoginListener");
                }
            }
            C1038950d2A c1038950d2A2 = this.h;
            if (c1038950d2A2 != null) {
                c1038950d2A2.LJFF(new C1057280dVj(view));
            }
        }
        this.e = true;
    }

    @Override // X.InterfaceC1056080dTn
    public final void Et(Comment comment, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        InterfaceC1048310dHG interfaceC1048310dHG = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, this);
        if (interfaceC1048310dHG != null) {
            interfaceC1048310dHG.tf(comment, method);
        }
    }

    public final void Vw(long j, VideoCommentPageParam videoCommentPageParam) {
        InterfaceC1047300dFd interfaceC1047300dFd;
        if (!getUserVisibleHint()) {
            this.r = true;
            this.s = j;
            return;
        }
        ICommentListPageContainer iCommentListPageContainer = this.q;
        if ((iCommentListPageContainer == null || !iCommentListPageContainer.F9() || j != 0) && (interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, this)) != null) {
            interfaceC1047300dFd.Vw(j, videoCommentPageParam);
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, final String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        InterfaceC1043530d9Y interfaceC1043530d9YZV = zV();
        if (interfaceC1043530d9YZV != null) {
            ((C1043430d9O) interfaceC1043530d9YZV).LIZIZ(new AbstractC1053890dQG(clickType) { // from class: X.0dQR
                {
                    Intrinsics.checkNotNullParameter(clickType, "clickType");
                }
            });
        }
        if (getUserVisibleHint()) {
            onDismiss(clickType);
            InterfaceC1039100d2P interfaceC1039100d2P = (InterfaceC1039100d2P) C1056400dUJ.LIZ(InterfaceC1039100d2P.class, this);
            if (interfaceC1039100d2P != null) {
                interfaceC1039100d2P.rP0();
            }
        } else {
            int i = C1043930dAC.LIZ;
            C1043930dAC.LIZJ((FragmentActivity) activity, this.k);
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            this.f9014t = true;
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        if (getUserVisibleHint()) {
            C1052830dOY.LIZJ = 0L;
            C1052830dOY.LJ = 0L;
            C1052830dOY.LIZLLL = 0L;
            C1052830dOY.LJI = 0L;
            C1052830dOY.LJFF = 0L;
            C1046400dEB.LIZIZ = false;
            C1046400dEB.LIZ = false;
            C1046400dEB.LIZJ = false;
            C1046400dEB.LIZLLL = false;
            onShow();
            InterfaceC1039100d2P interfaceC1039100d2P = (InterfaceC1039100d2P) C1056400dUJ.LIZ(InterfaceC1039100d2P.class, this);
            if (interfaceC1039100d2P != null) {
                interfaceC1039100d2P.rP0();
            }
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        if (videoCommentPageParam == null) {
            return;
        }
        this.s = 0L;
        uE0(videoCommentPageParam);
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1052960dOl.LJI("CommentListFragmentNewProxy: updateNestedLayoutInterceptListener");
            NotLoginParam notLoginParam = videoCommentPageParam.getNotLoginParam();
            if (notLoginParam != null && notLoginParam.isShowLoginGuide()) {
                wV(videoCommentPageParam);
                if (this.y == null) {
                    C1052750dOQ c1052750dOQ = new C1052750dOQ(this);
                    AccountProxyService.get().addLoginOrLogoutListener(c1052750dOQ);
                    this.y = c1052750dOQ;
                    C1052960dOl.LJI("CommentListFragment: initLoginListener");
                    return;
                }
                return;
            }
            NotLoginParam notLoginParam2 = videoCommentPageParam.getNotLoginParam();
            if (notLoginParam2 == null || notLoginParam2.isShowLoginGuide()) {
                return;
            }
            CV();
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0G80] */
    @Override // X.InterfaceC1046730dEi
    public final void onRefreshResult(List<? extends Comment> list, boolean z) {
        C1043750d9u c1043750d9uXV;
        InterfaceC1049520dJD interfaceC1049520dJD;
        CommentFetchPresenter commentFetchPresenter;
        ?? model;
        CommentItemList commentItemList;
        String seriesId;
        Boolean boolValueOf;
        Aweme awemeLIZIZ;
        Aweme awemeLIZIZ2;
        InterfaceC1043530d9Y interfaceC1043530d9YZV = zV();
        if (interfaceC1043530d9YZV != null) {
            interfaceC1043530d9YZV.LIZIZ(C1054090dQa.LIZ);
        }
        CommentConfigStruct commentConfigStructLJJZ = null;
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            long j = f9012J;
            if (j > 0) {
                CommentRoot<?> commentRoot = this.k;
                if (commentRoot != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot)) != null) {
                    seriesId = awemeLIZIZ2.getSeriesId();
                } else {
                    seriesId = null;
                }
                CommentRoot<?> commentRoot2 = this.k;
                if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null) {
                    boolValueOf = Boolean.valueOf(awemeLIZIZ.isSeriesAweme());
                } else {
                    boolValueOf = null;
                }
                if (seriesId != null) {
                    Task.callInBackground(new ACallableS2S1200100_24(this, j, boolValueOf, seriesId, 1));
                    f9012J = 0L;
                }
            }
        }
        C1043750d9u c1043750d9uXV2 = xV();
        if (c1043750d9uXV2 != null && c1043750d9uXV2.G != null && (c1043750d9uXV = xV()) != null && (interfaceC1049520dJD = c1043750d9uXV.G) != null) {
            C1043750d9u c1043750d9uXV3 = xV();
            if (c1043750d9uXV3 != null && (commentFetchPresenter = c1043750d9uXV3.C) != null && (model = commentFetchPresenter.getModel()) != 0 && (commentItemList = (CommentItemList) model.getData()) != null) {
                commentConfigStructLJJZ = commentItemList.LJJZ();
            }
            interfaceC1049520dJD.od(commentConfigStructLJJZ);
        }
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            C1054440dR9.LJIIIZ(this.k, this.j.getEventType());
        }
    }

    @Override // X.InterfaceC1046730dEi
    public final void da(Comment comment, PublishMobParam param, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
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

    @Override // X.C1058850dYG
    public final View uV(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C1049250dIm c1049250dIm;
        C1049230dIk c1049230dIk;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ() && (c1049250dIm = this.G) != null && (c1049230dIk = this.F) != null) {
            c1049230dIk.LJ(c1049250dIm);
        }
        CommentListFragmentPanel commentListFragmentPanel = this.g;
        if (commentListFragmentPanel != null) {
            return commentListFragmentPanel.onCreateView(getContext(), inflater, viewGroup);
        }
        return null;
    }
}
