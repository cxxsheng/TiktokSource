package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1043940dAD;
import X.C1691350u0Q;
import X.C1691750u14;
import X.C1691940u1N;
import X.C1691950u1O;
import X.C1692420u29;
import X.C1692470u2E;
import X.C1693090u3E;
import X.InterfaceC1659530tB6;
import X.InterfaceC202373140i;
import X.InterfaceC790590Ut4;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.AutoUnlockNextStatus;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.IaaAutoUnlockNextBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdChargePassiveUnlockConfig;
import com.ss.ugc.aweme.PassiveUnlockBtnConfig;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class IaaAutoUnlockNextBottomActionDelegate extends BaseBottomActionDelegate {
    public final C1691940u1N LJIIIIZZ;
    public final C1691950u1O LJIIIZ;
    public FragmentManager LJIIJ;
    public C1691750u14 LJIIJJI;
    public AutoUnlockNextStatus LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public final Lazy LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
    }

    public final BaseIaaBottomActionAbility LJIIIZ() {
        return (BaseIaaBottomActionAbility) this.LJIILLIIL.getValue();
    }

    public final CeWatchStatus LJIIL() {
        if (!C1693090u3E.LJFF(this.LIZLLL) && !C1693090u3E.LJJ(this.LIZLLL)) {
            return CeWatchStatus.FREE;
        }
        return CeWatchStatus.UNLOCK;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILIIL() {
        String eventType;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow", "homepage_playlet_stream", "playlet_center_page_stream", "homepage_familiar"}).contains(eventType) && this.LJIIL == AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
            LJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        String aid;
        Aweme aweme;
        Lifecycle lifecycle;
        LJIIIZ().LJIILLIIL();
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJIIIIZZ);
        }
        FragmentManager fragmentManager = this.LJIIJ;
        if (fragmentManager != null) {
            fragmentManager.removeFragmentOnAttachListener(this.LJIIIZ);
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        C1691750u14 c1691750u14 = this.LJIIJJI;
        if (c1691750u14 != null && (concurrentHashMap = c1691750u14.i) != null) {
            VideoItemParams videoItemParams = this.LJ;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            TypeIntrinsics.asMutableMap(concurrentHashMap).remove(aid);
        }
        this.LJIIJJI = null;
        this.LJIIJ = null;
        this.LJIILIIL = 0;
        this.LJIILJJIL = 0;
        this.LJIILL = 0;
        this.LJIIL = AutoUnlockNextStatus.NONE;
        super.LIZ();
    }

    public final void LJIL() {
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        if (this.LJIIL != AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
            return;
        }
        this.LJIIL = AutoUnlockNextStatus.CANCEL_AUTO_UNLOCK_NEXT;
        C1691750u14 c1691750u142 = this.LJIIJJI;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIJJI) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new IaaAutoUnlockNextBottomActionDelegate$tryMoveToCancelAutoUnlockNext$1(this, null), 3, null);
    }

    public final void LJIJJLI() throws Resources.NotFoundException {
        LifecycleCoroutineScope lifecycleScope;
        int i;
        boolean z;
        int i2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        LifecycleCoroutineScope lifecycleScope2;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig2;
        AutoUnlockNextStatus autoUnlockNextStatus = this.LJIIL;
        AutoUnlockNextStatus autoUnlockNextStatus2 = AutoUnlockNextStatus.NONE;
        if (autoUnlockNextStatus != autoUnlockNextStatus2 && autoUnlockNextStatus != AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
            return;
        }
        if (LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToAutoUnlockNext: delay, currentUnlockStatus=");
            sb.append(this.LJIIL);
            ALog.i("IaaAutoUnlockNextBottomActionDelegate", StringBuilderCache.release(sb));
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.LJIJJLI();
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return;
        }
        AutoUnlockNextStatus autoUnlockNextStatus3 = this.LJIIL;
        if (autoUnlockNextStatus3 == autoUnlockNextStatus2) {
            int i3 = this.LJIILIIL;
            Aweme aweme = this.LIZLLL;
            if (aweme != null && (adChargePassiveUnlockConfig2 = aweme.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig2 = adChargePassiveUnlockConfig2.broadcastBtnConfig) != null) {
                i = passiveUnlockBtnConfig2.btnShowFrequency;
            } else {
                i = 0;
            }
            if (i3 >= i) {
                z = true;
            } else {
                z = false;
            }
            if (aweme != null && (adChargePassiveUnlockConfig = aweme.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.broadcastBtnConfig) != null) {
                i2 = passiveUnlockBtnConfig.btnShowSecond;
            } else {
                i2 = 0;
            }
            this.LJIILJJIL = i2;
            this.LJIILL = i2;
            if (!z && i2 > 0) {
                this.LJIIL = AutoUnlockNextStatus.AUTO_UNLOCK_NEXT;
                this.LJIILIIL = i3 + 1;
                LifecycleOwner lifecycleOwnerLJ = LJ();
                if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new IaaAutoUnlockNextBottomActionDelegate$tryMoveToAutoUnlockNext$2(this, null), 3, null);
                }
                C1691750u14 c1691750u142 = this.LJIIJJI;
                if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (c1691750u14 = this.LJIIJJI) != null && (mutableLiveData2 = c1691750u14.b) != null) {
                    mutableLiveData2.postValue(Boolean.TRUE);
                }
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.a.LJIJJLI();
                    }
                }, 1000L);
                LJIIIZ().LJIIIIZZ(LJIIL());
                C1691350u0Q c1691350u0Q = new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIL(), CePaidEntrance.AUTO_UNLOCK_NEXT_BUTTON, true);
                LJIIIZ().LJIIJJI(c1691350u0Q);
                VideoItemParams videoItemParams = this.LJ;
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
                    int currentPosition = interfaceC1659530tB6.feedDataContext().getCurrentPosition();
                    List<Aweme> listV3 = interfaceC1659530tB6.feedDataContext().v3();
                    int i4 = currentPosition + 1;
                    if (i4 < listV3.size()) {
                        PreloadAdUtils.LJ(interfaceC1659530tB6, listV3.get(i4), c1691350u0Q);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (autoUnlockNextStatus3 == AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
            int i5 = this.LJIILJJIL - 1;
            this.LJIILJJIL = i5;
            if (i5 > 0) {
                LifecycleOwner lifecycleOwnerLJ2 = LJ();
                if (lifecycleOwnerLJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new IaaAutoUnlockNextBottomActionDelegate$tryMoveToAutoUnlockNext$5(this, null), 3, null);
                }
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.a.LJIJJLI();
                    }
                }, 1000L);
                return;
            }
            BaseIaaBottomActionAbility.LJIIIZ(LJIIIZ(), new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIIL(), CePaidEntrance.AUTO_UNLOCK_NEXT_BUTTON, true), CeButtonClickType.AUTO, null, 4);
            LJJ(true);
        }
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1 && this.LJIIL == AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
            LJIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u1N] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0u1O] */
    public IaaAutoUnlockNextBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIIIZZ = new ByteXGenericLifecycleObserver() { // from class: X.0u1N
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                IaaAutoUnlockNextBottomActionDelegate iaaAutoUnlockNextBottomActionDelegate = this.a;
                if (iaaAutoUnlockNextBottomActionDelegate.LJIIL == AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
                    iaaAutoUnlockNextBottomActionDelegate.LJIL();
                }
            }
        };
        this.LJIIIZ = new InterfaceC790590Ut4() { // from class: X.0u1O
            @Override // X.InterfaceC790590Ut4
            public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
                Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (!(fragment instanceof InterfaceC1056080dTn)) {
                    IaaAutoUnlockNextBottomActionDelegate iaaAutoUnlockNextBottomActionDelegate = this.a;
                    if (iaaAutoUnlockNextBottomActionDelegate.LJIIL == AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
                        iaaAutoUnlockNextBottomActionDelegate.LJIL();
                    }
                }
            }
        };
        this.LJIIL = AutoUnlockNextStatus.NONE;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 746));
    }

    public final void LJJ(final boolean z) throws Resources.NotFoundException {
        BaseListFragmentPanel baseListFragmentPanel;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        String aid;
        List<Aweme> items;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIL != AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
            return;
        }
        if (LJIIIIZZ() && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToWaitForNextAds: delay, currentUnlockStatus=");
            sb.append(this.LJIIL);
            ALog.i("IaaAutoUnlockNextBottomActionDelegate", StringBuilderCache.release(sb));
            this.LJI.postDelayed(new Runnable() { // from class: X.0cvK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.LJJ(z);
                }
            }, PlayletInnerFpsOptExperiment.LIZ());
            return;
        }
        this.LJIIL = AutoUnlockNextStatus.WAIT_FOR_NEXT_ADS;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        Aweme aweme = null;
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new IaaAutoUnlockNextBottomActionDelegate$tryMoveToWaitForNextAds$2(this, null), 3, null);
        }
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && baseListFragmentPanel.getAdapter().getCount() - 1 > baseListFragmentPanel.getCurIndex()) {
                C1691750u14 c1691750u14 = this.LJIIJJI;
                if (c1691750u14 != null) {
                    c1691750u14.d = MapsKt__MapsKt.mapOf(TuplesKt.to("pre_watch_status", LJIIL().name()), TuplesKt.to("pre_total", String.valueOf(this.LJIILL)));
                }
                baseListFragmentPanel.getViewPager().setCanTouch(false);
                baseListFragmentPanel.getViewPager().setDisableScroll(true);
                InterfaceC202373140i adapter = baseListFragmentPanel.getAdapter();
                if (adapter != null && (items = adapter.getItems()) != null) {
                    aweme = items.get(baseListFragmentPanel.getViewPager().getCurrentItem() + 1);
                }
                if (aweme != null) {
                    aweme.setPlaySlideMethod("up_slide");
                }
                C1691750u14 c1691750u142 = this.LJIIJJI;
                if (c1691750u142 != null && (concurrentHashMap = c1691750u142.i) != null) {
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    concurrentHashMap.put(aid, Boolean.TRUE);
                }
                C1691750u14 c1691750u143 = this.LJIIJJI;
                if (c1691750u143 != null) {
                    c1691750u143.l = true;
                }
                MobTrackerChain.Companion.LIZIZ(videoItemParams.getEventType(), "play_video_method", "up_slide");
                C1692420u29 c1692420u29 = PlayletInnerFpsOptExperiment.LIZ;
                if (Intrinsics.areEqual(videoItemParams.getEventType(), "playlet") && PlayletInnerFpsOptExperiment.LIZIZ().LJ()) {
                    if (!PlayletInnerFpsOptExperiment.LIZIZ().LJIIIIZZ()) {
                        baseListFragmentPanel.getViewPager().setCurrentItemWithDefaultVelocityOpt(baseListFragmentPanel.getViewPager().getCurrentItem() + 1);
                        return;
                    } else {
                        baseListFragmentPanel.getViewPager().LJJJ(baseListFragmentPanel.getViewPager().getCurrentItem() + 1);
                        return;
                    }
                }
                baseListFragmentPanel.getViewPager().LJJIL(baseListFragmentPanel.getViewPager().getCurrentItem() + 1, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
        String str;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        if (this.LJIIL == AutoUnlockNextStatus.AUTO_UNLOCK_NEXT) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 68));
            }
            if (duxTextView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIILJJIL);
                Aweme aweme = this.LIZLLL;
                if (aweme == null || (adChargePassiveUnlockConfig = aweme.adChargePassiveUnlockConfig) == null || (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.broadcastBtnConfig) == null || (str = passiveUnlockBtnConfig.btnText) == null) {
                    str = "秒后解锁下一集";
                }
                sb.append(str);
                duxTextView2.setText(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS37S0200000_24(this, duxTextView2, 69));
            }
        }
        if (this.LJIIL == AutoUnlockNextStatus.WAIT_FOR_NEXT_ADS) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(duxTextView, 3320));
            }
            if (duxTextView2 != null) {
                duxTextView2.setText("即将进入广告");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(duxTextView2, 3321));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJJ(FeedPlayProgressParam param, String str) throws Resources.NotFoundException {
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        VideoItemParams videoItemParams;
        BaseListFragmentPanel baseListFragmentPanel;
        Aweme item;
        String eventType;
        boolean z;
        int i;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        Aweme aweme;
        String seriesId;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        String eventType2;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedParam feedParamP2;
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.LJIIL != AutoUnlockNextStatus.NONE) {
            return;
        }
        Aweme aweme2 = this.LIZLLL;
        String seriesId2 = null;
        if (aweme2 != null && (adChargePassiveUnlockConfig = aweme2.adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig.broadcastBtnConfig != null && (videoItemParams = this.LJ) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB63 = videoItemParams.mFeedContext;
            if (!(interfaceC1659530tB63 instanceof BaseListFragmentPanel) || (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB63) == null || (item = baseListFragmentPanel.getAdapter().getItem(baseListFragmentPanel.getCurIndex() + 1)) == null || !item.isSeriesAweme() || !C1692470u2E.LJFF(item)) {
                return;
            }
            VideoItemParams videoItemParams2 = this.LJ;
            String str2 = "";
            if (videoItemParams2 == null || (interfaceC1659530tB62 = videoItemParams2.mFeedContext) == null || (feedParamP2 = interfaceC1659530tB62.getFeedParamP()) == null || (eventType = feedParamP2.getEventType()) == null) {
                eventType = "";
            }
            boolean zAreEqual = Intrinsics.areEqual(eventType, "others_homepage");
            VideoItemParams videoItemParams3 = this.LJ;
            if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null && (eventType2 = feedParamP.getEventType()) != null) {
                str2 = eventType2;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(str2, "playlet");
            String seriesId3 = item.getSeriesId();
            Aweme aweme3 = this.LIZLLL;
            if (aweme3 != null) {
                seriesId2 = aweme3.getSeriesId();
            }
            if (Intrinsics.areEqual(seriesId3, seriesId2) && (aweme = this.LIZLLL) != null && (seriesId = aweme.getSeriesId()) != null && StringExtKt.isNotNullOrEmpty(seriesId)) {
                z = true;
            } else {
                z = false;
            }
            if (zAreEqual || (zAreEqual2 && z)) {
                long jLIZLLL = param.LIZLLL();
                Aweme aweme4 = this.LIZLLL;
                if (aweme4 != null && (adChargePassiveUnlockConfig2 = aweme4.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig2.broadcastBtnConfig) != null) {
                    i = passiveUnlockBtnConfig.btnShowSecond;
                } else {
                    i = 0;
                }
                long j = jLIZLLL - ((i + 1) * 1000);
                long j2 = 1000 + j;
                long jLJ = param.LJ();
                if (j <= jLJ && jLJ < j2) {
                    LJIJJLI();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Lifecycle lifecycle;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        this.LJIILIIL = 0;
        this.LJIILJJIL = 0;
        this.LJIILL = 0;
        this.LJIIL = AutoUnlockNextStatus.NONE;
        C1691750u14 c1691750u14 = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJIIJJI = c1691750u14;
        if (c1691750u14 != null && (mutableLiveData = c1691750u14.b) != null) {
            mutableLiveData.postValue(Boolean.FALSE);
        }
        FragmentManager supportFragmentManager = qContext.activity().getSupportFragmentManager();
        this.LJIIJ = supportFragmentManager;
        if (supportFragmentManager != null) {
            supportFragmentManager.addFragmentOnAttachListener(this.LJIIIZ);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.addObserver(this.LJIIIIZZ);
        }
        LJIIIZ().LIZIZ(qContext, videoItemParams, aweme);
    }
}
