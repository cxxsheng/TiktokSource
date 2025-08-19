package com.ss.android.ugc.aweme.dsp.common.utils;

import X.C0IIE;
import X.C19908312oA;
import X.C2177101A2f;
import X.C2189291AfU;
import X.C2190321Ah9;
import X.C2191621AjF;
import X.C2191661AjJ;
import X.C2193121Alf;
import X.C2193131Alg;
import X.C2196301Aqn;
import X.C2196311Aqo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSubPage;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.base.ResponseStatus;
import com.ss.android.ugc.aweme.miniluna.base.exitreason.ExitReason;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.ShareResultGroup;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaLoggerUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIL(PageContext pageContext) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (pageContext != null) {
            LIZ(eventMapBuilder, C2189291AfU.LIZ(pageContext, DspType.MINI));
        }
        MusicLoggerUtil.LIZLLL(eventMapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mini_sub_player_btn_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniBarGuideBtnShowEvent", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;)V", "0");
    }

    public static void LJIJJLI(PageContext pageContext) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (pageContext != null) {
            LIZ(eventMapBuilder, C2189291AfU.LIZ(pageContext, DspType.MINI));
        }
        MusicLoggerUtil.LIZLLL(eventMapBuilder);
        eventMapBuilder.appendParam("type", "player_vip_guide");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("view_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMinibarBuyVipButtonShow", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;)V", "0");
    }

    public static void LJII(Map extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        for (Map.Entry entry : ((LinkedHashMap) extraInfo).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_order", mapBuilder, "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logCreateOrder", "(Ljava/util/Map;)V", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mini_create_order_monitor", mapBuilder, "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logCreateOrder", "(Ljava/util/Map;)V", "0");
    }

    public static void LJJI(Map extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        for (Map.Entry entry : ((LinkedHashMap) extraInfo).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_log", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logPaymentLog", "(Ljava/util/Map;)V", "0");
    }

    public static void LJJIII(Map extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        for (Map.Entry entry : ((LinkedHashMap) extraInfo).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("validate_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logValidateResult", "(Ljava/util/Map;)V", "0");
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, DiversionEntranceParam diversionEntranceParam) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (diversionEntranceParam != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) diversionEntranceParam.l);
        }
    }

    public static void LIZJ(Map map, PageContext pageContext) {
        DiversionEntranceParam diversionEntranceParam;
        HashMap<String, String> map2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (pageContext != null && (diversionEntranceParam = pageContext.e) != null && (map2 = diversionEntranceParam.l) != null) {
            map.putAll(map2);
        }
    }

    public static void LJJIIJ(MiniLunaCommonParams miniLunaCommonParams, HashMap map) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (miniLunaCommonParams != null) {
            LIZ(eventMapBuilder, miniLunaCommonParams);
        }
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("view_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logViewClick", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJIIJZLJL(MiniLunaCommonParams miniLunaCommonParams, HashMap map) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (miniLunaCommonParams != null) {
            LIZ(eventMapBuilder, miniLunaCommonParams);
        }
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("view_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logViewShow", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZLLL(EventMapBuilder eventMapBuilder, C2193121Alf c2193121Alf) {
        eventMapBuilder.appendParam("from_action", c2193121Alf.LIZ.getFrom());
        eventMapBuilder.appendParam("direct_type", c2193121Alf.LIZIZ.getValue());
        DirectToLunaClickArea directToLunaClickArea = c2193121Alf.LIZJ;
        if (directToLunaClickArea != null) {
            eventMapBuilder.appendParam("click_area", directToLunaClickArea.getValue());
        }
        C2193131Alg c2193131Alg = c2193121Alf.LIZLLL;
        if (c2193131Alg != null) {
            eventMapBuilder.appendParam("group_id", c2193131Alg.LIZ);
            if (Intrinsics.areEqual(c2193131Alg.LIZIZ, NetMediaType.TRACK.getServerValue())) {
                eventMapBuilder.appendParam("meta_song_id", c2193131Alg.LIZ);
            }
            eventMapBuilder.appendParam("media_type", c2193131Alg.LIZIZ);
            eventMapBuilder.appendParam("group_payment_level", c2193131Alg.LIZJ);
            eventMapBuilder.appendParam("is_red_collected", C0IIE.LIZ(c2193131Alg.LIZLLL));
        }
    }

    public static void LJ(EventMapBuilder eventMapBuilder, MiniLunaPageParams miniLunaPageParams) {
        boolean z;
        String miniPage = miniLunaPageParams.getMiniPage();
        if (miniPage.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            eventMapBuilder.appendParam("from_page", miniPage);
        }
        String miniSubPage = miniLunaPageParams.getMiniSubPage();
        if (miniSubPage.length() > 0) {
            eventMapBuilder.appendParam("from_sub_page", miniSubPage);
        }
        String groupId = miniLunaPageParams.getGroupId();
        if (groupId.length() > 0) {
            eventMapBuilder.appendParam("from_group_id", groupId);
        }
        String groupType = miniLunaPageParams.getGroupType();
        if (groupType.length() > 0) {
            eventMapBuilder.appendParam("from_group_type", groupType);
        }
    }

    public static void LJIILIIL(C2196311Aqo c2196311Aqo, PageContext pageContext) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (pageContext != null) {
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContext, DspType.MINI);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, miniLunaCommonParamsLIZ);
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
        if (GuideUseLunaUtils.LJIL(false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        MusicLoggerUtil.LIZIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniGuideDialogShow", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Lcom/ss/android/ugc/aweme/player/player/PageContext;)V", "0");
        guideUseLunaUtils.LJJ();
    }

    public static void LJFF(EventMapBuilder eventMapBuilder, MiniLunaPlayParams playParams) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(playParams, "playParams");
        eventMapBuilder.appendParam("meta_song_id", playParams.getMetaSongId());
        eventMapBuilder.appendParam("music_id", playParams.getMusicId());
        eventMapBuilder.appendParam("copyright_type", playParams.getCopyRightType());
        eventMapBuilder.appendParam("audio_type", playParams.getAudioType());
        eventMapBuilder.appendParam("media_type", playParams.getMediaType());
        eventMapBuilder.appendParam("group_payment_level", playParams.getGroupPaymentType());
        eventMapBuilder.appendParam("is_red_collected", C0IIE.LIZ(playParams.isRedCollected()));
        eventMapBuilder.appendParamIfNotNull("play_action_type", playParams.getPlayActionType());
        eventMapBuilder.appendParam("pre_risk_result", playParams.getPreRiskResult());
        eventMapBuilder.appendParamIfNotNull("play_mode", playParams.getPlayMode());
        eventMapBuilder.appendParam("group_download_level", playParams.getGroupDownloadLevel());
        eventMapBuilder.appendParam("group_playable_level", playParams.getGroupPlayableLevel());
        eventMapBuilder.appendParam("queue_type", playParams.getQueueType());
        eventMapBuilder.appendParam("group_type", playParams.getGroupType());
        List<String> artistId = playParams.getArtistId();
        if (artistId != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(artistId, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(199), 30, null);
        } else {
            strJoinToString$default = null;
        }
        eventMapBuilder.appendParam("artist_id", strJoinToString$default);
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, MiniLunaCommonParams commonParams) {
        String sceneName;
        String page;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        MiniLunaEnterData miniLunaEnterData = commonParams.LIZ;
        if (miniLunaEnterData != null) {
            String str2 = miniLunaEnterData.a;
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilder.appendParam("previous_page", str2);
            EnterMiniMethod enterMiniMethod = miniLunaEnterData.b;
            if (enterMiniMethod != null) {
                eventMapBuilder.appendParam("enter_mini_method", enterMiniMethod.getMethod());
            }
            String str3 = miniLunaEnterData.c;
            if (str3 != null) {
                eventMapBuilder.appendParam("from_meta_song_id", str3);
            }
            String str4 = miniLunaEnterData.d;
            if (str4 != null) {
                eventMapBuilder.appendParam("from_item_id", str4);
            }
        }
        MiniLunaSceneName miniLunaSceneName = commonParams.LIZIZ;
        String page2 = null;
        if (miniLunaSceneName != null) {
            sceneName = miniLunaSceneName.getSceneName();
        } else {
            sceneName = null;
        }
        eventMapBuilder.appendParamIfNotNull("scene_name", sceneName);
        MiniLunaPage miniLunaPage = commonParams.LIZJ;
        if (miniLunaPage != null) {
            page = miniLunaPage.getPage();
        } else {
            page = null;
        }
        eventMapBuilder.appendParamIfNotNull("mini_page", page);
        MiniLunaSubPage miniLunaSubPage = commonParams.LIZLLL;
        if (miniLunaSubPage != null) {
            page2 = miniLunaSubPage.getPage();
        }
        eventMapBuilder.appendParamIfNotNull("mini_sub_page", page2);
        if (C2191621AjF.LIZIZ() != null) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilder.appendParam("is_playing", C0IIE.LIZ(z));
        eventMapBuilder.appendParam("is_background", C0IIE.LIZ(ActivityStack.isAppBackGround()));
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(networkTypeFast, "getNetworkTypeFast(...)");
        switch (C2177101A2f.LIZ[networkTypeFast.ordinal()]) {
            case 1:
            case 2:
            case 3:
                str = "wifi";
                break;
            case 4:
                str = "2g";
                break;
            case 5:
            case 6:
            case 7:
                str = "3g";
                break;
            case 8:
                str = "4g";
                break;
            case 9:
                str = "5g";
                break;
            case 10:
                str = "mobile";
                break;
            case 11:
                str = "none";
                break;
            default:
                str = "unknown";
                break;
        }
        eventMapBuilder.appendParam("network_type", str);
        Lazy<VipRefresher> lazy = VipRefresher.f;
        String strLJI = C2191661AjJ.LIZ().LJI();
        if (strLJI == null) {
            strLJI = VIPStatus.FREE.getStatus();
        }
        eventMapBuilder.appendParam("user_vip_status", strLJI);
        eventMapBuilder.appendParam("is_paying_user", C2190321Ah9.LIZJ(C2191661AjJ.LIZ().LJII()));
        eventMapBuilder.appendParam("user_login_status", C0IIE.LIZ(AccountProxyService.userService().isLogin()));
        eventMapBuilder.appendParam("is_vip", MiniLunaCommonParams.LIZIZ());
        eventMapBuilder.appendParam("has_free_vip", MiniLunaCommonParams.LIZ());
        DspType dspType = commonParams.LJFF;
        if (dspType != null) {
            eventMapBuilder.appendParam("dsp_type", dspType.getType());
        }
        LIZIZ(eventMapBuilder, commonParams.LJ);
        MusicLoggerUtil.LIZLLL(eventMapBuilder);
    }

    public static void LJI(MiniLunaCommonParams commonParams, MiniLunaPlayParams miniLunaPlayParams, HashMap eventParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(eventMapBuilder, commonParams);
        if (miniLunaPlayParams != null) {
            LJFF(eventMapBuilder, miniLunaPlayParams);
        }
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) eventParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_song", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logCancelFavouriteSong", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIIIIZZ(MiniLunaCommonParams commonParams, MiniLunaPlayParams miniLunaPlayParams, HashMap eventParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(eventMapBuilder, commonParams);
        if (miniLunaPlayParams != null) {
            LJFF(eventMapBuilder, miniLunaPlayParams);
        }
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) eventParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_song", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logFavouriteSong", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIILJJIL(String str, String page, String str2) {
        Intrinsics.checkNotNullParameter(page, "page");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("page", page);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        eventMapBuilderNewBuilder.appendParam("is_enter_mini", ProfileManager.VERSION);
        MusicLoggerUtil.LIZLLL(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_to_luna_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaCollectionToLunaClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILL(String str, String page, String str2) {
        Intrinsics.checkNotNullParameter(page, "page");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("page", page);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        MusicLoggerUtil.LIZLLL(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_to_luna_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaCollectionToLunaShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIZILJ(long j, C19908312oA exitInfo, MiniLunaCommonParams commonParams) {
        Intrinsics.checkNotNullParameter(exitInfo, "exitInfo");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("mini_stay_time", j);
        ExitReason exitReason = exitInfo.LIZ;
        if (exitReason != null) {
            exitReason.LIZ(eventMapBuilder);
        }
        MiniLunaPlayParams miniLunaPlayParams = exitInfo.LIZIZ;
        if (miniLunaPlayParams != null) {
            LJFF(eventMapBuilder, miniLunaPlayParams);
        }
        LIZ(eventMapBuilder, commonParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_mini_luna", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaExit", "(JLcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaExitInfo;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;)V", "0");
    }

    public static void LJIJI(MiniLunaCommonParams commonParams, C2193121Alf diversionParams, HashMap map) {
        Intrinsics.checkNotNullParameter(diversionParams, "diversionParams");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZLLL(eventMapBuilder, diversionParams);
        LIZ(eventMapBuilder, commonParams);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniToLunaClickEvent", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaDiversionParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIJJ(MiniLunaCommonParams commonParams, C2193121Alf diversionParams, HashMap map) {
        Intrinsics.checkNotNullParameter(diversionParams, "diversionParams");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZLLL(eventMapBuilder, diversionParams);
        LIZ(eventMapBuilder, commonParams);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mini_to_luna_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniToLunaShowEvent", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaDiversionParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIL(MiniLunaCommonParams commonParams, MiniLunaPageParams miniLunaPageParams, HashMap map) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(eventMapBuilder, commonParams);
        if (miniLunaPageParams != null) {
            LJ(eventMapBuilder, miniLunaPageParams);
        }
        if (map != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("page_status", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logPageStatus", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/external/MiniLunaPageParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIIJ(MiniLunaCommonParams commonParams, MiniLunaPlayParams miniLunaPlayParams, int i, HashMap eventParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(eventMapBuilder, commonParams);
        if (miniLunaPlayParams != null) {
            LJFF(eventMapBuilder, miniLunaPlayParams);
        }
        eventMapBuilder.appendParam("error_code", i);
        eventMapBuilder.appendParam("is_collect_mock", C2190321Ah9.LIZJ(false));
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) eventParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_cancel_collect", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logLunaGroupCancelCollect", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;ILjava/util/HashMap;Z)V", "0");
    }

    public static void LJIIJJI(MiniLunaCommonParams commonParams, MiniLunaPlayParams miniLunaPlayParams, int i, HashMap eventParams) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(eventMapBuilder, commonParams);
        if (miniLunaPlayParams != null) {
            LJFF(eventMapBuilder, miniLunaPlayParams);
        }
        eventMapBuilder.appendParam("error_code", i);
        eventMapBuilder.appendParam("is_collect_mock", C2190321Ah9.LIZJ(false));
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) eventParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_collect", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logLunaGroupCollect", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;ILjava/util/HashMap;Z)V", "0");
    }

    public static void LJJ(long j, MiniLunaCommonParams commonParams, MiniLunaPageParams miniLunaPageParams, HashMap map) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("stay_time", j);
        LIZ(eventMapBuilder, commonParams);
        if (miniLunaPageParams != null) {
            LJ(eventMapBuilder, miniLunaPageParams);
        }
        if (map != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mini_stay_page", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logPageStay", "(JLcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/external/MiniLunaPageParams;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIIIZ(String status, ShareResultGroup shareResultGroup, MiniLunaCommonParams miniLunaCommonParams, MiniLunaPlayParams miniLunaPlayParams) {
        String teaName;
        Intrinsics.checkNotNullParameter(status, "status");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("status", status);
        eventMapBuilder.appendParam("type", "share_platform_icon");
        eventMapBuilder.appendParam("sub_type", "share_panel");
        String musicId = null;
        if (shareResultGroup != null) {
            teaName = shareResultGroup.getTeaName();
        } else {
            teaName = null;
        }
        eventMapBuilder.appendParam("share_platform", teaName);
        if (miniLunaPlayParams != null) {
            musicId = miniLunaPlayParams.getMusicId();
        }
        eventMapBuilder.appendParam("group_id", musicId);
        if (miniLunaCommonParams != null) {
            LIZ(eventMapBuilder, miniLunaCommonParams);
        }
        if (miniLunaPlayParams != null) {
            LJFF(eventMapBuilder, miniLunaPlayParams);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_share", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logGroupShare", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/minilunaplayer/views/infos/share/ShareResultGroup;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;)V", "0");
    }

    public static void LJJIFFI(String userId, String playlistId, int i, String subPlayListType, MiniLunaCommonParams commonParams) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(subPlayListType, "subPlayListType");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("from_group_type", "user");
        eventMapBuilder.appendParam("from_group_id", userId);
        eventMapBuilder.appendParam("group_type", "playlist");
        eventMapBuilder.appendParam("group_sub_type", subPlayListType);
        eventMapBuilder.appendParam("group_id", playlistId);
        eventMapBuilder.appendParam("position", "list");
        eventMapBuilder.appendParam("rank", i);
        LIZ(eventMapBuilder, commonParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logPlaylistClick", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;)V", "0");
    }

    public static void LJIILLIIL(String playlistId, boolean z, ResponseStatus status, int i, MiniLunaCommonParams commonParams, int i2) {
        String str;
        if ((i2 & 1) != 0) {
            playlistId = "";
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_type", "playlist");
        eventMapBuilder.appendParam("group_id", playlistId);
        eventMapBuilder.appendParam("status", status.getValue());
        if (z) {
            str = "private";
        } else {
            str = "public";
        }
        eventMapBuilder.appendParam("playlist_type", str);
        eventMapBuilder.appendParam("error_code", i);
        LIZ(eventMapBuilder, commonParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_playlist", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaCreatePlaylist", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/miniluna/base/ResponseStatus;ILcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;)V", "0");
    }

    public static void LJIJ(String groupId, boolean z, String toGroupId, AddToPlaylistFromList addToPlaylistFromList, String str, MiniLunaCommonParams commonParams) {
        String from;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(toGroupId, "toGroupId");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("group_type", "track");
        eventMapBuilderNewBuilder.appendParam("status", C0IIE.LIZIZ(z));
        eventMapBuilderNewBuilder.appendParam("to_group_id", toGroupId);
        eventMapBuilderNewBuilder.appendParam("to_group_type", "playlist");
        if (addToPlaylistFromList == null || (from = addToPlaylistFromList.getFrom()) == null) {
            from = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_list", from);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("search_id", str);
            eventMapBuilderNewBuilder.appendParam("search_session_id", str);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, commonParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_to_playlist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaPlaylistAddSong", "(Ljava/lang/String;ZLjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/common/utils/AddToPlaylistFromList;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;)V", "0");
    }

    public static void LJJII(String playlistId, String groupType, String mediaType, String mediaId, int i, MiniLunaCommonParams commonParams) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("from_group_type", "playlist");
        eventMapBuilder.appendParam("from_group_id", playlistId);
        eventMapBuilder.appendParam("group_type", groupType);
        eventMapBuilder.appendParam("media_type", mediaType);
        eventMapBuilder.appendParam("group_id", mediaId);
        eventMapBuilder.appendParam("position", "list");
        eventMapBuilder.appendParam("rank", i);
        LIZ(eventMapBuilder, commonParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logPlaylistSongClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;)V", "0");
    }
}
