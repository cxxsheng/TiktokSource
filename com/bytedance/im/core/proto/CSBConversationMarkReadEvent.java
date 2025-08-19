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
public final class CSBConversationMarkReadEvent extends Message<CSBConversationMarkReadEvent, Builder> {
    public static final ProtoAdapter<CSBConversationMarkReadEvent> ADAPTER = new ProtoAdapter_CSBConversationMarkReadEvent();
    public static final Integer DEFAULT_READ_BADGE_COUNT = 0;
    public static final Integer DEFAULT_READ_IMPORTANT_BADGE_COUNT = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer read_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer read_important_badge_count;

    public static final class ProtoAdapter_CSBConversationMarkReadEvent extends ProtoAdapter<CSBConversationMarkReadEvent> {
        public ProtoAdapter_CSBConversationMarkReadEvent() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBConversationMarkReadEvent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationMarkReadEvent redact(CSBConversationMarkReadEvent cSBConversationMarkReadEvent) {
            Builder builderNewBuilder = cSBConversationMarkReadEvent.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBConversationMarkReadEvent cSBConversationMarkReadEvent) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, cSBConversationMarkReadEvent.read_badge_count) + protoAdapter.encodedSizeWithTag(2, cSBConversationMarkReadEvent.read_important_badge_count) + cSBConversationMarkReadEvent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationMarkReadEvent decode(ProtoReader protoReader) {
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
                            builder.read_important_badge_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CSBConversationMarkReadEvent cSBConversationMarkReadEvent) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, cSBConversationMarkReadEvent.read_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 2, cSBConversationMarkReadEvent.read_important_badge_count);
            protoWriter.writeBytes(cSBConversationMarkReadEvent.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CSBConversationMarkReadEvent, Builder> {
        public Integer read_badge_count;
        public Integer read_important_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public CSBConversationMarkReadEvent build() {
            return new CSBConversationMarkReadEvent(this.read_badge_count, this.read_important_badge_count, buildUnknownFields());
        }

        public Builder read_badge_count(Integer num) {
            this.read_badge_count = num;
            return this;
        }

        public Builder read_important_badge_count(Integer num) {
            this.read_important_badge_count = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.read_badge_count = this.read_badge_count;
        builder.read_important_badge_count = this.read_important_badge_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.read_badge_count;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num2 = this.read_important_badge_count;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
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
        if (this.read_badge_count != null) {
            sb.append(", read_badge_count=");
            sb.append(this.read_badge_count);
        }
        if (this.read_important_badge_count != null) {
            sb.append(", read_important_badge_count=");
            sb.append(this.read_important_badge_count);
        }
        sb.replace(0, 2, "CSBConversationMarkReadEvent{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBConversationMarkReadEvent)) {
            return false;
        }
        CSBConversationMarkReadEvent cSBConversationMarkReadEvent = (CSBConversationMarkReadEvent) obj;
        if (unknownFields().equals(cSBConversationMarkReadEvent.unknownFields()) && Internal.equals(this.read_badge_count, cSBConversationMarkReadEvent.read_badge_count) && Internal.equals(this.read_important_badge_count, cSBConversationMarkReadEvent.read_important_badge_count)) {
            return true;
        }
        return false;
    }

    public CSBConversationMarkReadEvent(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public CSBConversationMarkReadEvent(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.read_badge_count = num;
        this.read_important_badge_count = num2;
    }
}
