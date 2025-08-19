package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class ThreadBubbleMessages extends Message<ThreadBubbleMessages, Builder> {
    public static final ProtoAdapter<ThreadBubbleMessages> ADAPTER = new ProtoAdapter_ThreadBubbleMessages();
    public static final ThreadBubbleMessageDirection DEFAULT_MESSAGE_DIRECTION = ThreadBubbleMessageDirection.OLD;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<MessageBody> bubble_messages;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadBubbleMessageDirection#ADAPTER", tag = 4)
    public final ThreadBubbleMessageDirection message_direction;

    public static final class ProtoAdapter_ThreadBubbleMessages extends ProtoAdapter<ThreadBubbleMessages> {
        public ProtoAdapter_ThreadBubbleMessages() {
            super(FieldEncoding.LENGTH_DELIMITED, ThreadBubbleMessages.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ThreadBubbleMessages redact(ThreadBubbleMessages threadBubbleMessages) {
            Builder builderNewBuilder = threadBubbleMessages.newBuilder();
            Internal.redactElements(builderNewBuilder.bubble_messages, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ThreadBubbleMessages threadBubbleMessages) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(3, threadBubbleMessages.bubble_messages) + ThreadBubbleMessageDirection.ADAPTER.encodedSizeWithTag(4, threadBubbleMessages.message_direction) + threadBubbleMessages.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ThreadBubbleMessages decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 3) {
                        if (iNextTag != 4) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            try {
                                builder.message_direction(ThreadBubbleMessageDirection.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.ThreadBubbleMessages$ProtoAdapter_ThreadBubbleMessages", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        builder.bubble_messages.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ThreadBubbleMessages threadBubbleMessages) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, threadBubbleMessages.bubble_messages);
            ThreadBubbleMessageDirection.ADAPTER.encodeWithTag(protoWriter, 4, threadBubbleMessages.message_direction);
            protoWriter.writeBytes(threadBubbleMessages.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ThreadBubbleMessages, Builder> {
        public List<MessageBody> bubble_messages = Internal.newMutableList();
        public ThreadBubbleMessageDirection message_direction;

        @Override // com.squareup.wire.Message.Builder
        public ThreadBubbleMessages build() {
            return new ThreadBubbleMessages(this.bubble_messages, this.message_direction, buildUnknownFields());
        }

        public Builder message_direction(ThreadBubbleMessageDirection threadBubbleMessageDirection) {
            this.message_direction = threadBubbleMessageDirection;
            return this;
        }

        public Builder bubble_messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.bubble_messages = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.bubble_messages = Internal.copyOf("bubble_messages", this.bubble_messages);
        builder.message_direction = this.message_direction;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.bubble_messages.hashCode()) * 37;
            ThreadBubbleMessageDirection threadBubbleMessageDirection = this.message_direction;
            if (threadBubbleMessageDirection != null) {
                iHashCode = threadBubbleMessageDirection.hashCode();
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
        if (!this.bubble_messages.isEmpty()) {
            sb.append(", bubble_messages=");
            sb.append(this.bubble_messages);
        }
        if (this.message_direction != null) {
            sb.append(", message_direction=");
            sb.append(this.message_direction);
        }
        sb.replace(0, 2, "ThreadBubbleMessages{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThreadBubbleMessages)) {
            return false;
        }
        ThreadBubbleMessages threadBubbleMessages = (ThreadBubbleMessages) obj;
        if (unknownFields().equals(threadBubbleMessages.unknownFields()) && this.bubble_messages.equals(threadBubbleMessages.bubble_messages) && Internal.equals(this.message_direction, threadBubbleMessages.message_direction)) {
            return true;
        }
        return false;
    }

    public ThreadBubbleMessages(List<MessageBody> list, ThreadBubbleMessageDirection threadBubbleMessageDirection) {
        this(list, threadBubbleMessageDirection, ByteString.EMPTY);
    }

    public ThreadBubbleMessages(List<MessageBody> list, ThreadBubbleMessageDirection threadBubbleMessageDirection, ByteString byteString) {
        super(ADAPTER, byteString);
        this.bubble_messages = Internal.immutableCopyOf("bubble_messages", list);
        this.message_direction = threadBubbleMessageDirection;
    }
}
