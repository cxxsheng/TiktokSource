package com.ss.android.ugc.aweme.payment.adcharge;

import X.C03FD;
import X.C1114070ezK;
import X.C1136680fZn;
import X.C1345490l0a;
import X.C13QB;
import X.C1670160tSF;
import X.C1681050tjo;
import X.C1681230tk6;
import X.C1681250tk8;
import X.C1684710tpi;
import X.C1691100u01;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1691750u14;
import X.C1692540u2L;
import X.C1692680u2Z;
import X.C1692950u30;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693280u3X;
import X.C1693290u3Y;
import X.C1693460u3p;
import X.C1693530u3w;
import X.C1693540u3x;
import X.C1693570u40;
import X.C1693640u47;
import X.C1693810u4O;
import X.C1693930u4a;
import X.C1693940u4b;
import X.C1694090u4q;
import X.C1694220u53;
import X.C1694230u54;
import X.C1694240u55;
import X.C1694250u56;
import X.C1694940u6D;
import X.C1695330u6q;
import X.C1695390u6w;
import X.C1CZ5;
import X.C470580IQr;
import X.C778260UYb;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1655406Tl;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC1693070u3C;
import X.InterfaceC1693560u3z;
import X.InterfaceC20176913qO;
import X.InterfaceC962570b2y;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.adcharge.ADChargeFeedComponent;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentMultipleOrderRefresh;
import com.ss.android.ugc.aweme.payment.experiment.FeedSeriesVIPEntBillCardExperiment;
import com.ss.android.ugc.aweme.payment.experiment.GotoPlayletPageAfterOneMoreAdExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAAContinuePlayRegisterFix;
import com.ss.android.ugc.aweme.payment.experiment.IAARefreshTimeOptimize;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.UnlockType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetGuideStyleV3StrategyExp;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.service.IPlayletPreloadUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletPreloadUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiAb;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiHotAb;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class ADChargeFeedComponent extends AbsChargeFeedComponent implements InterfaceC962570b2y, InterfaceC1693560u3z {
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11517J;
    public DoubleBallLoadingDialog K;
    public final Lazy L;
    public String M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f11518O;
    public final Lazy P;

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final String LJLJL() {
        return "ad_task";
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLILII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final String LLILLL() {
        return "ADChargeFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ADChargeFeedComponent";
    }

    @Override // X.C0LUL
    public final C1681230tk6 LJJIIJZLJL() {
        return (C1681230tk6) this.L.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final boolean LLILIL() {
        Aweme currentAweme;
        if (!this.j.LIZLLL(getCurrentAweme()) || ((currentAweme = getCurrentAweme()) != null && C1693080u3D.LIZLLL(currentAweme))) {
            return false;
        }
        return true;
    }

    public final IPlayerManager LLILZIL() {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            return feedPlayerContext.LJIIJ();
        }
        return null;
    }

    @Override // X.C0LUL
    public final boolean LJIIL() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return false;
        }
        PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
        if (!paidContentStatusMap.containInPaidMultipleVideo(currentAweme) && !paidContentStatusMap.containInPaidSingleVideo(currentAweme.getAid())) {
            if (!C1693080u3D.LJIILL(currentAweme)) {
                return false;
            }
            paidContentStatusMap.getClass();
            if (!PaidContentStatusMap.LJI) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        super.onDestroy();
        this.N.getValue().getClass();
        EventCenter.unregisterJsEventSubscriber("open_iaa_ad_container", (C1693530u3w) this.N.getValue());
        this.f11518O.getValue().getClass();
        EventCenter.unregisterJsEventSubscriber("jump_to_target_episode", (C1693540u3x) this.f11518O.getValue());
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLIFFJFJJ() {
        Aweme currentAweme;
        int iHashCode;
        Object next;
        Map<String, C1693460u3p> map;
        C1693460u3p c1693460u3p;
        Map<String, C1693460u3p> map2;
        C1693460u3p c1693460u3p2;
        if (IAARefreshTimeOptimize.LIZIZ() && (currentAweme = getCurrentAweme()) != null) {
            if (C1693090u3E.LJFF(currentAweme) || (C1694940u6D.LJII(currentAweme.seriesInfo) && !C1693080u3D.LIZJ(currentAweme))) {
                Disposable disposable = PaymentMonitor.LIZ;
                FragmentActivity nullableActivity = getNullableActivity();
                if (nullableActivity != null) {
                    iHashCode = nullableActivity.hashCode();
                } else {
                    iHashCode = 0;
                }
                String strValueOf = String.valueOf(iHashCode);
                String aid = currentAweme.getAid();
                if (strValueOf != null && strValueOf.length() != 0 && aid != null && aid.length() != 0) {
                    if (!C1693090u3E.LJFF(currentAweme) && (!C1694940u6D.LJII(currentAweme.seriesInfo) || C1693080u3D.LIZJ(currentAweme))) {
                        return;
                    }
                    Iterator it = ((ArrayList) PaymentMonitor.LIZLLL).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C470580IQr) next).LIZ, strValueOf)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C470580IQr c470580IQr = (C470580IQr) next;
                    if (c470580IQr != null && (map2 = c470580IQr.LIZIZ) != null) {
                        if (map2.containsKey(aid) && (c1693460u3p2 = map2.get(aid)) != null) {
                            c1693460u3p2.LIZLLL = Long.valueOf(System.currentTimeMillis());
                        }
                    } else {
                        C470580IQr c470580IQr2 = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) PaymentMonitor.LIZLLL);
                        if (c470580IQr2 != null && (map = c470580IQr2.LIZIZ) != null && map.containsKey(aid) && (c1693460u3p = map.get(aid)) != null) {
                            c1693460u3p.LIZLLL = Long.valueOf(System.currentTimeMillis());
                        }
                    }
                    ALog.i("PaymentMonitor", "recordIaaStartPlayTime, aid: " + aid + ", stack: " + PaymentMonitor.LIZLLL);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        CeWatchStatus ceWatchStatus;
        IAwemeService iAwemeServiceLJIJI;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams;
        boolean zBooleanValue;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer iSimPlayerLLIIJLIL2;
        Boolean bool;
        ISimPlayer iSimPlayerLLIIJLIL3;
        super.LJIIIZ();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        if (((Boolean) IAAContinuePlayRegisterFix.LIZ.getValue()).booleanValue()) {
            if (!this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
                return;
            }
            if (!this.f11522m) {
                LLIIJI();
                this.f11522m = true;
            }
        }
        if (this.H) {
            IPlayerManager iPlayerManagerLLILZIL = LLILZIL();
            if (iPlayerManagerLLILZIL != null && (iSimPlayerLLIIJLIL3 = iPlayerManagerLLILZIL.LLIIJLIL()) != null) {
                iSimPlayerLLIIJLIL3.setLoop(this.I);
            }
            this.H = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCurrentPageDataChange hasChangeLoop, reset to lastLoopStatus = ");
            sb.append(this.I);
            ALog.i("ADChargeFeedComponent", StringBuilderCache.release(sb));
        }
        if (this.j.LJIIJJI(getCurrentAweme())) {
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null) {
                videoItemParams = currentViewHolderP2.getVideoItemParams();
            } else {
                videoItemParams = null;
            }
            if (C1692680u2Z.LIZ(videoItemParams) && ((Number) FeedSeriesVIPEntBillCardExperiment.LIZIZ.getValue()).intValue() == 2) {
                IPlayerManager iPlayerManagerLLILZIL2 = LLILZIL();
                if (iPlayerManagerLLILZIL2 != null && (iSimPlayerLLIIJLIL2 = iPlayerManagerLLILZIL2.LLIIJLIL()) != null && (bool = (Boolean) iSimPlayerLLIIJLIL2.execCommand(C13QB.e)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                this.I = zBooleanValue;
                IPlayerManager iPlayerManagerLLILZIL3 = LLILZIL();
                if (iPlayerManagerLLILZIL3 != null && (iSimPlayerLLIIJLIL = iPlayerManagerLLILZIL3.LLIIJLIL()) != null) {
                    iSimPlayerLLIIJLIL.setLoop(false);
                }
                this.H = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCurrentPageDataChange change loopStatus to false, lastRecordStatus = ");
                sb2.append(this.I);
                ALog.i("ADChargeFeedComponent", StringBuilderCache.release(sb2));
            }
        }
        AdChargeConfig adChargeConfig = currentAweme.adChargeConfig;
        if (adChargeConfig == null) {
            return;
        }
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "compilation_play") && !adChargeConfig.hasPaid && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null && iAwemeServiceLJIJI.LJ(currentAweme) && (mixInfo = currentAweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && mixStatisStruct.currentEpisode == 1 && (currentViewHolderP = this.a.getCurrentViewHolderP()) != null) {
            currentViewHolderP.onViewHolderSelected(LJJLIL());
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        PreviewConfig previewConfigLJIJI = C1693080u3D.LJIJI(currentAweme);
        if (previewConfigLJIJI != null && previewConfigLJIJI.isPreview) {
            ceWatchStatus = CeWatchStatus.TRY;
        } else {
            ceWatchStatus = CeWatchStatus.NO_TRY;
        }
        PreloadAdUtils.LJI(interfaceC1659530tB6, new C1691350u0Q(CeButtonStatus.NONE, ceWatchStatus, CePaidEntrance.ALL, false));
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        getCurrentAweme();
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LJJZ(final Aweme aweme) {
        BaseFeedPlayerView baseFeedPlayerView;
        final VideoSurfaceHolder videoSurfaceHolderLJ;
        C1694250u56 c1694250u56LIZ = IAARefreshTimeOptimize.LIZ();
        if (c1694250u56LIZ != null && c1694250u56LIZ.LIZJ()) {
            IFeedViewHolder viewHolderByAwemeId = this.a.feedPlayerViewProxy().LIZ.getViewHolderByAwemeId(aweme.getAid());
            IFeedPlayerView feedPlayerView = null;
            if (viewHolderByAwemeId != null) {
                feedPlayerView = viewHolderByAwemeId.getFeedPlayerView();
            }
            if ((feedPlayerView instanceof BaseFeedPlayerView) && (baseFeedPlayerView = (BaseFeedPlayerView) feedPlayerView) != null && (videoSurfaceHolderLJ = baseFeedPlayerView.LJ()) != null) {
                videoSurfaceHolderLJ.LJ(new InterfaceC20176913qO() { // from class: X.0u3o
                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceDestroyed() {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                        PlayRequest playRequestLIZ;
                        ISimPlayer iSimPlayerLJIJJ;
                        ADChargeFeedComponent aDChargeFeedComponent = this.a;
                        Aweme aweme2 = aweme;
                        aDChargeFeedComponent.getClass();
                        C1694250u56 c1694250u56LIZ2 = IAARefreshTimeOptimize.LIZ();
                        int iHashCode = 0;
                        if (c1694250u56LIZ2 != null && c1694250u56LIZ2.LIZJ() && aweme2 != null) {
                            FeedPlayerContext feedPlayerContext = aDChargeFeedComponent.a.feedPlayerContext();
                            IPlayletPreloadUtilService iPlayletPreloadUtilServiceLIZLLL = PlayletPreloadUtilService.LIZLLL();
                            if (iPlayletPreloadUtilServiceLIZLLL != null && (playRequestLIZ = iPlayletPreloadUtilServiceLIZLLL.LIZ(aweme2, true, 0, surface, Boolean.TRUE)) != null) {
                                InterfaceC1969607gp interfaceC1969607gp = feedPlayerContext.LIZIZ.mPlayerController;
                                if (interfaceC1969607gp != null && (iSimPlayerLJIJJ = ((PlayerControllerV2) interfaceC1969607gp).LJIJJ()) != null) {
                                    iSimPlayerLJIJJ.prepareNext(playRequestLIZ);
                                }
                            } else {
                                feedPlayerContext.getClass();
                            }
                            C1694250u56 c1694250u56LIZ3 = IAARefreshTimeOptimize.LIZ();
                            if (c1694250u56LIZ3 == null || !c1694250u56LIZ3.LIZIZ()) {
                                Disposable disposable = PaymentMonitor.LIZ;
                                FragmentActivity nullableActivity = aDChargeFeedComponent.getNullableActivity();
                                if (nullableActivity != null) {
                                    iHashCode = nullableActivity.hashCode();
                                }
                                PaymentMonitor.LJIJI(String.valueOf(iHashCode), aweme2.getAid(), new LinkedHashMap());
                            }
                        }
                        VideoSurfaceHolder videoSurfaceHolder = videoSurfaceHolderLJ;
                        if (videoSurfaceHolder != null) {
                            videoSurfaceHolder.LJII(this);
                        }
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LJZI(C1681050tjo result) {
        Aweme aweme;
        C1694250u56 c1694250u56LIZ;
        Intrinsics.checkNotNullParameter(result, "result");
        C1694250u56 c1694250u56LIZ2 = IAARefreshTimeOptimize.LIZ();
        int iHashCode = 0;
        if (c1694250u56LIZ2 != null && c1694250u56LIZ2.LIZIZ() && result.LIZ && (aweme = result.LIZIZ) != null && (c1694250u56LIZ = IAARefreshTimeOptimize.LIZ()) != null && c1694250u56LIZ.LIZIZ()) {
            IPlayletPreloadUtilService iPlayletPreloadUtilServiceLIZLLL = PlayletPreloadUtilService.LIZLLL();
            if (iPlayletPreloadUtilServiceLIZLLL != null) {
                iPlayletPreloadUtilServiceLIZLLL.LIZJ(aweme, 921600L, Boolean.TRUE);
            }
            Disposable disposable = PaymentMonitor.LIZ;
            FragmentActivity nullableActivity = getNullableActivity();
            if (nullableActivity != null) {
                iHashCode = nullableActivity.hashCode();
            }
            PaymentMonitor.LJIJI(String.valueOf(iHashCode), aweme.getAid(), new LinkedHashMap());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadResult 加载数据完毕:");
        sb.append(result);
        Log.i("auto_slide_inner", StringBuilderCache.release(sb));
        super.LJZI(result);
    }

    public final boolean LLILZLL(C1693640u47 c1693640u47) {
        String eventType = this.a.getFeedParamP().getEventType();
        if (FeedPaymentMultipleOrderRefresh.LIZ() && C1693810u4O.LIZ(c1693640u47.LIZLLL) && Intrinsics.areEqual(eventType, "playlet")) {
            return false;
        }
        String eventType2 = this.a.getFeedParamP().getEventType();
        if (!FeedPaymentMultipleOrderRefresh.LIZ() || !C1693810u4O.LIZ(c1693640u47.LIZLLL) || !Intrinsics.areEqual(eventType2, "compilation_play")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v14 */
    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLI(C1693640u47 c1693640u47) {
        ?? r1;
        String aid;
        FragmentActivity nullableActivity;
        String seriesId;
        IVideoPendant iVideoPendantLIZIZ;
        Aweme currentAweme;
        Aweme currentAweme2;
        VideoItemParams videoItemParams;
        if (c1693640u47 == null) {
            return;
        }
        Boolean bool = c1693640u47.LJI;
        Boolean bool2 = Boolean.TRUE;
        VideoItemParams videoItemParams2 = null;
        if (Intrinsics.areEqual(bool, bool2)) {
            Disposable disposable = PaymentMonitor.LIZ;
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                videoItemParams = currentViewHolderP.getVideoItemParams();
            } else {
                videoItemParams = null;
            }
            PaymentMonitor.LJIIL(null, videoItemParams, c1693640u47, null);
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            if (fragmentActivityLJJLIIJ != null) {
                DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
            }
        }
        if (LLILZLL(c1693640u47)) {
            Log.i("ADChargeFeedComponent", "onPaySuccess 开始请求单集数据");
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "unlock");
            String enterFrom = this.a.getFeedParamP().getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            pairArr[1] = TuplesKt.to("enter_from", enterFrom);
            String previousPage = this.a.getFeedParamP().getPreviousPage();
            if (previousPage == null) {
                previousPage = "";
            }
            pairArr[2] = TuplesKt.to("previous_page", previousPage);
            String str = c1693640u47.LIZIZ;
            if (str == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("charge_aid", str);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Disposable disposable2 = PaymentMonitor.LIZ;
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null) {
                videoItemParams2 = currentViewHolderP2.getVideoItemParams();
            }
            PaymentMonitor.LJIIJJI(videoItemParams2, mapMutableMapOf);
            r1 = 1;
            LJJJJZI(c1693640u47.LIZIZ, getCurrentAweme(), false, true, c1693640u47.LJII, mapMutableMapOf, this.a.getFeedParamP(), null);
        } else {
            r1 = 1;
        }
        if (!LLILZLL(c1693640u47) && c1693640u47.LJII == r1) {
            if (this.n) {
                Log.i("ADChargeFeedComponent", "onPaySuccess 解锁多集 在解锁成功时请求金币任务完成");
                LJLL().al1(getContext());
            } else {
                EventBusWrapper.post(new C1136680fZn(r1));
            }
        }
        String str2 = c1693640u47.LIZIZ;
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null) {
            aid = currentAweme3.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str2, aid)) {
            String eventType = this.a.getFeedParamP().getEventType();
            if (!Intrinsics.areEqual(eventType, "playlet") && !Intrinsics.areEqual(eventType, "compilation_play") && (((currentAweme = getCurrentAweme()) == null || currentAweme.isSeriesAweme() || (currentAweme2 = getCurrentAweme()) == null || currentAweme2.isMixAweme()) && c1693640u47.LJII > r1)) {
                ((Boolean) GotoPlayletPageAfterOneMoreAdExperiment.LIZ.getValue()).booleanValue();
            }
        }
        if (c1693640u47 instanceof C1693930u4a) {
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            C1693930u4a c1693930u4a = (C1693930u4a) c1693640u47;
            int i = c1693930u4a.LIZLLL;
            String str3 = c1693930u4a.LIZIZ;
            String str4 = c1693930u4a.LJIIZILJ;
            List<Integer> list = c1693930u4a.LJFF;
            paidContentStatusMap.getClass();
            PaidContentStatusMap.LJIIJ(i, str3, str4, null, list);
        } else if (c1693640u47 instanceof C1693940u4b) {
            PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
            C1693940u4b c1693940u4b = (C1693940u4b) c1693640u47;
            int i2 = c1693940u4b.LIZLLL;
            String str5 = c1693940u4b.LIZIZ;
            String str6 = c1693940u4b.LJIIZILJ;
            List<Integer> list2 = c1693940u4b.LJFF;
            paidContentStatusMap2.getClass();
            PaidContentStatusMap.LJIIJ(i2, str5, str6, null, list2);
            if (PlayletAppWidgetGuideStyleV3StrategyExp.LIZ() && Intrinsics.areEqual(c1693940u4b.LJI, bool2)) {
                String string = c1693940u4b.LJ;
                if (string == null && ((nullableActivity = getNullableActivity()) == null || (string = Integer.valueOf(nullableActivity.hashCode()).toString()) == null)) {
                    string = "";
                }
                EventBusWrapper.post(new C1114070ezK(string, VideoType.SERIES.getType(), CeSaleType.IAA));
                if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot")) {
                    PaidContentStatusMap.LJIIL = r1;
                }
            }
        } else {
            PaidContentStatusMap paidContentStatusMap3 = PaidContentStatusMap.INSTANCE;
            int i3 = c1693640u47.LIZLLL;
            String str7 = c1693640u47.LIZIZ;
            paidContentStatusMap3.getClass();
            PaidContentStatusMap.LJIIJ(i3, str7, null, null, null);
        }
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 == null || (seriesId = currentAweme4.getSeriesId()) == null) {
            seriesId = "";
        }
        if (PlayletIncentiveRoiAb.LIZ() || PlayletIncentiveRoiHotAb.LIZ()) {
            HashMap<String, Integer> map = C778260UYb.LIZ;
            if (map.containsKey(seriesId)) {
                map.put(seriesId, 0);
            }
            IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
                iVideoPendantLIZIZ.startPendantCount();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLII(String str) {
        int iHashCode;
        boolean z;
        Map<String, C1693460u3p> map;
        C1693460u3p c1693460u3pRemove;
        Long l;
        long jLongValue;
        Map<String, C1693460u3p> map2;
        C1693460u3p c1693460u3p;
        C1693460u3p c1693460u3pRemove2;
        Long l2;
        long jLongValue2;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            if (C1693090u3E.LJFF(currentAweme) || (C1694940u6D.LJII(currentAweme.seriesInfo) && !C1693080u3D.LIZJ(currentAweme))) {
                FragmentActivity nullableActivity = getNullableActivity();
                if (nullableActivity != null) {
                    iHashCode = nullableActivity.hashCode();
                } else {
                    iHashCode = 0;
                }
                String strValueOf = String.valueOf(iHashCode);
                String eventType = getEventType();
                Disposable disposable = PaymentMonitor.LIZ;
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                String aid = currentAweme.getAid();
                if (strValueOf != null && strValueOf.length() != 0 && aid != null && aid.length() != 0) {
                    Map<String, Set<String>> map3 = PaymentMonitor.LJ;
                    if (map3.containsKey(strValueOf)) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) map3;
                        Set set = (Set) linkedHashMap.get(strValueOf);
                        if (set != null && set.contains(aid)) {
                            return;
                        }
                        Set set2 = (Set) linkedHashMap.get(strValueOf);
                        if (set2 != null) {
                            set2.add(aid);
                        }
                    } else {
                        map3.put(strValueOf, SetsKt__SetsKt.mutableSetOf(aid));
                    }
                    List<C470580IQr> list = PaymentMonitor.LIZLLL;
                    if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                        z = false;
                    } else {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((C470580IQr) it.next()).LIZ, strValueOf)) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    }
                    Disposable disposable2 = PaymentMonitor.LIZ;
                    long jLongValue3 = 0;
                    if (!z) {
                        List<C470580IQr> list2 = PaymentMonitor.LIZLLL;
                        C470580IQr c470580IQr = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) list2);
                        if (c470580IQr != null && (map2 = c470580IQr.LIZIZ) != null && map2.containsKey(aid) && (c1693460u3p = map2.get(aid)) != null && c1693460u3p.LIZ != null && (c1693460u3pRemove2 = map2.remove(aid)) != null && (l2 = c1693460u3pRemove2.LIZ) != null) {
                            long jLongValue4 = l2.longValue();
                            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue4;
                            Long l3 = c1693460u3pRemove2.LIZJ;
                            if (l3 != null) {
                                jLongValue2 = l3.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                            long j = jLongValue4 - jLongValue2;
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            Long l4 = c1693460u3pRemove2.LIZLLL;
                            if (l4 != null) {
                                jLongValue3 = l4.longValue();
                            }
                            PaymentMonitor.LJIJJ(jCurrentTimeMillis, j, jCurrentTimeMillis2 - jLongValue3, eventType, currentAweme, c1693460u3pRemove2.LJI, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_same_page", "0")));
                        }
                        ((ArrayList) list2).add(new C470580IQr(strValueOf));
                        ALog.i("PaymentMonitor", "recordIaaResumeTime; add record, not same containerHashCode, stack: " + list2);
                        return;
                    }
                    C470580IQr c470580IQr2 = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) PaymentMonitor.LIZLLL);
                    while (c470580IQr2 != null && !Intrinsics.areEqual(c470580IQr2.LIZ, strValueOf)) {
                        List<C470580IQr> list3 = PaymentMonitor.LIZLLL;
                        CollectionsKt__MutableCollectionsKt.removeLast(list3);
                        c470580IQr2 = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) list3);
                    }
                    C470580IQr c470580IQr3 = (C470580IQr) CollectionsKt___CollectionsKt.lastOrNull((List) PaymentMonitor.LIZLLL);
                    if (c470580IQr3 == null || (map = c470580IQr3.LIZIZ) == null) {
                        return;
                    }
                    if (map.containsKey(aid)) {
                        C1693460u3p c1693460u3p2 = map.get(aid);
                        if (c1693460u3p2 == null || c1693460u3p2.LIZ == null || (c1693460u3pRemove = map.remove(aid)) == null || (l = c1693460u3pRemove.LIZ) == null) {
                            return;
                        }
                        long jLongValue5 = l.longValue();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Long l5 = c1693460u3pRemove.LIZLLL;
                        if (l5 != null) {
                            jLongValue = l5.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        long j2 = jCurrentTimeMillis3 - jLongValue;
                        Long l6 = c1693460u3pRemove.LIZJ;
                        if (l6 != null) {
                            jLongValue3 = l6.longValue();
                        }
                        PaymentMonitor.LJIJJ(System.currentTimeMillis() - jLongValue5, jLongValue5 - jLongValue3, j2, eventType, currentAweme, c1693460u3pRemove.LJI, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_same_page", ProfileManager.VERSION)));
                        return;
                    }
                    map.put(aid, new C1693460u3p(null, Long.valueOf(System.currentTimeMillis()), null, eventType, currentAweme, null, 76));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADChargeFeedComponent(InterfaceC1659530tB6 feedContext, C1692540u2L factory) {
        super(feedContext, factory);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.I = true;
        this.f11517J = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 735));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(feedContext, this, 65));
        new ArrayList();
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 737));
        this.f11518O = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 736));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 734));
    }

    @Override // X.InterfaceC1693560u3z
    public final void LJJJJLI(int i, String str) {
        BaseListFragmentPanel baseListFragmentPanel;
        if (!Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "playlet")) {
            return;
        }
        Context context = getContext();
        Integer numValueOf = null;
        if (context != null) {
            numValueOf = Integer.valueOf(context.hashCode());
        }
        String strValueOf = String.valueOf(numValueOf);
        if (str != null && Intrinsics.areEqual(strValueOf, str)) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
                List<Aweme> items = baseListFragmentPanel.getAdapter().getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                Iterator<Aweme> it = items.iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().getSeriesCurrentEpisode() == i) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (baseListFragmentPanel.getViewPager().getCurrentItem() != i2 && i2 >= 0 && i2 < baseListFragmentPanel.getAdapter().getCount()) {
                    baseListFragmentPanel.getViewPager().setCanTouch(false);
                    baseListFragmentPanel.getViewPager().setDisableScroll(true);
                    baseListFragmentPanel.getViewPager().LJJIL(i2, true);
                    baseListFragmentPanel.getViewPager().setDisableScroll(false);
                    baseListFragmentPanel.getViewPager().setCanTouch(true);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        ViewModelProvider viewModelProviderOf;
        super.onViewCreated(view, bundle);
        this.N.getValue().getClass();
        EventCenter.registerJsEventSubscriber("open_iaa_ad_container", (C1693530u3w) this.N.getValue());
        this.f11518O.getValue().getClass();
        EventCenter.registerJsEventSubscriber("jump_to_target_episode", (C1693540u3x) this.f11518O.getValue());
        ((C1691750u14) this.f11517J.getValue()).f.observe(LJJLIIJ(), new C03FD(new ALambdaS897S0100000_13(this, 598)));
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (viewModelProviderOf = ViewModelProviders.of(activity)) != null) {
            viewModelProviderOf.get(C1681250tk8.class);
        }
        if (LJJLIIJ() != null) {
            ViewModelProviders.of(LJJLIIJ()).get(C1693570u40.class);
        }
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            this.a.feedPlayerContext().observer(nullableActivity, new FeedPlayContextObserver() { // from class: X.0tph
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.C0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                    if (Intrinsics.areEqual(this.a.getEventType(), "playlet")) {
                        ADChargeFeedComponent aDChargeFeedComponent = this.a;
                        PreloadAdUtils.LJFF(aDChargeFeedComponent.a, aDChargeFeedComponent.LJJLIL(), param.LJFF());
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    String aid;
                    int iIntValue;
                    String id;
                    MutableLiveData<Integer> mutableLiveData;
                    MutableLiveData<Integer> mutableLiveData2;
                    Integer value;
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRenderFirstFrame pos:");
                    sb.append(param.LIZJ());
                    sb.append(" id: ");
                    sb.append(param.getId());
                    Log.i("auto_slide_inner", StringBuilderCache.release(sb));
                    ADChargeFeedComponent aDChargeFeedComponent = this.a;
                    if (Intrinsics.areEqual(aDChargeFeedComponent.getEventType(), "playlet")) {
                        C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
                        if (!c1692520u2J.LJFF(aDChargeFeedComponent.getCurrentAweme()) || c1692520u2J.LJII(aDChargeFeedComponent.getCurrentAweme())) {
                            String str = aDChargeFeedComponent.M;
                            Aweme currentAweme = aDChargeFeedComponent.getCurrentAweme();
                            String aid2 = null;
                            if (currentAweme != null) {
                                aid = currentAweme.getAid();
                            } else {
                                aid = null;
                            }
                            if (!Intrinsics.areEqual(str, aid)) {
                                C1691750u14 c1691750u14 = (C1691750u14) aDChargeFeedComponent.f11517J.getValue();
                                if (c1691750u14 != null && (mutableLiveData2 = c1691750u14.h) != null && (value = mutableLiveData2.getValue()) != null) {
                                    iIntValue = value.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("addCountForOpenSlideMode ");
                                sb2.append(iIntValue);
                                sb2.append(", ");
                                PlayerFirstFrameEvent playerFirstFrameEventLIZLLL = param.LIZLLL();
                                if (playerFirstFrameEventLIZLLL != null) {
                                    id = playerFirstFrameEventLIZLLL.getId();
                                } else {
                                    id = null;
                                }
                                sb2.append(id);
                                Log.i("auto_slide_inner", StringBuilderCache.release(sb2));
                                int i = iIntValue + 1;
                                C1691750u14 c1691750u142 = (C1691750u14) aDChargeFeedComponent.f11517J.getValue();
                                if (c1691750u142 != null && (mutableLiveData = c1691750u142.h) != null) {
                                    mutableLiveData.setValue(Integer.valueOf(i));
                                }
                                Aweme currentAweme2 = aDChargeFeedComponent.getCurrentAweme();
                                if (currentAweme2 != null) {
                                    aid2 = currentAweme2.getAid();
                                }
                                aDChargeFeedComponent.M = aid2;
                            }
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
    }

    @Override // X.InterfaceC962570b2y
    public final void LJIJ(String str, String str2, Map<String, String> extraParam) {
        Integer numValueOf;
        FeedParam feedParamLJJ;
        CeWatchStatus ceWatchStatus;
        boolean z;
        String paymentEntranceKey;
        C1695330u6q c1695330u6qLIZIZ;
        String eventType;
        String previousPage;
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf2;
        Integer numValueOf3;
        C1693290u3Y c1693290u3YLIZ;
        String playSlideMethod;
        String seriesId;
        String seriesId2;
        int i;
        String seriesId3;
        String seriesId4;
        IPaymentService iPaymentServiceLJIILJJIL;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ2;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        VideoItemParams videoItemParams2;
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        Context context = getContext();
        DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = null;
        if (context != null) {
            numValueOf = Integer.valueOf(context.hashCode());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        if (str != null && Intrinsics.areEqual(strValueOf, str)) {
            if (str2 != null && !Intrinsics.areEqual(str2, this.a.getFeedParamP().getEventType())) {
                return;
            }
            Aweme currentAweme = getCurrentAweme();
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if (currentViewHolderP != null && (videoItemParams2 = currentViewHolderP.getVideoItemParams()) != null) {
                feedParamLJJ = videoItemParams2.LJJ();
            } else {
                feedParamLJJ = null;
            }
            CeButtonStatus ceButtonStatus = CeButtonStatus.EMPHASIZE;
            if (!C1693090u3E.LJ(getCurrentAweme())) {
                ceWatchStatus = CeWatchStatus.NO_TRY;
            } else {
                ceWatchStatus = CeWatchStatus.TRY_END;
            }
            CePaidEntrance cePaidEntrance = CePaidEntrance.AUTO_SHOW_LIKEBLOCK;
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null && (entertainmentUIConfig = currentAweme2.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && list.size() == 2) {
                z = true;
            } else {
                z = false;
            }
            Map<String, String> mapLIZIZ = C1691380u0T.LIZ(currentAweme, feedParamLJJ, CeButtonClickType.CLICK, new C1691350u0Q(ceButtonStatus, ceWatchStatus, cePaidEntrance, z), "ADChargeFeedComponent").LIZIZ();
            mapLIZIZ.putAll(extraParam);
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null && (videoItemParams = currentViewHolderP2.getVideoItemParams()) != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
                paymentEntranceKey = feedParamLJJ2.getPaymentEntranceKey();
            } else {
                paymentEntranceKey = null;
            }
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                if (paymentEntranceKey != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null && (interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(currentAweme3.getAid(), paymentEntranceKey)) != null) {
                    FragmentActivity nullableActivity = getNullableActivity();
                    if (nullableActivity != null && !nullableActivity.isFinishing()) {
                        FragmentActivity nullableActivity2 = getNullableActivity();
                        if (nullableActivity2 != null) {
                            C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                            DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                            InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0u3r
                                @Override // X.InterfaceC1655406Tl
                                public final void LIZ() {
                                }
                            };
                            c1345490l0a.getClass();
                            doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(nullableActivity2, cancelType, interfaceC1655406Tl);
                            doubleBallLoadingDialogLIZIZ.setNoMessage();
                            doubleBallLoadingDialogLIZIZ.setBackgroundEmpty();
                        }
                        this.K = doubleBallLoadingDialogLIZIZ;
                    }
                    interfaceC1685090tqKLJI.LJJIII(mapLIZIZ, Boolean.FALSE, false, new ALambdaS897S0100000_13(this, 599));
                    return;
                }
                Aweme currentAweme4 = getCurrentAweme();
                if (currentAweme4 != null) {
                    c1695330u6qLIZIZ = C1695390u6w.LIZIZ(currentAweme4);
                } else {
                    c1695330u6qLIZIZ = null;
                }
                Aweme currentAweme5 = getCurrentAweme();
                FeedParam feedParamP = this.a.getFeedParamP();
                if (feedParamP != null) {
                    eventType = feedParamP.getEventType();
                } else {
                    eventType = null;
                }
                FeedParam feedParamP2 = this.a.getFeedParamP();
                if (feedParamP2 != null) {
                    previousPage = feedParamP2.getPreviousPage();
                } else {
                    previousPage = null;
                }
                Map<String, String> mapLIZ = C1691100u01.LIZ(currentAweme5, eventType, previousPage, null, null, false);
                InterfaceC1693070u3C interfaceC1693070u3CLIZJ = PlayletServiceProvider.INSTANCE.getPlayletHelper().LIZJ(LJJLIIJ());
                if (interfaceC1693070u3CLIZJ != null) {
                    Aweme currentAweme6 = getCurrentAweme();
                    if (currentAweme6 != null) {
                        seriesId4 = currentAweme6.getSeriesId();
                    } else {
                        seriesId4 = null;
                    }
                    lValueOf = Long.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZJ(seriesId4));
                } else {
                    lValueOf = null;
                }
                mapLIZ.put("pre_current_episode", String.valueOf(lValueOf));
                if (interfaceC1693070u3CLIZJ != null) {
                    Aweme currentAweme7 = getCurrentAweme();
                    if (currentAweme7 != null) {
                        seriesId3 = currentAweme7.getSeriesId();
                    } else {
                        seriesId3 = null;
                    }
                    lValueOf2 = Long.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZIZ(seriesId3));
                } else {
                    lValueOf2 = null;
                }
                mapLIZ.put("enter_episode", String.valueOf(lValueOf2));
                if (interfaceC1693070u3CLIZJ != null) {
                    SeriesViewModel seriesViewModel = ((C1694090u4q) interfaceC1693070u3CLIZJ).LIZ;
                    if (seriesViewModel != null) {
                        i = seriesViewModel.K;
                    } else {
                        i = 0;
                    }
                    numValueOf2 = Integer.valueOf(i);
                } else {
                    numValueOf2 = null;
                }
                mapLIZ.put("is_related_bar", String.valueOf(numValueOf2));
                if (interfaceC1693070u3CLIZJ != null) {
                    Aweme currentAweme8 = getCurrentAweme();
                    if (currentAweme8 != null) {
                        seriesId2 = currentAweme8.getSeriesId();
                    } else {
                        seriesId2 = null;
                    }
                    numValueOf3 = Integer.valueOf(((C1694090u4q) interfaceC1693070u3CLIZJ).LIZLLL(seriesId2));
                } else {
                    numValueOf3 = null;
                }
                mapLIZ.put("is_free_watch_btn", String.valueOf(numValueOf3));
                if (interfaceC1693070u3CLIZJ != null) {
                    Aweme currentAweme9 = getCurrentAweme();
                    if (currentAweme9 != null) {
                        seriesId = currentAweme9.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    String strLIZ = ((C1694090u4q) interfaceC1693070u3CLIZJ).LIZ(seriesId);
                    if (strLIZ != null) {
                        mapLIZ.put("advertise_param", strLIZ);
                    }
                }
                String str3 = "";
                if (c1695330u6qLIZIZ != null) {
                    C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZIZ, "");
                    c1693280u3X.LIZJ = getContext();
                    c1693280u3X.LJ = mapLIZ;
                    c1693290u3YLIZ = c1693280u3X.LIZ();
                } else {
                    c1693290u3YLIZ = null;
                }
                final HashMap map = new HashMap();
                map.putAll(C1692950u30.LIZ(getCurrentAweme(), null));
                map.put("enter_from", this.a.getFeedParamP().getEventType());
                map.put("previous_page", this.a.getFeedParamP().getPreviousPage());
                Aweme currentAweme10 = getCurrentAweme();
                if (currentAweme10 != null && (playSlideMethod = currentAweme10.getPlaySlideMethod()) != null) {
                    str3 = playSlideMethod;
                }
                map.put("play_video_method", str3);
                map.put("ce_paid_entrance", CePaidEntrance.AD_ENTRANCE.getValue());
                map.put("is_landscape_status", "0");
                if (!extraParam.isEmpty()) {
                    map.putAll(extraParam);
                }
                if (c1693290u3YLIZ != null) {
                    FragmentActivity nullableActivity3 = getNullableActivity();
                    if (nullableActivity3 != null && !nullableActivity3.isFinishing()) {
                        FragmentActivity nullableActivity4 = getNullableActivity();
                        if (nullableActivity4 != null) {
                            C1345490l0a c1345490l0a2 = DoubleBallLoadingDialog.Companion;
                            DoubleBallLoadingDialog.CancelType cancelType2 = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                            InterfaceC1655406Tl interfaceC1655406Tl2 = new InterfaceC1655406Tl() { // from class: X.0u3s
                                @Override // X.InterfaceC1655406Tl
                                public final void LIZ() {
                                }
                            };
                            c1345490l0a2.getClass();
                            doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(nullableActivity4, cancelType2, interfaceC1655406Tl2);
                            doubleBallLoadingDialogLIZIZ.setNoMessage();
                            doubleBallLoadingDialogLIZIZ.setBackgroundEmpty();
                        }
                        this.K = doubleBallLoadingDialogLIZIZ;
                    }
                    IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
                    if (iPaymentServiceLJIILJJIL2 != null) {
                        iPaymentServiceLJIILJJIL2.LJIIIZ(c1693290u3YLIZ, new C1CZ5() { // from class: com.ss.android.ugc.aweme.payment.adcharge.ADChargeFeedComponent$showAdDirectly$3
                            @Override // X.C1CZ5
                            public final void LJI(Long l) {
                            }

                            @Override // X.C1CZ5
                            public final void LJIJI() {
                            }

                            @Override // X.C1CZ5
                            public final void LJLJJI(C1670160tSF params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJII(C960790b06 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJIIJ(C960800b07 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJIILIIL(C1684710tpi params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJIILJJIL(C1695330u6q paymentData) {
                                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                            }

                            @Override // X.C1CZ5
                            public final void LJJI(C1694220u53 params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJJJLZIJ(C964790b6Y params) {
                                Intrinsics.checkNotNullParameter(params, "params");
                            }

                            @Override // X.C1CZ5
                            public final void LJJ(C1694230u54 params) {
                                Integer numValueOf4;
                                NextLiveData<C1694240u55> nextLiveData;
                                Intrinsics.checkNotNullParameter(params, "params");
                                C1694240u55 c1694240u55 = new C1694240u55();
                                ADChargeFeedComponent aDChargeFeedComponent = this.a;
                                c1694240u55.LIZ = UnlockType.UNLOCK_PROGRESS.getType();
                                c1694240u55.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(params.LIZIZ, Integer.valueOf(params.LIZ)));
                                Context context2 = aDChargeFeedComponent.getContext();
                                if (context2 != null) {
                                    numValueOf4 = Integer.valueOf(context2.hashCode());
                                } else {
                                    numValueOf4 = null;
                                }
                                c1694240u55.LJFF = String.valueOf(numValueOf4);
                                c1694240u55.LIZJ = params.LIZJ;
                                c1694240u55.LIZLLL = params.LIZLLL;
                                c1694240u55.LJ = params.LJ;
                                C1681230tk6 c1681230tk6 = (C1681230tk6) this.a.L.getValue();
                                if (c1681230tk6 != null && (nextLiveData = c1681230tk6.c) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("更新解锁进度，");
                                    sb.append(params);
                                    sb.append(' ');
                                    ALog.i("ADChargeFeedComponent", StringBuilderCache.release(sb));
                                    nextLiveData.postValue(c1694240u55);
                                }
                            }

                            @Override // X.C1CZ5
                            public final void LJFF(C1694220u53 params) {
                                List<Integer> list2;
                                C1693640u47 c1693640u47;
                                int type;
                                OrderType orderType;
                                Integer numValueOf4;
                                LifecycleCoroutineScope lifecycleScope;
                                LifecycleCoroutineScope lifecycleScope2;
                                Intrinsics.checkNotNullParameter(params, "params");
                                String str4 = params.LIZLLL;
                                if (str4 == null || str4.length() == 0 || (list2 = params.LIZIZ) == null || list2.isEmpty() || params.LIZ == 2) {
                                    return;
                                }
                                ADChargeFeedComponent aDChargeFeedComponent = this.a;
                                Integer num = params.LJFF;
                                String str5 = params.LJ;
                                aDChargeFeedComponent.getClass();
                                int type2 = VideoType.SERIES.getType();
                                if (num != null && num.intValue() == type2) {
                                    C1693940u4b c1693940u4b = new C1693940u4b();
                                    c1693940u4b.LJIIZILJ = str5;
                                    c1693640u47 = c1693940u4b;
                                } else {
                                    int type3 = VideoType.MIX.getType();
                                    if (num != null && num.intValue() == type3) {
                                        C1693930u4a c1693930u4a = new C1693930u4a();
                                        c1693930u4a.LJIIZILJ = str5;
                                        c1693640u47 = c1693930u4a;
                                    } else {
                                        c1693640u47 = new C1693640u47();
                                    }
                                }
                                ADChargeFeedComponent aDChargeFeedComponent2 = this.a;
                                c1693640u47.LIZ = PayStatus.SUCCESS.getType();
                                c1693640u47.LIZIZ = params.LIZLLL;
                                Integer num2 = params.LJFF;
                                if (num2 != null) {
                                    type = num2.intValue();
                                } else {
                                    type = VideoType.AWEME.getType();
                                }
                                c1693640u47.LIZJ = type;
                                List<Integer> arrayList = params.LIZIZ;
                                if (arrayList == null) {
                                    arrayList = new ArrayList<>();
                                }
                                c1693640u47.LJFF = arrayList;
                                List<Integer> list3 = params.LIZIZ;
                                if (list3 != null && list3.size() > 1) {
                                    orderType = OrderType.MULTIPLE_CONTENT;
                                } else {
                                    orderType = OrderType.SINGLE_CONTENT;
                                }
                                c1693640u47.LIZLLL = orderType.getType();
                                Context context2 = aDChargeFeedComponent2.getContext();
                                if (context2 != null) {
                                    numValueOf4 = Integer.valueOf(context2.hashCode());
                                } else {
                                    numValueOf4 = null;
                                }
                                c1693640u47.LJ = String.valueOf(numValueOf4);
                                c1693640u47.LJI = Boolean.TRUE;
                                c1693640u47.LJIIJJI = "iaa";
                                PaymentMonitor.LJIILIIL(c1693640u47, "iaa");
                                FragmentActivity fragmentActivityLJJLIIJ = this.a.LJJLIIJ();
                                if (fragmentActivityLJJLIIJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(fragmentActivityLJJLIIJ)) != null) {
                                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$1(this.a, c1693640u47, params, null), 3, null);
                                }
                                FragmentActivity fragmentActivityLJJLIIJ2 = this.a.LJJLIIJ();
                                if (fragmentActivityLJJLIIJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivityLJJLIIJ2)) != null) {
                                    lifecycleScope.launchWhenResumed(new ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$2(this.a, params, map, null));
                                }
                            }
                        }, map, new ALambdaS897S0100000_13(this, 600));
                    }
                }
            }
        }
    }
}
