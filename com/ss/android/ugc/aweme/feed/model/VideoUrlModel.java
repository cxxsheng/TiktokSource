package com.ss.android.ugc.aweme.feed.model;

import X.C13NO;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.BitrateAudioStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes36.dex */
public class VideoUrlModel extends UrlModel {
    public static final Parcelable.Creator<VideoUrlModel> CREATOR = new C445510HSg(VideoUrlModel.class);
    public static final long serialVersionUID = 4566748102483196885L;
    public transient C13NO a;
    public String aid;
    public float aspectRatio;
    public List<BitrateAudioStruct> audioBitrate;
    public transient AwemeHolder b;

    @SerializedName("bit_rate")
    public List<BitRate> bitRate;
    public String bitrateFormat;

    @SerializedName("cdn_url_expired")
    public long cdnUrlExpired;
    public int codecType;
    public long createTime;
    public DashVideoInfo dashVideoInfo;

    @SerializedName("duration")
    public double duration;
    public BitrateAudioStruct hitDashAudioBitrate;
    public BitRate hitDashVideoBitrate;
    public String mDashVideoId;
    public String mDashVideoModelString;
    public boolean mVr;
    public String meta;
    public String ratio;
    public String ratioUri;
    public String sourceId;

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.sourceId);
        parcel.writeString(this.ratio);
        parcel.writeByte(this.mVr ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.codecType);
        parcel.writeDouble(this.duration);
        parcel.writeTypedList(this.bitRate);
        parcel.writeTypedList(this.audioBitrate);
        parcel.writeString(this.meta);
        parcel.writeString(this.ratioUri);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.cdnUrlExpired);
        parcel.writeString(this.mDashVideoModelString);
        parcel.writeParcelable(this.dashVideoInfo, i);
        parcel.writeString(this.mDashVideoId);
        parcel.writeFloat(this.aspectRatio);
        parcel.writeParcelable(this.hitDashVideoBitrate, i);
        parcel.writeParcelable(this.hitDashAudioBitrate, i);
        parcel.writeString(this.bitrateFormat);
        parcel.writeString(this.aid);
    }

    public String getAid() {
        return this.aid;
    }

    public float getAspectRatio() {
        return this.aspectRatio;
    }

    public List<BitrateAudioStruct> getAudioBitrate() {
        return this.audioBitrate;
    }

    public String getBitrateFormat() {
        return this.bitrateFormat;
    }

    public long getCdnUrlExpired() {
        return this.cdnUrlExpired;
    }

    public int getCodecType() {
        return this.codecType;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDashVideoId() {
        return this.mDashVideoId;
    }

    public String getDashVideoModelStrDirectly() {
        return this.mDashVideoModelString;
    }

    public double getDuration() {
        return this.duration;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public String getFileCheckSum() {
        return this.fileCheckSum;
    }

    public C13NO getHitBitrate() {
        return this.a;
    }

    public BitrateAudioStruct getHitDashAudioBitrate() {
        return this.hitDashAudioBitrate;
    }

    public BitRate getHitDashVideoBitrate() {
        return this.hitDashVideoBitrate;
    }

    public String getMeta() {
        return this.meta;
    }

    public String getOriginUri() {
        return this.uri;
    }

    public String getRatio() {
        return this.ratio;
    }

    public List<BitRate> getRawBitRate() {
        return this.bitRate;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public String getaK() {
        return this.aK;
    }

    public boolean isVr() {
        return this.mVr;
    }

    public Aweme getOwnerAweme() {
        return this.b.LIZ();
    }

    public boolean isH265() {
        if (this.codecType == 1) {
            return true;
        }
        return false;
    }

    public DashVideoInfo getDashVideoInfo() {
        if (this.dashVideoInfo == null) {
            this.dashVideoInfo = DashVideoInfo.fromVideoUrlModel(this);
        }
        return this.dashVideoInfo;
    }

    public boolean hasDashBitrate() {
        return getDashVideoInfo().hasDashBitrate();
    }

    public VideoUrlModel() {
        this.b = new AwemeHolder(null);
        this.createTime = SystemClock.elapsedRealtime();
    }

    public List<BitRate> getBitRate() {
        if (hasDashBitrate()) {
            return Collections.emptyList();
        }
        List<BitRate> list = this.bitRate;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public String getUri() {
        if (!TextUtils.isEmpty(getUrlKey())) {
            return getUrlKey();
        }
        return getRatioUri();
    }

    public boolean hasValidDash() {
        if (getDashVideoInfo() != null && getDashVideoInfo().isValid()) {
            return true;
        }
        return false;
    }

    public String getBitRatedRatioUri() {
        String str;
        C13NO c13no = this.a;
        if (c13no != null) {
            String urlKey = c13no.getUrlKey();
            if (TextUtils.isEmpty(urlKey)) {
                if (c13no.isBytevc1() == 1) {
                    str = "h265";
                } else {
                    str = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getUri());
                sb.append(str);
                sb.append("T");
                sb.append(c13no.getBitRate());
                return StringBuilderCache.release(sb);
            }
            return urlKey;
        }
        return getUri();
    }

    public String getRatioUri() {
        String str;
        if (this.ratioUri == null) {
            int i = this.codecType;
            String strRelease = "";
            if (i == 2) {
                str = "bytevc2";
            } else if (i != 1) {
                str = "";
            } else {
                str = "h265";
            }
            if (this.uri != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.uri);
                String str2 = this.ratio;
                if (str2 != null) {
                    strRelease = str2;
                }
                sb.append(strRelease);
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            this.ratioUri = strRelease;
        }
        return this.ratioUri;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public String toString() {
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoUrlModel{uri='");
        sb.append(this.uri);
        sb.append('\'');
        sb.append("aK='");
        sb.append(this.aK);
        sb.append('\'');
        sb.append(", urlList.size()");
        List<String> list = this.urlList;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb.append(size);
        sb.append("sourceId='");
        sb.append(this.sourceId);
        sb.append('\'');
        sb.append(",dashVideoID=");
        sb.append(this.mDashVideoId);
        sb.append('\'');
        sb.append(", ratio='");
        sb.append(this.ratio);
        sb.append('\'');
        sb.append(", mVr=");
        sb.append(this.mVr);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", bitRate=");
        sb.append(this.bitRate);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", codecType=");
        sb.append(this.codecType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public void setAudioBitrate(List<BitrateAudioStruct> list) {
        this.audioBitrate = list;
    }

    public void setBitRate(List<BitRate> list) {
        this.bitRate = list;
    }

    public void setBitrateFormat(String str) {
        this.bitrateFormat = str;
    }

    public void setCdnUrlExpired(long j) {
        this.cdnUrlExpired = j;
    }

    public void setCodecType(int i) {
        this.codecType = i;
    }

    public void setDashVideoId(String str) {
        this.mDashVideoId = str;
    }

    public void setDashVideoModelStr(String str) {
        this.mDashVideoModelString = str;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public void setFileCheckSum(String str) {
        this.fileCheckSum = str;
    }

    public void setH265(boolean z) {
        this.codecType = z ? 1 : 0;
    }

    public void setHitBitrate(C13NO c13no) {
        this.a = c13no;
    }

    public void setHitDashAudioBitrate(BitrateAudioStruct bitrateAudioStruct) {
        this.hitDashAudioBitrate = bitrateAudioStruct;
    }

    public void setHitDashVideoBitrate(BitRate bitRate) {
        this.hitDashVideoBitrate = bitRate;
    }

    public void setMeta(String str) {
        this.meta = str;
    }

    public VideoUrlModel setRatio(String str) {
        this.ratio = str;
        return this;
    }

    public VideoUrlModel setSourceId(String str) {
        this.sourceId = str;
        return this;
    }

    public void setVr(boolean z) {
        this.mVr = z;
    }

    @Override // com.ss.android.ugc.aweme.base.model.UrlModel
    public void setaK(String str) {
        this.aK = str;
    }

    public void setOwnerAweme(Aweme aweme) {
        this.b = new AwemeHolder(aweme);
    }

    public void setDashVideoInfo(DashVideoInfo dashVideoInfo) {
        if (dashVideoInfo != null && dashVideoInfo.isValid()) {
            this.dashVideoInfo = dashVideoInfo;
            if (dashVideoInfo.hasDashBitrate()) {
                this.bitRate = dashVideoInfo.getVideoBitrates();
                this.audioBitrate = dashVideoInfo.getAudioBitrates();
                this.meta = dashVideoInfo.getMeta();
                this.duration = (int) dashVideoInfo.getDuration();
                this.bitrateFormat = dashVideoInfo.getFormat();
            }
            if (!TextUtils.isEmpty(dashVideoInfo.getVideoModelStrDirectly())) {
                this.mDashVideoModelString = dashVideoInfo.getVideoModelStrDirectly();
                return;
            }
            return;
        }
        if (!getDashVideoInfo().isValid()) {
            return;
        }
        if (getDashVideoInfo().hasDashBitrate()) {
            this.bitRate = new ArrayList();
            this.audioBitrate = new ArrayList();
            this.bitrateFormat = "mp4";
        }
        if (!TextUtils.isEmpty(getDashVideoInfo().getVideoModelStrDirectly())) {
            this.mDashVideoModelString = "";
        }
        this.dashVideoInfo = DashVideoInfo.invalidInfo();
    }

    public VideoUrlModel(Parcel parcel) {
        boolean z;
        super(parcel);
        this.b = new AwemeHolder(null);
        this.createTime = SystemClock.elapsedRealtime();
        this.sourceId = parcel.readString();
        this.ratio = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mVr = z;
        this.codecType = parcel.readInt();
        this.duration = parcel.readDouble();
        this.bitRate = parcel.createTypedArrayList(BitRate.CREATOR);
        this.audioBitrate = parcel.createTypedArrayList(BitrateAudioStruct.CREATOR);
        this.meta = parcel.readString();
        this.ratioUri = parcel.readString();
        this.createTime = parcel.readLong();
        this.cdnUrlExpired = parcel.readLong();
        this.mDashVideoModelString = parcel.readString();
        this.dashVideoInfo = (DashVideoInfo) parcel.readParcelable(DashVideoInfo.class.getClassLoader());
        this.mDashVideoId = parcel.readString();
        this.aspectRatio = parcel.readFloat();
        this.hitDashVideoBitrate = (BitRate) parcel.readParcelable(BitRate.class.getClassLoader());
        this.hitDashAudioBitrate = (BitrateAudioStruct) parcel.readParcelable(BitrateAudioStruct.class.getClassLoader());
        this.bitrateFormat = parcel.readString();
        this.aid = parcel.readString();
    }
}
