package com.bytedance.android.livesdkapi.feed;

import X.BinderC280170Ark;
import X.C276370Alc;
import X.C283020AwL;
import X.C444270HNm;
import X.C445490HSe;
import X.C930870aDq;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.livesdkapi.LiveSdkApiForSaaS;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.PicoInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MatchDrawer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ArgumentsBuilder {
    public static int LJ(Room room) {
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        if (room == null || (episodeExtraInfo = room.episodeExtra) == null || (episodeMod = episodeExtraInfo.episodeMod) == null) {
            return 1;
        }
        int i = episodeMod.episodeStage;
        if (i == 1) {
            return 14;
        }
        if (i != 2) {
            return 1;
        }
        return 15;
    }

    public static Bundle LIZJ(Room room) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        List<Long> list;
        Boolean bool;
        String strOptString;
        String str2;
        boolean z4;
        boolean z5;
        int iLJ = LJ(room);
        Bundle bundle = new Bundle();
        if (room != null) {
            bundle.putLong("live.intent.extra.ITEM_ID", room.getId());
            bundle.putInt("live.intent.extra.ITEM_TYPE", iLJ);
            bundle.putLong("live.intent.extra.ROOM_ID", room.getId());
            PicoInfo picoInfo = room.picoInfo;
            if (picoInfo != null) {
                bundle.putString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(picoInfo.toJsonObj()));
            }
            boolean z6 = false;
            if (iLJ != 15 && iLJ != 14) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                ImageModel imageModel = room.background;
                if (imageModel != null && imageModel.getUrls() != null) {
                    bundle.putStringArrayList("live.intent.extra.BG_URLS", new ArrayList<>(room.background.getUrls()));
                }
            } else {
                if (room.getOwner() != null && room.getOwner().getAvatarThumb() != null && room.getOwner().getAvatarThumb().getUrls() != null) {
                    bundle.putStringArrayList("live.intent.extra.BG_URLS", new ArrayList<>(room.getOwner().getAvatarThumb().getUrls()));
                }
                if (room.getAppearance() != null && room.getAppearance().getBlurImage() != null && room.getAppearance().getBlurImage().getUrls() != null) {
                    bundle.putStringArrayList("live.intent.extra.SERVER_BG_URLS", new ArrayList<>(room.getAppearance().getBlurImage().getUrls()));
                }
                if (room.isGameRoom() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bundle.putBoolean("live.intent.extra.is_game_live", z2);
                if (room.getLinkMap() != null && room.voiceLiveTheme != null) {
                    boolean zContainsKey = room.getLinkMap().containsKey(String.valueOf(9));
                    if (room.voiceLiveTheme.imageType == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bundle.putBoolean("live.intent.extra.IS_KTV", zContainsKey);
                    bundle.putBoolean("live.intent.extra.IS_FORCE", z3);
                    if (room.voiceLiveTheme.staticBackground != null) {
                        bundle.putStringArrayList("live.intent.extra.AUDIO_BG_URLS", new ArrayList<>(room.voiceLiveTheme.staticBackground.getUrls()));
                    }
                }
            }
            bundle.putString("live.intent.extra.REQUEST_ID", room.getRequestId());
            bundle.putString("live.intent.extra.LOG_PB", room.getLog_pb());
            bundle.putString("live.intent.extra.SOURCE_EXTRA", room.getSourceType());
            if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService().roomService() != null && TTLiveService.getLiveService().roomService().getCurrentRoom() != null) {
                Room currentRoom = TTLiveService.getLiveService().roomService().getCurrentRoom();
                bundle.putLong("live.intent.extra.USER_FROM", currentRoom.getUserFrom());
                bundle.putBoolean("live.intent.extra.IS_THIRD_PARTY", currentRoom.isThirdParty);
            }
            bundle.putString("live.intent.extra.ROOM_LABELS", room.getLabels());
            if (!room.hasMicRoomField()) {
                bundle.putString("live.intent.extra.PULL_STREAM_URL", room.buildPullUrl());
                bundle.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
                if (room.getCompoundStreamData() != null) {
                    C276370Alc.LJ(bundle, room.getCompoundStreamData());
                } else {
                    String multiStreamData = room.getMultiStreamData();
                    LiveSdkApiForSaaS.Companion.getClass();
                    C276370Alc.LJ(bundle, C444270HNm.LIZ(multiStreamData, new LiveSdkApiForSaaS().getSecKey()));
                }
                bundle.putInt("live.intent.extra.VR_ROOM_TYPE", room.getVRType());
                if (room.getStreamUrl() != null) {
                    C276370Alc.LIZLLL(bundle, room.getStreamUrl());
                }
                bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", C283020AwL.LIZ(room));
                PaidLiveData paidLiveData = room.paidLiveData;
                if (paidLiveData != null) {
                    if (paidLiveData.paidType == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    bundle.putBoolean("paid_room", z4);
                    bundle.putBoolean("subscribe_room", room.isPaidSubscribeRoom());
                    if (room.paidLiveData.viewRight == 1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bundle.putBoolean("watch_paidlive_status", z5);
                    if (room.paidLiveData.getSubscribeRoomWatchStatus() != null) {
                        bundle.putString("watch_member_live_status", room.paidLiveData.getSubscribeRoomWatchStatus());
                    }
                }
                if (room.getStreamUrl() != null && !TextUtils.isEmpty(room.getStreamUrl().getDefaultDefinition())) {
                    bundle.putString("live.intent.extra.STREAM_DEFAULT_DEFINITION", room.getStreamUrl().getDefaultDefinition());
                }
            }
            bundle.putBoolean("live.intent.extra.EXTRA_LIVE_IS_SCREEN_SHOT", room.isScreenshot);
            bundle.putBoolean("live.intent.extra.EXTRA_LIVE_IS_THIRD_PARTY", room.isThirdParty);
            StreamUrlExtra.SrConfig srConfig = room.getStreamUrlExtraSafely().getSrConfig();
            if (srConfig != null) {
                bundle.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ENABLED", srConfig.isEnabled());
                bundle.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ANTI_ALIAS", srConfig.isAntiAlias());
                bundle.putInt("live.intent.extra.EXTRA_STREAM_SR_STRENGTH", srConfig.getStrength());
            }
            if (room.getOwner() != null && !TextUtils.isEmpty(room.getOwner().getRealNickName())) {
                bundle.putString("extra_live_nick_name", room.getOwner().getRealNickName());
            }
            bundle.putInt("live.intent.extra.STREAM_TYPE", room.getStreamType().ordinal());
            bundle.putString("live.intent.extra.PRIVATE_INFO", room.getPrivateInfo());
            bundle.putString("anchor_id", room.getOwnerUserIdString());
            String str3 = "0";
            if (room.getOwner() != null && room.getOwner().getFollowInfo() != null) {
                if (!room.getOwner().isFollowing()) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                bundle.putString("is_fans", str2);
            }
            try {
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("ec_live_enable_pass_through_address_sdk", Boolean.TRUE)) != null && bool.booleanValue()) {
                    ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                    JSONObject jSONObjectOrNull = utils.toJSONObjectOrNull(room.itemExplicitInfo);
                    if (jSONObjectOrNull == null) {
                        strOptString = null;
                    } else {
                        strOptString = jSONObjectOrNull.optString("hourly_arrived_live_info");
                    }
                    JSONObject jSONObjectOrNull2 = utils.toJSONObjectOrNull(strOptString);
                    if (jSONObjectOrNull2 != null) {
                        JSONObject jSONObjectOrNull3 = utils.toJSONObjectOrNull(bundle.getString("ecom_live_params"));
                        if (jSONObjectOrNull3 == null) {
                            jSONObjectOrNull3 = new JSONObject();
                        }
                        String strOptString2 = jSONObjectOrNull2.optString("store_id");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            jSONObjectOrNull3.put("store_id", strOptString2);
                        }
                        String strOptString3 = jSONObjectOrNull2.optString("receive_address_id");
                        int iOptInt = jSONObjectOrNull2.optInt("address_type", -1);
                        String strOptString4 = jSONObjectOrNull2.optString("address_strategy_type");
                        if (!TextUtils.isEmpty(strOptString3)) {
                            jSONObjectOrNull3.put("receive_address_id", strOptString3);
                            jSONObjectOrNull3.put("address_type", iOptInt);
                            jSONObjectOrNull3.put("address_strategy_type", strOptString4);
                        }
                        bundle.putString("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull3));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.f.arg3", "buroarg", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZLLL(bundle, room);
            Map<String, Long> map = room.linkMap;
            if (map != null && !map.isEmpty()) {
                Map<String, Long> map2 = room.linkMap;
                if (map2.containsKey(String.valueOf(1))) {
                    bundle.putInt("extra_live_room_rev_link_scene", 1);
                    if (room.getLinkMicInfo() != null && room.getLinkMicInfo().battleSetting != null && room.getLinkMicInfo().battleSetting.battleId > 0 && room.getLinkMicInfo().battleSetting.finished == 0) {
                        bundle.putInt("extra_live_room_pk_state", 1);
                    }
                } else if (map2.containsKey(String.valueOf(7))) {
                    bundle.putInt("extra_live_room_rev_link_scene", 7);
                    LinkerDetail linkerDetail = room.linkerDetail;
                    if (linkerDetail != null && (list = linkerDetail.playModes) != null && list.contains(3L)) {
                        bundle.putInt("extra_live_room_pk_state", 1);
                    }
                }
                bundle.putLong("extra_build_args_timestamp", System.currentTimeMillis());
            }
            if (room.isMergeVSRoom()) {
                LiveVSLog.p.getClass();
                bundle.putParcelable("live.intent.extra.VS_LOG_EXTRA", C930870aDq.LIZIZ(room));
            }
            LiveCoreSDKData.Extension extension = room.getExtension();
            if (extension != null) {
                if (room.getCompoundSceneType() == 2) {
                    z6 = true;
                }
                if (z6) {
                    if (extension.displayMode == 1) {
                        str = "live_streaming_personal_priority";
                    } else {
                        str = "live_streaming_priority";
                    }
                    bundle.putString("streaming_layout", str);
                    CommentaryRoomInfo commentaryRoomInfo = room.commentaryRoomInfo;
                    if (commentaryRoomInfo != null) {
                        bundle.putString("to_anchor_id", commentaryRoomInfo.getUserIdStr());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(room.commentaryRoomInfo.roomId);
                        sb.append("");
                        bundle.putString("to_room_id", StringBuilderCache.release(sb));
                        bundle.putString("to_room_name", room.commentaryRoomInfo.title);
                    }
                    str3 = ProfileManager.VERSION;
                }
                bundle.putString("is_live_streaming", str3);
            } else {
                bundle.putString("is_live_streaming", "0");
                return bundle;
            }
        }
        return bundle;
    }

    public static void buildCustomizeAudioRoomArgs(IRoom iRoom, Bundle bundle) {
        boolean z;
        if (iRoom != null && bundle != null) {
            if (iRoom.getBasisRoomData() != null && iRoom.getBasisRoomData().isCustomizeAudioRoom().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("live.intent.extra.IS_CUSTOMIZE_AUDIO_ROOM", z);
        }
    }

    public static void LIZLLL(Bundle bundle, Room room) {
        int i;
        if (room == null) {
            return;
        }
        LinkerDetail linkerDetail = room.linkerDetail;
        if (linkerDetail != null) {
            i = linkerDetail.uiLayout;
        } else {
            linkerDetail = null;
            i = 0;
        }
        Map<String, Long> map = room.linkMap;
        if (map != null && map.size() == 1) {
            if (map.containsKey(String.valueOf(8))) {
                bundle.putString("extra_live_room_linker_map", "video_talk_room");
            } else if (map.containsKey(String.valueOf(12))) {
                bundle.putString("extra_live_room_linker_map", "equal_talk_room");
            }
        }
        buildCustomizeAudioRoomArgs(room, bundle);
        bundle.putInt("extra_live_room_ui_layout", i);
        C445490HSe.LIZIZ(bundle, "extra_live_room_linker_detail", new BinderC280170Ark(linkerDetail));
    }

    public static Bundle LIZ(Bundle bundle, Episode episode) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("live.intent.extra.ITEM_ID", episode.getIdExt());
        bundle3.putLong("live.intent.extra.VS_EPISODE_ID", episode.getIdExt());
        bundle3.putString("live.intent.extra.VS_SEASON_ID", episode.seasonId);
        bundle3.putLong("live.intent.extra.ROOM_ID", episode.roomId);
        bundle3.putLong("live.intent.extra.VS_EPISODE_ID", episode.getIdExt());
        if (episode.getOwner() != null) {
            bundle3.putString("anchor_id", episode.getOwner().getIdString());
        }
        bundle3.putString("live.intent.extra.EPISODE_GROUP_ID", episode.itemId);
        bundle3.putInt("live.intent.extra.ITEM_TYPE", 16);
        bundle3.putString("live.intent.extra.VIDEO_MODEL", episode.getPlayVideoModel());
        bundle3.putString("live.intent.extra.VS_VIDEO_ID", episode.getPlayVideoId());
        bundle3.putString("live.intent.extra.REQUEST_ID", episode.getRequestId());
        bundle3.putString("live.intent.extra.LOG_PB", episode.getLogPb());
        if (episode.getOwner() != null && episode.getOwner().getAvatarThumb() != null) {
            bundle3.putParcelable("pre_room_user_avatar", (Parcelable) ModelUtilsKt.LIZ(ImageModel.class, episode.getOwner().getAvatarThumb()));
        }
        IImageModel iImageModel = episode.background;
        if (iImageModel != null && iImageModel.getUrls() != null) {
            bundle3.putStringArrayList("live.intent.extra.BG_URLS", new ArrayList<>(episode.background.getUrls()));
        }
        if (episode.cover() != null && episode.cover().getUrls() != null) {
            bundle3.putStringArrayList("live.intent.extra.VS_EPISODE_COVER_URL", new ArrayList<>(episode.cover().getUrls()));
        }
        bundle2.putAll(bundle3);
        return bundle2;
    }

    public static Bundle LIZIZ(Bundle bundle, Room room) {
        VSConfigDrawer vSConfigDrawer;
        String returnEntryText;
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putInt("live.intent.extra.ITEM_TYPE", LJ(room));
        bundle2.putLong("live.intent.extra.ROOM_ID", room.getId());
        bundle2.putLong("live.intent.extra.ITEM_ID", room.getId());
        EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
        if (episodeExtraInfo != null && (vSConfigDrawer = episodeExtraInfo.vsConfigDrawer) != null) {
            MatchDrawer matchDrawer = vSConfigDrawer.drawer;
            if (matchDrawer != null) {
                returnEntryText = matchDrawer.getReturnEntryText();
            } else {
                returnEntryText = "";
            }
            bundle2.putString("live.intent.extra.ROOM_BACK_ENTRY_TEXT", returnEntryText);
        }
        EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
        if (episodeExtraInfo2 != null) {
            bundle2.putLong("live.intent.extra.VS_EPISODE_ID", episodeExtraInfo2.id);
            bundle2.putString("live.intent.extra.EPISODE_GROUP_ID", room.episodeExtra.itemId);
        }
        if (room.getOwner() != null && room.getOwner().getAvatarThumb() != null) {
            bundle2.putParcelable("pre_room_user_avatar", room.getOwner().getAvatarThumb());
        }
        if (room.isMergeVSRoom()) {
            if (room.episodeExtra != null && !bundle2.containsKey("live.intent.extra.BG_URLS") && room.getOwner() != null && room.getOwner().getAvatarThumb() != null && room.getOwner().getAvatarThumb().getUrls() != null) {
                bundle2.putStringArrayList("live.intent.extra.BG_URLS", new ArrayList<>(room.getOwner().getAvatarThumb().getUrls()));
            }
        } else if (room.getOwner() != null && room.getOwner().getAvatarThumb() != null && room.getOwner().getAvatarThumb().getUrls() != null) {
            bundle2.putStringArrayList("live.intent.extra.BG_URLS", new ArrayList<>(room.getOwner().getAvatarThumb().getUrls()));
        }
        bundle2.putString("live.intent.extra.REQUEST_ID", room.getRequestId());
        bundle2.putString("live.intent.extra.LOG_PB", room.getLog_pb());
        bundle2.putString("live.intent.extra.SOURCE_EXTRA", room.getSourceType());
        if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService().roomService() != null && TTLiveService.getLiveService().roomService().getCurrentRoom() != null) {
            Room currentRoom = TTLiveService.getLiveService().roomService().getCurrentRoom();
            bundle2.putLong("live.intent.extra.USER_FROM", currentRoom.getUserFrom());
            bundle2.putBoolean("live.intent.extra.IS_THIRD_PARTY", currentRoom.isThirdParty);
        }
        bundle2.putString("live.intent.extra.ROOM_LABELS", room.getLabels());
        if (!room.hasMicRoomField()) {
            bundle2.putString("live.intent.extra.PULL_STREAM_URL", room.buildPullUrl());
            bundle2.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
            bundle2.remove("live.intent.extra.PULL_STREAM_DATA");
            if (room.getMultiStreamData() != null) {
                C276370Alc.LJ(bundle2, room.getMultiStreamData());
            }
            bundle2.remove("live.intent.extra.PULL_ORIGIN_STREAM_URL");
            if (room.getStreamUrl() != null) {
                C276370Alc.LIZLLL(bundle2, room.getStreamUrl());
            }
            bundle2.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", C283020AwL.LIZ(room));
        }
        bundle2.putBoolean("live.intent.extra.EXTRA_LIVE_IS_SCREEN_SHOT", room.isScreenshot);
        bundle2.putBoolean("live.intent.extra.EXTRA_LIVE_IS_THIRD_PARTY", room.isThirdParty);
        StreamUrlExtra.SrConfig srConfig = room.getStreamUrlExtraSafely().getSrConfig();
        if (srConfig != null) {
            bundle2.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ENABLED", srConfig.isEnabled());
            bundle2.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ANTI_ALIAS", srConfig.isAntiAlias());
            bundle2.putInt("live.intent.extra.EXTRA_STREAM_SR_STRENGTH", srConfig.getStrength());
        }
        bundle2.putInt("live.intent.extra.STREAM_TYPE", room.getStreamType().ordinal());
        buildCustomizeAudioRoomArgs(room, bundle2);
        bundle2.putString("live.intent.extra.PRIVATE_INFO", room.getPrivateInfo());
        bundle2.putString("anchor_id", room.getOwnerUserIdString());
        bundle2.remove("live.intent.extra.MORE_BUNDLE");
        bundle2.remove("live.intent.extra.PULL_SHARE_URL");
        Bundle bundleLIZ = C276370Alc.LIZ(bundle2);
        if (bundleLIZ != null) {
            bundleLIZ.remove("live.intent.extra.PULL_SHARE_URL");
        }
        bundle2.remove("live.intent.extra.item_id_for_view_pager");
        bundle2.remove("live.intent.extra.PREVIEW_HAS_FIRST_FRAME");
        bundle2.remove("live.intent.extra.EXTRA_ROOM_ENTER_ACTION");
        if (new SSettingKey<Boolean>() { // from class: X.0OlP
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            bundle2.remove("is_slide_to_next_room");
        }
        if (bundle != null) {
            bundle.remove("live.intent.extra.PREVIEW_HAS_FIRST_FRAME");
            bundle.remove("live.intent.extra.EXTRA_ROOM_ENTER_ACTION");
        }
        if (room.isMergeVSRoom()) {
            LiveVSLog.p.getClass();
            bundle2.putParcelable("live.intent.extra.VS_LOG_EXTRA", C930870aDq.LIZIZ(room));
        }
        return bundle2;
    }
}
