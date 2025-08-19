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
public final class SeriesContentStructNew extends Message<SeriesContentStructNew, Builder> {
    public static final ProtoAdapter<SeriesContentStructNew> ADAPTER = new ProtoAdapter_SeriesContentStructNew();
    public static final long serialVersionUID = 0;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;

    @SerializedName("series_content_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long seriesContentType;

    public static final class ProtoAdapter_SeriesContentStructNew extends ProtoAdapter<SeriesContentStructNew> {
        public ProtoAdapter_SeriesContentStructNew() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesContentStructNew.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesContentStructNew seriesContentStructNew) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(seriesContentStructNew.seriesContentType)) + ProtoAdapter.STRING.encodedSizeWithTag(2, seriesContentStructNew.name) + seriesContentStructNew.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesContentStructNew decode(ProtoReader protoReader) {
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
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.series_content_type(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesContentStructNew seriesContentStructNew) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(seriesContentStructNew.seriesContentType));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, seriesContentStructNew.name);
            protoWriter.writeBytes(seriesContentStructNew.unknownFields());
        }
    }

    public SeriesContentStructNew() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesContentStructNew, Builder> {
        public String name;
        public long series_content_type;

        @Override // com.squareup.wire.Message.Builder
        public SeriesContentStructNew build() {
            return new SeriesContentStructNew(Long.valueOf(this.series_content_type), this.name, buildUnknownFields());
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder series_content_type(Long l) {
            if (l == null) {
                return this;
            }
            this.series_content_type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.series_content_type = this.seriesContentType;
        builder.name = this.name;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.seriesContentType), this.name);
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
        sb.replace(0, 2, "SeriesContentStructNew{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesContentStructNew)) {
            return false;
        }
        SeriesContentStructNew seriesContentStructNew = (SeriesContentStructNew) obj;
        if (unknownFields().equals(seriesContentStructNew.unknownFields()) && Internal.equals(Long.valueOf(this.seriesContentType), Long.valueOf(seriesContentStructNew.seriesContentType)) && Internal.equals(this.name, seriesContentStructNew.name)) {
            return true;
        }
        return false;
    }

    public SeriesContentStructNew(Long l, String str) {
        this(l, str, ByteString.EMPTY);
    }

    public SeriesContentStructNew(Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.seriesContentType = l.longValue();
        this.name = str;
    }
}
