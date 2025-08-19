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
public final class GetRecentMsgVersionRange extends Message<GetRecentMsgVersionRange, Builder> {
    public static final ProtoAdapter<GetRecentMsgVersionRange> ADAPTER = new ProtoAdapter_GetRecentMsgVersionRange();
    public static final Long DEFAULT_LEFT_SIDE = 0L;
    public static final Long DEFAULT_RIGHT_SIDE = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long left_side;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long right_side;

    public static final class ProtoAdapter_GetRecentMsgVersionRange extends ProtoAdapter<GetRecentMsgVersionRange> {
        public ProtoAdapter_GetRecentMsgVersionRange() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentMsgVersionRange.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentMsgVersionRange redact(GetRecentMsgVersionRange getRecentMsgVersionRange) {
            Builder builderNewBuilder = getRecentMsgVersionRange.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentMsgVersionRange getRecentMsgVersionRange) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getRecentMsgVersionRange.left_side) + protoAdapter.encodedSizeWithTag(2, getRecentMsgVersionRange.right_side) + getRecentMsgVersionRange.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentMsgVersionRange decode(ProtoReader protoReader) {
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
                            builder.right_side(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.left_side(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetRecentMsgVersionRange getRecentMsgVersionRange) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getRecentMsgVersionRange.left_side);
            protoAdapter.encodeWithTag(protoWriter, 2, getRecentMsgVersionRange.right_side);
            protoWriter.writeBytes(getRecentMsgVersionRange.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetRecentMsgVersionRange, Builder> {
        public Long left_side;
        public Long right_side;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentMsgVersionRange build() {
            return new GetRecentMsgVersionRange(this.left_side, this.right_side, buildUnknownFields());
        }

        public Builder left_side(Long l) {
            this.left_side = l;
            return this;
        }

        public Builder right_side(Long l) {
            this.right_side = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.left_side = this.left_side;
        builder.right_side = this.right_side;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.left_side;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l2 = this.right_side;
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
        if (this.left_side != null) {
            sb.append(", left_side=");
            sb.append(this.left_side);
        }
        if (this.right_side != null) {
            sb.append(", right_side=");
            sb.append(this.right_side);
        }
        sb.replace(0, 2, "GetRecentMsgVersionRange{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentMsgVersionRange)) {
            return false;
        }
        GetRecentMsgVersionRange getRecentMsgVersionRange = (GetRecentMsgVersionRange) obj;
        if (unknownFields().equals(getRecentMsgVersionRange.unknownFields()) && Internal.equals(this.left_side, getRecentMsgVersionRange.left_side) && Internal.equals(this.right_side, getRecentMsgVersionRange.right_side)) {
            return true;
        }
        return false;
    }

    public GetRecentMsgVersionRange(Long l, Long l2) {
        this(l, l2, ByteString.EMPTY);
    }

    public GetRecentMsgVersionRange(Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.left_side = l;
        this.right_side = l2;
    }
}
