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
public final class CSBConversationDeleteEvent extends Message<CSBConversationDeleteEvent, Builder> {
    public static final ProtoAdapter<CSBConversationDeleteEvent> ADAPTER = new ProtoAdapter_CSBConversationDeleteEvent();
    public static final Long DEFAULT_MIN_INDEX = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long min_index;

    public static final class ProtoAdapter_CSBConversationDeleteEvent extends ProtoAdapter<CSBConversationDeleteEvent> {
        public ProtoAdapter_CSBConversationDeleteEvent() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBConversationDeleteEvent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationDeleteEvent redact(CSBConversationDeleteEvent cSBConversationDeleteEvent) {
            Builder builderNewBuilder = cSBConversationDeleteEvent.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBConversationDeleteEvent cSBConversationDeleteEvent) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, cSBConversationDeleteEvent.min_index) + cSBConversationDeleteEvent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationDeleteEvent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.min_index(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CSBConversationDeleteEvent cSBConversationDeleteEvent) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, cSBConversationDeleteEvent.min_index);
            protoWriter.writeBytes(cSBConversationDeleteEvent.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CSBConversationDeleteEvent, Builder> {
        public Long min_index;

        @Override // com.squareup.wire.Message.Builder
        public CSBConversationDeleteEvent build() {
            return new CSBConversationDeleteEvent(this.min_index, buildUnknownFields());
        }

        public Builder min_index(Long l) {
            this.min_index = l;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.min_index;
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
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.min_index = this.min_index;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.min_index != null) {
            sb.append(", min_index=");
            sb.append(this.min_index);
        }
        sb.replace(0, 2, "CSBConversationDeleteEvent{");
        sb.append('}');
        return sb.toString();
    }

    public CSBConversationDeleteEvent(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBConversationDeleteEvent)) {
            return false;
        }
        CSBConversationDeleteEvent cSBConversationDeleteEvent = (CSBConversationDeleteEvent) obj;
        if (unknownFields().equals(cSBConversationDeleteEvent.unknownFields()) && Internal.equals(this.min_index, cSBConversationDeleteEvent.min_index)) {
            return true;
        }
        return false;
    }

    public CSBConversationDeleteEvent(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.min_index = l;
    }
}
