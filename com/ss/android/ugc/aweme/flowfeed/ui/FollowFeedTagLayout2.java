package com.ss.android.ugc.aweme.flowfeed.ui;

import X.AnonymousClass1662;
import X.C0XNL;
import X.C1080240e6l;
import X.C1093580eSH;
import X.C1338790kpm;
import X.C16EO;
import X.C16L2;
import X.C16L3;
import X.C1972707hK;
import X.C1B0H;
import X.C1IUN;
import X.C2249061Cth;
import X.C877210YMq;
import X.ViewOnTouchListenerC2204408db;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.movie.view.FeedMvTagView;
import com.ss.android.ugc.aweme.opensdk.IOpenSDKUtilsService;
import com.ss.android.ugc.aweme.opensdk.OpenSDKUtilsServiceImpl;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiGrouponIndirectPoiInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class FollowFeedTagLayout2 extends C16L2 implements View.OnClickListener {
    public RemoteImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public C1338790kpm f10212m;
    public C1080240e6l n;
    public C16L3 o;
    public FeedMvTagView p;
    public Map<String, String> q;
    public View.OnClickListener r;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d2181;
    }

    public void setShowPoiAnchorNative(boolean z) {
    }

    public C16L3 getPoiAnchorListener() {
        return this.o;
    }

    private String getAdChannel() {
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(this.d);
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                return "natural";
            }
            return "effective_ad";
        }
        return "dou_plus";
    }

    public final void LJFF() {
        if (getVisibility() == 0) {
            this.l.setVisibility(8);
            if (this.b.getVisibility() == 8) {
                setVisibility(8);
            }
        }
    }

    public PoiStruct getPoiStruct() {
        Aweme aweme = this.d;
        if (aweme == null) {
            return null;
        }
        if (aweme.getPoiStruct() != null && this.d.getPoiStruct().poiJsonStruct != null) {
            PoiGrouponIndirectPoiInfo poiGrouponIndirectPoiInfoLJJJJZI = PoiServiceImpl.LLJJJJLIIL().LJJJJZI(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-FollowFeedTagLayout_two_getPoiStruct_grouponpoi_getLantilongi_from_cache")), this.d.getPoiStruct());
            if (poiGrouponIndirectPoiInfoLJJJJZI != null) {
                return poiGrouponIndirectPoiInfoLJJJJZI.getPoiStruct();
            }
        }
        return this.d.getPoiStruct();
    }

    public final void LJI() {
        MicroAppInfo microAppInfo;
        String strOptString;
        String enterSearchFrom;
        String searchFrom;
        String str;
        String strOptString2;
        SearchResultParam searchResultParamLJIL;
        Aweme aweme = this.d;
        if (aweme != null && (microAppInfo = aweme.getMicroAppInfo()) != null) {
            MiniAppServiceProxy.inst().getService().preloadMiniApp(microAppInfo.getAppId(), microAppInfo.getType());
            String strLIZIZ = C16EO.LIZIZ(this.d);
            LogPbBean logPbBean = new LogPbBean();
            JSONObject jSONObject = this.g;
            if (jSONObject == null) {
                strOptString = "";
            } else {
                strOptString = jSONObject.optString("request_id");
            }
            logPbBean.setImprId(strOptString);
            C1IUN c1iun = C1IUN.LIZJ;
            String strE = c1iun.E();
            SearchEnterParam searchEnterParamLLIIIILZ = c1iun.LLIIIILZ();
            if (searchEnterParamLLIIIILZ == null) {
                enterSearchFrom = "";
            } else {
                enterSearchFrom = searchEnterParamLLIIIILZ.getEnterSearchFrom();
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (searchResultParamLJIL = iSearchBusinessServiceLIZIZ.LJIL(this.f)) == null) {
                searchFrom = "";
            } else {
                searchFrom = searchResultParamLJIL.getSearchFrom();
            }
            Map<String, String> map = this.q;
            if (map == null) {
                str = "";
            } else {
                str = map.get("rank");
            }
            String searchId = c1iun.getSearchId("general_search");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            JSONObject jSONObject2 = this.g;
            if (jSONObject2 == null) {
                strOptString2 = "";
            } else {
                strOptString2 = jSONObject2.optString("request_id");
            }
            eventMapBuilderNewBuilder.appendParam("request_id", strOptString2);
            eventMapBuilderNewBuilder.appendParam("group_id", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("content_type", C16EO.LJIIIIZZ(this.d));
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.DYNAMIC_ANCHOR);
            eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
            eventMapBuilderNewBuilder.appendParam("launch_from", this.e);
            eventMapBuilderNewBuilder.appendParam("position", "bottom_video_tag");
            eventMapBuilderNewBuilder.appendParam("location", "bottom_video_tag");
            eventMapBuilderNewBuilder.appendParam("mp_id", microAppInfo.getAppId());
            eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.e);
            eventMapBuilderNewBuilder.appendParam("enter_position", "bottom_video_tag");
            eventMapBuilderNewBuilder.appendParam("author_id", this.d.authorUserId);
            eventMapBuilderNewBuilder.appendParam("is_ad_channel", getAdChannel());
            eventMapBuilderNewBuilder.appendParam("search_enter_from", enterSearchFrom);
            eventMapBuilderNewBuilder.appendParam("search_type", this.e);
            eventMapBuilderNewBuilder.appendParam("search_enter_method", searchFrom);
            eventMapBuilderNewBuilder.appendParam("last_feed_group_id", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("search_keyword", strE);
            eventMapBuilderNewBuilder.appendParam("search_id", searchId);
            eventMapBuilderNewBuilder.appendParam("search_result_id", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("is_aladdin", "0");
            eventMapBuilderNewBuilder.appendParam("token_type", "");
            eventMapBuilderNewBuilder.appendParam("rank", str);
            eventMapBuilderNewBuilder.appendParam("aladdin_rank", "");
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
            MicroAppInfo microAppInfo2 = this.d.getMicroAppInfo();
            if (microAppInfo2 != null && microAppInfo2.getType() == 2) {
                eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_game");
            }
            LIZLLL(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "mobMicroAppShow", "()V", "0");
        }
    }

    public void setMobEventParams(Map<String, String> map) {
        this.q = map;
    }

    public void setPoiAnchorListener(C16L3 c16l3) {
        this.o = c16l3;
    }

    public final void LIZLLL(EventMapBuilder eventMapBuilder) {
        if ("general_search".equals(this.e)) {
            eventMapBuilder.appendParam("search_id", C1IUN.LIZJ.getSearchId("general_search"));
            eventMapBuilder.appendParam("search_result_id", this.d.getAid());
        }
    }

    @Override // X.C16L2, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ui.fol11", "com_ss_android_ugc_aweme_flowfeed_ui_FollowFeedTagLayout2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        IOpenSDKUtilsService iOpenSDKUtilsServiceLIZIZ;
        String id;
        String shareId;
        String enterSearchFrom;
        String searchFrom;
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        SearchResultParam searchResultParamLJIL;
        Aweme aweme;
        Challenge challenge;
        String aid;
        String strOptString4;
        String authorUid;
        String aid2;
        ViewEventTracker.onViewClick(view);
        int id2 = view.getId();
        String str2 = UGCMonitor.TYPE_VIDEO;
        String str3 = "0";
        String strOptString5 = "";
        if (id2 == R.id.c_2_res_0x7f0a19b0) {
            if (!NoDoubleClickUtils.isDoubleClick(view) && (aweme = this.d) != null && aweme.getChallengeList() != null && (challenge = this.d.getChallengeList().get(0)) != null) {
                String string = UUID.randomUUID().toString();
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                Activity activity = this.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://challenge/detail/");
                sb.append(challenge.getCid());
                C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                Aweme aweme2 = this.d;
                if (aweme2 == null) {
                    aid = "";
                } else {
                    aid = aweme2.getAid();
                }
                c1b0h.LIZIZ("aweme_id", aid);
                c1b0h.LIZ(challenge.getSubType(), "com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE");
                if (CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge)) {
                    str3 = ProfileManager.VERSION;
                }
                c1b0h.LIZIZ("is_commerce", str3);
                c1b0h.LIZIZ("process_id", string);
                c2249061Cth.LJI(activity, c1b0h.LIZJ());
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                JSONObject jSONObject = this.g;
                if (jSONObject == null) {
                    strOptString4 = "";
                } else {
                    strOptString4 = jSONObject.optString("request_id");
                }
                eventJsonBuilder.addValuePair("request_id", strOptString4);
                Aweme aweme3 = this.d;
                if (aweme3 == null) {
                    str2 = "";
                } else if (aweme3.isImage()) {
                    str2 = UGCMonitor.TYPE_PHOTO;
                }
                eventJsonBuilder.addValuePair("content_type", str2);
                Aweme aweme4 = this.d;
                if (aweme4 == null) {
                    authorUid = "";
                } else {
                    authorUid = aweme4.getAuthorUid();
                }
                eventJsonBuilder.addValuePair("author_id", authorUid);
                JSONObject jSONObjectLIZIZ = C1093580eSH.LIZIZ.LJFF().LIZIZ(this.d, this.j, eventJsonBuilder.build());
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("challenge_click");
                mobClickObtain.setLabelName(this.e);
                Aweme aweme5 = this.d;
                if (aweme5 == null) {
                    aid2 = "";
                } else {
                    aid2 = aweme5.getAid();
                }
                mobClickObtain.setValue(aid2);
                mobClickObtain.setExtValueString(challenge.getCid());
                mobClickObtain.setJsonObject(jSONObjectLIZIZ);
                MobClickHelper.onEvent(mobClickObtain);
                JSONObject jSONObject2 = this.g;
                if (jSONObject2 != null) {
                    strOptString5 = jSONObject2.optString("request_id");
                }
                if (StringUtils.isEmpty(strOptString5)) {
                    strOptString5 = RequestIdService.LJ().LIZIZ(this.h, this.d);
                }
                EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
                enterTagDetailEvent.LIZJ = this.e;
                enterTagDetailEvent.LJJJJLL(this.d);
                enterTagDetailEvent.LJJLIIIJILLIZJL = this.j;
                enterTagDetailEvent.LJJL = challenge.getCid();
                enterTagDetailEvent.LJJJJIZL("click_in_video_name");
                enterTagDetailEvent.LJJJJZ(strOptString5);
                enterTagDetailEvent.post();
                if (this.d.isAd()) {
                    FeedRawAdLogServiceImpl.LJLLI().LJJJLL(view.getContext(), this.d);
                    return;
                }
                return;
            }
            return;
        }
        if (id2 != R.id.pzs || NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (this.d.getMicroAppInfo() != null) {
            String strLIZIZ = C16EO.LIZIZ(this.d);
            C1IUN c1iun = C1IUN.LIZJ;
            String strE = c1iun.E();
            SearchEnterParam searchEnterParamLLIIIILZ = c1iun.LLIIIILZ();
            if (searchEnterParamLLIIIILZ == null) {
                enterSearchFrom = "";
            } else {
                enterSearchFrom = searchEnterParamLLIIIILZ.getEnterSearchFrom();
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (searchResultParamLJIL = iSearchBusinessServiceLIZIZ.LJIL(this.f)) == null) {
                searchFrom = "";
            } else {
                searchFrom = searchResultParamLJIL.getSearchFrom();
            }
            Map<String, String> map = this.q;
            if (map == null) {
                str = "";
            } else {
                str = map.get("rank");
            }
            String searchId = c1iun.getSearchId("general_search");
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            JSONObject jSONObject3 = this.g;
            if (jSONObject3 == null) {
                strOptString = "";
            } else {
                strOptString = jSONObject3.optString("request_id");
            }
            eventMapBuilder.appendParam("request_id", strOptString);
            eventMapBuilder.appendParam("group_id", strLIZIZ);
            eventMapBuilder.appendParam("content_type", C16EO.LJIIIIZZ(this.d));
            String str4 = MicroConstants.Scene.DYNAMIC_ANCHOR;
            eventMapBuilder.appendParam(Scene.SCENE_SERVICE, str4);
            eventMapBuilder.appendParam("enter_from", this.e);
            eventMapBuilder.appendParam("launch_from", this.e);
            eventMapBuilder.appendParam("position", "bottom_video_tag");
            eventMapBuilder.appendParam("location", "bottom_video_tag");
            eventMapBuilder.appendParam("search_enter_from", enterSearchFrom);
            eventMapBuilder.appendParam("search_type", this.e);
            eventMapBuilder.appendParam("search_enter_method", searchFrom);
            eventMapBuilder.appendParam("last_feed_group_id", strLIZIZ);
            eventMapBuilder.appendParam("search_keyword", strE);
            eventMapBuilder.appendParam("search_id", searchId);
            eventMapBuilder.appendParam("search_result_id", strLIZIZ);
            eventMapBuilder.appendParam("is_aladdin", "0");
            eventMapBuilder.appendParam("token_type", "");
            eventMapBuilder.appendParam("rank", str);
            eventMapBuilder.appendParam("aladdin_rank", "");
            eventMapBuilder.appendParam("mp_id", this.d.getMicroAppInfo().getAppId());
            eventMapBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
            eventMapBuilder.appendParam("enter_from_merge", this.e);
            eventMapBuilder.appendParam("enter_position", "bottom_video_tag");
            eventMapBuilder.appendParam("author_id", this.d.authorUserId);
            eventMapBuilder.appendParam("is_ad_channel", getAdChannel());
            JSONObject jSONObject4 = this.g;
            if (jSONObject4 == null) {
                strOptString2 = "";
            } else {
                strOptString2 = jSONObject4.optString("request_id");
            }
            eventMapBuilder.appendParam("impr_id", strOptString2);
            MicroAppInfo microAppInfo = this.d.getMicroAppInfo();
            if (microAppInfo != null && microAppInfo.getType() == 2) {
                eventMapBuilder.appendParam("_param_for_special", "micro_game");
            }
            LIZLLL(eventMapBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "jumpToMiniApp", "()V", "0");
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.enterFrom(this.e);
            builder.groupId(strLIZIZ);
            builder.position("bottom_video_tag");
            builder.scene(str4);
            ExtraParams extraParamsBuild = builder.build();
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            String schema = this.d.getMicroAppInfo().getSchema();
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("author_id", this.d.authorUserId);
                jSONObject5.put("group_id", strLIZIZ);
                jSONObject5.put("entrance_form", UGCMonitor.TYPE_VIDEO);
                jSONObject5.put("enter_from_merge", this.e);
                jSONObject5.put("enter_position", "bottom_video_tag");
                jSONObject5.put("is_ad_channel", getAdChannel());
                JSONObject jSONObject6 = this.g;
                if (jSONObject6 == null) {
                    strOptString3 = "";
                } else {
                    strOptString3 = jSONObject6.optString("request_id");
                }
                jSONObject5.put("impr_id", strOptString3);
                jSONObject5.put("search_enter_from", enterSearchFrom);
                jSONObject5.put("search_type", this.e);
                jSONObject5.put("search_enter_method", searchFrom);
                jSONObject5.put("last_feed_group_id", strLIZIZ);
                jSONObject5.put("search_keyword", strE);
                jSONObject5.put("search_id", searchId);
                jSONObject5.put("search_result_id", strLIZIZ);
                jSONObject5.put("is_aladdin", "0;");
                jSONObject5.put("token_type", "");
                jSONObject5.put("rank", str);
                jSONObject5.put("aladdin_rank", "");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ui.fol11", "jutmiapp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.d.getMicroAppInfo().setSchema(BdpApiUtils.schemaAppendEntranceParams(schema, jSONObject5));
            service.openMiniApp(this.f, this.d.getMicroAppInfo(), extraParamsBuild);
            if (TextUtils.equals(this.e, "general_search")) {
                FeedRawAdLogServiceImpl.LJLLI().LIZIZ(getContext(), this.d, "result_ad");
            }
        } else if (this.i) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenSDKUtilsService.class, false);
            if (serviceFromMap != null) {
                iOpenSDKUtilsServiceLIZIZ = (IOpenSDKUtilsService) serviceFromMap;
            } else {
                iOpenSDKUtilsServiceLIZIZ = OpenSDKUtilsServiceImpl.LIZIZ();
            }
            iOpenSDKUtilsServiceLIZIZ.LIZ(this.c, this.d, this.e);
            JSONObject jSONObject7 = this.g;
            if (jSONObject7 != null) {
                strOptString5 = jSONObject7.optString("request_id");
            }
            LogPbBean logPbBean = new LogPbBean();
            logPbBean.setImprId(strOptString5);
            Aweme aweme6 = this.d;
            String styleId = null;
            if (aweme6 != null && aweme6.getAnchorInfo() != null && this.d.getAnchorInfo().getType() != null && this.d.getAnchorInfo().getType().intValue() == 15) {
                id = this.d.getAnchorInfo().getId();
                try {
                    OpenPlatformAnchorExtra openPlatformAnchorExtra = (OpenPlatformAnchorExtra) new Gson().fromJson(this.d.getAnchorInfo().getExtra(), OpenPlatformAnchorExtra.class);
                    if (openPlatformAnchorExtra != null && openPlatformAnchorExtra.getShareInfo() != null) {
                        styleId = openPlatformAnchorExtra.getShareInfo().getStyleId();
                        shareId = openPlatformAnchorExtra.getShareInfo().getShareId();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.flo4.ui.fol11", "moppla1anccl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("logpb", C1972707hK.LIZ.LIZ(logPbBean));
                eventMapBuilderNewBuilder.appendParam("author_id", this.d.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("group_id", this.d.getAid());
                eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
                eventMapBuilderNewBuilder.appendParam("anchor_type", "third_party");
                eventMapBuilderNewBuilder.appendParam("client_key", id);
                eventMapBuilderNewBuilder.appendParam("style_id", styleId);
                eventMapBuilderNewBuilder.appendParam("share_id", shareId);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "mobOpenPlatformAnchorClick", "()V", "0");
            } else {
                id = null;
            }
            shareId = null;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("logpb", C1972707hK.LIZ.LIZ(logPbBean));
            eventMapBuilderNewBuilder2.appendParam("author_id", this.d.getAuthorUid());
            eventMapBuilderNewBuilder2.appendParam("group_id", this.d.getAid());
            eventMapBuilderNewBuilder2.appendParam("enter_from", this.e);
            eventMapBuilderNewBuilder2.appendParam("anchor_type", "third_party");
            eventMapBuilderNewBuilder2.appendParam("client_key", id);
            eventMapBuilderNewBuilder2.appendParam("style_id", styleId);
            eventMapBuilderNewBuilder2.appendParam("share_id", shareId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2", "mobOpenPlatformAnchorClick", "()V", "0");
        } else {
            LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-FollowFeedTagLayout_two_jumpto_poidetail_getLantilongi_from_cache"));
            Context context = this.c;
            Aweme aweme7 = this.d;
            String str5 = this.e;
            String str6 = this.j;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aweme7, "aweme");
            AnonymousClass1662.LIZIZ().LJII(context, aweme7, str5, str6, this, locationFromCache);
            C16L3 c16l3 = this.o;
            if (c16l3 != null) {
                c16l3.LIZ(this.d);
            }
        }
        View.OnClickListener onClickListener = this.r;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public FollowFeedTagLayout2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void LIZJ(SpannableStringBuilder spannableStringBuilder, String str) throws Resources.NotFoundException {
        if (getContext() == null) {
            return;
        }
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f081f5e);
        drawable.setBounds(0, 0, (int) UIUtils.dip2Px(getContext(), 1.0f), (int) UIUtils.dip2Px(getContext(), 10.0f));
        CenterVerticalWithMarginImageSpan centerVerticalWithMarginImageSpan = new CenterVerticalWithMarginImageSpan(drawable, 6, 6);
        spannableStringBuilder.append(" ");
        spannableStringBuilder.setSpan(centerVerticalWithMarginImageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
        spannableStringBuilder.append((CharSequence) str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9) {
        /*
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r8.getStatus()
            r7 = 1
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r8.getStatus()
            boolean r0 = r0.isWithGoods()
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.commerce.model.SimplePromotion r0 = r8.getPromotion()
            if (r0 == 0) goto L8c
        L17:
            r6 = 0
            boolean r0 = X.C1338790kpm.LIZ(r8)
            if (r0 == 0) goto L93
            r5 = 1
        L1f:
            java.lang.String r0 = "general_search"
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L8a
            boolean r0 = r8.isPureText()
            if (r0 != 0) goto L8a
            r4 = 0
        L2e:
            com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo r0 = r8.getMicroAppInfo()
            if (r0 == 0) goto L88
            r3 = 1
        L35:
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r8.getPoiStruct()
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r8.getPoiStruct()
            com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r0.poiJsonStruct
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            com.ss.android.ugc.aweme.location.SimpleLocationHelper r1 = r0.getINSTANCE()
            java.lang.String r0 = "bpea-FollowFeedTagLayout_two_bindView_grouponpoi_getLantilongi_from_cache"
            com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.bpea.cert.token.TokenCert.with(r0)
            com.ss.android.ugc.aweme.location.LocationResult r2 = r1.getLocationFromCache(r0)
            com.ss.android.ugc.aweme.poi.service.IPoiService r1 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r8.getPoiStruct()
            com.ss.android.ugc.aweme.poi.model.PoiGrouponIndirectPoiInfo r0 = r1.LJJJJZI(r2, r0)
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r0.getPoiStruct()
        L65:
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.poiId
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 != 0) goto L81
            if (r4 == 0) goto L81
            r1 = 1
        L72:
            boolean r0 = X.C16L2.LIZIZ(r8)
            if (r0 != 0) goto L95
            if (r1 != 0) goto L95
            if (r5 != 0) goto L95
            if (r3 != 0) goto L95
            if (r6 != 0) goto L95
            return r7
        L81:
            r1 = 0
            goto L72
        L83:
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r8.getPoiStruct()
            goto L65
        L88:
            r3 = 0
            goto L35
        L8a:
            r4 = 1
            goto L2e
        L8c:
            boolean r0 = X.C541880L6x.LIZ(r8)
            if (r0 == 0) goto L17
            r6 = 1
        L93:
            r5 = 0
            goto L1f
        L95:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2.LJII(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    public FollowFeedTagLayout2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = context;
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        setOrientation(0);
        UIUtils.dip2Px(getContext(), 5.0f);
        UIUtils.dip2Px(getContext(), 0.0f);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzr);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_2_res_0x7f0a19b0);
        this.k = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzt);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzs);
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.l, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this);
        this.l.setVisibility(0);
        this.f10212m = new C1338790kpm(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y5w));
        this.p = (FeedMvTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zy6);
        this.n = new C1080240e6l(this.p, this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final com.ss.android.ugc.aweme.feed.model.Aweme r24, android.app.Activity r25, java.lang.String r26, org.json.JSONObject r27) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, android.app.Activity, java.lang.String, org.json.JSONObject):void");
    }
}
