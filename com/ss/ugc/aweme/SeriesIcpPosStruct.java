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
public final class SeriesIcpPosStruct extends Message<SeriesIcpPosStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("x_pos")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int xPos;

    @SerializedName("y_pos")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int yPos;
    public static final Parcelable.Creator<SeriesIcpPosStruct> CREATOR = new C445510HSg(SeriesIcpPosStruct.class);
    public static final ProtoAdapter<SeriesIcpPosStruct> ADAPTER = new ProtoAdapter_SeriesIcpPosStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.xPos);
        parcel.writeInt(this.yPos);
    }

    public static final class ProtoAdapter_SeriesIcpPosStruct extends ProtoAdapter<SeriesIcpPosStruct> {
        public ProtoAdapter_SeriesIcpPosStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesIcpPosStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesIcpPosStruct seriesIcpPosStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(seriesIcpPosStruct.xPos)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(seriesIcpPosStruct.yPos)) + seriesIcpPosStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesIcpPosStruct decode(ProtoReader protoReader) {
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
                            builder.y_pos(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.x_pos(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesIcpPosStruct seriesIcpPosStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(seriesIcpPosStruct.xPos));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(seriesIcpPosStruct.yPos));
            protoWriter.writeBytes(seriesIcpPosStruct.unknownFields());
        }
    }

    public SeriesIcpPosStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesIcpPosStruct, Builder> {
        public int x_pos;
        public int y_pos;

        @Override // com.squareup.wire.Message.Builder
        public SeriesIcpPosStruct build() {
            return new SeriesIcpPosStruct(Integer.valueOf(this.x_pos), Integer.valueOf(this.y_pos), buildUnknownFields());
        }

        public Builder x_pos(Integer num) {
            if (num == null) {
                return this;
            }
            this.x_pos = num.intValue();
            return this;
        }

        public Builder y_pos(Integer num) {
            if (num == null) {
                return this;
            }
            this.y_pos = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.x_pos = this.xPos;
        builder.y_pos = this.yPos;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.xPos), Integer.valueOf(this.yPos));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", x_pos=");
        sb.append(this.xPos);
        sb.append(", y_pos=");
        sb.append(this.yPos);
        sb.replace(0, 2, "SeriesIcpPosStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesIcpPosStruct(Parcel parcel) {
        super(parcel);
        this.xPos = parcel.readInt();
        this.yPos = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesIcpPosStruct)) {
            return false;
        }
        SeriesIcpPosStruct seriesIcpPosStruct = (SeriesIcpPosStruct) obj;
        if (unknownFields().equals(seriesIcpPosStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.xPos), Integer.valueOf(seriesIcpPosStruct.xPos)) && Internal.equals(Integer.valueOf(this.yPos), Integer.valueOf(seriesIcpPosStruct.yPos))) {
            return true;
        }
        return false;
    }

    public SeriesIcpPosStruct(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public SeriesIcpPosStruct(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.xPos = num.intValue();
        this.yPos = num2.intValue();
    }
}
