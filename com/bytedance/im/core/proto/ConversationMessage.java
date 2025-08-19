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
public final class ConversationMessage extends Message<ConversationMessage, Builder> {
    public static final ProtoAdapter<ConversationMessage> ADAPTER = new ProtoAdapter_ConversationMessage();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoV2#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final ConversationInfoV2 conversations;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadBubbleMessages#ADAPTER", tag = 3)
    public final ThreadBubbleMessages thread_bubble_message;

    public static final class ProtoAdapter_ConversationMessage extends ProtoAdapter<ConversationMessage> {
        public ProtoAdapter_ConversationMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationMessage conversationMessage) {
            return ConversationInfoV2.ADAPTER.encodedSizeWithTag(1, conversationMessage.conversations) + MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(2, conversationMessage.messages) + ThreadBubbleMessages.ADAPTER.encodedSizeWithTag(3, conversationMessage.thread_bubble_message) + conversationMessage.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessage redact(ConversationMessage conversationMessage) {
            Builder builderNewBuilder = conversationMessage.newBuilder();
            builderNewBuilder.conversations = ConversationInfoV2.ADAPTER.redact(builderNewBuilder.conversations);
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            ThreadBubbleMessages threadBubbleMessages = builderNewBuilder.thread_bubble_message;
            if (threadBubbleMessages != null) {
                builderNewBuilder.thread_bubble_message = ThreadBubbleMessages.ADAPTER.redact(threadBubbleMessages);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessage decode(ProtoReader protoReader) {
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
                                builder.thread_bubble_message(ThreadBubbleMessages.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.conversations(ConversationInfoV2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationMessage conversationMessage) {
            ConversationInfoV2.ADAPTER.encodeWithTag(protoWriter, 1, conversationMessage.conversations);
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, conversationMessage.messages);
            ThreadBubbleMessages.ADAPTER.encodeWithTag(protoWriter, 3, conversationMessage.thread_bubble_message);
            protoWriter.writeBytes(conversationMessage.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversations = this.conversations;
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.thread_bubble_message = this.thread_bubble_message;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationMessage, Builder> {
        public ConversationInfoV2 conversations;
        public List<MessageBody> messages = Internal.newMutableList();
        public ThreadBubbleMessages thread_bubble_message;

        @Override // com.squareup.wire.Message.Builder
        public ConversationMessage build() {
            ConversationInfoV2 conversationInfoV2 = this.conversations;
            if (conversationInfoV2 != null) {
                return new ConversationMessage(this.conversations, this.messages, this.thread_bubble_message, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(conversationInfoV2, "conversations");
        }

        public Builder conversations(ConversationInfoV2 conversationInfoV2) {
            this.conversations = conversationInfoV2;
            return this;
        }

        public Builder thread_bubble_message(ThreadBubbleMessages threadBubbleMessages) {
            this.thread_bubble_message = threadBubbleMessages;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.conversations.hashCode()) * 37) + this.messages.hashCode()) * 37;
            ThreadBubbleMessages threadBubbleMessages = this.thread_bubble_message;
            if (threadBubbleMessages != null) {
                iHashCode = threadBubbleMessages.hashCode();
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
        sb.append(", conversations=");
        sb.append(this.conversations);
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        if (this.thread_bubble_message != null) {
            sb.append(", thread_bubble_message=");
            sb.append(this.thread_bubble_message);
        }
        sb.replace(0, 2, "ConversationMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationMessage)) {
            return false;
        }
        ConversationMessage conversationMessage = (ConversationMessage) obj;
        if (unknownFields().equals(conversationMessage.unknownFields()) && this.conversations.equals(conversationMessage.conversations) && this.messages.equals(conversationMessage.messages) && Internal.equals(this.thread_bubble_message, conversationMessage.thread_bubble_message)) {
            return true;
        }
        return false;
    }

    public ConversationMessage(ConversationInfoV2 conversationInfoV2, List<MessageBody> list, ThreadBubbleMessages threadBubbleMessages) {
        this(conversationInfoV2, list, threadBubbleMessages, ByteString.EMPTY);
    }

    public ConversationMessage(ConversationInfoV2 conversationInfoV2, List<MessageBody> list, ThreadBubbleMessages threadBubbleMessages, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversations = conversationInfoV2;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.thread_bubble_message = threadBubbleMessages;
    }
}
