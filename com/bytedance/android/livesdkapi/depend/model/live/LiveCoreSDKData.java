package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LiveCoreSDKData extends FlexModelBase<ILiveCoreSDKData> implements ILiveCoreSDKData {

    @SerializedName("pull_data")
    public PullData pullData;

    @SerializedName("push_data")
    public PushData pushData;

    @SerializedName("size")
    public String size;

    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes25.dex */
    public static class GameABParams extends FlexModelBase<ILiveCoreSDKData.IGameABParams> implements ILiveCoreSDKData.IGameABParams {

        @SerializedName("default")
        public PushBase defaultResolution;

        @SerializedName("hd")
        public PushBase hd;

        @SerializedName("ld")
        public PushBase ld;

        @SerializedName("sd")
        public PushBase sd;

        @SerializedName("uhd")
        public PushBase uhd;

        @JsonAdapter(FlexModelJsonAdapter.class)
        /* loaded from: classes51.dex */
        public static class PushBase extends FlexModelBase<ILiveCoreSDKData.IGameABParams.IPushBase> implements ILiveCoreSDKData.IGameABParams.IPushBase {

            @SerializedName("PushBase")
            public ResolutionParams params;

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IPushBase
            public ResolutionParams getParams() {
                return this.params;
            }

            public PushBase() {
                super(ILiveCoreSDKData.IGameABParams.IPushBase.class);
            }
        }

        @JsonAdapter(FlexModelJsonAdapter.class)
        public static class ResolutionParams extends FlexModelBase<ILiveCoreSDKData.IGameABParams.IResolutionParams> implements ILiveCoreSDKData.IGameABParams.IResolutionParams {

            @SerializedName("defaultBitrate")
            public int defaultBitrate;

            @SerializedName("fps")
            public int fps;

            @SerializedName("gopSec")
            public int gopSec;

            @SerializedName("height")
            public int height;

            @SerializedName("maxBitrate")
            public int maxBitrate;

            @SerializedName("minBitrate")
            public int minBitrate;

            @SerializedName("width")
            public int width;

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IResolutionParams
            public int getDefaultBitrate() {
                return this.defaultBitrate;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IResolutionParams
            public int getFps() {
                return this.fps;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IResolutionParams
            public int getGopSec() {
                return this.gopSec;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IResolutionParams
            public int getHeight() {
                return this.height;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IResolutionParams
            public int getMaxBitrate() {
                return this.maxBitrate;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IResolutionParams
            public int getMinBitrate() {
                return this.minBitrate;
            }

            @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams.IResolutionParams
            public int getWidth() {
                return this.width;
            }

            public ResolutionParams() {
                super(ILiveCoreSDKData.IGameABParams.IResolutionParams.class);
            }
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams
        public PushBase getDefaultResolution() {
            return this.defaultResolution;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams
        public PushBase getHd() {
            return this.hd;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams
        public PushBase getLd() {
            return this.ld;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams
        public PushBase getSd() {
            return this.sd;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IGameABParams
        public PushBase getUhd() {
            return this.uhd;
        }

        public GameABParams() {
            super(ILiveCoreSDKData.IGameABParams.class);
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData.CameraHorizontalPosition")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class CameraHorizontalPosition extends FlexModelBase<ILiveCoreSDKData.ICameraHorizontalPosition> implements ILiveCoreSDKData.ICameraHorizontalPosition {

        @SerializedName("anchor")
        public int anchor;

        @SerializedName("h")
        public float h;

        @SerializedName("w")
        public float w;

        @SerializedName("x")
        public float x;

        @SerializedName("y")
        public float y;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.ICameraHorizontalPosition
        public int getAnchor() {
            return this.anchor;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.ICameraHorizontalPosition
        public float getH() {
            return this.h;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.ICameraHorizontalPosition
        public float getW() {
            return this.w;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.ICameraHorizontalPosition
        public float getX() {
            return this.x;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.ICameraHorizontalPosition
        public float getY() {
            return this.y;
        }

        public CameraHorizontalPosition() {
            super(ILiveCoreSDKData.ICameraHorizontalPosition.class);
            this.anchor = 2;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Clip")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Clip extends FlexModelBase<IClip> implements IClip {

        @SerializedName("h")
        public float h;

        @SerializedName("w")
        public float w;

        @SerializedName("x")
        public float x;

        @SerializedName("y")
        public float y;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public float getH() {
            return this.h;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public float getW() {
            return this.w;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public float getX() {
            return this.x;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public float getY() {
            return this.y;
        }

        public Clip() {
            super(IClip.class);
            this.w = 3.0f;
            this.h = 4.0f;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public void setH(float f) {
            this.h = f;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public void setW(float f) {
            this.w = f;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public void setX(float f) {
            this.x = f;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IClip
        public void setY(float f) {
            this.y = f;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Display")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Display extends FlexModelBase<ILiveCoreSDKData.IDisplay> implements ILiveCoreSDKData.IDisplay {

        @SerializedName("scale_height")
        public int scaleHeight;

        @SerializedName("scale_width")
        public int scaleWidth;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IDisplay
        public int getScaleHeight() {
            return this.scaleHeight;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData.IDisplay
        public int getScaleWidth() {
            return this.scaleWidth;
        }

        public Display() {
            super(ILiveCoreSDKData.IDisplay.class);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Display{scaleWidth=");
            sb.append(this.scaleWidth);
            sb.append(", scaleHeight=");
            sb.append(this.scaleHeight);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public void setScaleHeight(int i) {
            this.scaleHeight = i;
        }

        public void setScaleWidth(int i) {
            this.scaleWidth = i;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Extension")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Extension extends FlexModelBase<IExtension> implements IExtension {

        @SerializedName("camera_clip")
        public Clip cameraClip;

        @SerializedName("camera_clip_custom")
        public Clip cameraClipCustom;

        @SerializedName("camera_hidden")
        public int cameraHidden;

        @SerializedName("camera_horizontal_hidden")
        public int cameraHorizontalHidden;

        @SerializedName("camera_horizontal_position")
        public CameraHorizontalPosition cameraHorizontalPosition;

        @SerializedName("camera_horizontal_type")
        public int cameraHorizontalType;

        @SerializedName("camera_vertical_type")
        public int cameraVerticalType;

        @SerializedName("display_mode")
        public int displayMode;

        @SerializedName("game_clip")
        public Clip gameClip;

        @SerializedName("game_hidden")
        public int gameHidden;

        @SerializedName("game_room_id")
        public String gameRoomIdStr;

        @SerializedName("layout")
        public int layout;

        @SerializedName("multi_view_data")
        public String multiViewData;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public Clip getCameraClip() {
            return this.cameraClip;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public IClip getCameraClipCustom() {
            return this.cameraClipCustom;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public int getCameraHidden() {
            return this.cameraHidden;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public int getCameraHorizontalHidden() {
            return this.cameraHorizontalHidden;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public ILiveCoreSDKData.ICameraHorizontalPosition getCameraHorizontalPosition() {
            return this.cameraHorizontalPosition;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public int getCameraHorizontalType() {
            return this.cameraHorizontalType;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public int getCameraVerticalType() {
            return this.cameraVerticalType;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public int getDisplayMode() {
            return this.displayMode;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public Clip getGameClip() {
            return this.gameClip;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public int getGameHidden() {
            return this.gameHidden;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public String getGameRoomIdStr() {
            return this.gameRoomIdStr;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public int getLayout() {
            return this.layout;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IExtension
        public String getMultiViewData() {
            return this.multiViewData;
        }

        public Extension() {
            super(IExtension.class);
            this.gameRoomIdStr = "";
            this.multiViewData = "";
        }

        public void setCameraClip(Clip clip) {
            this.cameraClip = clip;
        }

        public void setCameraHidden(int i) {
            this.cameraHidden = i;
        }

        public void setGameClip(Clip clip) {
            this.gameClip = clip;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Options extends FlexModelBase<IOptions> implements IOptions {

        @SerializedName("default_quality")
        public Quality defaultQuality;

        @SerializedName("qualities")
        public List<Quality> qualityList;

        @SerializedName("vpass_default")
        public boolean vPassDefault;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IOptions
        public Quality getDefaultQuality() {
            return this.defaultQuality;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IOptions
        public boolean getVPassDefault() {
            return this.vPassDefault;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IOptions
        public List<Quality> getQualityList() {
            return ModelXCastToKt.castToRealModelList(this.qualityList);
        }

        public Options() {
            super(IOptions.class);
            this.defaultQuality = new Quality();
            this.qualityList = new ArrayList();
        }

        public void setDefaultQuality(Quality quality) {
            this.defaultQuality = quality;
        }

        public void setQualityList(List<Quality> list) {
            this.qualityList = ModelXCastToKt.castToRealModelList(list);
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData.PlayInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes34.dex */
    public static class PlayInfo extends FlexModelBase<IPlayInfo> implements IPlayInfo {

        @SerializedName("quality_name")
        public String qualitySdkKey;

        @SerializedName("url")
        public String url;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPlayInfo
        public String getQualitySdkKey() {
            return this.qualitySdkKey;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPlayInfo
        public String getUrl() {
            return this.url;
        }

        public PlayInfo() {
            super(IPlayInfo.class);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPlayInfo
        public void setQualitySdkKey(String str) {
            this.qualitySdkKey = str;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPlayInfo
        public void setUrl(String str) {
            this.url = str;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class PullData extends FlexModelBase<IPullData> implements IPullData {

        @SerializedName("codec")
        public String codec;

        @SerializedName("display")
        public Display display;

        @SerializedName("extension")
        public Extension extension;

        @SerializedName("Flv")
        public List<PlayInfo> flv;

        @SerializedName("Hls")
        public List<PlayInfo> hls;

        @SerializedName("hls_data_unencrypted")
        public Map<String, String> hlsDataUnencrypted;

        @SerializedName("kind")
        public int kind;

        @SerializedName("options")
        public Options options;

        @SerializedName("stream_data")
        public String streamData;

        @SerializedName("version")
        public int version;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public String getCodec() {
            return this.codec;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public Display getDisplay() {
            return this.display;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public Extension getExtension() {
            return this.extension;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public Map<String, String> getHlsDataUnencrypted() {
            return this.hlsDataUnencrypted;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public int getKind() {
            return this.kind;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public Options getOptions() {
            return this.options;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public String getStreamData() {
            return this.streamData;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public int getVersion() {
            return this.version;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public List<PlayInfo> getFlv() {
            return ModelXCastToKt.castToRealModelList(this.flv);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPullData
        public List<PlayInfo> getHls() {
            return ModelXCastToKt.castToRealModelList(this.hls);
        }

        public PullData() {
            super(IPullData.class);
            this.options = new Options();
        }

        public void setCodec(String str) {
            this.codec = str;
        }

        public void setDisplay(Display display) {
            this.display = display;
        }

        public void setExtension(Extension extension) {
            this.extension = extension;
        }

        public void setFlv(List<PlayInfo> list) {
            this.flv = list;
        }

        public void setHls(List<PlayInfo> list) {
            this.hls = list;
        }

        public void setHlsDataUnencrypted(Map<String, String> map) {
            this.hlsDataUnencrypted = map;
        }

        public void setKind(int i) {
            this.kind = i;
        }

        public void setOptions(Options options) {
            this.options = options;
        }

        public void setStreamData(String str) {
            this.streamData = str;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PushData")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class PushData extends FlexModelBase<IPushData> implements IPushData {

        @SerializedName("pre_schedule")
        public boolean preSchedule;

        @SerializedName("push_stream_level")
        public int pushStreamLevel;

        @SerializedName("resolution_params")
        public Map<String, ResolutionParams> resolutionParams;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPushData
        public int getPushStreamLevel() {
            return this.pushStreamLevel;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPushData
        public boolean isPreSchedule() {
            return this.preSchedule;
        }

        public PushData() {
            super(IPushData.class);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPushData
        public Map<String, ResolutionParams> getResolutionParams() {
            return ModelXCastToKt.LIZ(this.resolutionParams);
        }

        public void setPreSchedule(boolean z) {
            this.preSchedule = z;
        }

        public void setPushStreamLevel(int i) {
            this.pushStreamLevel = i;
        }

        public void setResolutionParams(Map<String, ResolutionParams> map) {
            this.resolutionParams = map;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options.Quality")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Quality extends FlexModelBase<IQuality> implements IQuality {

        @SerializedName("disable")
        public int disable;
        public boolean enable;

        @SerializedName("v_codec")
        public String encodeFormat;

        @SerializedName("fps")
        public int fps;

        @SerializedName("level")
        public int level;

        @SerializedName("name")
        public String name;

        @SerializedName("resolution")
        public String resolution;

        @SerializedName("sdk_key")
        public String sdkKey;

        @SerializedName("additional_content")
        public String subName;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality, X.InterfaceC20886516hY
        public int getDisable() {
            return this.disable;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality
        public String getEncodeFormat() {
            return this.encodeFormat;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality
        public int getFps() {
            return this.fps;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality
        public int getLevel() {
            return this.level;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality
        public String getName() {
            return this.name;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality
        public String getResolution() {
            return this.resolution;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality, X.InterfaceC20886516hY
        public String getSdkKey() {
            return this.sdkKey;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality
        public String getSubName() {
            return this.subName;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IQuality
        public boolean isEnable() {
            return this.enable;
        }

        public Quality() {
            super(IQuality.class);
            this.name = "";
            this.subName = "";
            this.sdkKey = "";
            this.resolution = "";
            this.encodeFormat = "";
            this.enable = true;
        }

        public void setDisable(int i) {
            this.disable = i;
        }

        public void setEnable(boolean z) {
            this.enable = z;
        }

        public void setEncodeFormat(String str) {
            this.encodeFormat = str;
        }

        public void setFps(int i) {
            this.fps = i;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setResolution(String str) {
            this.resolution = str;
        }

        public void setSdkKey(String str) {
            this.sdkKey = str;
        }

        public void setSubName(String str) {
            this.subName = str;
        }
    }

    @ProtoMessage("webcast.data.StreamUrl.LiveCoreSDKData.PushData.ResolutionParams")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ResolutionParams extends FlexModelBase<IResolutionParams> implements IResolutionParams {

        @SerializedName("default_bitrate")
        public int defaultBitrate;

        @SerializedName("fps")
        public int fps;

        @IgnoreProtoFieldCheck
        @SerializedName("gopSec")
        public int gopSec;

        @SerializedName("height")
        public int height;

        @SerializedName("max_bitrate")
        public int maxBitrate;

        @SerializedName("min_bitrate")
        public int minBitrate;

        @SerializedName("width")
        public int width;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IResolutionParams
        public int getDefaultBitrate() {
            return this.defaultBitrate;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IResolutionParams
        public int getFps() {
            return this.fps;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IResolutionParams
        public int getGopSec() {
            return this.gopSec;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IResolutionParams
        public int getHeight() {
            return this.height;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IResolutionParams
        public int getMaxBitrate() {
            return this.maxBitrate;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IResolutionParams
        public int getMinBitrate() {
            return this.minBitrate;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IResolutionParams
        public int getWidth() {
            return this.width;
        }

        public ResolutionParams() {
            super(IResolutionParams.class);
        }

        public void setDefaultBitrate(int i) {
            this.defaultBitrate = i;
        }

        public void setFps(int i) {
            this.fps = i;
        }

        public void setGopSec(int i) {
            this.gopSec = i;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setMaxBitrate(int i) {
            this.maxBitrate = i;
        }

        public void setMinBitrate(int i) {
            this.minBitrate = i;
        }

        public void setWidth(int i) {
            this.width = i;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData
    public PullData getPullData() {
        return this.pullData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData
    public IPushData getPushData() {
        return this.pushData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData
    public String getSize() {
        return this.size;
    }

    public LiveCoreSDKData() {
        super(ILiveCoreSDKData.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData
    public Quality getDefaultQuality() {
        PullData pullData = this.pullData;
        if (pullData != null && pullData.getOptions() != null) {
            return this.pullData.getOptions().defaultQuality;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData
    public List<Quality> getQualityList() {
        PullData pullData = this.pullData;
        if (pullData != null && pullData.getOptions() != null) {
            return ModelXCastToKt.castToRealModelList(this.pullData.getOptions().getQualityList());
        }
        return null;
    }

    public void setPullData(PullData pullData) {
        this.pullData = pullData;
    }

    public void setSize(String str) {
        this.size = str;
    }
}
