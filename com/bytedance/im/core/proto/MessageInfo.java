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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MessageInfo extends Message<MessageInfo, Builder> {
    public static final ProtoAdapter<MessageInfo> ADAPTER = new ProtoAdapter_MessageInfo();
    public static final MessageStatus DEFAULT_STATUS = MessageStatus.AVAILABLE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", tag = 2)
    public final MessageBody body;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageStatus#ADAPTER", tag = 1)
    public final MessageStatus status;

    public static final class ProtoAdapter_MessageInfo extends ProtoAdapter<MessageInfo> {
        public ProtoAdapter_MessageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MessageInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessageInfo messageInfo) {
            return MessageStatus.ADAPTER.encodedSizeWithTag(1, messageInfo.status) + MessageBody.ADAPTER.encodedSizeWithTag(2, messageInfo.body) + messageInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessageInfo redact(MessageInfo messageInfo) {
            Builder builderNewBuilder = messageInfo.newBuilder();
            MessageBody messageBody = builderNewBuilder.body;
            if (messageBody != null) {
                builderNewBuilder.body = MessageBody.ADAPTER.redact(messageBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessageInfo decode(ProtoReader protoReader) {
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
                            builder.body(MessageBody.ADAPTER.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.status(MessageStatus.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.mes43", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MessageInfo messageInfo) {
            MessageStatus.ADAPTER.encodeWithTag(protoWriter, 1, messageInfo.status);
            MessageBody.ADAPTER.encodeWithTag(protoWriter, 2, messageInfo.body);
            protoWriter.writeBytes(messageInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessageInfo, Builder> {
        public MessageBody body;
        public MessageStatus status;

        @Override // com.squareup.wire.Message.Builder
        public MessageInfo build() {
            return new MessageInfo(this.status, this.body, buildUnknownFields());
        }

        public Builder body(MessageBody messageBody) {
            this.body = messageBody;
            return this;
        }

        public Builder status(MessageStatus messageStatus) {
            this.status = messageStatus;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status = this.status;
        builder.body = this.body;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            MessageStatus messageStatus = this.status;
            int iHashCode3 = 0;
            if (messageStatus != null) {
                iHashCode = messageStatus.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            MessageBody messageBody = this.body;
            if (messageBody != null) {
                iHashCode3 = messageBody.hashCode();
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
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.body != null) {
            sb.append(", body=");
            sb.append(this.body);
        }
        sb.replace(0, 2, "MessageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageInfo)) {
            return false;
        }
        MessageInfo messageInfo = (MessageInfo) obj;
        if (unknownFields().equals(messageInfo.unknownFields()) && Internal.equals(this.status, messageInfo.status) && Internal.equals(this.body, messageInfo.body)) {
            return true;
        }
        return false;
    }

    public MessageInfo(MessageStatus messageStatus, MessageBody messageBody) {
        this(messageStatus, messageBody, ByteString.EMPTY);
    }

    public MessageInfo(MessageStatus messageStatus, MessageBody messageBody, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = messageStatus;
        this.body = messageBody;
    }
}
