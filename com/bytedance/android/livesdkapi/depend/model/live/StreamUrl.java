package com.bytedance.android.livesdkapi.depend.model.live;

import X.C444270HNm;
import android.text.TextUtils;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@ProtoMessage("webcast.data.StreamUrl")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class StreamUrl extends FlexModelBase<IBaseStreamUrl> implements IBaseStreamUrl {
    public String bindNodeRtmpUrl;

    @SerializedName("candidate_resolution")
    public List<String> candidateResolution;

    @SerializedName("rtmp_pull_url_params")
    public String defaultPullSdkParams;
    public String defaultQualityName;

    @SerializedName("default_resolution")
    public String defaultResolution;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public StreamUrlExtra extra;

    @SerializedName("flv_pull_url")
    public Map<String, String> flvPullUrl;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("live_core_sdk_data")
    public LiveCoreSDKData liveCoreSDKData;
    public String lowestQualityName;
    public LiveCoreSDKData.Quality multiDefaultQuality;
    public LiveCoreSDKData.Quality multiLowestQuality;
    public String ngbRTMPUrl;

    @SerializedName("open_stream_url_encrypt")
    public OpenStreamUrlEncrypt openStreamUrlEncrypt;

    @SerializedName("play")
    public PlaySetting play;

    @SerializedName("provider")
    public int provider;

    @SerializedName("pull_datas")
    public Map<String, LiveCoreSDKData.PullData> pullDatas;

    @SerializedName("flv_pull_url_params")
    public Map<String, String> pullSdkParams;

    @SerializedName("rtmp_push_url_params")
    public String pushSdkParams;

    @SerializedName("push_urls")
    public List<String> pushUrlList;
    public final List<LiveCoreSDKData.Quality> qualityList;
    public final LinkedHashMap<String, String> qualityMap;

    @SerializedName("resolution_name")
    public Map<String, String> resolutionName;

    @SerializedName("rtmp_pull_url")
    public String rtmpPullUrl;

    @SerializedName("rtmp_push_url")
    public String rtmpPushUrl;
    public final LinkedHashMap<String, String> sdkParamsMap;

    @SerializedName("stream_control_type")
    public int streamControlType;

    @SerializedName("stream_orientation")
    public int streamOrientation;

    @SerializedName("vr_type")
    public int vrType;

    @ProtoMessage("webcast.data.OpenStreamUrlEncrypt")
    public static class OpenStreamUrlEncrypt implements Serializable {

        @SerializedName("Flv")
        public List<LiveCoreSDKData.PlayInfo> flv;

        @SerializedName("flv_pull_url")
        public Map<String, String> flvPullUrl;

        @SerializedName("Hls")
        public List<LiveCoreSDKData.PlayInfo> hls;

        @SerializedName("pull_datas")
        public Map<String, LiveCoreSDKData.PullData> pullDatas;

        @SerializedName("rtmp_pull_url")
        public String rtmpPullUrl;

        @SerializedName("stream_data")
        public String streamData;
    }

    @ProtoMessage("webcast.data.StreamUrl.PlaySetting")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class PlaySetting extends FlexModelBase<IPlaySetting> implements IPlaySetting {

        @SerializedName("horizontal")
        public String horizontal;

        @SerializedName("vertical")
        public String vertical;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPlaySetting
        public String getHorizontal() {
            return this.horizontal;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.IPlaySetting
        public String getVertical() {
            return this.vertical;
        }

        public PlaySetting() {
            super(IPlaySetting.class);
        }

        public void setHorizontal(String str) {
            this.horizontal = str;
        }

        public void setVertical(String str) {
            this.vertical = str;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getBindNodeRtmpUrl() {
        return this.bindNodeRtmpUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public List<String> getCandidateResolution() {
        return this.candidateResolution;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getDefaultPullSdkParams() {
        return this.defaultPullSdkParams;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getDefaultQuality() {
        return this.defaultQualityName;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getDefaultResolutionFlex() {
        return this.defaultResolution;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public StreamUrlExtra getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public Map<String, String> getFlvPullUrl() {
        return this.flvPullUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getIdStr() {
        return this.idStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public LiveCoreSDKData getLiveCoreSDKData() {
        return this.liveCoreSDKData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getLowestQuality() {
        return this.lowestQualityName;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public IPlaySetting getPlay() {
        return this.play;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public int getProvider() {
        return this.provider;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public Map<String, String> getPullSdkParamsMap() {
        return this.pullSdkParams;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getPushSdkParams() {
        return this.pushSdkParams;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public List<String> getPushUrlList() {
        return this.pushUrlList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public List<LiveCoreSDKData.Quality> getQualityList() {
        return this.qualityList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public Map<String, String> getResolutionName() {
        return this.resolutionName;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getRtmpPullUrl() {
        return this.rtmpPullUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public int getStreamOrientation() {
        return this.streamOrientation;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public int getVrType() {
        return this.vrType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public Map<String, IPullData> getPullDatas() {
        return ModelXCastToKt.LIZ(this.pullDatas);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public Set<String> getQualities() {
        return this.qualityMap.keySet();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public boolean hasLiveCoreSDKData() {
        if (this.liveCoreSDKData != null) {
            return true;
        }
        return false;
    }

    public boolean isEncryptStreamUrl() {
        if (this.openStreamUrlEncrypt != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getCompoundStreamData() {
        LiveCoreSDKData.PullData realPullData = getRealPullData();
        if (realPullData == null) {
            return getMultiStreamData();
        }
        return realPullData.streamData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getMultiStreamDefaultQualityName() {
        LiveCoreSDKData.Quality quality = this.multiDefaultQuality;
        if (quality == null) {
            return "";
        }
        return quality.name;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getMultiStreamLowestQualityName() {
        LiveCoreSDKData.Quality quality = this.multiLowestQuality;
        if (quality == null) {
            return "";
        }
        return quality.name;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getPullSdkParams() {
        Map<String, String> map = this.pullSdkParams;
        if (map != null) {
            return map.get("ORIGIN");
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getRtmpPushUrl() {
        if (StringUtils.isEmpty(this.ngbRTMPUrl)) {
            return this.rtmpPushUrl;
        }
        return this.ngbRTMPUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public boolean isCompoundScene() {
        LiveCoreSDKData.PullData realPullData = getRealPullData();
        if (realPullData != null && realPullData.kind == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public boolean isPullUrlValid() {
        validatePullUrl();
        return !this.qualityMap.isEmpty();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public int getCompoundSceneType() {
        LiveCoreSDKData.Extension extension = getExtension();
        if (extension != null) {
            int i = extension.layout;
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return 2;
            }
            if (i == 10) {
                return 3;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getCompoundStreamDefaultQualitySdkKey() {
        LiveCoreSDKData.Options options;
        LiveCoreSDKData.Quality quality;
        LiveCoreSDKData.PullData realPullData = getRealPullData();
        if (realPullData != null && (options = realPullData.options) != null && (quality = options.defaultQuality) != null) {
            return quality.sdkKey;
        }
        return getMultiStreamDefaultQualitySdkKey();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getDefaultDefinition() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getDefaultQuality() != null) {
            return this.liveCoreSDKData.getDefaultQuality().name;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getMultiStreamDefaultQualitySdkKey() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getDefaultQuality() != null) {
            return this.liveCoreSDKData.getDefaultQuality().sdkKey;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public boolean isMultiPullDataValid() {
        if (this.liveCoreSDKData == null) {
            return false;
        }
        validateMultiPullData();
        return !this.qualityList.isEmpty();
    }

    public StreamUrl() {
        super(IBaseStreamUrl.class);
        this.qualityMap = new LinkedHashMap<>();
        this.sdkParamsMap = new LinkedHashMap<>();
        this.qualityList = new ArrayList();
        this.defaultQualityName = null;
        this.lowestQualityName = null;
        this.multiDefaultQuality = null;
        this.multiLowestQuality = null;
    }

    private LiveCoreSDKData.PullData getRealPullData() {
        Map<String, LiveCoreSDKData.PullData> map;
        try {
            PlaySetting playSetting = this.play;
            if (playSetting == null) {
                return null;
            }
            String str = playSetting.vertical;
            if (!"main".equals(str) && (map = this.pullDatas) != null) {
                return map.get(str);
            }
            LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
            if (liveCoreSDKData == null) {
                return null;
            }
            return liveCoreSDKData.pullData;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.str9", "grea1puld", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public LiveCoreSDKData.Extension getExtension() {
        PlaySetting playSetting;
        String str;
        LiveCoreSDKData.PullData pullData;
        LiveCoreSDKData.Extension extension = null;
        try {
            Map<String, LiveCoreSDKData.PullData> map = this.pullDatas;
            if (map == null || (playSetting = this.play) == null || (str = playSetting.vertical) == null || (pullData = map.get(str)) == null) {
                return null;
            }
            extension = pullData.extension;
            return extension;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv4.dep.mo.l.str9", "gext5", "java/lang/Throwable", ProfileManager.VERSION);
            return extension;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getMultiStreamData() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getPullData() != null) {
            if (isEncryptStreamUrl()) {
                return this.openStreamUrlEncrypt.streamData;
            }
            return this.liveCoreSDKData.getPullData().getStreamData();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public boolean getVPassDefault() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getPullData() != null && this.liveCoreSDKData.getPullData().getOptions() != null) {
            return this.liveCoreSDKData.getPullData().getOptions().getVPassDefault();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getMultiStreamDataFromPullDatas() {
        PlaySetting playSetting;
        String str;
        PlaySetting playSetting2;
        String str2;
        OpenStreamUrlEncrypt openStreamUrlEncrypt = this.openStreamUrlEncrypt;
        if (openStreamUrlEncrypt != null) {
            Map<String, LiveCoreSDKData.PullData> map = openStreamUrlEncrypt.pullDatas;
            if (map == null || (playSetting2 = this.play) == null || (str2 = playSetting2.vertical) == null || map.get(str2) == null) {
                return null;
            }
            return map.get(this.play.vertical).streamData;
        }
        Map<String, LiveCoreSDKData.PullData> map2 = this.pullDatas;
        if (map2 == null || (playSetting = this.play) == null || (str = playSetting.vertical) == null || map2.get(str) == null) {
            return null;
        }
        return this.pullDatas.get(this.play.vertical).streamData;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public void validateMultiPullData() {
        LiveCoreSDKData.Options options;
        this.multiDefaultQuality = null;
        this.multiLowestQuality = null;
        this.qualityList.clear();
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.pullData != null) {
            LiveCoreSDKData.PullData realPullData = getRealPullData();
            LiveCoreSDKData.Options options2 = this.liveCoreSDKData.pullData.getOptions();
            if (isCompoundScene() && realPullData != null && (options = realPullData.options) != null && !Lists.isEmpty(options.getQualityList())) {
                options2 = realPullData.options;
            }
            if (options2 == null) {
                return;
            }
            if (!Lists.isEmpty(options2.getQualityList())) {
                for (LiveCoreSDKData.Quality quality : options2.getQualityList()) {
                    this.qualityList.add(quality);
                    if (this.multiLowestQuality == null) {
                        this.multiLowestQuality = quality;
                    }
                }
            }
            this.multiDefaultQuality = options2.getDefaultQuality();
            if (this.qualityList.isEmpty()) {
                LiveCoreSDKData.Quality quality2 = this.multiDefaultQuality;
                this.multiLowestQuality = quality2;
                this.qualityList.add(quality2);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public void validatePullUrl() {
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        String str4;
        this.qualityMap.clear();
        this.sdkParamsMap.clear();
        this.defaultQualityName = null;
        this.lowestQualityName = null;
        List<String> list = this.candidateResolution;
        if (list != null && this.resolutionName != null && this.flvPullUrl != null) {
            for (String str5 : list) {
                String str6 = this.resolutionName.get(str5);
                if (str6 != null && (str3 = this.flvPullUrl.get(str5)) != null) {
                    Map<String, String> map2 = this.pullSdkParams;
                    if (map2 == null) {
                        str4 = null;
                    } else {
                        str4 = map2.get(str5);
                    }
                    this.qualityMap.put(str6, str3);
                    this.sdkParamsMap.put(str6, str4);
                    if (str5.equals(this.defaultResolution) || this.defaultQualityName == null) {
                        this.defaultQualityName = str6;
                    }
                    if (this.lowestQualityName == null) {
                        this.lowestQualityName = str6;
                    }
                }
            }
        }
        if (LiveFlavorUtils.isDouyin && (map = this.resolutionName) != null && map.size() > 0 && !TextUtils.isEmpty(this.defaultResolution)) {
            String str7 = this.resolutionName.get(this.defaultResolution);
            this.defaultQualityName = str7;
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(this.rtmpPullUrl)) {
                if (this.qualityMap.isEmpty()) {
                    this.lowestQualityName = this.defaultQualityName;
                }
                this.qualityMap.put(this.defaultQualityName, this.rtmpPullUrl);
                this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
            }
        }
        if (this.qualityMap.isEmpty() && !TextUtils.isEmpty(this.rtmpPullUrl)) {
            this.defaultQualityName = "default";
            this.lowestQualityName = "default";
            this.qualityMap.put("default", this.rtmpPullUrl);
            this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
        }
        OpenStreamUrlEncrypt openStreamUrlEncrypt = this.openStreamUrlEncrypt;
        if (openStreamUrlEncrypt != null) {
            Map<String, String> map3 = openStreamUrlEncrypt.flvPullUrl;
            List<String> list2 = this.candidateResolution;
            if (list2 != null && this.resolutionName != null && map3 != null) {
                for (String str8 : list2) {
                    String str9 = this.resolutionName.get(str8);
                    if (str9 != null && (str = map3.get(str8)) != null) {
                        Map<String, String> map4 = this.pullSdkParams;
                        if (map4 == null) {
                            str2 = null;
                        } else {
                            str2 = map4.get(str8);
                        }
                        this.qualityMap.put(str9, str);
                        this.sdkParamsMap.put(str9, str2);
                        if (str8.equals(this.defaultResolution) || this.defaultQualityName == null) {
                            this.defaultQualityName = str9;
                        }
                        if (this.lowestQualityName == null) {
                            this.lowestQualityName = str9;
                        }
                    }
                }
            }
            String str10 = openStreamUrlEncrypt.rtmpPullUrl;
            Map<String, String> map5 = this.resolutionName;
            if (map5 != null && map5.size() > 0 && !TextUtils.isEmpty(this.defaultResolution)) {
                String str11 = this.resolutionName.get(this.defaultResolution);
                this.defaultQualityName = str11;
                if (!TextUtils.isEmpty(str11) && !TextUtils.isEmpty(str10)) {
                    if (this.qualityMap.isEmpty()) {
                        this.lowestQualityName = this.defaultQualityName;
                    }
                    this.qualityMap.put(this.defaultQualityName, str10);
                    this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
                }
            }
            if (this.qualityMap.isEmpty() && !TextUtils.isEmpty(str10)) {
                this.defaultQualityName = "default";
                this.lowestQualityName = "default";
                this.qualityMap.put("default", str10);
                this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
            }
        }
    }

    public void setBindNodeRtmpUrl(String str) {
        this.bindNodeRtmpUrl = str;
    }

    public void setCandidateResolution(List<String> list) {
        this.candidateResolution = list;
    }

    public void setDefaultResolution(String str) {
        this.defaultResolution = str;
    }

    public void setExtra(StreamUrlExtra streamUrlExtra) {
        this.extra = streamUrlExtra;
    }

    public void setFlvPullUrl(Map<String, String> map) {
        this.flvPullUrl = map;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIdStr(String str) {
        this.idStr = str;
    }

    @SerializedName("live_core_sdk_data")
    public void setLiveCoreSDKData(LiveCoreSDKData liveCoreSDKData) {
        this.liveCoreSDKData = liveCoreSDKData;
    }

    public void setNgbRTMPUrl(String str) {
        this.ngbRTMPUrl = str;
    }

    public void setProvider(int i) {
        this.provider = i;
    }

    @SerializedName("rtmp_push_url_params")
    public void setPushSdkParams(String str) {
        this.pushSdkParams = str;
    }

    @SerializedName("push_urls")
    public void setPushUrlList(List<String> list) {
        this.pushUrlList = list;
    }

    public void setResolutionName(Map<String, String> map) {
        this.resolutionName = map;
    }

    public void setRtmpPullUrl(String str) {
        this.rtmpPullUrl = str;
    }

    public void setRtmpPushUrl(String str) {
        this.rtmpPushUrl = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl
    public String getMultiStreamDataFromPullDatas(String str) {
        if (this.pullDatas == null || TextUtils.isEmpty(str) || this.pullDatas.get(str) == null) {
            return null;
        }
        return this.pullDatas.get(str).streamData;
    }

    public boolean decryptLiveUrl(String str) {
        LiveCoreSDKData.PullData pullData;
        try {
            OpenStreamUrlEncrypt openStreamUrlEncrypt = this.openStreamUrlEncrypt;
            if (openStreamUrlEncrypt != null && !TextUtils.isEmpty(str)) {
                LiveCoreSDKData liveCoreSDKData = getLiveCoreSDKData();
                if (liveCoreSDKData != null && (pullData = liveCoreSDKData.getPullData()) != null) {
                    pullData.setStreamData(C444270HNm.LIZ(openStreamUrlEncrypt.streamData, str));
                    decryptPlayInfo(str, pullData, openStreamUrlEncrypt.hls, openStreamUrlEncrypt.flv);
                }
                setRtmpPullUrl(C444270HNm.LIZ(openStreamUrlEncrypt.rtmpPullUrl, str));
                Map<String, String> map = openStreamUrlEncrypt.flvPullUrl;
                if (map != null && !map.isEmpty()) {
                    HashMap map2 = new HashMap();
                    for (String str2 : map.keySet()) {
                        map2.put(str2, C444270HNm.LIZ(map.get(str2), str));
                    }
                    setFlvPullUrl(map2);
                }
                Map<String, LiveCoreSDKData.PullData> map3 = openStreamUrlEncrypt.pullDatas;
                if (map3 != null && !map3.isEmpty()) {
                    HashMap map4 = new HashMap();
                    for (String str3 : map3.keySet()) {
                        LiveCoreSDKData.PullData pullData2 = map3.get(str3);
                        if (pullData2 != null) {
                            pullData2.setStreamData(C444270HNm.LIZ(pullData2.getStreamData(), str));
                            decryptPlayInfo(str, pullData2, pullData2.getHls(), pullData2.getFlv());
                            map4.put(str3, pullData2);
                        }
                    }
                    this.pullDatas = map4;
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv4.dep.mo.l.str9", "dec1livur", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public void decryptPlayInfo(String str, LiveCoreSDKData.PullData pullData, List<LiveCoreSDKData.PlayInfo> list, List<LiveCoreSDKData.PlayInfo> list2) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                LiveCoreSDKData.PlayInfo playInfo = list.get(i);
                if (playInfo != null) {
                    playInfo.setUrl(C444270HNm.LIZ(playInfo.getUrl(), str));
                }
            }
            pullData.setHls(list);
        }
        if (list2 != null) {
            for (int i2 = 0; i2 < list2.size(); i2++) {
                LiveCoreSDKData.PlayInfo playInfo2 = list2.get(i2);
                if (playInfo2 != null) {
                    playInfo2.setUrl(C444270HNm.LIZ(playInfo2.getUrl(), str));
                }
            }
            pullData.setFlv(list2);
        }
    }
}
