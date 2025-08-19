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
public final class CSBConversationStatusChangeEvent extends Message<CSBConversationStatusChangeEvent, Builder> {
    public static final ProtoAdapter<CSBConversationStatusChangeEvent> ADAPTER = new ProtoAdapter_CSBConversationStatusChangeEvent();
    public static final Integer DEFAULT_CONVERSATION_STATUS = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer conversation_status;

    public static final class ProtoAdapter_CSBConversationStatusChangeEvent extends ProtoAdapter<CSBConversationStatusChangeEvent> {
        public ProtoAdapter_CSBConversationStatusChangeEvent() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBConversationStatusChangeEvent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationStatusChangeEvent redact(CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent) {
            Builder builderNewBuilder = cSBConversationStatusChangeEvent.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, cSBConversationStatusChangeEvent.conversation_status) + cSBConversationStatusChangeEvent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationStatusChangeEvent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, cSBConversationStatusChangeEvent.conversation_status);
            protoWriter.writeBytes(cSBConversationStatusChangeEvent.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CSBConversationStatusChangeEvent, Builder> {
        public Integer conversation_status;

        @Override // com.squareup.wire.Message.Builder
        public CSBConversationStatusChangeEvent build() {
            return new CSBConversationStatusChangeEvent(this.conversation_status, buildUnknownFields());
        }

        public Builder conversation_status(Integer num) {
            this.conversation_status = num;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.conversation_status;
            if (num != null) {
                iHashCode = num.hashCode();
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
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_status = this.conversation_status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_status != null) {
            sb.append(", conversation_status=");
            sb.append(this.conversation_status);
        }
        sb.replace(0, 2, "CSBConversationStatusChangeEvent{");
        sb.append('}');
        return sb.toString();
    }

    public CSBConversationStatusChangeEvent(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBConversationStatusChangeEvent)) {
            return false;
        }
        CSBConversationStatusChangeEvent cSBConversationStatusChangeEvent = (CSBConversationStatusChangeEvent) obj;
        if (unknownFields().equals(cSBConversationStatusChangeEvent.unknownFields()) && Internal.equals(this.conversation_status, cSBConversationStatusChangeEvent.conversation_status)) {
            return true;
        }
        return false;
    }

    public CSBConversationStatusChangeEvent(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_status = num;
    }
}
