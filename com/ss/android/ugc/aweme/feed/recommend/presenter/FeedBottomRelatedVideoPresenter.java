package com.ss.android.ugc.aweme.feed.recommend.presenter;

import X.C1320800kMl;
import X.C1690690tzM;
import X.C1700060uET;
import X.C1700180uEf;
import X.C1701740uHB;
import X.C1975307hk;
import X.C21571819Np;
import X.C2379609Dz;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.abtest.BottomBarHighlightExperiment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.presenter.FeedBottomRelatedVideoPresenter;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.RelatedAnimationType;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.model.router.TCRInfoParams;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.RelatedVideoExtraStruct;
import com.ss.ugc.aweme.RelatedVideoStruct;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedBottomRelatedVideoPresenter extends FeedBottomBasePresenter {
    public TextView u;
    public TextView v;
    public Map<String, ? extends Object> w;
    public RelatedVideoStruct x;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 291));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10072t = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 290));
    public final C1701740uHB y = new FeedPlayContextObserver() { // from class: X.0uHB
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.D0;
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
        public final void VC(FeedPlayProgressParam param, String str) {
            String aid;
            FeedPlayerContext feedPlayerContext;
            RelatedVideoStruct relatedVideoStruct;
            String str2;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
            Aweme aweme = this.a.LJJIZ().getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(str, aid)) {
                return;
            }
            FeedBottomRelatedVideoPresenter feedBottomRelatedVideoPresenter = this.a;
            long jLJ = param.LJ();
            feedBottomRelatedVideoPresenter.getClass();
            RelatedVideoServiceImpl.LIZ().LJJIJIL();
            if (jLJ >= -1000) {
                FeedBottomRelatedVideoPresenter feedBottomRelatedVideoPresenter2 = this.a;
                Aweme aweme2 = feedBottomRelatedVideoPresenter2.LJJIZ().getAweme();
                if (aweme2 != null && (relatedVideoStruct = feedBottomRelatedVideoPresenter2.x) != null && (str2 = relatedVideoStruct.awemeId) != null && AwemeService.LJIJI().getAwemeById(str2) == null) {
                    IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
                    String strLJJLIIIJLJLI = feedBottomRelatedVideoPresenter2.LJJLIIIJLJLI();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String eventType = feedBottomRelatedVideoPresenter2.LJJIZ().getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    linkedHashMap.put("related_item_entrance_source", eventType);
                    linkedHashMap.put("related_item_jump_count", 0);
                    linkedHashMap.put("related_item_jump_gid_list", new ArrayList());
                    linkedHashMap.put("is_related_item_jump_gid_aweme", new ArrayList());
                    linkedHashMap.put("biz_entrance", "bar");
                    linkedHashMap.put("column", ProfileManager.VERSION);
                    iRelatedVideoServiceLIZ.LJIIZILJ(aweme2, strLJJLIIIJLJLI, linkedHashMap);
                }
                FeedBottomRelatedVideoPresenter feedBottomRelatedVideoPresenter3 = this.a;
                InterfaceC1659530tB6 interfaceC1659530tB6 = feedBottomRelatedVideoPresenter3.LJJIZ().mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext.removeObserverForever(feedBottomRelatedVideoPresenter3.y);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJJJLL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJLI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        TextView textView = this.u;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.v;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final String LJJLIIIJLJLI() {
        Integer numValueOf;
        RelatedVideoStruct relatedVideoStruct = this.x;
        if (relatedVideoStruct != null && (numValueOf = Integer.valueOf(relatedVideoStruct.type)) != null) {
            if (numValueOf.intValue() == 0) {
                return "medium_video";
            }
            if (numValueOf.intValue() == 1) {
                return "long_video";
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        String aid;
        String authorUid;
        RelatedVideoServiceImpl.LIZ().LJJIJIL();
        String eventType = LJJIZ().getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        Aweme aweme = LJJIZ().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Aweme aweme2 = LJJIZ().getAweme();
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        C1320800kMl.LJ(eventType, "related_video", aid, str, "2", "", null, new ALambdaS917S0100000_33(this, 304));
        RelatedVideoStruct relatedVideoStruct = this.x;
        if (relatedVideoStruct != null && relatedVideoStruct.type == 0 && C1975307hk.LIZ()) {
            LJJIZ().getAweme().mRelatedVideoSmartClientModel.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
        String aid;
        String authorUid;
        String eventType = LJJIZ().getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        Aweme aweme = LJJIZ().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Aweme aweme2 = LJJIZ().getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        C1320800kMl.LIZJ(eventType, "related_video", aid, authorUid, null, new ALambdaS917S0100000_33(this, 303));
        ((C1700060uET) this.f10072t.getValue()).a.postValue(BottomBarName.RELATED_VIDEO.getNameValue());
        ((C1700060uET) this.f10072t.getValue()).b.postValue("douyin");
        RelatedVideoStruct relatedVideoStruct = this.x;
        if (relatedVideoStruct != null) {
            String str2 = relatedVideoStruct.awemeId;
            if (str2 != null) {
                str = str2;
            }
            if (relatedVideoStruct != null && relatedVideoStruct.type == 1) {
                IRelatedVideoService.Companion.get().LJJIJIL();
                if (BottomBarHighlightExperiment.LIZ() != 0) {
                    return;
                }
            }
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null) {
            return;
        }
        RelatedVideoServiceImpl.LIZ().LJFF(awemeById);
    }

    public final void LJJLIIIJLLLLLLLZ() {
        RelatedVideoStruct relatedVideoStruct;
        String str;
        Object obj;
        String secUid;
        String aid;
        boolean z;
        Boolean bool;
        String authorUid;
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        String str2 = ProfileManager.VERSION;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (relatedVideoStruct = this.x) != null && (str = relatedVideoStruct.awemeId) != null) {
            String str3 = relatedVideoStruct.source;
            if (str3 == null) {
                str3 = "0";
            }
            try {
                TCRInfoParams tCRInfoParams = (TCRInfoParams) GsonUtil.fromJson(relatedVideoStruct.extra, TCRInfoParams.class);
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getClass();
                ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                    currentPosition = videoInfoProvider.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                tCRInfoParams.LIZ(currentPosition);
                Result.m1866constructorimpl(tCRInfoParams);
                obj = tCRInfoParams;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.rec2.pre.fee315", "oprel3viac", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            String str4 = null;
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            TCRInfoParams tCRInfoParams2 = (TCRInfoParams) obj2;
            String str5 = this.h;
            String str6 = "";
            if (str5 == null) {
                str5 = "";
            }
            User author = awemeLJJIJLIJ.getAuthor();
            if (author == null || (secUid = author.getSecUid()) == null) {
                secUid = "";
            }
            String aid2 = awemeLJJIJLIJ.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            String strLJJLIIIJLJLI = LJJLIIIJLJLI();
            Pair[] pairArr = new Pair[3];
            boolean zBooleanValue = false;
            pairArr[0] = TuplesKt.to("entrance", "bottom_bar");
            Aweme aweme = LJJIZ().getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            pairArr[1] = TuplesKt.to("parent_group_id", aid);
            Aweme aweme2 = LJJIZ().getAweme();
            if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                str6 = authorUid;
            }
            pairArr[2] = TuplesKt.to("parent_author_id", str6);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            RelatedVideoStruct relatedVideoStruct2 = this.x;
            if (relatedVideoStruct2 != null && relatedVideoStruct2.type == 0) {
                z = true;
            } else {
                z = false;
            }
            RelatedVideoExtraStruct relatedVideoExtraStruct = awemeLJJIJLIJ.relatedVideoExtra;
            if (relatedVideoExtraStruct != null) {
                str4 = relatedVideoExtraStruct.tags;
            }
            IRelatedVideoService.Companion.get().LJJIJIL();
            final RelatedVideoEnterParams relatedVideoEnterParams = new RelatedVideoEnterParams(str, null, strLJJLIIIJLJLI, str5, secUid, "", aid2, "related", null, str3, "bottom_bar", 65, mapMapOf, -1, null, new MediumVideoRelatedParams("bottom_bar", false, 1, z, str4, "aweme_bottom_bar", false, false, false, false, C21571819Np.LIZ.LIZ(), false), null, new RelatedVideoExtraParams(RelatedAnimationType.SLIDE_RIGHT_LEFT, 0, null, ""), tCRInfoParams2, null);
            RelatedVideoStruct relatedVideoStruct3 = this.x;
            if (relatedVideoStruct3 != null && relatedVideoStruct3.type == 1) {
                LongVideoRelatedParams longVideoRelatedParams = new LongVideoRelatedParams(null, null, null, null, null, null, null, null);
                relatedVideoEnterParams.LJIILLIIL(longVideoRelatedParams);
                Map<String, ? extends Object> mapEmptyMap = this.w;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Object obj3 = mapEmptyMap.get("is_load_pay");
                if (!(obj3 instanceof Boolean) || (bool = (Boolean) obj3) == null || !(zBooleanValue = bool.booleanValue())) {
                    str2 = "0";
                }
                longVideoRelatedParams.LJI(str2);
                String strValueOf = String.valueOf(mapEmptyMap.get("album_id"));
                String strValueOf2 = String.valueOf(mapEmptyMap.get("episode_id"));
                if (StringUtilsKt.isNonNullOrEmpty(strValueOf)) {
                    relatedVideoEnterParams.LJIIIZ(strValueOf);
                }
                if (StringUtilsKt.isNonNullOrEmpty(strValueOf2)) {
                    longVideoRelatedParams.LJ(strValueOf2);
                }
                String strValueOf3 = String.valueOf(mapEmptyMap.get("highlight_episode_id"));
                if (StringUtilsKt.isNonNullOrEmpty(strValueOf3)) {
                    longVideoRelatedParams.LJFF(strValueOf3);
                }
                if (zBooleanValue && !AccountProxyService.get().userService().isLogin()) {
                    AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "bottom_bar", "bottom_bar_click", null, new AccountProxyService.OnLoginCallback() { // from class: X.0uHF
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultCancelled(Bundle bundle) {
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            CrashlyticsWrapper.log(4, "RelatedVideoPresenter", "after login complete");
                            C1700180uEf.LIZ(this.getQContext().context(), relatedVideoEnterParams);
                        }
                    });
                    return;
                } else {
                    C1700180uEf.LIZ(getQContext().context(), relatedVideoEnterParams);
                    return;
                }
            }
            C1700180uEf.LIZ(getQContext().context(), relatedVideoEnterParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIIJ(View view) {
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            return;
        }
        RelatedVideoStruct relatedVideoStruct = this.x;
        if (relatedVideoStruct != null && relatedVideoStruct.jumpStyle == 2) {
            new XiGuaRelativeVideoHelper(this.h, getQContext().context()).LIZIZ(getQContext().context(), awemeLJJIJLIJ, new FeedBottomRelatedVideoPresenter$onNoDoubleClick$1(this));
        } else {
            LJJLIIIJLLLLLLLZ();
        }
        TextView textView = this.u;
        if (textView != null) {
            TimonTransmit.android_view_View_postDelayed(textView, new Runnable() { // from class: X.08Eq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid;
                    QLiveData<Pair<String, String>> qLiveData;
                    Aweme awemeLJJIJLIJ2 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
                        aid = "";
                    }
                    Pair<String, String> pair = new Pair<>(aid, "");
                    FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.s.getValue();
                    if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b5) != null) {
                        qLiveData.postValue(pair);
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Aweme awemeLJJIJLIJ;
        RelatedVideoStruct relatedVideoStruct;
        RelativeLayout.LayoutParams layoutParams;
        super.LJJJJJL(qModel);
        if (LJJIJLIJ() != null && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (relatedVideoStruct = awemeLJJIJLIJ.relatedVideo) != null) {
            this.x = relatedVideoStruct;
            this.w = C2379609Dz.LIZIZ(relatedVideoStruct);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("related data: ");
            sb.append(relatedVideoStruct);
            CrashlyticsWrapper.log("RelatedVideoPresenter", StringBuilderCache.release(sb));
            getQuery().LJIIJ(R.id.kj8).LJJIJLIJ(0);
            FrescoHelper.bindDrawableResource((SimpleDraweeView) getQuery().LJIIJ(R.id.kj8).LJJIJIL(), R.drawable.__res_0x7f081581);
            getQuery().LJIIJ(R.id.z0k).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
            View viewLJJIJIL = getQuery().LJIIJ(R.id.kk0).LJJIJIL();
            Intrinsics.checkNotNull(viewLJJIJIL, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewLJJIJIL;
            this.u = textView;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.u;
            if (textView2 != null) {
                textView2.setText(relatedVideoStruct.barName);
            }
            View viewLJJIJIL2 = getQuery().LJIIJ(R.id.kk1).LJJIJIL();
            Intrinsics.checkNotNull(viewLJJIJIL2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView3 = (TextView) viewLJJIJIL2;
            this.v = textView3;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060095));
            }
            TextView textView4 = this.v;
            if (textView4 != null) {
                textView4.setTypeface(Typeface.defaultFromStyle(1));
            }
            TextView textView5 = this.v;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            RelatedVideoStruct relatedVideoStruct2 = this.x;
            if (relatedVideoStruct2 != null && relatedVideoStruct2.type == 1) {
                Map<String, ? extends Object> mapEmptyMap = this.w;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                String strValueOf = String.valueOf(mapEmptyMap.get("bar_title_right"));
                if (StringUtilsKt.isNonNullOrEmpty(strValueOf)) {
                    getQuery().LJIIJ(R.id.f_a).LJJIJLIJ(0);
                    getQuery().LJIIJ(R.id.f_a).LJJIII(strValueOf);
                    View viewLJJIJL = getQuery().LJIIJ(R.id.q1z).LJJIJL();
                    if (viewLJJIJL != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewLJJIJL.getLayoutParams();
                        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.rightMargin = DuxUnitExtensionKt.dp2px(4);
                            layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(4));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIJL, layoutParams);
                            return;
                        }
                        return;
                    }
                    return;
                }
                getQuery().LJIIJ(R.id.f_a).LJIIL();
            }
        }
    }
}
