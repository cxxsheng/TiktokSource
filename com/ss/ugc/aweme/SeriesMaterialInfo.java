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
public final class SeriesMaterialInfo extends Message<SeriesMaterialInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("material_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int materialType;
    public static final Parcelable.Creator<SeriesMaterialInfo> CREATOR = new C445510HSg(SeriesMaterialInfo.class);
    public static final ProtoAdapter<SeriesMaterialInfo> ADAPTER = new ProtoAdapter_SeriesMaterialInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.materialType);
    }

    public static final class ProtoAdapter_SeriesMaterialInfo extends ProtoAdapter<SeriesMaterialInfo> {
        public ProtoAdapter_SeriesMaterialInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesMaterialInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesMaterialInfo seriesMaterialInfo) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(seriesMaterialInfo.materialType)) + seriesMaterialInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesMaterialInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.material_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesMaterialInfo seriesMaterialInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(seriesMaterialInfo.materialType));
            protoWriter.writeBytes(seriesMaterialInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesMaterialInfo, Builder> {
        public int material_type;

        @Override // com.squareup.wire.Message.Builder
        public SeriesMaterialInfo build() {
            return new SeriesMaterialInfo(Integer.valueOf(this.material_type), buildUnknownFields());
        }

        public Builder material_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.material_type = num.intValue();
            return this;
        }
    }

    public SeriesMaterialInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.materialType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.material_type = this.materialType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", material_type=");
        sb.append(this.materialType);
        sb.replace(0, 2, "SeriesMaterialInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesMaterialInfo(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public SeriesMaterialInfo(Parcel parcel) {
        super(parcel);
        this.materialType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesMaterialInfo)) {
            return false;
        }
        SeriesMaterialInfo seriesMaterialInfo = (SeriesMaterialInfo) obj;
        if (unknownFields().equals(seriesMaterialInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.materialType), Integer.valueOf(seriesMaterialInfo.materialType))) {
            return true;
        }
        return false;
    }

    public SeriesMaterialInfo(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.materialType = num.intValue();
    }
}
