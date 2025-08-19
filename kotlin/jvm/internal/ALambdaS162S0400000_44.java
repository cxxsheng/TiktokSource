package kotlin.jvm.internal;

import X.C19SF;
import X.C20199413u1;
import X.C21505818zF;
import X.InterfaceC1659530tB6;
import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.aweme.smart_client_api.IArtSorterService;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.reward.RewardOneMoreManager;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.mannor.method.download.MannorSubscribeDownloadAppAdMethod;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.strategy.BdpHostStrategyServiceImpl$getAdapterCallback$1;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ALambdaS162S0400000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS162S0400000_44 aLambdaS162S0400000_44) {
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aLambdaS162S0400000_44.l3;
        gamePromoteFeedAnchorImpl.d = true;
        gamePromoteFeedAnchorImpl.LJJIJLIJ((VideoItemParams) aLambdaS162S0400000_44.l2, (CommonAnchorBasicInfoStruct) aLambdaS162S0400000_44.l0, (JSONObject) aLambdaS162S0400000_44.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS162S0400000_44 aLambdaS162S0400000_44) throws JSONException {
        AdJs2NativeParams adJs2NativeParams = (AdJs2NativeParams) aLambdaS162S0400000_44.l1;
        ExcitingAdParamsModel adParamsModel = (ExcitingAdParamsModel) aLambdaS162S0400000_44.l0;
        Intrinsics.checkNotNullExpressionValue(adParamsModel, "adParamsModel");
        RewardOneMoreManager.LJII(adJs2NativeParams, adParamsModel, (VideoCacheModel) aLambdaS162S0400000_44.l3, ((Ref.IntRef) aLambdaS162S0400000_44.l2).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS162S0400000_44 aLambdaS162S0400000_44) {
        ((MannorSubscribeDownloadAppAdMethod) aLambdaS162S0400000_44.l3).LIZLLL();
        IMannorDownloadHandler iMannorDownloadHandler = ((C21505818zF) aLambdaS162S0400000_44.l1).LJIILIIL;
        if (iMannorDownloadHandler != null) {
            iMannorDownloadHandler.subscribe((Context) aLambdaS162S0400000_44.l0, (JSONObject) aLambdaS162S0400000_44.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.13u1, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS162S0400000_44 aLambdaS162S0400000_44) {
        Object objCreateFailure;
        String str;
        FeedPlayerContext feedPlayerContext;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        final GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aLambdaS162S0400000_44.l3;
        final CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = (CommonAnchorBasicInfoStruct) aLambdaS162S0400000_44.l0;
        Fragment fragment = (Fragment) aLambdaS162S0400000_44.l1;
        final VideoItemParams videoItemParams = (VideoItemParams) aLambdaS162S0400000_44.l2;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindVM gameName = ");
            AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.desc;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("，gameId = ");
            sb.append(commonAnchorBasicInfoStruct.id);
            gamePromoteFeedAnchorImpl.LJJIIZ(StringBuilderCache.release(sb));
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) gamePromoteFeedAnchorImpl.LJIJJLI(FeedItemFragmentVM.class, fragment);
            AObjectS95S0200000_44 aObjectS95S0200000_44 = new AObjectS95S0200000_44(gamePromoteFeedAnchorImpl, commonAnchorBasicInfoStruct, 0);
            gamePromoteFeedAnchorImpl.h = aObjectS95S0200000_44;
            gamePromoteFeedAnchorImpl.i = new AObjectS95S0200000_44(gamePromoteFeedAnchorImpl, commonAnchorBasicInfoStruct, 1);
            if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.i) != null) {
                qLiveData2.observe(fragment, aObjectS95S0200000_44);
            }
            AObjectS95S0200000_44 aObjectS95S0200000_442 = gamePromoteFeedAnchorImpl.i;
            if (aObjectS95S0200000_442 != null && feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.h) != null) {
                qLiveData.observe(fragment, aObjectS95S0200000_442);
            }
            String str2 = commonAnchorBasicInfoStruct.extra;
            if (str2 == null) {
                str2 = "{}";
            }
            boolean z = false;
            if (new JSONObject(str2).optBoolean("sub_title_change_control_by_play_progress", false)) {
                ?? r1 = new FeedPlayContextObserver() { // from class: X.13u1
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str3, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str3, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.C0;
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
                    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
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
                    public final void yF(boolean z2) {
                        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z2);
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
                        long j;
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                        AnchorAnimation anchorAnimation = commonAnchorBasicInfoStruct.animation;
                        if (anchorAnimation != null) {
                            j = anchorAnimation.delay;
                        } else {
                            j = 0;
                        }
                        long jLJFF = (long) ((param.LJFF() / 100) * param.LIZLLL());
                        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl2 = gamePromoteFeedAnchorImpl;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("animationDelayTime = ");
                        sb2.append(j);
                        sb2.append(" --- currentVideoPlayDuration=");
                        sb2.append(jLJFF);
                        gamePromoteFeedAnchorImpl2.LJJIIZ(StringBuilderCache.release(sb2));
                        if (jLJFF >= j) {
                            GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl3 = gamePromoteFeedAnchorImpl;
                            if (!gamePromoteFeedAnchorImpl3.e) {
                                InterfaceC21562519Ka interfaceC21562519KaLJJIII = gamePromoteFeedAnchorImpl3.LJJIII(videoItemParams);
                                if (interfaceC21562519KaLJJIII != null) {
                                    interfaceC21562519KaLJJIII.L(AnchorAnimationType.Double);
                                }
                                gamePromoteFeedAnchorImpl.e = true;
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str3) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str3);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param, String str3, boolean z2) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }
                };
                gamePromoteFeedAnchorImpl.j = r1;
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != 0) {
                    feedPlayerContext.observerForever(r1);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("feedItemFragmentVM is null ? ");
            if (feedItemFragmentVM != null) {
                z = true;
            }
            sb2.append(z);
            gamePromoteFeedAnchorImpl.LJJIIZ(StringBuilderCache.release(sb2));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.GamePromoteFeedAnchorImpl$observeVM$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl2 = (GamePromoteFeedAnchorImpl) aLambdaS162S0400000_44.l3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("observeVM exception=");
            sb3.append(thM1869exceptionOrNullimpl);
            gamePromoteFeedAnchorImpl2.LJJIIZI(StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS162S0400000_44 aLambdaS162S0400000_44) {
        Object objCreateFailure;
        String str;
        FeedPlayerContext feedPlayerContext;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aLambdaS162S0400000_44.l3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = (CommonAnchorBasicInfoStruct) aLambdaS162S0400000_44.l0;
        Fragment fragment = (Fragment) aLambdaS162S0400000_44.l1;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS162S0400000_44.l2;
        try {
            StringBuilder sb = new StringBuilder("removeVM gameName = ");
            AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.desc;
            objCreateFailure = null;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("，gameId = ");
            sb.append(commonAnchorBasicInfoStruct.id);
            gamePromoteFeedAnchorImpl.LJJIIZ(sb.toString());
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) gamePromoteFeedAnchorImpl.LJIJJLI(FeedItemFragmentVM.class, fragment);
            AObjectS95S0200000_44 aObjectS95S0200000_44 = gamePromoteFeedAnchorImpl.h;
            if (aObjectS95S0200000_44 != null) {
                if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.i) != null) {
                    qLiveData2.removeObserver(aObjectS95S0200000_44);
                }
                gamePromoteFeedAnchorImpl.h = null;
            }
            AObjectS95S0200000_44 aObjectS95S0200000_442 = gamePromoteFeedAnchorImpl.i;
            if (aObjectS95S0200000_442 != null) {
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.h) != null) {
                    qLiveData.removeObserver(aObjectS95S0200000_442);
                }
                gamePromoteFeedAnchorImpl.i = null;
            }
            C20199413u1 c20199413u1 = gamePromoteFeedAnchorImpl.j;
            if (c20199413u1 != null) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext.removeObserverForever(c20199413u1);
                }
                gamePromoteFeedAnchorImpl.j = null;
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.GamePromoteFeedAnchorImpl$removeObserveVM$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl2 = (GamePromoteFeedAnchorImpl) aLambdaS162S0400000_44.l3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            gamePromoteFeedAnchorImpl2.LJJIIZI("removeObserveVM exception=" + thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS162S0400000_44 aLambdaS162S0400000_44) {
        String str;
        List<TextExtraStruct> list = (List) aLambdaS162S0400000_44.l2;
        MensaParams mensaParams = (MensaParams) aLambdaS162S0400000_44.l1;
        MensaContext mensaContext = (MensaContext) aLambdaS162S0400000_44.l0;
        TrackerDescObserver trackerDescObserver = (TrackerDescObserver) aLambdaS162S0400000_44.l3;
        for (TextExtraStruct textExtraStruct : list) {
            if (textExtraStruct.getType() == 1 && !mensaParams.LJI().get(textExtraStruct.hashCode(), false)) {
                mensaParams.LJI().put(textExtraStruct.hashCode(), true);
                Intrinsics.checkNotNull(textExtraStruct);
                C19SF.LIZLLL(mensaContext, textExtraStruct);
                if (textExtraStruct.isCommerce()) {
                    trackerDescObserver.getClass();
                    TrackerDescObserver.LJIILL(mensaContext, "btn", "ad_hashtag");
                } else {
                    trackerDescObserver.getClass();
                    TrackerDescObserver.LJIILL(mensaContext, "btn", "hashtag");
                }
            } else if (textExtraStruct.getType() == 0) {
                mensaParams.LJI().put(textExtraStruct.hashCode(), true);
                int subtype = textExtraStruct.getSubtype();
                if (subtype != 1) {
                    if (subtype != 2 && subtype != 5 && subtype != 9) {
                        str = "at";
                    } else {
                        str = UGCMonitor.EVENT_COMMENT;
                    }
                } else {
                    str = "co_shoot";
                }
                trackerDescObserver.getClass();
                TrackerDescObserver.LJIILL(mensaContext, "btn", str);
            } else if (textExtraStruct.getType() == 5 || textExtraStruct.getType() == 65285) {
                mensaParams.LJI().put(textExtraStruct.hashCode(), true);
                trackerDescObserver.getClass();
                TrackerDescObserver.LJIILL(mensaContext, "btn", "search_words");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS162S0400000_44 aLambdaS162S0400000_44) throws JSONException {
        Object objOpt;
        Bitmap bitmap;
        JSONObject jSONObject = (JSONObject) aLambdaS162S0400000_44.l1;
        if (jSONObject != null) {
            objOpt = jSONObject.opt("snapshot");
        } else {
            objOpt = null;
        }
        if (objOpt instanceof Bitmap) {
            bitmap = (Bitmap) objOpt;
        } else {
            bitmap = null;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            BdpHostStrategyServiceImpl bdpHostStrategyServiceImpl = (BdpHostStrategyServiceImpl) aLambdaS162S0400000_44.l3;
            if (bdpHostStrategyServiceImpl.a == null) {
                SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                String str = BdpHostStrategyServiceImpl.c;
                Intrinsics.checkNotNullExpressionValue(str, "access$getAID$cp(...)");
                bdpHostStrategyServiceImpl.a = smartClientManager.registerArtSorterConfig(str, ((TaskConfig) aLambdaS162S0400000_44.l2).getKey(), IArtSorterService.ArtServiceType.PORN);
            }
            if (((BdpHostStrategyServiceImpl) aLambdaS162S0400000_44.l3).a == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("「色情检测」错误：");
                sb.append("ArtSorterConfig 注册失败");
                BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb));
                TaskResultCallback taskResultCallback = (TaskResultCallback) aLambdaS162S0400000_44.l0;
                if (taskResultCallback != null) {
                    String domain = StrategyError.Domain.BDP.getDomain();
                    StrategyError.ErrorCode errorCode = StrategyError.ErrorCode.UNKNOWN_EXCEPTION;
                    taskResultCallback.onResult(false, new StrategyError(domain, errorCode.getCode(), errorCode.getCode(), "ArtSorterConfig 注册失败", null), null, null, null);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("format", 0);
                    jSONObject2.put("width", bitmap.getWidth());
                    jSONObject2.put("height", bitmap.getHeight());
                    jSONObject2.put("stride", bitmap.getWidth() * 4);
                    jSONObject2.put("orient", 0);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.str.BdpHostStrategyServiceImpl$pornCheck$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    String message = e.getMessage();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("「色情检测」错误：");
                    sb2.append(message);
                    BdpLogger.e("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb2));
                    TaskResultCallback taskResultCallback2 = (TaskResultCallback) aLambdaS162S0400000_44.l0;
                    if (taskResultCallback2 != null) {
                        String domain2 = StrategyError.Domain.BDP.getDomain();
                        StrategyError.ErrorCode errorCode2 = StrategyError.ErrorCode.UNKNOWN_EXCEPTION;
                        taskResultCallback2.onResult(false, new StrategyError(domain2, errorCode2.getCode(), errorCode2.getCode(), message, null), null, null, null);
                    }
                }
                JSONObject jSONObjectPut = new JSONObject().put("start_time", jElapsedRealtime);
                BdpHostStrategyServiceImpl bdpHostStrategyServiceImpl2 = (BdpHostStrategyServiceImpl) aLambdaS162S0400000_44.l3;
                TaskResultCallback taskResultCallback3 = (TaskResultCallback) aLambdaS162S0400000_44.l0;
                bdpHostStrategyServiceImpl2.getClass();
                BdpHostStrategyServiceImpl$getAdapterCallback$1 bdpHostStrategyServiceImpl$getAdapterCallback$1 = new BdpHostStrategyServiceImpl$getAdapterCallback$1(jSONObjectPut, null, taskResultCallback3);
                SmartClientManager smartClientManager2 = SmartClientManager.INSTANCE;
                IArtSorterService.ArtSorterConfig artSorterConfig = ((BdpHostStrategyServiceImpl) aLambdaS162S0400000_44.l3).a;
                if (artSorterConfig != null) {
                    smartClientManager2.runArtSorter(artSorterConfig, bitmap, jSONObject2, bdpHostStrategyServiceImpl$getAdapterCallback$1);
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("「色情检测」错误：");
            sb3.append("bitmap 为空或者 isRecycled");
            BdpLogger.i("BdpHostStrategyServiceImpl", StringBuilderCache.release(sb3));
            TaskResultCallback taskResultCallback4 = (TaskResultCallback) aLambdaS162S0400000_44.l0;
            if (taskResultCallback4 != null) {
                String domain3 = StrategyError.Domain.BDP.getDomain();
                StrategyError.ErrorCode errorCode3 = StrategyError.ErrorCode.UNKNOWN_EXCEPTION;
                taskResultCallback4.onResult(false, new StrategyError(domain3, errorCode3.getCode(), errorCode3.getCode(), "bitmap 为空或者 isRecycled", null), null, null, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0400000_44(GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l3 = gamePromoteFeedAnchorImpl;
        this.l2 = videoItemParams;
        this.l0 = commonAnchorBasicInfoStruct;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0400000_44(GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, Fragment fragment, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l3 = gamePromoteFeedAnchorImpl;
        this.l0 = commonAnchorBasicInfoStruct;
        this.l1 = fragment;
        this.l2 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0400000_44(AdJs2NativeParams adJs2NativeParams, ExcitingAdParamsModel excitingAdParamsModel, VideoCacheModel videoCacheModel, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = adJs2NativeParams;
        this.l0 = excitingAdParamsModel;
        this.l3 = videoCacheModel;
        this.l2 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0400000_44(JSONObject jSONObject, TaskResultCallback taskResultCallback, BdpHostStrategyServiceImpl bdpHostStrategyServiceImpl, TaskConfig taskConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = taskResultCallback;
        this.l3 = bdpHostStrategyServiceImpl;
        this.l2 = taskConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS162S0400000_44(List list, List<TextExtraStruct> list2, MensaParams mensaParams, MensaContext mensaContext, TrackerDescObserver trackerDescObserver) {
        super(0);
        this.$t = trackerDescObserver;
        this.l2 = list;
        this.l1 = list2;
        this.l0 = mensaParams;
        this.l3 = mensaContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0400000_44(MannorSubscribeDownloadAppAdMethod mannorSubscribeDownloadAppAdMethod, C21505818zF c21505818zF, Context context, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l3 = mannorSubscribeDownloadAppAdMethod;
        this.l1 = c21505818zF;
        this.l0 = context;
        this.l2 = jSONObject;
    }
}
