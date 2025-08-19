package com.ss.android.ugc.aweme.control.speed.component;

import X.C0G0D;
import X.C1072590duQ;
import X.C1656370t60;
import X.C1658240t91;
import X.C1684410tpE;
import X.C781220Udx;
import X.InterfaceC1659530tB6;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.control.speed.component.FamiliarSpeedMobComponent;
import com.ss.android.ugc.aweme.experiment.FeedRefreshViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FamiliarSpeedMobComponent extends AbsFeedComponent {
    public final HashMap<String, Long> j;
    public final C1684410tpE k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarSpeedMobComponent";
    }

    public final Aweme LJJZ() {
        VideoItemParams videoItemParams;
        IFeedViewHolder currentViewHolder;
        if (!AggregatedPlayerRefactorExperiment.LIZJ(getCurrentViewHolder())) {
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if (currentViewHolder2 != null && (videoItemParams = currentViewHolder2.getVideoItemParams()) != null && videoItemParams.LJJJLL()) {
                IFeedViewHolder currentViewHolder3 = getCurrentViewHolder();
                if (currentViewHolder3 != null && (currentViewHolder = currentViewHolder3.getCurrentViewHolder()) != null) {
                    return currentViewHolder.getAweme();
                }
                return null;
            }
            return getCurrentAweme();
        }
        return getCurrentAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        String aid;
        super.onPause();
        C781220Udx c781220UdxLIZLLL = VideoSpeedService.LJIIL().LIZLLL();
        Aweme aweme = c781220UdxLIZLLL.LIZJ;
        if (aweme != null && (aid = aweme.getAid()) != null && c781220UdxLIZLLL.LIZLLL != 1.0f) {
            Long l = this.j.get(aid);
            if (l == null || l.longValue() != -1) {
                LJL(c781220UdxLIZLLL, null);
                this.j.put(aid, -1L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tpE] */
    public FamiliarSpeedMobComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new HashMap<>();
        this.k = new FeedPlayContextObserver() { // from class: X.0tpE
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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
            public final void Na(FeedResumePlayParam param) {
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                Aweme awemeLJJZ = this.a.LJJZ();
                if (awemeLJJZ != null && (aid = awemeLJJZ.getAid()) != null) {
                    this.a.j.put(aid, Long.valueOf(System.nanoTime()));
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                Aweme awemeLJJZ = this.a.LJJZ();
                if (awemeLJJZ != null && (aid = awemeLJJZ.getAid()) != null) {
                    this.a.j.put(aid, Long.valueOf(System.nanoTime()));
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam param) {
                String aid;
                String aid2;
                Intrinsics.checkNotNullParameter(param, "param");
                C781220Udx c781220UdxLIZLLL = VideoSpeedService.LJIIL().LIZLLL();
                Aweme aweme = c781220UdxLIZLLL.LIZJ;
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    FamiliarSpeedMobComponent familiarSpeedMobComponent = this.a;
                    if (c781220UdxLIZLLL.LIZLLL != 1.0f) {
                        Long l = familiarSpeedMobComponent.j.get(aid);
                        if (l == null || l.longValue() != -1) {
                            Aweme aweme2 = c781220UdxLIZLLL.LIZJ;
                            if (aweme2 != null) {
                                aid2 = aweme2.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (StringsKt__StringsJVMKt.equals$default(aid2, param.getId(), false, 2, null)) {
                                familiarSpeedMobComponent.LJL(c781220UdxLIZLLL, null);
                                familiarSpeedMobComponent.j.put(aid, -1L);
                            }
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
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        long j;
        if (getCreateType() == ComponentCreateType.BOOT_FINISH) {
            j = 0;
        } else {
            j = PageSessionHandleDelay.DEFAULT;
        }
        QExecutor.INSTANCE.main().postDelayed(new Runnable() { // from class: X.0t5z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ComponentActivity componentActivity;
                MutableLiveData<Pair<C781220Udx, C781220Udx>> mutableLiveData;
                Activity activityP = this.a.a.getActivityP();
                if ((activityP instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityP) != null) {
                    this.a.a.feedPlayerContext().observer(componentActivity, this.a.k);
                    FamiliarSpeedMobComponent familiarSpeedMobComponent = this.a;
                    Fragment fragment = familiarSpeedMobComponent.getFragment();
                    if (fragment != null && fragment.isAdded()) {
                        C1656370t60 c1656370t60LIZ = C1072590duQ.LIZ(familiarSpeedMobComponent.LJJLIIJ(), familiarSpeedMobComponent.getEventType());
                        if (c1656370t60LIZ != null && (mutableLiveData = c1656370t60LIZ.d) != null) {
                            mutableLiveData.observe(fragment, new C03GE(new ALambdaS917S0100000_33(familiarSpeedMobComponent, 196)));
                        }
                        ((LiveData) ((FeedRefreshViewModel) ViewModelProviders.of(fragment).get(FeedRefreshViewModel.class)).c.getValue()).observe(fragment, new C03GE(new ALambdaS917S0100000_33(familiarSpeedMobComponent, 197)));
                    }
                    IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(familiarSpeedMobComponent.LJJLIIJ(), familiarSpeedMobComponent.getEventType());
                    if (iPinchViewModelLIZ != null) {
                        iPinchViewModelLIZ.V30(familiarSpeedMobComponent.getFragment(), new AObjectS170S0100000_33(familiarSpeedMobComponent, 128));
                    }
                }
            }
        }, j);
    }

    public final void LJL(C781220Udx c781220Udx, Boolean bool) {
        String aid;
        String aid2;
        C1656370t60 c1656370t60LIZ;
        String uid;
        String rhapRetrieverNames;
        Aweme aweme = c781220Udx.LIZJ;
        HashMap<String, Long> map = this.j;
        String gRecallReason = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Long l = map.get(aid);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue >= 0) {
                long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jLongValue);
                if (millis <= 100) {
                    return;
                }
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                TypeIntrinsics.asMutableMap(this.j).remove(aid2);
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (aweme != null) {
                        jSONObject.put("group_id", aweme.getAid());
                        jSONObject.put("aweme_type", C0G0D.LJI(Integer.valueOf(aweme.getAwemeType())));
                        User author = aweme.getAuthor();
                        if (author != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        jSONObject.put("author_id", uid);
                        ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
                        if (extraInfoModel != null) {
                            rhapRetrieverNames = extraInfoModel.getRhapRetrieverNames();
                        } else {
                            rhapRetrieverNames = null;
                        }
                        jSONObject.put("rhap_retriever_names", rhapRetrieverNames);
                        ExtraInfoModel extraInfoModel2 = aweme.getExtraInfoModel();
                        if (extraInfoModel2 != null) {
                            gRecallReason = extraInfoModel2.getGRecallReason();
                        }
                        jSONObject.put("g_recall_reason", gRecallReason);
                    }
                    jSONObject.put("enter_method", C1658240t91.LIZ);
                    jSONObject.put("to_status", String.valueOf(c781220Udx.LIZLLL));
                    jSONObject.put("enter_from", c781220Udx.LIZ);
                    String str = "0";
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            str = ProfileManager.VERSION;
                        }
                        jSONObject.put("pinch_zoom", str);
                    } else {
                        if (FeedPinchService.INSTANCE.isPinchStableView(LJJLIIJ(), getEventType())) {
                            str = ProfileManager.VERSION;
                        }
                        jSONObject.put("pinch_zoom", str);
                    }
                    jSONObject.put("duration", millis);
                    if (Intrinsics.areEqual(C1658240t91.LIZ, "side_long_press") && (c1656370t60LIZ = C1072590duQ.LIZ(LJJLIIJ(), getEventType())) != null) {
                        if (UIUtils.getScreenWidth(this.a.getContextP()) != 0) {
                            float f = c1656370t60LIZ.b;
                            if (f != 0.0f) {
                                jSONObject.put("long_press_x", Float.valueOf(f / UIUtils.getScreenWidth(this.a.getContextP())));
                            }
                        }
                        if (UIUtils.getScreenHeight(this.a.getContextP()) != 0) {
                            float f2 = c1656370t60LIZ.c;
                            if (f2 != 0.0f) {
                                jSONObject.put("long_press_y", Float.valueOf(f2 / UIUtils.getScreenHeight(this.a.getContextP())));
                            }
                        }
                    }
                    if (aweme != null && aweme.isSeriesAweme()) {
                        jSONObject.put("current_video", "playlet");
                        Map mapLJJIJIIJI = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIIJI(aweme, c781220Udx.LIZ);
                        if (mapLJJIJIIJI != null && (!mapLJJIJIIJI.isEmpty())) {
                            for (Map.Entry entry : mapLJJIJIIJI.entrySet()) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_mode_play_time", jSONObject, "com.ss.android.ugc.aweme.control.speed.component.FamiliarSpeedMobComponent", "com.ss.android.ugc.aweme.control.speed.component.FamiliarSpeedMobComponent", "mobSpeedPlayTime", "(Lcom/ss/android/ugc/aweme/feed/VideoSpeedScene;Ljava/lang/Boolean;)V", "0");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con7.spe13.com3.FamiliarSpeedMobComponent", "mobSpeedPlayTime", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
