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
public final class RapidPopWindowStruct extends Message<RapidPopWindowStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("amount")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int amount;

    @SerializedName("amount_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String amountType;

    @SerializedName("bottom_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String bottomText;

    @SerializedName("button_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String buttonText;

    @SerializedName("middle_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String middleText;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String schema;

    @SerializedName("top_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String topText;
    public static final Parcelable.Creator<RapidPopWindowStruct> CREATOR = new C445510HSg(RapidPopWindowStruct.class);
    public static final ProtoAdapter<RapidPopWindowStruct> ADAPTER = new ProtoAdapter_RapidPopWindowStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.amountType);
        parcel.writeInt(this.amount);
        parcel.writeString(this.topText);
        parcel.writeString(this.middleText);
        parcel.writeString(this.bottomText);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_RapidPopWindowStruct extends ProtoAdapter<RapidPopWindowStruct> {
        public ProtoAdapter_RapidPopWindowStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RapidPopWindowStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RapidPopWindowStruct rapidPopWindowStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, rapidPopWindowStruct.amountType) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(rapidPopWindowStruct.amount)) + protoAdapter.encodedSizeWithTag(3, rapidPopWindowStruct.topText) + protoAdapter.encodedSizeWithTag(4, rapidPopWindowStruct.middleText) + protoAdapter.encodedSizeWithTag(5, rapidPopWindowStruct.bottomText) + protoAdapter.encodedSizeWithTag(6, rapidPopWindowStruct.buttonText) + protoAdapter.encodedSizeWithTag(7, rapidPopWindowStruct.schema) + rapidPopWindowStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RapidPopWindowStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.amount_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.amount(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.top_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.middle_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.bottom_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.button_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RapidPopWindowStruct rapidPopWindowStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, rapidPopWindowStruct.amountType);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(rapidPopWindowStruct.amount));
            protoAdapter.encodeWithTag(protoWriter, 3, rapidPopWindowStruct.topText);
            protoAdapter.encodeWithTag(protoWriter, 4, rapidPopWindowStruct.middleText);
            protoAdapter.encodeWithTag(protoWriter, 5, rapidPopWindowStruct.bottomText);
            protoAdapter.encodeWithTag(protoWriter, 6, rapidPopWindowStruct.buttonText);
            protoAdapter.encodeWithTag(protoWriter, 7, rapidPopWindowStruct.schema);
            protoWriter.writeBytes(rapidPopWindowStruct.unknownFields());
        }
    }

    public RapidPopWindowStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RapidPopWindowStruct, Builder> {
        public int amount;
        public String amount_type;
        public String bottom_text;
        public String button_text;
        public String middle_text;
        public String schema;
        public String top_text;

        @Override // com.squareup.wire.Message.Builder
        public RapidPopWindowStruct build() {
            return new RapidPopWindowStruct(this.amount_type, Integer.valueOf(this.amount), this.top_text, this.middle_text, this.bottom_text, this.button_text, this.schema, buildUnknownFields());
        }

        public Builder amount_type(String str) {
            this.amount_type = str;
            return this;
        }

        public Builder bottom_text(String str) {
            this.bottom_text = str;
            return this;
        }

        public Builder button_text(String str) {
            this.button_text = str;
            return this;
        }

        public Builder middle_text(String str) {
            this.middle_text = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder top_text(String str) {
            this.top_text = str;
            return this;
        }

        public Builder amount(Integer num) {
            if (num == null) {
                return this;
            }
            this.amount = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.amountType, Integer.valueOf(this.amount), this.topText, this.middleText, this.bottomText, this.buttonText, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.amount_type = this.amountType;
        builder.amount = this.amount;
        builder.top_text = this.topText;
        builder.middle_text = this.middleText;
        builder.bottom_text = this.bottomText;
        builder.button_text = this.buttonText;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.amountType != null) {
            sb.append(", amount_type=");
            sb.append(this.amountType);
        }
        sb.append(", amount=");
        sb.append(this.amount);
        if (this.topText != null) {
            sb.append(", top_text=");
            sb.append(this.topText);
        }
        if (this.middleText != null) {
            sb.append(", middle_text=");
            sb.append(this.middleText);
        }
        if (this.bottomText != null) {
            sb.append(", bottom_text=");
            sb.append(this.bottomText);
        }
        if (this.buttonText != null) {
            sb.append(", button_text=");
            sb.append(this.buttonText);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "RapidPopWindowStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RapidPopWindowStruct(Parcel parcel) {
        super(parcel);
        this.amountType = parcel.readString();
        this.amount = parcel.readInt();
        this.topText = parcel.readString();
        this.middleText = parcel.readString();
        this.bottomText = parcel.readString();
        this.buttonText = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RapidPopWindowStruct)) {
            return false;
        }
        RapidPopWindowStruct rapidPopWindowStruct = (RapidPopWindowStruct) obj;
        if (unknownFields().equals(rapidPopWindowStruct.unknownFields()) && Internal.equals(this.amountType, rapidPopWindowStruct.amountType) && Internal.equals(Integer.valueOf(this.amount), Integer.valueOf(rapidPopWindowStruct.amount)) && Internal.equals(this.topText, rapidPopWindowStruct.topText) && Internal.equals(this.middleText, rapidPopWindowStruct.middleText) && Internal.equals(this.bottomText, rapidPopWindowStruct.bottomText) && Internal.equals(this.buttonText, rapidPopWindowStruct.buttonText) && Internal.equals(this.schema, rapidPopWindowStruct.schema)) {
            return true;
        }
        return false;
    }

    public RapidPopWindowStruct(String str, Integer num, String str2, String str3, String str4, String str5, String str6) {
        this(str, num, str2, str3, str4, str5, str6, ByteString.EMPTY);
    }

    public RapidPopWindowStruct(String str, Integer num, String str2, String str3, String str4, String str5, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.amountType = str;
        this.amount = num.intValue();
        this.topText = str2;
        this.middleText = str3;
        this.bottomText = str4;
        this.buttonText = str5;
        this.schema = str6;
    }
}
