package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class AdEpisodeAwardInfo extends Message<AdEpisodeAwardInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("biz_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int bizType;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long endTime;

    @SerializedName("send_uniq_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String sendUniqId;

    @SerializedName("sign")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String sign;

    @SerializedName("sku_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long skuId;

    @SerializedName("sku_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String skuIdStr;

    @SerializedName("spu_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long spuId;

    @SerializedName("spu_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String spuIdStr;

    @SerializedName("start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long startTime;

    @SerializedName("timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long timestamp;

    @SerializedName("watch_duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long watchDuration;
    public static final Parcelable.Creator<AdEpisodeAwardInfo> CREATOR = new C445510HSg(AdEpisodeAwardInfo.class);
    public static final ProtoAdapter<AdEpisodeAwardInfo> ADAPTER = new ProtoAdapter_AdEpisodeAwardInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.watchDuration);
        parcel.writeString(this.sendUniqId);
        parcel.writeLong(this.timestamp);
        parcel.writeString(this.sign);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeLong(this.spuId);
        parcel.writeLong(this.skuId);
        parcel.writeInt(this.bizType);
        parcel.writeString(this.spuIdStr);
        parcel.writeString(this.skuIdStr);
    }

    public static final class ProtoAdapter_AdEpisodeAwardInfo extends ProtoAdapter<AdEpisodeAwardInfo> {
        public ProtoAdapter_AdEpisodeAwardInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AdEpisodeAwardInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AdEpisodeAwardInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.watch_duration(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.send_uniq_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.timestamp(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.sign(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.spu_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.sku_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.biz_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.spu_id_str(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.sku_id_str(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AdEpisodeAwardInfo adEpisodeAwardInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(adEpisodeAwardInfo.watchDuration));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, adEpisodeAwardInfo.sendUniqId) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(adEpisodeAwardInfo.timestamp)) + protoAdapter2.encodedSizeWithTag(4, adEpisodeAwardInfo.sign) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(adEpisodeAwardInfo.startTime)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(adEpisodeAwardInfo.endTime)) + protoAdapter.encodedSizeWithTag(7, Long.valueOf(adEpisodeAwardInfo.spuId)) + protoAdapter.encodedSizeWithTag(8, Long.valueOf(adEpisodeAwardInfo.skuId)) + ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(adEpisodeAwardInfo.bizType)) + protoAdapter2.encodedSizeWithTag(10, adEpisodeAwardInfo.spuIdStr) + protoAdapter2.encodedSizeWithTag(11, adEpisodeAwardInfo.skuIdStr) + adEpisodeAwardInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AdEpisodeAwardInfo adEpisodeAwardInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(adEpisodeAwardInfo.watchDuration));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, adEpisodeAwardInfo.sendUniqId);
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(adEpisodeAwardInfo.timestamp));
            protoAdapter2.encodeWithTag(protoWriter, 4, adEpisodeAwardInfo.sign);
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(adEpisodeAwardInfo.startTime));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(adEpisodeAwardInfo.endTime));
            protoAdapter.encodeWithTag(protoWriter, 7, Long.valueOf(adEpisodeAwardInfo.spuId));
            protoAdapter.encodeWithTag(protoWriter, 8, Long.valueOf(adEpisodeAwardInfo.skuId));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(adEpisodeAwardInfo.bizType));
            protoAdapter2.encodeWithTag(protoWriter, 10, adEpisodeAwardInfo.spuIdStr);
            protoAdapter2.encodeWithTag(protoWriter, 11, adEpisodeAwardInfo.skuIdStr);
            protoWriter.writeBytes(adEpisodeAwardInfo.unknownFields());
        }
    }

    public AdEpisodeAwardInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AdEpisodeAwardInfo, Builder> {
        public int biz_type;
        public long end_time;
        public String send_uniq_id;
        public String sign;
        public long sku_id;
        public String sku_id_str;
        public long spu_id;
        public String spu_id_str;
        public long start_time;
        public long timestamp;
        public long watch_duration;

        @Override // com.squareup.wire.Message.Builder
        public AdEpisodeAwardInfo build() {
            return new AdEpisodeAwardInfo(Long.valueOf(this.watch_duration), this.send_uniq_id, Long.valueOf(this.timestamp), this.sign, Long.valueOf(this.start_time), Long.valueOf(this.end_time), Long.valueOf(this.spu_id), Long.valueOf(this.sku_id), Integer.valueOf(this.biz_type), this.spu_id_str, this.sku_id_str, buildUnknownFields());
        }

        public Builder send_uniq_id(String str) {
            this.send_uniq_id = str;
            return this;
        }

        public Builder sign(String str) {
            this.sign = str;
            return this;
        }

        public Builder sku_id_str(String str) {
            this.sku_id_str = str;
            return this;
        }

        public Builder spu_id_str(String str) {
            this.spu_id_str = str;
            return this;
        }

        public Builder biz_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.biz_type = num.intValue();
            return this;
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
            return this;
        }

        public Builder sku_id(Long l) {
            if (l == null) {
                return this;
            }
            this.sku_id = l.longValue();
            return this;
        }

        public Builder spu_id(Long l) {
            if (l == null) {
                return this;
            }
            this.spu_id = l.longValue();
            return this;
        }

        public Builder start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time = l.longValue();
            return this;
        }

        public Builder timestamp(Long l) {
            if (l == null) {
                return this;
            }
            this.timestamp = l.longValue();
            return this;
        }

        public Builder watch_duration(Long l) {
            if (l == null) {
                return this;
            }
            this.watch_duration = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.watch_duration = this.watchDuration;
        builder.send_uniq_id = this.sendUniqId;
        builder.timestamp = this.timestamp;
        builder.sign = this.sign;
        builder.start_time = this.startTime;
        builder.end_time = this.endTime;
        builder.spu_id = this.spuId;
        builder.sku_id = this.skuId;
        builder.biz_type = this.bizType;
        builder.spu_id_str = this.spuIdStr;
        builder.sku_id_str = this.skuIdStr;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.watchDuration), this.sendUniqId, Long.valueOf(this.timestamp), this.sign, Long.valueOf(this.startTime), Long.valueOf(this.endTime), Long.valueOf(this.spuId), Long.valueOf(this.skuId), Integer.valueOf(this.bizType), this.spuIdStr, this.skuIdStr);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", watch_duration=");
        sb.append(this.watchDuration);
        if (this.sendUniqId != null) {
            sb.append(", send_uniq_id=");
            sb.append(this.sendUniqId);
        }
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        if (this.sign != null) {
            sb.append(", sign=");
            sb.append(this.sign);
        }
        sb.append(", start_time=");
        sb.append(this.startTime);
        sb.append(", end_time=");
        sb.append(this.endTime);
        sb.append(", spu_id=");
        sb.append(this.spuId);
        sb.append(", sku_id=");
        sb.append(this.skuId);
        sb.append(", biz_type=");
        sb.append(this.bizType);
        if (this.spuIdStr != null) {
            sb.append(", spu_id_str=");
            sb.append(this.spuIdStr);
        }
        if (this.skuIdStr != null) {
            sb.append(", sku_id_str=");
            sb.append(this.skuIdStr);
        }
        sb.replace(0, 2, "AdEpisodeAwardInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AdEpisodeAwardInfo(Parcel parcel) {
        super(parcel);
        this.watchDuration = parcel.readLong();
        this.sendUniqId = parcel.readString();
        this.timestamp = parcel.readLong();
        this.sign = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.spuId = parcel.readLong();
        this.skuId = parcel.readLong();
        this.bizType = parcel.readInt();
        this.spuIdStr = parcel.readString();
        this.skuIdStr = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdEpisodeAwardInfo)) {
            return false;
        }
        AdEpisodeAwardInfo adEpisodeAwardInfo = (AdEpisodeAwardInfo) obj;
        if (unknownFields().equals(adEpisodeAwardInfo.unknownFields()) && Internal.equals(Long.valueOf(this.watchDuration), Long.valueOf(adEpisodeAwardInfo.watchDuration)) && Internal.equals(this.sendUniqId, adEpisodeAwardInfo.sendUniqId) && Internal.equals(Long.valueOf(this.timestamp), Long.valueOf(adEpisodeAwardInfo.timestamp)) && Internal.equals(this.sign, adEpisodeAwardInfo.sign) && Internal.equals(Long.valueOf(this.startTime), Long.valueOf(adEpisodeAwardInfo.startTime)) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(adEpisodeAwardInfo.endTime)) && Internal.equals(Long.valueOf(this.spuId), Long.valueOf(adEpisodeAwardInfo.spuId)) && Internal.equals(Long.valueOf(this.skuId), Long.valueOf(adEpisodeAwardInfo.skuId)) && Internal.equals(Integer.valueOf(this.bizType), Integer.valueOf(adEpisodeAwardInfo.bizType)) && Internal.equals(this.spuIdStr, adEpisodeAwardInfo.spuIdStr) && Internal.equals(this.skuIdStr, adEpisodeAwardInfo.skuIdStr)) {
            return true;
        }
        return false;
    }

    public AdEpisodeAwardInfo(Long l, String str, Long l2, String str2, Long l3, Long l4, Long l5, Long l6, Integer num, String str3, String str4) {
        this(l, str, l2, str2, l3, l4, l5, l6, num, str3, str4, ByteString.EMPTY);
    }

    public AdEpisodeAwardInfo(Long l, String str, Long l2, String str2, Long l3, Long l4, Long l5, Long l6, Integer num, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.watchDuration = l.longValue();
        this.sendUniqId = str;
        this.timestamp = l2.longValue();
        this.sign = str2;
        this.startTime = l3.longValue();
        this.endTime = l4.longValue();
        this.spuId = l5.longValue();
        this.skuId = l6.longValue();
        this.bizType = num.intValue();
        this.spuIdStr = str3;
        this.skuIdStr = str4;
    }
}
