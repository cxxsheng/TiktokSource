package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class VoiceCloneMobUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    public static IAVMobService LIZ() {
        return (IAVMobService) LIZ.getValue();
    }

    public static void LIZIZ(boolean z) {
        String str;
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z) {
                str = "record";
            } else {
                str = "close";
            }
            eventMapBuilderNewBuilder.appendParam("click_way", str);
            iAVMobServiceLIZ.onEventV3("click_self_tone_permission", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LIZJ(String clickWay) {
        Intrinsics.checkNotNullParameter(clickWay, "clickWay");
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("click_way", clickWay);
            iAVMobServiceLIZ.onEventV3("click_self_tone_record_result_page", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LIZLLL(String clickWay) {
        Intrinsics.checkNotNullParameter(clickWay, "clickWay");
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("click_way", clickWay);
            iAVMobServiceLIZ.onEventV3("click_self_tone_record_page", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJ(long j, int i, VoiceCloneTaskError voiceCloneTaskError) {
        Integer numValueOf;
        String str;
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_success", String.valueOf(i)), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j)));
            if (i != 0) {
                String msg = null;
                if (voiceCloneTaskError != null) {
                    numValueOf = Integer.valueOf(voiceCloneTaskError.getErrorCode());
                } else {
                    numValueOf = null;
                }
                mapMutableMapOf.put("error_code", String.valueOf(numValueOf));
                if (voiceCloneTaskError != null) {
                    msg = voiceCloneTaskError.getMsg();
                }
                mapMutableMapOf.put("error_msg", String.valueOf(msg));
                if (voiceCloneTaskError instanceof VoiceCloneTaskError.AuthKeyError) {
                    str = "auth_key";
                } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.UploadAudioFileError) {
                    str = "upload_audio_file";
                } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.SamiCreateVoiceCloneError) {
                    str = "sami_voicc_clone";
                } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.LokiCreateEffectError) {
                    str = "loki_create_voice_effect";
                } else if (voiceCloneTaskError instanceof VoiceCloneTaskError.FetchEffectError) {
                    str = "fetch_effect";
                } else {
                    str = "other";
                }
                mapMutableMapOf.put("fail_type", str);
            }
            iAVMobServiceLIZ.onEventV3("voice_clone_create_new_voice", mapMutableMapOf);
        }
    }

    public static void LJII(int i, String recordText, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(recordText, "recordText");
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            eventMapBuilderNewBuilder.appendParam("result", str2);
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("fail_reason", str);
            eventMapBuilderNewBuilder.appendParam("record_length", i);
            eventMapBuilderNewBuilder.appendParam("record_text", recordText);
            iAVMobServiceLIZ.onEventV3("self_tone_record_result", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJFF(int i, int i2, long j, String type, String errorMsg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_success", String.valueOf(i)), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("type", type));
            if (i != 0) {
                mapMutableMapOf.put("error_code", String.valueOf(i2));
                mapMutableMapOf.put("error_msg", errorMsg);
            }
            iAVMobServiceLIZ.onEventV3("voice_clone_create_new_voice_by_step", mapMutableMapOf);
        }
    }

    public static void LJIIIIZZ(int i, long j, int i2, String type, String scene, String errorMsg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_success", String.valueOf(i)), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("type", type), TuplesKt.to(Scene.SCENE_SERVICE, scene));
            if (i != 0) {
                mapMutableMapOf.put("error_code", String.valueOf(i2));
                mapMutableMapOf.put("error_msg", errorMsg);
            }
            iAVMobServiceLIZ.onEventV3("voice_clone_delete_voice", mapMutableMapOf);
        }
    }
}
