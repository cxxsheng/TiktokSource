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
public final class LynxCardStruct extends Message<LynxCardStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("card_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int cardType;

    @SerializedName("is_lynx_card")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isLynxCard;

    @SerializedName("lynx_params")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String lynxParams;
    public static final Parcelable.Creator<LynxCardStruct> CREATOR = new C445510HSg(LynxCardStruct.class);
    public static final ProtoAdapter<LynxCardStruct> ADAPTER = new ProtoAdapter_LynxCardStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isLynxCard ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.cardType);
        parcel.writeString(this.lynxParams);
    }

    public static final class ProtoAdapter_LynxCardStruct extends ProtoAdapter<LynxCardStruct> {
        public ProtoAdapter_LynxCardStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LynxCardStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LynxCardStruct lynxCardStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(lynxCardStruct.isLynxCard)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(lynxCardStruct.cardType)) + ProtoAdapter.STRING.encodedSizeWithTag(3, lynxCardStruct.lynxParams) + lynxCardStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LynxCardStruct decode(ProtoReader protoReader) {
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
                                builder.lynx_params(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.card_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.is_lynx_card(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LynxCardStruct lynxCardStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(lynxCardStruct.isLynxCard));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(lynxCardStruct.cardType));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, lynxCardStruct.lynxParams);
            protoWriter.writeBytes(lynxCardStruct.unknownFields());
        }
    }

    public LynxCardStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LynxCardStruct, Builder> {
        public int card_type;
        public boolean is_lynx_card;
        public String lynx_params;

        @Override // com.squareup.wire.Message.Builder
        public LynxCardStruct build() {
            return new LynxCardStruct(Boolean.valueOf(this.is_lynx_card), Integer.valueOf(this.card_type), this.lynx_params, buildUnknownFields());
        }

        public Builder lynx_params(String str) {
            this.lynx_params = str;
            return this;
        }

        public Builder card_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.card_type = num.intValue();
            return this;
        }

        public Builder is_lynx_card(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_lynx_card = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_lynx_card = this.isLynxCard;
        builder.card_type = this.cardType;
        builder.lynx_params = this.lynxParams;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isLynxCard), Integer.valueOf(this.cardType), this.lynxParams);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_lynx_card=");
        sb.append(this.isLynxCard);
        sb.append(", card_type=");
        sb.append(this.cardType);
        if (this.lynxParams != null) {
            sb.append(", lynx_params=");
            sb.append(this.lynxParams);
        }
        sb.replace(0, 2, "LynxCardStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LynxCardStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isLynxCard = z;
        this.cardType = parcel.readInt();
        this.lynxParams = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LynxCardStruct)) {
            return false;
        }
        LynxCardStruct lynxCardStruct = (LynxCardStruct) obj;
        if (unknownFields().equals(lynxCardStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.isLynxCard), Boolean.valueOf(lynxCardStruct.isLynxCard)) && Internal.equals(Integer.valueOf(this.cardType), Integer.valueOf(lynxCardStruct.cardType)) && Internal.equals(this.lynxParams, lynxCardStruct.lynxParams)) {
            return true;
        }
        return false;
    }

    public LynxCardStruct(Boolean bool, Integer num, String str) {
        this(bool, num, str, ByteString.EMPTY);
    }

    public LynxCardStruct(Boolean bool, Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isLynxCard = bool.booleanValue();
        this.cardType = num.intValue();
        this.lynxParams = str;
    }
}
