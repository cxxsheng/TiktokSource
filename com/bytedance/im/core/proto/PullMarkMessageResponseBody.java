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
public final class PullMarkMessageResponseBody extends Message<PullMarkMessageResponseBody, Builder> {
    public static final ProtoAdapter<PullMarkMessageResponseBody> ADAPTER = new ProtoAdapter_PullMarkMessageResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageExtraInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<MessageExtraInfo> msg_extras;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_cursor;

    public static final class ProtoAdapter_PullMarkMessageResponseBody extends ProtoAdapter<PullMarkMessageResponseBody> {
        public ProtoAdapter_PullMarkMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, PullMarkMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PullMarkMessageResponseBody redact(PullMarkMessageResponseBody pullMarkMessageResponseBody) {
            Builder builderNewBuilder = pullMarkMessageResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            Internal.redactElements(builderNewBuilder.msg_extras, MessageExtraInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PullMarkMessageResponseBody pullMarkMessageResponseBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, pullMarkMessageResponseBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(2, pullMarkMessageResponseBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, pullMarkMessageResponseBody.next_cursor) + MessageExtraInfo.ADAPTER.asRepeated().encodedSizeWithTag(4, pullMarkMessageResponseBody.msg_extras) + pullMarkMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PullMarkMessageResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.msg_extras.add(MessageExtraInfo.ADAPTER.decode(protoReader));
                                }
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
        public void encode(ProtoWriter protoWriter, PullMarkMessageResponseBody pullMarkMessageResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, pullMarkMessageResponseBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, pullMarkMessageResponseBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, pullMarkMessageResponseBody.next_cursor);
            MessageExtraInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, pullMarkMessageResponseBody.msg_extras);
            protoWriter.writeBytes(pullMarkMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PullMarkMessageResponseBody, Builder> {
        public Boolean has_more;
        public List<MessageBody> messages = Internal.newMutableList();
        public List<MessageExtraInfo> msg_extras = Internal.newMutableList();
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public PullMarkMessageResponseBody build() {
            return new PullMarkMessageResponseBody(this.messages, this.has_more, this.next_cursor, this.msg_extras, buildUnknownFields());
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

        public Builder msg_extras(List<MessageExtraInfo> list) {
            Internal.checkElementsNotNull(list);
            this.msg_extras = list;
            return this;
        }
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
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.msg_extras.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.next_cursor = this.next_cursor;
        builder.msg_extras = Internal.copyOf("msg_extras", this.msg_extras);
        builder.addUnknownFields(unknownFields());
        return builder;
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
        if (!this.msg_extras.isEmpty()) {
            sb.append(", msg_extras=");
            sb.append(this.msg_extras);
        }
        sb.replace(0, 2, "PullMarkMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PullMarkMessageResponseBody)) {
            return false;
        }
        PullMarkMessageResponseBody pullMarkMessageResponseBody = (PullMarkMessageResponseBody) obj;
        if (unknownFields().equals(pullMarkMessageResponseBody.unknownFields()) && this.messages.equals(pullMarkMessageResponseBody.messages) && Internal.equals(this.has_more, pullMarkMessageResponseBody.has_more) && Internal.equals(this.next_cursor, pullMarkMessageResponseBody.next_cursor) && this.msg_extras.equals(pullMarkMessageResponseBody.msg_extras)) {
            return true;
        }
        return false;
    }

    public PullMarkMessageResponseBody(List<MessageBody> list, Boolean bool, Long l, List<MessageExtraInfo> list2) {
        this(list, bool, l, list2, ByteString.EMPTY);
    }

    public PullMarkMessageResponseBody(List<MessageBody> list, Boolean bool, Long l, List<MessageExtraInfo> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.next_cursor = l;
        this.msg_extras = Internal.immutableCopyOf("msg_extras", list2);
    }
}
