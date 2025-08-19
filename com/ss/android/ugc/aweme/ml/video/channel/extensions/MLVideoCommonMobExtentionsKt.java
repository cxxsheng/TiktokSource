package com.ss.android.ugc.aweme.ml.video.channel.extensions;

import X.AbstractC1689370txE;
import X.C1268960j19;
import X.C1688740twD;
import X.C1689420txJ;
import X.C1695730u7U;
import X.C1972707hK;
import X.C2379609Dz;
import X.C2384211IEu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLVideoCommonMobExtentionsKt {
    public static final List<String> LJI() {
        return CollectionsKt__CollectionsKt.mutableListOf("is_medium_video_page", "enter_from", "previous_page", "aweme_episode_id", "aweme_album_id", "impr_id", "album_type", "author_id", "group_id", "aweme_type", "log_pb", "card_type", "data_type", "id", "recommend_type", "item_duration", "album_id", "episode_id", "episode_type", "group_source", "payment_type", "lv_payment_status", "free_type", "is_landscape_first", "video_source", "item_screen_mode", "from_id", "from_data_type", "compilation_id", "boost_task_id", "cover_info", "trace_info");
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        boolean zBooleanValue2 = false;
        Boolean boolValueOf2 = null;
        if (aweme != null) {
            Boolean bool = (Boolean) aweme.getOtherParam("IS_LAUNCH_FIRST_REFRESH");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            boolValueOf = Boolean.valueOf(zBooleanValue);
        } else {
            boolValueOf = null;
        }
        eventMapBuilder.appendParam("is_launch_first_refresh", boolValueOf);
        if (aweme != null) {
            Boolean bool2 = (Boolean) aweme.getOtherParam("IS_CHANNEL_FIRST_REFRESH");
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            }
            boolValueOf2 = Boolean.valueOf(zBooleanValue2);
        }
        eventMapBuilder.appendParam("is_channel_first_refresh", boolValueOf2);
    }

    public static final Map<String, String> LJFF(final Aweme aweme, String str) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt$getMLChannelCommonParamsMap$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                String str2;
                ChanFeedVideoStruct chanFeedVideoStruct;
                String mixId;
                String str3;
                String str4;
                int width;
                int height;
                AbstractC1689370txE abstractC1689370txE;
                String str5;
                int duration;
                String second;
                String first;
                String strLIZ;
                String str6;
                ChanFeedVideoStruct chanFeedVideoStruct2;
                int iIntValue = num.intValue();
                String strLJIILLIIL = "homepage_mediumvideo";
                String mixId2 = null;
                String str7 = "";
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        MLVideoCommonMobExtentionsKt.LJII("is_medium_video_page", "2", linkedHashMap);
                        MLVideoCommonMobExtentionsKt.LJII("previous_page", "homepage_mediumvideo", linkedHashMap);
                        Aweme aweme2 = aweme;
                        if (aweme2 != null && (chanFeedVideoStruct2 = aweme2.chanFeedVideo) != null) {
                            str6 = chanFeedVideoStruct2.yummeBoostId;
                        } else {
                            str6 = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(str6)) {
                            Map<String, String> map = linkedHashMap;
                            if (str6 == null) {
                                str6 = "";
                            }
                            MLVideoCommonMobExtentionsKt.LJII("boost_task_id", str6, map);
                        }
                    }
                } else {
                    MLVideoCommonMobExtentionsKt.LJII("is_medium_video_page", ProfileManager.VERSION, linkedHashMap);
                    Map<String, String> map2 = linkedHashMap;
                    C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
                    if (c2384211IEu.LJIJI() && !IPadUIService.LIZ.getInstance().LJ().LJ()) {
                        Aweme aweme3 = aweme;
                        if (aweme3 != null && (chanFeedVideoStruct = aweme3.chanFeedVideo) != null) {
                            str2 = chanFeedVideoStruct.type;
                        } else {
                            str2 = null;
                        }
                        strLJIILLIIL = "mediumvideo_history_watch_page";
                        if (!Intrinsics.areEqual(str2, "mediumvideo_history_watch_page")) {
                            strLJIILLIIL = c2384211IEu.LJIILLIIL();
                        }
                    }
                    MLVideoCommonMobExtentionsKt.LJII("enter_from", strLJIILLIIL, map2);
                }
                Aweme aweme4 = aweme;
                if (aweme4 != null) {
                    Map<String, String> map3 = linkedHashMap;
                    String authorUid = aweme4.getAuthorUid();
                    if (authorUid == null) {
                        authorUid = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("author_id", authorUid, map3);
                }
                Aweme aweme5 = aweme;
                if (aweme5 != null) {
                    Map<String, String> map4 = linkedHashMap;
                    String aid = aweme5.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("group_id", aid, map4);
                }
                Aweme aweme6 = aweme;
                if (aweme6 != null) {
                    Map<String, String> map5 = linkedHashMap;
                    String strValueOf = String.valueOf(aweme6.getAwemeType());
                    if (strValueOf == null) {
                        strValueOf = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("aweme_type", strValueOf, map5);
                }
                Aweme aweme7 = aweme;
                if (aweme7 != null) {
                    Map<String, String> map6 = linkedHashMap;
                    String strLIZIZ = C1972707hK.LIZ.LIZIZ(aweme7.getRequestId());
                    if (strLIZIZ == null) {
                        strLIZIZ = aweme7.getRequestId();
                    }
                    Intrinsics.checkNotNull(strLIZIZ);
                    MLVideoCommonMobExtentionsKt.LJII("log_pb", strLIZIZ, map6);
                }
                Pair<String, String> pairLIZIZ = C1689420txJ.LIZIZ(aweme);
                IMLVideoChannelService.LIZ.getClass();
                boolean zLIZJ = C1268960j19.LIZ().LIZJ();
                linkedHashMap.put("sub_tab_name", C1268960j19.LIZ().LJIIIZ());
                Aweme aweme8 = aweme;
                if (aweme8 != null) {
                    Map<String, String> map7 = linkedHashMap;
                    if (zLIZJ) {
                        strLIZ = "large";
                    } else {
                        strLIZ = C1689420txJ.LIZ(aweme8);
                    }
                    MLVideoCommonMobExtentionsKt.LJII("card_type", strLIZ, map7);
                }
                if (aweme != null) {
                    Map<String, String> map8 = linkedHashMap;
                    if (pairLIZIZ == null || (first = pairLIZIZ.getFirst()) == null) {
                        first = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("data_type", first, map8);
                }
                if (aweme != null) {
                    Map<String, String> map9 = linkedHashMap;
                    if (pairLIZIZ == null || (second = pairLIZIZ.getSecond()) == null) {
                        second = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("id", second, map9);
                }
                Aweme aweme9 = aweme;
                if (aweme9 != null) {
                    MLVideoCommonMobExtentionsKt.LJII("recommend_type", C1689420txJ.LIZJ(aweme9), linkedHashMap);
                }
                Aweme aweme10 = aweme;
                if (aweme10 != null) {
                    Map<String, String> map10 = linkedHashMap;
                    Video video = aweme10.getVideo();
                    if (video != null) {
                        duration = video.getDuration();
                    } else {
                        duration = 0;
                    }
                    MLVideoCommonMobExtentionsKt.LJII("item_duration", String.valueOf(duration / 1000), map10);
                }
                Aweme aweme11 = aweme;
                if (aweme11 != null) {
                    Map<String, String> map11 = linkedHashMap;
                    ChanFeedVideoStruct chanFeedVideoStruct3 = aweme11.chanFeedVideo;
                    if (chanFeedVideoStruct3 == null || (str5 = chanFeedVideoStruct3.source) == null) {
                        str5 = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("video_source", str5, map11);
                }
                Aweme aweme12 = aweme;
                if (aweme12 != null) {
                    Map<String, String> map12 = linkedHashMap;
                    Video video2 = aweme12.getVideo();
                    if (video2 != null) {
                        width = video2.getWidth();
                        height = video2.getHeight();
                    } else {
                        width = 0;
                        height = 0;
                    }
                    if (aweme12.fakeHorizontalInfo != null) {
                        abstractC1689370txE = new AbstractC1689370txE() { // from class: X.0txF
                        };
                    } else if (width >= height) {
                        abstractC1689370txE = new AbstractC1689370txE() { // from class: X.0txG
                        };
                    } else if (width < height) {
                        abstractC1689370txE = new AbstractC1689370txE() { // from class: X.0txI
                        };
                    } else {
                        abstractC1689370txE = new AbstractC1689370txE() { // from class: X.0txH
                        };
                    }
                    MLVideoCommonMobExtentionsKt.LJII("item_screen_mode", String.valueOf(abstractC1689370txE.LIZ), map12);
                }
                if (aweme != null) {
                    MLVideoCommonMobExtentionsKt.LJII("from_id", C1688740twD.LIZIZ, linkedHashMap);
                }
                if (aweme != null) {
                    MLVideoCommonMobExtentionsKt.LJII("from_data_type", C1688740twD.LIZ, linkedHashMap);
                }
                Aweme aweme13 = aweme;
                if (aweme13 != null) {
                    Map<String, String> map13 = linkedHashMap;
                    ChanFeedVideoStruct chanFeedVideoStruct4 = aweme13.chanFeedVideo;
                    if (chanFeedVideoStruct4 == null || (str4 = chanFeedVideoStruct4.coverInfo) == null) {
                        str4 = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("cover_info", str4, map13);
                }
                Aweme aweme14 = aweme;
                if (aweme14 != null) {
                    Map<String, String> map14 = linkedHashMap;
                    ChanFeedVideoStruct chanFeedVideoStruct5 = aweme14.chanFeedVideo;
                    if (chanFeedVideoStruct5 == null || (str3 = chanFeedVideoStruct5.traceInfo) == null) {
                        str3 = "";
                    }
                    MLVideoCommonMobExtentionsKt.LJII("trace_info", str3, map14);
                }
                Aweme aweme15 = aweme;
                if (aweme15 != null && aweme15.lvideoBrief != null) {
                    Map<String, String> map15 = linkedHashMap;
                    for (Map.Entry entry : ((LinkedHashMap) C2379609Dz.LJ(aweme15)).entrySet()) {
                        MLVideoCommonMobExtentionsKt.LJII((String) entry.getKey(), (String) entry.getValue(), map15);
                    }
                    MLVideoCommonMobExtentionsKt.LJII("group_source", String.valueOf(C1695730u7U.LJJIFFI(aweme15)), map15);
                    MLVideoCommonMobExtentionsKt.LJII("episode_id", C1695730u7U.LJIJJLI(aweme15), map15);
                    MLVideoCommonMobExtentionsKt.LJII("episode_type", String.valueOf(C1695730u7U.LJJ(aweme15)), map15);
                    MLVideoCommonMobExtentionsKt.LJII("album_id", C1695730u7U.LJIIZILJ(aweme15), map15);
                    MLVideoCommonMobExtentionsKt.LJII("album_type", C1695730u7U.LJIJI(aweme15), map15);
                    MLVideoCommonMobExtentionsKt.LJII("aweme_episode_id", C1695730u7U.LJIJJ(aweme15), map15);
                    MLVideoCommonMobExtentionsKt.LJII("aweme_album_id", C1695730u7U.LJIILLIIL(aweme15), map15);
                }
                Aweme aweme16 = aweme;
                if (aweme16 != null) {
                    mixId2 = aweme16.getMixId();
                }
                if (StringExtKt.isNotNullOrEmpty(mixId2)) {
                    Map<String, String> map16 = linkedHashMap;
                    Aweme aweme17 = aweme;
                    if (aweme17 != null && (mixId = aweme17.getMixId()) != null) {
                        str7 = mixId;
                    }
                    MLVideoCommonMobExtentionsKt.LJII("compilation_id", str7, map16);
                }
                return Unit.INSTANCE;
            }
        };
        if (Intrinsics.areEqual(str, "homepage_mediumvideo")) {
            function1.invoke(0);
        } else if (Intrinsics.areEqual(str, "homepage_mediumvideo_detail")) {
            function1.invoke(1);
            return linkedHashMap;
        }
        return linkedHashMap;
    }

    public static final void LJII(String key, String value, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (LJI().contains(key)) {
            map.put(key, value);
        }
    }

    public static final void LIZ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        for (Map.Entry entry : ((LinkedHashMap) LJFF(aweme, str)).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static final void LIZIZ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        Object objValueOf;
        String str2;
        String str3;
        Long lValueOf;
        ChanFeedLiveStruct chanFeedLiveStruct;
        ChanFeedLiveStruct chanFeedLiveStruct2;
        ChanFeedLiveStruct chanFeedLiveStruct3;
        ChanFeedLiveStruct chanFeedLiveStruct4;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (aweme != null && (chanFeedLiveStruct4 = aweme.chanFeedLive) != null) {
            objValueOf = Long.valueOf(chanFeedLiveStruct4.userId);
        } else {
            objValueOf = "";
        }
        eventMapBuilder.appendParam("anchor_id", objValueOf);
        if (aweme != null && (chanFeedLiveStruct3 = aweme.chanFeedLive) != null && chanFeedLiveStruct3.isVs) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilder.appendParam("is_vs", str2);
        if (aweme != null && (chanFeedLiveStruct2 = aweme.chanFeedLive) != null && chanFeedLiveStruct2.hasSubscribed) {
            str3 = "booking";
        } else {
            str3 = "not_booking";
        }
        eventMapBuilder.appendParam("booking_status", str3);
        if (aweme != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null) {
            lValueOf = Long.valueOf(chanFeedLiveStruct.appointmentId);
        } else {
            lValueOf = null;
        }
        eventMapBuilder.appendParam("appointment_id", String.valueOf(lValueOf));
        if (str != null) {
            eventMapBuilder.appendParam("click_type", str);
        }
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, int i, long j, String enterMethod, String cardType) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        eventMapBuilder.appendParam("enter_from_merge", "homepage_mediumvideo");
        eventMapBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilder.appendParam("is_medium_video_page", ProfileManager.VERSION);
        eventMapBuilder.appendParam("data_type", "live");
        eventMapBuilder.appendParam("show_order", String.valueOf(i));
        eventMapBuilder.appendParam("card_type", cardType);
        eventMapBuilder.appendParam("id", String.valueOf(j));
    }
}
