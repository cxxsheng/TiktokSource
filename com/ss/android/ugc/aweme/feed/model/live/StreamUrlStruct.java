package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.live.LiveCoreSDKData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public class StreamUrlStruct implements Serializable, Parcelable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("id")
    public String id;

    @SerializedName("live_core_sdk_data")
    public LiveCoreSDKData liveCoreSDKData;
    public LiveStreamUrlExtra liveStreamUrlExtra;

    @SerializedName("candidate_resolution")
    public List<String> mCandidateResolutionList;

    @SerializedName("default_resolution")
    public String mDefaultResolution;

    @SerializedName("flv_pull_url")
    public Map<String, String> mFlvPullUrlMap;

    @SerializedName("play")
    public PlaySetting play;

    @SerializedName("provider")
    public int provider;

    @SerializedName("pull_datas")
    public Map<String, LiveCoreSDKData.PullData> pullDatas;

    @SerializedName("rtmp_pull_url")
    public String rtmp_pull_url;

    @SerializedName("rtmp_push_url")
    public String rtmp_push_url;
    public String sdkParams;

    @SerializedName("sid")
    public long sid;

    @SerializedName("stream_orientation")
    public int streamOrientation;
    public static final Parcelable.Creator<StreamUrlStruct> CREATOR = new C445510HSg(StreamUrlStruct.class);
    public static final ProtoAdapter<StreamUrlStruct> ADAPTER = new ProtobufStreamUrlStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.sid);
        parcel.writeString(this.rtmp_pull_url);
        parcel.writeString(this.rtmp_push_url);
        parcel.writeInt(this.provider);
        parcel.writeMap(this.mFlvPullUrlMap);
        parcel.writeStringList(this.mCandidateResolutionList);
        parcel.writeString(this.mDefaultResolution);
        parcel.writeParcelable(this.liveCoreSDKData, i);
        parcel.writeInt(this.streamOrientation);
        parcel.writeMap(this.pullDatas);
        parcel.writeParcelable(this.play, i);
        parcel.writeParcelable(this.liveStreamUrlExtra, i);
        parcel.writeString(this.sdkParams);
        parcel.writeString(this.extra);
        parcel.writeString(this.id);
    }

    public static class PlaySetting implements Serializable, Parcelable {
        public static final Parcelable.Creator<PlaySetting> CREATOR = new C445510HSg(PlaySetting.class);

        @SerializedName("horizontal")
        public String horizontal;

        @SerializedName("vertical")
        public String vertical;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.horizontal);
            parcel.writeString(this.vertical);
        }

        public PlaySetting() {
        }

        public String getHorizontal() {
            return this.horizontal;
        }

        public String getVertical() {
            return this.vertical;
        }

        public void setHorizontal(String str) {
            this.horizontal = str;
        }

        public void setVertical(String str) {
            this.vertical = str;
        }

        public PlaySetting(Parcel parcel) {
            this.horizontal = parcel.readString();
            this.vertical = parcel.readString();
        }
    }

    public StreamUrlStruct() {
        this.sdkParams = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamUrlStruct{sid=");
        sb.append(this.sid);
        sb.append(", rtmp_pull_url='");
        sb.append(this.rtmp_pull_url);
        sb.append('\'');
        sb.append(", rtmp_push_url='");
        sb.append(this.rtmp_push_url);
        sb.append('\'');
        sb.append(", provider=");
        sb.append(this.provider);
        sb.append(", mFlvPullUrlMap=");
        sb.append(this.mFlvPullUrlMap);
        sb.append(", mCandidateResolutionList=");
        sb.append(this.mCandidateResolutionList);
        sb.append(", mDefaultResolution='");
        sb.append(this.mDefaultResolution);
        sb.append('\'');
        sb.append(", liveCoreSDKData=");
        sb.append(this.liveCoreSDKData);
        sb.append(", liveStreamUrlExtra=");
        sb.append(this.liveStreamUrlExtra);
        sb.append(", streamOrientation=");
        sb.append(this.streamOrientation);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public StreamUrlStruct(Parcel parcel) {
        this.sdkParams = "";
        this.sid = parcel.readLong();
        this.rtmp_pull_url = parcel.readString();
        this.rtmp_push_url = parcel.readString();
        this.provider = parcel.readInt();
        this.mFlvPullUrlMap = parcel.readHashMap(StreamUrlStruct.class.getClassLoader());
        this.mCandidateResolutionList = parcel.createStringArrayList();
        this.mDefaultResolution = parcel.readString();
        this.liveCoreSDKData = (LiveCoreSDKData) parcel.readParcelable(LiveCoreSDKData.class.getClassLoader());
        this.streamOrientation = parcel.readInt();
        this.pullDatas = parcel.readHashMap(StreamUrlStruct.class.getClassLoader());
        this.play = (PlaySetting) parcel.readParcelable(PlaySetting.class.getClassLoader());
        this.liveStreamUrlExtra = (LiveStreamUrlExtra) parcel.readParcelable(LiveStreamUrlExtra.class.getClassLoader());
        this.sdkParams = parcel.readString();
        this.extra = parcel.readString();
        this.id = parcel.readString();
    }
}
