package com.ss.android.ugc.aweme.payment.feedrefresh.business.series;

import X.C1114070ezK;
import X.C1136680fZn;
import X.C13QB;
import X.C1681050tjo;
import X.C1681230tk6;
import X.C1692420u29;
import X.C1692680u2Z;
import X.C1692850u2q;
import X.C1692890u2u;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693180u3N;
import X.C1693220u3R;
import X.C1693640u47;
import X.C1693810u4O;
import X.C1693940u4b;
import X.C1693970u4e;
import X.C1693980u4f;
import X.C1695390u6w;
import X.C19892812lf;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.RunnableC1693880u4V;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockStatus;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentMultipleOrderRefresh;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentPreviewAutoOpenPageOptAB;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseRefreshSetting;
import com.ss.android.ugc.aweme.payment.experiment.SeriesMultipleTypeBuyRecordProgress;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.SourceType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.model.DeliveryResponse;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest;
import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetGuideStyleV3StrategyExp;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS307S0300000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class SeriesPaymentRefreshComponent extends AbsPaymentRefreshComponent {
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f11526O;
    public boolean P;
    public boolean Q;
    public long R;
    public long S;
    public long T;
    public RunnableC1693880u4V U;
    public final TransmitHandler V;

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final String LJLJL() {
        return "paid_task";
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final String LLILLL() {
        return "SeriesPaymentRefreshComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SeriesPaymentRefreshComponent";
    }

    @Override // X.C0LUL
    public final C1681230tk6 LJJIIJZLJL() {
        return (C1681230tk6) this.N.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        RunnableC1693880u4V runnableC1693880u4V = this.U;
        if (runnableC1693880u4V != null) {
            QmiHandler.removeCallbacks2(this.V, runnableC1693880u4V);
        }
        this.U = null;
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLILIL() {
        Aweme currentAweme;
        if (!this.j.LIZLLL(getCurrentAweme()) || (currentAweme = getCurrentAweme()) == null || !C1693080u3D.LIZLLL(currentAweme)) {
            return false;
        }
        return true;
    }

    public final IPlayerManager LLJI() {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            return feedPlayerContext.LJIIJ();
        }
        return null;
    }

    @Override // X.C0LUL
    public final boolean LJIIL() {
        String seriesId;
        long seriesCurrentEpisode;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            seriesId = currentAweme.getSeriesId();
            seriesCurrentEpisode = currentAweme.getSeriesCurrentEpisode();
        } else {
            seriesId = null;
            seriesCurrentEpisode = -1;
        }
        PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
        if (!paidContentStatusMap.containInPaidMultipleVideo(seriesId, seriesCurrentEpisode) && !paidContentStatusMap.containInPaidAllContent(seriesId)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLIL() {
        Aweme currentAweme;
        if (!this.j.LIZLLL(getCurrentAweme()) || (currentAweme = getCurrentAweme()) == null || !C1693080u3D.LIZLLL(currentAweme) || !this.j.LJIIIIZZ(getCurrentAweme())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLILL() {
        Aweme currentAweme;
        Aweme currentAweme2;
        if (!this.j.LIZLLL(getCurrentAweme()) || (currentAweme = getCurrentAweme()) == null || !C1693080u3D.LIZLLL(currentAweme) || (((currentAweme2 = getCurrentAweme()) != null && C1693090u3E.LJIIL(currentAweme2)) || !this.j.LJIIIIZZ(getCurrentAweme()))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        ContentChargeStruct contentChargeStruct;
        boolean zBooleanValue;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer iSimPlayerLLIIJLIL2;
        Boolean bool;
        IAwemeService iAwemeServiceLJIJI;
        FragmentActivity nullableActivity;
        LifecycleCoroutineScope lifecycleScope;
        ISimPlayer iSimPlayerLLIIJLIL3;
        super.LJIIIZ();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        if (this.P) {
            IPlayerManager iPlayerManagerLLJI = LLJI();
            if (iPlayerManagerLLJI != null && (iSimPlayerLLIIJLIL3 = iPlayerManagerLLJI.LLIIJLIL()) != null) {
                iSimPlayerLLIIJLIL3.setLoop(this.Q);
            }
            this.P = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SeriesPaymentRefreshComponent[");
            sb.append(hashCode());
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCurrentPageDataChange hasChangeLoop, reset to lastLoopStatus = ");
            sb2.append(this.Q);
            ALog.i(strRelease, StringBuilderCache.release(sb2));
        }
        if (!this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme) || (contentChargeStruct = currentAweme.chargeInfo) == null) {
            return;
        }
        Aweme currentAweme2 = getCurrentAweme();
        VideoItemParams videoItemParams = null;
        if (currentAweme2 != null && this.j.LIZLLL(currentAweme2) && currentAweme2.grantByStrategyConfig != null) {
            HashSet<String> hashSet = CustomizedFreeStrategyRequest.LIZ;
            String aid = currentAweme2.getAid();
            if ((aid == null || !CustomizedFreeStrategyRequest.LIZ.contains(aid)) && (nullableActivity = getNullableActivity()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(nullableActivity)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1(this, currentAweme2, null), 3, null);
            }
        }
        PreviewConfig previewConfig = contentChargeStruct.previewConfig;
        if (previewConfig == null) {
            return;
        }
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "playlet") && !contentChargeStruct.hasPaid && (((!previewConfig.isPreview && previewConfig.disableReason != 0) || ((iAwemeServiceLJIJI = AwemeService.LJIJI()) != null && iAwemeServiceLJIJI.LJ(currentAweme))) && currentAweme.getSeriesCurrentEpisode() == 1)) {
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                currentViewHolderP.onViewHolderSelected(LJJLIL());
            }
            LLILZLL(currentAweme);
        }
        if (this.j.LJIIJJI(getCurrentAweme())) {
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null) {
                videoItemParams = currentViewHolderP2.getVideoItemParams();
            }
            if (C1692680u2Z.LIZ(videoItemParams)) {
                IPlayerManager iPlayerManagerLLJI2 = LLJI();
                if (iPlayerManagerLLJI2 != null && (iSimPlayerLLIIJLIL2 = iPlayerManagerLLJI2.LLIIJLIL()) != null && (bool = (Boolean) iSimPlayerLLIIJLIL2.execCommand(C13QB.e)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                this.Q = zBooleanValue;
                IPlayerManager iPlayerManagerLLJI3 = LLJI();
                if (iPlayerManagerLLJI3 != null && (iSimPlayerLLIIJLIL = iPlayerManagerLLJI3.LLIIJLIL()) != null) {
                    iSimPlayerLLIIJLIL.setLoop(false);
                }
                this.P = true;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SeriesPaymentRefreshComponent[");
                sb3.append(hashCode());
                sb3.append(']');
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onCurrentPageDataChange change loopStatus to false, lastRecordStatus = ");
                sb4.append(this.Q);
                ALog.i(strRelease2, StringBuilderCache.release(sb4));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent
    public final void LLILZIL() {
        BaseListFragmentPanel baseListFragmentPanel;
        SeriesStatsStruct seriesStatsStruct;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && this.j.LIZLLL(currentAweme) && Intrinsics.areEqual(getEventType(), "playlet") && FeedPaymentPreviewAutoOpenPageOptAB.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset: last[");
            sb.append(this.R);
            sb.append("], current[");
            sb.append(this.S);
            sb.append(']');
            LLIILZL(StringBuilderCache.release(sb));
            long j = this.S;
            long j2 = -1;
            if (j == -1) {
                return;
            }
            this.R = j;
            this.S = -1L;
            if (this.j.LJIIJJI(currentAweme) && !LJIIL() && this.j.LJIIIIZZ(currentAweme)) {
                SeriesStructV2 seriesStructV2 = currentAweme.seriesInfo;
                if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    j2 = seriesStatsStruct.currentEpisode;
                }
                boolean z = true;
                if (this.a.feedPlayerContext().LJIJI(currentAweme)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(j2);
                    sb2.append("]tryResume");
                    LLIILZL(StringBuilderCache.release(sb2));
                    this.a.feedPlayerContext().LJJIL(currentAweme);
                } else if (!this.a.feedPlayerContext().LJIJJLI(currentAweme)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('[');
                    sb3.append(j2);
                    sb3.append("]tryPlay");
                    LLIILZL(StringBuilderCache.release(sb3));
                    this.a.feedPlayerContext().LJJIJL(currentAweme, true, this.a.getCurrentViewHolderP());
                }
                if (this.T != j2 - 1) {
                    z = false;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('[');
                sb4.append(j2);
                sb4.append("]startPrepare[");
                sb4.append(this.T);
                sb4.append("]: isUp: ");
                sb4.append(z);
                sb4.append("; videoPlayAction: ");
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
                Integer numValueOf = null;
                if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
                    numValueOf = Integer.valueOf(baseListFragmentPanel.getVideoPlayAction());
                }
                sb4.append(numValueOf);
                sb4.append("(down=1)");
                LLIILZL(StringBuilderCache.release(sb4));
                this.a.feedPlayerContext().LJJIIZI(C19892812lf.LJI, z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LJZI(C1681050tjo result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result.LJ, Boolean.TRUE)) {
            return;
        }
        super.LJZI(result);
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLD(C1693980u4f c1693980u4f) {
        C1693970u4e c1693970u4e;
        String seriesId = null;
        if ((c1693980u4f instanceof C1693970u4e) && (c1693970u4e = (C1693970u4e) c1693980u4f) != null && c1693970u4e.LIZJ == VideoType.SERIES.getType()) {
            String str = c1693970u4e.LIZLLL;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                seriesId = currentAweme.getSeriesId();
            }
            if (Intrinsics.areEqual(str, seriesId)) {
                super.LLD(c1693980u4f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        RunnableC1693880u4V runnableC1693880u4V;
        super.onPageScrollStateChanged(i);
        C1692420u29 c1692420u29 = PlayletInnerFpsOptExperiment.LIZ;
        if (Intrinsics.areEqual(getEventType(), "playlet") && PlayletInnerFpsOptExperiment.LIZIZ().LIZ() && i == 0 && (runnableC1693880u4V = this.U) != null) {
            this.V.post(runnableC1693880u4V);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeriesPaymentRefreshComponent[");
        sb.append(hashCode());
        sb.append(']');
        ALog.i(StringBuilderCache.release(sb), "onPageSelected");
        RunnableC1693880u4V runnableC1693880u4V = this.U;
        if (runnableC1693880u4V != null) {
            QmiHandler.removeCallbacks2(this.V, runnableC1693880u4V);
        }
        this.U = null;
        super.onPageSelected(i);
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLII(String str) {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        C1692890u2u.LJIIZILJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame, delayPauseAid: ");
        sb.append(C1692890u2u.LJIJ);
        sb.append(", set lastPlayAid: ");
        sb.append(str);
        LLIILZL(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(C1692890u2u.LJIJ, str)) {
            C1692890u2u.LJIILLIIL = true;
            this.a.feedPlayerContext().LJJIJIL(currentAweme, false);
            C1692890u2u.LJIJ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0u4V] */
    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent
    public final void LLILZLL(final Aweme aweme) {
        String aid;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.BEFORE_CHECK_AUTO_OPEN);
        this.U = new Runnable() { // from class: X.0u4V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent*/.LLILZLL(aweme);
            }
        };
        C1692420u29 c1692420u29 = PlayletInnerFpsOptExperiment.LIZ;
        if (Intrinsics.areEqual(getEventType(), "playlet") && PlayletInnerFpsOptExperiment.LIZIZ().LIZ()) {
            PlayletServiceProvider playletServiceProvider = PlayletServiceProvider.INSTANCE;
            if (playletServiceProvider.getPlayletHelper().LJJIJLIJ() == 1 || playletServiceProvider.getPlayletHelper().LJJIJLIJ() == 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SeriesPaymentRefreshComponent[");
                sb.append(hashCode());
                sb.append(']');
                ALog.i(StringBuilderCache.release(sb), "checkAutoOpenPage delay");
                return;
            }
        }
        RunnableC1693880u4V runnableC1693880u4V = this.U;
        if (runnableC1693880u4V != null) {
            runnableC1693880u4V.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void onResumePlay(String str) {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        C1692890u2u.LJIIZILJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay, delayPauseAid: ");
        sb.append(C1692890u2u.LJIJ);
        sb.append(", set lastPlayAid: ");
        sb.append(str);
        LLIILZL(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(C1692890u2u.LJIJ, str)) {
            C1692890u2u.LJIILLIIL = true;
            this.a.feedPlayerContext().LJJIJIL(currentAweme, false);
            C1692890u2u.LJIJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsPaymentRefreshComponent, com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLFZ(C1693640u47 c1693640u47) {
        C1693940u4b c1693940u4b;
        String seriesId;
        String aid;
        String aid2 = null;
        if (c1693640u47 instanceof C1693940u4b) {
            c1693940u4b = (C1693940u4b) c1693640u47;
        } else {
            c1693940u4b = null;
        }
        if (c1693940u4b != null) {
            if (Intrinsics.areEqual(c1693940u4b.LJ, String.valueOf(LJJLIIJ().hashCode())) && c1693940u4b.LIZJ == VideoType.SERIES.getType()) {
                String str = c1693940u4b.LJIIZILJ;
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    seriesId = currentAweme.getSeriesId();
                } else {
                    seriesId = null;
                }
                if (Intrinsics.areEqual(str, seriesId)) {
                    super.LLFZ(c1693640u47);
                }
                if (FeedPaymentPreviewAutoOpenPageOptAB.LIZ()) {
                    LLILZIL();
                } else if (!FeedPaymentPreviewAutoOpenPageOptAB.LIZ() && C1692890u2u.LJIIIZ.contains(this.a.getFeedParamP().getEventType()) && C1692890u2u.LJIILLIIL) {
                    String str2 = c1693940u4b.LIZIZ;
                    Aweme currentAweme2 = getCurrentAweme();
                    if (currentAweme2 != null) {
                        aid = currentAweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(str2, aid)) {
                        C1692890u2u.LJIILLIIL = false;
                        this.a.feedPlayerContext().LJJIL(getCurrentAweme());
                    }
                }
            }
            DeliveryResponse deliveryResponseLIZ = C1695390u6w.LIZ(c1693640u47);
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null) {
                    aid2 = currentAweme3.getAid();
                }
                String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
                InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid2, paymentEntranceKey);
                if (interfaceC1685090tqKLJI != null) {
                    interfaceC1685090tqKLJI.LJIIL(deliveryResponseLIZ);
                }
            }
            C1693940u4b c1693940u4b2 = (C1693940u4b) c1693640u47;
            if (c1693940u4b2.LIZ != PayStatus.CANCEL.getType()) {
                LLJILJIL(c1693940u4b2.LJIIJ, c1693940u4b2.LJIIZILJ);
            }
        }
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
        }
    }

    public final boolean LLJILLL(C1693640u47 c1693640u47) {
        C1692850u2q c1692850u2qLIZ;
        String eventType = this.a.getFeedParamP().getEventType();
        if (PaymentRePurchaseExperiment.LIZ() && ((Boolean) PaymentRePurchaseRefreshSetting.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(eventType, "playlet") && !Intrinsics.areEqual(c1693640u47.LJIIIZ, Boolean.TRUE)) {
            return false;
        }
        String eventType2 = this.a.getFeedParamP().getEventType();
        if ((!FeedPaymentMultipleOrderRefresh.LIZ() || !C1693810u4O.LIZ(c1693640u47.LIZLLL) || !Intrinsics.areEqual(eventType2, "playlet") || ((c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ()) != null && c1692850u2qLIZ.LIZJ() && !Intrinsics.areEqual(c1693640u47.LJI, Boolean.TRUE) && c1693640u47.LIZJ == VideoType.SERIES.getType() && (c1693640u47.LIZLLL == OrderType.MULTIPLE_CONTENT.getType() || c1693640u47.LIZLLL == OrderType.ALL_CONTENT.getType()))) && !Intrinsics.areEqual(c1693640u47.LJI, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLI(C1693640u47 c1693640u47) {
        C1693940u4b c1693940u4b;
        String seriesId;
        String aid;
        VideoItemParams videoItemParams;
        String aid2 = null;
        if ((c1693640u47 instanceof C1693940u4b) && (c1693940u4b = (C1693940u4b) c1693640u47) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SeriesPaymentRefreshComponent[");
            sb.append(hashCode());
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive on PaySuccess: ");
            sb2.append(c1693640u47);
            ALog.i(strRelease, StringBuilderCache.release(sb2));
            if (Intrinsics.areEqual(c1693940u4b.LJ, String.valueOf(LJJLIIJ().hashCode()))) {
                int i = c1693940u4b.LIZJ;
                VideoType videoType = VideoType.SERIES;
                if (i == videoType.getType()) {
                    if (PlayletAppWidgetGuideStyleV3StrategyExp.LIZ() && c1693940u4b.LIZJ == videoType.getType() && !Intrinsics.areEqual(c1693940u4b.LJI, Boolean.TRUE) && (c1693940u4b.LIZLLL == OrderType.SINGLE_CONTENT.getType() || c1693940u4b.LIZLLL == OrderType.MULTIPLE_CONTENT.getType() || c1693940u4b.LIZLLL == OrderType.ALL_CONTENT.getType())) {
                        String str = c1693940u4b.LJ;
                        if (str == null) {
                            str = "";
                        }
                        EventBusWrapper.post(new C1114070ezK(str, videoType.getType(), CeSaleType.IAP));
                    }
                    if (!Intrinsics.areEqual(c1693940u4b.LJI, Boolean.TRUE)) {
                        if (!TextUtils.isEmpty(c1693640u47.LIZIZ)) {
                            Disposable disposable = PaymentMonitor.LIZ;
                            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                            if (currentViewHolderP != null) {
                                videoItemParams = currentViewHolderP.getVideoItemParams();
                            } else {
                                videoItemParams = null;
                            }
                            PaymentMonitor.LJIIL(null, videoItemParams, c1693640u47, null);
                        }
                        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
                        if (fragmentActivityLJJLIIJ != null) {
                            DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
                        }
                    }
                    this.f11526O.getValue().getClass();
                    String str2 = c1693940u4b.LJIIZILJ;
                    Aweme currentAweme = getCurrentAweme();
                    if (currentAweme != null) {
                        seriesId = currentAweme.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    if (Intrinsics.areEqual(str2, seriesId) && LLJILLL(c1693940u4b)) {
                        super.LLI(c1693940u4b);
                    }
                    if (((Boolean) SeriesMultipleTypeBuyRecordProgress.LIZ.getValue()).booleanValue()) {
                        Aweme currentAweme2 = getCurrentAweme();
                        Integer numValueOf = Integer.valueOf(this.a.feedPlayerContext().currentPosition(currentAweme2));
                        if (currentAweme2 != null) {
                            aid = currentAweme2.getAid();
                        } else {
                            aid = null;
                        }
                        C1693220u3R.LIZJ(currentAweme2, numValueOf, aid);
                    }
                    if (!LLJILLL(c1693940u4b)) {
                        if (this.n) {
                            LJLL().al1(getContext());
                        } else {
                            EventBusWrapper.post(new C1136680fZn(true));
                        }
                    }
                    PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                    int i2 = c1693940u4b.LIZLLL;
                    String str3 = c1693940u4b.LIZIZ;
                    String str4 = c1693940u4b.LJIIZILJ;
                    List<Integer> list = c1693940u4b.LJFF;
                    paidContentStatusMap.getClass();
                    PaidContentStatusMap.LJIIJ(i2, str3, str4, null, list);
                    C1693940u4b c1693940u4b2 = (C1693940u4b) c1693640u47;
                    LLJILJIL(c1693940u4b2.LJIIJ, c1693940u4b2.LJIIZILJ);
                    if (!Intrinsics.areEqual(c1693940u4b2.LJIIJJI, SourceType.CLIENT_AUTO_UNLOCK.getType())) {
                        MapModeKtxKt.runOnUiThread(this, 100L, new ALambdaS307S0300000_33(this, c1693940u4b, c1693640u47, 9));
                    }
                }
            }
            DeliveryResponse deliveryResponseLIZ = C1695390u6w.LIZ(c1693640u47);
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null) {
                    aid2 = currentAweme3.getAid();
                }
                String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
                InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid2, paymentEntranceKey);
                if (interfaceC1685090tqKLJI != null) {
                    interfaceC1685090tqKLJI.LJIIL(deliveryResponseLIZ);
                }
            }
        }
    }

    public final void LLJILJIL(Boolean bool, String str) {
        IAPAutoUnlockViewModel iAPAutoUnlockViewModel;
        if (TextUtils.equals(getEventType(), "playlet")) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                IAPAutoUnlockViewModel iAPAutoUnlockViewModel2 = (IAPAutoUnlockViewModel) this.B.getValue();
                if (iAPAutoUnlockViewModel2 != null) {
                    iAPAutoUnlockViewModel2.dl1(str, IAPAutoUnlockStatus.OPEN);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(bool, Boolean.FALSE) || (iAPAutoUnlockViewModel = (IAPAutoUnlockViewModel) this.B.getValue()) == null) {
                return;
            }
            iAPAutoUnlockViewModel.dl1(str, IAPAutoUnlockStatus.CLOSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesPaymentRefreshComponent(InterfaceC1659530tB6 feedContext, C1693180u3N factory) {
        super(feedContext, factory);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 765));
        this.f11526O = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 610));
        this.Q = true;
        this.R = -1L;
        this.S = -1L;
        this.T = -1L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SeriesPaymentRefreshComponent_<init>_mainHandler");
        this.V = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        long j;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct2;
        if (!super.checkCanPlay(aweme, i)) {
            return false;
        }
        if (!this.j.LIZLLL(aweme)) {
            return true;
        }
        Aweme currentAweme = getCurrentAweme();
        long j2 = -1;
        if (currentAweme != null && (seriesStructV22 = currentAweme.seriesInfo) != null && (seriesStatsStruct2 = seriesStructV22.stats) != null) {
            j = seriesStatsStruct2.currentEpisode;
        } else {
            j = -1;
        }
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            j2 = seriesStatsStruct.currentEpisode;
        }
        if (Intrinsics.areEqual(getEventType(), "playlet") && FeedPaymentPreviewAutoOpenPageOptAB.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last[");
            sb.append(this.R);
            sb.append("], current[");
            sb.append(this.S);
            sb.append("], realAweme[");
            sb.append(j);
            sb.append("], checkAweme[");
            sb.append(j2);
            sb.append(']');
            LLIILZL(StringBuilderCache.release(sb));
            if (this.R != j && this.j.LJIIJJI(aweme) && !LJIIL() && this.j.LJIIIIZZ(aweme)) {
                this.S = j;
            }
            if (this.S == j) {
                LLIIZ(aweme, "auto open payment page", false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(j);
                sb2.append("]checkCanPlay[");
                sb2.append(j2);
                sb2.append("], ");
                sb2.append(i);
                sb2.append(", false");
                LLIILZL(StringBuilderCache.release(sb2));
                if (j2 != j) {
                    this.T = j2;
                }
                return false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append(j);
            sb3.append("]checkCanPlay[");
            sb3.append(j2);
            sb3.append("], ");
            sb3.append(i);
            sb3.append(", true");
            LLIILZL(StringBuilderCache.release(sb3));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLJIJIL(java.lang.Object r15, final kotlinx.coroutines.flow.Flow<kotlin.Result<com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse>> r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, final int r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            r14 = this;
            r2 = r17
            r4 = r19
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$onStrategyResult$1
            if (r0 == 0) goto La1
            r5 = r4
            com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$onStrategyResult$1 r5 = (com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$onStrategyResult$1) r5
            int r3 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto La1
            int r3 = r3 - r1
            r5.label = r3
        L16:
            java.lang.Object r1 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            java.lang.String r4 = "AbsPaymentRefreshComponent"
            r12 = 2
            r7 = 1
            r6 = 0
            if (r0 == 0) goto L2f
            if (r0 == r7) goto Lb0
            if (r0 != r12) goto La8
            kotlin.ResultKt.throwOnFailure(r1)
        L2c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r15)
            if (r0 == 0) goto L69
            r1 = r6
        L39:
            com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse r1 = (com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse) r1
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r15)
            if (r0 == 0) goto L6b
            if (r1 == 0) goto L6b
            X.0ccq r0 = r1.LJJLIIIJLJLI()
            if (r0 == 0) goto L6b
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L6b
            int r0 = r0.intValue()
            if (r0 != 0) goto L6b
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$onStrategyResult$2 r0 = new com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$onStrategyResult$2
            r0.<init>(r2, r6)
            r5.L$0 = r2
            r5.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r3) goto Lb7
            return r3
        L69:
            r1 = r15
            goto L39
        L6b:
            r7 = r18
            if (r7 > 0) goto L89
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CustomizedFreeStrategy fail 3 times:"
            r1.append(r0)
            if (r2 == 0) goto L7e
            java.lang.String r6 = r2.getAid()
        L7e:
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r4, r0)
            goto Ld0
        L89:
            r9 = 1
            r11 = 0
            r8 = r16
            r13 = r11
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.retry$default(r8, r9, r11, r12, r13)
            X.08zC r0 = new X.08zC
            r0.<init>()
            r5.label = r12
            java.lang.Object r0 = r1.collect(r0, r5)
            if (r0 != r3) goto L2c
            return r3
        La1:
            com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$onStrategyResult$1 r5 = new com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$onStrategyResult$1
            r5.<init>(r14, r4)
            goto L16
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb0:
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            kotlin.ResultKt.throwOnFailure(r1)
        Lb7:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CustomizedFreeStrategy req success:"
            r1.append(r0)
            if (r2 == 0) goto Lc6
            java.lang.String r6 = r2.getAid()
        Lc6:
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r4, r0)
        Ld0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent.LLJIJIL(java.lang.Object, kotlinx.coroutines.flow.Flow, com.ss.android.ugc.aweme.feed.model.Aweme, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
