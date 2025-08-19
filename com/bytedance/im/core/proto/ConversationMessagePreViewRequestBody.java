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
public final class ConversationMessagePreViewRequestBody extends Message<ConversationMessagePreViewRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long conversation_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long message_id;
    public static final ProtoAdapter<ConversationMessagePreViewRequestBody> ADAPTER = new ProtoAdapter_ConversationMessagePreViewRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Long DEFAULT_MESSAGE_ID = 0L;
    public static final Long DEFAULT_CONVERSATION_INDEX = 0L;
    public static final Integer DEFAULT_INBOX_TYPE = 0;

    public static final class ProtoAdapter_ConversationMessagePreViewRequestBody extends ProtoAdapter<ConversationMessagePreViewRequestBody> {
        public ProtoAdapter_ConversationMessagePreViewRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationMessagePreViewRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessagePreViewRequestBody redact(ConversationMessagePreViewRequestBody conversationMessagePreViewRequestBody) {
            Builder builderNewBuilder = conversationMessagePreViewRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationMessagePreViewRequestBody conversationMessagePreViewRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, conversationMessagePreViewRequestBody.conv_short_id) + protoAdapter.encodedSizeWithTag(2, conversationMessagePreViewRequestBody.message_id) + protoAdapter.encodedSizeWithTag(3, conversationMessagePreViewRequestBody.conversation_index) + ProtoAdapter.INT32.encodedSizeWithTag(4, conversationMessagePreViewRequestBody.inbox_type) + conversationMessagePreViewRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessagePreViewRequestBody decode(ProtoReader protoReader) {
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
                                    builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.conversation_index(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.message_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationMessagePreViewRequestBody conversationMessagePreViewRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationMessagePreViewRequestBody.conv_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, conversationMessagePreViewRequestBody.message_id);
            protoAdapter.encodeWithTag(protoWriter, 3, conversationMessagePreViewRequestBody.conversation_index);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, conversationMessagePreViewRequestBody.inbox_type);
            protoWriter.writeBytes(conversationMessagePreViewRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.message_id = this.message_id;
        builder.conversation_index = this.conversation_index;
        builder.inbox_type = this.inbox_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.conv_short_id.hashCode()) * 37) + this.message_id.hashCode()) * 37) + this.conversation_index.hashCode()) * 37) + this.inbox_type.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conv_short_id=");
        sb.append(this.conv_short_id);
        sb.append(", message_id=");
        sb.append(this.message_id);
        sb.append(", conversation_index=");
        sb.append(this.conversation_index);
        sb.append(", inbox_type=");
        sb.append(this.inbox_type);
        sb.replace(0, 2, "ConversationMessagePreViewRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public static final class Builder extends Message.Builder<ConversationMessagePreViewRequestBody, Builder> {
        public Long conv_short_id;
        public Long conversation_index;
        public Integer inbox_type;
        public Long message_id;

        @Override // com.squareup.wire.Message.Builder
        public ConversationMessagePreViewRequestBody build() {
            Long l = this.conv_short_id;
            if (l != null && this.message_id != null && this.conversation_index != null && this.inbox_type != null) {
                return new ConversationMessagePreViewRequestBody(this.conv_short_id, this.message_id, this.conversation_index, this.inbox_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conv_short_id", this.message_id, "message_id", this.conversation_index, "conversation_index", this.inbox_type, "inbox_type");
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_index(Long l) {
            this.conversation_index = l;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder message_id(Long l) {
            this.message_id = l;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationMessagePreViewRequestBody)) {
            return false;
        }
        ConversationMessagePreViewRequestBody conversationMessagePreViewRequestBody = (ConversationMessagePreViewRequestBody) obj;
        if (unknownFields().equals(conversationMessagePreViewRequestBody.unknownFields()) && this.conv_short_id.equals(conversationMessagePreViewRequestBody.conv_short_id) && this.message_id.equals(conversationMessagePreViewRequestBody.message_id) && this.conversation_index.equals(conversationMessagePreViewRequestBody.conversation_index) && this.inbox_type.equals(conversationMessagePreViewRequestBody.inbox_type)) {
            return true;
        }
        return false;
    }

    public ConversationMessagePreViewRequestBody(Long l, Long l2, Long l3, Integer num) {
        this(l, l2, l3, num, ByteString.EMPTY);
    }

    public ConversationMessagePreViewRequestBody(Long l, Long l2, Long l3, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.message_id = l2;
        this.conversation_index = l3;
        this.inbox_type = num;
    }
}
