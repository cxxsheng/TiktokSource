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
public final class MessageExtraInfo extends Message<MessageExtraInfo, Builder> {
    public static final ProtoAdapter<MessageExtraInfo> ADAPTER = new ProtoAdapter_MessageExtraInfo();
    public static final Long DEFAULT_SORT_TIME = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sort_time;

    public static final class ProtoAdapter_MessageExtraInfo extends ProtoAdapter<MessageExtraInfo> {
        public ProtoAdapter_MessageExtraInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MessageExtraInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessageExtraInfo redact(MessageExtraInfo messageExtraInfo) {
            Builder builderNewBuilder = messageExtraInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessageExtraInfo messageExtraInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, messageExtraInfo.sort_time) + messageExtraInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessageExtraInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.sort_time(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MessageExtraInfo messageExtraInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, messageExtraInfo.sort_time);
            protoWriter.writeBytes(messageExtraInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessageExtraInfo, Builder> {
        public Long sort_time;

        @Override // com.squareup.wire.Message.Builder
        public MessageExtraInfo build() {
            return new MessageExtraInfo(this.sort_time, buildUnknownFields());
        }

        public Builder sort_time(Long l) {
            this.sort_time = l;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.sort_time;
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
        builder.sort_time = this.sort_time;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.sort_time != null) {
            sb.append(", sort_time=");
            sb.append(this.sort_time);
        }
        sb.replace(0, 2, "MessageExtraInfo{");
        sb.append('}');
        return sb.toString();
    }

    public MessageExtraInfo(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageExtraInfo)) {
            return false;
        }
        MessageExtraInfo messageExtraInfo = (MessageExtraInfo) obj;
        if (unknownFields().equals(messageExtraInfo.unknownFields()) && Internal.equals(this.sort_time, messageExtraInfo.sort_time)) {
            return true;
        }
        return false;
    }

    public MessageExtraInfo(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sort_time = l;
    }
}
