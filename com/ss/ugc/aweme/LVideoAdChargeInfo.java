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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class LVideoAdChargeInfo extends Message<LVideoAdChargeInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_from")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String adFrom;

    @SerializedName("awards")
    @WireField(adapter = "com.ss.ugc.aweme.AdEpisodeAwardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public List<AdEpisodeAwardInfo> awards;

    @SerializedName("creator_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long creatorId;

    @SerializedName("creator_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String creatorIdStr;

    @SerializedName("preview_config")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoAdPreviewConfig#ADAPTER", tag = 1)
    public LVideoAdPreviewConfig previewConfig;

    @SerializedName("remained_ad_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long remainedAdCount;

    @SerializedName("remained_can_watch_duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long remainedCanWatchDuration;

    @SerializedName("rit")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int rit;

    @SerializedName("total_ad_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long totalAdCount;

    @SerializedName("unlock_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long unlockType;
    public static final Parcelable.Creator<LVideoAdChargeInfo> CREATOR = new C445510HSg(LVideoAdChargeInfo.class);
    public static final ProtoAdapter<LVideoAdChargeInfo> ADAPTER = new ProtoAdapter_LVideoAdChargeInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.previewConfig, i);
        parcel.writeLong(this.unlockType);
        parcel.writeLong(this.remainedCanWatchDuration);
        parcel.writeLong(this.totalAdCount);
        parcel.writeLong(this.remainedAdCount);
        parcel.writeLong(this.creatorId);
        parcel.writeInt(this.rit);
        parcel.writeString(this.adFrom);
        parcel.writeString(this.creatorIdStr);
        parcel.writeTypedList(this.awards);
    }

    public static final class ProtoAdapter_LVideoAdChargeInfo extends ProtoAdapter<LVideoAdChargeInfo> {
        public ProtoAdapter_LVideoAdChargeInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoAdChargeInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoAdChargeInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.preview_config(LVideoAdPreviewConfig.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.unlock_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.remained_can_watch_duration(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.total_ad_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.remained_ad_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.creator_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.rit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.ad_from(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.creator_id_str(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.awards.add(AdEpisodeAwardInfo.ADAPTER.decode(protoReader));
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
        public int encodedSize(LVideoAdChargeInfo lVideoAdChargeInfo) {
            int iEncodedSizeWithTag = LVideoAdPreviewConfig.ADAPTER.encodedSizeWithTag(1, lVideoAdChargeInfo.previewConfig);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(lVideoAdChargeInfo.unlockType)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(lVideoAdChargeInfo.remainedCanWatchDuration)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(lVideoAdChargeInfo.totalAdCount)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(lVideoAdChargeInfo.remainedAdCount)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(lVideoAdChargeInfo.creatorId)) + ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(lVideoAdChargeInfo.rit));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(8, lVideoAdChargeInfo.adFrom) + protoAdapter2.encodedSizeWithTag(9, lVideoAdChargeInfo.creatorIdStr) + AdEpisodeAwardInfo.ADAPTER.asRepeated().encodedSizeWithTag(10, lVideoAdChargeInfo.awards) + lVideoAdChargeInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LVideoAdChargeInfo lVideoAdChargeInfo) {
            LVideoAdPreviewConfig.ADAPTER.encodeWithTag(protoWriter, 1, lVideoAdChargeInfo.previewConfig);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(lVideoAdChargeInfo.unlockType));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(lVideoAdChargeInfo.remainedCanWatchDuration));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(lVideoAdChargeInfo.totalAdCount));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(lVideoAdChargeInfo.remainedAdCount));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(lVideoAdChargeInfo.creatorId));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(lVideoAdChargeInfo.rit));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 8, lVideoAdChargeInfo.adFrom);
            protoAdapter2.encodeWithTag(protoWriter, 9, lVideoAdChargeInfo.creatorIdStr);
            AdEpisodeAwardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, lVideoAdChargeInfo.awards);
            protoWriter.writeBytes(lVideoAdChargeInfo.unknownFields());
        }
    }

    public LVideoAdChargeInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LVideoAdChargeInfo, Builder> {
        public String ad_from;
        public List<AdEpisodeAwardInfo> awards = Internal.newMutableList();
        public long creator_id;
        public String creator_id_str;
        public LVideoAdPreviewConfig preview_config;
        public long remained_ad_count;
        public long remained_can_watch_duration;
        public int rit;
        public long total_ad_count;
        public long unlock_type;

        @Override // com.squareup.wire.Message.Builder
        public LVideoAdChargeInfo build() {
            return new LVideoAdChargeInfo(this.preview_config, Long.valueOf(this.unlock_type), Long.valueOf(this.remained_can_watch_duration), Long.valueOf(this.total_ad_count), Long.valueOf(this.remained_ad_count), Long.valueOf(this.creator_id), Integer.valueOf(this.rit), this.ad_from, this.creator_id_str, this.awards, buildUnknownFields());
        }

        public Builder ad_from(String str) {
            this.ad_from = str;
            return this;
        }

        public Builder creator_id_str(String str) {
            this.creator_id_str = str;
            return this;
        }

        public Builder preview_config(LVideoAdPreviewConfig lVideoAdPreviewConfig) {
            this.preview_config = lVideoAdPreviewConfig;
            return this;
        }

        public Builder awards(List<AdEpisodeAwardInfo> list) {
            Internal.checkElementsNotNull(list);
            this.awards = list;
            return this;
        }

        public Builder creator_id(Long l) {
            if (l == null) {
                return this;
            }
            this.creator_id = l.longValue();
            return this;
        }

        public Builder remained_ad_count(Long l) {
            if (l == null) {
                return this;
            }
            this.remained_ad_count = l.longValue();
            return this;
        }

        public Builder remained_can_watch_duration(Long l) {
            if (l == null) {
                return this;
            }
            this.remained_can_watch_duration = l.longValue();
            return this;
        }

        public Builder rit(Integer num) {
            if (num == null) {
                return this;
            }
            this.rit = num.intValue();
            return this;
        }

        public Builder total_ad_count(Long l) {
            if (l == null) {
                return this;
            }
            this.total_ad_count = l.longValue();
            return this;
        }

        public Builder unlock_type(Long l) {
            if (l == null) {
                return this;
            }
            this.unlock_type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.preview_config = this.previewConfig;
        builder.unlock_type = this.unlockType;
        builder.remained_can_watch_duration = this.remainedCanWatchDuration;
        builder.total_ad_count = this.totalAdCount;
        builder.remained_ad_count = this.remainedAdCount;
        builder.creator_id = this.creatorId;
        builder.rit = this.rit;
        builder.ad_from = this.adFrom;
        builder.creator_id_str = this.creatorIdStr;
        builder.awards = Internal.copyOf("awards", this.awards);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.previewConfig, Long.valueOf(this.unlockType), Long.valueOf(this.remainedCanWatchDuration), Long.valueOf(this.totalAdCount), Long.valueOf(this.remainedAdCount), Long.valueOf(this.creatorId), Integer.valueOf(this.rit), this.adFrom, this.creatorIdStr, this.awards);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.previewConfig != null) {
            sb.append(", preview_config=");
            sb.append(this.previewConfig);
        }
        sb.append(", unlock_type=");
        sb.append(this.unlockType);
        sb.append(", remained_can_watch_duration=");
        sb.append(this.remainedCanWatchDuration);
        sb.append(", total_ad_count=");
        sb.append(this.totalAdCount);
        sb.append(", remained_ad_count=");
        sb.append(this.remainedAdCount);
        sb.append(", creator_id=");
        sb.append(this.creatorId);
        sb.append(", rit=");
        sb.append(this.rit);
        if (this.adFrom != null) {
            sb.append(", ad_from=");
            sb.append(this.adFrom);
        }
        if (this.creatorIdStr != null) {
            sb.append(", creator_id_str=");
            sb.append(this.creatorIdStr);
        }
        List<AdEpisodeAwardInfo> list = this.awards;
        if (list != null && !list.isEmpty()) {
            sb.append(", awards=");
            sb.append(this.awards);
        }
        sb.replace(0, 2, "LVideoAdChargeInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoAdChargeInfo(Parcel parcel) {
        super(parcel);
        this.previewConfig = (LVideoAdPreviewConfig) parcel.readParcelable(LVideoAdPreviewConfig.class.getClassLoader());
        this.unlockType = parcel.readLong();
        this.remainedCanWatchDuration = parcel.readLong();
        this.totalAdCount = parcel.readLong();
        this.remainedAdCount = parcel.readLong();
        this.creatorId = parcel.readLong();
        this.rit = parcel.readInt();
        this.adFrom = parcel.readString();
        this.creatorIdStr = parcel.readString();
        this.awards = parcel.createTypedArrayList(AdEpisodeAwardInfo.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoAdChargeInfo)) {
            return false;
        }
        LVideoAdChargeInfo lVideoAdChargeInfo = (LVideoAdChargeInfo) obj;
        if (unknownFields().equals(lVideoAdChargeInfo.unknownFields()) && Internal.equals(this.previewConfig, lVideoAdChargeInfo.previewConfig) && Internal.equals(Long.valueOf(this.unlockType), Long.valueOf(lVideoAdChargeInfo.unlockType)) && Internal.equals(Long.valueOf(this.remainedCanWatchDuration), Long.valueOf(lVideoAdChargeInfo.remainedCanWatchDuration)) && Internal.equals(Long.valueOf(this.totalAdCount), Long.valueOf(lVideoAdChargeInfo.totalAdCount)) && Internal.equals(Long.valueOf(this.remainedAdCount), Long.valueOf(lVideoAdChargeInfo.remainedAdCount)) && Internal.equals(Long.valueOf(this.creatorId), Long.valueOf(lVideoAdChargeInfo.creatorId)) && Internal.equals(Integer.valueOf(this.rit), Integer.valueOf(lVideoAdChargeInfo.rit)) && Internal.equals(this.adFrom, lVideoAdChargeInfo.adFrom) && Internal.equals(this.creatorIdStr, lVideoAdChargeInfo.creatorIdStr) && Internal.equals(this.awards, lVideoAdChargeInfo.awards)) {
            return true;
        }
        return false;
    }

    public LVideoAdChargeInfo(LVideoAdPreviewConfig lVideoAdPreviewConfig, Long l, Long l2, Long l3, Long l4, Long l5, Integer num, String str, String str2, List<AdEpisodeAwardInfo> list) {
        this(lVideoAdPreviewConfig, l, l2, l3, l4, l5, num, str, str2, list, ByteString.EMPTY);
    }

    public LVideoAdChargeInfo(LVideoAdPreviewConfig lVideoAdPreviewConfig, Long l, Long l2, Long l3, Long l4, Long l5, Integer num, String str, String str2, List<AdEpisodeAwardInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.previewConfig = lVideoAdPreviewConfig;
        this.unlockType = l.longValue();
        this.remainedCanWatchDuration = l2.longValue();
        this.totalAdCount = l3.longValue();
        this.remainedAdCount = l4.longValue();
        this.creatorId = l5.longValue();
        this.rit = num.intValue();
        this.adFrom = str;
        this.creatorIdStr = str2;
        this.awards = Internal.immutableCopyOf("awards", list);
    }
}
