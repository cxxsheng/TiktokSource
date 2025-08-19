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
public final class PhotoSearchEntrance extends Message<PhotoSearchEntrance, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ecom_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int ecomType;
    public static final Parcelable.Creator<PhotoSearchEntrance> CREATOR = new C445510HSg(PhotoSearchEntrance.class);
    public static final ProtoAdapter<PhotoSearchEntrance> ADAPTER = new ProtoAdapter_PhotoSearchEntrance();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.ecomType);
    }

    public static final class ProtoAdapter_PhotoSearchEntrance extends ProtoAdapter<PhotoSearchEntrance> {
        public ProtoAdapter_PhotoSearchEntrance() {
            super(FieldEncoding.LENGTH_DELIMITED, PhotoSearchEntrance.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PhotoSearchEntrance photoSearchEntrance) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(photoSearchEntrance.ecomType)) + photoSearchEntrance.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PhotoSearchEntrance decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ecom_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PhotoSearchEntrance photoSearchEntrance) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(photoSearchEntrance.ecomType));
            protoWriter.writeBytes(photoSearchEntrance.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PhotoSearchEntrance, Builder> {
        public int ecom_type;

        @Override // com.squareup.wire.Message.Builder
        public PhotoSearchEntrance build() {
            return new PhotoSearchEntrance(Integer.valueOf(this.ecom_type), buildUnknownFields());
        }

        public Builder ecom_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.ecom_type = num.intValue();
            return this;
        }
    }

    public PhotoSearchEntrance() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.ecomType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ecom_type = this.ecomType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", ecom_type=");
        sb.append(this.ecomType);
        sb.replace(0, 2, "PhotoSearchEntrance{");
        sb.append('}');
        return sb.toString();
    }

    public PhotoSearchEntrance(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public PhotoSearchEntrance(Parcel parcel) {
        super(parcel);
        this.ecomType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PhotoSearchEntrance)) {
            return false;
        }
        PhotoSearchEntrance photoSearchEntrance = (PhotoSearchEntrance) obj;
        if (unknownFields().equals(photoSearchEntrance.unknownFields()) && Internal.equals(Integer.valueOf(this.ecomType), Integer.valueOf(photoSearchEntrance.ecomType))) {
            return true;
        }
        return false;
    }

    public PhotoSearchEntrance(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ecomType = num.intValue();
    }
}
