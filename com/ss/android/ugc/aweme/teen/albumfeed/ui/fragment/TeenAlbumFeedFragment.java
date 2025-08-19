package com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment;

import X.AbstractC1306010jyu;
import X.C05O2;
import X.C1279704sq;
import X.C12ZW;
import X.C1304050jvk;
import X.C1304650jwi;
import X.C1304740jwr;
import X.C1305840jyd;
import X.C1306220jzF;
import X.C1306420jzZ;
import X.C1307660k1Z;
import X.C1311550k7q;
import X.C1311660k81;
import X.C14HE;
import X.C23598096j;
import X.C853520XTn;
import X.C920003bv;
import X.InterfaceC1306000jyt;
import X.InterfaceC1306680jzz;
import X.InterfaceC1308300k2b;
import X.InterfaceC1308480k2t;
import X.InterfaceC1403770mWa;
import X.InterfaceC1658006Ul;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS57S0100000_20;
import Y.ADListenerS712S0100000_28;
import Y.AObjectS151S0100000_13;
import Y.AObjectS158S0100000_20;
import Y.AObjectS165S0100000_28;
import Y.ASListenerS1S0000000_4;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.TeenAlbumPresenter;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.module.TeenAlbumFeedModule;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.panel.TeenAlbumFeedPanel;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.LandscapeEpisodeChoosePanelHelper;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenMarqueeView;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumFeedViewHolder;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumTailFragmentVM;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SeekBarType;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.TeenLandscapeLoadingWidget;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenAlbumFeedFragment extends AbstractC1306010jyu implements IAlbumPanelBehavior {
    public FeedSwipeRefreshLayout A;
    public LoadMoreFrameLayout B;
    public DmtStatusView C;
    public TeenLandscapeLoadingWidget D;
    public boolean E;
    public boolean F;
    public String G;
    public boolean H;
    public TeenAlbumMorePortraitFragment I;

    /* renamed from: J, reason: collision with root package name */
    public int f12893J;
    public boolean K;
    public int L;
    public final int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public C1307660k1Z f12894O;
    public AlbumPortraitPanel P;
    public final TeenAlbumFeedPanel Q;
    public LandscapeEpisodeChoosePanelHelper R;
    public HashMap<String, String> S;
    public boolean T;
    public boolean U;
    public final C1311550k7q V;
    public volatile boolean W;
    public Map<Integer, View> o = new LinkedHashMap();
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12895t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public TeenAlbumInfo y;
    public final boolean z;

    @Override // X.AbstractC1306010jyu
    public final String FV() {
        return "album_page";
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/albumfeed/ui/fragment/TeenAlbumFeedFragment";
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenAlbumFeedFragment";
    }

    @Override // X.AbstractC1306010jyu
    public final TeenBaseFeedPanel HV() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior
    public final boolean isEpisodePanelShowing() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior
    public final boolean isFlashMobPanelShowing() {
        return this.T;
    }

    @Override // X.InterfaceC1306040jyx
    public final C1305840jyd Dp() {
        return SV();
    }

    @Override // X.InterfaceC1306040jyx
    public final C1304650jwi getFeedVM() {
        return PV();
    }

    public final TeenAlbumActivityVM OV() {
        return (TeenAlbumActivityVM) this.p.getValue();
    }

    public final C1306220jzF PV() {
        return (C1306220jzF) this.s.getValue();
    }

    public final TeenAlbumPresenter RV() {
        return (TeenAlbumPresenter) this.u.getValue();
    }

    public final C1305840jyd SV() {
        return (C1305840jyd) this.q.getValue();
    }

    public final TeenAlbumPlayControlContext TV() {
        return (TeenAlbumPlayControlContext) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.W) {
            XV();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(0, this.Q);
        return sparseArrayRegisterComponents;
    }

    public final boolean UV() {
        Bundle arguments = getArguments();
        if (arguments == null || arguments.getInt("show_panel") != 1) {
            return false;
        }
        return true;
    }

    public final void XV() {
        String string;
        Integer numValueOf = Integer.valueOf(!isPortrait() ? 1 : 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from", "");
        } else {
            string = null;
        }
        C1306420jzZ.LIZ(numValueOf, string);
    }

    public final boolean isPortrait() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        TeenAlbumActivityVM teenAlbumActivityVMOV = OV();
        if (teenAlbumActivityVMOV == null || (mutableLiveData = teenAlbumActivityVMOV.j) == null || (value = mutableLiveData.getValue()) == null || value.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior
    public final void onEpisodePanelShow() {
        InterfaceC1306680jzz interfaceC1306680jzz;
        this.W = true;
        ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0jzq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1308480k2t interfaceC1308480k2t;
                InterfaceC1308480k2t interfaceC1308480k2t2;
                ISimPlayer iSimPlayerLLIIJLIL;
                ISimPlayer.IPlayState playState;
                C1305840jyd c1305840jydSV;
                InterfaceC1308480k2t interfaceC1308480k2t3;
                C1305840jyd c1305840jydSV2 = this.a.SV();
                if (c1305840jydSV2 != null && (interfaceC1308480k2t2 = c1305840jydSV2.a) != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2t2.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.LIZJ() && (c1305840jydSV = this.a.SV()) != null && (interfaceC1308480k2t3 = c1305840jydSV.a) != null) {
                    interfaceC1308480k2t3.resume();
                }
                C1305840jyd c1305840jydSV3 = this.a.SV();
                if (c1305840jydSV3 != null && (interfaceC1308480k2t = c1305840jydSV3.a) != null) {
                    interfaceC1308480k2t.setLoop(true);
                }
            }
        });
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = this.Q.LLIIIL();
        if ((interfaceC1306000jytLLIIIL instanceof InterfaceC1306680jzz) && (interfaceC1306680jzz = (InterfaceC1306680jzz) interfaceC1306000jytLLIIIL) != null) {
            interfaceC1306680jzz.onPanelShow();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        RV().LJFF(this.y, SV(), OV());
    }

    public final void VV() {
        ConstraintLayout constraintLayout = this.Q.v;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            ConstraintLayout constraintLayout2 = this.Q.v;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView = this.Q.w;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior
    public final boolean isTailAlbumShowing() {
        LiveData<Boolean> landscapeAlbumTailVis;
        Dialog dialog;
        if (isPortrait()) {
            TeenAlbumMorePortraitFragment teenAlbumMorePortraitFragment = this.I;
            if (teenAlbumMorePortraitFragment != null && (dialog = teenAlbumMorePortraitFragment.getDialog()) != null && dialog.isShowing()) {
                return true;
            }
            return false;
        }
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.x.getValue();
        if (teenFeedStatusVM != null && (landscapeAlbumTailVis = teenFeedStatusVM.getLandscapeAlbumTailVis()) != null) {
            return Intrinsics.areEqual(landscapeAlbumTailVis.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        C1305840jyd c1305840jydSV = SV();
        if (c1305840jydSV != null && (interfaceC1308480k2t = c1305840jydSV.a) != null) {
            interfaceC1308480k2t.LJIIL(this.V);
        }
        Disposable disposable = RV().LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        int i = C14HE.LJIIL;
        C920003bv.LIZ.LJIL(this.z);
        ((LinkedHashMap) this.o).clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior
    public final void onEpisodePanelClose() {
        InterfaceC1306680jzz interfaceC1306680jzz;
        this.W = false;
        ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0jzr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1305840jyd c1305840jydSV;
                InterfaceC1308480k2t interfaceC1308480k2t;
                InterfaceC1308480k2t interfaceC1308480k2t2;
                C1305840jyd c1305840jydSV2 = this.a.SV();
                if (c1305840jydSV2 != null && (interfaceC1308480k2t2 = c1305840jydSV2.a) != null) {
                    interfaceC1308480k2t2.setLoop(false);
                }
                if (this.a.isTailAlbumShowing() && (c1305840jydSV = this.a.SV()) != null && (interfaceC1308480k2t = c1305840jydSV.a) != null) {
                    interfaceC1308480k2t.stop();
                }
            }
        });
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = this.Q.LLIIIL();
        if ((interfaceC1306000jytLLIIIL instanceof InterfaceC1306680jzz) && (interfaceC1306680jzz = (InterfaceC1306680jzz) interfaceC1306000jytLLIIIL) != null) {
            interfaceC1306680jzz.onPanelClose();
        }
        if (isPortrait()) {
            XV();
        }
    }

    public final void tryLoadMore() {
        if (getActivity() != null && isAdded()) {
            if (!NetworkUtils.isNetworkAvailable(getActivity())) {
                DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11891f).show();
            } else {
                RV().LIZJ(this.y);
            }
        }
    }

    public final void ZV() {
        FragmentActivity activity;
        String string;
        if (this.y == null || (activity = getActivity()) == null) {
            return;
        }
        TeenAlbumInfo teenAlbumInfo = this.y;
        Intrinsics.checkNotNull(teenAlbumInfo);
        AlbumPortraitPanel albumPortraitPanel = new AlbumPortraitPanel(activity, R.style.__res_0x7f120b36, this, teenAlbumInfo, this.Q.a);
        this.P = albumPortraitPanel;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(albumPortraitPanel);
        AlbumPortraitPanel albumPortraitPanel2 = this.P;
        if (albumPortraitPanel2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(albumPortraitPanel2, new ADListenerS712S0100000_28(this, 20));
        }
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("enter_from", "")) != null) {
            str = string;
        }
        C1306420jzZ.LIZLLL(0, str);
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0k7q] */
    public TeenAlbumFeedFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 661));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 666));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 668));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 662));
        this.f12895t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 660));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 663));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 667));
        this.w = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 664));
        this.x = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 665));
        int i = C14HE.LJIIL;
        this.z = C920003bv.LIZ.LJJ();
        this.f12893J = -1;
        this.M = UnitUtils.dp2px(80);
        this.Q = new TeenAlbumFeedPanel();
        this.V = new OnUIPlayListener() { // from class: X.0k7q
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                this.a.TV().LIZIZ(202);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                TeenAlbumFeedFragment teenAlbumFeedFragment = this.a;
                teenAlbumFeedFragment.G = str;
                teenAlbumFeedFragment.TV().LIZIZ(201);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
                Aweme value;
                C1305840jyd c1305840jydSV;
                InterfaceC1308480k2t interfaceC1308480k2t;
                MutableLiveData<Aweme> mutableLiveData;
                C1305840jyd c1305840jydSV2 = this.a.SV();
                if (c1305840jydSV2 != null && (mutableLiveData = c1305840jydSV2.d) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                if (C1311660k81.LIZJ(value) && !this.a.isPortrait() && (c1305840jydSV = this.a.SV()) != null && (interfaceC1308480k2t = c1305840jydSV.a) != null) {
                    interfaceC1308480k2t.pause();
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str) {
                Aweme value;
                C1305840jyd c1305840jydSV;
                InterfaceC1308480k2t interfaceC1308480k2t;
                MutableLiveData<Aweme> mutableLiveData;
                C1305840jyd c1305840jydSV2 = this.a.SV();
                if (c1305840jydSV2 != null && (mutableLiveData = c1305840jydSV2.d) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                if (C1311660k81.LIZJ(value) && !this.a.isPortrait() && (c1305840jydSV = this.a.SV()) != null && (interfaceC1308480k2t = c1305840jydSV.a) != null) {
                    interfaceC1308480k2t.pause();
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                Aweme value;
                C1305840jyd c1305840jydSV;
                InterfaceC1308480k2t interfaceC1308480k2t;
                MutableLiveData<Aweme> mutableLiveData;
                C1305840jyd c1305840jydSV2 = this.a.SV();
                if (c1305840jydSV2 != null && (mutableLiveData = c1305840jydSV2.d) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                if (C1311660k81.LIZJ(value) && !this.a.isPortrait() && (c1305840jydSV = this.a.SV()) != null && (interfaceC1308480k2t = c1305840jydSV.a) != null) {
                    interfaceC1308480k2t.pause();
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                int size;
                int iIntValue;
                TeenAlbumFeedViewHolder teenAlbumFeedViewHolderLIZJ;
                InterfaceC1308480k2t interfaceC1308480k2t;
                if (!this.a.W) {
                    TeenAlbumFeedFragment teenAlbumFeedFragment = this.a;
                    if (!teenAlbumFeedFragment.T) {
                        List<Aweme> value = teenAlbumFeedFragment.PV().a.getValue();
                        if (value != null) {
                            size = value.size();
                        } else {
                            size = 0;
                        }
                        Integer value2 = this.a.PV().l.getValue();
                        if (value2 != null) {
                            iIntValue = value2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int i2 = size - 1;
                        if (iIntValue < i2) {
                            if (!this.a.isPortrait()) {
                                this.a.PV().f3141m.setValue(Integer.valueOf(iIntValue + 1));
                                return;
                            } else {
                                this.a.PV().n.setValue(Integer.valueOf(iIntValue + 1));
                                return;
                            }
                        }
                        if (iIntValue != i2) {
                            return;
                        }
                        if (this.a.isPortrait() && TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.a.w.getValue())) {
                            C1305840jyd c1305840jydSV = this.a.SV();
                            if (c1305840jydSV != null && (interfaceC1308480k2t = c1305840jydSV.a) != null) {
                                interfaceC1308480k2t.resume();
                                return;
                            }
                            return;
                        }
                        this.a.TV().LIZIZ(203);
                        if (this.a.isPortrait() && (teenAlbumFeedViewHolderLIZJ = this.a.TV().LIZJ()) != null) {
                            teenAlbumFeedViewHolderLIZJ.LJIL();
                        }
                        TeenAlbumActivityVM teenAlbumActivityVMOV = this.a.OV();
                        if (teenAlbumActivityVMOV != null) {
                            teenAlbumActivityVMOV.h = true;
                        }
                        TeenAlbumFeedFragment teenAlbumFeedFragment2 = this.a;
                        teenAlbumFeedFragment2.VV();
                        if (teenAlbumFeedFragment2.isPortrait()) {
                            teenAlbumFeedFragment2.cW(false);
                            return;
                        }
                        if (((TeenAlbumTailFragmentVM) teenAlbumFeedFragment2.f12895t.getValue()).a.getValue() != null) {
                            teenAlbumFeedFragment2.aW();
                            return;
                        }
                        TeenAlbumActivityVM teenAlbumActivityVMOV2 = teenAlbumFeedFragment2.OV();
                        String str2 = null;
                        if (teenAlbumActivityVMOV2 != null && teenAlbumActivityVMOV2.c != null) {
                            str2 = "ip_album";
                        }
                        ((TeenAlbumTailFragmentVM) teenAlbumFeedFragment2.f12895t.getValue()).Yk1(teenAlbumFeedFragment2.y, str2, new ALambdaS859S0100000_28(teenAlbumFeedFragment2, 670));
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str, boolean z) {
                this.a.E = false;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                this.a.YV(z, false);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
                this.a.YV(z, true);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                this.a.NV(false, true);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                TeenAlbumFeedFragment teenAlbumFeedFragment = this.a;
                if (!teenAlbumFeedFragment.F) {
                    teenAlbumFeedFragment.NV(false, true);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str, int i2, float f) {
                this.a.E = true;
            }
        };
    }

    public final void WV() {
        TeenAlbumStatus status;
        Integer recordEpisode;
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        TeenAlbumActivityVM teenAlbumActivityVMOV = OV();
        if (teenAlbumActivityVMOV != null && (mutableLiveData = teenAlbumActivityVMOV.j) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS158S0100000_20(this, 136));
        }
        final TeenAlbumInfo teenAlbumInfo = this.y;
        if (teenAlbumInfo != null) {
            FrescoHelper.LIZJ((SimpleDraweeView) _$_findCachedViewById(R.id.cover), teenAlbumInfo.getCoverUrlModel());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(_$_findCachedViewById(R.id.z6k).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Whq
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    boolean z;
                    int i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a._$_findCachedViewById(R.id.z6k).getViewTreeObserver(), this);
                    ((TeenMarqueeView) this.a._$_findCachedViewById(R.id.z6j)).setmMaxWidth(this.a._$_findCachedViewById(R.id.z6k).getWidth());
                    TeenMarqueeView teenMarqueeView = (TeenMarqueeView) this.a._$_findCachedViewById(R.id.z6j);
                    String title = teenAlbumInfo.getTitle();
                    float fMeasureText = teenMarqueeView.a.measureText(title);
                    if (teenMarqueeView.k < fMeasureText) {
                        teenMarqueeView.l = true;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(title);
                        sb.append("    ");
                        String strRelease = StringBuilderCache.release(sb);
                        teenMarqueeView.c = strRelease;
                        teenMarqueeView.g = teenMarqueeView.a.measureText(strRelease);
                        teenMarqueeView.f = 0.0f;
                        teenMarqueeView.i = 0L;
                        teenMarqueeView.requestLayout();
                        z = teenMarqueeView.l;
                    } else {
                        teenMarqueeView.l = false;
                        teenMarqueeView.c = title;
                        teenMarqueeView.g = fMeasureText;
                        teenMarqueeView.requestLayout();
                        z = teenMarqueeView.l;
                    }
                    if (z) {
                        ((ImageView) this.a._$_findCachedViewById(R.id.opc)).setVisibility(0);
                        ((ImageView) this.a._$_findCachedViewById(R.id.v_k_res_0x7f0a91e4)).setVisibility(0);
                    } else {
                        ((ImageView) this.a._$_findCachedViewById(R.id.opc)).setVisibility(8);
                        ((ImageView) this.a._$_findCachedViewById(R.id.v_k_res_0x7f0a91e4)).setVisibility(8);
                    }
                    TeenMarqueeView teenMarqueeView2 = (TeenMarqueeView) this.a._$_findCachedViewById(R.id.z6j);
                    if (teenMarqueeView2.l && (i = teenMarqueeView2.h) != 0) {
                        if (i == 1) {
                            teenMarqueeView2.h = 0;
                            teenMarqueeView2.invalidate();
                        } else {
                            if (i != 2) {
                                return;
                            }
                            teenMarqueeView2.f = 0.0f;
                            teenMarqueeView2.i = 0L;
                            teenMarqueeView2.h = 0;
                            teenMarqueeView2.invalidate();
                        }
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.rda), new ACListenerS57S0100000_20(this, 188));
        C1279704sq c1279704sq = new C1279704sq();
        ((RecyclerView) _$_findCachedViewById(R.id.fgo)).setAdapter(c1279704sq);
        ((RecyclerView) _$_findCachedViewById(R.id.fgo)).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        TeenAlbumInfo teenAlbumInfo2 = this.y;
        if (teenAlbumInfo2 != null && (status = teenAlbumInfo2.getStatus()) != null && (recordEpisode = status.getRecordEpisode()) != null && (iIntValue = recordEpisode.intValue()) > 0) {
            List data = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(iIntValue));
            Intrinsics.checkNotNullParameter(data, "data");
            c1279704sq.a.clear();
            c1279704sq.a.addAll(data);
            c1279704sq.notifyDataSetChanged();
        }
        this.Q.LLIIZ().LJFF(new ViewPager.OnPageChangeListener() { // from class: com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment$initFollowRecyclerView$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                Integer value;
                if (i == 0 && (value = this.a.PV().l.getValue()) != null) {
                    ((RecyclerView) this.a._$_findCachedViewById(R.id.fgo)).scrollToPosition(value.intValue());
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(final int i, final float f, int i2) {
                final TeenAlbumFeedFragment teenAlbumFeedFragment = this.a;
                ToolsExtKt.runInUIThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment$initFollowRecyclerView$1$onPageScrolled$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        LinearLayoutManager linearLayoutManager;
                        RecyclerView.LayoutManager layoutManager = ((RecyclerView) teenAlbumFeedFragment._$_findCachedViewById(R.id.fgo)).getLayoutManager();
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            linearLayoutManager.scrollToPositionWithOffset(i, -((int) (UnitUtils.dp2px(44) * f)));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        PV().a.observe(getViewLifecycleOwner(), new AObjectS151S0100000_13(c1279704sq, 105));
    }

    public final void aW() {
        if (this.f12894O == null) {
            TeenAlbumActivityVM teenAlbumActivityVMOV = OV();
            String str = null;
            if (teenAlbumActivityVMOV != null && teenAlbumActivityVMOV.c != null) {
                str = "ip_album";
            }
            C1307660k1Z c1307660k1Z = new C1307660k1Z(str, this.S, true);
            c1307660k1Z.z = new ALambdaS851S0100000_20(this, 803);
            this.f12894O = c1307660k1Z;
            ((RecyclerView) _$_findCachedViewById(R.id.z21)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            ((RecyclerView) _$_findCachedViewById(R.id.z21)).setAdapter(this.f12894O);
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.z21);
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new ASListenerS1S0000000_4(0));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z20), new View.OnClickListener() { // from class: X.04iK
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1214504iK.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1214504iK viewOnClickListenerC1214504iK, View view) {
                    String simpleName;
                    viewOnClickListenerC1214504iK.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1214504iK.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.alb12.ui.fra.TeenAlbumFeedFragment$showLandscapeTailView$3", "com_ss_android_ugc_aweme_teen_albumfeed_ui_fragment_TeenAlbumFeedFragment$showLandscapeTailView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            List<TeenAlbumInfo> value = ((TeenAlbumTailFragmentVM) this.f12895t.getValue()).a.getValue();
            if (value != null) {
                C1307660k1Z c1307660k1Z2 = this.f12894O;
                if (c1307660k1Z2 != null) {
                    c1307660k1Z2.y.clear();
                    c1307660k1Z2.y.addAll(CollectionsKt___CollectionsKt.filterNotNull(value));
                    c1307660k1Z2.notifyDataSetChanged();
                }
                C1307660k1Z c1307660k1Z3 = this.f12894O;
                if (c1307660k1Z3 != null) {
                    c1307660k1Z3.LLLLLLLLLL();
                }
            }
        }
        if (this.W) {
            return;
        }
        ((ImageView) _$_findCachedViewById(R.id.z2q)).setVisibility(0);
        _$_findCachedViewById(R.id.z20).animate().alpha(1.0f).setDuration(240L).withStartAction(new Runnable() { // from class: X.0jzw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a._$_findCachedViewById(R.id.z20).setVisibility(0);
            }
        });
        C1306420jzZ.LJII(this.y, false, true);
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.x.getValue();
        if (teenFeedStatusVM != null) {
            teenFeedStatusVM.setLandscapeAlbumTailVis(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior
    public final void setFlashMobPanelShowing(boolean z) {
        this.T = z;
    }

    public final void MV(TeenAlbumInfo teenAlbumInfo) {
        String albumId = teenAlbumInfo.getAlbumId();
        String str = "";
        if (albumId == null) {
            albumId = "";
        }
        String title = teenAlbumInfo.getTitle();
        if (title != null) {
            str = title;
        }
        HashMap<String, String> extraMob = this.Q.a.getExtraMob();
        extraMob.put("album_id", albumId);
        extraMob.put("album_title", str);
        HashMap<String, String> map = this.S;
        if (map != null) {
            map.put("album_id", albumId);
            map.put("album_title", str);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.o.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.o.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.commonfeed.api.interfaces.ITeenFeedFragment
    public final void handlePageResume(boolean z) {
        TeenAlbumActivityVM teenAlbumActivityVMOV;
        Dialog dialog;
        TeenAlbumMorePortraitFragment teenAlbumMorePortraitFragment = this.I;
        if ((teenAlbumMorePortraitFragment == null || (dialog = teenAlbumMorePortraitFragment.getDialog()) == null || !dialog.isShowing()) && (teenAlbumActivityVMOV = OV()) != null && !teenAlbumActivityVMOV.h) {
            this.Q.handlePageResume(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAlbumCollectEvent(X.C09ET r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.teen.TeenAlbumInfo r0 = r4.LIZ
            java.lang.String r1 = r0.getAlbumId()
            com.ss.android.ugc.aweme.teen.TeenAlbumInfo r0 = r3.y
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.getAlbumId()
        L13:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.teen.TeenAlbumInfo r1 = r3.y
            if (r1 == 0) goto L26
            com.ss.android.ugc.aweme.teen.TeenAlbumInfo r0 = r4.LIZ
            java.lang.Integer r0 = r0.getCollectStatus()
            r1.setCollectStatus(r0)
        L26:
            X.0jzF r0 = r3.PV()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r0.x
            com.ss.android.ugc.aweme.teen.TeenAlbumInfo r0 = r4.LIZ
            java.lang.Integer r0 = r0.getCollectStatus()
            if (r0 == 0) goto L43
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L43
        L3b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r2.setValue(r0)
        L42:
            return
        L43:
            r1 = 0
            goto L3b
        L45:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment.onAlbumCollectEvent(X.09ET):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumPresenter teenAlbumPresenterRV = RV();
        String uid = event.getUid();
        boolean subscribe = event.getSubscribe();
        boolean block = event.getBlock();
        teenAlbumPresenterRV.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<Aweme> value = teenAlbumPresenterRV.LIZ().a.getValue();
        if (value != null) {
            for (Aweme aweme : value) {
                if (Intrinsics.areEqual(aweme.getAuthorUid(), uid)) {
                    if (subscribe) {
                        User author = aweme.getAuthor();
                        if (author != null) {
                            author.setMinorSubscribeStatus(1);
                        }
                    } else {
                        User author2 = aweme.getAuthor();
                        if (author2 != null) {
                            author2.setMinorSubscribeStatus(0);
                        }
                    }
                    if (block) {
                        User author3 = aweme.getAuthor();
                        if (author3 != null) {
                            author3.setMinorBlockStatus(1);
                        }
                    } else {
                        User author4 = aweme.getAuthor();
                        if (author4 != null) {
                            author4.setMinorBlockStatus(0);
                        }
                    }
                }
            }
        }
    }

    public final void cW(boolean z) {
        int state;
        Dialog dialog;
        InterfaceC1308480k2t interfaceC1308480k2t;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        this.K = false;
        this.L = 0;
        C1305840jyd c1305840jydSV = SV();
        if (c1305840jydSV != null && (interfaceC1308480k2t = c1305840jydSV.a) != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2t.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null) {
            state = playState.getState();
        } else {
            state = 0;
        }
        if (state <= 4) {
            this.N = true;
            TeenAlbumFeedViewHolder teenAlbumFeedViewHolderLIZJ = TV().LIZJ();
            if (teenAlbumFeedViewHolderLIZJ != null) {
                teenAlbumFeedViewHolderLIZJ.LJIL();
            }
            handlePagePause(false);
        } else {
            this.N = false;
        }
        TeenAlbumMorePortraitFragment teenAlbumMorePortraitFragment = this.I;
        if (teenAlbumMorePortraitFragment == null || (dialog = teenAlbumMorePortraitFragment.getDialog()) == null || !dialog.isShowing()) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.A;
            if (feedSwipeRefreshLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedRefreshLayout");
                feedSwipeRefreshLayout = null;
            }
            TeenAlbumMorePortraitFragment teenAlbumMorePortraitFragment2 = new TeenAlbumMorePortraitFragment(feedSwipeRefreshLayout.getHeight(), this.y, this.S);
            this.I = teenAlbumMorePortraitFragment2;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            teenAlbumMorePortraitFragment2.show(childFragmentManager, "TeenAlbumRecommend");
            TeenAlbumMorePortraitFragment teenAlbumMorePortraitFragment3 = this.I;
            if (teenAlbumMorePortraitFragment3 != null) {
                teenAlbumMorePortraitFragment3.setOnDismissCallback(new ALambdaS859S0100000_28(this, 669));
            }
        }
        C1306420jzZ.LJII(this.y, z, false);
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TeenAlbumInfo value;
        String string;
        Serializable serializable;
        HashMap map;
        String str;
        HashMap map2;
        MutableLiveData<TeenAlbumInfo> mutableLiveData;
        super.onCreate(bundle);
        TeenAlbumActivityVM teenAlbumActivityVMOV = OV();
        Serializable serializable2 = null;
        if (teenAlbumActivityVMOV != null && (mutableLiveData = teenAlbumActivityVMOV.b) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        this.y = value;
        Bundle arguments = getArguments();
        String str2 = "";
        if (arguments == null || (string = arguments.getString("enter_from", "")) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("mob_map");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof HashMap) || (map = (HashMap) serializable) == null) {
            map = new HashMap();
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable2 = arguments3.getSerializable("pass_through_mob_map");
        }
        if ((serializable2 instanceof HashMap) && (map2 = (HashMap) serializable2) != null) {
            if (this.S == null) {
                this.S = new HashMap<>();
            }
            HashMap<String, String> map3 = this.S;
            if (map3 != null) {
                map3.putAll(map2);
            }
            map.putAll(map2);
            map.remove("previous_page");
        }
        CharSequence charSequence = (CharSequence) map.get("enter_method");
        if (charSequence == null || charSequence.length() == 0) {
            int iHashCode = string.hashCode();
            if (iHashCode != -285180908) {
                if (iHashCode != 3277) {
                    if (iHashCode == 954925063 && string.equals("message")) {
                        str2 = "click_message";
                    }
                } else if (string.equals("h5")) {
                    str2 = "click_h5";
                }
            } else if (string.equals("sys_push_message")) {
                str2 = "click_push";
            }
            map.put("enter_method", str2);
        }
        TeenAlbumActivityVM teenAlbumActivityVMOV2 = OV();
        if (teenAlbumActivityVMOV2 != null && (str = teenAlbumActivityVMOV2.c) != null) {
            map.put("entrance_source", str);
        }
        map.put("is_in_album", ProfileManager.VERSION);
        TeenAlbumFeedPanel teenAlbumFeedPanel = this.Q;
        MobParams mobParams = new MobParams(string, map, new HashMap());
        teenAlbumFeedPanel.getClass();
        teenAlbumFeedPanel.a = mobParams;
        Bundle arguments4 = getArguments();
        if (arguments4 != null && arguments4.getBoolean("isFromBallSquare")) {
            C1304050jvk.LIZLLL = true;
        }
    }

    public final void YV(boolean z, boolean z2) {
        this.F = z;
        if (!NetworkUtils.isNetworkAvailable(UiExtKt.LJI())) {
            DmtToast.makeNeutralToast(UiExtKt.LJI(), UiExtKt.LJI().getString(R.string.__res_0x7f11891f)).show();
        }
        if (z && (!z2 || !NetworkUtils.isNetworkAvailable(UiExtKt.LJI()))) {
            NV(true, this.E);
        } else {
            NV(false, true);
        }
    }

    public final void NV(boolean z, boolean z2) {
        Aweme value;
        MutableLiveData<Aweme> mutableLiveData;
        this.H = z;
        int i = 0;
        if (z2) {
            if (!z) {
                this.E = false;
                i = 8;
            }
        } else if (isPortrait() || !z) {
            i = 8;
        }
        TeenLandscapeLoadingWidget teenLandscapeLoadingWidget = this.D;
        TeenLandscapeLoadingWidget teenLandscapeLoadingWidget2 = null;
        if (teenLandscapeLoadingWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedBufferingView");
            teenLandscapeLoadingWidget = null;
        }
        if (i != teenLandscapeLoadingWidget.getVisibility()) {
            TeenLandscapeLoadingWidget teenLandscapeLoadingWidget3 = this.D;
            if (teenLandscapeLoadingWidget3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedBufferingView");
                teenLandscapeLoadingWidget3 = null;
            }
            teenLandscapeLoadingWidget3.setVisibility(i);
        }
        if (!isPortrait()) {
            C1305840jyd c1305840jydSV = SV();
            if (c1305840jydSV != null && (mutableLiveData = c1305840jydSV.d) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (C1311660k81.LIZJ(value)) {
                TeenLandscapeLoadingWidget teenLandscapeLoadingWidget4 = this.D;
                if (teenLandscapeLoadingWidget4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedBufferingView");
                } else {
                    teenLandscapeLoadingWidget2 = teenLandscapeLoadingWidget4;
                }
                teenLandscapeLoadingWidget2.setVisibility(8);
            }
        }
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        TeenAlbumActivityVM teenAlbumActivityVMOV;
        LiveData<Pair<Integer, Boolean>> cleanModeEvent;
        MutableLiveData<TeenAlbumInfo> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Aweme> mutableLiveData3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SupportSeekBarFrameLayout supportSeekBarFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.A = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.B = (LoadMoreFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.C = dmtStatusView;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedStatusView");
            dmtStatusView = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        Context context = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(C12ZW.LIZLLL(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS40S0200000_28(dmtStatusView, this, 24));
        DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
        dmtDefaultView.setStatus(builder.build());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        builder2.title(R.string.__res_0x7f11b48d);
        builder2.desc(R.string.__res_0x7f11b489);
        builder2.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS40S0200000_28(dmtStatusView, this, 23));
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(dmtStatusView.getContext(), null);
        dmtDefaultView2.setStatus(builder2.build());
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d361e, (ViewGroup) null);
        View viewInflate2 = getLayoutInflater().inflate(R.layout.__res_0x7f0d361e, (ViewGroup) null);
        UiExtKt.LJIILL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.z67));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setEmptyView(viewInflate);
        builderCreateDefaultBuilder.LJII(viewInflate2);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        builderCreateDefaultBuilder.LJFF(dmtDefaultView2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.onColorModeChange(1);
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.D = (TeenLandscapeLoadingWidget) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.A;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedRefreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.setCanTouch(false);
        LoadMoreFrameLayout loadMoreFrameLayout = this.B;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedLoadMoreLayout");
            loadMoreFrameLayout = null;
        }
        loadMoreFrameLayout.setLoadMoreListener(new InterfaceC1658006Ul() { // from class: X.0jzy
            @Override // X.InterfaceC1658006Ul
            public final void onLoadMore() {
                this.LIZ.tryLoadMore();
            }
        });
        LoadMoreFrameLayout loadMoreFrameLayout2 = this.B;
        if (loadMoreFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedLoadMoreLayout");
            loadMoreFrameLayout2 = null;
        }
        loadMoreFrameLayout2.setGestureSlideUpListener(new InterfaceC1308300k2b() { // from class: X.0jzv
            @Override // X.InterfaceC1308300k2b
            public final void LIZIZ() {
                TeenAlbumFeedFragment teenAlbumFeedFragment = this.LIZ;
                teenAlbumFeedFragment.K = true;
                teenAlbumFeedFragment.L = 0;
            }

            @Override // X.InterfaceC1308300k2b
            public final void LIZ(int i) {
                TeenAlbumFeedFragment teenAlbumFeedFragment = this.LIZ;
                if (teenAlbumFeedFragment.K) {
                    int i2 = teenAlbumFeedFragment.L + i;
                    teenAlbumFeedFragment.L = i2;
                    if (i2 < (-teenAlbumFeedFragment.M)) {
                        teenAlbumFeedFragment.cW(true);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z2q), new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_P2P));
        _$_findCachedViewById(R.id.z20).setPadding(C853520XTn.LIZJ() + UnitUtils.dp2px(14), 0, 0, 0);
        this.Q.onViewCreated(view, bundle);
        C1304740jwr c1304740jwr = (C1304740jwr) this.r.getValue();
        if (c1304740jwr != null) {
            View view2 = getView();
            if (view2 instanceof SupportSeekBarFrameLayout) {
                supportSeekBarFrameLayout = (SupportSeekBarFrameLayout) view2;
            } else {
                supportSeekBarFrameLayout = null;
            }
            c1304740jwr.a = supportSeekBarFrameLayout;
        }
        C1304740jwr c1304740jwr2 = (C1304740jwr) this.r.getValue();
        if (c1304740jwr2 != null) {
            View view3 = getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.xm_);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            c1304740jwr2.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        C1304740jwr c1304740jwr3 = (C1304740jwr) this.r.getValue();
        if (c1304740jwr3 != null) {
            SeekBarType seekBarType = SeekBarType.ALBUM;
            Intrinsics.checkNotNullParameter(seekBarType, "<set-?>");
            c1304740jwr3.d = seekBarType;
        }
        PV().x.observe(getViewLifecycleOwner(), new C05O2(new ALambdaS912S0100000_28(this, 391)));
        PV().u.setValue(this.y);
        PV().u.observe(getViewLifecycleOwner(), new C05O2(new ALambdaS912S0100000_28(this, 392)));
        PV().d.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 110));
        PV().f.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 111));
        PV().e.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 112));
        PV().h.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 113));
        PV().j.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 114));
        PV().i.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 115));
        PV().q.observe(getViewLifecycleOwner(), new C05O2(new ALambdaS912S0100000_28(this, 393)));
        C1305840jyd c1305840jydSV = SV();
        if (c1305840jydSV != null && (mutableLiveData3 = c1305840jydSV.d) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 108));
        }
        TeenAlbumActivityVM teenAlbumActivityVMOV2 = OV();
        if (teenAlbumActivityVMOV2 != null && (mutableLiveData2 = teenAlbumActivityVMOV2.j) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 109));
        }
        TeenAlbumActivityVM teenAlbumActivityVMOV3 = OV();
        if (teenAlbumActivityVMOV3 != null && (mutableLiveData = teenAlbumActivityVMOV3.b) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C05O2(new ALambdaS912S0100000_28(this, 389)));
        }
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.w.getValue();
        if (teenFeedStatusVM != null && (cleanModeEvent = teenFeedStatusVM.getCleanModeEvent()) != null) {
            cleanModeEvent.observe(getViewLifecycleOwner(), new C05O2(new ALambdaS912S0100000_28(this, 390)));
        }
        DmtStatusView dmtStatusView3 = this.C;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedStatusView");
        } else {
            dmtStatusView2 = dmtStatusView3;
        }
        dmtStatusView2.showLoading();
        TeenAlbumActivityVM teenAlbumActivityVMOV4 = OV();
        if (teenAlbumActivityVMOV4 != null && teenAlbumActivityVMOV4.d && (teenAlbumActivityVMOV = OV()) != null) {
            teenAlbumActivityVMOV.Zk1();
        }
        C1305840jyd c1305840jydSV2 = SV();
        if (c1305840jydSV2 != null && (interfaceC1308480k2t = c1305840jydSV2.a) != null) {
            interfaceC1308480k2t.LIZ(this.V);
        }
        C23598096j.LIZ(this, new TeenAlbumFeedModule());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d361f, viewGroup, false);
    }
}
