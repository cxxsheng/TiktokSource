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
public final class ConversationMessagePreViewResponseBody extends Message<ConversationMessagePreViewResponseBody, Builder> {
    public static final ProtoAdapter<ConversationMessagePreViewResponseBody> ADAPTER = new ProtoAdapter_ConversationMessagePreViewResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> message_result;

    public static final class ProtoAdapter_ConversationMessagePreViewResponseBody extends ProtoAdapter<ConversationMessagePreViewResponseBody> {
        public ProtoAdapter_ConversationMessagePreViewResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationMessagePreViewResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, conversationMessagePreViewResponseBody.message_result) + conversationMessagePreViewResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessagePreViewResponseBody redact(ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody) {
            Builder builderNewBuilder = conversationMessagePreViewResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.message_result, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessagePreViewResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.message_result.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, conversationMessagePreViewResponseBody.message_result);
            protoWriter.writeBytes(conversationMessagePreViewResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationMessagePreViewResponseBody, Builder> {
        public List<MessageBody> message_result = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationMessagePreViewResponseBody build() {
            return new ConversationMessagePreViewResponseBody(this.message_result, buildUnknownFields());
        }

        public Builder message_result(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.message_result = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.message_result.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_result = Internal.copyOf("message_result", this.message_result);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.message_result.isEmpty()) {
            sb.append(", message_result=");
            sb.append(this.message_result);
        }
        sb.replace(0, 2, "ConversationMessagePreViewResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public ConversationMessagePreViewResponseBody(List<MessageBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationMessagePreViewResponseBody)) {
            return false;
        }
        ConversationMessagePreViewResponseBody conversationMessagePreViewResponseBody = (ConversationMessagePreViewResponseBody) obj;
        if (unknownFields().equals(conversationMessagePreViewResponseBody.unknownFields()) && this.message_result.equals(conversationMessagePreViewResponseBody.message_result)) {
            return true;
        }
        return false;
    }

    public ConversationMessagePreViewResponseBody(List<MessageBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_result = Internal.immutableCopyOf("message_result", list);
    }
}
