package com.ss.android.ugc.aweme.teen.recommendfeed.ui;

import X.AbstractC1306010jyu;
import X.C02HC;
import X.C0XUE;
import X.C1239470iFa;
import X.C1298460jmj;
import X.C1300120jpP;
import X.C1304050jvk;
import X.C1304530jwW;
import X.C1304540jwX;
import X.C1304650jwi;
import X.C1304680jwl;
import X.C1305840jyd;
import X.C1308860k3V;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1317004yr;
import X.C951940alp;
import X.InterfaceC1304690jwm;
import X.InterfaceC1305120jxT;
import X.InterfaceC1306000jyt;
import X.InterfaceC1403770mWa;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.player.ab.abs.TeenPlayerEnableSurfaceViewExp;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.TeenLaunchMobOpt;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenNotifyAutoPlayNextAweme;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenNotifyLastAwemeInListEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenPhotosViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenVideoPlayerManager;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.event.TeenRequestRefreshFeedEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.recommendfeed.channel.TeenRecommendChannelExploreMorePopoverShowComponent;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class TeenRecommendFeedFragment extends AbstractC1306010jyu {
    public final Lazy A;
    public FeedSwipeRefreshLayout B;
    public LoadMoreFrameLayout C;
    public DmtStatusView D;
    public final C951940alp E;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12999t;
    public final Lazy u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final C1304680jwl z;

    @Override // X.AbstractC1306010jyu
    public String FV() {
        return "homepage_recommend";
    }

    public int getPanelType() {
        return 0;
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/recommendfeed/ui/TeenRecommendFeedFragment";
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenRecommendFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public InterfaceC1305120jxT TV() {
        return this.z;
    }

    @Override // X.InterfaceC1306040jyx
    public final C1305840jyd Dp() {
        return SV();
    }

    @Override // X.AbstractC1306010jyu
    public final TeenBaseFeedPanel HV() {
        return RV();
    }

    @Override // X.InterfaceC1306040jyx
    public final C1304650jwi getFeedVM() {
        return OV();
    }

    public InterfaceC1304690jwm NV() {
        return (InterfaceC1304690jwm) this.u.getValue();
    }

    public final C1304650jwi OV() {
        return (C1304650jwi) this.p.getValue();
    }

    public final MainPageDataViewModel PV() {
        return (MainPageDataViewModel) this.q.getValue();
    }

    public final TeenBaseFeedPanel RV() {
        return (TeenBaseFeedPanel) this.A.getValue();
    }

    public final C1305840jyd SV() {
        return (C1305840jyd) this.o.getValue();
    }

    public final DmtStatusView getStatusView() {
        DmtStatusView dmtStatusView = this.D;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    public String getSubScene() {
        if (TeenFeedChannelSelectActivityVMKt.isRecommendChannel((TeenFeedChannelSelectActivityVM) this.f12999t.getValue())) {
            return "Recommend";
        }
        return "RecommendChannel";
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        List<InterfaceC1305120jxT> list;
        NV().onDestroy();
        super.onDestroyView();
        InterfaceC1305120jxT interfaceC1305120jxTTV = TV();
        if (interfaceC1305120jxTTV != null && (list = this.f) != null) {
            ((ArrayList) list).remove(interfaceC1305120jxTTV);
        }
    }

    @Override // X.AbstractC1306010jyu
    public final void JV() {
        IV();
        if (getPanelType() == 0 && !TeenLaunchSessionManager.LIZ.isChangeEnterTeenMode()) {
            NV().LIZJ(false);
        } else {
            NV().LIZ(false, false);
        }
        KV();
    }

    public final void MV() {
        int iIntValue;
        List<Aweme> value = OV().a.getValue();
        if (value != null) {
            int size = value.size();
            Integer value2 = OV().l.getValue();
            if (value2 != null && (iIntValue = value2.intValue()) < size - 1) {
                MutableLiveData<Boolean> mutableLiveData = C1308860k3V.LIZ;
                int i = iIntValue + 1;
                C1308860k3V.LIZIZ = i;
                OV().n.setValue(Integer.valueOf(i));
            }
        }
    }

    public final void UV() {
        C1304530jwW c1304530jwW;
        String str;
        this.v = false;
        C1304540jwX c1304540jwX = (C1304540jwX) this.r.getValue();
        List listSplit$default = null;
        if (c1304540jwX != null) {
            c1304540jwX.a = c1304540jwX.b;
            c1304540jwX.b = null;
        }
        C1304540jwX c1304540jwX2 = (C1304540jwX) this.r.getValue();
        if (c1304540jwX2 != null && (c1304530jwW = c1304540jwX2.a) != null && (str = c1304530jwW.LIZ) != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        C02HC.LIZIZ(listSplit$default);
        WV(this, false, true, 1);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(0, RV());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenRecommendChannelExploreMorePopoverShowComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenBaseFragmentComponent() { // from class: X.0jwk
            public final Lazy b = LLFZ(TeenFeedChannelSelectActivityVM.class);

            @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
            public final void LLIIJLIL() {
                TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.b.getValue();
                if (teenFeedChannelSelectActivityVM != null) {
                    LLIILZL(teenFeedChannelSelectActivityVM.getSelectChannel(), new ALambdaS912S0100000_28(this, 543));
                }
            }
        });
        return sparseArrayRegisterComponents;
    }

    public final void tryLoadMore() {
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11891f)).show();
        } else {
            NV().loadMore(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0jwl] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0alp] */
    public TeenRecommendFeedFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 883));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 877));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 880));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 881));
        this.s = C0XUE.LIZJ(HomePageTabActivityVM.class, new ALambdaS859S0100000_28(this, 878));
        this.f12999t = C0XUE.LIZJ(TeenFeedChannelSelectActivityVM.class, new ALambdaS859S0100000_28(this, 875));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 876));
        this.z = new InterfaceC1305120jxT() { // from class: X.0jwl
            @Override // X.InterfaceC1305120jxT
            public final void S2(boolean z) {
                if (z) {
                    TeenRecommendFeedFragment teenRecommendFeedFragment = this.a;
                    if (teenRecommendFeedFragment.v) {
                        teenRecommendFeedFragment.UV();
                    }
                    if (this.a.getPanelType() == 0) {
                        TeenRecommendFeedFragment teenRecommendFeedFragment2 = this.a;
                        if (teenRecommendFeedFragment2.x) {
                            TeenRecommendFeedFragment.WV(teenRecommendFeedFragment2, false, false, 3);
                            this.a.x = false;
                        }
                    }
                }
            }
        };
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        this.E = new OnUIPlayListener() { // from class: X.0alp
            public String a;

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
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
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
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
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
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
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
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
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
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
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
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
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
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
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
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
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                MutableLiveData<Aweme> mutableLiveData;
                Aweme value;
                List<ImageUrlStruct> list;
                C1305840jyd c1305840jydSV = this.b.SV();
                if (c1305840jydSV != null && (mutableLiveData = c1305840jydSV.d) != null && (value = mutableLiveData.getValue()) != null && value.getAwemeType() == 68 && (list = value.images) != null && list.size() > 1) {
                    return;
                }
                this.b.MV();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                List<Aweme> value;
                if (!Intrinsics.areEqual(this.a, str) && (value = this.b.OV().a.getValue()) != null) {
                    int size = value.size();
                    Integer value2 = this.b.OV().l.getValue();
                    if (value2 != null) {
                        if (value2.intValue() == size - 1) {
                            EventBusWrapper.post(new TeenNotifyLastAwemeInListEvent(true));
                        } else {
                            EventBusWrapper.post(new TeenNotifyLastAwemeInListEvent(false));
                        }
                        this.a = str;
                    }
                }
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void observeContentPreferenceChangedEvent(TeenRequestRefreshFeedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getPanelType() == 0 && this.d) {
            WV(this, false, false, 3);
            this.x = false;
        } else {
            this.x = true;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NV().LIZIZ(event.getUid(), event.getSubscribe(), event.getBlock());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handelAutoPlayNextAweme(TeenNotifyAutoPlayNextAweme event) {
        String aid;
        MutableLiveData<Aweme> mutableLiveData;
        Aweme value;
        Intrinsics.checkNotNullParameter(event, "event");
        String aid2 = event.getAid();
        C1305840jyd c1305840jydSV = SV();
        if (c1305840jydSV != null && (mutableLiveData = c1305840jydSV.d) != null && (value = mutableLiveData.getValue()) != null) {
            aid = value.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid)) {
            return;
        }
        MV();
    }

    public final void VV(boolean z) {
        final TeenFeedViewHolder teenFeedViewHolder;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = RV().LLIIIL();
        if ((interfaceC1306000jytLLIIIL instanceof TeenFeedViewHolder) && (teenFeedViewHolder = (TeenFeedViewHolder) interfaceC1306000jytLLIIIL) != null && ((Number) TeenPlayerEnableSurfaceViewExp.LIZ.getValue()).intValue() != 2 && !(teenFeedViewHolder instanceof TeenPhotosViewHolder)) {
            TeenVideoPlayerManager teenVideoPlayerManager = teenFeedViewHolder.A;
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = teenVideoPlayerManager.d;
            if ((videoSurfaceHolderImpl2 != null && videoSurfaceHolderImpl2.LIZIZ() == 1) || ((videoSurfaceHolderImpl = teenVideoPlayerManager.d) != null && videoSurfaceHolderImpl.LIZIZ() == 2)) {
                if (z) {
                    FrameLayout frameLayout = teenFeedViewHolder.j;
                    if ((frameLayout instanceof ViewGroup) && frameLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(0);
                        return;
                    }
                    return;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TeenFeedViewHolder_stateChangedByTopTab");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0jwj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                        FrameLayout frameLayout2 = teenFeedViewHolder.j;
                        if ((frameLayout2 instanceof ViewGroup) && frameLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout2, 0)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setVisibility(4);
                        }
                    }
                }, 100L);
            }
        }
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.commonfeed.api.interfaces.ITeenFeedFragment
    public final void handlePageResume(boolean z) {
        String str;
        String authorUid;
        String aid;
        String first;
        MutableLiveData<Aweme> mutableLiveData;
        Aweme value;
        C1305840jyd c1305840jydSV;
        MutableLiveData<Aweme> mutableLiveData2;
        Aweme value2;
        String aid2;
        Aweme aweme;
        if (this.d) {
            RV().handlePageResume(z);
            FragmentActivity activity = getActivity();
            String second = null;
            if (activity != null && (c1305840jydSV = SV()) != null && (mutableLiveData2 = c1305840jydSV.d) != null && (value2 = mutableLiveData2.getValue()) != null) {
                ScrollSwitchViewModel.Companion companion = ScrollSwitchViewModel.Companion;
                Object awemeInfo = companion.get(activity).getAwemeInfo();
                if ((awemeInfo instanceof Aweme) && (aweme = (Aweme) awemeInfo) != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                if (!Intrinsics.areEqual(aid2, value2.getAid())) {
                    companion.get(activity).setAwemeInfo(value2);
                }
            }
            if (C1304050jvk.LIZ) {
                C1304050jvk.LIZ = false;
                if (getPanelType() == 0) {
                    str = "enter_homepage_hot";
                } else {
                    str = "enter_homepage_follow";
                }
                C1305840jyd c1305840jydSV2 = SV();
                if (c1305840jydSV2 != null && (mutableLiveData = c1305840jydSV2.d) != null && (value = mutableLiveData.getValue()) != null) {
                    aid = value.getAid();
                    authorUid = value.getAuthorUid();
                } else {
                    authorUid = null;
                    aid = null;
                }
                Pair<String, String> pair = C1304050jvk.LIZIZ;
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", first);
                if (pair != null) {
                    second = pair.getSecond();
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", second);
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent(str, mapBuilder);
            }
        }
    }

    public void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        Context context = statusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4187));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtDefaultView dmtDefaultView = new DmtDefaultView(statusView.getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        View dmtLoadingLayout = new DmtLoadingLayout(statusView.getContext());
        dmtLoadingLayout.setBackground(ContextCompat.getDrawable(statusView.getContext(), R.drawable.__res_0x7f085d99));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f112b49);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        builderCreateDefaultBuilder.LJIIIZ(dmtLoadingLayout);
        statusView.setBuilder(builderCreateDefaultBuilder);
        statusView.onColorModeChange(1);
        statusView.setUseScreenHeight((int) UIUtils.dip2Px(statusView.getContext(), 52.0f));
        statusView.setForceDarkTheme(Boolean.TRUE);
    }

    @Override // X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        HomePageTabActivityVM homePageTabActivityVM;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent;
        MutableLiveData<Integer> homePageTopTabPosChangedEvent;
        LiveData<String> repeatClickTab;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(this, "<this>");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            long j = C1300120jpP.LIZ(activity).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSession teenLaunchSessionLIZLLL = TeenLaunchSessionManager.LIZLLL(j);
            if (TeenLaunchMobOpt.INSTANCE.isEnable() && ((teenLaunchSessionLIZLLL == null || teenLaunchSessionLIZLLL.LIZIZ() == null) && !Intrinsics.areEqual(HomePageTabActivityVM.Companion.getLatestRecommendIsC2(), Boolean.TRUE) && teenLaunchSessionLIZLLL != null)) {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", "recommend_feed");
            }
            TeenLaunchSessionManager.LJFF(j, "section_fragment_teen_recommend_view_created");
        }
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.B = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.C = (LoadMoreFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.D = dmtStatusView;
        boolean z = C1239470iFa.LIZ;
        C1239470iFa.LIZJ(new ALambdaS553S0200000_28(this, view, 89));
        SparseArray<InterfaceC1403770mWa> components = getComponents();
        Intrinsics.checkNotNullExpressionValue(components, "getComponents(...)");
        ModelExtKt.LJ(components, new ALambdaS501S0200000_28(view, bundle, 97));
        NV().onViewCreated(view);
        OV().e.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 210));
        OV().d.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 211));
        OV().i.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 212));
        MainPageDataViewModel mainPageDataViewModelPV = PV();
        if (mainPageDataViewModelPV != null && (repeatClickTab = mainPageDataViewModelPV.getRepeatClickTab()) != null) {
            repeatClickTab.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 213));
        }
        HomePageTabActivityVM homePageTabActivityVM2 = (HomePageTabActivityVM) this.s.getValue();
        if (homePageTabActivityVM2 != null && (homePageTopTabPosChangedEvent = homePageTabActivityVM2.getHomePageTopTabPosChangedEvent()) != null) {
            homePageTopTabPosChangedEvent.observe(getViewLifecycleOwner(), new C1317004yr(new ALambdaS912S0100000_28(this, 565)));
        }
        if (getPanelType() == 0) {
            OV().o.observe(getViewLifecycleOwner(), new C1317004yr(new ALambdaS912S0100000_28(this, 566)));
            if (TeenC2RecommendExp.INSTANCE.getEnable() && (homePageTabActivityVM = (HomePageTabActivityVM) this.s.getValue()) != null && (recommendC2SelectedEvent = homePageTabActivityVM.getRecommendC2SelectedEvent()) != null) {
                recommendC2SelectedEvent.observe(getViewLifecycleOwner(), new C1317004yr(new ALambdaS912S0100000_28(this, 567)));
            }
            TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.f12999t.getValue();
            if (teenFeedChannelSelectActivityVM != null) {
                C0XUE.LIZ(this, teenFeedChannelSelectActivityVM.getSelectChannel(), new ALambdaS912S0100000_28(this, 569));
            }
        }
        if (TeenEnableAutoPlayExperiment.LIZJ) {
            C1308860k3V.LIZ.observe(getViewLifecycleOwner(), new C1317004yr(new ALambdaS912S0100000_28(this, 568)));
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 879), AFLambdaS326S0000000_28.get$arr$(628));
        uV(TV());
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            long j2 = C1300120jpP.LIZ(activity2).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LIZIZ(j2, "section_fragment_teen_recommend_view_created");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ITeenHomepageService iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class));
        if (iTeenHomepageService != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = iTeenHomepageService.LIZIZ(fragmentActivityRequireActivity, R.layout.__res_0x7f0d3648, "TeenRecommendFeedNitaView");
            if (viewLIZIZ != null) {
                return viewLIZIZ;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3648, viewGroup, false);
    }

    public static void WV(TeenRecommendFeedFragment teenRecommendFeedFragment, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = null;
        if (!NetworkUtils.isNetworkAvailable(teenRecommendFeedFragment.getActivity())) {
            DmtToast.makeNeutralToast(teenRecommendFeedFragment.getActivity(), teenRecommendFeedFragment.getString(R.string.__res_0x7f11891f)).show();
            FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = teenRecommendFeedFragment.B;
            if (feedSwipeRefreshLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                feedSwipeRefreshLayout2 = null;
            }
            if (feedSwipeRefreshLayout2.isRefreshing()) {
                FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = teenRecommendFeedFragment.B;
                if (feedSwipeRefreshLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                } else {
                    feedSwipeRefreshLayout = feedSwipeRefreshLayout3;
                }
                feedSwipeRefreshLayout.setRefreshing(false);
                teenRecommendFeedFragment.OV().b.setValue(Boolean.FALSE);
            }
            MainPageDataViewModel mainPageDataViewModelPV = teenRecommendFeedFragment.PV();
            if (mainPageDataViewModelPV != null) {
                mainPageDataViewModelPV.refreshTabEnd("TEEN_TAB_HOME");
                return;
            }
            return;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout4 = teenRecommendFeedFragment.B;
        if (feedSwipeRefreshLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout4 = null;
        }
        if (!feedSwipeRefreshLayout4.isRefreshing()) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout5 = teenRecommendFeedFragment.B;
            if (feedSwipeRefreshLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            } else {
                feedSwipeRefreshLayout = feedSwipeRefreshLayout5;
            }
            feedSwipeRefreshLayout.setRefreshing(true);
            teenRecommendFeedFragment.OV().b.setValue(Boolean.TRUE);
        }
        teenRecommendFeedFragment.NV().LIZ(false, z2);
        if (!z) {
            return;
        }
        C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
        c1311270k7OLJFF.LIZIZ = "Feed";
        String subScene = teenRecommendFeedFragment.getSubScene();
        Intrinsics.checkNotNullParameter(subScene, "<set-?>");
        c1311270k7OLJFF.LIZJ = subScene;
        c1311270k7OLJFF.LJIIJJI = 1;
        teenRecommendFeedFragment.k = c1311270k7OLJFF.LIZ;
        teenRecommendFeedFragment.KV();
    }
}
