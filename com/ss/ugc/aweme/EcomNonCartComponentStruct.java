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
public final class EcomNonCartComponentStruct extends Message<EcomNonCartComponentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("raw_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String rawData;
    public static final Parcelable.Creator<EcomNonCartComponentStruct> CREATOR = new C445510HSg(EcomNonCartComponentStruct.class);
    public static final ProtoAdapter<EcomNonCartComponentStruct> ADAPTER = new ProtoAdapter_EcomNonCartComponentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.rawData);
    }

    public static final class ProtoAdapter_EcomNonCartComponentStruct extends ProtoAdapter<EcomNonCartComponentStruct> {
        public ProtoAdapter_EcomNonCartComponentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EcomNonCartComponentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EcomNonCartComponentStruct ecomNonCartComponentStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, ecomNonCartComponentStruct.rawData) + ecomNonCartComponentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EcomNonCartComponentStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.raw_data(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EcomNonCartComponentStruct ecomNonCartComponentStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ecomNonCartComponentStruct.rawData);
            protoWriter.writeBytes(ecomNonCartComponentStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EcomNonCartComponentStruct, Builder> {
        public String raw_data;

        @Override // com.squareup.wire.Message.Builder
        public EcomNonCartComponentStruct build() {
            return new EcomNonCartComponentStruct(this.raw_data, buildUnknownFields());
        }

        public Builder raw_data(String str) {
            this.raw_data = str;
            return this;
        }
    }

    public EcomNonCartComponentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.rawData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.raw_data = this.rawData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.rawData != null) {
            sb.append(", raw_data=");
            sb.append(this.rawData);
        }
        sb.replace(0, 2, "EcomNonCartComponentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EcomNonCartComponentStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public EcomNonCartComponentStruct(Parcel parcel) {
        super(parcel);
        this.rawData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EcomNonCartComponentStruct)) {
            return false;
        }
        EcomNonCartComponentStruct ecomNonCartComponentStruct = (EcomNonCartComponentStruct) obj;
        if (unknownFields().equals(ecomNonCartComponentStruct.unknownFields()) && Internal.equals(this.rawData, ecomNonCartComponentStruct.rawData)) {
            return true;
        }
        return false;
    }

    public EcomNonCartComponentStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.rawData = str;
    }
}
