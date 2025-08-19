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
public final class SeriesContentStruct extends Message<SeriesContentStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("jump_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String jumpSchema;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;

    @SerializedName("series_content_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int seriesContentType;
    public static final Parcelable.Creator<SeriesContentStruct> CREATOR = new C445510HSg(SeriesContentStruct.class);
    public static final ProtoAdapter<SeriesContentStruct> ADAPTER = new ProtoAdapter_SeriesContentStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.seriesContentType);
        parcel.writeString(this.name);
        parcel.writeString(this.jumpSchema);
    }

    public static final class ProtoAdapter_SeriesContentStruct extends ProtoAdapter<SeriesContentStruct> {
        public ProtoAdapter_SeriesContentStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesContentStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesContentStruct seriesContentStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(seriesContentStruct.seriesContentType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, seriesContentStruct.name) + protoAdapter.encodedSizeWithTag(3, seriesContentStruct.jumpSchema) + seriesContentStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesContentStruct decode(ProtoReader protoReader) {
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
                                builder.jump_schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.series_content_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesContentStruct seriesContentStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(seriesContentStruct.seriesContentType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, seriesContentStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 3, seriesContentStruct.jumpSchema);
            protoWriter.writeBytes(seriesContentStruct.unknownFields());
        }
    }

    public SeriesContentStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesContentStruct, Builder> {
        public String jump_schema;
        public String name;
        public int series_content_type;

        @Override // com.squareup.wire.Message.Builder
        public SeriesContentStruct build() {
            return new SeriesContentStruct(Integer.valueOf(this.series_content_type), this.name, this.jump_schema, buildUnknownFields());
        }

        public Builder jump_schema(String str) {
            this.jump_schema = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder series_content_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.series_content_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.series_content_type = this.seriesContentType;
        builder.name = this.name;
        builder.jump_schema = this.jumpSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.seriesContentType), this.name, this.jumpSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", series_content_type=");
        sb.append(this.seriesContentType);
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.jumpSchema != null) {
            sb.append(", jump_schema=");
            sb.append(this.jumpSchema);
        }
        sb.replace(0, 2, "SeriesContentStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesContentStruct(Parcel parcel) {
        super(parcel);
        this.seriesContentType = parcel.readInt();
        this.name = parcel.readString();
        this.jumpSchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesContentStruct)) {
            return false;
        }
        SeriesContentStruct seriesContentStruct = (SeriesContentStruct) obj;
        if (unknownFields().equals(seriesContentStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.seriesContentType), Integer.valueOf(seriesContentStruct.seriesContentType)) && Internal.equals(this.name, seriesContentStruct.name) && Internal.equals(this.jumpSchema, seriesContentStruct.jumpSchema)) {
            return true;
        }
        return false;
    }

    public SeriesContentStruct(Integer num, String str, String str2) {
        this(num, str, str2, ByteString.EMPTY);
    }

    public SeriesContentStruct(Integer num, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.seriesContentType = num.intValue();
        this.name = str;
        this.jumpSchema = str2;
    }
}
