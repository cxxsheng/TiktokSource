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
public final class AnchorPreSeparator extends Message<AnchorPreSeparator, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("differential_char")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String differentialChar;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<AnchorPreSeparator> CREATOR = new C445510HSg(AnchorPreSeparator.class);
    public static final ProtoAdapter<AnchorPreSeparator> ADAPTER = new ProtoAdapter_AnchorPreSeparator();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.differentialChar);
    }

    public static final class ProtoAdapter_AnchorPreSeparator extends ProtoAdapter<AnchorPreSeparator> {
        public ProtoAdapter_AnchorPreSeparator() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorPreSeparator.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorPreSeparator anchorPreSeparator) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(anchorPreSeparator.type)) + ProtoAdapter.STRING.encodedSizeWithTag(2, anchorPreSeparator.differentialChar) + anchorPreSeparator.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorPreSeparator decode(ProtoReader protoReader) {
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
                            builder.differential_char(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorPreSeparator anchorPreSeparator) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(anchorPreSeparator.type));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, anchorPreSeparator.differentialChar);
            protoWriter.writeBytes(anchorPreSeparator.unknownFields());
        }
    }

    public AnchorPreSeparator() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorPreSeparator, Builder> {
        public String differential_char;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public AnchorPreSeparator build() {
            return new AnchorPreSeparator(Integer.valueOf(this.type), this.differential_char, buildUnknownFields());
        }

        public Builder differential_char(String str) {
            this.differential_char = str;
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.differential_char = this.differentialChar;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.differentialChar);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.differentialChar != null) {
            sb.append(", differential_char=");
            sb.append(this.differentialChar);
        }
        sb.replace(0, 2, "AnchorPreSeparator{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorPreSeparator(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.differentialChar = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorPreSeparator)) {
            return false;
        }
        AnchorPreSeparator anchorPreSeparator = (AnchorPreSeparator) obj;
        if (unknownFields().equals(anchorPreSeparator.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(anchorPreSeparator.type)) && Internal.equals(this.differentialChar, anchorPreSeparator.differentialChar)) {
            return true;
        }
        return false;
    }

    public AnchorPreSeparator(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public AnchorPreSeparator(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.differentialChar = str;
    }
}
