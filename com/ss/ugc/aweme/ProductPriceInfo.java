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
public final class ProductPriceInfo extends Message<ProductPriceInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("currency_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String currencyName;

    @SerializedName("currency_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String currencyType;

    @SerializedName("current_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String currentPrice;

    @SerializedName("origin_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String originPrice;

    @SerializedName("start_hint")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String startHint;
    public static final Parcelable.Creator<ProductPriceInfo> CREATOR = new C445510HSg(ProductPriceInfo.class);
    public static final ProtoAdapter<ProductPriceInfo> ADAPTER = new ProtoAdapter_ProductPriceInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.currencyType);
        parcel.writeString(this.currentPrice);
        parcel.writeString(this.originPrice);
        parcel.writeString(this.currencyName);
        parcel.writeString(this.startHint);
    }

    public static final class ProtoAdapter_ProductPriceInfo extends ProtoAdapter<ProductPriceInfo> {
        public ProtoAdapter_ProductPriceInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ProductPriceInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProductPriceInfo productPriceInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, productPriceInfo.currencyType) + protoAdapter.encodedSizeWithTag(2, productPriceInfo.currentPrice) + protoAdapter.encodedSizeWithTag(3, productPriceInfo.originPrice) + protoAdapter.encodedSizeWithTag(4, productPriceInfo.currencyName) + protoAdapter.encodedSizeWithTag(5, productPriceInfo.startHint) + productPriceInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProductPriceInfo decode(ProtoReader protoReader) {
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
                                        builder.start_hint(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.currency_name(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.origin_price(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.current_price(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.currency_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProductPriceInfo productPriceInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, productPriceInfo.currencyType);
            protoAdapter.encodeWithTag(protoWriter, 2, productPriceInfo.currentPrice);
            protoAdapter.encodeWithTag(protoWriter, 3, productPriceInfo.originPrice);
            protoAdapter.encodeWithTag(protoWriter, 4, productPriceInfo.currencyName);
            protoAdapter.encodeWithTag(protoWriter, 5, productPriceInfo.startHint);
            protoWriter.writeBytes(productPriceInfo.unknownFields());
        }
    }

    public ProductPriceInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ProductPriceInfo, Builder> {
        public String currency_name;
        public String currency_type;
        public String current_price;
        public String origin_price;
        public String start_hint;

        @Override // com.squareup.wire.Message.Builder
        public ProductPriceInfo build() {
            return new ProductPriceInfo(this.currency_type, this.current_price, this.origin_price, this.currency_name, this.start_hint, buildUnknownFields());
        }

        public Builder currency_name(String str) {
            this.currency_name = str;
            return this;
        }

        public Builder currency_type(String str) {
            this.currency_type = str;
            return this;
        }

        public Builder current_price(String str) {
            this.current_price = str;
            return this;
        }

        public Builder origin_price(String str) {
            this.origin_price = str;
            return this;
        }

        public Builder start_hint(String str) {
            this.start_hint = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.currencyType, this.currentPrice, this.originPrice, this.currencyName, this.startHint);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.currency_type = this.currencyType;
        builder.current_price = this.currentPrice;
        builder.origin_price = this.originPrice;
        builder.currency_name = this.currencyName;
        builder.start_hint = this.startHint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.currencyType != null) {
            sb.append(", currency_type=");
            sb.append(this.currencyType);
        }
        if (this.currentPrice != null) {
            sb.append(", current_price=");
            sb.append(this.currentPrice);
        }
        if (this.originPrice != null) {
            sb.append(", origin_price=");
            sb.append(this.originPrice);
        }
        if (this.currencyName != null) {
            sb.append(", currency_name=");
            sb.append(this.currencyName);
        }
        if (this.startHint != null) {
            sb.append(", start_hint=");
            sb.append(this.startHint);
        }
        sb.replace(0, 2, "ProductPriceInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ProductPriceInfo(Parcel parcel) {
        super(parcel);
        this.currencyType = parcel.readString();
        this.currentPrice = parcel.readString();
        this.originPrice = parcel.readString();
        this.currencyName = parcel.readString();
        this.startHint = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductPriceInfo)) {
            return false;
        }
        ProductPriceInfo productPriceInfo = (ProductPriceInfo) obj;
        if (unknownFields().equals(productPriceInfo.unknownFields()) && Internal.equals(this.currencyType, productPriceInfo.currencyType) && Internal.equals(this.currentPrice, productPriceInfo.currentPrice) && Internal.equals(this.originPrice, productPriceInfo.originPrice) && Internal.equals(this.currencyName, productPriceInfo.currencyName) && Internal.equals(this.startHint, productPriceInfo.startHint)) {
            return true;
        }
        return false;
    }

    public ProductPriceInfo(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public ProductPriceInfo(String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.currencyType = str;
        this.currentPrice = str2;
        this.originPrice = str3;
        this.currencyName = str4;
        this.startHint = str5;
    }
}
