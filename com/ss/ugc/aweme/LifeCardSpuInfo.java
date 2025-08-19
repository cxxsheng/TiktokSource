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

/* loaded from: classes37.dex */
public final class LifeCardSpuInfo extends Message<LifeCardSpuInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String desc;

    @SerializedName("origin_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String originPrice;

    @SerializedName("price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String price;

    @SerializedName("price_suffix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String priceSuffix;

    @SerializedName("spu_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String spuId;
    public static final Parcelable.Creator<LifeCardSpuInfo> CREATOR = new C445510HSg(LifeCardSpuInfo.class);
    public static final ProtoAdapter<LifeCardSpuInfo> ADAPTER = new ProtoAdapter_LifeCardSpuInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.spuId);
        parcel.writeString(this.price);
        parcel.writeString(this.originPrice);
        parcel.writeString(this.desc);
        parcel.writeString(this.priceSuffix);
    }

    public static final class ProtoAdapter_LifeCardSpuInfo extends ProtoAdapter<LifeCardSpuInfo> {
        public ProtoAdapter_LifeCardSpuInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LifeCardSpuInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifeCardSpuInfo lifeCardSpuInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lifeCardSpuInfo.spuId) + protoAdapter.encodedSizeWithTag(2, lifeCardSpuInfo.price) + protoAdapter.encodedSizeWithTag(3, lifeCardSpuInfo.originPrice) + protoAdapter.encodedSizeWithTag(4, lifeCardSpuInfo.desc) + protoAdapter.encodedSizeWithTag(5, lifeCardSpuInfo.priceSuffix) + lifeCardSpuInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifeCardSpuInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.price_suffix(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.desc(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.origin_price(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.price(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.spu_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LifeCardSpuInfo lifeCardSpuInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lifeCardSpuInfo.spuId);
            protoAdapter.encodeWithTag(protoWriter, 2, lifeCardSpuInfo.price);
            protoAdapter.encodeWithTag(protoWriter, 3, lifeCardSpuInfo.originPrice);
            protoAdapter.encodeWithTag(protoWriter, 4, lifeCardSpuInfo.desc);
            protoAdapter.encodeWithTag(protoWriter, 5, lifeCardSpuInfo.priceSuffix);
            protoWriter.writeBytes(lifeCardSpuInfo.unknownFields());
        }
    }

    public LifeCardSpuInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LifeCardSpuInfo, Builder> {
        public String desc;
        public String origin_price;
        public String price;
        public String price_suffix;
        public String spu_id;

        @Override // com.squareup.wire.Message.Builder
        public LifeCardSpuInfo build() {
            return new LifeCardSpuInfo(this.spu_id, this.price, this.origin_price, this.desc, this.price_suffix, buildUnknownFields());
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder origin_price(String str) {
            this.origin_price = str;
            return this;
        }

        public Builder price(String str) {
            this.price = str;
            return this;
        }

        public Builder price_suffix(String str) {
            this.price_suffix = str;
            return this;
        }

        public Builder spu_id(String str) {
            this.spu_id = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.spuId, this.price, this.originPrice, this.desc, this.priceSuffix);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.spu_id = this.spuId;
        builder.price = this.price;
        builder.origin_price = this.originPrice;
        builder.desc = this.desc;
        builder.price_suffix = this.priceSuffix;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.spuId != null) {
            sb.append(", spu_id=");
            sb.append(this.spuId);
        }
        if (this.price != null) {
            sb.append(", price=");
            sb.append(this.price);
        }
        if (this.originPrice != null) {
            sb.append(", origin_price=");
            sb.append(this.originPrice);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.priceSuffix != null) {
            sb.append(", price_suffix=");
            sb.append(this.priceSuffix);
        }
        sb.replace(0, 2, "LifeCardSpuInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LifeCardSpuInfo(Parcel parcel) {
        super(parcel);
        this.spuId = parcel.readString();
        this.price = parcel.readString();
        this.originPrice = parcel.readString();
        this.desc = parcel.readString();
        this.priceSuffix = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifeCardSpuInfo)) {
            return false;
        }
        LifeCardSpuInfo lifeCardSpuInfo = (LifeCardSpuInfo) obj;
        if (unknownFields().equals(lifeCardSpuInfo.unknownFields()) && Internal.equals(this.spuId, lifeCardSpuInfo.spuId) && Internal.equals(this.price, lifeCardSpuInfo.price) && Internal.equals(this.originPrice, lifeCardSpuInfo.originPrice) && Internal.equals(this.desc, lifeCardSpuInfo.desc) && Internal.equals(this.priceSuffix, lifeCardSpuInfo.priceSuffix)) {
            return true;
        }
        return false;
    }

    public LifeCardSpuInfo(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public LifeCardSpuInfo(String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.spuId = str;
        this.price = str2;
        this.originPrice = str3;
        this.desc = str4;
        this.priceSuffix = str5;
    }
}
