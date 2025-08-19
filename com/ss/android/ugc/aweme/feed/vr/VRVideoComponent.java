package com.ss.android.ugc.aweme.feed.vr;

import X.C0LNV;
import X.C0LZ1;
import X.C1043940dAD;
import X.C1230970i1s;
import X.C1282350jMk;
import X.C1399320mPP;
import X.C13QD;
import X.C21629519e6;
import X.C857520Xdj;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Surface;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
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
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.vr.detail.VRDetailActivity;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class VRVideoComponent extends AbsFeedComponent {
    public float j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "VRVideoComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        FragmentActivity fragmentActivity;
        String aid;
        float f;
        super.onResume();
        if (!C21629519e6.LJJLIIIJLLLLLLLZ(getCurrentAweme())) {
            return;
        }
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            currentViewHolderP.tryStartAnimationWhenScrolledIdle(0);
        }
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            C857520Xdj.LIZ.getClass();
            HashMap<String, C0LZ1> map = ((C0LNV) C857520Xdj.LJ(fragmentActivity, null, true).get(C0LNV.class)).a;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
                aid = "";
            }
            C0LZ1 c0lz1 = map.get(aid);
            if (c0lz1 != null) {
                if (c0lz1.LJ) {
                    c0lz1.LJ = false;
                }
                f = c0lz1.LIZLLL;
            } else {
                f = this.j;
            }
            this.j = f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VRVideoComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C21629519e6.LJJLIIIJLLLLLLLZ(getCurrentAweme())) {
            return;
        }
        boolean z = true;
        if (event.LIZ != 1) {
            z = false;
        }
        this.a.feedPlayerContext().LJIIJ().LLIIJLIL().execCommand(new C1282350jMk(z));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        ComponentActivity componentActivity;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityP) != null) {
            this.a.feedPlayerContext().observer(componentActivity, new FeedPlayContextObserver() { // from class: X.0mLw
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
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
                    this.a.j = param.LJFF() / 100;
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

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) throws JSONException {
        String aid;
        Integer numValueOf;
        Integer reviewStatus;
        Boolean boolValueOf;
        Boolean bool;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        String str;
        AwemeStatus status;
        AwemeStatus status2;
        AwemeStatus status3;
        AwemeStatus status4;
        AwemeStatus status5;
        AwemeStatus status6;
        super.onPageSelected(i);
        if (C21629519e6.LJJLIIIJLLLLLLLZ(getCurrentAweme())) {
            JSONObject jSONObject = new JSONObject();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            jSONObject.put("aweme_id", aid);
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                numValueOf = Integer.valueOf(currentAweme2.getAwemeType());
            } else {
                numValueOf = null;
            }
            jSONObject.put("aweme_type", numValueOf);
            jSONObject.put("enter_from", getEventType());
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null && (status6 = currentAweme3.getStatus()) != null) {
                reviewStatus = status6.getReviewStatus();
            } else {
                reviewStatus = null;
            }
            jSONObject.put("review_status", reviewStatus);
            Aweme currentAweme4 = getCurrentAweme();
            if (currentAweme4 != null && (status5 = currentAweme4.getStatus()) != null) {
                boolValueOf = Boolean.valueOf(status5.isDelete());
            } else {
                boolValueOf = null;
            }
            jSONObject.put("is_delete", boolValueOf);
            Aweme currentAweme5 = getCurrentAweme();
            if (currentAweme5 != null && (status4 = currentAweme5.getStatus()) != null) {
                bool = status4.isPrivate;
            } else {
                bool = null;
            }
            jSONObject.put("is_private", bool);
            jSONObject.put("private_status", PrivacyPermissionService.LIZIZ.LIZLLL(getCurrentAweme()));
            Aweme currentAweme6 = getCurrentAweme();
            if (currentAweme6 != null && (status3 = currentAweme6.getStatus()) != null) {
                boolValueOf2 = Boolean.valueOf(status3.isInReviewing());
            } else {
                boolValueOf2 = null;
            }
            jSONObject.put("in_reviewing", boolValueOf2);
            Aweme currentAweme7 = getCurrentAweme();
            if (currentAweme7 != null && (status2 = currentAweme7.getStatus()) != null) {
                boolValueOf3 = Boolean.valueOf(status2.isSelfSee());
            } else {
                boolValueOf3 = null;
            }
            jSONObject.put("self_see", boolValueOf3);
            Aweme currentAweme8 = getCurrentAweme();
            if (currentAweme8 != null && (status = currentAweme8.getStatus()) != null) {
                boolValueOf4 = Boolean.valueOf(status.isProhibited());
            } else {
                boolValueOf4 = null;
            }
            jSONObject.put("is_prohibited", boolValueOf4);
            HashMap<String, String> map = this.a.getFeedParamP().logExtra;
            if (map != null) {
                str = map.get("impr_id");
            } else {
                str = null;
            }
            jSONObject.put("logid", str);
            ApmAgent.monitorEvent("vr_safety_monitor", jSONObject, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        String groupIdForMob;
        VideoViewHolder videoViewHolder;
        FragmentActivity fragmentActivity;
        Aweme currentAweme;
        String aid;
        Surface surface;
        FragmentActivity fragmentActivityLJJLIIJ;
        LifecycleCoroutineScope lifecycleScope;
        IFeedPlayerView feedPlayerView;
        Aweme originalAweme;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if ((awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.getFeedVideoVREntryHidden()) && C21629519e6.LJJLIIIJLLLLLLLZ(aweme)) {
            Activity activityP = this.a.getActivityP();
            String authorUid = null;
            if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null && (currentAweme = getCurrentAweme()) != null && (aid = currentAweme.getAid()) != null) {
                C857520Xdj.LIZ.getClass();
                C0LNV c0lnv = (C0LNV) C857520Xdj.LJ(fragmentActivity, null, true).get(C0LNV.class);
                c0lnv.getClass();
                c0lnv.b = aid;
                if (!c0lnv.a.keySet().contains(aid)) {
                    C0LZ1 c0lz1 = new C0LZ1();
                    C1399320mPP c1399320mPP = new C1399320mPP();
                    c1399320mPP.a = aweme;
                    c0lz1.LIZ = c1399320mPP;
                    c0lz1.LIZIZ = getEventType();
                    FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
                    if (feedPlayerContext != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                        videoInfoProvider.getSpeed();
                    }
                    IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP != null && (originalAweme = currentViewHolderP.getOriginalAweme()) != null) {
                        originalAweme.getAid();
                    }
                    IFeedViewHolder currentViewHolder = getCurrentViewHolder();
                    if (currentViewHolder != null && (feedPlayerView = currentViewHolder.getFeedPlayerView()) != null) {
                        surface = feedPlayerView.getSurface();
                    } else {
                        surface = null;
                    }
                    c0lz1.LJII = surface;
                    c0lz1.LJIIIIZZ = this.a.feedPlayerContext().LJIIJ().LLIIJLIL();
                    c0lnv.a.put(aid, c0lz1);
                    if (getContext() != null && (fragmentActivityLJJLIIJ = LJJLIIJ()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivityLJJLIIJ)) != null) {
                        lifecycleScope.launchWhenCreated(new VRVideoComponent$disableSingleClickOnce$1$1$1$1$1(this, aid, c0lz1, null));
                    }
                } else {
                    C0LZ1 c0lz12 = c0lnv.a.get(aid);
                    ISimPlayer iSimPlayerLLIIJLIL2 = this.a.feedPlayerContext().LJIIJ().LLIIJLIL();
                    if (c0lz12 != null) {
                        iSimPlayerLLIIJLIL2.getVideoInfoProvider().getSpeed();
                        c0lz12.LIZJ.setValue(Boolean.valueOf(Intrinsics.areEqual(iSimPlayerLLIIJLIL2.execCommand(C13QD.e), Boolean.FALSE)));
                        c0lz12.LIZLLL = this.j;
                        c0lz12.LJIIIIZZ = this.a.feedPlayerContext().LJIIJ().LLIIJLIL();
                    }
                }
                Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
                C1230970i1s.LIZ(fragmentActivity, VRDetailActivity.class);
            }
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if ((currentViewHolderP2 instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) currentViewHolderP2) != null) {
                videoViewHolder.P1 = 2;
            }
            String eventType = getEventType();
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                groupIdForMob = currentAweme2.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                authorUid = currentAweme3.getAuthorUid();
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", eventType);
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            eventMapBuilder.appendParam("group_id", groupIdForMob);
            if (authorUid == null) {
                authorUid = "";
            }
            eventMapBuilder.appendParam("author_id", authorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("vr_panorama_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.vr.mob.VRVideoMobHelper", "com.ss.android.ugc.aweme.feed.vr.mob.VRVideoMobHelper", "mobVRVideoClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            Activity activityP2 = this.a.getActivityP();
            if (activityP2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityP2, new Intent(getContext(), (Class<?>) VRDetailActivity.class));
            }
            return true;
        }
        return false;
    }
}
