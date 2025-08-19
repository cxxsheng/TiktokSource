package com.ss.android.ugc.aweme.services;

import X.AnonymousClass1463;
import X.C19358310he;
import X.C19423210s7;
import X.C1964607g1;
import X.C1CYZ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IFollowSourceService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.RelationService;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowSourceService implements IFollowSourceService {
    public static final Companion Companion = new Companion();
    public static volatile FollowSourceService singletonServiceImplInstanceOfSPI;

    public static FollowSourceService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FollowSourceService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FollowSourceService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IFollowSourceService createIFollowSourceServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowSourceService.class, z);
        if (serviceFromMap != null) {
            return (IFollowSourceService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    private final boolean isFromRecFeedLargeCard(C19358310he c19358310he) {
        return RelationService.INSTANCE.isRecUserBigCard(c19358310he.LJIIJ);
    }

    /* loaded from: classes45.dex */
    public static final class Companion {
        public final boolean isFromUnFollowFamiliarPush(Aweme aweme) {
            if (aweme != null && aweme.getMobParams() != null) {
                return TextUtils.equals(aweme.getMobParams().get("is_outer_push"), ProfileManager.VERSION);
            }
            return false;
        }

        public final boolean isFromRecUserPublishment(Aweme aweme) {
            if (aweme == null || aweme.getMobParams() == null) {
                return false;
            }
            if (!TextUtils.equals(aweme.getMobParams().get("is_from_recommend_card_publishment"), ProfileManager.VERSION) && !TextUtils.equals(aweme.getMobParams().get("is_feed_familiar_publishment"), ProfileManager.VERSION) && !TextUtils.equals(aweme.getMobParams().get("is_push_familiar_publishment"), ProfileManager.VERSION)) {
                return false;
            }
            return true;
        }

        public final boolean isFromRecommendInterest(Aweme aweme, String pageType) {
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            if (!TextUtils.equals(pageType, "homepage_hot") || aweme == null || aweme.recallType != 3) {
                return false;
            }
            return true;
        }

        public final boolean isRecommendFeedNormalVideo(Aweme aweme, String pageType) {
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            if (TextUtils.equals(pageType, "homepage_hot") && aweme != null && !aweme.isFamiliar() && aweme.recallType != 3) {
                if (aweme.getMobParams() == null || !TextUtils.equals(aweme.getMobParams().get("is_outer_push"), ProfileManager.VERSION)) {
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isFamiliarByCache(C19358310he c19358310he) {
        RelationService relationService = RelationService.INSTANCE;
        String str = null;
        Object[] objArr = 0;
        if (relationService.abService().LJIJ(null) && relationService.feedService().LJIILJJIL(new C19423210s7(c19358310he.LJIIJ, str, objArr == true ? 1 : 0))) {
            return true;
        }
        return false;
    }

    private final boolean isFromOuterPush(C19358310he c19358310he) {
        HashMap<String, String> mobParams;
        String str;
        HashMap<String, String> mobParams2;
        Aweme aweme = c19358310he.LJIIJ;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null && mobParams.get("gd_label") != null) {
            Aweme aweme2 = c19358310he.LJIIJ;
            if (aweme2 != null && (mobParams2 = aweme2.getMobParams()) != null) {
                str = mobParams2.get("is_outer_push");
            } else {
                str = null;
            }
            return Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowChannelIDType(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 765915793) {
                if (iHashCode != 1020684063) {
                    if (iHashCode == 1807360813 && str.equals("recent_update")) {
                        return 230;
                    }
                } else if (str.equals("follow_recent_update")) {
                    return 230;
                }
            } else if (str.equals("following")) {
                return 10;
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromTypeInFeed(C1964607g1 followContext) {
        Intrinsics.checkNotNullParameter(followContext, "followContext");
        if (followContext.LIZ == null || followContext.LIZIZ.length() == 0) {
            return 0;
        }
        if (Intrinsics.areEqual(followContext.LIZIZ, "offline_mode")) {
            return 141;
        }
        int followFromTypeInFullScreen = getFollowFromTypeInFullScreen(followContext.LIZIZ, followContext.LIZ);
        Companion companion = Companion;
        if (companion.isFromRecommendInterest(followContext.LIZ, followContext.LIZIZ)) {
            return 57;
        }
        Aweme aweme = followContext.LIZ;
        if (aweme != null && aweme.isFamiliar()) {
            followFromTypeInFullScreen = 20;
        }
        if (companion.isFromUnFollowFamiliarPush(followContext.LIZ)) {
            followFromTypeInFullScreen = 39;
        }
        if (companion.isFromRecUserPublishment(followContext.LIZ)) {
            followFromTypeInFullScreen = 19;
        }
        if (Intrinsics.areEqual(followContext.LIZIZ, "homepage_frequent")) {
            return 18;
        }
        return followFromTypeInFullScreen;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromPreTypeInFeed(C1964607g1 followContext) {
        HashMap<String, String> mobParams;
        String str;
        Intrinsics.checkNotNullParameter(followContext, "followContext");
        if (followContext.LIZ == null || followContext.LIZIZ.length() == 0 || followContext.LIZJ == null) {
            return -1;
        }
        Companion companion = Companion;
        if (companion.isRecommendFeedNormalVideo(followContext.LIZ, followContext.LIZIZ)) {
            return -1;
        }
        if (TextUtils.equals(followContext.LIZIZ, "homepage_pad_kids")) {
            return 252;
        }
        if (!TextUtils.equals(followContext.LIZIZ, "homepage_mediumvideo_feed") && !TextUtils.equals(followContext.LIZIZ, "homepage_mediumvideo")) {
            if (TextUtils.equals(followContext.LIZIZ, "offline_mode")) {
                return 141;
            }
            if (TextUtils.equals(followContext.LIZIZ, "experience_more_page")) {
                return 13;
            }
            int followFromType = getFollowFromType(followContext.LIZIZ);
            if (!Intrinsics.areEqual(followContext.LIZIZ, "trending_page") && !Intrinsics.areEqual(followContext.LIZIZ, "homepage_trending")) {
                if (Intrinsics.areEqual(followContext.LIZIZ, "trending_detail_subpage")) {
                    return 189;
                }
                if (companion.isFromRecommendInterest(followContext.LIZ, followContext.LIZIZ)) {
                    return 13;
                }
                if (Intrinsics.areEqual(followContext.LIZIZ, "homepage_frequent")) {
                    return 129;
                }
                if (companion.isFromRecUserPublishment(followContext.LIZ) && TextUtils.equals(followContext.LIZIZ, "others_homepage")) {
                    Aweme aweme = followContext.LIZ;
                    if (aweme != null && (mobParams = aweme.getMobParams()) != null && (str = mobParams.get("follow_from_type_pre")) != null) {
                        try {
                            if (str.length() != 0) {
                                return Integer.parseInt(str);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.FollowSourceService", "getFollowFromPreTypeInFeed", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                } else {
                    if (!TextUtils.equals(followContext.LIZIZ, "homepage_fresh") || !(followContext.LIZJ instanceof IMainActivity)) {
                        if (TextUtils.equals(followContext.LIZIZ, BuildConfig.BUILD_TYPE) && companion.isFromUnFollowFamiliarPush(followContext.LIZ) && (followContext.LIZJ instanceof AnonymousClass1463)) {
                            return 18;
                        }
                        if (!TextUtils.equals(followContext.LIZIZ, "homepage_follow") && !TextUtils.equals(followContext.LIZIZ, "homepage_learn")) {
                            if (TextUtils.equals(followContext.LIZIZ, "allowance_flow_page")) {
                                return 13;
                            }
                            if (TextUtils.equals(followContext.LIZIZ, "homepage_discovery")) {
                                return 611;
                            }
                        }
                    }
                    return -1;
                }
                return followFromType;
            }
            return 90;
        }
        return 428;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromPreTypeInProfile(C1964607g1 followContext) {
        String str;
        HashMap<String, String> mobParams;
        int i;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(followContext, "followContext");
        C19358310he c19358310he = followContext.LIZLLL;
        if (c19358310he == null) {
            return -1;
        }
        if (c19358310he.LJIIIIZZ == -1) {
            if (TextUtils.equals(c19358310he.LIZIZ, "homepage_hot") && (aweme = c19358310he.LJIIJ) != null && aweme.recallType == 3) {
                return 5713;
            }
            if (TextUtils.equals(c19358310he.LIZIZ, "homepage_hot") && ((i = c19358310he.LJ) == 101 || i == 105)) {
                return 1316;
            }
            if (!Intrinsics.areEqual(c19358310he.LIZ, "card_head") && !Intrinsics.areEqual(c19358310he.LIZ, "recommend_card")) {
                if (Intrinsics.areEqual(c19358310he.LIZ, "face_to_face")) {
                    return 201903;
                }
                if (Intrinsics.areEqual(c19358310he.LIZ, "familiar_scan")) {
                    return 1724;
                }
                if (Intrinsics.areEqual(c19358310he.LIZ, "rec_user") && Intrinsics.areEqual(c19358310he.LIZIZ, "homepage_follow")) {
                    return 5825;
                }
                if (c19358310he.LJFF && TextUtils.equals(c19358310he.LIZIZ, "homepage_follow")) {
                    return 25;
                }
                if (Intrinsics.areEqual(c19358310he.LIZIZ, "video_like_list")) {
                    String str2 = c19358310he.LIZLLL;
                    if (str2 == null) {
                        return 28;
                    }
                    switch (str2.hashCode()) {
                        case -1842036323:
                            if (!str2.equals("homepage_fresh")) {
                                return 28;
                            }
                            return 2815;
                        case -1289597002:
                            if (!str2.equals("homepage_familiar")) {
                                return 28;
                            }
                            return 2824;
                        case -1271119582:
                            if (!str2.equals("homepage_follow")) {
                                return 28;
                            }
                            return 2825;
                        case -562830579:
                            if (!str2.equals("personal_homepage")) {
                                return 28;
                            }
                            return 2831;
                        case 809483594:
                            if (!str2.equals("others_homepage")) {
                                return 28;
                            }
                            return 2819;
                        case 1691937916:
                            if (!str2.equals("homepage_hot")) {
                                return 28;
                            }
                            return 2813;
                        default:
                            return 28;
                    }
                }
                if (Intrinsics.areEqual(c19358310he.LIZIZ, "video_play_list")) {
                    String str3 = c19358310he.LIZLLL;
                    if (str3 == null) {
                        return 29;
                    }
                    switch (str3.hashCode()) {
                        case -1289597002:
                            if (!str3.equals("homepage_familiar")) {
                                return 29;
                            }
                            return 2924;
                        case -1271119582:
                            if (!str3.equals("homepage_follow")) {
                                return 29;
                            }
                            return 2925;
                        case -562830579:
                            if (!str3.equals("personal_homepage")) {
                                return 29;
                            }
                            return 2931;
                        case 1691937916:
                            if (!str3.equals("homepage_hot")) {
                                return 29;
                            }
                            return 2913;
                        default:
                            return 29;
                    }
                }
                if (Intrinsics.areEqual(c19358310he.LIZIZ, UGCMonitor.EVENT_COMMENT)) {
                    String str4 = c19358310he.LIZLLL;
                    if (str4 == null) {
                        return 26;
                    }
                    switch (str4.hashCode()) {
                        case -1842036323:
                            if (!str4.equals("homepage_fresh")) {
                                return 26;
                            }
                            return 2615;
                        case -1289597002:
                            if (!str4.equals("homepage_familiar")) {
                                return 26;
                            }
                            return 2624;
                        case -1271119582:
                            if (!str4.equals("homepage_follow")) {
                                return 26;
                            }
                            return 2625;
                        case -562830579:
                            if (!str4.equals("personal_homepage")) {
                                return 26;
                            }
                            return 2631;
                        case 625896011:
                            if (!str4.equals("homepage_hangout")) {
                                return 26;
                            }
                            return 56;
                        case 809483594:
                            if (!str4.equals("others_homepage")) {
                                return 26;
                            }
                            return 2619;
                        case 1691937916:
                            if (!str4.equals("homepage_hot")) {
                                return 26;
                            }
                            return 2613;
                        default:
                            return 26;
                    }
                }
                if (Intrinsics.areEqual(c19358310he.LIZIZ, "search_result")) {
                    if (Intrinsics.areEqual(c19358310he.LIZ, "main_head")) {
                        return 1402;
                    }
                    return 14;
                }
                if (!Intrinsics.areEqual(c19358310he.LIZIZ, "familiar_search_result") && !Intrinsics.areEqual(c19358310he.LIZIZ, "homepage_icon_friends_search_result")) {
                    if (Intrinsics.areEqual(c19358310he.LIZIZ, "personal_homepage_search_result")) {
                        return 1431;
                    }
                    if (Intrinsics.areEqual(c19358310he.LIZJ, "video_at")) {
                        String str5 = c19358310he.LIZLLL;
                        if (str5 == null) {
                            return 32;
                        }
                        switch (str5.hashCode()) {
                            case -1842036323:
                                if (!str5.equals("homepage_fresh")) {
                                    return 32;
                                }
                                return 3215;
                            case -1289597002:
                                if (!str5.equals("homepage_familiar")) {
                                    return 32;
                                }
                                return 3224;
                            case -1271119582:
                                if (!str5.equals("homepage_follow")) {
                                    return 32;
                                }
                                return 3225;
                            case -562830579:
                                if (!str5.equals("personal_homepage")) {
                                    return 32;
                                }
                                return 3231;
                            case 809483594:
                                if (!str5.equals("others_homepage")) {
                                    return 32;
                                }
                                return 3219;
                            case 1691937916:
                                if (!str5.equals("homepage_hot")) {
                                    return 32;
                                }
                                return 3213;
                            default:
                                return 32;
                        }
                    }
                    if (Intrinsics.areEqual(c19358310he.LJI, "big_card") && Intrinsics.areEqual(c19358310he.LIZIZ, "others_homepage")) {
                        return 1213;
                    }
                    if (c19358310he.LJII) {
                        if (isFromOuterPush(c19358310he)) {
                            String str6 = c19358310he.LIZIZ;
                            if (str6 == null) {
                                return 39;
                            }
                            switch (str6.hashCode()) {
                                case -1289597002:
                                    if (!str6.equals("homepage_familiar")) {
                                        return 39;
                                    }
                                    return 3924;
                                case -1271119582:
                                    if (!str6.equals("homepage_follow")) {
                                        return 39;
                                    }
                                    return 3925;
                                case 1090594823:
                                    if (!str6.equals(BuildConfig.BUILD_TYPE)) {
                                        return 39;
                                    }
                                    return 3918;
                                case 1691937916:
                                    if (!str6.equals("homepage_hot")) {
                                        return 39;
                                    }
                                    return 3913;
                                default:
                                    return 39;
                            }
                        }
                        String str7 = c19358310he.LIZIZ;
                        if (Intrinsics.areEqual(str7, "homepage_hot")) {
                            return 2013;
                        }
                        if (Intrinsics.areEqual(str7, "homepage_familiar")) {
                            return 2024;
                        }
                        return 20;
                    }
                    if (isFamiliarByCache(c19358310he)) {
                        String str8 = c19358310he.LIZIZ;
                        if (str8 != null) {
                            int iHashCode = str8.hashCode();
                            if (iHashCode != -710131922) {
                                if (iHashCode != 998835423) {
                                    if (iHashCode == 1425879700 && str8.equals("search_result")) {
                                        return 2014;
                                    }
                                    return 20;
                                }
                                if (str8.equals("general_search")) {
                                    return 2014;
                                }
                                return 20;
                            }
                            if (str8.equals("search_sug")) {
                                return 2014;
                            }
                            return 20;
                        }
                        return 20;
                    }
                    if (isFromRecFeedLargeCard(c19358310he)) {
                        if (Intrinsics.areEqual(c19358310he.LIZIZ, "homepage_familiar")) {
                            return 122403;
                        }
                        Aweme aweme2 = c19358310he.LJIIJ;
                        if (aweme2 != null && (mobParams = aweme2.getMobParams()) != null) {
                            str = mobParams.get("is_from_share_reflow");
                        } else {
                            str = null;
                        }
                        if (!TextUtils.equals(str, "true")) {
                            return 1213;
                        }
                        return 259;
                    }
                    if (Intrinsics.areEqual(c19358310he.LIZLLL, "profile_visitor_list")) {
                        return 33;
                    }
                    if (Intrinsics.areEqual(c19358310he.LIZIZ, "coin_task")) {
                        return 44;
                    }
                    if (Intrinsics.areEqual(c19358310he.LJIIIZ, "rec_fd_card")) {
                        return 6627;
                    }
                    if (Intrinsics.areEqual(c19358310he.LIZIZ, "homepage_frequent")) {
                        return 129;
                    }
                    return getFollowFromType(c19358310he.LIZIZ);
                }
                return 1424;
            }
            return 12;
        }
        return c19358310he.LJIIIIZZ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromType(String str) {
        Integer followFromType = C1CYZ.LIZIZ.getFollowFromType(str);
        if (followFromType != null) {
            return followFromType.intValue();
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2026708222:
                    if (str.equals("follow_rec")) {
                        return 12;
                    }
                    break;
                case -1927480423:
                    if (str.equals("allowance_flow_page")) {
                        return 251;
                    }
                    break;
                case -1842036323:
                    if (str.equals("homepage_fresh")) {
                        return 15;
                    }
                    break;
                case -1837340746:
                    if (str.equals("livesdk_co_play")) {
                        return 71;
                    }
                    break;
                case -1289597002:
                    if (str.equals("homepage_familiar")) {
                        return 24;
                    }
                    break;
                case -1286505224:
                    if (str.equals("message_fans")) {
                        return 7;
                    }
                    break;
                case -1271119582:
                    if (str.equals("homepage_follow")) {
                        return 25;
                    }
                    break;
                case -1165154881:
                    if (str.equals("face_to_face")) {
                        return 201903;
                    }
                    break;
                case -719001622:
                    if (str.equals("refining")) {
                        return 51;
                    }
                    break;
                case -710131922:
                    if (str.equals("search_sug")) {
                        return 14;
                    }
                    break;
                case -612351174:
                    if (str.equals("phone_number")) {
                        return 4;
                    }
                    break;
                case -562830579:
                    if (str.equals("personal_homepage")) {
                        return 31;
                    }
                    break;
                case -182649969:
                    if (str.equals("other_fans")) {
                        return 11;
                    }
                    break;
                case -121207376:
                    if (str.equals("discovery")) {
                        return 2;
                    }
                    break;
                case -6753043:
                    if (str.equals("share_user_info_card")) {
                        return 21;
                    }
                    break;
                case 3052376:
                    if (str.equals("chat")) {
                        return 8;
                    }
                    break;
                case 3135424:
                    if (str.equals("fans")) {
                        return 9;
                    }
                    break;
                case 3322092:
                    if (str.equals("live")) {
                        return 16;
                    }
                    break;
                case 3524221:
                    if (str.equals("scan")) {
                        return 17;
                    }
                    break;
                case 36425254:
                    if (str.equals("time_line")) {
                        return 51;
                    }
                    break;
                case 101075007:
                    if (str.equals("token_find")) {
                        return 6;
                    }
                    break;
                case 110541305:
                    if (str.equals("token")) {
                        return 6;
                    }
                    break;
                case 215764042:
                    if (str.equals("categorized_city_poi")) {
                        return 15;
                    }
                    break;
                case 452151140:
                    if (str.equals("poi_page")) {
                        return 15;
                    }
                    break;
                case 625896011:
                    if (str.equals("homepage_hangout")) {
                        return 56;
                    }
                    break;
                case 641484226:
                    if (str.equals("knowledge_player")) {
                        return 60;
                    }
                    break;
                case 765915793:
                    if (str.equals("following")) {
                        return 34;
                    }
                    break;
                case 809483594:
                    if (str.equals("others_homepage")) {
                        return 19;
                    }
                    break;
                case 954925063:
                    if (str.equals("message")) {
                        return 8;
                    }
                    break;
                case 998835423:
                    if (str.equals("general_search")) {
                        return 14;
                    }
                    break;
                case 1020684063:
                    if (str.equals("follow_recent_update")) {
                        return 25;
                    }
                    break;
                case 1234580717:
                    if (str.equals("discovery_recommend")) {
                        return 12;
                    }
                    break;
                case 1335018660:
                    if (str.equals("experience_more_page")) {
                        return BalanceExecutionNormalLow.ID;
                    }
                    break;
                case 1425879700:
                    if (str.equals("search_result")) {
                        return 14;
                    }
                    break;
                case 1605556258:
                    if (str.equals("other_following")) {
                        return 10;
                    }
                    break;
                case 1691937916:
                    if (str.equals("homepage_hot")) {
                        return 13;
                    }
                    break;
                case 1807360813:
                    if (str.equals("recent_update")) {
                        return 34;
                    }
                    break;
                case 1828686102:
                    if (str.equals("familiar_recommend_tab_page")) {
                        return 244;
                    }
                    break;
                case 1839865103:
                    if (str.equals("find_friends")) {
                        return 12;
                    }
                    break;
            }
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowSourceService
    public int getFollowFromTypeInFullScreen(String str, Aweme aweme) {
        if (TextUtils.equals(str, "homepage_hot")) {
            if (RelationService.INSTANCE.tagService().LIZ(aweme)) {
                return 20;
            }
            return 13;
        }
        if (TextUtils.equals(str, "share_user_info_card")) {
            return 21;
        }
        if (!TextUtils.equals(str, "homepage_fresh") && !TextUtils.equals(str, "categorized_city_poi") && !TextUtils.equals(str, "poi_page")) {
            if (TextUtils.equals(str, "homepage_follow")) {
                return 25;
            }
            if (TextUtils.equals(str, "livesdk_co_play")) {
                return 71;
            }
            if (!Intrinsics.areEqual(str, "homepage_frequent")) {
                if (RelationService.INSTANCE.tagService().LIZ(aweme)) {
                    return 20;
                }
                IFollowSourceMobService proxy = FollowSourceMobService.INSTANCE.getProxy();
                if (proxy != null) {
                    return proxy.getFollowFromTypeInFullScreen(str);
                }
                return 18;
            }
            return 18;
        }
        return 15;
    }
}
