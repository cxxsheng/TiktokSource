package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class IndexSkipRange extends Message<IndexSkipRange, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long end_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long start_index;
    public static final ProtoAdapter<IndexSkipRange> ADAPTER = new ProtoAdapter_IndexSkipRange();
    public static final Long DEFAULT_START_INDEX = 0L;
    public static final Long DEFAULT_END_INDEX = 0L;

    public static final class ProtoAdapter_IndexSkipRange extends ProtoAdapter<IndexSkipRange> {
        public ProtoAdapter_IndexSkipRange() {
            super(FieldEncoding.LENGTH_DELIMITED, IndexSkipRange.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public IndexSkipRange redact(IndexSkipRange indexSkipRange) {
            Builder builderNewBuilder = indexSkipRange.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IndexSkipRange indexSkipRange) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, indexSkipRange.start_index) + protoAdapter.encodedSizeWithTag(2, indexSkipRange.end_index) + indexSkipRange.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IndexSkipRange decode(ProtoReader protoReader) {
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
                            builder.end_index(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.start_index(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, IndexSkipRange indexSkipRange) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, indexSkipRange.start_index);
            protoAdapter.encodeWithTag(protoWriter, 2, indexSkipRange.end_index);
            protoWriter.writeBytes(indexSkipRange.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<IndexSkipRange, Builder> {
        public Long end_index;
        public Long start_index;

        @Override // com.squareup.wire.Message.Builder
        public IndexSkipRange build() {
            return new IndexSkipRange(this.start_index, this.end_index, buildUnknownFields());
        }

        public Builder end_index(Long l) {
            this.end_index = l;
            return this;
        }

        public Builder start_index(Long l) {
            this.start_index = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.start_index = this.start_index;
        builder.end_index = this.end_index;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.start_index;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l2 = this.end_index;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.start_index != null) {
            sb.append(", start_index=");
            sb.append(this.start_index);
        }
        if (this.end_index != null) {
            sb.append(", end_index=");
            sb.append(this.end_index);
        }
        sb.replace(0, 2, "IndexSkipRange{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IndexSkipRange)) {
            return false;
        }
        IndexSkipRange indexSkipRange = (IndexSkipRange) obj;
        if (unknownFields().equals(indexSkipRange.unknownFields()) && Internal.equals(this.start_index, indexSkipRange.start_index) && Internal.equals(this.end_index, indexSkipRange.end_index)) {
            return true;
        }
        return false;
    }

    public IndexSkipRange(Long l, Long l2) {
        this(l, l2, ByteString.EMPTY);
    }

    public IndexSkipRange(Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.start_index = l;
        this.end_index = l2;
    }
}
