package com.ss.android.ugc.aweme.search.videoabstract.detailbutton;

import X.C1079290e5E;
import X.C1181120gjT;
import X.C1191120gzb;
import X.C1200700hF3;
import X.C1204600hLL;
import X.C515190K2g;
import X.C8398039t;
import X.InterfaceC1659530tB6;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.feed.VideoStatusService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.AiBotAbstract;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.search.generalabstract.mob.SearchGeneralAbstractEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.DcmInfo;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchAiRefineHelper {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchAiRefineHelper_<clinit>_handler");
        LIZ = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r6) {
        /*
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            if (r6 == 0) goto L1d
            X.0tB6 r0 = r6.mFeedContext     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L1d
            android.app.Activity r1 = r0.getActivityP()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L1d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L1d
            org.json.JSONObject r1 = com.ss.android.ugc.aweme.feed.play.EventTrackingUtils.getSearchParamsFromPipeline(r0, r1)     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L1e
        L1d:
            r1 = r5
        L1e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L22
            goto L35
        L22:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.videoabstract.det34.SearchAiRefineHelper"
            java.lang.String r0 = "searchParamsObj"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L35:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L3c
            r5 = r1
        L3c:
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchAiRefineHelper.LJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            java.lang.String r5 = X.C0YYD.LIZ(r6)
            r4 = 0
            if (r6 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r6.getSearchExtraStruct()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.search.AiBotAbstract r3 = r0.getAiBotAbstract()
            if (r3 == 0) goto L55
            java.lang.String r2 = r3.getAiSearchExternalContentId()
        L17:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[aiBotAbstractOk] aiBotAbstract:"
            r1.append(r0)
            if (r3 == 0) goto L2a
            int r0 = r3.hashCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L2a:
            r1.append(r4)
            java.lang.String r0 = " id:"
            r1.append(r0)
            r1.append(r2)
            r0 = 32
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SearchAiRefineHelper"
            X.C1181120gjT.LIZ(r0, r1)
            r1 = 1
            if (r2 == 0) goto L52
            int r0 = r2.length()
            if (r0 == 0) goto L52
            r0 = 0
        L50:
            r1 = r1 ^ r0
            return r1
        L52:
            r0 = 1
            goto L50
        L54:
            r3 = r4
        L55:
            r2 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchAiRefineHelper.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static void LIZJ(VideoItemParams videoItemParams, String str, C1191120gzb c1191120gzb) {
        String authorUid;
        String str2;
        String str3;
        String aid;
        FeedViewPagerContext feedViewPagerContext;
        Integer numValueOf;
        String string;
        SearchGeneralAbstractEvent searchGeneralAbstractEvent = new SearchGeneralAbstractEvent("abstract_inner_panel_show");
        Fragment fragment = videoItemParams.fragment;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1128.b91781.c0.d0", pageFinderVia);
        if (mapCreateReportParams != null) {
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                Object value = entry.getValue();
                if (value != null && (string = value.toString()) != null) {
                    searchGeneralAbstractEvent.appendCustomParams(entry.getKey(), string);
                }
            }
        }
        Intrinsics.checkNotNull(searchGeneralAbstractEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseMobEvent");
        Intrinsics.checkNotNull(searchGeneralAbstractEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseMobEvent");
        Aweme aweme = videoItemParams.getAweme();
        DcmInfo dcmInfo = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchGeneralAbstractEvent.LJ("author_id", authorUid, c8398039t);
        if (c1191120gzb != null) {
            str2 = c1191120gzb.LIZIZ;
        } else {
            str2 = null;
        }
        searchGeneralAbstractEvent.LJ("content_type", str2, c8398039t);
        searchGeneralAbstractEvent.LJ("enter_from", videoItemParams.getEventType(), c8398039t);
        if (c1191120gzb != null) {
            str3 = c1191120gzb.LIZ;
        } else {
            str3 = null;
        }
        searchGeneralAbstractEvent.LJ("enter_from_second", str3, c8398039t);
        searchGeneralAbstractEvent.LJ("enter_type", str, c8398039t);
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        searchGeneralAbstractEvent.LJ("group_id", aid, c8398039t);
        searchGeneralAbstractEvent.LJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJ(videoItemParams)), c8398039t);
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && (numValueOf = Integer.valueOf(feedViewPagerContext.LJIIIIZZ())) != null && numValueOf.intValue() >= 0) {
            searchGeneralAbstractEvent.LIZLLL("content_rank", numValueOf.toString());
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null) {
            dcmInfo = aweme3.getDcmInfo();
        }
        EventTrackingUtils.mergeSearchParamsFromDcm(searchGeneralAbstractEvent, dcmInfo, Boolean.TRUE);
        searchGeneralAbstractEvent.post();
    }

    public static void LIZLLL(FragmentActivity fragmentActivity, VideoItemParams videoItemParams, C1191120gzb c1191120gzb) throws JSONException {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        AiBotAbstract aiBotAbstract;
        String aiSearchExternalContentId;
        UrlModel cover;
        ViewModelProvider viewModelProviderOf;
        C1200700hF3 c1200700hF3;
        if (fragmentActivity != null && videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (aiBotAbstract = searchExtraStruct.getAiBotAbstract()) != null && (aiSearchExternalContentId = aiBotAbstract.getAiSearchExternalContentId()) != null && aiSearchExternalContentId.length() > 0) {
            String str = null;
            if (1 != 0 && aiSearchExternalContentId != null) {
                String strOptString = LJ(videoItemParams).optString("search_id");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[openAISearch] searchId:");
                sb.append(strOptString);
                sb.append(" externalContentId:");
                sb.append(aiSearchExternalContentId);
                C1181120gjT.LIZ("SearchAiRefineHelper", StringBuilderCache.release(sb));
                String eventType = videoItemParams.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                VideoStatusService.INSTANCE.interceptVideoPause("ai_chat", eventType);
                C1079290e5E.LIZIZ.LIZJ().setInterruptPauseLoop(true);
                Fragment fragment = videoItemParams.fragment;
                if (fragment != null && (viewModelProviderOf = ViewModelProviders.of(fragment)) != null && (c1200700hF3 = (C1200700hF3) viewModelProviderOf.get(C1200700hF3.class)) != null) {
                    c1200700hF3.b = videoItemParams;
                    if (!c1200700hF3.a) {
                        c1200700hF3.a = true;
                        C1204600hLL.LIZ.observe(fragmentActivity, new C515190K2g(new ALambdaS499S0200000_26(c1191120gzb, c1200700hF3, 90)));
                    }
                    c1200700hF3.c = videoItemParams.mFeedContext.feedPlayerContext().LJIJJ();
                }
                C1204600hLL.LIZIZ = videoItemParams;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//search/aigc");
                smartRouteBuildRoute.withParam("enter_from", eventType);
                smartRouteBuildRoute.withParam("group_id", aweme.getAid());
                smartRouteBuildRoute.withParam("enter_type", "seven_split_screen");
                if (c1191120gzb != null) {
                    str = c1191120gzb.LIZ;
                }
                smartRouteBuildRoute.withParam("enter_method", str);
                smartRouteBuildRoute.withParam("seven_split_from_video", true);
                smartRouteBuildRoute.withParam("ai_search_video_id", aweme.getAid());
                smartRouteBuildRoute.withParam("pre_search_id", strOptString);
                smartRouteBuildRoute.withParam("external_content_id", aiSearchExternalContentId);
                smartRouteBuildRoute.withParam("search_dedup_key", aiSearchExternalContentId);
                if (c1191120gzb != null) {
                    smartRouteBuildRoute.withParam("enter_from_second", c1191120gzb.LIZ);
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("source", 10);
                jSONObject.put("ai_search_enter_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                smartRouteBuildRoute.withParam("client_server_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                Video video = aweme.getVideo();
                if (video != null && (cover = video.getCover()) != null) {
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(cover.getUrlList());
                    urlModel.setWidth(cover.getWidth());
                    urlModel.setHeight(cover.getHeight());
                    urlModel.setUri(cover.getUri());
                    smartRouteBuildRoute.withParam("ai_search_video_cover_info", GsonUtil.toJson(urlModel));
                }
                smartRouteBuildRoute.open();
            }
        }
    }

    public static void LIZIZ(VideoItemParams videoItemParams, String str, String str2, String str3) throws JSONException {
        String dcm;
        DcmInfo dcmInfo;
        if (!Intrinsics.areEqual(GeneralSearchAiRefineExp.LIZIZ(), "panel_ai") || videoItemParams == null) {
            return;
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
            dcm = dcmInfo.getDcm();
        } else {
            dcm = null;
        }
        JSONObject jSONObjectLJ = LJ(videoItemParams);
        String strOptString = jSONObjectLJ.optString("enter_from");
        String strOptString2 = jSONObjectLJ.optString("search_id");
        String strOptString3 = jSONObjectLJ.optString("search_result_id");
        String strOptString4 = jSONObjectLJ.optString("search_result_id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ai_chat_button_position", "video_icon");
        jSONObject.put("ai_chat_button_position_second", "");
        if (dcm != null && dcm.length() != 0) {
            jSONObject.put("dcm", dcm);
        }
        jSONObject.put("enter_from", strOptString);
        jSONObject.put("feed_btn_type", str);
        jSONObject.put("group_id", strOptString3);
        jSONObject.put("is_inner", 1);
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        jSONObject.put("search_id", strOptString2);
        jSONObject.put("search_result_id", strOptString4);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(videoItemParams.fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams(str3, pageFinderVia).entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, jSONObject, "com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchAiRefineHelper", "com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchAiRefineHelper", "mob", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
