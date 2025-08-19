package com.ss.android.ugc.aweme.feed.mensa.behavior.event;

import X.C19S4;
import X.C19S5;
import X.C21581319Rg;
import X.C547420LSf;
import X.InterfaceC21581719Rk;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnExperiment;
import com.ss.android.ugc.aweme.api.IRelatedVideoActivityCallBack;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.RelatedVideoEnterAnimDuration;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.SearchEntityTextExtraRepo;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPrefExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader;
import com.ss.android.ugc.aweme.feed.experiment.FeedDescInteractionUnifiedExperiment;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.MensaEventPriority;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.MaskLayerEventListener;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.PlatformDescEventListener;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.RelatedAnimationType;
import com.ss.android.ugc.aweme.model.router.RelatedVideoEnterPlayerParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.RelatedVideoExtraStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MensaEventFactory {
    public static final List<C19S5> LIZ;

    static {
        List<C19S5> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C19S5() { // from class: X.19Rr
            public static final MensaEventPriority LIZIZ = MensaEventPriority.RECORD_CLICK;
            public static final C21583219Rz LIZJ = C21583219Rz.LIZIZ;

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return LIZIZ;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return LIZJ;
            }

            @Override // X.C19S5
            public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                FeedItemFragmentVM feedItemFragmentVM;
                VideoDescConstants$Status first;
                boolean z;
                Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                if (Intrinsics.areEqual(mEvent, C19S2.LIZIZ) && (feedItemFragmentVM = mContext.getFeedItemFragmentVM()) != null) {
                    QArchLiveData<Boolean> qArchLiveData = feedItemFragmentVM.M5;
                    Pair<VideoDescConstants$Status, Integer> value = feedItemFragmentVM.L5.getValue();
                    if (value != null) {
                        first = value.getFirst();
                    } else {
                        first = null;
                    }
                    if (first != VideoDescConstants$Status.EXPANDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qArchLiveData.setValue(Boolean.valueOf(z));
                }
                return null;
            }
        }, new C19S5() { // from class: X.19Rw
            public static final MensaEventPriority LIZIZ = MensaEventPriority.PRIVACY_POLICY;
            public static final C21583219Rz LIZJ = C21583219Rz.LIZIZ;

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return LIZIZ;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return LIZJ;
            }

            @Override // X.C19S5
            public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    return MensaEventFunction.OTHER;
                }
                return null;
            }
        }, new C19S5() { // from class: X.19Rs
            public static final MensaEventPriority LIZIZ = MensaEventPriority.GUEST_MODE;
            public static final C21583219Rz LIZJ = C21583219Rz.LIZIZ;

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return LIZIZ;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return LIZJ;
            }

            @Override // X.C19S5
            public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                if (ComplianceServiceProvider.businessService().isGuestMode()) {
                    ComplianceServiceProvider.businessService().showExitGuestModeDialog(C19RT.LIZJ(mContext));
                    return MensaEventFunction.OTHER;
                }
                return null;
            }
        }, new C19S5() { // from class: X.19PV
            public static final MensaEventPriority LIZIZ = MensaEventPriority.AD;
            public static final C19S0 LIZJ = C19S0.LIZIZ;

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return LIZIZ;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return LIZJ;
            }

            @Override // X.C19S5
            public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                InterfaceC1564960qiZ interfaceC1564960qiZLIZJ;
                C21615119bm c21615119bmLJ;
                int i;
                User author;
                IAdLogService iAdLogServiceLJI;
                C19818112Zc c19818112ZcOnAdEventWithRefer;
                JSONObject logExtraJSONObject;
                String str;
                String strOptString;
                String strOptString2;
                String strOptString3;
                Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                MensaParams mParams = mContext.getMParams();
                Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
                if (awemeLIZIZ == null || Intrinsics.areEqual(mEvent, C19S2.LIZIZ)) {
                    return null;
                }
                FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mContext);
                if (CommonAdDataBaseUtils.LJJIZ(awemeLIZIZ) && (iAdLogServiceLJI = AdLogService.LJI()) != null && (c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("feed_ad", "otherclick", AwemeRawAdExtensions.LIZIZ(awemeLIZIZ), MiPushMessage.KEY_TITLE)) != null) {
                    if (C193I.LJIIIIZZ(awemeLIZIZ)) {
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
                        if (awemeRawAdLIZIZ != null) {
                            logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject();
                        } else {
                            logExtraJSONObject = null;
                        }
                        Pair[] pairArr = new Pair[4];
                        if (AwemeAdRankUtilsKt.LIZ(awemeLIZIZ)) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        pairArr[0] = TuplesKt.to("is_soft_ad", str);
                        if (logExtraJSONObject != null) {
                            strOptString = logExtraJSONObject.optString("playlet_id");
                        } else {
                            strOptString = null;
                        }
                        String str2 = "";
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        pairArr[1] = TuplesKt.to("series_id", strOptString);
                        if (logExtraJSONObject == null || (strOptString2 = logExtraJSONObject.optString("author_ies_user_id")) == null) {
                            strOptString2 = "";
                        }
                        pairArr[2] = TuplesKt.to("author_ies_user_id", strOptString2);
                        if (logExtraJSONObject != null && (strOptString3 = logExtraJSONObject.optString("compilation_id")) != null) {
                            str2 = strOptString3;
                        }
                        pairArr[3] = TuplesKt.to("mix_id", str2);
                        c19818112ZcOnAdEventWithRefer.LIZ(MapsKt__MapsKt.mapOf(pairArr));
                    }
                    c19818112ZcOnAdEventWithRefer.LJIIIZ();
                }
                VideoItemParams videoItemParams = mParams.LIZJ;
                if (videoItemParams != null) {
                    interfaceC1564960qiZLIZJ = videoItemParams.LIZJ();
                } else {
                    interfaceC1564960qiZLIZJ = null;
                }
                VideoItemParams videoItemParams2 = mParams.LIZJ;
                if (videoItemParams2 != null) {
                    c21615119bmLJ = videoItemParams2.LJ();
                } else {
                    c21615119bmLJ = null;
                }
                if (interfaceC1564960qiZLIZJ != null && c21615119bmLJ != null) {
                    if (CommonAdDataBaseUtils.LJJJJJL(C19RT.LJ(mContext))) {
                        i = 34;
                    } else {
                        i = 1;
                    }
                    if (awemeLIZIZ.isAd() && (author = awemeLIZIZ.getAuthor()) != null && author.isLive()) {
                        AdOpenUtilsService.LIZ().LJIJJ(awemeLIZIZ, "live_project_detail_show_pid_feed_title");
                        AdOpenUtilsService.LIZ().LJIIIIZZ(awemeLIZIZ, C19RT.LJ(mContext));
                    }
                    IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via((View) C19RT.LIZLLL(mContext));
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    if (iAdOpenUtilsServiceLIZ.LJJ(fragmentActivityLIZJ, awemeLIZIZ, c21615119bmLJ, i, btmSDK.createJumpSourceBtmToken("c70244.d190889", pageFinderVia, CommonAdUtilsKt.LJ(awemeLIZIZ)), interfaceC1564960qiZLIZJ)) {
                        return MensaEventFunction.OTHER;
                    }
                }
                return null;
            }
        }, new C19S5() { // from class: X.19PW
            public static final MensaEventPriority LIZIZ = MensaEventPriority.RELATED_VIDEO;
            public static final C19S6 LIZJ = C19SI.LIZJ(C19S0.LIZIZ, C19S2.LIZIZ);

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return LIZIZ;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return LIZJ;
            }

            @Override // X.C19S5
            public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                String previousPage;
                String eventType;
                boolean zLJ;
                VideoItemParams videoItemParams;
                Aweme aweme;
                FeedParam feedParamLJJ;
                Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                if (C21629519e6.LJJJIL(mContext.getMParams().LIZ)) {
                    return null;
                }
                IRelatedVideoService.Companion.get().LJJIJIL();
                if (!C21571819Np.LIZ.LJ(C19RT.LJ(mContext))) {
                    return null;
                }
                VideoItemParams videoItemParams2 = mContext.getMParams().LIZJ;
                if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                    previousPage = feedParamLJJ.getPreviousPage();
                } else {
                    previousPage = null;
                }
                if (Intrinsics.areEqual(previousPage, "related_video_page") || XrtcProxyServiceImpl.LJJIJ().LJIIJJI()) {
                    return null;
                }
                VideoItemParams videoItemParams3 = mContext.getMParams().LIZJ;
                if (videoItemParams3 != null) {
                    eventType = videoItemParams3.getEventType();
                } else {
                    eventType = null;
                }
                if ((Intrinsics.areEqual(eventType, "homepage_mediumvideo") && (videoItemParams = mContext.getMParams().LIZJ) != null && (aweme = videoItemParams.getAweme()) != null && aweme.lvideoBrief != null) || C21629519e6.LJJLIIIJLLLLLLLZ(mContext.getMParams().LIZ)) {
                    return null;
                }
                if (Intrinsics.areEqual(mEvent, C19S0.LIZIZ)) {
                    zLJ = LJ(mContext, MiPushMessage.KEY_TITLE);
                } else {
                    if (!Intrinsics.areEqual(mEvent, C19S2.LIZIZ)) {
                        return null;
                    }
                    zLJ = LJ(mContext, "expand");
                }
                if (!zLJ) {
                    return null;
                }
                return MensaEventFunction.OTHER;
            }

            public static boolean LJ(MensaContext mensaContext, String str) {
                VideoItemParams videoItemParams;
                String enterFrom;
                boolean zLJIIJJI;
                Map mutableMap;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                IFeedViewHolder currentViewHolderP;
                InterfaceC2195308c8 feedUGView;
                View rootView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                String secUid;
                String str2;
                Boolean boolValueOf;
                Long lValueOf;
                IPlayerManager iPlayerManagerLJIIJ;
                View videoView;
                ViewGroup.LayoutParams layoutParams;
                RelatedAnimationType relatedAnimationType;
                FrameLayout.LayoutParams layoutParams2;
                int i;
                int height;
                int height2;
                IFeedViewHolder currentViewHolderP2;
                IFeedPlayerView feedPlayerView;
                View videoView2;
                IFeedViewHolder currentViewHolderP3;
                InterfaceC2195308c8 feedUGView2;
                IFeedViewHolder currentViewHolderP4;
                IFeedPlayerView feedPlayerView2;
                View videoView3;
                IFeedViewHolder currentViewHolderP5;
                IFeedPlayerView feedPlayerView3;
                FeedPlayerContext feedPlayerContext;
                FeedPlayerContext feedPlayerContext2;
                IPlayerManager iPlayerManagerLJIIJ2;
                FeedPlayerContext feedPlayerContext3;
                TextPaint paint;
                Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
                int iLIZJ = 0;
                if (awemeLIZIZ == null || (videoItemParams = mensaContext.getMParams().LIZJ) == null) {
                    return false;
                }
                FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mensaContext);
                MensaParams mParams = mensaContext.getMParams();
                FeedParam feedParamLJJ = videoItemParams.LJJ();
                View rootView2 = null;
                if (feedParamLJJ != null) {
                    enterFrom = feedParamLJJ.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                if (Intrinsics.areEqual(enterFrom, "related_video_page")) {
                    return false;
                }
                String str3 = MiPushMessage.KEY_TITLE;
                if (Intrinsics.areEqual(str, MiPushMessage.KEY_TITLE)) {
                    IRelatedVideoService.Companion.get().LJJIJIL();
                    zLJIIJJI = C21571819Np.LIZ.LJIIJ(awemeLIZIZ);
                } else {
                    if (Intrinsics.areEqual(str, "expand")) {
                        IRelatedVideoService.Companion.get().LJJIJIL();
                        zLJIIJJI = C21571819Np.LIZ.LJIIJJI(awemeLIZIZ);
                    }
                    return false;
                }
                if (zLJIIJJI) {
                    if (awemeLIZIZ.isCanPlay() && !awemeLIZIZ.isDelete()) {
                        MensaCommonHelper.LIZ.getClass();
                        if (MensaCommonHelper.LJIIJ(awemeLIZIZ)) {
                            return false;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - mParams.LJJIJIIJIL < 1000) {
                            return true;
                        }
                        mParams.LJJIJIIJIL = jCurrentTimeMillis;
                        Map mapLIZ = C19SF.LIZ(mensaContext, "enter_related_video", null, 12);
                        if (mapLIZ != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ)) != null) {
                            if (!Intrinsics.areEqual(str, MiPushMessage.KEY_TITLE)) {
                                str3 = "spread";
                            }
                            mutableMap.put("click_region", str3);
                        } else {
                            mutableMap = null;
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.RelatedVideoEventListener", "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.RelatedVideoEventListener", "handleRelatedVideoClick", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Ljava/lang/String;)Z", "0");
                        SearchEntityTextExtraRepo.LIZ(awemeLIZIZ, C19RT.LJ(mensaContext));
                        String aid = awemeLIZIZ.getAid();
                        if (aid == null) {
                            return false;
                        }
                        ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL(mensaContext);
                        String desc = awemeLIZIZ.getDesc();
                        if (desc != null && scrollMentionTextViewLIZLLL != null && (paint = scrollMentionTextViewLIZLLL.getPaint()) != null) {
                            new StaticLayout(desc, 0, desc.length(), paint, scrollMentionTextViewLIZLLL.getWidth(), Layout.Alignment.ALIGN_NORMAL, scrollMentionTextViewLIZLLL.getLineSpacingMultiplier(), 0.0f, false).getHeight();
                        }
                        AwemeService.LJIJI().LLIIIZ(awemeLIZIZ);
                        BaseFeedPlayerView baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView;
                        if (((baseFeedPlayerView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = baseFeedPlayerView.LJI()) != null) || ((interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedUGView = currentViewHolderP.getFeedUGView()) != null && (rootView = feedUGView.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ifq)) != null)) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
                        }
                        IRelatedVideoService.Companion companion = IRelatedVideoService.Companion;
                        companion.get().LJJIJIL();
                        C21571819Np c21571819Np = C21571819Np.LIZ;
                        String strLJ = C19RT.LJ(mensaContext);
                        User author = awemeLIZIZ.getAuthor();
                        String str4 = "";
                        if (author == null || (secUid = author.getSecUid()) == null) {
                            secUid = "";
                        }
                        String aid2 = awemeLIZIZ.getAid();
                        if (aid2 != null) {
                            str4 = aid2;
                        }
                        boolean z = !awemeLIZIZ.isCopyRightLongVideo();
                        RelatedVideoExtraStruct relatedVideoExtraStruct = awemeLIZIZ.relatedVideoExtra;
                        if (relatedVideoExtraStruct != null) {
                            str2 = relatedVideoExtraStruct.tags;
                        } else {
                            str2 = null;
                        }
                        MediumVideoRelatedParams mediumVideoRelatedParams = new MediumVideoRelatedParams("video_title", true, 2, z, str2, "", c21571819Np.LJIIIIZZ(), c21571819Np.LJIIIZ(), false, false, false, false);
                        RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams = new RelatedVideoEnterPlayerParams();
                        RelatedVideoPlaySharedInfo relatedVideoPlaySharedInfo = new RelatedVideoPlaySharedInfo();
                        relatedVideoPlaySharedInfo.setAid(aid);
                        InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
                        if (interfaceC1659530tB62 != null && (feedPlayerContext3 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                            boolValueOf = Boolean.valueOf(feedPlayerContext3.LJIJI(awemeLIZIZ));
                        } else {
                            boolValueOf = null;
                        }
                        relatedVideoPlaySharedInfo.setPaused(boolValueOf);
                        InterfaceC1659530tB6 interfaceC1659530tB63 = videoItemParams.mFeedContext;
                        if (interfaceC1659530tB63 != null && (feedPlayerContext2 = interfaceC1659530tB63.feedPlayerContext()) != null && (iPlayerManagerLJIIJ2 = feedPlayerContext2.LJIIJ()) != null) {
                            lValueOf = Long.valueOf(iPlayerManagerLJIIJ2.getCurrentPosition());
                        } else {
                            lValueOf = null;
                        }
                        relatedVideoPlaySharedInfo.setPosition(lValueOf);
                        companion.get().LJIJI(awemeLIZIZ, relatedVideoPlaySharedInfo);
                        relatedVideoEnterPlayerParams.setPlayInfo(relatedVideoPlaySharedInfo);
                        RelatedVideoEnterPlayerParams.Companion companion2 = RelatedVideoEnterPlayerParams.Companion;
                        InterfaceC1659530tB6 interfaceC1659530tB64 = videoItemParams.mFeedContext;
                        if (interfaceC1659530tB64 != null && (feedPlayerContext = interfaceC1659530tB64.feedPlayerContext()) != null) {
                            iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
                        } else {
                            iPlayerManagerLJIIJ = null;
                        }
                        companion2.setSharedPlayer(iPlayerManagerLJIIJ);
                        InterfaceC1659530tB6 interfaceC1659530tB65 = videoItemParams.mFeedContext;
                        if (interfaceC1659530tB65 != null && (currentViewHolderP5 = interfaceC1659530tB65.getCurrentViewHolderP()) != null && (feedPlayerView3 = currentViewHolderP5.getFeedPlayerView()) != null) {
                            videoView = feedPlayerView3.getVideoView();
                        } else {
                            videoView = null;
                        }
                        long jLongValue = ((Number) RelatedVideoEnterAnimDuration.LIZ.getValue()).longValue();
                        InterfaceC1659530tB6 interfaceC1659530tB66 = videoItemParams.mFeedContext;
                        if (interfaceC1659530tB66 != null && (currentViewHolderP4 = interfaceC1659530tB66.getCurrentViewHolderP()) != null && (feedPlayerView2 = currentViewHolderP4.getFeedPlayerView()) != null && (videoView3 = feedPlayerView2.getVideoView()) != null) {
                            layoutParams = videoView3.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                            InterfaceC1659530tB6 interfaceC1659530tB67 = videoItemParams.mFeedContext;
                            if (interfaceC1659530tB67 != null && (currentViewHolderP3 = interfaceC1659530tB67.getCurrentViewHolderP()) != null && (feedUGView2 = currentViewHolderP3.getFeedUGView()) != null) {
                                rootView2 = feedUGView2.getRootView();
                            }
                            if (layoutParams2.gravity == 80) {
                                if (rootView2 != null) {
                                    height = rootView2.getHeight();
                                } else {
                                    height = 0;
                                }
                                InterfaceC1659530tB6 interfaceC1659530tB68 = videoItemParams.mFeedContext;
                                if (interfaceC1659530tB68 != null && (currentViewHolderP2 = interfaceC1659530tB68.getCurrentViewHolderP()) != null && (feedPlayerView = currentViewHolderP2.getFeedPlayerView()) != null && (videoView2 = feedPlayerView.getVideoView()) != null) {
                                    height2 = videoView2.getHeight();
                                } else {
                                    height2 = 0;
                                }
                                i = layoutParams2.bottomMargin - ((height - height2) / 2);
                            } else {
                                i = 0;
                            }
                            if (AdaptationOptimizeVnExperiment.LIZ()) {
                                AhaUtil.Companion.getClass();
                                iLIZJ = C853520XTn.LIZJ() * 2;
                            }
                            iLIZJ += i;
                        }
                        relatedVideoEnterPlayerParams.setOuterSurfaceConfig(RelatedVideoEnterPlayerParams.Companion.LIZ(videoView, jLongValue, 150L, iLIZJ));
                        RelatedAnimationType.Companion.getClass();
                        companion.get().LJJIJIL();
                        if (c21571819Np.LJFF()) {
                            relatedAnimationType = RelatedAnimationType.PAGE_COMPLEX;
                        } else {
                            relatedAnimationType = RelatedAnimationType.SCALE_IN_FADE_OUT;
                        }
                        C1700180uEf.LIZIZ(new RelatedVideoEnterParams(aid, null, "medium_video", strLJ, secUid, "", str4, "related", relatedVideoEnterPlayerParams, "0", "video_title", 65, null, -1, null, mediumVideoRelatedParams, null, new RelatedVideoExtraParams(relatedAnimationType, 0, null, ""), null, null), fragmentActivityLIZJ, new IRelatedVideoActivityCallBack() { // from class: X.0uCt
                            @Override // com.ss.android.ugc.aweme.api.IRelatedVideoActivityCallBack
                            public final void onAwemeChanged(Aweme aweme, Aweme aweme2, String enterAid, float f) {
                                Intrinsics.checkNotNullParameter(enterAid, "enterAid");
                            }
                        });
                        return true;
                    }
                    DmtToast.makeNegativeToast(fragmentActivityLIZJ, R.string.__res_0x7f11b77c).show();
                }
                return false;
            }
        }, MaskLayerEventListener.LIZ, new C19S5() { // from class: X.19SP
            public static final C19ST LIZIZ;
            public static boolean LIZJ;
            public static final MensaEventPriority LIZLLL;
            public static final C19S6 LJ;

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return LIZLLL;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return LJ;
            }

            static {
                C19ST c19st = new C19ST();
                ((ArrayList) c19st.LIZ).add(new InterfaceC21585219St() { // from class: X.19SU
                    @Override // X.InterfaceC21585219St
                    public final void LIZ(MensaContext mensaContext) {
                        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                        DetailPagePanelDataPreloader.LIZ(mensaContext.getMParams().LIZJ);
                    }

                    @Override // X.InterfaceC21585219St
                    public final boolean LIZIZ(C19SN event, MensaContext mensaContext) {
                        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (Intrinsics.areEqual(event, C21585319Su.LIZIZ)) {
                            DetailPagePanelDataPreloader.LIZJ(DetailPagePanelDataPreloader.PreloadSource.ON_DESC_DOWN, C19RT.LIZ(mensaContext), mensaContext.getMParams().LIZJ);
                            return true;
                        }
                        if (Intrinsics.areEqual(event, C21585419Sv.LIZIZ)) {
                            DetailPagePanelDataPreloader.LIZJ(DetailPagePanelDataPreloader.PreloadSource.ON_TOGGLE_DOWN, C19RT.LIZ(mensaContext), mensaContext.getMParams().LIZJ);
                            return true;
                        }
                        return false;
                    }
                });
                if (!DppPrefExp.LIZJ()) {
                    ((ArrayList) c19st.LIZ).add(new InterfaceC21585219St() { // from class: X.19Sb
                        @Override // X.InterfaceC21585219St
                        public final void LIZ(MensaContext mensaContext) {
                            Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                            C1229360hzH.LIZ(C19RT.LIZ(mensaContext), false);
                        }

                        @Override // X.InterfaceC21585219St
                        public final boolean LIZIZ(C19SN event, MensaContext mensaContext) {
                            Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
                            Intrinsics.checkNotNullParameter(event, "event");
                            C1229360hzH.LIZLLL(C19RT.LIZ(mensaContext), "pod");
                            return true;
                        }
                    });
                }
                LIZIZ = c19st;
                LIZLLL = MensaEventPriority.MASK_LAYER;
                LJ = C19SI.LIZJ(C19SI.LIZJ(C21585319Su.LIZIZ, C21585419Sv.LIZIZ), C19S3.LIZIZ);
            }

            public static boolean LJ(float f, float f2) {
                RectF rectF;
                float fLJIIJJI = f2 - C14HE.LJIIJJI();
                C1868100ybV c1868100ybVLJ = C1212510hY6.LIZ.LJ();
                if (c1868100ybVLJ != null) {
                    rectF = c1868100ybVLJ.LIZIZ;
                } else {
                    rectF = null;
                }
                if (rectF != null) {
                    float f3 = rectF.left;
                    if (f <= rectF.right && f3 <= f) {
                        float f4 = rectF.top;
                        if (fLJIIJJI <= rectF.bottom && f4 <= fLJIIJJI) {
                            return true;
                        }
                    }
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:110:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
            @Override // X.C19S5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction LIZJ(X.C19SN r11, com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r12) {
                /*
                    Method dump skipped, instructions count: 524
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19SP.LIZJ(X.19SN, com.ss.android.ugc.aweme.feed.mensa.model.MensaContext):com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction");
            }
        }, C19S4.LIZ, PlatformDescEventListener.LIZ, new C19S5() { // from class: X.19Rv
            public final MensaEventPriority LIZ = MensaEventPriority.LONG_PRESS_PANEL;
            public final C19S3 LIZIZ = C19S3.LIZIZ;

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return this.LIZ;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.C19S5
            public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                QLiveData<String> qLiveData;
                Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                FeedItemFragmentVM feedItemFragmentVM = mContext.getFeedItemFragmentVM();
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.j5) != null) {
                    qLiveData.setValue("LongPressPanelEventListener");
                }
                return MensaEventFunction.OTHER;
            }
        }, new C19S5() { // from class: X.19Rq
            public static final MensaEventPriority LIZIZ = MensaEventPriority.LONG_VIDEO_PLUS;
            public static final C19S6 LIZJ = C19SI.LIZJ(C19SI.LIZJ(C19S0.LIZIZ, C19S2.LIZIZ), C19S1.LIZIZ);

            @Override // X.C19S5
            public final MensaEventPriority LIZ() {
                return LIZIZ;
            }

            @Override // X.C19S5
            public final C19SN LIZIZ() {
                return LIZJ;
            }

            @Override // X.C19S5
            public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                Object tag;
                VideoItemParams videoItemParams;
                TextExtraStruct textExtraStruct;
                Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                Intrinsics.checkNotNullParameter(mContext, "mContext");
                MensaParams mParams = mContext.getMParams();
                ILongVideoPlusService.LIZ.getClass();
                if (!ILongVideoPlusService.Companion.LIZ().LJJ(mParams.LIZ)) {
                    return null;
                }
                C19S1 c19s1 = C19S1.LIZIZ;
                if (Intrinsics.areEqual(mEvent, c19s1) && (videoItemParams = mContext.getMParams().LIZJ) != null && videoItemParams.getAweme() != null && (textExtraStruct = mContext.getMParams().LJJIZ) != null && textExtraStruct.getType() == 19) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", (Map<String, String>) C19SF.LIZ(mContext, "lv_info", null, 12), "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.LongVideoPlusDescEventListener", "com.ss.android.ugc.aweme.feed.mensa.behavior.event.biz.LongVideoPlusDescEventListener", "onClickSpan", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;)Z", "0");
                    SmartRouter.buildRoute(C19RT.LIZJ(mContext), textExtraStruct.openUrl).open();
                    return MensaEventFunction.OTHER;
                }
                if (Intrinsics.areEqual(mEvent, c19s1) || !ILongVideoPlusService.Companion.LIZ().LJ().LIZIZ()) {
                    return null;
                }
                MensaParams mParams2 = mContext.getMParams();
                CharSequence charSequence = mParams2.LJII;
                CharSequence charSequence2 = mParams2.LJIIIZ;
                ViewGroup viewGroup = mParams2.LIZIZ.LIZLLL;
                if (charSequence != null && charSequence2 != null) {
                    if (viewGroup == null || (tag = viewGroup.getTag(mParams2.LJFF())) == null) {
                        tag = Boolean.FALSE;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(tag, Boolean.FALSE);
                    ILongVideoPlusService.Companion.LIZ().LJJIIJZLJL(mContext.getFeedItemFragment(), zAreEqual);
                    if (!zAreEqual) {
                        PlatformDescEventListener.LIZ.LIZJ(mEvent, mContext);
                    }
                }
                return MensaEventFunction.OTHER;
            }
        });
        if (DppPrefExp.LIZJ()) {
            listMutableListOf.add(new C19S5() { // from class: X.19SO
                public static final MensaEventPriority LIZIZ = MensaEventPriority.MASK_LAYER;
                public static final C19S6 LIZJ = C19SI.LIZJ(C21585319Su.LIZIZ, C21585419Sv.LIZIZ);

                @Override // X.C19S5
                public final MensaEventPriority LIZ() {
                    return LIZIZ;
                }

                @Override // X.C19S5
                public final C19SN LIZIZ() {
                    return LIZJ;
                }

                @Override // X.C19S5
                public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                    String eventType;
                    Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                    Intrinsics.checkNotNullParameter(mContext, "mContext");
                    Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
                    if (awemeLIZIZ == null) {
                        return null;
                    }
                    VideoItemParams videoItemParams = mContext.getMParams().LIZJ;
                    if (videoItemParams != null) {
                        eventType = videoItemParams.getEventType();
                    } else {
                        eventType = null;
                    }
                    if (DetailPagePanelProxy.LIZJ(awemeLIZIZ, eventType) && mContext.getMParams().LJJLIIIIJ != -1.0f && mContext.getMParams().LJJLIIIJ != -1.0f && (Intrinsics.areEqual(mEvent, C21585419Sv.LIZIZ) || Intrinsics.areEqual(mEvent, C21585319Su.LIZIZ))) {
                        C1229360hzH.LIZLLL(C19RT.LIZ(mContext), "pod");
                    }
                    return null;
                }
            });
        }
        if (FeedDescInteractionUnifiedExperiment.LIZJ) {
            listMutableListOf.add(new C19S5() { // from class: X.19SH
                public static final MensaEventPriority LIZIZ = MensaEventPriority.RELATED_RECOMMEND;
                public static final C19S6 LIZJ = C19SI.LIZJ(C19SI.LIZJ(C19SI.LIZJ(C19S0.LIZIZ, C19S2.LIZIZ), C19S1.LIZIZ), C1030860cp7.LIZIZ);

                @Override // X.C19S5
                public final MensaEventPriority LIZ() {
                    return LIZIZ;
                }

                @Override // X.C19S5
                public final C19SN LIZIZ() {
                    return LIZJ;
                }

                @Override // X.C19S5
                public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
                    Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                    Intrinsics.checkNotNullParameter(mContext, "mContext");
                    MaskLayerEventListener maskLayerEventListener = MaskLayerEventListener.LIZ;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return maskLayerEventListener.LIZLLL(mEvent, mContext, string);
                }

                public static void LJ(MensaContext mensaContext, String str, String str2) {
                    FeedParam feedParamP;
                    HashMap<String, String> logExtra;
                    String str3;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    MensaParams mParams = mensaContext.getMParams();
                    VideoItemParams videoItemParams = mParams.LIZJ;
                    Aweme aweme = mParams.LIZ;
                    if (aweme != null && C1671410tUG.LIZLLL(aweme)) {
                        if (videoItemParams != null) {
                            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                            if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null && (logExtra = feedParamP.getLogExtra()) != null) {
                                if (mParams.LJJIII) {
                                    str3 = ProfileManager.VERSION;
                                } else {
                                    str3 = "0";
                                }
                                logExtra.put("is_desc_fold", str3);
                                logExtra.put("click_method", str);
                                logExtra.put("function_name", str2);
                            }
                            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = videoItemParams.mOnInternalEventListener;
                            if (interfaceC2238708j8 != null) {
                                C21629419e5 c21629419e5 = new C21629419e5(70, aweme);
                                c21629419e5.LJIIL = str;
                                interfaceC2238708j8.onInternalEvent(c21629419e5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    FragmentActivity fragmentActivityLIZ = C19RT.LIZ(mensaContext);
                    C857510Xdi c857510Xdi = new C857510Xdi();
                    c857510Xdi.LIZIZ = string;
                    c857510Xdi.LIZLLL = Boolean.valueOf(mParams.LJJIII);
                    c857510Xdi.LIZJ = str2;
                    DetailPagePanelProxy.LJIIIIZZ(fragmentActivityLIZ, videoItemParams, str, c857510Xdi);
                }

                @Override // X.C19S5
                public final MensaEventFunction LIZLLL(C19SN mEvent, MensaContext mContext, String processId) {
                    boolean z;
                    boolean z2;
                    boolean z3;
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(mEvent, "mEvent");
                    Intrinsics.checkNotNullParameter(mContext, "mContext");
                    Intrinsics.checkNotNullParameter(processId, "processId");
                    Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
                    if (awemeLIZIZ == null) {
                        return null;
                    }
                    String strLJ = C19RT.LJ(mContext);
                    if (awemeLIZIZ.isAd() || awemeLIZIZ.isMusicVideo() || C21629519e6.LJJJZ(awemeLIZIZ)) {
                        return null;
                    }
                    if (awemeLIZIZ.getAwemeType() != 0 && awemeLIZIZ.getAwemeType() != 4) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (awemeLIZIZ.getAwemeType() != 127 && awemeLIZIZ.getAwemeType() != 128) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (awemeLIZIZ.getAwemeType() == 51) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z && !z2 && !z3 && !C1671410tUG.LIZLLL(awemeLIZIZ)) {
                        return null;
                    }
                    if (!C1671410tUG.LIZLLL(awemeLIZIZ) && !Intrinsics.areEqual(strLJ, "homepage_hot") && !Intrinsics.areEqual(strLJ, "homepage_follow")) {
                        return null;
                    }
                    String str = "pic_more";
                    if (Intrinsics.areEqual(mEvent, C19S0.LIZIZ)) {
                        if (!C1671410tUG.LIZLLL(awemeLIZIZ)) {
                            str = "video_more";
                        }
                        LJ(mContext, "click_caption", str);
                        if (C1671410tUG.LIZLLL(awemeLIZIZ)) {
                            return MensaEventFunction.PIC_MORE;
                        }
                        return MensaEventFunction.VIDEO_MORE;
                    }
                    String str2 = "click_btn";
                    if (Intrinsics.areEqual(mEvent, C19S2.LIZIZ)) {
                        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
                        if (DppAIPanelExp.LIZ(C19RT.LIZIZ(mContext), C19RT.LJ(mContext))) {
                            str2 = "ai_parse";
                        }
                        if (!C1671410tUG.LIZLLL(awemeLIZIZ)) {
                            str = "video_more";
                        }
                        LJ(mContext, str2, str);
                        if (C1671410tUG.LIZLLL(awemeLIZIZ)) {
                            return MensaEventFunction.PIC_MORE;
                        }
                        return MensaEventFunction.VIDEO_MORE;
                    }
                    if (Intrinsics.areEqual(mEvent, C1030860cp7.LIZIZ)) {
                        if (!C1671410tUG.LIZLLL(awemeLIZIZ)) {
                            str = "video_more";
                        }
                        LJ(mContext, "click_blank", str);
                        if (C1671410tUG.LIZLLL(awemeLIZIZ)) {
                            return MensaEventFunction.PIC_MORE;
                        }
                        return MensaEventFunction.VIDEO_MORE;
                    }
                    String str3 = "";
                    if (Intrinsics.areEqual(mEvent, C19S1.LIZIZ)) {
                        TextExtraStruct textExtraStruct = mContext.getMParams().LJJIZ;
                        if (textExtraStruct != null && (numValueOf = Integer.valueOf(textExtraStruct.getType())) != null) {
                            if (numValueOf.intValue() == 1) {
                                str3 = textExtraStruct.isCommerce() ? "ad_hashtag" : "hashtag";
                            } else if (numValueOf != null) {
                                if (numValueOf.intValue() == 0) {
                                    int subtype = textExtraStruct.getSubtype();
                                    str3 = subtype != 1 ? (subtype == 2 || subtype == 5 || subtype == 9) ? UGCMonitor.EVENT_COMMENT : "at" : "co_shoot";
                                } else if (numValueOf.intValue() == 5 || numValueOf.intValue() == 65285) {
                                    str3 = "search_words";
                                }
                            }
                        }
                        if (str3.length() == 0) {
                            if (mContext.getMParams().LJJLIIIJJI) {
                                str3 = "content_trans";
                            }
                            mContext.getMParams().LJJLIIIJJI = false;
                        }
                        LJ(mContext, "click_btn", str3);
                        if (C1671410tUG.LIZLLL(awemeLIZIZ)) {
                            return MensaEventFunction.PIC_MORE;
                        }
                        return MensaEventFunction.VIDEO_MORE;
                    }
                    LJ(mContext, "click_blank", "");
                    return null;
                }
            });
        }
        LIZ = listMutableListOf;
    }

    public static List LIZ(MensaContext mContext) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        List<C19S5> list = LIZ;
        List listLIZ = C547420LSf.LIZ(mContext.getExtendEvents(), MensaEventFactory$generaEventListeners$1.INSTANCE, C21581319Rg.LIZIZ);
        ArrayList arrayList = new ArrayList();
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            try {
                objCreateFailure = ((InterfaceC21581719Rk) it.next()).provideEventListener(mContext);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.beh.ev.men15", "gen7elis3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            if (objCreateFailure != null) {
                arrayList.add(objCreateFailure);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt__IterablesKt.flatten(arrayList));
    }
}
