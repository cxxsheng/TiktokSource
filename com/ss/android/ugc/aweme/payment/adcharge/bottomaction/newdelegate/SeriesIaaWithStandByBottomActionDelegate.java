package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.AbstractC1691150u06;
import X.C03O8;
import X.C1043940dAD;
import X.C1684710tpi;
import X.C1690790tzW;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1691420u0X;
import X.C1691750u14;
import X.C1691970u1Q;
import X.C1692040u1X;
import X.C1692470u2E;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1697090u9g;
import X.C960800b07;
import X.InterfaceC1659530tB6;
import X.InterfaceC1691260u0H;
import X.InterfaceC790590Ut4;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0200000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.SeriesFeedAds2BtnDisableUtils;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability.BaseIaaBottomActionAbility;
import com.ss.android.ugc.aweme.payment.experiment.FeedAdsPaymentBlockCardSettings;
import com.ss.android.ugc.aweme.payment.experiment.FeedAutoUnlockWithSmartExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAASlideAndPassiveFix;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayForceAutoUnlockCurrentTest;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentUICombineType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import com.ss.android.ugc.aweme.smart.FeedSmartAutoUnlockService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdChargePassiveUnlockConfig;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PassiveUnlockBtnConfig;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class SeriesIaaWithStandByBottomActionDelegate extends BaseBottomActionDelegate implements InterfaceC1691260u0H {
    public CeWatchStatus LJIIIIZZ;
    public SeriesIaaWithStandByBottomActionDelegateStatus LJIIIZ;
    public C1691750u14 LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final C1692040u1X LJIILIIL;
    public final C1691970u1Q LJIILJJIL;
    public FragmentManager LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;

    @Override // X.InterfaceC1691260u0H
    public final void LIZIZ() {
        LJJII(false, true);
    }

    public final CeButtonStatus LJIIIZ() {
        if (this.LJIIIZ == SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT) {
            return CeButtonStatus.TRANSPARENT;
        }
        return CeButtonStatus.EMPHASIZE;
    }

    public final BaseIaaBottomActionAbility LJIL() {
        return (BaseIaaBottomActionAbility) this.LJIIJJI.getValue();
    }

    public final void LJJ() {
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = this.LJIIIZ;
        if (seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT && seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            return;
        }
        LJJII(false, false);
    }

    public final CeWatchStatus LJIJJLI() {
        Aweme aweme;
        PreviewConfig previewConfigLIZ;
        if (this.LJIIIIZZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLIZ = C1693090u3E.LIZ(aweme)) != null && previewConfigLIZ.isPreview) {
            return CeWatchStatus.TRY;
        }
        return this.LJIIIIZZ;
    }

    public final EntertainmentButtonInfo LJIIL() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Aweme aweme = this.LIZLLL;
        Object obj = null;
        if (aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((EntertainmentButtonInfo) next).combineType == EntertainmentUICombineType.STANDBY_MODE.getValue()) {
                obj = next;
                break;
            }
        }
        return (EntertainmentButtonInfo) obj;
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
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow", "homepage_playlet_stream", "playlet_center_page_stream", "homepage_familiar"}).contains(eventType)) {
            LJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycle = lifecycleOwnerLJ.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJIILIIL);
        }
        FragmentManager fragmentManager = this.LJIILL;
        if (fragmentManager != null) {
            fragmentManager.removeFragmentOnAttachListener(this.LJIILJJIL);
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        this.LJIILL = null;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0;
        this.LJIJ = 0;
        LJJI(SeriesIaaWithStandByBottomActionDelegateStatus.NONE);
        this.LJIIIIZZ = CeWatchStatus.NO_TRY;
        LJIL().LJIILLIIL();
        AbstractC1691150u06 abstractC1691150u06 = (AbstractC1691150u06) this.LJIIL.getValue();
        abstractC1691150u06.b = null;
        abstractC1691150u06.c = null;
        abstractC1691150u06.d = null;
        super.LIZ();
    }

    @Override // X.InterfaceC1691260u0H
    public final void LIZLLL() {
        String str;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        String aid;
        if (this.LJIIIZ == SeriesIaaWithStandByBottomActionDelegateStatus.NONE) {
            if (!LJJIIJ()) {
                LJJIIJZLJL();
            }
            SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = this.LJIIIZ;
            if (seriesIaaWithStandByBottomActionDelegateStatus == SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT) {
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1l
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIIJZLJL();
                    }
                }, 1000L);
                return;
            } else {
                if (seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT || !this.LJIJI || C1693090u3E.LJ(this.LIZLLL) || FeedAdsPaymentBlockCardSettings.LIZ() == 0) {
                    return;
                }
                this.LJI.postDelayed(new Runnable() { // from class: X.0u1m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIFFI();
                    }
                }, 1000L);
                return;
            }
        }
        if (this.LJIJI) {
            C1691750u14 c1691750u14 = this.LJIIJ;
            String aid2 = null;
            if (c1691750u14 != null) {
                str = c1691750u14.j;
            } else {
                str = null;
            }
            Aweme aweme = this.LIZLLL;
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (!Intrinsics.areEqual(str, aid2)) {
                C1691750u14 c1691750u142 = this.LJIIJ;
                if (c1691750u142 == null || (concurrentHashMap = c1691750u142.i) == null) {
                    return;
                }
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                if (!Intrinsics.areEqual(concurrentHashMap.get(aid), Boolean.TRUE)) {
                    return;
                }
            }
        }
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus2 = this.LJIIIZ;
        if (seriesIaaWithStandByBottomActionDelegateStatus2 != SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT && seriesIaaWithStandByBottomActionDelegateStatus2 != SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) {
            return;
        }
        LJJII(false, true);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        String eventType;
        Aweme aweme;
        Map<String, String> map;
        Map<String, String> map2;
        if (!C1692470u2E.LJFF(this.LIZLLL)) {
            return;
        }
        C1691750u14 c1691750u14 = this.LJIIJ;
        Fragment fragment = null;
        if (c1691750u14 != null && c1691750u14.d != null) {
            if (c1691750u14 != null) {
                map = c1691750u14.d;
            } else {
                map = null;
            }
            Intrinsics.checkNotNull(map);
            final String str = map.get("pre_total");
            final String str2 = "";
            if (str == null) {
                str = "";
            }
            C1691750u14 c1691750u142 = this.LJIIJ;
            if (c1691750u142 != null) {
                map2 = c1691750u142.d;
            } else {
                map2 = null;
            }
            Intrinsics.checkNotNull(map2);
            String str3 = map2.get("pre_watch_status");
            if (str3 != null) {
                str2 = str3;
            }
            C1691750u14 c1691750u143 = this.LJIIJ;
            if (c1691750u143 != null) {
                c1691750u143.d = null;
            }
            this.LJI.post(new Runnable() { // from class: X.0u1b
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIL().LJIJJ(str2, str);
                }
            });
            return;
        }
        if (!LJJIIJ()) {
            LJJIIJZLJL();
        }
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = this.LJIIIZ;
        if (seriesIaaWithStandByBottomActionDelegateStatus == SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT) {
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIIJZLJL();
                }
            }, 1000L);
            return;
        }
        if (seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT || !this.LJIJI || C1693090u3E.LJ(this.LIZLLL) || FeedAdsPaymentBlockCardSettings.LIZ() == 0) {
            return;
        }
        VideoItemParams videoItemParams = this.LJ;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.LJ;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        C1691750u14 c1691750u144 = this.LJIIJ;
        VideoItemParams videoItemParams3 = this.LJ;
        if (videoItemParams3 != null) {
            fragment = videoItemParams3.fragment;
        }
        if (!C1691420u0X.LIZ(eventType, aweme, c1691750u144, fragment, 0)) {
            this.LJI.postDelayed(new Runnable() { // from class: X.0u1k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIFFI();
                }
            }, 1000L);
        } else {
            LJJII(false, true);
        }
    }

    public final boolean LJJIIJ() {
        CeWatchStatus ceWatchStatus;
        Aweme aweme;
        PreviewConfig previewConfigLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIIZ != SeriesIaaWithStandByBottomActionDelegateStatus.NONE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToPreviewCurrent: fail, currentUnlockStatus=");
            sb.append(this.LJIIIZ);
            ALog.i("SeriesIaaWithIapBottomActionDelegate", StringBuilderCache.release(sb));
            return false;
        }
        if (!C1693090u3E.LJ(this.LIZLLL)) {
            return false;
        }
        LJJI(SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT);
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesIaaWithStandByBottomActionDelegate$tryMoveToPreviewCurrent$1(this, null), 3, null);
        }
        C1691750u14 c1691750u142 = this.LJIIJ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        if (this.LJIIIIZZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLIZ = C1693090u3E.LIZ(aweme)) != null && previewConfigLIZ.isPreview) {
            ceWatchStatus = CeWatchStatus.TRY;
        } else {
            ceWatchStatus = this.LJIIIIZZ;
        }
        LJIL().LJIIJJI(new C1691350u0Q(LJIIIZ(), ceWatchStatus, CePaidEntrance.TRY_BUTTON, false));
        return true;
    }

    public final void LJJIIJZLJL() {
        CeWatchStatus ceWatchStatus;
        Aweme aweme;
        PreviewConfig previewConfigLIZ;
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = this.LJIIIZ;
        if (seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT && seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.NONE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMoveToPreviewCurrentHighlight: fail, currentUnlockStatus=");
            sb.append(this.LJIIIZ);
            ALog.i("SeriesIaaWithIapBottomActionDelegate", StringBuilderCache.release(sb));
            return;
        }
        LJJI(SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT);
        C1691750u14 c1691750u142 = this.LJIIJ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesIaaWithStandByBottomActionDelegate$tryMoveToPreviewCurrentHighlight$1(this, null), 3, null);
        }
        if (this.LJIIIIZZ == CeWatchStatus.NO_TRY && (aweme = this.LIZLLL) != null && (previewConfigLIZ = C1693090u3E.LIZ(aweme)) != null && previewConfigLIZ.isPreview) {
            ceWatchStatus = CeWatchStatus.TRY;
        } else {
            ceWatchStatus = this.LJIIIIZZ;
        }
        LJIL().LJIIJJI(new C1691350u0Q(LJIIIZ(), ceWatchStatus, CePaidEntrance.TRY_BUTTON, false));
    }

    public final void LJJIFFI() {
        String eventType;
        FeedParam feedParamLJJ;
        int i;
        boolean z;
        int i2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        LifecycleCoroutineScope lifecycleScope;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig2;
        LifecycleCoroutineScope lifecycleScope2;
        String str;
        String aid;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        String aid2;
        String eventType2;
        FeedParam feedParamLJJ2;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = this.LJIIIZ;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus2 = SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT;
        if (seriesIaaWithStandByBottomActionDelegateStatus != seriesIaaWithStandByBottomActionDelegateStatus2 && seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT && seriesIaaWithStandByBottomActionDelegateStatus != SeriesIaaWithStandByBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            return;
        }
        if (FeedAutoUnlockWithSmartExperiment.LIZ() && !((Boolean) IAAWithStandByPaidWayForceAutoUnlockCurrentTest.LIZ.getValue()).booleanValue()) {
            List<String> list = FeedSmartAutoUnlockService.LIZ;
            VideoItemParams videoItemParams = this.LJ;
            if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
                eventType2 = feedParamLJJ2.getEventType();
            } else {
                eventType2 = null;
            }
            if (!FeedSmartAutoUnlockService.LIZ(eventType2)) {
                return;
            }
        } else if (!((Boolean) IAAWithStandByPaidWayForceAutoUnlockCurrentTest.LIZ.getValue()).booleanValue()) {
            List<String> list2 = SeriesFeedAds2BtnDisableUtils.LIZ;
            VideoItemParams videoItemParams2 = this.LJ;
            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                eventType = feedParamLJJ.getEventType();
            } else {
                eventType = null;
            }
            if (!SeriesFeedAds2BtnDisableUtils.LIZ(eventType)) {
                return;
            }
        }
        if (IAASlideAndPassiveFix.LIZ()) {
            C1691750u14 c1691750u142 = this.LJIIJ;
            if (c1691750u142 != null) {
                str = c1691750u142.j;
            } else {
                str = null;
            }
            Aweme aweme = this.LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(str, aid)) {
                C1691750u14 c1691750u143 = this.LJIIJ;
                if (c1691750u143 != null && (concurrentHashMap = c1691750u143.i) != null) {
                    Aweme aweme2 = this.LIZLLL;
                    if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    if (Intrinsics.areEqual(concurrentHashMap.get(aid2), Boolean.TRUE)) {
                        return;
                    }
                }
            } else {
                return;
            }
        }
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus3 = this.LJIIIZ;
        if (seriesIaaWithStandByBottomActionDelegateStatus3 != seriesIaaWithStandByBottomActionDelegateStatus2 && seriesIaaWithStandByBottomActionDelegateStatus3 != SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) {
            if (seriesIaaWithStandByBottomActionDelegateStatus3 == SeriesIaaWithStandByBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
                int i3 = this.LJIIZILJ - 1;
                this.LJIIZILJ = i3;
                if (i3 > 0) {
                    LifecycleOwner lifecycleOwnerLJ = LJ();
                    if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new SeriesIaaWithStandByBottomActionDelegate$tryMoveToAutoUnlockCurrent$4(this, null), 3, null);
                    }
                    this.LJI.postDelayed(new Runnable() { // from class: X.0u22
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJIFFI();
                        }
                    }, 1000L);
                    return;
                }
                BaseIaaBottomActionAbility.LJIIIZ(LJIL(), new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIJJLI(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true), CeButtonClickType.AUTO, null, 4);
                LJJIIZ(true);
                return;
            }
            return;
        }
        int i4 = this.LJIILLIIL;
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null && (adChargePassiveUnlockConfig2 = aweme3.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig2 = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
            i = passiveUnlockBtnConfig2.btnShowFrequency;
        } else {
            i = 0;
        }
        if (i4 >= i) {
            z = true;
        } else {
            z = false;
        }
        if (aweme3 != null && (adChargePassiveUnlockConfig = aweme3.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.trialBtnConfig) != null) {
            i2 = passiveUnlockBtnConfig.btnShowSecond;
        } else {
            i2 = 0;
        }
        this.LJIIZILJ = i2;
        this.LJIJ = i2;
        if (!z && i2 > 0) {
            LJJI(SeriesIaaWithStandByBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT);
            this.LJIILLIIL++;
            LifecycleOwner lifecycleOwnerLJ2 = LJ();
            if (lifecycleOwnerLJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesIaaWithStandByBottomActionDelegate$tryMoveToAutoUnlockCurrent$1(this, null), 3, null);
            }
            C1691750u14 c1691750u144 = this.LJIIJ;
            if (c1691750u144 != null && (mutableLiveData = c1691750u144.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
                mutableLiveData2.postValue(Boolean.TRUE);
            }
            this.LJI.postDelayed(new Runnable() { // from class: X.0u21
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIFFI();
                }
            }, 1000L);
            C1691350u0Q c1691350u0Q = new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIJJLI(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true);
            LJIL().LJIIJJI(c1691350u0Q);
            LJIL().LJIIIIZZ(LJIJJLI());
            VideoItemParams videoItemParams3 = this.LJ;
            if (videoItemParams3 != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null) {
                PreloadAdUtils.LJI(interfaceC1659530tB6, c1691350u0Q);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIIIZZ = CeWatchStatus.TRY;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, X.InterfaceC1691190u0A
    public final void LJIIJJI(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIIIZZ = CeWatchStatus.TRY_END;
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1) {
            LJJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0u1X] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0u1Q] */
    public SeriesIaaWithStandByBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIIIZZ = CeWatchStatus.NO_TRY;
        this.LJIIIZ = SeriesIaaWithStandByBottomActionDelegateStatus.NONE;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 749));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedBottomBtnAbility, 750));
        this.LJIILIIL = new ByteXGenericLifecycleObserver() { // from class: X.0u1X
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJJ();
            }
        };
        this.LJIILJJIL = new InterfaceC790590Ut4() { // from class: X.0u1Q
            @Override // X.InterfaceC790590Ut4
            public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
                Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (!(fragment instanceof InterfaceC1056080dTn)) {
                    this.a.LJJ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        String str;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = this.LJIIIZ;
        if ((seriesIaaWithStandByBottomActionDelegateStatus == SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT || seriesIaaWithStandByBottomActionDelegateStatus == SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) && duxTextView != null) {
            Aweme aweme = this.LIZLLL;
            if (aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = entertainmentButtonInfo.text) == null) {
                str = "看广告解锁本集";
            }
            duxTextView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 74));
        }
    }

    public final void LJJI(SeriesIaaWithStandByBottomActionDelegateStatus value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentUnlockStatus: change, from=[");
        sb.append(this.LJIIIZ);
        sb.append("] to=[");
        sb.append(value);
        sb.append(']');
        ALog.d("SeriesIaaWithIapBottomActionDelegate", StringBuilderCache.release(sb));
        this.LJIIIZ = value;
    }

    public final void LJJIIZ(boolean z) {
        CeButtonClickType ceButtonClickType;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJIIIZ != SeriesIaaWithStandByBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            return;
        }
        LJJI(SeriesIaaWithStandByBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS);
        LifecycleOwner lifecycleOwnerLJ = LJ();
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesIaaWithStandByBottomActionDelegate$tryMoveToWaitForCurrentAds$1(this, null), 3, null);
        }
        C1691350u0Q c1691350u0Q = new C1691350u0Q(CeButtonStatus.EMPHASIZE, LJIJJLI(), CePaidEntrance.AUTO_UNLOCK_BUTTON, true);
        BaseIaaBottomActionAbility baseIaaBottomActionAbilityLJIL = LJIL();
        if (z) {
            ceButtonClickType = CeButtonClickType.AUTO;
        } else {
            ceButtonClickType = CeButtonClickType.CLICK;
        }
        baseIaaBottomActionAbilityLJIL.LJIJ(c1691350u0Q, ceButtonClickType, this.LJIJ, this.LJIIZILJ);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJJ(FeedPlayProgressParam param, String str) {
        long j;
        int i;
        Aweme aweme;
        Aweme aweme2;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig2;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        PreviewConfig previewConfigLJIJI;
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.LJIJI) {
            Aweme aweme3 = this.LIZLLL;
            if (aweme3 != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme3)) != null) {
                j = previewConfigLJIJI.endTime;
            } else {
                j = 0;
            }
            Aweme aweme4 = this.LIZLLL;
            if (aweme4 != null && (adChargePassiveUnlockConfig2 = aweme4.adChargePassiveUnlockConfig) != null && (passiveUnlockBtnConfig = adChargePassiveUnlockConfig2.trialBtnConfig) != null) {
                i = passiveUnlockBtnConfig.btnShowSecond;
            } else {
                i = 0;
            }
            long j2 = j - ((i + 1) * 1000);
            if (C1692470u2E.LJFF(aweme4) && (aweme = this.LIZLLL) != null && aweme.isSeriesAweme() && (aweme2 = this.LIZLLL) != null && (adChargePassiveUnlockConfig = aweme2.adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig.trialBtnConfig != null) {
                SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = this.LJIIIZ;
                if ((seriesIaaWithStandByBottomActionDelegateStatus == SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT || seriesIaaWithStandByBottomActionDelegateStatus == SeriesIaaWithStandByBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) && param.LJ() >= j2) {
                    LJJIFFI();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2) {
        String str;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        String str2;
        String str3;
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        PassiveUnlockBtnConfig passiveUnlockBtnConfig;
        if (this.LJIIIZ == SeriesIaaWithStandByBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 72));
            }
            if (duxTextView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIIZILJ);
                Aweme aweme = this.LIZLLL;
                if (aweme == null || (adChargePassiveUnlockConfig = aweme.adChargePassiveUnlockConfig) == null || (passiveUnlockBtnConfig = adChargePassiveUnlockConfig.trialBtnConfig) == null || (str3 = passiveUnlockBtnConfig.btnText) == null) {
                    str3 = "秒后解锁本集";
                }
                sb.append(str3);
                duxTextView2.setText(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS37S0200000_24(this, duxTextView2, 73));
            }
        }
        if (this.LJIIIZ == SeriesIaaWithStandByBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS) {
            if (duxTextView != null) {
                duxTextView.setText("取消");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(duxTextView, 3322));
            }
            if (duxTextView2 != null) {
                duxTextView2.setText("即将进入广告");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(duxTextView2, 3323));
            }
        }
        if (this.LJIIIZ == SeriesIaaWithStandByBottomActionDelegateStatus.MANUAL_UNLOCK_WITH_STANDBY) {
            if (duxTextView != null) {
                EntertainmentButtonInfo entertainmentButtonInfoLJIIL = LJIIL();
                if (entertainmentButtonInfoLJIIL == null || (str2 = entertainmentButtonInfoLJIIL.text) == null) {
                    str2 = "1元秒杀看全集";
                }
                duxTextView.setText(str2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS45S0200000_33(duxTextView, this, 16));
            }
            if (duxTextView2 != null) {
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 == null || (entertainmentUIConfig = aweme2.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = entertainmentButtonInfo.text) == null) {
                    str = "看广告解锁本集";
                }
                duxTextView2.setText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS37S0200000_24(this, duxTextView2, 71));
            }
        }
    }

    public final boolean LJJII(boolean z, boolean z2) {
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus;
        FeedParam feedParamLJJ;
        String eventType;
        String eventType2;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14;
        MutableLiveData<Boolean> mutableLiveData2;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus2 = this.LJIIIZ;
        if ((seriesIaaWithStandByBottomActionDelegateStatus2 != SeriesIaaWithStandByBottomActionDelegateStatus.AUTO_UNLOCK_CURRENT && seriesIaaWithStandByBottomActionDelegateStatus2 != SeriesIaaWithStandByBottomActionDelegateStatus.WAIT_FOR_CURRENT_ADS && !z2) || seriesIaaWithStandByBottomActionDelegateStatus2 == SeriesIaaWithStandByBottomActionDelegateStatus.NONE || seriesIaaWithStandByBottomActionDelegateStatus2 == (seriesIaaWithStandByBottomActionDelegateStatus = SeriesIaaWithStandByBottomActionDelegateStatus.MANUAL_UNLOCK_WITH_STANDBY)) {
            return false;
        }
        LJJI(seriesIaaWithStandByBottomActionDelegateStatus);
        C1691750u14 c1691750u142 = this.LJIIJ;
        if (c1691750u142 != null && (mutableLiveData = c1691750u142.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (c1691750u14 = this.LJIIJ) != null && (mutableLiveData2 = c1691750u14.b) != null) {
            mutableLiveData2.postValue(Boolean.FALSE);
        }
        LifecycleOwner lifecycleOwnerLJ = LJ();
        String string = null;
        if (lifecycleOwnerLJ != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesIaaWithStandByBottomActionDelegate$tryMoveToManualUnlock$1(z, this, null), 3, null);
        }
        LJIL().LJIIJJI(new C1691350u0Q(LJIIIZ(), LJIJJLI(), CePaidEntrance.TRY_BUTTON, false));
        if (IAAWithStandByPaidWayExperiment.LIZ() && IAAWithStandByPaidWayExperiment.LIZIZ()) {
            AbstractC1691150u06 abstractC1691150u06 = (AbstractC1691150u06) this.LJIIL.getValue();
            TicketEntrance ticketEntrance = TicketEntrance.PAIDIAA_CONTENT_IAPBUTTON_CLICK;
            abstractC1691150u06.getClass();
            Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
            Aweme aweme = abstractC1691150u06.b;
            VideoItemParams videoItemParams = abstractC1691150u06.c;
            if (videoItemParams != null) {
                feedParamLJJ = videoItemParams.LJJ();
            } else {
                feedParamLJJ = null;
            }
            C03O8 c03o8LJ = C1691380u0T.LJ(aweme, feedParamLJJ, ticketEntrance, "IAPBottomActionAbility");
            VideoItemParams videoItemParams2 = abstractC1691150u06.c;
            if (videoItemParams2 != null && (feedParamLJJ3 = videoItemParams2.LJJ()) != null) {
                eventType = feedParamLJJ3.getEventType();
            } else {
                eventType = null;
            }
            C1697090u9g.LJIILJJIL(eventType, "ce_iapcontent_button_show", c03o8LJ.LIZIZ(), abstractC1691150u06.b, null);
            VideoItemParams videoItemParams3 = abstractC1691150u06.c;
            if (videoItemParams3 != null && (feedParamLJJ2 = videoItemParams3.LJJ()) != null) {
                eventType2 = feedParamLJJ2.getEventType();
            } else {
                eventType2 = null;
            }
            Map<String, String> mapLIZIZ = c03o8LJ.LIZIZ();
            Aweme aweme2 = abstractC1691150u06.b;
            LifecycleOwner lifecycleOwnerLIZ = abstractC1691150u06.LIZ();
            if (lifecycleOwnerLIZ != null) {
                string = Integer.valueOf(lifecycleOwnerLIZ.hashCode()).toString();
            }
            C1690790tzW.LIZIZ(aweme2, eventType2, "ce_iapcontent_button_show_once", string, mapLIZIZ);
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015e  */
    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.ss.android.ugc.aweme.kiwi.presenter.QContext r6, com.ss.android.ugc.aweme.feed.model.VideoItemParams r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaWithStandByBottomActionDelegate.LJIILL(com.ss.android.ugc.aweme.kiwi.presenter.QContext, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
