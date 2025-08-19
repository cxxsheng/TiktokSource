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
public final class ConversationMessageMatch extends Message<ConversationMessageMatch, Builder> {
    public static final ProtoAdapter<ConversationMessageMatch> ADAPTER = new ProtoAdapter_ConversationMessageMatch();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCoreInfo#ADAPTER", tag = 1)
    public final ConversationCoreInfo conv;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REQUIRED, tag = 2)
    public final MessageBody msg;

    public static final class ProtoAdapter_ConversationMessageMatch extends ProtoAdapter<ConversationMessageMatch> {
        public ProtoAdapter_ConversationMessageMatch() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationMessageMatch.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationMessageMatch conversationMessageMatch) {
            return ConversationCoreInfo.ADAPTER.encodedSizeWithTag(1, conversationMessageMatch.conv) + MessageBody.ADAPTER.encodedSizeWithTag(2, conversationMessageMatch.msg) + conversationMessageMatch.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessageMatch redact(ConversationMessageMatch conversationMessageMatch) {
            Builder builderNewBuilder = conversationMessageMatch.newBuilder();
            ConversationCoreInfo conversationCoreInfo = builderNewBuilder.conv;
            if (conversationCoreInfo != null) {
                builderNewBuilder.conv = ConversationCoreInfo.ADAPTER.redact(conversationCoreInfo);
            }
            builderNewBuilder.msg = MessageBody.ADAPTER.redact(builderNewBuilder.msg);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessageMatch decode(ProtoReader protoReader) {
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
                            builder.msg(MessageBody.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.conv(ConversationCoreInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationMessageMatch conversationMessageMatch) {
            ConversationCoreInfo.ADAPTER.encodeWithTag(protoWriter, 1, conversationMessageMatch.conv);
            MessageBody.ADAPTER.encodeWithTag(protoWriter, 2, conversationMessageMatch.msg);
            protoWriter.writeBytes(conversationMessageMatch.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv = this.conv;
        builder.msg = this.msg;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationMessageMatch, Builder> {
        public ConversationCoreInfo conv;
        public MessageBody msg;

        @Override // com.squareup.wire.Message.Builder
        public ConversationMessageMatch build() {
            MessageBody messageBody = this.msg;
            if (messageBody != null) {
                return new ConversationMessageMatch(this.conv, this.msg, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(messageBody, "msg");
        }

        public Builder conv(ConversationCoreInfo conversationCoreInfo) {
            this.conv = conversationCoreInfo;
            return this;
        }

        public Builder msg(MessageBody messageBody) {
            this.msg = messageBody;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            ConversationCoreInfo conversationCoreInfo = this.conv;
            if (conversationCoreInfo != null) {
                iHashCode = conversationCoreInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.msg.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv != null) {
            sb.append(", conv=");
            sb.append(this.conv);
        }
        sb.append(", msg=");
        sb.append(this.msg);
        sb.replace(0, 2, "ConversationMessageMatch{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationMessageMatch)) {
            return false;
        }
        ConversationMessageMatch conversationMessageMatch = (ConversationMessageMatch) obj;
        if (unknownFields().equals(conversationMessageMatch.unknownFields()) && Internal.equals(this.conv, conversationMessageMatch.conv) && this.msg.equals(conversationMessageMatch.msg)) {
            return true;
        }
        return false;
    }

    public ConversationMessageMatch(ConversationCoreInfo conversationCoreInfo, MessageBody messageBody) {
        this(conversationCoreInfo, messageBody, ByteString.EMPTY);
    }

    public ConversationMessageMatch(ConversationCoreInfo conversationCoreInfo, MessageBody messageBody, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv = conversationCoreInfo;
        this.msg = messageBody;
    }
}
