package com.bytedance.sync.v4.protocal;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BsyncCursor extends Message<BsyncCursor, Builder> {
    public static final ProtoAdapter<BsyncCursor> ADAPTER = new ProtoAdapter_BsyncCursor();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long cursor;

    public static final class ProtoAdapter_BsyncCursor extends ProtoAdapter<BsyncCursor> {
        public ProtoAdapter_BsyncCursor() {
            super(FieldEncoding.LENGTH_DELIMITED, BsyncCursor.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BsyncCursor redact(BsyncCursor bsyncCursor) {
            Builder builderNewBuilder = bsyncCursor.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BsyncCursor bsyncCursor) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, bsyncCursor.cursor) + bsyncCursor.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BsyncCursor decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BsyncCursor bsyncCursor) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, bsyncCursor.cursor);
            protoWriter.writeBytes(bsyncCursor.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BsyncCursor, Builder> {
        public Long cursor;

        @Override // com.squareup.wire.Message.Builder
        public BsyncCursor build() {
            Long l = this.cursor;
            if (l != null) {
                return new BsyncCursor(this.cursor, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "cursor");
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.cursor.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.replace(0, 2, "BsyncCursor{");
        sb.append('}');
        return sb.toString();
    }

    public BsyncCursor(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BsyncCursor)) {
            return false;
        }
        BsyncCursor bsyncCursor = (BsyncCursor) obj;
        if (unknownFields().equals(bsyncCursor.unknownFields()) && this.cursor.equals(bsyncCursor.cursor)) {
            return true;
        }
        return false;
    }

    public BsyncCursor(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
    }
}
