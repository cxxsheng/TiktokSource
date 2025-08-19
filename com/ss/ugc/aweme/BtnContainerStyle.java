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
public final class BtnContainerStyle extends Message<BtnContainerStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String color;

    @SerializedName("gradient_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int gradientType;
    public static final Parcelable.Creator<BtnContainerStyle> CREATOR = new C445510HSg(BtnContainerStyle.class);
    public static final ProtoAdapter<BtnContainerStyle> ADAPTER = new ProtoAdapter_BtnContainerStyle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.color);
        parcel.writeInt(this.gradientType);
    }

    public static final class ProtoAdapter_BtnContainerStyle extends ProtoAdapter<BtnContainerStyle> {
        public ProtoAdapter_BtnContainerStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, BtnContainerStyle.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BtnContainerStyle btnContainerStyle) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, btnContainerStyle.color) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(btnContainerStyle.gradientType)) + btnContainerStyle.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BtnContainerStyle decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.gradient_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.color(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BtnContainerStyle btnContainerStyle) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, btnContainerStyle.color);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(btnContainerStyle.gradientType));
            protoWriter.writeBytes(btnContainerStyle.unknownFields());
        }
    }

    public BtnContainerStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BtnContainerStyle, Builder> {
        public String color;
        public int gradient_type;

        @Override // com.squareup.wire.Message.Builder
        public BtnContainerStyle build() {
            return new BtnContainerStyle(this.color, Integer.valueOf(this.gradient_type), buildUnknownFields());
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder gradient_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.gradient_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.color = this.color;
        builder.gradient_type = this.gradientType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.color, Integer.valueOf(this.gradientType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        sb.append(", gradient_type=");
        sb.append(this.gradientType);
        sb.replace(0, 2, "BtnContainerStyle{");
        sb.append('}');
        return sb.toString();
    }

    public BtnContainerStyle(Parcel parcel) {
        super(parcel);
        this.color = parcel.readString();
        this.gradientType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BtnContainerStyle)) {
            return false;
        }
        BtnContainerStyle btnContainerStyle = (BtnContainerStyle) obj;
        if (unknownFields().equals(btnContainerStyle.unknownFields()) && Internal.equals(this.color, btnContainerStyle.color) && Internal.equals(Integer.valueOf(this.gradientType), Integer.valueOf(btnContainerStyle.gradientType))) {
            return true;
        }
        return false;
    }

    public BtnContainerStyle(String str, Integer num) {
        this(str, num, ByteString.EMPTY);
    }

    public BtnContainerStyle(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
        this.gradientType = num.intValue();
    }
}
