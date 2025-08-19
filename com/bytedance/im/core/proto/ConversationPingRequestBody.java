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
public final class ConversationPingRequestBody extends Message<ConversationPingRequestBody, Builder> {
    public static final ProtoAdapter<ConversationPingRequestBody> ADAPTER = new ProtoAdapter_ConversationPingRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    public static final class ProtoAdapter_ConversationPingRequestBody extends ProtoAdapter<ConversationPingRequestBody> {
        public ProtoAdapter_ConversationPingRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationPingRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationPingRequestBody redact(ConversationPingRequestBody conversationPingRequestBody) {
            Builder builderNewBuilder = conversationPingRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationPingRequestBody conversationPingRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, conversationPingRequestBody.conversation_short_id) + conversationPingRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationPingRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationPingRequestBody conversationPingRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, conversationPingRequestBody.conversation_short_id);
            protoWriter.writeBytes(conversationPingRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationPingRequestBody, Builder> {
        public Long conversation_short_id;

        @Override // com.squareup.wire.Message.Builder
        public ConversationPingRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null) {
                return new ConversationPingRequestBody(this.conversation_short_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.replace(0, 2, "ConversationPingRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public ConversationPingRequestBody(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationPingRequestBody)) {
            return false;
        }
        ConversationPingRequestBody conversationPingRequestBody = (ConversationPingRequestBody) obj;
        if (unknownFields().equals(conversationPingRequestBody.unknownFields()) && this.conversation_short_id.equals(conversationPingRequestBody.conversation_short_id)) {
            return true;
        }
        return false;
    }

    public ConversationPingRequestBody(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
    }
}
