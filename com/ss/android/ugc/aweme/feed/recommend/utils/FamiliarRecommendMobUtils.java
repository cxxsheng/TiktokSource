package com.ss.android.ugc.aweme.feed.recommend.utils;

import X.C0W1N;
import X.C1035290cwG;
import X.C19315910ao;
import X.C20276614Fl;
import X.C2253531D2e;
import X.C2253561D2h;
import X.C2397761Imx;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarRecommendMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZJ(C2253531D2e c2253531D2e) {
        String aid;
        String authorUid;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", c2253531D2e.LIZIZ);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", c2253531D2e.LIZLLL);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", c2253531D2e.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_live", 0);
        Aweme aweme = c2253531D2e.LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        Aweme aweme2 = c2253531D2e.LIZ;
        Integer numValueOf = null;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        Aweme aweme3 = c2253531D2e.LIZ;
        if (aweme3 != null) {
            author = aweme3.getAuthor();
        } else {
            author = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("relation_tag", C1035290cwG.LIZ(author));
        eventMapBuilderNewBuilder.appendParam("plus_one_show", c2253531D2e.LJ);
        eventMapBuilderNewBuilder.appendParamIfNotNull("label_text", C2253561D2h.LIZ.LIZLLL(c2253531D2e.LIZ, null));
        eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", c2253531D2e.LJFF);
        eventMapBuilderNewBuilder.appendParamIfNotNull("label_related_action", c2253531D2e.LJII);
        Aweme aweme4 = c2253531D2e.LIZ;
        if (aweme4 != null) {
            numValueOf = Integer.valueOf(aweme4.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParamIfNotNull("pitaya_trace_id", c2253531D2e.LJI);
        eventMapBuilderNewBuilder.appendParamIfNotNull("recommend_range", FamiliarRecommendLabelInfoUtils.LIZLLL());
        LIZ(eventMapBuilderNewBuilder, c2253531D2e.LIZ);
        LIZIZ(eventMapBuilderNewBuilder, false, c2253531D2e.LIZ);
        Map<String, String> map = c2253531D2e.LJIIIZ;
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam(map);
        }
        if (TextUtils.equals(c2253531D2e.LJII, "play_x_second") || TextUtils.equals(c2253531D2e.LJII, "play_finish")) {
            eventMapBuilderNewBuilder.appendParamIfNotNull("label_related_action", "play_finish");
        }
        if (c2253531D2e.LJIIIIZZ != 0.0d) {
            if (TextUtils.equals(c2253531D2e.LJII, "play_x_second")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play_");
                sb.append((int) (c2253531D2e.LJIIIIZZ / 1000));
                sb.append("_second");
                eventMapBuilderNewBuilder.appendParam("play_finish_sub_type", StringBuilderCache.release(sb));
            } else if (TextUtils.equals(c2253531D2e.LJII, "play_finish")) {
                eventMapBuilderNewBuilder.appendParam("play_finish_sub_type", "play_finish");
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJ(com.ss.android.ugc.aweme.feed.model.Aweme r21) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
    }

    public static String LJI(int i, String str) {
        if (!Intrinsics.areEqual(str, "social_content_anchor_show") && !Intrinsics.areEqual(str, "social_content_anchor_click")) {
            if (i == 75) {
                return "like";
            }
            return null;
        }
        return "recommend";
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        for (Map.Entry entry : ((LinkedHashMap) LJ(aweme)).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea  */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):java.util.Map");
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, boolean z, Aweme aweme) {
        for (Map.Entry entry : ((LinkedHashMap) LJFF(aweme, z)).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
    }

    public static void LJIIL(Aweme aweme, String str, String str2) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("filter_name", str2);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_recommend_panel_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobRecommendPanelFilter", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_range_setting_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobRecommendSettingEntrance", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJJI(Aweme aweme, String str, String str2, String str3) {
        String aid;
        if (Intrinsics.areEqual(str2, "play_finish")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("filter_name", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", str2);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_recommend_guide_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobRecommendGuideFilter", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(Aweme aweme, String actionType, String str, String str2, String str3) {
        String authorUid;
        String aid;
        Integer numValueOf;
        String str4;
        int length;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
        String str5;
        User author;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Integer numValueOf2 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", actionType);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", str3);
        PushSettings pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache();
        if (pushSettingsCache != null && pushSettingsCache.LLLZLL() == 1) {
            str4 = "fans";
        } else {
            str4 = "mutual";
        }
        eventMapBuilderNewBuilder.appendParam("recommend_range", str4);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            numValueOf2 = Integer.valueOf(C19315910ao.LIZ(author));
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf2);
        if (aweme != null && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && (friendRecommendLabelUserStruct = friendRecommendInfoStruct.primaryLabelUser) != null && (str5 = friendRecommendLabelUserStruct.recommendPostscript) != null) {
            length = str5.length();
        } else {
            length = 0;
        }
        eventMapBuilderNewBuilder.appendParam("postscript_word_cnt", length);
        LIZ(eventMapBuilderNewBuilder, aweme);
        LIZIZ(eventMapBuilderNewBuilder, false, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_recommend_postscript_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobCancelRecommendPostscriptPopup", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(Aweme aweme, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct, String str, String actionType, String str2, String str3) {
        String string;
        String authorUid;
        String aid;
        Integer numValueOf;
        int length;
        String str4;
        RelationLabelUser relationLabelUser;
        RelationLabelUser relationLabelUser2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strValueOf = null;
        if (friendRecommendLabelUserStruct != null && (relationLabelUser2 = friendRecommendLabelUserStruct.user) != null) {
            string = Long.valueOf(relationLabelUser2.getUid()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("recommend_user_id", string);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", actionType);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", str3);
        if (friendRecommendLabelUserStruct != null && (relationLabelUser = friendRecommendLabelUserStruct.user) != null) {
            strValueOf = Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId()) ? GeckoXAdapter.INVALID_BUCKET_ID : String.valueOf(relationLabelUser.getFollowStatus());
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", strValueOf);
        eventMapBuilderNewBuilder.appendParamIfNotNull("online_status", str);
        if (friendRecommendLabelUserStruct != null && (str4 = friendRecommendLabelUserStruct.recommendPostscript) != null) {
            length = str4.length();
        } else {
            length = 0;
        }
        eventMapBuilderNewBuilder.appendParam("postscript_word_cnt", length);
        LIZ(eventMapBuilderNewBuilder, aweme);
        LIZIZ(eventMapBuilderNewBuilder, false, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_video_user_cell", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobCellShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/ugc/aweme/FriendRecommendLabelUserStruct;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(Aweme aweme, String str, String str2, String str3, String str4, Map map) {
        String aid;
        int i;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        String str5;
        FriendRecommendInfoStruct friendRecommendInfoStruct2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParamIfNotNull("friend_user_id", str);
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("is_live", 0);
        eventMapBuilderNewBuilder.appendParamIfNotNull("source", str2);
        if (aweme != null && (friendRecommendInfoStruct2 = aweme.friendRecommendInfo) != null) {
            numValueOf = Integer.valueOf(friendRecommendInfoStruct2.friendRecommendSource);
        }
        eventMapBuilderNewBuilder.appendParam("friend_recommend_source", numValueOf);
        if (C0W1N.LIZIZ.LIZ(-1, "favorite_on_item_permission") == 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("like_privacy", i);
        eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_friend_watching", FamiliarRecommendLabelInfoUtils.LIZIZ(aweme));
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        if (aweme != null && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && (str5 = friendRecommendInfoStruct.recommendUserAppList) != null && str5.length() > 0) {
            eventMapBuilderNewBuilder.appendParamIfNotNull("recommend_user_app_list", str5);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, aweme);
        LIZIZ(eventMapBuilderNewBuilder, false, aweme);
        if (FamiliarRecommendLabelInfoUtils.LJI(aweme, true)) {
            eventMapBuilderNewBuilder.appendParam("recommend_from_appid", "568863");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friends_watching_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobFriendsWatchingShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LJIIJ(Aweme aweme, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct, String actionType, String enterFrom, String tabName, String enterMethod) {
        String authorUid;
        String aid;
        Integer numValueOf;
        int length;
        String str;
        User author;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Integer numValueOf2 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", actionType);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", enterMethod);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            numValueOf2 = Integer.valueOf(C19315910ao.LIZ(author));
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("recommend_range", FamiliarRecommendLabelInfoUtils.LIZLLL());
        if (friendRecommendLabelUserStruct != null && (str = friendRecommendLabelUserStruct.recommendPostscript) != null) {
            length = str.length();
        } else {
            length = 0;
        }
        eventMapBuilderNewBuilder.appendParam("postscript_word_cnt", length);
        LIZ(eventMapBuilderNewBuilder, aweme);
        LIZIZ(eventMapBuilderNewBuilder, Intrinsics.areEqual(actionType, "send"), aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_video_postscript", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobPostscriptEntrance", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/ugc/aweme/FriendRecommendLabelUserStruct;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(int i, int i2, Aweme aweme, String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_friend_watching", FamiliarRecommendLabelInfoUtils.LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("like_cnt", i);
        eventMapBuilderNewBuilder.appendParam("friends_head_cnt", i2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("recommend_info", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("select_label", C20276614Fl.LIZ(aweme));
        if (FamiliarRecommendLabelInfoUtils.LJI(aweme, true)) {
            eventMapBuilderNewBuilder.appendParam("recommend_from_appid", "568863");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_friends_like_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "enterLikeUsersDialog", "(IILcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
