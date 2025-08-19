package com.ss.android.ugc.aweme.im.audiorecord;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_audio_kit_record_communication_config_setting")
/* loaded from: classes.dex */
public final class AudioRecordCommunicationConfigSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AudioRecordCommunicationConfigSetting$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.audiorecord.AudioRecordCommunicationConfigSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                String stringValue = SettingsManager.getInstance().getStringValue("im_audio_kit_record_communication_config_setting", "\n        {\n            \"engine_BAC\": {\n                \"adm\": {\n                    \"play\": {\n                        \"chn\": 2,\n                        \"sr\": 48000\n                    },\n                    \"record\": {\n                        \"chn\": 1,\n                        \"sr\": 48000\n                    }\n                },\n                \"aec\": {\n                    \"sw\": false\n                },\n                \"ans\": {\n                    \"headset_level\": 0,\n                    \"level\": 1,\n                    \"sw\": true,\n                    \"type\": 2,\n                    \"headsetusb_level\": 0\n                },\n                \"agc\": {\n                    \"sw\": true,\n                    \"digital_gain\": 18,\n                    \"headset_level\": 4,\n                    \"headsetusb_level\": 0,\n                    \"level\": 4,\n                    \"target_dbov\": 18,\n                    \"mode\": 3,\n                    \"headset_digital_gain\": 12,\n                    \"headsetusb_digital_gain\": 12,\n                    \"dagc_target\": -14,\n                    \"headset_target_dbov\": 18,\n                    \"headsetusb_target_dbov\": 18,\n                    \"use_vad\": true\n                },\n                \"vad\": {\n                    \"enable\": true,\n                    \"level\": 1\n                },\n                \"version\": \"live_android_audio_default\"\n            }\n        }\n    ");
                if (stringValue == null) {
                    Lazy lazy = AudioRecordCommunicationConfigSetting.LIZ;
                    return "\n        {\n            \"engine_BAC\": {\n                \"adm\": {\n                    \"play\": {\n                        \"chn\": 2,\n                        \"sr\": 48000\n                    },\n                    \"record\": {\n                        \"chn\": 1,\n                        \"sr\": 48000\n                    }\n                },\n                \"aec\": {\n                    \"sw\": false\n                },\n                \"ans\": {\n                    \"headset_level\": 0,\n                    \"level\": 1,\n                    \"sw\": true,\n                    \"type\": 2,\n                    \"headsetusb_level\": 0\n                },\n                \"agc\": {\n                    \"sw\": true,\n                    \"digital_gain\": 18,\n                    \"headset_level\": 4,\n                    \"headsetusb_level\": 0,\n                    \"level\": 4,\n                    \"target_dbov\": 18,\n                    \"mode\": 3,\n                    \"headset_digital_gain\": 12,\n                    \"headsetusb_digital_gain\": 12,\n                    \"dagc_target\": -14,\n                    \"headset_target_dbov\": 18,\n                    \"headsetusb_target_dbov\": 18,\n                    \"use_vad\": true\n                },\n                \"vad\": {\n                    \"enable\": true,\n                    \"level\": 1\n                },\n                \"version\": \"live_android_audio_default\"\n            }\n        }\n    ";
                }
                return stringValue;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.audiorecord.AudioRecordCommunicationConfigSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = AudioRecordCommunicationConfigSetting.LIZ;
                return "\n        {\n            \"engine_BAC\": {\n                \"adm\": {\n                    \"play\": {\n                        \"chn\": 2,\n                        \"sr\": 48000\n                    },\n                    \"record\": {\n                        \"chn\": 1,\n                        \"sr\": 48000\n                    }\n                },\n                \"aec\": {\n                    \"sw\": false\n                },\n                \"ans\": {\n                    \"headset_level\": 0,\n                    \"level\": 1,\n                    \"sw\": true,\n                    \"type\": 2,\n                    \"headsetusb_level\": 0\n                },\n                \"agc\": {\n                    \"sw\": true,\n                    \"digital_gain\": 18,\n                    \"headset_level\": 4,\n                    \"headsetusb_level\": 0,\n                    \"level\": 4,\n                    \"target_dbov\": 18,\n                    \"mode\": 3,\n                    \"headset_digital_gain\": 12,\n                    \"headsetusb_digital_gain\": 12,\n                    \"dagc_target\": -14,\n                    \"headset_target_dbov\": 18,\n                    \"headsetusb_target_dbov\": 18,\n                    \"use_vad\": true\n                },\n                \"vad\": {\n                    \"enable\": true,\n                    \"level\": 1\n                },\n                \"version\": \"live_android_audio_default\"\n            }\n        }\n    ";
            }
        }
    });
}
