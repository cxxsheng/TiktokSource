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
public final class GetBlockConversationWhiteMemberListRequestBody extends Message<GetBlockConversationWhiteMemberListRequestBody, Builder> {
    public static final ProtoAdapter<GetBlockConversationWhiteMemberListRequestBody> ADAPTER = new ProtoAdapter_GetBlockConversationWhiteMemberListRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long limit;

    public static final class ProtoAdapter_GetBlockConversationWhiteMemberListRequestBody extends ProtoAdapter<GetBlockConversationWhiteMemberListRequestBody> {
        public ProtoAdapter_GetBlockConversationWhiteMemberListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetBlockConversationWhiteMemberListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockConversationWhiteMemberListRequestBody redact(GetBlockConversationWhiteMemberListRequestBody getBlockConversationWhiteMemberListRequestBody) {
            Builder builderNewBuilder = getBlockConversationWhiteMemberListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetBlockConversationWhiteMemberListRequestBody getBlockConversationWhiteMemberListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getBlockConversationWhiteMemberListRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(2, getBlockConversationWhiteMemberListRequestBody.cursor) + protoAdapter.encodedSizeWithTag(3, getBlockConversationWhiteMemberListRequestBody.limit) + getBlockConversationWhiteMemberListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockConversationWhiteMemberListRequestBody decode(ProtoReader protoReader) {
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
                                builder.limit(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetBlockConversationWhiteMemberListRequestBody getBlockConversationWhiteMemberListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getBlockConversationWhiteMemberListRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, getBlockConversationWhiteMemberListRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 3, getBlockConversationWhiteMemberListRequestBody.limit);
            protoWriter.writeBytes(getBlockConversationWhiteMemberListRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetBlockConversationWhiteMemberListRequestBody, Builder> {
        public Long conversation_short_id;
        public Long cursor;
        public Long limit;

        @Override // com.squareup.wire.Message.Builder
        public GetBlockConversationWhiteMemberListRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.cursor != null && this.limit != null) {
                return new GetBlockConversationWhiteMemberListRequestBody(this.conversation_short_id, this.cursor, this.limit, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.cursor, "cursor", this.limit, "limit");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.cursor.hashCode()) * 37) + this.limit.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.replace(0, 2, "GetBlockConversationWhiteMemberListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetBlockConversationWhiteMemberListRequestBody)) {
            return false;
        }
        GetBlockConversationWhiteMemberListRequestBody getBlockConversationWhiteMemberListRequestBody = (GetBlockConversationWhiteMemberListRequestBody) obj;
        if (unknownFields().equals(getBlockConversationWhiteMemberListRequestBody.unknownFields()) && this.conversation_short_id.equals(getBlockConversationWhiteMemberListRequestBody.conversation_short_id) && this.cursor.equals(getBlockConversationWhiteMemberListRequestBody.cursor) && this.limit.equals(getBlockConversationWhiteMemberListRequestBody.limit)) {
            return true;
        }
        return false;
    }

    public GetBlockConversationWhiteMemberListRequestBody(Long l, Long l2, Long l3) {
        this(l, l2, l3, ByteString.EMPTY);
    }

    public GetBlockConversationWhiteMemberListRequestBody(Long l, Long l2, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.cursor = l2;
        this.limit = l3;
    }
}
