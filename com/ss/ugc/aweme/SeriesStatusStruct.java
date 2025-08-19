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
public final class SeriesStatusStruct extends Message<SeriesStatusStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("is_collected")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int isCollected;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int status;

    @SerializedName("status_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String statusDesc;
    public static final Parcelable.Creator<SeriesStatusStruct> CREATOR = new C445510HSg(SeriesStatusStruct.class);
    public static final ProtoAdapter<SeriesStatusStruct> ADAPTER = new ProtoAdapter_SeriesStatusStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.status);
        parcel.writeString(this.statusDesc);
        parcel.writeInt(this.isCollected);
    }

    public static final class ProtoAdapter_SeriesStatusStruct extends ProtoAdapter<SeriesStatusStruct> {
        public ProtoAdapter_SeriesStatusStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesStatusStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesStatusStruct seriesStatusStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(seriesStatusStruct.status)) + ProtoAdapter.STRING.encodedSizeWithTag(2, seriesStatusStruct.statusDesc) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(seriesStatusStruct.isCollected)) + seriesStatusStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesStatusStruct decode(ProtoReader protoReader) {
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
                                builder.is_collected(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.status_desc(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesStatusStruct seriesStatusStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(seriesStatusStruct.status));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, seriesStatusStruct.statusDesc);
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(seriesStatusStruct.isCollected));
            protoWriter.writeBytes(seriesStatusStruct.unknownFields());
        }
    }

    public SeriesStatusStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesStatusStruct, Builder> {
        public int is_collected;
        public int status;
        public String status_desc;

        @Override // com.squareup.wire.Message.Builder
        public SeriesStatusStruct build() {
            return new SeriesStatusStruct(Integer.valueOf(this.status), this.status_desc, Integer.valueOf(this.is_collected), buildUnknownFields());
        }

        public Builder status_desc(String str) {
            this.status_desc = str;
            return this;
        }

        public Builder is_collected(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_collected = num.intValue();
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status = this.status;
        builder.status_desc = this.statusDesc;
        builder.is_collected = this.isCollected;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.status), this.statusDesc, Integer.valueOf(this.isCollected));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", status=");
        sb.append(this.status);
        if (this.statusDesc != null) {
            sb.append(", status_desc=");
            sb.append(this.statusDesc);
        }
        sb.append(", is_collected=");
        sb.append(this.isCollected);
        sb.replace(0, 2, "SeriesStatusStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesStatusStruct(Parcel parcel) {
        super(parcel);
        this.status = parcel.readInt();
        this.statusDesc = parcel.readString();
        this.isCollected = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesStatusStruct)) {
            return false;
        }
        SeriesStatusStruct seriesStatusStruct = (SeriesStatusStruct) obj;
        if (unknownFields().equals(seriesStatusStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(seriesStatusStruct.status)) && Internal.equals(this.statusDesc, seriesStatusStruct.statusDesc) && Internal.equals(Integer.valueOf(this.isCollected), Integer.valueOf(seriesStatusStruct.isCollected))) {
            return true;
        }
        return false;
    }

    public SeriesStatusStruct(Integer num, String str, Integer num2) {
        this(num, str, num2, ByteString.EMPTY);
    }

    public SeriesStatusStruct(Integer num, String str, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num.intValue();
        this.statusDesc = str;
        this.isCollected = num2.intValue();
    }
}
