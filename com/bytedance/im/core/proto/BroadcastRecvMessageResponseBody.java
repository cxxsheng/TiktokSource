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
public final class BroadcastRecvMessageResponseBody extends Message<BroadcastRecvMessageResponseBody, Builder> {
    public static final ProtoAdapter<BroadcastRecvMessageResponseBody> ADAPTER = new ProtoAdapter_BroadcastRecvMessageResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_cursor;

    public static final class ProtoAdapter_BroadcastRecvMessageResponseBody extends ProtoAdapter<BroadcastRecvMessageResponseBody> {
        public ProtoAdapter_BroadcastRecvMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BroadcastRecvMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastRecvMessageResponseBody redact(BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody) {
            Builder builderNewBuilder = broadcastRecvMessageResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, broadcastRecvMessageResponseBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(2, broadcastRecvMessageResponseBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, broadcastRecvMessageResponseBody.next_cursor) + broadcastRecvMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastRecvMessageResponseBody decode(ProtoReader protoReader) {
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
                                builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, broadcastRecvMessageResponseBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, broadcastRecvMessageResponseBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, broadcastRecvMessageResponseBody.next_cursor);
            protoWriter.writeBytes(broadcastRecvMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BroadcastRecvMessageResponseBody, Builder> {
        public Boolean has_more;
        public List<MessageBody> messages = Internal.newMutableList();
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public BroadcastRecvMessageResponseBody build() {
            return new BroadcastRecvMessageResponseBody(this.messages, this.has_more, this.next_cursor, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.next_cursor = this.next_cursor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37;
            Boolean bool = this.has_more;
            int iHashCode3 = 0;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l = this.next_cursor;
            if (l != null) {
                iHashCode3 = l.hashCode();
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
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        sb.replace(0, 2, "BroadcastRecvMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastRecvMessageResponseBody)) {
            return false;
        }
        BroadcastRecvMessageResponseBody broadcastRecvMessageResponseBody = (BroadcastRecvMessageResponseBody) obj;
        if (unknownFields().equals(broadcastRecvMessageResponseBody.unknownFields()) && this.messages.equals(broadcastRecvMessageResponseBody.messages) && Internal.equals(this.has_more, broadcastRecvMessageResponseBody.has_more) && Internal.equals(this.next_cursor, broadcastRecvMessageResponseBody.next_cursor)) {
            return true;
        }
        return false;
    }

    public BroadcastRecvMessageResponseBody(List<MessageBody> list, Boolean bool, Long l) {
        this(list, bool, l, ByteString.EMPTY);
    }

    public BroadcastRecvMessageResponseBody(List<MessageBody> list, Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.next_cursor = l;
    }
}
