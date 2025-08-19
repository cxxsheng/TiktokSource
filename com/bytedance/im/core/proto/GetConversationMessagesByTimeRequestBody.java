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
public final class GetConversationMessagesByTimeRequestBody extends Message<GetConversationMessagesByTimeRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long earliest_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer limit;
    public static final ProtoAdapter<GetConversationMessagesByTimeRequestBody> ADAPTER = new ProtoAdapter_GetConversationMessagesByTimeRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Long DEFAULT_EARLIEST_TIMESTAMP = 0L;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = 0;

    public static final class ProtoAdapter_GetConversationMessagesByTimeRequestBody extends ProtoAdapter<GetConversationMessagesByTimeRequestBody> {
        public ProtoAdapter_GetConversationMessagesByTimeRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationMessagesByTimeRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMessagesByTimeRequestBody redact(GetConversationMessagesByTimeRequestBody getConversationMessagesByTimeRequestBody) {
            Builder builderNewBuilder = getConversationMessagesByTimeRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationMessagesByTimeRequestBody getConversationMessagesByTimeRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getConversationMessagesByTimeRequestBody.conv_short_id) + protoAdapter.encodedSizeWithTag(2, getConversationMessagesByTimeRequestBody.earliest_timestamp) + protoAdapter.encodedSizeWithTag(3, getConversationMessagesByTimeRequestBody.cursor) + ProtoAdapter.INT32.encodedSizeWithTag(4, getConversationMessagesByTimeRequestBody.limit) + getConversationMessagesByTimeRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMessagesByTimeRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.limit(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.earliest_timestamp(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationMessagesByTimeRequestBody getConversationMessagesByTimeRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getConversationMessagesByTimeRequestBody.conv_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, getConversationMessagesByTimeRequestBody.earliest_timestamp);
            protoAdapter.encodeWithTag(protoWriter, 3, getConversationMessagesByTimeRequestBody.cursor);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, getConversationMessagesByTimeRequestBody.limit);
            protoWriter.writeBytes(getConversationMessagesByTimeRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.earliest_timestamp = this.earliest_timestamp;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetConversationMessagesByTimeRequestBody, Builder> {
        public Long conv_short_id;
        public Long cursor;
        public Long earliest_timestamp;
        public Integer limit;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationMessagesByTimeRequestBody build() {
            Long l = this.conv_short_id;
            if (l != null) {
                return new GetConversationMessagesByTimeRequestBody(this.conv_short_id, this.earliest_timestamp, this.cursor, this.limit, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conv_short_id");
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder earliest_timestamp(Long l) {
            this.earliest_timestamp = l;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((unknownFields().hashCode() * 37) + this.conv_short_id.hashCode()) * 37;
            Long l = this.earliest_timestamp;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l2 = this.cursor;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.limit;
            if (num != null) {
                iHashCode4 = num.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conv_short_id=");
        sb.append(this.conv_short_id);
        if (this.earliest_timestamp != null) {
            sb.append(", earliest_timestamp=");
            sb.append(this.earliest_timestamp);
        }
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        sb.replace(0, 2, "GetConversationMessagesByTimeRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationMessagesByTimeRequestBody)) {
            return false;
        }
        GetConversationMessagesByTimeRequestBody getConversationMessagesByTimeRequestBody = (GetConversationMessagesByTimeRequestBody) obj;
        if (unknownFields().equals(getConversationMessagesByTimeRequestBody.unknownFields()) && this.conv_short_id.equals(getConversationMessagesByTimeRequestBody.conv_short_id) && Internal.equals(this.earliest_timestamp, getConversationMessagesByTimeRequestBody.earliest_timestamp) && Internal.equals(this.cursor, getConversationMessagesByTimeRequestBody.cursor) && Internal.equals(this.limit, getConversationMessagesByTimeRequestBody.limit)) {
            return true;
        }
        return false;
    }

    public GetConversationMessagesByTimeRequestBody(Long l, Long l2, Long l3, Integer num) {
        this(l, l2, l3, num, ByteString.EMPTY);
    }

    public GetConversationMessagesByTimeRequestBody(Long l, Long l2, Long l3, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.earliest_timestamp = l2;
        this.cursor = l3;
        this.limit = num;
    }
}
