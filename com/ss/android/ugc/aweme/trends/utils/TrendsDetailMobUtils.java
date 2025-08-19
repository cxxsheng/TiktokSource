package com.ss.android.ugc.aweme.trends.utils;

import X.C0G0D;
import X.C1335290kk8;
import X.C1335420kkL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;
import com.ss.android.ugc.aweme.music.model.LunaAuthorStruct;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.android.ugc.aweme.trends.model.TrendsDetailAwemeModel;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TrendsDetailMobUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(519));
    public static final List<Integer> LIZIZ = new ArrayList();
    public static final List<List<String>> LIZJ = new ArrayList();

    public static IAVMobService LIZIZ() {
        return (IAVMobService) LIZ.getValue();
    }

    public static String LIZ(TrendsDetailActivityPageData trendsDetailActivityPageData) {
        if (trendsDetailActivityPageData != null && trendsDetailActivityPageData.isFromFlashMob()) {
            return "flash_mob_detail";
        }
        return "single_song";
    }

    public static boolean LJIIIIZZ(UnifiedMusicGroupStruct unifiedMusicGroupStruct) {
        Intrinsics.checkNotNullParameter(unifiedMusicGroupStruct, "<this>");
        if (unifiedMusicGroupStruct.ugId == 0 && unifiedMusicGroupStruct.majorUgId == 0 && unifiedMusicGroupStruct.minorUgId == 0) {
            return false;
        }
        return true;
    }

    public static String LIZJ(TrendsInfo trendsInfo) {
        List<Music> list = trendsInfo.trendsMusicInfo;
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null && list.size() > 0) {
            Iterator<Music> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next().getId());
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        Music music = aweme.getMusic();
        if (music != null && music.musicDiversion != null) {
            return "qishui";
        }
        UnifiedMusicGroupStruct unifiedMusicGroupStruct = aweme.unifiedMusicGroup;
        if (unifiedMusicGroupStruct != null && Long.valueOf(unifiedMusicGroupStruct.songId) != null) {
            UnifiedMusicGroupStruct unifiedMusicGroupStruct2 = aweme.unifiedMusicGroup;
            if (unifiedMusicGroupStruct2 != null && unifiedMusicGroupStruct2.songId == 0) {
                return "ugc";
            }
            return "meta_song";
        }
        return "ugc";
    }

    public static TrendsType LJ(TrendsInfo trendsInfo) {
        Intrinsics.checkNotNullParameter(trendsInfo, "<this>");
        if (trendsInfo.id != 0) {
            return TrendsType.HOT;
        }
        String str = trendsInfo.flashMobId;
        if (str != null && str.length() != 0) {
            return TrendsType.FLASH;
        }
        if (trendsInfo.ugId == 0 && trendsInfo.majorUgId == 0 && trendsInfo.minorUgId == 0) {
            if (trendsInfo.musicId != 0) {
                return TrendsType.MUSIC;
            }
            return null;
        }
        return TrendsType.UGID;
    }

    public static String LJI(TrendsInfo trendsInfo) {
        if (trendsInfo == null) {
            return "music_id";
        }
        if (trendsInfo.id != 0) {
            return "hot";
        }
        String str = trendsInfo.flashMobId;
        if (str != null && str.length() > 0) {
            return "ugc_flash";
        }
        if (trendsInfo.ugId == 0 && trendsInfo.majorUgId == 0 && trendsInfo.minorUgId == 0) {
            return "music_id";
        }
        return "ugid";
    }

    public static boolean LJII(TrendCollectInfoStruct trendCollectInfoStruct) {
        Long majorUgId;
        Long minorUgId;
        Long ugId = trendCollectInfoStruct.getUgId();
        if (ugId != null && ugId.longValue() == 0 && (majorUgId = trendCollectInfoStruct.getMajorUgId()) != null && majorUgId.longValue() == 0 && (minorUgId = trendCollectInfoStruct.getMinorUgId()) != null && minorUgId.longValue() == 0) {
            return false;
        }
        return true;
    }

    public static String LJFF(Aweme aweme) {
        Long lValueOf;
        String str;
        Boolean boolValueOf;
        Music music;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        InteractStickerStruct flashMobSticker;
        FlashMobInfoStruct flashMobInfoStruct;
        List<TrendsInfo> list;
        TrendsInfo trendsInfo;
        String mid = null;
        if (aweme != null && (list = aweme.trendsInfos) != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            lValueOf = Long.valueOf(trendsInfo.id);
        } else {
            lValueOf = null;
        }
        if (C0G0D.LJII(lValueOf) != 0) {
            return "hot";
        }
        if (aweme != null && (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme)) != null && (flashMobInfoStruct = flashMobSticker.flashMobInfo) != null) {
            str = flashMobInfoStruct.id;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            return "ugc_flash";
        }
        if (aweme != null && (unifiedMusicGroupStruct = aweme.unifiedMusicGroup) != null) {
            boolValueOf = Boolean.valueOf(LJIIIIZZ(unifiedMusicGroupStruct));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            return "ugid";
        }
        if (aweme != null && (music = aweme.getMusic()) != null) {
            mid = music.getMid();
        }
        if (StringExtKt.isNotNullOrEmpty(mid)) {
            return "music_id";
        }
        return "";
    }

    public static void LJIIL(C1335290kk8 c1335290kk8, boolean z) {
        String str;
        String strLIZJ;
        String strLIZIZ;
        String strLIZLLL;
        String strLJ;
        IAVMobService iAVMobServiceLIZIZ = LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            if (z) {
                str = "click_topic_list_tag";
            } else {
                str = "show_topic_list_tag";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Integer numLIZ = null;
            if (c1335290kk8 != null) {
                strLIZJ = c1335290kk8.LIZJ();
            } else {
                strLIZJ = null;
            }
            eventMapBuilderNewBuilder.appendParam("trending_topic_id", strLIZJ);
            if (c1335290kk8 != null) {
                strLIZIZ = c1335290kk8.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            eventMapBuilderNewBuilder.appendParam("topic_type", strLIZIZ);
            if (c1335290kk8 != null) {
                strLIZLLL = c1335290kk8.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_id", strLIZLLL);
            if (c1335290kk8 != null) {
                strLJ = c1335290kk8.LJ();
            } else {
                strLJ = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_name", strLJ);
            if (c1335290kk8 != null) {
                numLIZ = c1335290kk8.LIZ();
            }
            eventMapBuilderNewBuilder.appendParam("rank", numLIZ);
            iAVMobServiceLIZIZ.onEventV3(str, eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJIJ(Music music, TrendsDetailActivityPageData trendsDetailActivityPageData, String actionType) {
        String str;
        String mid;
        Map<String, String> mobParam;
        String str2;
        Map<String, String> mobParam2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        IAVMobService iAVMobServiceLIZIZ = LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str3 = "";
            if (trendsDetailActivityPageData == null || (mobParam2 = trendsDetailActivityPageData.getMobParam()) == null || (str = mobParam2.get("previous_page")) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str);
            eventMapBuilderNewBuilder.appendParam("action_type", actionType);
            if (music == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            eventMapBuilderNewBuilder.appendParam("music_id", mid);
            if (trendsDetailActivityPageData != null && (mobParam = trendsDetailActivityPageData.getMobParam()) != null && (str2 = mobParam.get("extra_music_from")) != null) {
                str3 = str2;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            iAVMobServiceLIZIZ.onEventV3("user_music_failed", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJIIJJI(TrendsDetailActivityPageData trendsDetailActivityPageData, long j, int i) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        String str;
        String str2;
        String str3;
        TrendsInfo trendsInfo;
        TrendsInfo trendsInfo2;
        TrendsInfo trendsInfo3;
        TrendsInfo trendsInfo4;
        TrendsInfo trendsInfo5;
        TrendsInfo trendsInfo6;
        IAVMobService iAVMobServiceLIZIZ = LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("resource_type", "trends_detail_request");
            TrendsInfo trendsInfo7 = null;
            if (trendsDetailActivityPageData != null && (trendsInfo6 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                lValueOf = Long.valueOf(trendsInfo6.musicId);
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
            if (trendsDetailActivityPageData != null && (trendsInfo5 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                lValueOf2 = Long.valueOf(trendsInfo5.ugId);
            } else {
                lValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("ugid", lValueOf2);
            if (trendsDetailActivityPageData != null && (trendsInfo4 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                lValueOf3 = Long.valueOf(trendsInfo4.id);
            } else {
                lValueOf3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_id", lValueOf3);
            if (trendsDetailActivityPageData != null && (trendsInfo3 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                str = trendsInfo3.title;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_name", str);
            if (trendsDetailActivityPageData != null && (trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                str2 = trendsInfo2.flashMobId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_id", str2);
            if (trendsDetailActivityPageData != null && (trendsInfo = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                str3 = trendsInfo.flashMobTitle;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_title", str3);
            if (trendsDetailActivityPageData != null) {
                trendsInfo7 = trendsDetailActivityPageData.getTrendsInfo();
            }
            eventMapBuilderNewBuilder.appendParam("trends_type", LJI(trendsInfo7));
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("status", i);
            iAVMobServiceLIZIZ.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJIILJJIL(C1335420kkL collectData, long j, int i) {
        String musicId;
        Long ugId;
        String trendsId;
        String title;
        String flashMobId;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        TrendCollectInfoStruct trendCollectInfoStruct = collectData.LIZJ;
        IAVMobService iAVMobServiceLIZIZ = LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String flashMobTitle = null;
            if (trendCollectInfoStruct != null) {
                musicId = trendCollectInfoStruct.getMusicId();
            } else {
                musicId = null;
            }
            String str = "music_id";
            eventMapBuilderNewBuilder.appendParam("music_id", musicId);
            if (trendCollectInfoStruct != null) {
                ugId = trendCollectInfoStruct.getUgId();
            } else {
                ugId = null;
            }
            eventMapBuilderNewBuilder.appendParam("ugid", ugId);
            if (trendCollectInfoStruct != null) {
                trendsId = trendCollectInfoStruct.getTrendsId();
            } else {
                trendsId = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_id", trendsId);
            if (trendCollectInfoStruct != null) {
                title = trendCollectInfoStruct.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_name", title);
            if (trendCollectInfoStruct != null) {
                flashMobId = trendCollectInfoStruct.getFlashMobId();
            } else {
                flashMobId = null;
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_id", flashMobId);
            if (trendCollectInfoStruct != null) {
                flashMobTitle = trendCollectInfoStruct.getFlashMobTitle();
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_title", flashMobTitle);
            int i2 = 0;
            if (trendCollectInfoStruct != null) {
                String trendsId2 = trendCollectInfoStruct.getTrendsId();
                if (trendsId2 != null && trendsId2.length() > 0) {
                    str = "hot";
                } else {
                    String flashMobId2 = trendCollectInfoStruct.getFlashMobId();
                    if (flashMobId2 != null && flashMobId2.length() > 0) {
                        str = "ugc_flash";
                    } else if (LJII(trendCollectInfoStruct)) {
                        str = "ugid";
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("trends_type", str);
            eventMapBuilderNewBuilder.appendParam("material_type", "trends");
            eventMapBuilderNewBuilder.appendParam("from_detail_page", "trends_detail_page");
            if (collectData.LIZIZ == FlashMobCollectStatus.COLLECTED) {
                i2 = 1;
            }
            eventMapBuilderNewBuilder.appendParam("to_collect", i2);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("success", i);
            iAVMobServiceLIZIZ.onEventV3("tool_performance_detail_page_collect", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJIIZILJ(Music music, TrendsDetailActivityPageData trendsDetailActivityPageData, String str) {
        String mid;
        String ownerId;
        String songId;
        String author;
        String awemeId;
        Boolean boolValueOf;
        String str2;
        TrendsInfo trendsInfo;
        Map<String, String> mobParam;
        String str3;
        MusicDiversion musicDiversion;
        MusicDiversion musicDiversion2;
        MatchedSongStruct matchedSongStructValid;
        LunaAuthorStruct lunaAuthorInfo;
        MusicDiversion musicDiversion3;
        MatchedSongStruct matchedSongStructValid2;
        IAVMobService iAVMobServiceLIZIZ = LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str4 = "";
            if (music == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            String strLJI = "music_id";
            eventMapBuilderNewBuilder.appendParam("music_id", mid);
            if (music == null || (ownerId = music.getOwnerId()) == null) {
                ownerId = "";
            }
            eventMapBuilderNewBuilder.appendParam("music_author_id", ownerId);
            MusicDiversion musicDiversion4 = null;
            if (music == null || (((musicDiversion3 = music.musicDiversion) == null || (songId = musicDiversion3.getLunaSongId()) == null) && ((matchedSongStructValid2 = music.getMatchedSongStructValid()) == null || (songId = matchedSongStructValid2.getSongId()) == null))) {
                songId = "";
            }
            eventMapBuilderNewBuilder.appendParam("meta_song_id", songId);
            if (music == null || (((musicDiversion2 = music.musicDiversion) == null || (lunaAuthorInfo = musicDiversion2.getLunaAuthorInfo()) == null || (author = lunaAuthorInfo.getAuthorUid()) == null) && ((matchedSongStructValid = music.getMatchedSongStructValid()) == null || (author = matchedSongStructValid.getAuthor()) == null))) {
                author = "";
            }
            eventMapBuilderNewBuilder.appendParam("meta_song_author_id", author);
            if (trendsDetailActivityPageData == null || (awemeId = trendsDetailActivityPageData.getAwemeId()) == null) {
                awemeId = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", awemeId);
            if (music != null && (musicDiversion = music.musicDiversion) != null) {
                boolValueOf = Boolean.valueOf(musicDiversion.isSameMusic());
            } else {
                boolValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_same", boolValueOf);
            if (music != null) {
                musicDiversion4 = music.musicDiversion;
            }
            String str5 = "0";
            if (musicDiversion4 == null) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_matched_song", str2);
            if (music == null || music.musicDiversion == null) {
                str5 = "2";
            }
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str5);
            if (trendsDetailActivityPageData != null && (mobParam = trendsDetailActivityPageData.getMobParam()) != null && (str3 = mobParam.get("enter_method")) != null) {
                str4 = str3;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str4);
            if (trendsDetailActivityPageData != null && (trendsInfo = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                strLJI = LJI(trendsInfo);
            }
            eventMapBuilderNewBuilder.appendParam("trends_type", strLJI);
            eventMapBuilderNewBuilder.appendParam("click_area", str);
            iAVMobServiceLIZIZ.onEventV3("trends_page_maininfo_click", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJIIIZ(String eventName, String enterFrom, String collectType, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(collectType, "collectType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("collect_type", collectType);
        eventMapBuilderNewBuilder.appendParam("toast_type", "favourite");
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils", "com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils", "mobFavoriteNotice", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LJIILLIIL(String str, TrendsDetailActivityPageData trendsDetailActivityPageData, TrendsDetailAwemeModel trendsDetailAwemeModel, int i) {
        IAVMobService iAVMobServiceLIZIZ;
        Long lValueOf;
        Aweme aweme = trendsDetailAwemeModel.LIZ.getAweme();
        if (aweme != null && (iAVMobServiceLIZIZ = LIZIZ()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("from_group_id", trendsDetailActivityPageData.getAwemeId());
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Music music = aweme.getMusic();
            if (music != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
            eventMapBuilderNewBuilder.appendParam("rank", i + 1);
            TrendsInfo trendsInfo = trendsDetailActivityPageData.getTrendsInfo();
            if (trendsInfo != null) {
                eventMapBuilderNewBuilder.appendParam("trends_id", trendsInfo.id);
                eventMapBuilderNewBuilder.appendParam("trends_name", trendsInfo.title);
            }
            CommonUtilsKt.LIZIZ(eventMapBuilderNewBuilder, (JSONObject) trendsDetailAwemeModel.LIZJ.getValue());
            iAVMobServiceLIZIZ.onEventV3(str, eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJIILL(TrendsInfo trendsInfo, long j, int i, int i2) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        String str;
        String str2;
        IAVMobService iAVMobServiceLIZIZ = LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str3 = null;
            if (trendsInfo != null) {
                lValueOf = Long.valueOf(trendsInfo.musicId);
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
            if (trendsInfo != null) {
                lValueOf2 = Long.valueOf(trendsInfo.ugId);
            } else {
                lValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("ugid", lValueOf2);
            if (trendsInfo != null) {
                lValueOf3 = Long.valueOf(trendsInfo.id);
            } else {
                lValueOf3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_id", lValueOf3);
            if (trendsInfo != null) {
                str = trendsInfo.title;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_name", str);
            if (trendsInfo != null) {
                str2 = trendsInfo.flashMobId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_id", str2);
            if (trendsInfo != null) {
                str3 = trendsInfo.flashMobTitle;
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_title", str3);
            eventMapBuilderNewBuilder.appendParam("trends_type", LJI(trendsInfo));
            eventMapBuilderNewBuilder.appendParam("material_type", "music");
            eventMapBuilderNewBuilder.appendParam("from_detail_page", "trends_detail_page");
            eventMapBuilderNewBuilder.appendParam("to_collect", i2);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("success", i);
            iAVMobServiceLIZIZ.onEventV3("tool_performance_detail_page_collect", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJIILIIL(String resourceType, TrendsDetailActivityPageData trendsDetailActivityPageData, long j, Integer num, Integer num2, int i) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        String str;
        String str2;
        String str3;
        TrendsInfo trendsInfo;
        TrendsInfo trendsInfo2;
        TrendsInfo trendsInfo3;
        TrendsInfo trendsInfo4;
        TrendsInfo trendsInfo5;
        TrendsInfo trendsInfo6;
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        IAVMobService iAVMobServiceLIZIZ = LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("resource_type", resourceType);
            TrendsInfo trendsInfo7 = null;
            if (trendsDetailActivityPageData != null && (trendsInfo6 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                lValueOf = Long.valueOf(trendsInfo6.musicId);
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
            if (trendsDetailActivityPageData != null && (trendsInfo5 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                lValueOf2 = Long.valueOf(trendsInfo5.ugId);
            } else {
                lValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("ugid", lValueOf2);
            if (trendsDetailActivityPageData != null && (trendsInfo4 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                lValueOf3 = Long.valueOf(trendsInfo4.id);
            } else {
                lValueOf3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_id", lValueOf3);
            if (trendsDetailActivityPageData != null && (trendsInfo3 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                str = trendsInfo3.title;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("trends_name", str);
            if (trendsDetailActivityPageData != null && (trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                str2 = trendsInfo2.flashMobId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_id", str2);
            if (trendsDetailActivityPageData != null && (trendsInfo = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                str3 = trendsInfo.flashMobTitle;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_title", str3);
            if (trendsDetailActivityPageData != null) {
                trendsInfo7 = trendsDetailActivityPageData.getTrendsInfo();
            }
            eventMapBuilderNewBuilder.appendParam("trends_type", LJI(trendsInfo7));
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("status", num);
            int iIntValue = 0;
            int i2 = 1;
            if (i != 1) {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_initial", i2);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            eventMapBuilderNewBuilder.appendParam("current_fetch_aweme_count", iIntValue);
            eventMapBuilderNewBuilder.appendParam("current_fetch_number", i);
            iAVMobServiceLIZIZ.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(java.lang.String r17, com.ss.ugc.aweme.TrendsInfo r18, com.ss.ugc.aweme.TrendsMaterial r19, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r20, java.lang.Integer r21, java.util.Map r22) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LJIIJ(java.lang.String, com.ss.ugc.aweme.TrendsInfo, com.ss.ugc.aweme.TrendsMaterial, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData, java.lang.Integer, java.util.Map):void");
    }
}
