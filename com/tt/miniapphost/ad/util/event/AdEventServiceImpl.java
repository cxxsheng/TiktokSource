package com.tt.miniapphost.ad.util.event;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.ad.service.FlowAdInsertData;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADPlayResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEFlowADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEFlowADShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADOperatorFinish;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADClose;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADOperatorFinish;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TESplashADRenderResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TESplashADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TESplashADShowResult;
import com.tt.miniapphost.util.SchemaUtil;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes43.dex */
public class AdEventServiceImpl implements AdEventService {
    public static final ConcurrentHashMap<String, Long> sRequestAdTimeMap = new ConcurrentHashMap<>();

    public static class AdResultMsgs {
    }

    public static void drawAdPreloadStart(BdpAppContext bdpAppContext) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_preload_start");
        adEventFrom.flush();
    }

    public static void drawAdVideoPreloadStart(BdpAppContext bdpAppContext) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_video_preload_start");
        adEventFrom.flush();
    }

    public static void mpSkipAdPushShow(BdpAppContext bdpAppContext) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_skip_ad_push_show");
        adEventFrom.flush();
    }

    public static void drawAdVideoPreloadEndSuccess(BdpAppContext bdpAppContext) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_video_preload_end");
        adEventFrom.kv("result_type", "success");
        adEventFrom.flush();
    }

    @Override // com.tt.miniapp.ad.service.AdEventService
    public void flowAdInsert(FlowAdInsertData flowAdInsertData) {
        Object obj;
        String errorMsg;
        AdEvent adEventFrom = AdEvent.from(flowAdInsertData.getAppContext());
        adEventFrom.event("mp_flow_ad_insert");
        adEventFrom.kv("source", flowAdInsertData.getSource());
        adEventFrom.kv("component_id", flowAdInsertData.getComponentId());
        String str = "success";
        if (flowAdInsertData.isSuccess()) {
            obj = "success";
        } else {
            obj = "fail";
        }
        adEventFrom.kv("result_type", obj);
        adEventFrom.kv("err_code", Integer.valueOf(flowAdInsertData.getErrorCode()));
        String errorMsg2 = "";
        if (flowAdInsertData.getErrorMsg() == null) {
            errorMsg = "";
        } else {
            errorMsg = flowAdInsertData.getErrorMsg();
        }
        adEventFrom.kv("err_msg", errorMsg);
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) flowAdInsertData.getAppContext().getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) flowAdInsertData.getAppContext().getService(PageTimeline.class)).getCurRouteId();
        if (!flowAdInsertData.isSuccess()) {
            str = "fail";
        }
        String adUnitId = flowAdInsertData.getAdUnitId();
        String componentId = flowAdInsertData.getComponentId();
        int errorCode = flowAdInsertData.getErrorCode();
        if (flowAdInsertData.getErrorMsg() != null) {
            errorMsg2 = flowAdInsertData.getErrorMsg();
        }
        pageTimeline.collectCompInfo(new TEFlowADShowResult(curRouteId, str, adUnitId, componentId, errorCode, errorMsg2), false);
    }

    public static void appInterstitialAdRequestStart(BdpAppContext bdpAppContext, String str) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_game_interstitial_ad_request");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.flush();
    }

    public static void appInterstitialAdShowOver(BdpAppContext bdpAppContext, String str) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_game_interstitial_ad_show_over");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.flush();
    }

    public static void drawAdMannorShowSuccess(BdpAppContext bdpAppContext, String str) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_mannor_show_result");
        adEventFrom.kv("type", str);
        adEventFrom.kv("result_type", "success");
        adEventFrom.flush();
    }

    public static void mpSkipAdPushClick(BdpAppContext bdpAppContext, String str) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_skip_ad_push_click");
        adEventFrom.kv("click_position", str);
        adEventFrom.flush();
    }

    public static void splashAdRenderSuccess(BdpAppContext bdpAppContext, long j) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_splash_ad_render_result");
        adEventFrom.kv("duration", Long.valueOf(j));
        adEventFrom.kv("result_type", "success");
        adEventFrom.flush();
        ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).collectCompInfo(new TESplashADRenderResult(((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId(), "success", 0, "", j), false);
    }

    public static void splashAdRequestSuccess(BdpAppContext bdpAppContext, long j) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_splash_ad_request_result");
        adEventFrom.kv("duration", Long.valueOf(j));
        adEventFrom.kv("result_type", "success");
        adEventFrom.flush();
        ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).collectCompInfo(new TESplashADRequestResult(((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId(), "success", 0, "", j), false);
    }

    public static void splashAdShowSuccess(BdpAppContext bdpAppContext, long j) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_splash_ad_show_result");
        adEventFrom.kv("duration", Long.valueOf(j));
        adEventFrom.kv("result_type", "success");
        adEventFrom.flush();
        ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).collectCompInfo(new TESplashADShowResult(((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId(), "success", 0, "", j), false);
    }

    public static void drawAdRequestStart(BdpAppContext bdpAppContext, String str, int i) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_request_start");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.flush();
    }

    public static void splashAdCustomError(BdpAppContext bdpAppContext, int i, String str) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_splash_ad_custom_error");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("err_msg", str);
        adEventFrom.flush();
    }

    @Override // com.tt.miniapp.ad.service.AdEventService
    public void drawAdShowStart(BdpAppContext bdpAppContext, String str, int i) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_show_start");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.flush();
    }

    public static void appPatchAdClick(BdpAppContext bdpAppContext, boolean z, String str) {
        String strType;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_patch_ad_click");
        if (z) {
            strType = AdType.APP_VIDEO_PATCH_AD_PRE.getStrType();
        } else {
            strType = AdType.APP_VIDEO_PATCH_AD_POST.getStrType();
        }
        adEventFrom.kv("ad_type", strType);
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.flush();
    }

    public static void appPatchAdShow(BdpAppContext bdpAppContext, boolean z, String str) {
        String strType;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_patch_ad_show");
        if (z) {
            strType = AdType.APP_VIDEO_PATCH_AD_PRE.getStrType();
        } else {
            strType = AdType.APP_VIDEO_PATCH_AD_POST.getStrType();
        }
        adEventFrom.kv("ad_type", strType);
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.flush();
    }

    public static void appPatchAdShowOver(BdpAppContext bdpAppContext, boolean z, String str) {
        String strType;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_patch_ad_show_over");
        if (z) {
            strType = AdType.APP_VIDEO_PATCH_AD_PRE.getStrType();
        } else {
            strType = AdType.APP_VIDEO_PATCH_AD_POST.getStrType();
        }
        adEventFrom.kv("ad_type", strType);
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.flush();
    }

    public static void drawAdVideoPreloadEndFail(BdpAppContext bdpAppContext, int i, String str) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_video_preload_end");
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("err_msg", str);
        adEventFrom.flush();
    }

    public static void appInterstitialAdRequestSuccess(BdpAppContext bdpAppContext, String str, long j) {
        String str2;
        String str3 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_game_interstitial_ad_request_result");
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.kv("result_type", "success");
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str3 == null) {
            str3 = "";
        }
        pageTimeline.collectCompInfo(new TEInterstitialADRequestResult(curRouteId, str3, "success", 0, "", SystemClock.elapsedRealtime() - j), false);
    }

    public static void appInterstitialAdRequestFail(BdpAppContext bdpAppContext, String str, int i, String str2) {
        appInterstitialAdRequestFail(bdpAppContext, str, i, str2, 0L);
    }

    public static void appAdClick(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_click");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        if (bool.booleanValue()) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        adEventFrom.flush();
    }

    public static void appAdCreate(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_create");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        if (bool.booleanValue()) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        adEventFrom.flush();
    }

    public static void appAdCreateSuccess(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_create_result");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.kv("result_type", "success");
        if (bool.booleanValue()) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        adEventFrom.flush();
    }

    public static void appAdRequest(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_request");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (bool.booleanValue()) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.flush();
    }

    public static void appAdRequestSuccess(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_request_result");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.kv("result_type", "success");
        if (bool.booleanValue()) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        adEventFrom.flush();
    }

    public static void appAdShow(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_show");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        if (bool.booleanValue()) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        adEventFrom.flush();
    }

    public static void appAdShowOver(BdpAppContext bdpAppContext, String str, String str2, Boolean bool) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_show_over");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        if (bool.booleanValue()) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        adEventFrom.flush();
    }

    public static void appPatchAdEmptyOrder(BdpAppContext bdpAppContext, boolean z, String str, int i) {
        String strType;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_patch_ad_empty_order");
        if (z) {
            strType = AdType.APP_VIDEO_PATCH_AD_PRE.getStrType();
        } else {
            strType = AdType.APP_VIDEO_PATCH_AD_POST.getStrType();
        }
        adEventFrom.kv("ad_type", strType);
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.kv("err_code", Integer.valueOf(i));
        adEventFrom.flush();
    }

    public static void appPatchAdRequest(BdpAppContext bdpAppContext, boolean z, String str, boolean z2) {
        String strType;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_patch_ad_request");
        if (z) {
            strType = AdType.APP_VIDEO_PATCH_AD_PRE.getStrType();
        } else {
            strType = AdType.APP_VIDEO_PATCH_AD_POST.getStrType();
        }
        adEventFrom.kv("ad_type", strType);
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.kv("is_preload", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.flush();
    }

    public static void drawAdCustomError(BdpAppContext bdpAppContext, String str, int i, String str2) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_custom_error");
        adEventFrom.kv("type", str);
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("err_msg", str2);
        adEventFrom.flush();
    }

    public static void drawAdMannorShowFail(BdpAppContext bdpAppContext, String str, int i, String str2) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_mannor_show_result");
        adEventFrom.kv("type", str);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("err_msg", str2);
        adEventFrom.flush();
    }

    public static void drawAdPlayStart(BdpAppContext bdpAppContext, String str, int i, String str2) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_play_start");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.kv("type", str2);
        adEventFrom.flush();
    }

    @Override // com.tt.miniapp.ad.service.AdEventService
    public void flowAdRequest(BdpAppContext bdpAppContext, String str, boolean z, String str2) {
        String str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_flow_ad_request");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        if (z) {
            str3 = "block";
        } else {
            str3 = LiveAudienceAvatarConfig.DEFAULT;
        }
        adEventFrom.kv("ad_type", str3);
        adEventFrom.kv("from", str2);
        adEventFrom.flush();
    }

    public static void appInterstitialAdOperateSuccess(BdpAppContext bdpAppContext, String str, String str2, long j) {
        String str3;
        String str4;
        String str5 = str;
        String str6 = str2;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_game_interstitial_ad_operate");
        if (str5 == null) {
            str3 = "";
        } else {
            str3 = str5;
        }
        adEventFrom.kv("ad_unit_id", str3);
        if (str6 == null) {
            str4 = "";
        } else {
            str4 = str6;
        }
        adEventFrom.kv("operation_type", str4);
        adEventFrom.kv("result_type", "success");
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str5 == null) {
            str5 = "";
        }
        if (str6 == null) {
            str6 = "";
        }
        pageTimeline.collectCompInfo(new TEInterstitialADOperatorFinish(curRouteId, str5, str6, "success", "", 0, ""), false);
    }

    public static void splashAdRenderFail(BdpAppContext bdpAppContext, long j, int i, String str) {
        String str2;
        String str3 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_splash_ad_render_result");
        adEventFrom.kv("duration", Long.valueOf(j));
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        adEventFrom.kv("err_msg", str2);
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str3 == null) {
            str3 = "";
        }
        pageTimeline.collectCompInfo(new TESplashADRenderResult(curRouteId, "fail", i, str3, j), false);
    }

    public static void splashAdRequestFail(BdpAppContext bdpAppContext, long j, int i, String str) {
        String str2;
        String str3 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_splash_ad_request_result");
        adEventFrom.kv("duration", Long.valueOf(j));
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        adEventFrom.kv("err_msg", str2);
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str3 == null) {
            str3 = "";
        }
        pageTimeline.collectCompInfo(new TESplashADRequestResult(curRouteId, "fail", i, str3, j), false);
    }

    public static void splashAdShowFail(BdpAppContext bdpAppContext, long j, int i, String str) {
        String str2;
        String str3 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_splash_ad_show_result");
        adEventFrom.kv("duration", Long.valueOf(j));
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        adEventFrom.kv("err_msg", str2);
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str3 == null) {
            str3 = "";
        }
        pageTimeline.collectCompInfo(new TESplashADShowResult(curRouteId, "fail", i, str3, j), false);
    }

    public static void appPatchAdRequestSuccessOrCancel(BdpAppContext bdpAppContext, String str, boolean z, String str2, boolean z2) {
        String strType;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_patch_ad_request_result");
        if (z) {
            strType = AdType.APP_VIDEO_PATCH_AD_PRE.getStrType();
        } else {
            strType = AdType.APP_VIDEO_PATCH_AD_POST.getStrType();
        }
        adEventFrom.kv("ad_type", strType);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.kv("result_type", str);
        adEventFrom.kv("is_preload", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.flush();
    }

    public static void drawAdPreloadEndSuccess(BdpAppContext bdpAppContext, Boolean bool, String str, int i, int i2) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_preload_end");
        adEventFrom.kv("type", str);
        adEventFrom.kv("result_type", "success");
        adEventFrom.kv("enable_preload", bool);
        adEventFrom.kv("has_request_cache", Integer.valueOf(i));
        adEventFrom.kv("has_preload_cache", Integer.valueOf(i2));
        adEventFrom.flush();
    }

    @Override // com.tt.miniapp.ad.service.AdEventService
    public void invalidAdUnitid(BdpAppContext bdpAppContext, String str, String str2, int i, String str3) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_invalid_ad_unitid");
        adEventFrom.kv("ad_type", str);
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.kv("err_code", Integer.valueOf(i));
        adEventFrom.kv("err_msg", str3);
        adEventFrom.flush();
    }

    public static void appInterstitialAdRequestFail(BdpAppContext bdpAppContext, String str, int i, String str2, long j) {
        String str3;
        String str4;
        String str5 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_game_interstitial_ad_request_result");
        if (str5 == null) {
            str3 = "";
        } else {
            str3 = str5;
        }
        adEventFrom.kv("ad_unit_id", str3);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        adEventFrom.kv("err_msg", str4);
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str5 == null) {
            str5 = "";
        }
        pageTimeline.collectCompInfo(new TEInterstitialADRequestResult(curRouteId, str5, "fail", i, str2, SystemClock.elapsedRealtime() - j), false);
    }

    public static void drawAdPlaySuccess(BdpAppContext bdpAppContext, String str, int i, String str2, long j) {
        String str3;
        String str4 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_play_result");
        if (str4 == null) {
            str3 = "";
        } else {
            str3 = str4;
        }
        adEventFrom.kv("ad_unit_id", str3);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.kv("type", str2);
        adEventFrom.kv("result_type", "success");
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str4 == null) {
            str4 = "";
        }
        pageTimeline.collectCompInfo(new TEDrawADPlayResult(curRouteId, str4, i, "success", 0, "", SystemClock.elapsedRealtime() - j, str2), false);
    }

    public static void drawAdRequestSuccess(BdpAppContext bdpAppContext, String str, String str2, int i, long j) {
        String str3;
        String str4 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_request_result");
        if (str4 == null) {
            str3 = "";
        } else {
            str3 = str4;
        }
        adEventFrom.kv("ad_unit_id", str3);
        adEventFrom.kv("type", str2);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.kv("result_type", "success");
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str4 == null) {
            str4 = "";
        }
        pageTimeline.collectCompInfo(new TEDrawADRequestResult(curRouteId, str4, i, "success", 0, "", SystemClock.elapsedRealtime() - j), false);
    }

    public static void drawAdPreloadEndFail(BdpAppContext bdpAppContext, String str, int i, String str2, int i2, int i3) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_preload_end");
        adEventFrom.kv("type", str);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("err_msg", str2);
        adEventFrom.kv("has_request_cache", Integer.valueOf(i2));
        adEventFrom.kv("has_preload_cache", Integer.valueOf(i3));
        adEventFrom.flush();
    }

    public static void videoOpenLiveResult(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, String str5) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_video_ad_openlive_result");
        adEventFrom.kv("result_type", str);
        adEventFrom.kv("msg", str2);
        adEventFrom.kv("mp_id", str3);
        adEventFrom.kv("live_ad", str4);
        adEventFrom.kv("data", str5);
        adEventFrom.flush();
    }

    public static void appAdCreateFail(BdpAppContext bdpAppContext, String str, String str2, int i, String str3, Boolean bool) {
        String str4;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_create_result");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (bool.booleanValue()) {
            str4 = "csj";
        } else {
            str4 = "main";
        }
        adEventFrom.kv("ad_category", str4);
        if (str3 == null) {
            str3 = "";
        }
        adEventFrom.kv("err_msg", str3);
        adEventFrom.flush();
    }

    public static void appAdRequestFail(BdpAppContext bdpAppContext, String str, String str2, int i, String str3, Boolean bool) {
        String str4;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_ad_request_result");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_type", str);
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("ad_unit_id", str2);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str3 == null) {
            str3 = "";
        }
        adEventFrom.kv("err_msg", str3);
        if (bool.booleanValue()) {
            str4 = "csj";
        } else {
            str4 = "main";
        }
        adEventFrom.kv("ad_category", str4);
        adEventFrom.flush();
    }

    public static void appPatchAdRequestFail(BdpAppContext bdpAppContext, boolean z, String str, boolean z2, int i, String str2) {
        String strType;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_app_patch_ad_request_result");
        if (z) {
            strType = AdType.APP_VIDEO_PATCH_AD_PRE.getStrType();
        } else {
            strType = AdType.APP_VIDEO_PATCH_AD_POST.getStrType();
        }
        adEventFrom.kv("ad_type", strType);
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str2 == null) {
            str2 = "";
        }
        adEventFrom.kv("err_msg", str2);
        adEventFrom.kv("is_preload", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.flush();
    }

    public static void drawAdShowEndSuccess(BdpAppContext bdpAppContext, String str, int i, String str2, int i2, int i3) {
        String str3;
        String str4 = str;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_show_end");
        adEventFrom.kv("component_id", Integer.valueOf(i));
        if (str4 == null) {
            str3 = "";
        } else {
            str3 = str4;
        }
        adEventFrom.kv("ad_unit_id", str3);
        adEventFrom.kv("type", str2);
        adEventFrom.kv("result_type", "success");
        adEventFrom.kv("has_request_cache", Integer.valueOf(i2));
        adEventFrom.kv("has_preload_cache", Integer.valueOf(i3));
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str4 == null) {
            str4 = "";
        }
        pageTimeline.collectCompInfo(new TEDrawADShowResult(curRouteId, str4, i, "success", 0, "", i2, i3, str2), false);
    }

    public static void videoAdRequest(boolean z, BdpAppContext bdpAppContext, String str, String str2, boolean z2, int i) {
        SchemaInfo schemeInfo;
        String str3;
        if (z) {
            str = str2;
        }
        if (str != null) {
            sRequestAdTimeMap.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        if (bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        } else {
            schemeInfo = null;
        }
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_video_ad_request");
        if (str == null) {
            str = "";
        }
        adEventFrom.kv("ad_unit_id", str);
        if (z) {
            str3 = "csj";
        } else {
            str3 = "main";
        }
        adEventFrom.kv("ad_category", str3);
        adEventFrom.kv("is_outer", SchemaUtil.getIsOuter(schemeInfo));
        adEventFrom.kv("multiton", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.kv("multiton_reward_times", Integer.valueOf(i));
        adEventFrom.flush();
    }

    public static void drawAdRequestFail(BdpAppContext bdpAppContext, String str, int i, int i2, String str2, long j) {
        String str3;
        String str4;
        String str5 = str;
        String str6 = str2;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_request_result");
        if (str5 == null) {
            str3 = "";
        } else {
            str3 = str5;
        }
        adEventFrom.kv("ad_unit_id", str3);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i2));
        if (str6 == null) {
            str4 = "";
        } else {
            str4 = str6;
        }
        adEventFrom.kv("err_msg", str4);
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str5 == null) {
            str5 = "";
        }
        if (str6 == null) {
            str6 = "";
        }
        pageTimeline.collectCompInfo(new TEDrawADRequestResult(curRouteId, str5, i, "fail", i2, str6, SystemClock.elapsedRealtime() - j), false);
    }

    public static void videoAdRequestSuccess(boolean z, BdpAppContext bdpAppContext, String str, String str2, boolean z2, int i) {
        SchemaInfo schemeInfo;
        String str3;
        String str4;
        long jElapsedRealtime;
        String str5 = str2;
        if (!z) {
            str5 = str;
        }
        Long lRemove = null;
        if (bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        } else {
            schemeInfo = null;
        }
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_video_ad_request_result");
        if (str5 == null) {
            str3 = "";
        } else {
            str3 = str5;
        }
        adEventFrom.kv("ad_unit_id", str3);
        adEventFrom.kv("result_type", "success");
        if (z) {
            str4 = "csj";
        } else {
            str4 = "main";
        }
        adEventFrom.kv("ad_category", str4);
        adEventFrom.kv("is_outer", SchemaUtil.getIsOuter(schemeInfo));
        adEventFrom.kv("multiton", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.kv("multiton_reward_times", Integer.valueOf(i));
        if (str5 != null) {
            lRemove = sRequestAdTimeMap.remove(str5);
        }
        if (lRemove != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - lRemove.longValue();
            if (jElapsedRealtime > 0) {
                adEventFrom.kv("duration", Long.valueOf(jElapsedRealtime));
            }
        } else {
            jElapsedRealtime = 0;
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str5 == null) {
            str5 = "";
        }
        pageTimeline.collectCompInfo(new TERewardVideoADRequestResult(curRouteId, str5, "success", 0, "", jElapsedRealtime), false);
    }

    public static void videoAdOperateSuccess(boolean z, BdpAppContext bdpAppContext, String str, String str2, String str3, boolean z2, int i) {
        videoAdOperateSuccess(z, bdpAppContext, str, str2, str3, z2, i, 0L);
    }

    public static void appInterstitialAdOperateFail(BdpAppContext bdpAppContext, String str, String str2, int i, String str3, String str4, long j) {
        String str5;
        String str6;
        String str7 = str;
        String str8 = str2;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_game_interstitial_ad_operate");
        if (str7 == null) {
            str5 = "";
        } else {
            str5 = str7;
        }
        adEventFrom.kv("ad_unit_id", str5);
        if (str8 == null) {
            str6 = "";
        } else {
            str6 = str8;
        }
        adEventFrom.kv("operation_type", str6);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        adEventFrom.kv("err_msg", str3);
        adEventFrom.kv("err_type", str4);
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str7 == null) {
            str7 = "";
        }
        if (str8 == null) {
            str8 = "";
        }
        pageTimeline.collectCompInfo(new TEInterstitialADOperatorFinish(curRouteId, str7, str8, "fail", str4, i, str3), false);
    }

    public static void drawAdPlayFail(BdpAppContext bdpAppContext, String str, int i, String str2, String str3, int i2, String str4) {
        String str5;
        String str6;
        String str7 = str;
        String str8 = str4;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_play_result");
        if (str7 == null) {
            str5 = "";
        } else {
            str5 = str7;
        }
        adEventFrom.kv("ad_unit_id", str5);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.kv("type", str2);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("url", str3);
        adEventFrom.kv("err_code", Integer.valueOf(i2));
        if (str8 == null) {
            str6 = "";
        } else {
            str6 = str8;
        }
        adEventFrom.kv("err_msg", str6);
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str7 == null) {
            str7 = "";
        }
        if (str8 == null) {
            str8 = "";
        }
        pageTimeline.collectCompInfo(new TEDrawADPlayResult(curRouteId, str7, i, "fail", i2, str8, 0L, str2), false);
    }

    @Override // com.tt.miniapp.ad.service.AdEventService
    public void flowAdRequestResult(BdpAppContext bdpAppContext, String str, boolean z, int i, String str2, long j, String str3) {
        String str4;
        Object obj;
        String str5;
        String str6 = str;
        String str7 = str2;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_flow_ad_request_result");
        if (str6 == null) {
            str4 = "";
        } else {
            str4 = str6;
        }
        adEventFrom.kv("ad_unit_id", str4);
        String str8 = "success";
        if (z) {
            obj = "success";
        } else {
            obj = "fail";
        }
        adEventFrom.kv("result_type", obj);
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (str7 == null) {
            str5 = "";
        } else {
            str5 = str7;
        }
        adEventFrom.kv("err_msg", str5);
        adEventFrom.kv("duration", Long.valueOf(j));
        adEventFrom.kv("from", str3);
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str6 == null) {
            str6 = "";
        }
        if (!z) {
            str8 = "fail";
        }
        if (str7 == null) {
            str7 = "";
        }
        pageTimeline.collectCompInfo(new TEFlowADRequestResult(curRouteId, str6, str8, i, str7, j), false);
    }

    public static void videoAdOperateSuccess(boolean z, BdpAppContext bdpAppContext, String str, String str2, String str3, boolean z2, int i, long j) {
        String str4;
        String str5;
        String str6;
        String str7 = str2;
        if (!z) {
            str7 = str;
        }
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_video_ad_operate");
        String str8 = "";
        if (str7 == null) {
            str4 = "";
        } else {
            str4 = str7;
        }
        adEventFrom.kv("ad_unit_id", str4);
        if (str3 == null) {
            str5 = "";
        } else {
            str5 = str3;
        }
        adEventFrom.kv("operation_type", str5);
        adEventFrom.kv("result_type", "success");
        if (z) {
            str6 = "csj";
        } else {
            str6 = "main";
        }
        adEventFrom.kv("ad_category", str6);
        adEventFrom.kv("multiton", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.kv("multiton_reward_times", Integer.valueOf(i));
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str7 == null) {
            str7 = "";
        }
        if (str3 != null) {
            str8 = str3;
        }
        pageTimeline.collectCompInfo(new TERewardVideoADOperatorFinish(curRouteId, str7, str8, "success", 0, ""), false);
    }

    public static void videoAdRequestFail(boolean z, BdpAppContext bdpAppContext, String str, String str2, int i, String str3, boolean z2, int i2) {
        String str4;
        String str5;
        String str6;
        Long lRemove;
        String str7 = str2;
        if (!z) {
            str7 = str;
        }
        SchemaInfo schemeInfo = null;
        if (bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_video_ad_request_result");
        if (str7 == null) {
            str4 = "";
        } else {
            str4 = str7;
        }
        adEventFrom.kv("ad_unit_id", str4);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        if (z) {
            str5 = "csj";
        } else {
            str5 = "main";
        }
        adEventFrom.kv("ad_category", str5);
        if (str3 == null) {
            str6 = "";
        } else {
            str6 = str3;
        }
        adEventFrom.kv("err_msg", str6);
        adEventFrom.kv("is_outer", SchemaUtil.getIsOuter(schemeInfo));
        adEventFrom.kv("multiton", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.kv("multiton_reward_times", Integer.valueOf(i2));
        if (str7 != null && (lRemove = sRequestAdTimeMap.remove(str7)) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - lRemove.longValue();
            if (jElapsedRealtime > 0) {
                adEventFrom.kv("duration", Long.valueOf(jElapsedRealtime));
            }
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str7 == null) {
            str7 = "";
        }
        pageTimeline.collectCompInfo(new TERewardVideoADRequestResult(curRouteId, str7, "fail", i, str3, 0L), false);
    }

    @Override // com.tt.miniapp.ad.service.AdEventService
    public void drawAdShowEndFail(BdpAppContext bdpAppContext, String str, int i, String str2, int i2, String str3, int i3, int i4) {
        String str4;
        String str5;
        String str6 = str;
        String str7 = str3;
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_draw_ad_show_end");
        if (str6 == null) {
            str4 = "";
        } else {
            str4 = str6;
        }
        adEventFrom.kv("ad_unit_id", str4);
        adEventFrom.kv("component_id", Integer.valueOf(i));
        adEventFrom.kv("type", str2);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i2));
        if (str7 == null) {
            str5 = "";
        } else {
            str5 = str7;
        }
        adEventFrom.kv("err_msg", str5);
        adEventFrom.kv("has_request_cache", Integer.valueOf(i3));
        adEventFrom.kv("has_preload_cache", Integer.valueOf(i4));
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str6 == null) {
            str6 = "";
        }
        if (str7 == null) {
            str7 = "";
        }
        pageTimeline.collectCompInfo(new TEDrawADShowResult(curRouteId, str6, i, "fail", i2, str7, i3, i4, str2), false);
    }

    public static void mpPangleBannerRequestTimeLine(BdpAppContext bdpAppContext, String str, long j, long j2, long j3, long j4, long j5, long j6, boolean z) {
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_pangle_banner_request_time_line");
        adEventFrom.kv("ad_type", str);
        adEventFrom.kv("init_cost_time", Long.valueOf(j));
        adEventFrom.kv("rit_id_request_cost_time", Long.valueOf(j2));
        adEventFrom.kv("request_ad_cost_time", Long.valueOf(j3));
        adEventFrom.kv("show_ad_cost_time", Long.valueOf(j4));
        adEventFrom.kv("render_ad_cost_time", Long.valueOf(j5));
        adEventFrom.kv("total_time", Long.valueOf(j6));
        adEventFrom.kv("hit_ritid_cache", Boolean.valueOf(z));
        adEventFrom.flush();
    }

    public static void videoAdOperateFail(boolean z, BdpAppContext bdpAppContext, String str, String str2, String str3, int i, String str4, String str5, boolean z2, int i2) {
        videoAdOperateFail(z, bdpAppContext, str, str2, str3, i, str4, str5, z2, i2, 0L);
    }

    public static void videoAdOperateFail(boolean z, BdpAppContext bdpAppContext, String str, String str2, String str3, int i, String str4, String str5, boolean z2, int i2, long j) {
        String str6;
        String str7;
        String str8;
        String str9 = str2;
        String str10 = str3;
        if (!z) {
            str9 = str;
        }
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_video_ad_operate");
        if (str9 == null) {
            str6 = "";
        } else {
            str6 = str9;
        }
        adEventFrom.kv("ad_unit_id", str6);
        if (str10 == null) {
            str7 = "";
        } else {
            str7 = str10;
        }
        adEventFrom.kv("operation_type", str7);
        if (z) {
            str8 = "csj";
        } else {
            str8 = "main";
        }
        adEventFrom.kv("ad_category", str8);
        adEventFrom.kv("result_type", "fail");
        adEventFrom.kv("err_code", Integer.valueOf(i));
        adEventFrom.kv("err_msg", str4);
        adEventFrom.kv("err_type", str5);
        adEventFrom.kv("multiton", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.kv("multiton_reward_times", Integer.valueOf(i2));
        if (j > 0) {
            adEventFrom.kv("duration", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str9 == null) {
            str9 = "";
        }
        if (str10 == null) {
            str10 = "";
        }
        pageTimeline.collectCompInfo(new TERewardVideoADOperatorFinish(curRouteId, str9, str10, "fail", i, str4), false);
    }

    public static void videoAdExit(boolean z, BdpAppContext bdpAppContext, String str, String str2, int i, int i2, int i3, int i4, int i5, boolean z2, int i6, int i7, boolean z3) {
        String str3;
        String str4;
        int i8;
        if (z) {
            str = str2;
        }
        AdEvent adEventFrom = AdEvent.from(bdpAppContext);
        adEventFrom.event("mp_video_ad_exit");
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        adEventFrom.kv("ad_unit_id", str3);
        adEventFrom.kv("play_time", Integer.valueOf(i));
        adEventFrom.kv("effect_time", Integer.valueOf(i2));
        adEventFrom.kv("duration", Integer.valueOf(i3));
        if (z) {
            str4 = "csj";
        } else {
            str4 = "main";
        }
        adEventFrom.kv("ad_category", str4);
        adEventFrom.kv("bonus_ad_play_cnt", Integer.valueOf(i4));
        adEventFrom.kv("bonus_ad_play_finish_cnt", Integer.valueOf(i5));
        int i9 = 1;
        if (!z2 && i5 > 0) {
            i8 = 1;
        } else {
            i8 = 0;
        }
        adEventFrom.kv("is_end", Integer.valueOf(i8));
        adEventFrom.kv("multiton", Integer.valueOf(z2 ? 1 : 0));
        adEventFrom.kv("multiton_reward_times", Integer.valueOf(i6));
        adEventFrom.kv("multiton_has_reward_times", Integer.valueOf(i7));
        adEventFrom.kv("is_multition_video", Boolean.valueOf(z3));
        adEventFrom.flush();
        PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
        if (str == null) {
            str = "";
        }
        if (z2 || i5 <= 0) {
            i9 = 0;
        }
        pageTimeline.collectCompInfo(new TERewardVideoADClose(curRouteId, str, i9, i), false);
    }
}
