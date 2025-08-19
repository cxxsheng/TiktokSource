package com.ss.android.ugc.aweme.feed.model;

import X.C13NO;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes36.dex */
public class BitRate implements Serializable, C13NO, Parcelable {
    public static final long serialVersionUID = 4166900069421013042L;

    @SerializedName("bit_rate")
    public int bitRate;

    @SerializedName("format")
    public String format;

    @SerializedName("FPS")
    public Long fps;

    @SerializedName("gear_name")
    public String gearName;

    @SerializedName("HDR_bit")
    public String hdrBit;

    @SerializedName("HDR_type")
    public String hdrType;

    @SerializedName("is_bytevc1")
    public Integer isBytevc1;

    @SerializedName("is_h265")
    public int isH265;

    @SerializedName("play_addr")
    public UrlModel playAddr;

    @SerializedName("play_addr_265")
    public UrlModel playAddr265;

    @SerializedName("play_addr_bytevc1")
    public UrlModel playAddrBytevc1;

    @SerializedName("quality_type")
    public int qualityType;
    public VideoExtra simVideoExtra;

    @SerializedName("video_extra")
    public String videoExtra;
    public static final Parcelable.Creator<BitRate> CREATOR = new C445510HSg(BitRate.class);
    public static final ProtoAdapter<BitRate> ADAPTER = new ProtobufBitRateStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // X.C13NO
    public /* bridge */ /* synthetic */ int getHdrBit() {
        return 8;
    }

    @Override // X.C13NO
    public /* bridge */ /* synthetic */ int getHdrType() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.bitRate);
        parcel.writeString(this.gearName);
        parcel.writeInt(this.qualityType);
        parcel.writeParcelable(this.playAddr, i);
        parcel.writeInt(this.isH265);
        parcel.writeParcelable(this.simVideoExtra, i);
        parcel.writeParcelable(this.playAddr265, i);
        if (this.isBytevc1 == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isBytevc1.intValue());
        }
        parcel.writeParcelable(this.playAddrBytevc1, i);
        parcel.writeString(this.hdrType);
        parcel.writeString(this.hdrBit);
        if (this.fps == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.fps.longValue());
        }
        parcel.writeString(this.videoExtra);
        parcel.writeString(this.format);
    }

    public BitRate() {
    }

    @Override // X.C13NO
    public int getBitRate() {
        return this.bitRate;
    }

    @Override // X.C13NO
    public String getGearName() {
        return this.gearName;
    }

    public UrlModel getPlayAddr() {
        return this.playAddr;
    }

    @Override // X.C13NO
    public int getQualityType() {
        return this.qualityType;
    }

    @Override // X.C13NO
    public int isBytevc1() {
        return this.isH265;
    }

    @Override // X.C13NO
    public long getFps() {
        Long l = this.fps;
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    public int getIsBytevc1() {
        Integer num = this.isBytevc1;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public VideoExtra getSimVideoExtra() {
        if (this.simVideoExtra == null) {
            this.simVideoExtra = VideoExtra.from(this.videoExtra);
        }
        return this.simVideoExtra;
    }

    @Override // X.C13NO
    public long getSize() {
        if (this.playAddr != null) {
            return (int) r0.getSize();
        }
        return 0L;
    }

    @Override // X.C13NO
    public int getVideoHeight() {
        UrlModel urlModel = this.playAddr;
        if (urlModel == null) {
            return -1;
        }
        return urlModel.getHeight().intValue();
    }

    @Override // X.C13NO
    public int getVideoWidth() {
        UrlModel urlModel = this.playAddr;
        if (urlModel == null) {
            return -1;
        }
        return urlModel.getWidth().intValue();
    }

    @Override // X.C13NO
    public String getChecksum() {
        UrlModel urlModel = this.playAddr;
        if (urlModel != null && (urlModel instanceof VideoUrlModel) && !TextUtils.isEmpty(urlModel.getFileCheckSum())) {
            return this.playAddr.getFileCheckSum();
        }
        return null;
    }

    @Override // X.C13NO
    public String getUrlKey() {
        UrlModel urlModel = this.playAddr;
        if (urlModel != null && !TextUtils.isEmpty(urlModel.getUrlKey())) {
            return this.playAddr.getUrlKey();
        }
        return null;
    }

    @Override // X.C13NO
    public List<String> urlList() {
        if (getPlayAddr() != null) {
            return getPlayAddr().getUrlList();
        }
        return Collections.emptyList();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BitRate{bitRate=");
        sb.append(this.bitRate);
        sb.append(", gearName='");
        sb.append(this.gearName);
        sb.append('\'');
        sb.append(", qualityType=");
        sb.append(this.qualityType);
        sb.append(", isH265=");
        sb.append(this.isH265);
        sb.append(", playAddr=");
        sb.append(this.playAddr);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBitRate(int i) {
        this.bitRate = i;
    }

    public void setGearName(String str) {
        this.gearName = str;
    }

    public void setH265(int i) {
        this.isH265 = i;
    }

    public void setPlayAddr(UrlModel urlModel) {
        this.playAddr = urlModel;
    }

    public void setQualityType(int i) {
        this.qualityType = i;
    }

    public static class ExcludeStrategy implements ExclusionStrategy {
        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipClass(Class<?> cls) {
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public final boolean shouldSkipField(FieldAttributes fieldAttributes) {
            if (fieldAttributes.getDeclaringClass() == BitRate.class) {
                if (fieldAttributes.getName().equals("playAddr") || fieldAttributes.getName().equals("playAddrH265") || fieldAttributes.getName().equals("gear_name")) {
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    public BitRate(Parcel parcel) {
        this.bitRate = parcel.readInt();
        this.gearName = parcel.readString();
        this.qualityType = parcel.readInt();
        this.playAddr = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.isH265 = parcel.readInt();
        this.simVideoExtra = (VideoExtra) parcel.readParcelable(VideoExtra.class.getClassLoader());
        this.playAddr265 = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isBytevc1 = null;
        } else {
            this.isBytevc1 = Integer.valueOf(parcel.readInt());
        }
        this.playAddrBytevc1 = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.hdrType = parcel.readString();
        this.hdrBit = parcel.readString();
        if (parcel.readByte() == 0) {
            this.fps = null;
        } else {
            this.fps = Long.valueOf(parcel.readLong());
        }
        this.videoExtra = parcel.readString();
        this.format = parcel.readString();
    }
}
