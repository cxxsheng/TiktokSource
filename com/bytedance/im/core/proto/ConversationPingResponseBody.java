package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationPingResponseBody extends Message<ConversationPingResponseBody, Builder> {
    public static final ProtoAdapter<ConversationPingResponseBody> ADAPTER = new ProtoAdapter_ConversationPingResponseBody();
    public static final Long DEFAULT_ONLINE_COUNT = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long online_count;

    public static final class ProtoAdapter_ConversationPingResponseBody extends ProtoAdapter<ConversationPingResponseBody> {
        public ProtoAdapter_ConversationPingResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationPingResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationPingResponseBody redact(ConversationPingResponseBody conversationPingResponseBody) {
            Builder builderNewBuilder = conversationPingResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationPingResponseBody conversationPingResponseBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, conversationPingResponseBody.messages) + ProtoAdapter.INT64.encodedSizeWithTag(2, conversationPingResponseBody.online_count) + conversationPingResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationPingResponseBody decode(ProtoReader protoReader) {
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
                            builder.online_count(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationPingResponseBody conversationPingResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, conversationPingResponseBody.messages);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, conversationPingResponseBody.online_count);
            protoWriter.writeBytes(conversationPingResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationPingResponseBody, Builder> {
        public List<MessageBody> messages = Internal.newMutableList();
        public Long online_count;

        @Override // com.squareup.wire.Message.Builder
        public ConversationPingResponseBody build() {
            return new ConversationPingResponseBody(this.messages, this.online_count, buildUnknownFields());
        }

        public Builder online_count(Long l) {
            this.online_count = l;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.online_count = this.online_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37;
            Long l = this.online_count;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        if (this.online_count != null) {
            sb.append(", online_count=");
            sb.append(this.online_count);
        }
        sb.replace(0, 2, "ConversationPingResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationPingResponseBody)) {
            return false;
        }
        ConversationPingResponseBody conversationPingResponseBody = (ConversationPingResponseBody) obj;
        if (unknownFields().equals(conversationPingResponseBody.unknownFields()) && this.messages.equals(conversationPingResponseBody.messages) && Internal.equals(this.online_count, conversationPingResponseBody.online_count)) {
            return true;
        }
        return false;
    }

    public ConversationPingResponseBody(List<MessageBody> list, Long l) {
        this(list, l, ByteString.EMPTY);
    }

    public ConversationPingResponseBody(List<MessageBody> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.online_count = l;
    }
}
