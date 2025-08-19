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
public final class CSBConversationCountStatusChangeEvent extends Message<CSBConversationCountStatusChangeEvent, Builder> {
    public static final ProtoAdapter<CSBConversationCountStatusChangeEvent> ADAPTER = new ProtoAdapter_CSBConversationCountStatusChangeEvent();
    public static final Integer DEFAULT_CONVERSATION_COUNT_STATUS = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer conversation_count_status;

    public static final class ProtoAdapter_CSBConversationCountStatusChangeEvent extends ProtoAdapter<CSBConversationCountStatusChangeEvent> {
        public ProtoAdapter_CSBConversationCountStatusChangeEvent() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBConversationCountStatusChangeEvent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationCountStatusChangeEvent redact(CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent) {
            Builder builderNewBuilder = cSBConversationCountStatusChangeEvent.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, cSBConversationCountStatusChangeEvent.conversation_count_status) + cSBConversationCountStatusChangeEvent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationCountStatusChangeEvent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_count_status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, cSBConversationCountStatusChangeEvent.conversation_count_status);
            protoWriter.writeBytes(cSBConversationCountStatusChangeEvent.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CSBConversationCountStatusChangeEvent, Builder> {
        public Integer conversation_count_status;

        @Override // com.squareup.wire.Message.Builder
        public CSBConversationCountStatusChangeEvent build() {
            return new CSBConversationCountStatusChangeEvent(this.conversation_count_status, buildUnknownFields());
        }

        public Builder conversation_count_status(Integer num) {
            this.conversation_count_status = num;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.conversation_count_status;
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
        builder.conversation_count_status = this.conversation_count_status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_count_status != null) {
            sb.append(", conversation_count_status=");
            sb.append(this.conversation_count_status);
        }
        sb.replace(0, 2, "CSBConversationCountStatusChangeEvent{");
        sb.append('}');
        return sb.toString();
    }

    public CSBConversationCountStatusChangeEvent(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBConversationCountStatusChangeEvent)) {
            return false;
        }
        CSBConversationCountStatusChangeEvent cSBConversationCountStatusChangeEvent = (CSBConversationCountStatusChangeEvent) obj;
        if (unknownFields().equals(cSBConversationCountStatusChangeEvent.unknownFields()) && Internal.equals(this.conversation_count_status, cSBConversationCountStatusChangeEvent.conversation_count_status)) {
            return true;
        }
        return false;
    }

    public CSBConversationCountStatusChangeEvent(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_count_status = num;
    }
}
