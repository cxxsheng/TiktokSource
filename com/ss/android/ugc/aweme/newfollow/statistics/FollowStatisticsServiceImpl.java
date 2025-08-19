package com.ss.android.ugc.aweme.newfollow.statistics;

import X.AnonymousClass1980;
import X.C0YR2;
import X.C1074260dx7;
import X.C1093580eSH;
import X.C10W6;
import X.C16EO;
import X.C1891780zDh;
import X.C1972707hK;
import X.C2025607pr;
import X.C2025707ps;
import X.C20862116dc;
import X.InterfaceC1067380dm1;
import Y.AObjectS749S0100000_39;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.metrics.EnterMusicDetailEvent;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class FollowStatisticsServiceImpl implements IFollowStatisticsService {
    public static volatile FollowStatisticsServiceImpl LIZ;

    public static FollowStatisticsServiceImpl LJJIFFI() {
        if (LIZ == null) {
            synchronized (FollowStatisticsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FollowStatisticsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IFollowStatisticsService LJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowStatisticsService.class, false);
        if (serviceFromMap != null) {
            return (IFollowStatisticsService) serviceFromMap;
        }
        return LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIIJJI(Aweme aweme) {
        if (aweme != null) {
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("click");
            mobClickObtain.setLabelName("video_play");
            mobClickObtain.setValue(aweme.getAid());
            MobClickHelper.onEvent(mobClickObtain);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJI(Aweme aweme) {
        User author;
        HashMap map = new HashMap();
        map.put("enter_from", "poi_page");
        map.put("request_id", C16EO.LJJIJ(aweme));
        map.put("position", "poi_page");
        map.put("host_value", C16EO.LIZJ(aweme));
        String strRelease = "";
        if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(author.roomId);
            sb.append("");
            strRelease = StringBuilderCache.release(sb);
        }
        map.put("room_value", strRelease);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("live_notice", map, "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendLiveDisplayEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIJI(C20862116dc c20862116dc) {
        String str;
        String str2;
        Aweme aweme = c20862116dc.LIZ;
        if (aweme != null) {
            String str3 = c20862116dc.LIZLLL;
            String str4 = c20862116dc.LIZJ;
            String str5 = c20862116dc.LJ;
            String str6 = c20862116dc.LIZIZ;
            int i = c20862116dc.LJFF;
            Map<String, String> map = c20862116dc.LJII;
            Comment comment = c20862116dc.LJI;
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("group_id", aweme.getAid());
            eventJsonBuilderNewBuilder.addValuePair("compilation_id", C16EO.LJIJI(aweme));
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str3);
            c1093580eSH.LJFF().LIZLLL(eventJsonBuilderNewBuilder, aweme, str5);
            if (TextUtils.equals(str3, "rec_follow")) {
                eventJsonBuilderNewBuilder.addValuePair("content_source", "content_card");
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName(str4);
            mobClickObtain.setLabelName(str3);
            mobClickObtain.setValue(str6);
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("to_user_id", str6);
            eventMapBuilderNewBuilder.appendParam("relation_tag", i);
            eventMapBuilderNewBuilder.appendParam("compilation_id", C16EO.LJIJI(aweme));
            if (TextUtils.equals(str4, "head")) {
                str = "click_head";
            } else {
                str = "click_name";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
            eventMapBuilderNewBuilder.appendParam(c1093580eSH.LJFF().LJIIJ(aweme, str3));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(aweme, str5));
            eventMapBuilderNewBuilder.appendParam(map);
            eventMapBuilderNewBuilder.appendStagingFlag();
            if (comment != null) {
                eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
            }
            if (TextUtils.equals(str3, "rec_follow")) {
                eventMapBuilderNewBuilder.appendParam("content_source", "content_card");
            }
            if (C16EO.LJJIL(str3)) {
                if (C10W6.LJIIL(aweme)) {
                    str2 = "follow";
                } else {
                    str2 = "unfollow";
                }
                eventMapBuilderNewBuilder.appendParam("relation_type", str2);
                eventMapBuilderNewBuilder.appendParam("video_type", C16EO.LJIIL(aweme));
                eventMapBuilderNewBuilder.appendParam("rec_uid", C16EO.LJIIJJI(aweme));
            }
            if (C16EO.LJJJJ(str3)) {
                Map<String, String> mapLJ = C0YR2.LJ(aweme, "enter_personal_detail", str3, null);
                eventMapBuilderNewBuilder.appendParam("search_params", GsonUtil.toJson(mapLJ));
                HashMap map2 = (HashMap) mapLJ;
                if (map2.containsKey("video_tag")) {
                    eventMapBuilderNewBuilder.appendParam("video_tag", (String) map2.get("video_tag"));
                }
            }
            if (C16EO.LJJJJIZL(str3)) {
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendFeedCellEnterDetailEventForComment", "(Lcom/ss/android/ugc/aweme/follow/EnterPersonalDetailMobParams;)V", ProfileManager.VERSION);
            } else {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendFeedCellEnterDetailEventForComment", "(Lcom/ss/android/ugc/aweme/follow/EnterPersonalDetailMobParams;)V", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJII(Aweme aweme, String str) {
        C1074260dx7.LIZIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIIZILJ(String str, Aweme aweme) {
        C1074260dx7.LJ(aweme, str, null);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIJ(Aweme aweme, String str) {
        if (aweme != null && aweme.getPromotion() != null && TextUtils.equals(str, "general_search")) {
            AnonymousClass1980.LJJIFFI(C1891780zDh.LIZ(), aweme, "result_ad");
            Context contextLIZ = C1891780zDh.LIZ();
            if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
                AnonymousClass1980.LIZ.getClass();
                AnonymousClass1980.LJJLJ(contextLIZ, "result_ad", "shopping_click", aweme, AnonymousClass1980.LJIILJJIL(contextLIZ, aweme, AnonymousClass1980.LIZ(aweme), false));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIIIZ(Aweme aweme, String str) {
        if (aweme != null && !"poi_page".equalsIgnoreCase(str)) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
            eventJsonBuilderNewBuilder.addValuePair("enter_method", "click");
            eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(C1074260dx7.LJFF(aweme)));
            if (TextUtils.equals("general_search", str) || TextUtils.equals("search_result", str)) {
                eventJsonBuilderNewBuilder.addValuePair("video_tag", ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLLLLLZZ(aweme));
                eventJsonBuilderNewBuilder.addValuePair("rank", C16EO.LJIL(9, aweme));
                eventJsonBuilderNewBuilder.addValuePair("is_fullscreen", "0");
            }
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIILLIIL(Aweme aweme, String str) {
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("click");
        mobClickObtain.setLabelName("video_pause");
        mobClickObtain.setValue(aweme.getAid());
        MobClickHelper.onEvent(mobClickObtain);
        if (TextUtils.equals(str, "general_search")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("enter_fullscreen", 0);
            if (FreeFlowStrategy.LIZJ().LIZ()) {
                eventMapBuilderNewBuilder.appendParam("is_auto_play", 1);
            }
            eventMapBuilderNewBuilder.appendParam("video_tag", ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLLLLLZZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_pause", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendPauseVideoEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LIZIZ(Aweme aweme, String str) {
        if (aweme != null) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            eventJsonBuilderNewBuilder.addValuePair("enter_fullscreen", "0");
            eventJsonBuilderNewBuilder.addValuePair("content_type", C16EO.LJIIIIZZ(aweme));
            eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(C1074260dx7.LJFF(aweme)));
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("show");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            HashMap map = new HashMap();
            map.put("enter_from", str);
            map.put("previous_page", str);
            map.put("group_id", C16EO.LIZIZ(aweme));
            map.put("author_id", C16EO.LIZJ(aweme));
            map.put("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
            map.put("content_type", C16EO.LJIIIIZZ(aweme));
            map.put("enter_fullscreen", "0");
            if (aweme.isForwardAweme()) {
                map.put("is_reposted", ProfileManager.VERSION);
                map.put("from_group_id", aweme.getFromGroupId());
                map.put("from_user_id", aweme.getFromUserId());
            }
            TrackerAttributionWrapper.LJ("show", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendContentShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION, C16EO.LJJJJLL(map));
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIILL(Aweme aweme, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("previous_page", "");
        eventJsonBuilderNewBuilder.addValuePair("author_id", aweme.getAuthorUid());
        eventJsonBuilderNewBuilder.addValuePair("enter_method", "content_card");
        if (aweme.getAwemeType() == 13) {
            eventJsonBuilderNewBuilder.addValuePair("is_reposted", ProfileManager.VERSION);
            eventJsonBuilderNewBuilder.addValuePair("from_group_id", aweme.getFromGroupId());
            eventJsonBuilderNewBuilder.addValuePair("page_type", "list");
            eventJsonBuilderNewBuilder.addValuePair("repost_comment_id", aweme.getForwardCommentId());
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("follow_cancel");
        mobClickObtain.setLabelName(str);
        mobClickObtain.setValue(aweme.getAuthorUid());
        mobClickObtain.setExtValueString(aweme.getAid());
        mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", "");
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("to_user_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_method", "content_card");
        if (TextUtils.equals("follow", "follow_cancel")) {
            eventMapBuilderNewBuilder.appendStagingFlag();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", "homepage_follow");
            eventMapBuilderNewBuilder.appendParam("previous_page_position", "content_card_button");
            eventMapBuilderNewBuilder.appendParam("enter_method", "follow_button");
        } else if (TextUtils.equals("follow_cancel", "follow_cancel")) {
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
            eventMapBuilderNewBuilder.appendParam("enter_method", "menu_sheet");
        } else {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        if (aweme.getAwemeType() == 13) {
            eventMapBuilderNewBuilder.appendParam("is_reposted", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("from_group_id", aweme.getFromGroupId());
            eventMapBuilderNewBuilder.appendParam("page_type", "list");
            eventMapBuilderNewBuilder.appendParam("repost_comment_id", aweme.getForwardCommentId());
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_cancel", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendCommonFeedFollowEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIJJ(Aweme aweme, String str) {
        String str2;
        if (aweme != null) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(C1074260dx7.LJFF(aweme)));
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("enter_fullscreen");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("content_type", C16EO.LJIIIIZZ(aweme));
            eventMapBuilderNewBuilder.appendParam(c1093580eSH.LJFF().LJIIJ(aweme, str));
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF2 = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) interfaceC1067380dm1LJFF2.LJ(aweme, "list"));
            if (C16EO.LJJIL(str)) {
                if (C10W6.LJIIL(aweme)) {
                    str2 = "follow";
                } else {
                    str2 = "unfollow";
                }
                eventMapBuilderNewBuilder.appendParam("relation_type", str2);
                eventMapBuilderNewBuilder.appendParam("video_type", C16EO.LJIIL(aweme));
                eventMapBuilderNewBuilder.appendParam("rec_uid", C16EO.LJIIJJI(aweme));
            }
            if (TextUtils.equals("general_search", str) || TextUtils.equals("search_result", str)) {
                eventMapBuilderNewBuilder.appendParam("video_tag", ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLLLLLZZ(aweme));
                eventMapBuilderNewBuilder.appendParam("rank", C16EO.LJIL(9, aweme));
            }
            SchoolService schoolService = SchoolService.INSTANCE;
            C2025607pr c2025607pr = new C2025607pr();
            c2025607pr.LIZ = str;
            schoolService.LJ(aweme, new C2025707ps(c2025607pr), new AObjectS749S0100000_39(eventMapBuilderNewBuilder, 3));
            if (C16EO.LJJJJIZL(str)) {
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_fullscreen", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendEnterFullScreenEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
            } else {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_fullscreen", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendEnterFullScreenEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIIL(Aweme aweme, String str, String str2) {
        if (aweme != null) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
            eventJsonBuilderNewBuilder.addValuePair("enter_method", "click");
            eventJsonBuilderNewBuilder.addValuePair("reply_to_comment_id", str2);
            eventJsonBuilderNewBuilder.addValuePair("request_id", C16EO.LJJIJ(aweme));
            eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(C1074260dx7.LJFF(aweme)));
            JSONObject jSONObjectBuild = C1093580eSH.LIZIZ.LJFF().LIZLLL(eventJsonBuilderNewBuilder, aweme, "list").build();
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName(UGCMonitor.EVENT_COMMENT);
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(jSONObjectBuild);
            MobClickHelper.onEvent(mobClickObtain);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3(UGCMonitor.EVENT_COMMENT, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendClickCommentFrame", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIL(Aweme aweme, long j, String str) {
        if (aweme != null) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(C1074260dx7.LJFF(aweme)));
            eventJsonBuilderNewBuilder.addValuePair("stay_time", String.valueOf(j));
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("show_time");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            HashMap map = new HashMap();
            map.put("enter_from", str);
            map.put("previous_page", str);
            map.put("group_id", C16EO.LIZIZ(aweme));
            map.put("author_id", aweme.getAuthorUid());
            map.put("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
            map.put("content_type", C16EO.LJIIIIZZ(aweme));
            map.put("stay_time", String.valueOf(j));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_time", C16EO.LJJJJLL(map), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendContentStayTimeEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;JLjava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJ(Aweme aweme, String str, String str2) {
        boolean z;
        String str3;
        if (aweme != null) {
            if (aweme.getMusic() != null && aweme.getMusic().getMatchedPGCSoundInfo() != null) {
                z = true;
            } else {
                z = false;
            }
            if ("poi_page".equalsIgnoreCase(str)) {
                EnterMusicDetailEvent enterMusicDetailEvent = new EnterMusicDetailEvent();
                enterMusicDetailEvent.LJJJLZIJ = C16EO.LIZIZ(aweme);
                enterMusicDetailEvent.LJJJZ = C16EO.LIZJ(aweme);
                enterMusicDetailEvent.LJJL = C16EO.LJIJJLI(aweme);
                enterMusicDetailEvent.LIZJ = str;
                enterMusicDetailEvent.LJJLIIIJ = str2;
                enterMusicDetailEvent.LJJJJIZL("click_cover");
                enterMusicDetailEvent.LJJLIIIIJ = C16EO.LJJIJ(aweme);
                enterMusicDetailEvent.LJJLJ = C16EO.LJIJI(aweme);
                enterMusicDetailEvent.LJLI = z;
                enterMusicDetailEvent.post();
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_cover");
                eventMapBuilderNewBuilder.appendParam("music_id", C16EO.LJIJJLI(aweme));
                eventMapBuilderNewBuilder.appendParam("compilation_id", C16EO.LJIJI(aweme));
                C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJIIJ(aweme, str));
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(aweme, "list"));
                eventMapBuilderNewBuilder.appendParam("process_id", str2);
                if (z) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("ugc_to_pgc_meta", str3);
                eventMapBuilderNewBuilder.appendStagingFlag();
                eventMapBuilderNewBuilder.appendParam("from_prop_id", C16EO.LJJIJIIJIL(aweme));
                eventMapBuilderNewBuilder.appendParam("pop_music_id", C16EO.LJJJJI(aweme));
                if (C16EO.LJJJJIZL(str)) {
                    eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendMusicClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                } else {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendMusicClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                }
            }
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("request_id", C16EO.LJJIJ(aweme));
            eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(C1074260dx7.LJFF(aweme)));
            if (!"poi_page".equalsIgnoreCase(str)) {
                C1093580eSH c1093580eSH2 = C1093580eSH.LIZIZ;
                c1093580eSH2.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
                c1093580eSH2.LJFF().LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("song_cover");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setExtValueString(C16EO.LJIJJLI(aweme));
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIIJ(Aweme aweme, String str, int i, HashMap<String, String> map) {
        C1074260dx7.LJ(aweme, str, map);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LIZLLL(Aweme aweme, Comment comment, String str, int i) {
        C1074260dx7.LIZ(aweme, comment, str, i, null);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJFF(Aweme aweme, User user, String str, String str2) {
        C1074260dx7.LIZJ(user.getFollowStatus(), aweme, user.getUid(), str, str2);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIJJLI(Aweme aweme, String str, String str2, String str3) {
        String strLJIL;
        if (aweme != null) {
            if (!TextUtils.equals("general_search", str3) && !TextUtils.equals("search_result", str3)) {
                strLJIL = "";
            } else {
                strLJIL = C16EO.LJIL(9, aweme);
            }
            VideoPlayFinishEvent videoPlayFinishEvent = new VideoPlayFinishEvent();
            videoPlayFinishEvent.LIZJ = str3;
            videoPlayFinishEvent.LJJLIIIIJ = str3;
            videoPlayFinishEvent.LJJJJJ(aweme);
            videoPlayFinishEvent.LJJL = str2;
            videoPlayFinishEvent.LJIJJLI = str;
            videoPlayFinishEvent.LJJLIIIJJIZ = 0;
            videoPlayFinishEvent.LJIIJ = "";
            videoPlayFinishEvent.LJIL = strLJIL;
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            videoPlayFinishEvent.appendExtraParams(interfaceC1067380dm1LJFF.LJ(aweme, "list"));
            videoPlayFinishEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "video_play_finish", str3));
            videoPlayFinishEvent.post();
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str3);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF2 = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF2.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            if (FreeFlowStrategy.LIZJ().LIZ()) {
                eventJsonBuilderNewBuilder.addValuePair("is_auto_play", (Integer) 1);
            }
            if ("poi_page".equalsIgnoreCase(str3)) {
                eventJsonBuilderNewBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
                eventJsonBuilderNewBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
            }
            eventJsonBuilderNewBuilder.addValuePair("enter_from", str3);
            eventJsonBuilderNewBuilder.addValuePair("content_source", str2);
            eventJsonBuilderNewBuilder.addValuePair("tab_name", str);
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("video_play");
            mobClickObtain.setLabelName("finish");
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIIIIZZ(Context context, Aweme aweme, TextExtraStruct textExtraStruct, String str) {
        if (textExtraStruct.getType() == 1) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("hashtag", textExtraStruct.getHashTagName());
            eventJsonBuilderNewBuilder.addValuePair("request_id", C16EO.LJJIJ(aweme));
            eventJsonBuilderNewBuilder.addValuePair("is_photo", C16EO.LJJJJL(aweme));
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("challenge_click");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setExtValueString(textExtraStruct.getCid());
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
            AnonymousClass1980.onRawAdEvent(context, "challenge_click", aweme, AnonymousClass1980.LJIIL(context, aweme));
            EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
            enterTagDetailEvent.LIZJ = str;
            enterTagDetailEvent.LJJJJLL(aweme);
            enterTagDetailEvent.LJJL = textExtraStruct.getCid();
            enterTagDetailEvent.LJJJJIZL("click_in_video_name");
            enterTagDetailEvent.LJJJJZ(C16EO.LJJIJ(aweme));
            c1093580eSH.LJFF().LIZJ();
            enterTagDetailEvent.LJJLIIIJILLIZJL = "list";
            enterTagDetailEvent.post();
            return;
        }
        if (textExtraStruct.getType() == 2) {
            C1074260dx7.LIZIZ(aweme, str);
            C1074260dx7.LIZJ(-2, aweme, textExtraStruct.getUserId(), "name", str);
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
        C1093580eSH c1093580eSH2 = C1093580eSH.LIZIZ;
        c1093580eSH2.LJFF().LIZ(eventJsonBuilderNewBuilder2, aweme, str);
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF2 = c1093580eSH2.LJFF();
        c1093580eSH2.LJFF().LIZJ();
        interfaceC1067380dm1LJFF2.LIZLLL(eventJsonBuilderNewBuilder2, aweme, "list");
        MobClick mobClickObtain2 = MobClick.obtain();
        mobClickObtain2.setEventName("name");
        mobClickObtain2.setLabelName("video_at");
        mobClickObtain2.setValue(textExtraStruct.getUserId());
        mobClickObtain2.setJsonObject(eventJsonBuilderNewBuilder2.build());
        MobClickHelper.onEvent(mobClickObtain2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("to_user_id", textExtraStruct.getUserId());
        eventMapBuilderNewBuilder.appendParam("relation_tag", textExtraStruct.getUserFollowStatus());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_at");
        eventMapBuilderNewBuilder.appendStagingFlag();
        eventMapBuilderNewBuilder.appendParam(c1093580eSH2.LJFF().LJIIJ(aweme, str));
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF3 = c1093580eSH2.LJFF();
        c1093580eSH2.LJFF().LIZJ();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) interfaceC1067380dm1LJFF3.LJ(aweme, "list"));
        if (C16EO.LJJJJIZL(str)) {
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendMentionTextViewClickEvent", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendMentionTextViewClickEvent", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
        EventJsonBuilder eventJsonBuilderNewBuilder3 = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder3.addValuePair("enter_method", "click_head");
        c1093580eSH2.LJFF().LIZ(eventJsonBuilderNewBuilder3, aweme, str);
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF4 = c1093580eSH2.LJFF();
        c1093580eSH2.LJFF().LIZJ();
        interfaceC1067380dm1LJFF4.LIZLLL(eventJsonBuilderNewBuilder3, aweme, "list");
        if (aweme.getAuthor() == null) {
            return;
        }
        MobClick mobClickObtain3 = MobClick.obtain();
        mobClickObtain3.setEventName("enter_detail");
        mobClickObtain3.setLabelName("personal_homepage");
        mobClickObtain3.setValue(aweme.getAuthor().getUid());
        mobClickObtain3.setJsonObject(eventJsonBuilderNewBuilder3.build());
        MobClickHelper.onEvent(mobClickObtain3);
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder2.appendParam("to_user_id", aweme.getAuthor().getUid());
        eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder2.appendParam("enter_method", "click_name");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder2.builder();
        mapBuilder.putAll(c1093580eSH2.LJFF().LJIIJ(aweme, str));
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF5 = c1093580eSH2.LJFF();
        c1093580eSH2.LJFF().LIZJ();
        mapBuilder.putAll(interfaceC1067380dm1LJFF5.LJ(aweme, "list"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail_backup", mapBuilder, "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendMentionTextViewClickEvent", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LIZ(Aweme aweme, Comment comment, String str, int i, HashMap map) {
        C1074260dx7.LIZ(aweme, comment, str, i, map);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LIZJ(long j, Aweme aweme, String str, String str2, String str3) {
        String strLJIL;
        if (aweme != null) {
            if (!TextUtils.equals("general_search", str) && !TextUtils.equals("search_result", str)) {
                strLJIL = "";
            } else {
                strLJIL = C16EO.LJIL(9, aweme);
            }
            VideoPlayTimeEvent videoPlayTimeEvent = new VideoPlayTimeEvent();
            videoPlayTimeEvent.LIZJ = str;
            videoPlayTimeEvent.LJJLIIJ = str;
            videoPlayTimeEvent.LJJJJL(aweme);
            videoPlayTimeEvent.LJJJLIIL = j;
            videoPlayTimeEvent.LJJLIIIJJI = str3;
            videoPlayTimeEvent.LJIJJLI = str2;
            videoPlayTimeEvent.LJJL = 0;
            videoPlayTimeEvent.LJJLIIIJ = C16EO.LJJIJ(aweme);
            videoPlayTimeEvent.LJIIJ = "";
            videoPlayTimeEvent.LJIL = strLJIL;
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            videoPlayTimeEvent.appendExtraParams(interfaceC1067380dm1LJFF.LJ(aweme, "list"));
            videoPlayTimeEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "play_time", str));
            videoPlayTimeEvent.post();
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("enter_fullscreen", (Integer) 0);
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF2 = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF2.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            if (FreeFlowStrategy.LIZJ().LIZ()) {
                eventJsonBuilderNewBuilder.addValuePair("is_auto_play", (Integer) 1);
            }
            if ("poi_page".equalsIgnoreCase(str)) {
                eventJsonBuilderNewBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
                eventJsonBuilderNewBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
            }
            eventJsonBuilderNewBuilder.addValuePair("content_source", str3);
            eventJsonBuilderNewBuilder.addValuePair("tab_name", str2);
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("play_time");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setExtValueLong(j);
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIILJJIL(Aweme aweme, String str, String str2, String str3, String str4) {
        String strLJIL;
        if (aweme != null) {
            if (!TextUtils.equals("general_search", str) && !TextUtils.equals("search_result", str)) {
                strLJIL = "";
            } else {
                strLJIL = C16EO.LJIL(9, aweme);
            }
            VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
            videoPlayEvent.LIZJ = str;
            videoPlayEvent.LJJLIIIJJIZ = str;
            videoPlayEvent.LJJJJJ(aweme);
            videoPlayEvent.LJIJJLI = str2;
            videoPlayEvent.LJJLJLI = str3;
            videoPlayEvent.LJJLIIJ = 0;
            videoPlayEvent.LJIIJ = "";
            videoPlayEvent.LJIL = strLJIL;
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            videoPlayEvent.appendExtraParams(interfaceC1067380dm1LJFF.LJ(aweme, "list"));
            videoPlayEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "video_play", str));
            videoPlayEvent.post();
            if (TextUtils.equals(str4, "search_result") || TextUtils.equals(str4, "general_search") || ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).d(str4)) {
                ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLIILZL(aweme, TextUtils.equals(str4, "search_result"), str);
            }
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
            InterfaceC1067380dm1 interfaceC1067380dm1LJFF2 = c1093580eSH.LJFF();
            c1093580eSH.LJFF().LIZJ();
            interfaceC1067380dm1LJFF2.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
            if (FreeFlowStrategy.LIZJ().LIZ()) {
                eventJsonBuilderNewBuilder.addValuePair("is_auto_play", (Integer) 1);
            }
            if ("poi_page".equalsIgnoreCase(str)) {
                eventJsonBuilderNewBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
                eventJsonBuilderNewBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
            }
            eventJsonBuilderNewBuilder.addValuePair("enter_fullscreen", (Integer) 0);
            eventJsonBuilderNewBuilder.addValuePair("content_source", str3);
            eventJsonBuilderNewBuilder.addValuePair("tab_name", str2);
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("video_play");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJIILIIL(Aweme aweme, long j, String str, int i, String str2, String str3) {
        C1074260dx7.LIZLLL(aweme, str, str2, i, str3, j, null);
    }

    @Override // com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService
    public final void LJJ(Aweme aweme, String str, String str2, int i, String str3, long j, HashMap map) {
        C1074260dx7.LIZLLL(aweme, str, str2, i, str3, j, map);
    }
}
