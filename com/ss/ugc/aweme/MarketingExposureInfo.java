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
public final class MarketingExposureInfo extends Message<MarketingExposureInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("product_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long productId;

    @SerializedName("product_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String productIdStr;

    @SerializedName("style_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int styleType;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<MarketingExposureInfo> CREATOR = new C445510HSg(MarketingExposureInfo.class);
    public static final ProtoAdapter<MarketingExposureInfo> ADAPTER = new ProtoAdapter_MarketingExposureInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.styleType);
        parcel.writeString(this.text);
        parcel.writeLong(this.productId);
        parcel.writeString(this.productIdStr);
    }

    public static final class ProtoAdapter_MarketingExposureInfo extends ProtoAdapter<MarketingExposureInfo> {
        public ProtoAdapter_MarketingExposureInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MarketingExposureInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarketingExposureInfo marketingExposureInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(marketingExposureInfo.styleType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, marketingExposureInfo.text) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(marketingExposureInfo.productId)) + protoAdapter.encodedSizeWithTag(4, marketingExposureInfo.productIdStr) + marketingExposureInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarketingExposureInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.product_id_str(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.product_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.style_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarketingExposureInfo marketingExposureInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(marketingExposureInfo.styleType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, marketingExposureInfo.text);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(marketingExposureInfo.productId));
            protoAdapter.encodeWithTag(protoWriter, 4, marketingExposureInfo.productIdStr);
            protoWriter.writeBytes(marketingExposureInfo.unknownFields());
        }
    }

    public MarketingExposureInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MarketingExposureInfo, Builder> {
        public long product_id;
        public String product_id_str;
        public int style_type;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public MarketingExposureInfo build() {
            return new MarketingExposureInfo(Integer.valueOf(this.style_type), this.text, Long.valueOf(this.product_id), this.product_id_str, buildUnknownFields());
        }

        public Builder product_id_str(String str) {
            this.product_id_str = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder product_id(Long l) {
            if (l == null) {
                return this;
            }
            this.product_id = l.longValue();
            return this;
        }

        public Builder style_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.style_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.style_type = this.styleType;
        builder.text = this.text;
        builder.product_id = this.productId;
        builder.product_id_str = this.productIdStr;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.styleType), this.text, Long.valueOf(this.productId), this.productIdStr);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", style_type=");
        sb.append(this.styleType);
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.append(", product_id=");
        sb.append(this.productId);
        if (this.productIdStr != null) {
            sb.append(", product_id_str=");
            sb.append(this.productIdStr);
        }
        sb.replace(0, 2, "MarketingExposureInfo{");
        sb.append('}');
        return sb.toString();
    }

    public MarketingExposureInfo(Parcel parcel) {
        super(parcel);
        this.styleType = parcel.readInt();
        this.text = parcel.readString();
        this.productId = parcel.readLong();
        this.productIdStr = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarketingExposureInfo)) {
            return false;
        }
        MarketingExposureInfo marketingExposureInfo = (MarketingExposureInfo) obj;
        if (unknownFields().equals(marketingExposureInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.styleType), Integer.valueOf(marketingExposureInfo.styleType)) && Internal.equals(this.text, marketingExposureInfo.text) && Internal.equals(Long.valueOf(this.productId), Long.valueOf(marketingExposureInfo.productId)) && Internal.equals(this.productIdStr, marketingExposureInfo.productIdStr)) {
            return true;
        }
        return false;
    }

    public MarketingExposureInfo(Integer num, String str, Long l, String str2) {
        this(num, str, l, str2, ByteString.EMPTY);
    }

    public MarketingExposureInfo(Integer num, String str, Long l, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.styleType = num.intValue();
        this.text = str;
        this.productId = l.longValue();
        this.productIdStr = str2;
    }
}
