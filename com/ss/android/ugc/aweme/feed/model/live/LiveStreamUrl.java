package com.ss.android.ugc.aweme.feed.model.live;

import X.C404380Fmb;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveCoreSDKData;
import com.ss.android.ugc.aweme.feed.model.live.StreamUrlStruct;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes51.dex */
public class LiveStreamUrl implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveStreamUrl> CREATOR = new C445510HSg(LiveStreamUrl.class);
    public String bindNodeRtmpUrl;

    @SerializedName("candidate_resolution")
    public List<String> candidateResolution;

    @SerializedName("rtmp_pull_url_params")
    public String defaultPullSdkParams;
    public String defaultQualityName;

    @SerializedName("default_resolution")
    public String defaultResolution;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public LiveStreamUrlExtra extra;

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

    @SerializedName("play")
    public StreamUrlStruct.PlaySetting play;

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
    public final LinkedList<LiveCoreSDKData.Quality> qualityList;
    public final LinkedHashMap<String, String> qualityMap;

    @SerializedName("resolution_name")
    public Map<String, String> resolutionName;

    @SerializedName("rtmp_pull_url")
    public String rtmp_pull_url;

    @SerializedName("rtmp_push_url")
    public String rtmp_push_url;
    public final LinkedHashMap<String, String> sdkParamsMap;

    @SerializedName("stream_orientation")
    public int streamOrientation;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.idStr);
        parcel.writeInt(this.provider);
        parcel.writeString(this.rtmp_push_url);
        parcel.writeStringList(this.pushUrlList);
        parcel.writeString(this.rtmp_pull_url);
        parcel.writeMap(this.flvPullUrl);
        parcel.writeMap(this.resolutionName);
        parcel.writeMap(this.pullSdkParams);
        parcel.writeStringList(this.candidateResolution);
        parcel.writeString(this.defaultResolution);
        parcel.writeParcelable(this.extra, i);
        parcel.writeString(this.defaultPullSdkParams);
        parcel.writeString(this.pushSdkParams);
        parcel.writeParcelable(this.liveCoreSDKData, i);
        parcel.writeInt(this.streamOrientation);
        parcel.writeMap(this.pullDatas);
        parcel.writeParcelable(this.play, i);
        parcel.writeString(this.ngbRTMPUrl);
        parcel.writeString(this.bindNodeRtmpUrl);
        parcel.writeMap(this.qualityMap);
        parcel.writeMap(this.sdkParamsMap);
        parcel.writeList(this.qualityList);
        parcel.writeString(this.defaultQualityName);
        parcel.writeString(this.lowestQualityName);
        parcel.writeParcelable(this.multiDefaultQuality, i);
        parcel.writeParcelable(this.multiLowestQuality, i);
    }

    public String getBindNodeRtmpUrl() {
        return this.bindNodeRtmpUrl;
    }

    public String getDefaultQuality() {
        return this.defaultQualityName;
    }

    public LiveStreamUrlExtra getExtra() {
        return this.extra;
    }

    public long getId() {
        return this.id;
    }

    public String getIdStr() {
        return this.idStr;
    }

    public LiveCoreSDKData getLiveCoreSDKData() {
        return this.liveCoreSDKData;
    }

    public String getLowestQuality() {
        return this.lowestQualityName;
    }

    public StreamUrlStruct.PlaySetting getPlay() {
        return this.play;
    }

    public int getProvider() {
        return this.provider;
    }

    public Map<String, LiveCoreSDKData.PullData> getPullDatas() {
        return this.pullDatas;
    }

    public String getPushSdkParams() {
        return this.pushSdkParams;
    }

    public List<String> getPushUrlList() {
        return this.pushUrlList;
    }

    public List<LiveCoreSDKData.Quality> getQualityList() {
        return this.qualityList;
    }

    public String getRtmpPullUrl() {
        return this.rtmp_pull_url;
    }

    public int getStreamOrientation() {
        return this.streamOrientation;
    }

    public Set<String> getQualities() {
        return this.qualityMap.keySet();
    }

    public String getMultiStreamDefaultQualityName() {
        LiveCoreSDKData.Quality quality = this.multiDefaultQuality;
        if (quality == null) {
            return "";
        }
        return quality.name;
    }

    public String getMultiStreamLowestQualityName() {
        LiveCoreSDKData.Quality quality = this.multiLowestQuality;
        if (quality == null) {
            return "";
        }
        return quality.name;
    }

    public String getPullSdkParams() {
        Map<String, String> map = this.pullSdkParams;
        if (map != null) {
            return map.get("ORIGIN");
        }
        return null;
    }

    public String getRtmpPushUrl() {
        if (C404380Fmb.LIZJ(this.ngbRTMPUrl)) {
            return this.rtmp_push_url;
        }
        return this.ngbRTMPUrl;
    }

    public boolean isPullUrlValid() {
        validatePullUrl();
        return !this.qualityMap.isEmpty();
    }

    public String getMultiStreamData() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getPullData() != null) {
            return this.liveCoreSDKData.getPullData().getStreamData();
        }
        return null;
    }

    public String getMultiStreamDefaultQualitySdkKey() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getDefaultQuality() != null) {
            return this.liveCoreSDKData.getDefaultQuality().sdkKey;
        }
        return null;
    }

    public boolean isMultiPullDataValid() {
        if (this.liveCoreSDKData == null) {
            return false;
        }
        validateMultiPullData();
        return !this.qualityList.isEmpty();
    }

    public LiveStreamUrl() {
        this.qualityMap = new LinkedHashMap<>();
        this.sdkParamsMap = new LinkedHashMap<>();
        this.qualityList = new LinkedList<>();
        this.defaultQualityName = null;
        this.lowestQualityName = null;
        this.multiDefaultQuality = null;
        this.multiLowestQuality = null;
    }

    public void validateMultiPullData() {
        this.multiDefaultQuality = null;
        this.multiLowestQuality = null;
        this.qualityList.clear();
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData == null) {
            return;
        }
        if (!C404380Fmb.LIZLLL(liveCoreSDKData.getQualityList())) {
            for (LiveCoreSDKData.Quality quality : this.liveCoreSDKData.getQualityList()) {
                this.qualityList.add(quality);
                if (this.multiLowestQuality == null) {
                    this.multiLowestQuality = quality;
                }
            }
        }
        this.multiDefaultQuality = this.liveCoreSDKData.getDefaultQuality();
        if (this.qualityList.isEmpty()) {
            LiveCoreSDKData.Quality quality2 = this.multiDefaultQuality;
            this.multiLowestQuality = quality2;
            this.qualityList.add(quality2);
        }
    }

    public void validatePullUrl() {
        String str;
        String str2;
        this.qualityMap.clear();
        this.sdkParamsMap.clear();
        this.defaultQualityName = null;
        this.lowestQualityName = null;
        List<String> list = this.candidateResolution;
        if (list != null && this.resolutionName != null && this.flvPullUrl != null) {
            for (String str3 : list) {
                String str4 = this.resolutionName.get(str3);
                if (str4 != null && (str = this.flvPullUrl.get(str3)) != null) {
                    Map<String, String> map = this.pullSdkParams;
                    if (map == null) {
                        str2 = null;
                    } else {
                        str2 = map.get(str3);
                    }
                    this.qualityMap.put(str4, str);
                    this.sdkParamsMap.put(str4, str2);
                    if (str3.equals(this.defaultResolution) || this.defaultQualityName == null) {
                        this.defaultQualityName = str4;
                    }
                    if (this.lowestQualityName == null) {
                        this.lowestQualityName = str4;
                    }
                }
            }
        }
        if (this.qualityMap.isEmpty() && !TextUtils.isEmpty(this.rtmp_pull_url)) {
            this.defaultQualityName = "default";
            this.lowestQualityName = "default";
            this.qualityMap.put("default", this.rtmp_pull_url);
            this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamUrl{id=");
        sb.append(this.id);
        sb.append(", idStr='");
        sb.append(this.idStr);
        sb.append('\'');
        sb.append(", provider=");
        sb.append(this.provider);
        sb.append(", rtmpPushUrl='");
        sb.append(this.rtmp_push_url);
        sb.append('\'');
        sb.append(", pushUrlList=");
        sb.append(this.pushUrlList);
        sb.append(", rtmp_pull_url='");
        sb.append(this.rtmp_pull_url);
        sb.append('\'');
        sb.append(", flvPullUrl=");
        sb.append(this.flvPullUrl);
        sb.append(", resolutionName=");
        sb.append(this.resolutionName);
        sb.append(", pullSdkParams=");
        sb.append(this.pullSdkParams);
        sb.append(", candidateResolution=");
        sb.append(this.candidateResolution);
        sb.append(", defaultResolution='");
        sb.append(this.defaultResolution);
        sb.append('\'');
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", defaultPullSdkParams='");
        sb.append(this.defaultPullSdkParams);
        sb.append('\'');
        sb.append(", pushSdkParams='");
        sb.append(this.pushSdkParams);
        sb.append('\'');
        sb.append(", liveCoreSDKData=");
        sb.append(this.liveCoreSDKData);
        sb.append(", ngbRTMPUrl='");
        sb.append(this.ngbRTMPUrl);
        sb.append('\'');
        sb.append(", bindNodeRtmpUrl='");
        sb.append(this.bindNodeRtmpUrl);
        sb.append('\'');
        sb.append(", qualityMap=");
        sb.append(this.qualityMap);
        sb.append(", sdkParamsMap=");
        sb.append(this.sdkParamsMap);
        sb.append(", qualityList=");
        sb.append(this.qualityList);
        sb.append(", defaultQualityName='");
        sb.append(this.defaultQualityName);
        sb.append('\'');
        sb.append(", lowestQualityName='");
        sb.append(this.lowestQualityName);
        sb.append('\'');
        sb.append(", multiDefaultQuality=");
        sb.append(this.multiDefaultQuality);
        sb.append(", multiLowestQuality=");
        sb.append(this.multiLowestQuality);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBindNodeRtmpUrl(String str) {
        this.bindNodeRtmpUrl = str;
    }

    public void setCandidateResolution(ArrayList<String> arrayList) {
        this.candidateResolution = arrayList;
    }

    public void setDefaultResolution(String str) {
        this.defaultResolution = str;
    }

    public void setExtra(LiveStreamUrlExtra liveStreamUrlExtra) {
        this.extra = liveStreamUrlExtra;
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

    public void setPlay(StreamUrlStruct.PlaySetting playSetting) {
        this.play = playSetting;
    }

    public void setProvider(int i) {
        this.provider = i;
    }

    public void setPullDatas(Map<String, LiveCoreSDKData.PullData> map) {
        this.pullDatas = map;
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
        this.rtmp_pull_url = str;
    }

    public void setRtmpPushUrl(String str) {
        this.rtmp_push_url = str;
    }

    public void setStreamOrientation(int i) {
        this.streamOrientation = i;
    }

    public LiveStreamUrl(Parcel parcel) {
        this.qualityMap = new LinkedHashMap<>();
        this.sdkParamsMap = new LinkedHashMap<>();
        this.qualityList = new LinkedList<>();
        this.defaultQualityName = null;
        this.lowestQualityName = null;
        this.multiDefaultQuality = null;
        this.multiLowestQuality = null;
        this.id = parcel.readLong();
        this.idStr = parcel.readString();
        this.provider = parcel.readInt();
        this.rtmp_push_url = parcel.readString();
        this.pushUrlList = parcel.createStringArrayList();
        this.rtmp_pull_url = parcel.readString();
        this.flvPullUrl = parcel.readHashMap(LiveStreamUrl.class.getClassLoader());
        this.resolutionName = parcel.readHashMap(LiveStreamUrl.class.getClassLoader());
        this.pullSdkParams = parcel.readHashMap(LiveStreamUrl.class.getClassLoader());
        this.candidateResolution = parcel.createStringArrayList();
        this.defaultResolution = parcel.readString();
        this.extra = (LiveStreamUrlExtra) parcel.readParcelable(LiveStreamUrlExtra.class.getClassLoader());
        this.defaultPullSdkParams = parcel.readString();
        this.pushSdkParams = parcel.readString();
        this.liveCoreSDKData = (LiveCoreSDKData) parcel.readParcelable(LiveCoreSDKData.class.getClassLoader());
        this.streamOrientation = parcel.readInt();
        this.pullDatas = parcel.readHashMap(LiveStreamUrl.class.getClassLoader());
        this.play = (StreamUrlStruct.PlaySetting) parcel.readParcelable(StreamUrlStruct.PlaySetting.class.getClassLoader());
        this.ngbRTMPUrl = parcel.readString();
        this.bindNodeRtmpUrl = parcel.readString();
        AutoParcelManager.getInstance().getClass();
        if (AutoParcelManager.LIZ(parcel)) {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            this.qualityMap = linkedHashMap;
            parcel.readMap(linkedHashMap, LiveStreamUrl.class.getClassLoader());
        } else {
            this.qualityMap = null;
        }
        AutoParcelManager.getInstance().getClass();
        if (AutoParcelManager.LIZ(parcel)) {
            LinkedHashMap<String, String> linkedHashMap2 = new LinkedHashMap<>();
            this.sdkParamsMap = linkedHashMap2;
            parcel.readMap(linkedHashMap2, LiveStreamUrl.class.getClassLoader());
        } else {
            this.sdkParamsMap = null;
        }
        AutoParcelManager.getInstance().getClass();
        if (AutoParcelManager.LIZ(parcel)) {
            LinkedList<LiveCoreSDKData.Quality> linkedList = new LinkedList<>();
            this.qualityList = linkedList;
            parcel.readList(linkedList, LiveStreamUrl.class.getClassLoader());
        } else {
            this.qualityList = null;
        }
        this.defaultQualityName = parcel.readString();
        this.lowestQualityName = parcel.readString();
        this.multiDefaultQuality = (LiveCoreSDKData.Quality) parcel.readParcelable(LiveCoreSDKData.Quality.class.getClassLoader());
        this.multiLowestQuality = (LiveCoreSDKData.Quality) parcel.readParcelable(LiveCoreSDKData.Quality.class.getClassLoader());
    }
}
