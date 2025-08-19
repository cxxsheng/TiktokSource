package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public class LiveCoreSDKData implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveCoreSDKData> CREATOR = new C445510HSg(LiveCoreSDKData.class);

    @SerializedName("pull_data")
    public PullData pullData;

    @SerializedName("size")
    public String size;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.pullData, i);
        parcel.writeString(this.size);
    }

    public static class Clip implements Serializable, Parcelable {
        public static final Parcelable.Creator<Clip> CREATOR = new C445510HSg(Clip.class);

        @SerializedName("h")
        public float h;

        @SerializedName("w")
        public float w;

        @SerializedName("x")
        public float x;

        @SerializedName("y")
        public float y;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.x);
            parcel.writeFloat(this.y);
            parcel.writeFloat(this.w);
            parcel.writeFloat(this.h);
        }

        public float getH() {
            return this.h;
        }

        public float getW() {
            return this.w;
        }

        public float getX() {
            return this.x;
        }

        public float getY() {
            return this.y;
        }

        public Clip() {
            this.w = 3.0f;
            this.h = 4.0f;
        }

        public void setH(float f) {
            this.h = f;
        }

        public void setW(float f) {
            this.w = f;
        }

        public void setX(float f) {
            this.x = f;
        }

        public void setY(float f) {
            this.y = f;
        }

        public Clip(Parcel parcel) {
            this.w = 3.0f;
            this.h = 4.0f;
            this.x = parcel.readFloat();
            this.y = parcel.readFloat();
            this.w = parcel.readFloat();
            this.h = parcel.readFloat();
        }
    }

    public static class Extension implements Serializable, Parcelable {
        public static final Parcelable.Creator<Extension> CREATOR = new C445510HSg(Extension.class);

        @SerializedName("camera_clip")
        public Clip cameraClip;

        @SerializedName("camera_hidden")
        public int cameraHidden;

        @SerializedName("game_clip")
        public Clip gameClip;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.gameClip, i);
            parcel.writeParcelable(this.cameraClip, i);
            parcel.writeInt(this.cameraHidden);
        }

        public Extension() {
        }

        public Clip getCameraClip() {
            return this.cameraClip;
        }

        public int getCameraHidden() {
            return this.cameraHidden;
        }

        public Clip getGameClip() {
            return this.gameClip;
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

        public Extension(Parcel parcel) {
            this.gameClip = (Clip) parcel.readParcelable(Clip.class.getClassLoader());
            this.cameraClip = (Clip) parcel.readParcelable(Clip.class.getClassLoader());
            this.cameraHidden = parcel.readInt();
        }
    }

    public static class Options implements Serializable, Parcelable {
        public static final Parcelable.Creator<Options> CREATOR = new C445510HSg(Options.class);

        @SerializedName("default_quality")
        public Quality defaultQuality;

        @SerializedName("qualities")
        public List<Quality> qualityList;

        @SerializedName("vpass_default")
        public boolean vPassDefault;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.defaultQuality, i);
            parcel.writeTypedList(this.qualityList);
            parcel.writeByte(this.vPassDefault ? (byte) 1 : (byte) 0);
        }

        public Options() {
        }

        public Quality getDefaultQuality() {
            return this.defaultQuality;
        }

        public List<Quality> getQualityList() {
            return this.qualityList;
        }

        public boolean getVPassDefault() {
            return this.vPassDefault;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Options{defaultQuality=");
            sb.append(this.defaultQuality);
            sb.append(", qualityList=");
            sb.append(this.qualityList);
            sb.append(", vPassDefault=");
            sb.append(this.vPassDefault);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public void setDefaultQuality(Quality quality) {
            this.defaultQuality = quality;
        }

        public void setQualityList(List<Quality> list) {
            this.qualityList = list;
        }

        public Options(Parcel parcel) {
            boolean z;
            this.defaultQuality = (Quality) parcel.readParcelable(Quality.class.getClassLoader());
            this.qualityList = parcel.createTypedArrayList(Quality.CREATOR);
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.vPassDefault = z;
        }
    }

    public static class PullData implements Serializable, Parcelable {
        public static final Parcelable.Creator<PullData> CREATOR = new C445510HSg(PullData.class);

        @SerializedName("decrypt_licence")
        public String decryptLicence;

        @SerializedName("decrypt_url")
        public String decryptUrl;

        @SerializedName("extension")
        public Extension extension;

        @SerializedName("hls_data_unencrypted")
        public Map<String, String> hlsDataUnencrypted;

        @SerializedName("kind")
        public int kind;

        @SerializedName("options")
        public Options options;

        @SerializedName("stream_data")
        public String streamData;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.options, i);
            parcel.writeString(this.streamData);
            parcel.writeString(this.decryptUrl);
            parcel.writeString(this.decryptLicence);
            parcel.writeMap(this.hlsDataUnencrypted);
            parcel.writeInt(this.kind);
            parcel.writeParcelable(this.extension, i);
        }

        public PullData() {
        }

        public String getDecryptLicence() {
            return this.decryptLicence;
        }

        public String getDecryptUrl() {
            return this.decryptUrl;
        }

        public Extension getExtension() {
            return this.extension;
        }

        public Map<String, String> getHlsDataUnencrypted() {
            return this.hlsDataUnencrypted;
        }

        public int getKind() {
            return this.kind;
        }

        public Options getOptions() {
            return this.options;
        }

        public String getStreamData() {
            return this.streamData;
        }

        public String toString() {
            String string;
            Map<String, String> map = this.hlsDataUnencrypted;
            if (map != null) {
                string = map.toString();
            } else {
                string = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PullData{options=");
            sb.append(this.options);
            sb.append(", streamData='");
            sb.append(this.streamData);
            sb.append('\'');
            sb.append(", decryptUrl='");
            sb.append(this.decryptUrl);
            sb.append('\'');
            sb.append(", decryptLicence='");
            sb.append(this.decryptLicence);
            sb.append('\'');
            sb.append(", hlsDataUnencrypted='");
            sb.append(string);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public void setDecryptLicence(String str) {
            this.decryptLicence = str;
        }

        public void setDecryptUrl(String str) {
            this.decryptUrl = str;
        }

        public void setExtension(Extension extension) {
            this.extension = extension;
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

        public PullData(Parcel parcel) {
            this.options = (Options) parcel.readParcelable(Options.class.getClassLoader());
            this.streamData = parcel.readString();
            this.decryptUrl = parcel.readString();
            this.decryptLicence = parcel.readString();
            this.hlsDataUnencrypted = parcel.readHashMap(PullData.class.getClassLoader());
            this.kind = parcel.readInt();
            this.extension = (Extension) parcel.readParcelable(Extension.class.getClassLoader());
        }
    }

    public static class Quality implements Serializable, Parcelable {
        public static final Parcelable.Creator<Quality> CREATOR = new C445510HSg(Quality.class);

        @SerializedName("name")
        public String name;

        @SerializedName("sdk_key")
        public String sdkKey;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.name);
            parcel.writeString(this.sdkKey);
        }

        public Quality() {
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Quality{name='");
            sb.append(this.name);
            sb.append('\'');
            sb.append(", sdkKey='");
            sb.append(this.sdkKey);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public Quality(Parcel parcel) {
            this.name = parcel.readString();
            this.sdkKey = parcel.readString();
        }
    }

    public LiveCoreSDKData() {
    }

    public PullData getPullData() {
        return this.pullData;
    }

    public String getSize() {
        return this.size;
    }

    public Quality getDefaultQuality() {
        PullData pullData = this.pullData;
        if (pullData != null && pullData.getOptions() != null) {
            return this.pullData.getOptions().defaultQuality;
        }
        return null;
    }

    public List<Quality> getQualityList() {
        PullData pullData = this.pullData;
        if (pullData != null && pullData.getOptions() != null) {
            return this.pullData.getOptions().getQualityList();
        }
        return null;
    }

    public boolean getVPassDefault() {
        PullData pullData = this.pullData;
        if (pullData != null && pullData.getOptions() != null) {
            return this.pullData.getOptions().vPassDefault;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCoreSDKData{pullData=");
        sb.append(this.pullData);
        sb.append(",\nsize=");
        sb.append(this.size);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setPullData(PullData pullData) {
        this.pullData = pullData;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public LiveCoreSDKData(Parcel parcel) {
        this.pullData = (PullData) parcel.readParcelable(PullData.class.getClassLoader());
        this.size = parcel.readString();
    }
}
