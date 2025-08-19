package com.bytedance.android.xr.chatroom.data.server;

import X.C1814570xDA;
import X.C1816900xGv;
import X.C1816930xGy;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.Participant;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RoomDataConvertUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RoomDataConvertUtils$Gson$2) new Function0<Gson>() { // from class: com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils$Gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            return GsonUtil.getGson();
        }
    });

    public static Gson LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    public static ServerRoom LIZLLL(VoipInfoV2 voipInfo) {
        Intrinsics.checkNotNullParameter(voipInfo, "voipInfo");
        return LIZJ(voipInfo.getCall_info(), voipInfo.getIndividual(), voipInfo.getBiz_info(), voipInfo.getEbiz_info(), voipInfo.getAction_type());
    }

    public static C1816930xGy LIZIZ(Individual individual) {
        String rtc_ext_info;
        String live_neptune_core_settings;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toServerRoom individual -----> rtcInfo, rtcExtInfo=");
        if (individual != null) {
            rtc_ext_info = individual.getRtc_ext_info();
        } else {
            rtc_ext_info = null;
        }
        sb.append(rtc_ext_info);
        sb.append(", coreSetting=");
        if (individual != null) {
            live_neptune_core_settings = individual.getLive_neptune_core_settings();
        } else {
            live_neptune_core_settings = null;
        }
        sb.append(live_neptune_core_settings);
        C1814570xDA.LIZJ("RoomDataConvertUtils", StringBuilderCache.release(sb));
        if (individual == null) {
            return null;
        }
        return new C1816930xGy(individual.getRtc_ext_info(), individual.getLive_neptune_core_settings());
    }

    public static ServerRoom LIZJ(Call call, Individual individual, BizInfo bizInfo, EBizInfo eBizInfo, Integer num) {
        long jLongValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1816900xGv c1816900xGv = new C1816900xGv();
        ArrayList arrayList = new ArrayList();
        if (call != null) {
            linkedHashMap.put("camera_off", String.valueOf(call.getCamera_off()));
            linkedHashMap.put("camera_off_new", String.valueOf(call.getCamera_off_new()));
            linkedHashMap.put("voip:create_at", String.valueOf(call.getCreate_at()));
            linkedHashMap.put("voip:call_id", String.valueOf(call.getCall_id()));
            linkedHashMap.put("voip:call_type", String.valueOf(call.getCall_type()));
            linkedHashMap.put("voip:voip_type", String.valueOf(call.getVoip_type()));
            c1816900xGv.LJJIFFI(Long.valueOf(DataTransferHelperKt.LJFF(call.getRoom_id())));
            linkedHashMap.put("voip:con_short_id", String.valueOf(call.getCon_short_id()));
            linkedHashMap.put("voip:app_id", String.valueOf(call.getApp_id()));
            Long features = call.getFeatures();
            if (features != null) {
                jLongValue = features.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap.put("voip:feature", String.valueOf(jLongValue));
            c1816900xGv.LJJIII(Long.valueOf(call.getVersion()));
            c1816900xGv.LJJII(call.getRoom_type());
            linkedHashMap.put("voip:call_init_state", GsonProtectorUtils.toJson(LIZ(), call.getInit_state()));
            linkedHashMap.put("voip:ext", call.getExt());
            if (call.getCapacity_type() != null) {
                c1816900xGv.LJIL(call.getCapacity_type());
            }
            if (call.getCapacity() != null) {
                c1816900xGv.LJIJJLI(call.getCapacity());
            }
            if (call.getHost_uid() != null) {
                c1816900xGv.LJJI(call.getHost_uid());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toServerRoom @ext=");
            sb.append(call.getExt());
            C1814570xDA.LIZIZ("RoomDataConvertUtils", StringBuilderCache.release(sb));
            for (Participant participant : call.getParticipants()) {
                ServerRoomParticipant serverRoomParticipant = new ServerRoomParticipant();
                serverRoomParticipant.setFromVoip(true);
                serverRoomParticipant.setUserId(Long.valueOf(participant.getIm_user_id()));
                serverRoomParticipant.setP_type(participant.getP_type());
                serverRoomParticipant.setStatus(participant.getStatus());
                serverRoomParticipant.setRole(Integer.valueOf(Intrinsics.areEqual(participant.is_host(), ProfileManager.VERSION) ? 1 : 0));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("voip:is_recording", String.valueOf(participant.is_recording()));
                linkedHashMap2.put("camera_off", String.valueOf(participant.getCamera_off()));
                String features2 = participant.getFeatures();
                String str = "";
                if (features2 == null) {
                    features2 = "";
                }
                linkedHashMap2.put("voip:participant_features", features2);
                linkedHashMap2.put("voip.rtc_session_id", participant.getVoipSessionId());
                Integer externalUserStage = participant.getExternalUserStage();
                if (externalUserStage != null) {
                    linkedHashMap2.put("e:p_stage", String.valueOf(externalUserStage.intValue()));
                }
                Integer externalPEventType = participant.getExternalPEventType();
                if (externalPEventType != null) {
                    linkedHashMap2.put("e:p_event_type", String.valueOf(externalPEventType.intValue()));
                }
                Music ringToneMusic = participant.getRingToneMusic();
                if (ringToneMusic != null) {
                    linkedHashMap2.put("voip.ringtone_info", GsonProtectorUtils.toJson(GsonUtil.getGson(), ringToneMusic));
                }
                XrExternalUserInfo externalUserDisPlayInfo = participant.getExternalUserDisPlayInfo();
                if (externalUserDisPlayInfo != null) {
                    String avatar = externalUserDisPlayInfo.getAvatar();
                    if (avatar == null) {
                        avatar = "";
                    }
                    linkedHashMap2.put("e:p_avatar", avatar);
                    String nickName = externalUserDisPlayInfo.getNickName();
                    if (nickName == null) {
                        nickName = "";
                    }
                    linkedHashMap2.put("e:p_nickname", nickName);
                }
                String externalUserFeedShareWindowStatus = participant.getExternalUserFeedShareWindowStatus();
                if (externalUserFeedShareWindowStatus != null) {
                    linkedHashMap2.put("p:share_small_window", externalUserFeedShareWindowStatus);
                }
                String features3 = participant.getFeatures();
                if (features3 != null) {
                    str = features3;
                }
                linkedHashMap2.put("voip:participant_features", str);
                serverRoomParticipant.setExtras(linkedHashMap2);
                serverRoomParticipant.setSecUid(participant.getSec_user_id());
                arrayList.add(serverRoomParticipant);
            }
        }
        if (individual != null) {
            linkedHashMap.put("voip:individual", GsonProtectorUtils.toJson(LIZ(), individual));
        }
        if (bizInfo != null) {
            linkedHashMap.put("voip:biz_info", GsonProtectorUtils.toJson(LIZ(), bizInfo));
        }
        if (eBizInfo != null) {
            linkedHashMap.put("voip:ebiz_info", GsonProtectorUtils.toJson(LIZ(), eBizInfo));
        }
        if (num != null) {
            linkedHashMap.put("voip:action_type", String.valueOf(num.intValue()));
        }
        c1816900xGv.LJJ(linkedHashMap);
        ServerRoom serverRoom = new ServerRoom();
        serverRoom.setRoomMetaData(c1816900xGv);
        serverRoom.setParticipantList(arrayList);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("toServerRoom callInfo=");
        sb2.append(call);
        sb2.append(" -----> serverRoom=");
        sb2.append(serverRoom);
        C1814570xDA.LIZIZ("RoomDataConvertUtils", StringBuilderCache.release(sb2));
        return serverRoom;
    }
}
