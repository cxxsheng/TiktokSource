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
import com.ss.android.ugc.aweme.feed.model.HotSearchInfo;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class PoiDouDiscountStruct extends Message<PoiDouDiscountStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("dou_discount_label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String douDiscountLabel;

    @SerializedName("dou_discount_mix_info")
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.HotSearchInfo#ADAPTER", tag = 2)
    public HotSearchInfo douDiscountMixInfo;

    @SerializedName("dou_discount_rank_info")
    @WireField(adapter = "com.ss.ugc.aweme.PoiDouDiscountRankInfoStruct#ADAPTER", tag = 3)
    public PoiDouDiscountRankInfoStruct douDiscountRankInfo;
    public static final Parcelable.Creator<PoiDouDiscountStruct> CREATOR = new C445510HSg(PoiDouDiscountStruct.class);
    public static final ProtoAdapter<PoiDouDiscountStruct> ADAPTER = new ProtoAdapter_PoiDouDiscountStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.douDiscountLabel);
        parcel.writeParcelable(this.douDiscountMixInfo, i);
        parcel.writeParcelable(this.douDiscountRankInfo, i);
    }

    public static final class ProtoAdapter_PoiDouDiscountStruct extends ProtoAdapter<PoiDouDiscountStruct> {
        public ProtoAdapter_PoiDouDiscountStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiDouDiscountStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiDouDiscountStruct poiDouDiscountStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, poiDouDiscountStruct.douDiscountLabel) + HotSearchInfo.ADAPTER.encodedSizeWithTag(2, poiDouDiscountStruct.douDiscountMixInfo) + PoiDouDiscountRankInfoStruct.ADAPTER.encodedSizeWithTag(3, poiDouDiscountStruct.douDiscountRankInfo) + poiDouDiscountStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiDouDiscountStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.dou_discount_rank_info(PoiDouDiscountRankInfoStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.dou_discount_mix_info(HotSearchInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.dou_discount_label(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PoiDouDiscountStruct poiDouDiscountStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, poiDouDiscountStruct.douDiscountLabel);
            HotSearchInfo.ADAPTER.encodeWithTag(protoWriter, 2, poiDouDiscountStruct.douDiscountMixInfo);
            PoiDouDiscountRankInfoStruct.ADAPTER.encodeWithTag(protoWriter, 3, poiDouDiscountStruct.douDiscountRankInfo);
            protoWriter.writeBytes(poiDouDiscountStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PoiDouDiscountStruct, Builder> {
        public String dou_discount_label;
        public HotSearchInfo dou_discount_mix_info;
        public PoiDouDiscountRankInfoStruct dou_discount_rank_info;

        @Override // com.squareup.wire.Message.Builder
        public PoiDouDiscountStruct build() {
            return new PoiDouDiscountStruct(this.dou_discount_label, this.dou_discount_mix_info, this.dou_discount_rank_info, buildUnknownFields());
        }

        public Builder dou_discount_label(String str) {
            this.dou_discount_label = str;
            return this;
        }

        public Builder dou_discount_mix_info(HotSearchInfo hotSearchInfo) {
            this.dou_discount_mix_info = hotSearchInfo;
            return this;
        }

        public Builder dou_discount_rank_info(PoiDouDiscountRankInfoStruct poiDouDiscountRankInfoStruct) {
            this.dou_discount_rank_info = poiDouDiscountRankInfoStruct;
            return this;
        }
    }

    public PoiDouDiscountStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.dou_discount_label = this.douDiscountLabel;
        builder.dou_discount_mix_info = this.douDiscountMixInfo;
        builder.dou_discount_rank_info = this.douDiscountRankInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.douDiscountLabel, this.douDiscountMixInfo, this.douDiscountRankInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.douDiscountLabel != null) {
            sb.append(", dou_discount_label=");
            sb.append(this.douDiscountLabel);
        }
        if (this.douDiscountMixInfo != null) {
            sb.append(", dou_discount_mix_info=");
            sb.append(this.douDiscountMixInfo);
        }
        if (this.douDiscountRankInfo != null) {
            sb.append(", dou_discount_rank_info=");
            sb.append(this.douDiscountRankInfo);
        }
        sb.replace(0, 2, "PoiDouDiscountStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiDouDiscountStruct(Parcel parcel) {
        super(parcel);
        this.douDiscountLabel = parcel.readString();
        this.douDiscountMixInfo = (HotSearchInfo) parcel.readParcelable(HotSearchInfo.class.getClassLoader());
        this.douDiscountRankInfo = (PoiDouDiscountRankInfoStruct) parcel.readParcelable(PoiDouDiscountRankInfoStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiDouDiscountStruct)) {
            return false;
        }
        PoiDouDiscountStruct poiDouDiscountStruct = (PoiDouDiscountStruct) obj;
        if (unknownFields().equals(poiDouDiscountStruct.unknownFields()) && Internal.equals(this.douDiscountLabel, poiDouDiscountStruct.douDiscountLabel) && Internal.equals(this.douDiscountMixInfo, poiDouDiscountStruct.douDiscountMixInfo) && Internal.equals(this.douDiscountRankInfo, poiDouDiscountStruct.douDiscountRankInfo)) {
            return true;
        }
        return false;
    }

    public PoiDouDiscountStruct(String str, HotSearchInfo hotSearchInfo, PoiDouDiscountRankInfoStruct poiDouDiscountRankInfoStruct) {
        this(str, hotSearchInfo, poiDouDiscountRankInfoStruct, ByteString.EMPTY);
    }

    public PoiDouDiscountStruct(String str, HotSearchInfo hotSearchInfo, PoiDouDiscountRankInfoStruct poiDouDiscountRankInfoStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.douDiscountLabel = str;
        this.douDiscountMixInfo = hotSearchInfo;
        this.douDiscountRankInfo = poiDouDiscountRankInfoStruct;
    }
}
