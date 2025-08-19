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
public final class BuyButtonStruct extends Message<BuyButtonStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("text_for_ad_charge")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String textForAdCharge;

    @SerializedName("text_with_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String textWithPrice;

    @SerializedName("text_without_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String textWithoutPrice;
    public static final Parcelable.Creator<BuyButtonStruct> CREATOR = new C445510HSg(BuyButtonStruct.class);
    public static final ProtoAdapter<BuyButtonStruct> ADAPTER = new ProtoAdapter_BuyButtonStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.textWithPrice);
        parcel.writeString(this.textWithoutPrice);
        parcel.writeString(this.textForAdCharge);
    }

    public static final class ProtoAdapter_BuyButtonStruct extends ProtoAdapter<BuyButtonStruct> {
        public ProtoAdapter_BuyButtonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, BuyButtonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BuyButtonStruct buyButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, buyButtonStruct.textWithPrice) + protoAdapter.encodedSizeWithTag(2, buyButtonStruct.textWithoutPrice) + protoAdapter.encodedSizeWithTag(3, buyButtonStruct.textForAdCharge) + buyButtonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BuyButtonStruct decode(ProtoReader protoReader) {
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
                                builder.text_for_ad_charge(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.text_without_price(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.text_with_price(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BuyButtonStruct buyButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, buyButtonStruct.textWithPrice);
            protoAdapter.encodeWithTag(protoWriter, 2, buyButtonStruct.textWithoutPrice);
            protoAdapter.encodeWithTag(protoWriter, 3, buyButtonStruct.textForAdCharge);
            protoWriter.writeBytes(buyButtonStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BuyButtonStruct, Builder> {
        public String text_for_ad_charge;
        public String text_with_price;
        public String text_without_price;

        @Override // com.squareup.wire.Message.Builder
        public BuyButtonStruct build() {
            return new BuyButtonStruct(this.text_with_price, this.text_without_price, this.text_for_ad_charge, buildUnknownFields());
        }

        public Builder text_for_ad_charge(String str) {
            this.text_for_ad_charge = str;
            return this;
        }

        public Builder text_with_price(String str) {
            this.text_with_price = str;
            return this;
        }

        public Builder text_without_price(String str) {
            this.text_without_price = str;
            return this;
        }
    }

    public BuyButtonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text_with_price = this.textWithPrice;
        builder.text_without_price = this.textWithoutPrice;
        builder.text_for_ad_charge = this.textForAdCharge;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.textWithPrice, this.textWithoutPrice, this.textForAdCharge);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.textWithPrice != null) {
            sb.append(", text_with_price=");
            sb.append(this.textWithPrice);
        }
        if (this.textWithoutPrice != null) {
            sb.append(", text_without_price=");
            sb.append(this.textWithoutPrice);
        }
        if (this.textForAdCharge != null) {
            sb.append(", text_for_ad_charge=");
            sb.append(this.textForAdCharge);
        }
        sb.replace(0, 2, "BuyButtonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public BuyButtonStruct(Parcel parcel) {
        super(parcel);
        this.textWithPrice = parcel.readString();
        this.textWithoutPrice = parcel.readString();
        this.textForAdCharge = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BuyButtonStruct)) {
            return false;
        }
        BuyButtonStruct buyButtonStruct = (BuyButtonStruct) obj;
        if (unknownFields().equals(buyButtonStruct.unknownFields()) && Internal.equals(this.textWithPrice, buyButtonStruct.textWithPrice) && Internal.equals(this.textWithoutPrice, buyButtonStruct.textWithoutPrice) && Internal.equals(this.textForAdCharge, buyButtonStruct.textForAdCharge)) {
            return true;
        }
        return false;
    }

    public BuyButtonStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public BuyButtonStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.textWithPrice = str;
        this.textWithoutPrice = str2;
        this.textForAdCharge = str3;
    }
}
