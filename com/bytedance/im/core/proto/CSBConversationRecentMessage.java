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
public final class CSBConversationRecentMessage extends Message<CSBConversationRecentMessage, Builder> {
    public static final ProtoAdapter<CSBConversationRecentMessage> ADAPTER = new ProtoAdapter_CSBConversationRecentMessage();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationInfo#ADAPTER", tag = 3)
    public final CSBConversationInfo conversation_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBMessage#ADAPTER", tag = 2)
    public final CSBMessage message;

    public static final class ProtoAdapter_CSBConversationRecentMessage extends ProtoAdapter<CSBConversationRecentMessage> {
        public ProtoAdapter_CSBConversationRecentMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBConversationRecentMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBConversationRecentMessage cSBConversationRecentMessage) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, cSBConversationRecentMessage.conversation_short_id) + CSBMessage.ADAPTER.encodedSizeWithTag(2, cSBConversationRecentMessage.message) + CSBConversationInfo.ADAPTER.encodedSizeWithTag(3, cSBConversationRecentMessage.conversation_info) + cSBConversationRecentMessage.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationRecentMessage redact(CSBConversationRecentMessage cSBConversationRecentMessage) {
            Builder builderNewBuilder = cSBConversationRecentMessage.newBuilder();
            CSBMessage cSBMessage = builderNewBuilder.message;
            if (cSBMessage != null) {
                builderNewBuilder.message = CSBMessage.ADAPTER.redact(cSBMessage);
            }
            CSBConversationInfo cSBConversationInfo = builderNewBuilder.conversation_info;
            if (cSBConversationInfo != null) {
                builderNewBuilder.conversation_info = CSBConversationInfo.ADAPTER.redact(cSBConversationInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationRecentMessage decode(ProtoReader protoReader) {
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
                                builder.conversation_info(CSBConversationInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.message(CSBMessage.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CSBConversationRecentMessage cSBConversationRecentMessage) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, cSBConversationRecentMessage.conversation_short_id);
            CSBMessage.ADAPTER.encodeWithTag(protoWriter, 2, cSBConversationRecentMessage.message);
            CSBConversationInfo.ADAPTER.encodeWithTag(protoWriter, 3, cSBConversationRecentMessage.conversation_info);
            protoWriter.writeBytes(cSBConversationRecentMessage.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.message = this.message;
        builder.conversation_info = this.conversation_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<CSBConversationRecentMessage, Builder> {
        public CSBConversationInfo conversation_info;
        public Long conversation_short_id;
        public CSBMessage message;

        @Override // com.squareup.wire.Message.Builder
        public CSBConversationRecentMessage build() {
            Long l = this.conversation_short_id;
            if (l != null) {
                return new CSBConversationRecentMessage(this.conversation_short_id, this.message, this.conversation_info, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id");
        }

        public Builder conversation_info(CSBConversationInfo cSBConversationInfo) {
            this.conversation_info = cSBConversationInfo;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder message(CSBMessage cSBMessage) {
            this.message = cSBMessage;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37;
            CSBMessage cSBMessage = this.message;
            int iHashCode3 = 0;
            if (cSBMessage != null) {
                iHashCode = cSBMessage.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            CSBConversationInfo cSBConversationInfo = this.conversation_info;
            if (cSBConversationInfo != null) {
                iHashCode3 = cSBConversationInfo.hashCode();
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
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        if (this.message != null) {
            sb.append(", message=");
            sb.append(this.message);
        }
        if (this.conversation_info != null) {
            sb.append(", conversation_info=");
            sb.append(this.conversation_info);
        }
        sb.replace(0, 2, "CSBConversationRecentMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBConversationRecentMessage)) {
            return false;
        }
        CSBConversationRecentMessage cSBConversationRecentMessage = (CSBConversationRecentMessage) obj;
        if (unknownFields().equals(cSBConversationRecentMessage.unknownFields()) && this.conversation_short_id.equals(cSBConversationRecentMessage.conversation_short_id) && Internal.equals(this.message, cSBConversationRecentMessage.message) && Internal.equals(this.conversation_info, cSBConversationRecentMessage.conversation_info)) {
            return true;
        }
        return false;
    }

    public CSBConversationRecentMessage(Long l, CSBMessage cSBMessage, CSBConversationInfo cSBConversationInfo) {
        this(l, cSBMessage, cSBConversationInfo, ByteString.EMPTY);
    }

    public CSBConversationRecentMessage(Long l, CSBMessage cSBMessage, CSBConversationInfo cSBConversationInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.message = cSBMessage;
        this.conversation_info = cSBConversationInfo;
    }
}
