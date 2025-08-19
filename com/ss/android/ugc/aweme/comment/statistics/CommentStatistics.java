package com.ss.android.ugc.aweme.comment.statistics;

import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1053650dPs;
import X.C1066960dlL;
import X.C10W6;
import X.C1268960j19;
import X.C1301950jsM;
import X.C16EO;
import X.C19258610Fx;
import X.C1994307ko;
import X.C1AI0;
import X.C2304211F1c;
import X.C2384211IEu;
import X.C2397141Ilx;
import X.C562730LvQ;
import X.C897910Z4g;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.model.FollowGroup;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.ugc.aweme.DcmInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

@Deprecated(message = "")
/* loaded from: classes18.dex */
public final class CommentStatistics {
    public static String LIZ;

    /* JADX WARN: Removed duplicated region for block: B:371:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0953  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0961 A[Catch: Exception -> 0x0967, TRY_LEAVE, TryCatch #1 {Exception -> 0x0967, blocks: (B:474:0x0959, B:476:0x0961), top: B:659:0x0959 }] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0996  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x09c2 A[Catch: JsonSyntaxException -> 0x09d8, TryCatch #2 {JsonSyntaxException -> 0x09d8, blocks: (B:493:0x09bc, B:495:0x09c2, B:496:0x09c6), top: B:661:0x09bc }] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x09d6  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0a64  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0ad9  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0ae9  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0aff  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0b48  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0b4a  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0b4c  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0b4f  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0b52  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0b55  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0b58  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(X.C1053650dPs r20) {
        /*
            Method dump skipped, instructions count: 3288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.statistics.CommentStatistics.LJIIJ(X.0dPs):void");
    }

    public static void LJIIIIZZ(C1053650dPs c1053650dPs) {
        String str;
        CommentRoot<?> commentRoot = c1053650dPs.LJJI;
        String str2 = null;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        C2304211F1c.LIZLLL("MOB_COMMENT_LIST", str);
        CommentRoot<?> commentRoot2 = c1053650dPs.LJJI;
        if (commentRoot2 != null) {
            str2 = commentRoot2.LIZ;
        }
        HashMap map = new HashMap();
        map.put("enter_from", c1053650dPs.LIZ);
        C2304211F1c.LIZ("DUPLICATE_INVOKE_MOB_CLICK_COMMENT_BUTTON", str2, map);
    }

    public static String LJIIIZ(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 49) {
            if (iHashCode != 1629) {
                if (iHashCode != 1598) {
                    if (iHashCode != 1599) {
                        if (iHashCode != 1815) {
                            if (iHashCode == 1816 && str.equals("91")) {
                                return "groupbuy";
                            }
                            return "";
                        }
                        if (!str.equals("90")) {
                            return "";
                        }
                        return "yuding";
                    }
                    if (str.equals("21")) {
                        return "dianshang";
                    }
                    return "";
                }
                if (str.equals("20")) {
                    return "dianshang";
                }
                return "";
            }
            if (str.equals("30")) {
                return "yushou";
            }
            return "";
        }
        if (!str.equals(ProfileManager.VERSION)) {
            return "";
        }
        return "yuding";
    }

    public static void LIZJ(C1053650dPs c1053650dPs, EventMapBuilder eventMapBuilder) {
        if (TextUtils.equals(c1053650dPs.LIZ, "homepage_follow")) {
            FollowGroup followGroupLIZ = C2397141Ilx.LIZIZ.LJJJJLL().LIZ();
            if (followGroupLIZ.getId() != 0) {
                eventMapBuilder.appendParam("follow_group_type", followGroupLIZ.getType());
                eventMapBuilder.appendParam("follow_group_name", followGroupLIZ.getName());
            }
        }
    }

    public static void LIZLLL(C1053650dPs c1053650dPs, EventMapBuilder eventMapBuilder) {
        if (TextUtils.equals(c1053650dPs.LIZ, "homepage_learn")) {
            C19258610Fx routeParams = C1AI0.LIZIZ.getRouteParams();
            String str = routeParams.b;
            if (str != null) {
                eventMapBuilder.appendParam("previous_enter_from", str);
            }
            String str2 = routeParams.c;
            if (str2 != null) {
                eventMapBuilder.appendParam("previous_enter_method", str2);
            }
            String str3 = routeParams.d;
            if (str3 != null) {
                eventMapBuilder.appendParam("from_group_id", str3);
            }
        }
    }

    public static void LJ(C1053650dPs c1053650dPs, EventMapBuilder eventMapBuilder) {
        Aweme awemeLIZIZ;
        if (TextUtils.equals(c1053650dPs.LIZ, "homepage_mediumvideo_feed") && C2384211IEu.LIZIZ.LJII()) {
            IMLVideoChannelService.LIZ.getClass();
            IMLVideoChannelService iMLVideoChannelServiceLIZ = C1268960j19.LIZ();
            CommentRoot<?> commentRoot = c1053650dPs.LJJI;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            eventMapBuilder.appendParam((Map<? extends String, ? extends String>) iMLVideoChannelServiceLIZ.LJJII(awemeLIZIZ));
        }
    }

    public static void LIZ(Activity activity, EventMapBuilder eventMapBuilder) {
        if (activity != null) {
            C1994307ko.b.getClass();
            FeedParam feedParamLIZ = C562730LvQ.LIZ(activity);
            if (feedParamLIZ.logExtra != null && (!r0.isEmpty())) {
                Map<String, String> mapLIZ = C1301950jsM.LIZ.LIZ(feedParamLIZ.logExtra);
                if (mapLIZ != null && (!mapLIZ.isEmpty())) {
                    for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                        eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                String str = feedParamLIZ.logExtra.get("sort_method");
                if (!TextUtils.isEmpty(str)) {
                    eventMapBuilder.appendParam("sort_method", str);
                }
            }
        }
    }

    public static void LJFF(C1053650dPs c1053650dPs, EventMapBuilder eventMapBuilder) {
        Aweme awemeLIZIZ;
        String str;
        Aweme awemeLIZIZ2;
        Aweme awemeLIZIZ3;
        if (C16EO.LJJIL(c1053650dPs.LIZ)) {
            CommentRoot<?> commentRoot = c1053650dPs.LJJI;
            Aweme awemeLIZIZ4 = null;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            if (C10W6.LJIIL(awemeLIZIZ)) {
                str = "follow";
            } else {
                str = "unfollow";
            }
            eventMapBuilder.appendParam("relation_type", str);
            CommentRoot<?> commentRoot2 = c1053650dPs.LJJI;
            if (commentRoot2 != null) {
                awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2);
            } else {
                awemeLIZIZ2 = null;
            }
            eventMapBuilder.appendParam("video_type", C16EO.LJIIL(awemeLIZIZ2));
            CommentRoot<?> commentRoot3 = c1053650dPs.LJJI;
            if (commentRoot3 != null) {
                awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot3);
            } else {
                awemeLIZIZ3 = null;
            }
            eventMapBuilder.appendParam("rec_uid", C16EO.LJIIJJI(awemeLIZIZ3));
            CommentRoot<?> commentRoot4 = c1053650dPs.LJJI;
            if (commentRoot4 != null) {
                awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot4);
            }
            eventMapBuilder.appendParam("history_or_rec", C16EO.LJJIJLIJ(awemeLIZIZ4));
        }
    }

    public static void LIZIZ(C1053650dPs c1053650dPs, EventMapBuilder eventMapBuilder) {
        FeedLiveShareParams feedLiveShareParams = c1053650dPs.LJIJI;
        if (feedLiveShareParams == null) {
            return;
        }
        if (!TextUtils.isEmpty(feedLiveShareParams.getWatchType())) {
            eventMapBuilder.appendParam("watch_type", c1053650dPs.LJIJI.getWatchType());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getRoomId())) {
            eventMapBuilder.appendParam("co_play_room_id", c1053650dPs.LJIJI.getRoomId());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getAnchorId())) {
            eventMapBuilder.appendParam("co_play_anchor_id", c1053650dPs.LJIJI.getAnchorId());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getPrivacyStatus())) {
            eventMapBuilder.appendParam("co_play_privacy_status", c1053650dPs.LJIJI.getPrivacyStatus());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getCoPlayUserType())) {
            eventMapBuilder.appendParam("co_play_user_type", c1053650dPs.LJIJI.getCoPlayUserType());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getCoPlayBelongUserType())) {
            eventMapBuilder.appendParam("co_play_belong_user_type", c1053650dPs.LJIJI.getCoPlayBelongUserType());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getCoPlayOperateUser())) {
            eventMapBuilder.appendParam("co_play_operate_user", c1053650dPs.LJIJI.getCoPlayOperateUser());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getEnterFrom())) {
            eventMapBuilder.appendParam("enter_from", c1053650dPs.LJIJI.getEnterFrom());
        }
        if (!TextUtils.isEmpty(c1053650dPs.LJIJI.getTabName())) {
            eventMapBuilder.appendParam("tab_name", c1053650dPs.LJIJI.getTabName());
        }
    }

    public static void LJI(C1053650dPs c1053650dPs, EventMapBuilder eventMapBuilder) {
        Aweme awemeLIZIZ;
        HashMap<String, String> mobParams;
        HashMap<String, String> mobParams2;
        HashMap<String, String> mobParams3;
        HashMap<String, String> mobParams4;
        Aweme awemeLIZIZ2;
        Aweme awemeLIZIZ3;
        Aweme awemeLIZIZ4;
        Aweme awemeLIZIZ5;
        Aweme awemeLIZIZ6;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        Aweme awemeLIZIZ7;
        Aweme awemeLIZIZ8;
        CommentRoot<?> commentRoot = c1053650dPs.LJJI;
        if (commentRoot != null && C1052020dNF.LIZIZ(commentRoot) != null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                C1994307ko.b.getClass();
                PoiFeedParam poiFeedParam = C562730LvQ.LIZ(currentActivity).getPoiFeedParam();
                Intrinsics.checkNotNullExpressionValue(poiFeedParam, "getPoiFeedParam(...)");
                Map<String, String> trackerData = poiFeedParam.getTrackerData();
                for (String str : trackerData.keySet()) {
                    eventMapBuilder.appendParam(str, trackerData.get(str));
                }
                eventMapBuilder.appendParam("page_poi_id", poiFeedParam.getPagePoiId());
                eventMapBuilder.appendParam("page_poi_device_samecity", poiFeedParam.getPagePoiDeviceSameCity());
                eventMapBuilder.appendParam("page_poi_backend_type", poiFeedParam.getPagePoiBackendType());
                eventMapBuilder.appendParam("poi_enter_id", poiFeedParam.getSessionId());
                eventMapBuilder.appendParam("poi_enter_page", poiFeedParam.getPoiEnterPage());
                eventMapBuilder.appendParam("poi_enter_method", poiFeedParam.getPoiEnterMethod());
            }
            CommentRoot<?> commentRoot2 = c1053650dPs.LJJI;
            Aweme awemeLIZIZ9 = null;
            if (commentRoot2 != null && (awemeLIZIZ6 = C1052020dNF.LIZIZ(commentRoot2)) != null && awemeLIZIZ6.getPoiStruct() != null) {
                CommentRoot<?> commentRoot3 = c1053650dPs.LJJI;
                if (commentRoot3 != null && (awemeLIZIZ8 = C1052020dNF.LIZIZ(commentRoot3)) != null) {
                    poiStruct = awemeLIZIZ8.getPoiStruct();
                } else {
                    poiStruct = null;
                }
                Intrinsics.checkNotNull(poiStruct);
                eventMapBuilder.appendParam("poi_id", poiStruct.poiId);
                CommentRoot<?> commentRoot4 = c1053650dPs.LJJI;
                if (commentRoot4 != null && (awemeLIZIZ7 = C1052020dNF.LIZIZ(commentRoot4)) != null) {
                    poiStruct2 = awemeLIZIZ7.getPoiStruct();
                } else {
                    poiStruct2 = null;
                }
                Intrinsics.checkNotNull(poiStruct2);
                eventMapBuilder.appendParam("content_type", poiStruct2.getPoiSubTitle());
            }
            CommentRoot<?> commentRoot5 = c1053650dPs.LJJI;
            if (commentRoot5 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot5)) != null && awemeLIZIZ.getMobParams() != null && StringsKt__StringsJVMKt.equals("poi_page", c1053650dPs.LIZ, true)) {
                CommentRoot<?> commentRoot6 = c1053650dPs.LJJI;
                if (commentRoot6 != null && (awemeLIZIZ5 = C1052020dNF.LIZIZ(commentRoot6)) != null) {
                    mobParams = awemeLIZIZ5.getMobParams();
                } else {
                    mobParams = null;
                }
                Intrinsics.checkNotNull(mobParams);
                eventMapBuilder.appendParam("page_poi_id", mobParams.get("page_poi_id"));
                CommentRoot<?> commentRoot7 = c1053650dPs.LJJI;
                if (commentRoot7 != null && (awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot7)) != null) {
                    mobParams2 = awemeLIZIZ4.getMobParams();
                } else {
                    mobParams2 = null;
                }
                Intrinsics.checkNotNull(mobParams2);
                eventMapBuilder.appendParam("page_poi_city", mobParams2.get("page_poi_city"));
                CommentRoot<?> commentRoot8 = c1053650dPs.LJJI;
                if (commentRoot8 != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot8)) != null) {
                    mobParams3 = awemeLIZIZ3.getMobParams();
                } else {
                    mobParams3 = null;
                }
                Intrinsics.checkNotNull(mobParams3);
                eventMapBuilder.appendParam("page_poi_device_samecity", mobParams3.get("page_poi_device_samecity"));
                CommentRoot<?> commentRoot9 = c1053650dPs.LJJI;
                if (commentRoot9 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot9)) != null) {
                    mobParams4 = awemeLIZIZ2.getMobParams();
                } else {
                    mobParams4 = null;
                }
                Intrinsics.checkNotNull(mobParams4);
                eventMapBuilder.appendParam("page_poi_backend_type", mobParams4.get("page_poi_backend_type"));
            }
            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
            if (iPoiMobServiceLJJIJIL != null) {
                CommentRoot<?> commentRoot10 = c1053650dPs.LJJI;
                if (commentRoot10 != null) {
                    awemeLIZIZ9 = C1052020dNF.LIZIZ(commentRoot10);
                }
                iPoiMobServiceLJJIJIL.LJIJJ(eventMapBuilder, awemeLIZIZ9);
            }
        }
    }

    public static void LJII(Activity activity, C1053650dPs c1053650dPs, EventMapBuilder eventMapBuilder) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str;
        Aweme awemeLIZIZ;
        String title;
        Aweme awemeLIZIZ2;
        Video video;
        List<VideoTag> videoTags;
        VideoTag videoTag;
        Aweme awemeLIZIZ3;
        Video video2;
        VideoTag videoTag2;
        DcmInfo dcmInfo = null;
        if (TextUtils.equals(c1053650dPs.LIZ, "general_search")) {
            if (C897910Z4g.LIZ) {
                CommentRoot<?> commentRoot = c1053650dPs.LJJI;
                if (commentRoot == null || (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot)) == null || (video2 = awemeLIZIZ3.getVideo()) == null || (videoTag2 = video2.getVideoTag()) == null || (title = videoTag2.getTitle()) == null || title.length() == 0) {
                    CommentRoot<?> commentRoot2 = c1053650dPs.LJJI;
                    if (commentRoot2 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2)) != null && (video = awemeLIZIZ2.getVideo()) != null && (videoTags = video.getVideoTags()) != null && (videoTag = (VideoTag) CollectionsKt___CollectionsKt.firstOrNull((List) videoTags)) != null) {
                        title = videoTag.getTitle();
                    } else {
                        title = null;
                    }
                }
                eventMapBuilder.appendParam("video_tag", title);
            }
            if (C1066960dlL.LIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilder.appendParam("is_fullscreen", str);
            CommentRoot<?> commentRoot3 = c1053650dPs.LJJI;
            if (commentRoot3 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot3);
            } else {
                awemeLIZIZ = null;
            }
            eventMapBuilder.appendParam("rank", C16EO.LJIL(9, awemeLIZIZ));
        }
        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(C1052020dNF.LIZIZ(c1053650dPs.LJJI), activity);
        if (searchParamsFromPipeline != null && searchParamsFromPipeline.length() > 0) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = c1053650dPs.LJIIL;
        }
        Aweme awemeLIZIZ4 = C1052020dNF.LIZIZ(c1053650dPs.LJJI);
        if (awemeLIZIZ4 != null) {
            dcmInfo = awemeLIZIZ4.getDcmInfo();
        }
        C1044620dBJ.LIZ("search_params", EventTrackingUtils.mergeSearchParamsFromDcm(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, dcmInfo), eventMapBuilder);
    }
}
