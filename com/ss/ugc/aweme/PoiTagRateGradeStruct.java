package com.ss.ugc.aweme;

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
public final class PoiTagRateGradeStruct extends Message<PoiTagRateGradeStruct, Builder> {
    public static final ProtoAdapter<PoiTagRateGradeStruct> ADAPTER = new ProtoAdapter_PoiTagRateGradeStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int type;

    public static final class ProtoAdapter_PoiTagRateGradeStruct extends ProtoAdapter<PoiTagRateGradeStruct> {
        public ProtoAdapter_PoiTagRateGradeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiTagRateGradeStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiTagRateGradeStruct poiTagRateGradeStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(poiTagRateGradeStruct.type)) + poiTagRateGradeStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiTagRateGradeStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PoiTagRateGradeStruct poiTagRateGradeStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(poiTagRateGradeStruct.type));
            protoWriter.writeBytes(poiTagRateGradeStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PoiTagRateGradeStruct, Builder> {
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public PoiTagRateGradeStruct build() {
            return new PoiTagRateGradeStruct(Integer.valueOf(this.type), buildUnknownFields());
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    public PoiTagRateGradeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.replace(0, 2, "PoiTagRateGradeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiTagRateGradeStruct(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiTagRateGradeStruct)) {
            return false;
        }
        PoiTagRateGradeStruct poiTagRateGradeStruct = (PoiTagRateGradeStruct) obj;
        if (unknownFields().equals(poiTagRateGradeStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(poiTagRateGradeStruct.type))) {
            return true;
        }
        return false;
    }

    public PoiTagRateGradeStruct(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
    }
}
