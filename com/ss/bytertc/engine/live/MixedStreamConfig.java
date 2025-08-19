package com.ss.bytertc.engine.live;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.bytertc.engine.utils.LogUtil;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class MixedStreamConfig {
    public JSONObject advancedConfig;
    public MixedStreamAudioConfig audioConfig;
    public MixedStreamAudioEffectConfig audioEffectConfig;
    public JSONObject authInfo;
    public MixedStreamControlConfig controlConfig;
    public MixedStreamLayoutRegionConfig[] regions;
    public MixedStreamSpatialAudioConfig spatialAudioConfig;
    public MixedStreamSyncControlConfig syncControlConfig;
    public MixedStreamVideoConfig videoConfig;
    public String userConfigExtraInfo = "";
    public String backgroundColor = "#000000";
    public String backgroundImageURL = "";
    public String roomID = "";
    public String userID = "";
    public InterpolationMode interpolationMode = InterpolationMode.LAST_FRAME_FILL;
    public StreamLayoutMode layoutMode = StreamLayoutMode.AUTO;

    public MixedStreamLayoutRegionConfig[] getMixedStreamLayoutRegionConfigs() {
        return this.regions;
    }

    public String getMixedStreamBackgroundColor() {
        String str = this.backgroundColor;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getMixedStreamBackgroundImageURL() {
        String str = this.backgroundImageURL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public int getMixedStreamInterpolationMode() {
        return this.interpolationMode.value();
    }

    public int getMixedStreamLayoutMode() {
        return this.layoutMode.value();
    }

    public int getMixedStreamLayoutmode() {
        return this.layoutMode.value();
    }

    public String getMixedStreamRoomID() {
        String str = this.roomID;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getMixedStreamUserConfigExtraInfo() {
        String str = this.userConfigExtraInfo;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getMixedStreamUserID() {
        String str = this.userID;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getMixedStreamAdvancedConfig() {
        JSONObject jSONObject = this.advancedConfig;
        if (jSONObject == null) {
            return "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public String getMixedStreamAudioConfigAudioProfile() {
        MixedStreamAudioProfile mixedStreamAudioProfile;
        MixedStreamAudioConfig mixedStreamAudioConfig = this.audioConfig;
        if (mixedStreamAudioConfig == null || (mixedStreamAudioProfile = mixedStreamAudioConfig.audioProfile) == null) {
            return "";
        }
        return mixedStreamAudioProfile.getValue();
    }

    public int getMixedStreamAudioConfigChannels() {
        MixedStreamAudioConfig mixedStreamAudioConfig = this.audioConfig;
        if (mixedStreamAudioConfig == null) {
            return 0;
        }
        return mixedStreamAudioConfig.channels;
    }

    public String getMixedStreamAudioConfigCodec() {
        MixedStreamAudioCodecType mixedStreamAudioCodecType;
        MixedStreamAudioConfig mixedStreamAudioConfig = this.audioConfig;
        if (mixedStreamAudioConfig == null || (mixedStreamAudioCodecType = mixedStreamAudioConfig.audioCodec) == null) {
            return "";
        }
        return mixedStreamAudioCodecType.getValue();
    }

    public int getMixedStreamAudioConfigSampleRate() {
        MixedStreamAudioConfig mixedStreamAudioConfig = this.audioConfig;
        if (mixedStreamAudioConfig == null) {
            return 0;
        }
        return mixedStreamAudioConfig.sampleRate;
    }

    public String getMixedStreamAudioEffectType() {
        MixedStreamAudioEffectConfig mixedStreamAudioEffectConfig = this.audioEffectConfig;
        if (mixedStreamAudioEffectConfig == null) {
            return "";
        }
        return mixedStreamAudioEffectConfig.mAudioEffectType;
    }

    public String getMixedStreamAuthInfo() {
        JSONObject jSONObject = this.authInfo;
        if (jSONObject == null) {
            return "";
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public boolean getMixedStreamServerControlConfigEnableVolumeIndication() {
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            return false;
        }
        return mixedStreamControlConfig.enableVolumeIndication;
    }

    public boolean getMixedStreamServerControlConfigIsAddVolumeValue() {
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            return false;
        }
        return mixedStreamControlConfig.isAddVolumeValue;
    }

    public int getMixedStreamServerControlConfigMediaType() {
        MixedStreamMediaType mixedStreamMediaType;
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            mixedStreamMediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_AUDIO_AND_VIDEO;
        } else {
            mixedStreamMediaType = mixedStreamControlConfig.mediaType;
        }
        return mixedStreamMediaType.getValue();
    }

    public int getMixedStreamServerControlConfigPushStreamMode() {
        MixedStreamPushMode mixedStreamPushMode;
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            mixedStreamPushMode = MixedStreamPushMode.ON_STREAM;
        } else {
            mixedStreamPushMode = mixedStreamControlConfig.pushStreamMode;
        }
        return mixedStreamPushMode.getValue();
    }

    public int getMixedStreamServerControlConfigSeiContentMode() {
        MixedStreamSEIContentMode mixedStreamSEIContentMode;
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            mixedStreamSEIContentMode = MixedStreamSEIContentMode.MIXED_STREAM_SEI_CONTENT_MODE_DEFAULT;
        } else {
            mixedStreamSEIContentMode = mixedStreamControlConfig.seiContentMode;
        }
        return mixedStreamSEIContentMode.getValue();
    }

    public int getMixedStreamServerControlConfigSeiPayloadType() {
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            return 0;
        }
        return mixedStreamControlConfig.seiPayloadType;
    }

    public String getMixedStreamServerControlConfigSeiPayloadUuid() {
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            return "";
        }
        return mixedStreamControlConfig.seiPayloadUuid;
    }

    public int getMixedStreamServerControlConfigTalkVolume() {
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            return 0;
        }
        return mixedStreamControlConfig.talkVolume;
    }

    public float getMixedStreamServerControlConfigVolumeIndicationInterval() {
        MixedStreamControlConfig mixedStreamControlConfig = this.controlConfig;
        if (mixedStreamControlConfig == null) {
            return 2.0f;
        }
        return mixedStreamControlConfig.volumeIndicationInterval;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationForwardX() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.forward.x;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationForwardY() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.forward.y;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationForwardZ() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.forward.z;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationRightX() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.right.x;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationRightY() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.right.y;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationRightZ() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.right.z;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationUpX() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.up.x;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationUpY() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.up.y;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialOrientationUpZ() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialOrientation.up.z;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialPositionX() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialPosition.x;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialPositionY() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialPosition.y;
    }

    public float getMixedStreamSpatialConfigAudienceSpatialPositionZ() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return 0.0f;
        }
        return mixedStreamSpatialAudioConfig.audienceSpatialPosition.z;
    }

    public boolean getMixedStreamSpatialConfigEnableSpatialRender() {
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = this.spatialAudioConfig;
        if (mixedStreamSpatialAudioConfig == null) {
            return false;
        }
        return mixedStreamSpatialAudioConfig.enableSpatialRender;
    }

    public String getMixedStreamSyncControlConfigBaseRoom() {
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = this.syncControlConfig;
        if (mixedStreamSyncControlConfig == null) {
            return "";
        }
        return mixedStreamSyncControlConfig.baseRoomID;
    }

    public int getMixedStreamSyncControlConfigBaseStreamStartDelayMs() {
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = this.syncControlConfig;
        if (mixedStreamSyncControlConfig == null) {
            return 0;
        }
        return mixedStreamSyncControlConfig.baseStreamStartDelayMs;
    }

    public int getMixedStreamSyncControlConfigBaseStreamType() {
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = this.syncControlConfig;
        if (mixedStreamSyncControlConfig == null) {
            return 0;
        }
        return mixedStreamSyncControlConfig.baseStreamType.getValue();
    }

    public String getMixedStreamSyncControlConfigBaseUser() {
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = this.syncControlConfig;
        if (mixedStreamSyncControlConfig == null) {
            return "";
        }
        return mixedStreamSyncControlConfig.baseUserID;
    }

    public int getMixedStreamSyncControlConfigQueueLength() {
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = this.syncControlConfig;
        if (mixedStreamSyncControlConfig == null) {
            return 0;
        }
        return mixedStreamSyncControlConfig.maxCacheTimeMs;
    }

    public int getMixedStreamSyncControlConfigSyncStrategy() {
        MixedStreamSyncStrategy mixedStreamSyncStrategy;
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = this.syncControlConfig;
        if (mixedStreamSyncControlConfig == null) {
            mixedStreamSyncStrategy = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_NO_SYNC;
        } else {
            mixedStreamSyncStrategy = mixedStreamSyncControlConfig.syncStrategy;
        }
        return mixedStreamSyncStrategy.getValue();
    }

    public boolean getMixedStreamSyncControlConfigVideoNeedMix() {
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = this.syncControlConfig;
        if (mixedStreamSyncControlConfig == null) {
            return false;
        }
        return mixedStreamSyncControlConfig.videoNeedSdkMix;
    }

    public boolean getMixedStreamVideoConfigBFrame() {
        MixedStreamVideoConfig mixedStreamVideoConfig = this.videoConfig;
        if (mixedStreamVideoConfig == null) {
            return false;
        }
        return mixedStreamVideoConfig.enableBframe;
    }

    public int getMixedStreamVideoConfigBitrate() {
        MixedStreamVideoConfig mixedStreamVideoConfig = this.videoConfig;
        if (mixedStreamVideoConfig == null) {
            return 0;
        }
        return mixedStreamVideoConfig.bitrate;
    }

    public String getMixedStreamVideoConfigCodec() {
        MixedStreamVideoCodecType mixedStreamVideoCodecType;
        MixedStreamVideoConfig mixedStreamVideoConfig = this.videoConfig;
        if (mixedStreamVideoConfig == null || (mixedStreamVideoCodecType = mixedStreamVideoConfig.videoCodec) == null) {
            return "";
        }
        return mixedStreamVideoCodecType.getValue();
    }

    public int getMixedStreamVideoConfigFps() {
        MixedStreamVideoConfig mixedStreamVideoConfig = this.videoConfig;
        if (mixedStreamVideoConfig == null) {
            return 0;
        }
        return mixedStreamVideoConfig.fps;
    }

    public int getMixedStreamVideoConfigGop() {
        MixedStreamVideoConfig mixedStreamVideoConfig = this.videoConfig;
        if (mixedStreamVideoConfig == null) {
            return 0;
        }
        return mixedStreamVideoConfig.gop;
    }

    public int getMixedStreamVideoConfigHeight() {
        MixedStreamVideoConfig mixedStreamVideoConfig = this.videoConfig;
        if (mixedStreamVideoConfig == null) {
            return 0;
        }
        return mixedStreamVideoConfig.height;
    }

    public int getMixedStreamVideoConfigWidth() {
        MixedStreamVideoConfig mixedStreamVideoConfig = this.videoConfig;
        if (mixedStreamVideoConfig == null) {
            return 0;
        }
        return mixedStreamVideoConfig.width;
    }

    public int getMixedStreamaudioConfigBitrate() {
        MixedStreamAudioConfig mixedStreamAudioConfig = this.audioConfig;
        if (mixedStreamAudioConfig == null) {
            return 0;
        }
        return mixedStreamAudioConfig.bitrate;
    }

    public static MixedStreamConfig defaultMixedStreamConfig() {
        MixedStreamVideoConfig mixedStreamVideoConfig = new MixedStreamVideoConfig();
        mixedStreamVideoConfig.videoCodec = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_H264;
        mixedStreamVideoConfig.fps = 15;
        mixedStreamVideoConfig.gop = 2;
        mixedStreamVideoConfig.enableBframe = false;
        mixedStreamVideoConfig.height = 640;
        mixedStreamVideoConfig.width = 360;
        mixedStreamVideoConfig.bitrate = LivePhotoEditExperiments.DEFAULT;
        MixedStreamAudioConfig mixedStreamAudioConfig = new MixedStreamAudioConfig();
        mixedStreamAudioConfig.audioCodec = MixedStreamAudioCodecType.MIXED_STREAM_AUDIO_CODEC_TYPE_AAC;
        mixedStreamAudioConfig.channels = 2;
        mixedStreamAudioConfig.bitrate = 64;
        mixedStreamAudioConfig.sampleRate = 48000;
        mixedStreamAudioConfig.audioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_LC;
        MixedStreamControlConfig mixedStreamControlConfig = new MixedStreamControlConfig();
        mixedStreamControlConfig.enableVolumeIndication = false;
        mixedStreamControlConfig.seiContentMode = MixedStreamSEIContentMode.MIXED_STREAM_SEI_CONTENT_MODE_DEFAULT;
        mixedStreamControlConfig.isAddVolumeValue = false;
        mixedStreamControlConfig.talkVolume = 0;
        mixedStreamControlConfig.volumeIndicationInterval = 2.0f;
        mixedStreamControlConfig.seiPayloadType = 100;
        mixedStreamControlConfig.seiPayloadUuid = "";
        MixedStreamSyncControlConfig mixedStreamSyncControlConfig = new MixedStreamSyncControlConfig();
        mixedStreamSyncControlConfig.baseUserID = "";
        mixedStreamSyncControlConfig.baseRoomID = "";
        mixedStreamSyncControlConfig.syncStrategy = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_NO_SYNC;
        mixedStreamSyncControlConfig.maxCacheTimeMs = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        mixedStreamSyncControlConfig.videoNeedSdkMix = true;
        mixedStreamSyncControlConfig.baseStreamStartDelayMs = 0;
        MixedStreamAudioEffectConfig mixedStreamAudioEffectConfig = new MixedStreamAudioEffectConfig();
        mixedStreamAudioEffectConfig.mAudioEffectType = "";
        MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = new MixedStreamSpatialAudioConfig();
        mixedStreamSpatialAudioConfig.enableSpatialRender = false;
        MixedStreamConfig mixedStreamConfig = new MixedStreamConfig();
        mixedStreamConfig.audioConfig = mixedStreamAudioConfig;
        mixedStreamConfig.videoConfig = mixedStreamVideoConfig;
        mixedStreamConfig.controlConfig = mixedStreamControlConfig;
        mixedStreamConfig.syncControlConfig = mixedStreamSyncControlConfig;
        mixedStreamConfig.audioEffectConfig = mixedStreamAudioEffectConfig;
        mixedStreamConfig.spatialAudioConfig = mixedStreamSpatialAudioConfig;
        mixedStreamConfig.backgroundColor = "#000000";
        mixedStreamConfig.userConfigExtraInfo = "";
        return mixedStreamConfig;
    }

    public JSONObject getTranscodeMessage() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject8 = new JSONObject();
        JSONObject jSONObject9 = new JSONObject();
        JSONObject jSONObject10 = new JSONObject();
        try {
            jSONObject.put("videoCodec", this.videoConfig.videoCodec);
            jSONObject.put("fps", this.videoConfig.fps);
            jSONObject.put("gop", this.videoConfig.gop);
            jSONObject.put("bitrate", this.videoConfig.bitrate);
            jSONObject.put("width", this.videoConfig.width);
            jSONObject.put("height", this.videoConfig.height);
            jSONObject.put("enableBframe", this.videoConfig.enableBframe);
            jSONObject2.put("audioCodec", this.audioConfig.audioCodec);
            jSONObject2.put("bitrate", this.audioConfig.bitrate);
            jSONObject2.put("sampleRate", this.audioConfig.sampleRate);
            jSONObject2.put("channels", this.audioConfig.channels);
            jSONObject2.put("audioProfile", this.audioConfig.audioProfile);
            jSONObject3.put("enableVolumeIndication", this.controlConfig.enableVolumeIndication);
            jSONObject3.put("talkVolume", this.controlConfig.talkVolume);
            jSONObject3.put("isAddVolumeValue", this.controlConfig.isAddVolumeValue);
            jSONObject3.put("volumeIndicationInterval", this.controlConfig.volumeIndicationInterval);
            jSONObject3.put("seiContentMode", this.controlConfig.seiContentMode);
            jSONObject3.put("seiPayloadType", this.controlConfig.seiPayloadType);
            jSONObject3.put("seiPayloadUuid", this.controlConfig.seiPayloadUuid);
            jSONObject3.put("mediaType", this.controlConfig.mediaType);
            jSONObject3.put("pushStreamMode", this.controlConfig.pushStreamMode);
            jSONObject5.put("syncStrategy", this.syncControlConfig.syncStrategy);
            jSONObject5.put("maxCacheTimeMs", this.syncControlConfig.maxCacheTimeMs);
            jSONObject5.put("videoNeedSdkMix", this.syncControlConfig.videoNeedSdkMix);
            jSONObject5.put("baseuserID", this.syncControlConfig.baseUserID);
            jSONObject5.put("baseRoomID", this.syncControlConfig.baseRoomID);
            jSONObject5.put("baseStreamStartDelayMs", this.syncControlConfig.baseStreamStartDelayMs);
            jSONObject6.put("type", this.audioEffectConfig.mAudioEffectType);
            jSONObject9.put("backgroundColor", this.backgroundColor);
            jSONObject9.put("backgroundImageURL", this.backgroundImageURL);
            MixedStreamLayoutRegionConfig[] mixedStreamLayoutRegionConfigArr = this.regions;
            if (mixedStreamLayoutRegionConfigArr != null) {
                for (MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig : mixedStreamLayoutRegionConfigArr) {
                    JSONObject jSONObject11 = new JSONObject();
                    jSONObject11.put("userID", mixedStreamLayoutRegionConfig.userID);
                    jSONObject11.put("roomID", mixedStreamLayoutRegionConfig.roomID);
                    jSONObject11.put("wtnStreamID", mixedStreamLayoutRegionConfig.wtnStreamID);
                    jSONObject11.put("locationX", mixedStreamLayoutRegionConfig.locationX);
                    jSONObject11.put("locationY", mixedStreamLayoutRegionConfig.locationY);
                    jSONObject11.put("width", mixedStreamLayoutRegionConfig.width);
                    jSONObject11.put("height", mixedStreamLayoutRegionConfig.height);
                    jSONObject11.put("zOrder", mixedStreamLayoutRegionConfig.zOrder);
                    jSONObject11.put("alpha", mixedStreamLayoutRegionConfig.alpha);
                    jSONObject11.put("cornerRadius", mixedStreamLayoutRegionConfig.cornerRadius);
                    jSONObject11.put("mediaType", mixedStreamLayoutRegionConfig.mediaType);
                    jSONObject11.put("renderMode", mixedStreamLayoutRegionConfig.renderMode);
                    jSONObject11.put("isLocalUser", mixedStreamLayoutRegionConfig.isLocalUser);
                    jSONObject11.put("streamType", mixedStreamLayoutRegionConfig.streamType);
                    jSONObject11.put("applySpatialAudio", mixedStreamLayoutRegionConfig.applySpatialAudio);
                    jSONObject11.put("alternateImageFillMode", mixedStreamLayoutRegionConfig.alternateImageFillMode);
                    jSONObject11.put("alternateImageURL", mixedStreamLayoutRegionConfig.alternateImageURL);
                    jSONObject11.put("sourceCropX", mixedStreamLayoutRegionConfig.sourceCrop.locationX);
                    jSONObject11.put("sourceCropY", mixedStreamLayoutRegionConfig.sourceCrop.locationY);
                    jSONObject11.put("sourceCropW", mixedStreamLayoutRegionConfig.sourceCrop.widthProportion);
                    jSONObject11.put("sourceCropH", mixedStreamLayoutRegionConfig.sourceCrop.heightProportion);
                    jSONObject11.put("videoEnhancement", mixedStreamLayoutRegionConfig.videoEnhancement);
                    jSONObject11.put("ignoreRtcSei", mixedStreamLayoutRegionConfig.ignoreRtcSei);
                    jSONObject11.put("superResolutionMode", mixedStreamLayoutRegionConfig.superResolutionMode);
                    jSONArray.put(jSONObject11);
                }
            }
            jSONObject9.put("regions", jSONArray);
            jSONObject9.put("userConfigExtraInfo", this.userConfigExtraInfo);
            jSONObject9.put("transcode", jSONObject8);
            jSONObject9.put(UGCMonitor.TYPE_VIDEO, jSONObject);
            jSONObject9.put("audio", jSONObject2);
            jSONObject9.put("serverControl", jSONObject3);
            jSONObject9.put("clientMix", jSONObject4);
            jSONObject9.put("syncControl", jSONObject5);
            jSONObject9.put("audioEffect", jSONObject6);
            jSONObject9.put("layout", jSONObject7);
            JSONObject jSONObject12 = this.advancedConfig;
            if (jSONObject12 != null) {
                jSONObject9.put("advancedConfig", jSONObject12);
            }
            JSONObject jSONObject13 = this.authInfo;
            if (jSONObject13 != null) {
                jSONObject9.put("authInfo", jSONObject13);
            }
            jSONObject10.put("type", "transcode");
            jSONObject10.put("roomID", this.roomID);
            jSONObject10.put("userID", this.userID);
            jSONObject10.put("transcodeMeta", jSONObject9);
            jSONObject10.put("layoutMode", this.layoutMode);
            jSONObject10.put("interpolationMode", this.interpolationMode);
            return jSONObject10;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.l.MixedStreamConfig", "getTranscodeMessage", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.w("MixedStreamConfig", "get json message happen exception", e);
            return null;
        }
    }

    public double getMixedStreamLayoutRegionAlpha(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0d;
        }
        return mixedStreamLayoutRegionConfig.alpha;
    }

    public String getMixedStreamLayoutRegionAlternateImageURL(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return "";
        }
        return mixedStreamLayoutRegionConfig.alternateImageURL;
    }

    public boolean getMixedStreamLayoutRegionApplySpatialAudio(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return true;
        }
        return mixedStreamLayoutRegionConfig.applySpatialAudio;
    }

    public double getMixedStreamLayoutRegionCornerRadius(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0d;
        }
        return mixedStreamLayoutRegionConfig.cornerRadius;
    }

    public byte[] getMixedStreamLayoutRegionData(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return null;
        }
        return mixedStreamLayoutRegionConfig.imageWaterMark;
    }

    public int getMixedStreamLayoutRegionH(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.height;
    }

    public boolean getMixedStreamLayoutRegionIgnoreRtcSei(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return false;
        }
        return mixedStreamLayoutRegionConfig.ignoreRtcSei;
    }

    public boolean getMixedStreamLayoutRegionLocalUser(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return false;
        }
        return mixedStreamLayoutRegionConfig.isLocalUser;
    }

    public int getMixedStreamLayoutRegionSuperResolutionMode(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.superResolutionMode;
    }

    public int getMixedStreamLayoutRegionTargetDb(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.targetDb;
    }

    public boolean getMixedStreamLayoutRegionVideoEnhancement(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return false;
        }
        return mixedStreamLayoutRegionConfig.videoEnhancement;
    }

    public int getMixedStreamLayoutRegionVolume(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 100;
        }
        return mixedStreamLayoutRegionConfig.volume;
    }

    public int getMixedStreamLayoutRegionW(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.width;
    }

    public int getMixedStreamLayoutRegionX(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.locationX;
    }

    public int getMixedStreamLayoutRegionY(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.locationY;
    }

    public int getMixedStreamLayoutRegionZOrder(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.zOrder;
    }

    public int getMixedStreamLayoutRegionAlternateImageFillMode(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return MixedStreamAlternateImageFillMode.FIT.getValue();
        }
        return mixedStreamLayoutRegionConfig.alternateImageFillMode.getValue();
    }

    public int getMixedStreamLayoutRegionContentType(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.regionContentType.getValue();
    }

    public int getMixedStreamLayoutRegionDataParamImageHeight(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.imageWaterMarkConfig.imageHeight;
    }

    public int getMixedStreamLayoutRegionDataParamImageWidth(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.imageWaterMarkConfig.imageWidth;
    }

    public int getMixedStreamLayoutRegionMediaType(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.mediaType.getValue();
    }

    public int getMixedStreamLayoutRegionRenderMode(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.renderMode.getValue();
    }

    public String getMixedStreamLayoutRegionRoomID(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        String str;
        if (mixedStreamLayoutRegionConfig == null || (str = mixedStreamLayoutRegionConfig.roomID) == null) {
            return "";
        }
        return str;
    }

    public int getMixedStreamLayoutRegionScreenStream(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0;
        }
        return mixedStreamLayoutRegionConfig.streamType.getValue();
    }

    public float getMixedStreamLayoutRegionSpatialPositionX(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0f;
        }
        return mixedStreamLayoutRegionConfig.spatialPosition.x;
    }

    public float getMixedStreamLayoutRegionSpatialPositionY(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0f;
        }
        return mixedStreamLayoutRegionConfig.spatialPosition.y;
    }

    public float getMixedStreamLayoutRegionSpatialPositionZ(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0f;
        }
        return mixedStreamLayoutRegionConfig.spatialPosition.z;
    }

    public String getMixedStreamLayoutRegionUserID(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        String str;
        if (mixedStreamLayoutRegionConfig == null || (str = mixedStreamLayoutRegionConfig.userID) == null) {
            return "";
        }
        return str;
    }

    public String getMixedStreamLayoutRegionWtnStreamID(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        String str;
        if (mixedStreamLayoutRegionConfig == null || (str = mixedStreamLayoutRegionConfig.wtnStreamID) == null) {
            return "";
        }
        return str;
    }

    public double getMixedStreamLayoutSourceCropH(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0d;
        }
        return mixedStreamLayoutRegionConfig.sourceCrop.heightProportion;
    }

    public double getMixedStreamLayoutSourceCropW(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0d;
        }
        return mixedStreamLayoutRegionConfig.sourceCrop.widthProportion;
    }

    public double getMixedStreamLayoutSourceCropX(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0d;
        }
        return mixedStreamLayoutRegionConfig.sourceCrop.locationX;
    }

    public double getMixedStreamLayoutSourceCropY(MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig) {
        if (mixedStreamLayoutRegionConfig == null) {
            return 0.0d;
        }
        return mixedStreamLayoutRegionConfig.sourceCrop.locationY;
    }
}
