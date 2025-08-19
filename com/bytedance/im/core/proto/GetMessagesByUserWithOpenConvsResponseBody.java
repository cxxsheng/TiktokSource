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
public final class GetMessagesByUserWithOpenConvsResponseBody extends Message<GetMessagesByUserWithOpenConvsResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<ConversationBadgeCountInfo> conversation_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 8)
    public final List<Long> hasmore_message_conv_list;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long next_cmd_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long next_conversation_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long next_interval;

    @WireField(adapter = "com.bytedance.im.core.proto.GetOpenConvsResponseBody#ADAPTER", tag = 21)
    public final GetOpenConvsResponseBody open_convs_body;
    public static final ProtoAdapter<GetMessagesByUserWithOpenConvsResponseBody> ADAPTER = new ProtoAdapter_GetMessagesByUserWithOpenConvsResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_INTERVAL = 0L;
    public static final Long DEFAULT_NEXT_CONVERSATION_VERSION = 0L;
    public static final Long DEFAULT_NEXT_CMD_INDEX = 0L;

    public static final class ProtoAdapter_GetMessagesByUserWithOpenConvsResponseBody extends ProtoAdapter<GetMessagesByUserWithOpenConvsResponseBody> {
        public ProtoAdapter_GetMessagesByUserWithOpenConvsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessagesByUserWithOpenConvsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByUserWithOpenConvsResponseBody redact(GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody) {
            Builder builderNewBuilder = getMessagesByUserWithOpenConvsResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            Internal.redactElements(builderNewBuilder.conversation_badge_count, ConversationBadgeCountInfo.ADAPTER);
            GetOpenConvsResponseBody getOpenConvsResponseBody = builderNewBuilder.open_convs_body;
            if (getOpenConvsResponseBody != null) {
                builderNewBuilder.open_convs_body = GetOpenConvsResponseBody.ADAPTER.redact(getOpenConvsResponseBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody) {
            int iEncodedSizeWithTag = MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, getMessagesByUserWithOpenConvsResponseBody.messages);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getMessagesByUserWithOpenConvsResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getMessagesByUserWithOpenConvsResponseBody.has_more) + protoAdapter.encodedSizeWithTag(4, getMessagesByUserWithOpenConvsResponseBody.next_interval) + protoAdapter.encodedSizeWithTag(5, getMessagesByUserWithOpenConvsResponseBody.next_conversation_version) + ConversationBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(6, getMessagesByUserWithOpenConvsResponseBody.conversation_badge_count) + protoAdapter.encodedSizeWithTag(7, getMessagesByUserWithOpenConvsResponseBody.next_cmd_index) + protoAdapter.asRepeated().encodedSizeWithTag(8, getMessagesByUserWithOpenConvsResponseBody.hasmore_message_conv_list) + GetOpenConvsResponseBody.ADAPTER.encodedSizeWithTag(21, getMessagesByUserWithOpenConvsResponseBody.open_convs_body) + getMessagesByUserWithOpenConvsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByUserWithOpenConvsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 21) {
                        switch (iNextTag) {
                            case 1:
                                builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                                break;
                            case 2:
                                builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 3:
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 4:
                                builder.next_interval(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 5:
                                builder.next_conversation_version(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 6:
                                builder.conversation_badge_count.add(ConversationBadgeCountInfo.ADAPTER.decode(protoReader));
                                break;
                            case 7:
                                builder.next_cmd_index(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 8:
                                builder.hasmore_message_conv_list.add(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.open_convs_body(GetOpenConvsResponseBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getMessagesByUserWithOpenConvsResponseBody.messages);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, getMessagesByUserWithOpenConvsResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getMessagesByUserWithOpenConvsResponseBody.has_more);
            protoAdapter.encodeWithTag(protoWriter, 4, getMessagesByUserWithOpenConvsResponseBody.next_interval);
            protoAdapter.encodeWithTag(protoWriter, 5, getMessagesByUserWithOpenConvsResponseBody.next_conversation_version);
            ConversationBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, getMessagesByUserWithOpenConvsResponseBody.conversation_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 7, getMessagesByUserWithOpenConvsResponseBody.next_cmd_index);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 8, getMessagesByUserWithOpenConvsResponseBody.hasmore_message_conv_list);
            GetOpenConvsResponseBody.ADAPTER.encodeWithTag(protoWriter, 21, getMessagesByUserWithOpenConvsResponseBody.open_convs_body);
            protoWriter.writeBytes(getMessagesByUserWithOpenConvsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessagesByUserWithOpenConvsResponseBody, Builder> {
        public Boolean has_more;
        public Long next_cmd_index;
        public Long next_conversation_version;
        public Long next_cursor;
        public Long next_interval;
        public GetOpenConvsResponseBody open_convs_body;
        public List<MessageBody> messages = Internal.newMutableList();
        public List<ConversationBadgeCountInfo> conversation_badge_count = Internal.newMutableList();
        public List<Long> hasmore_message_conv_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetMessagesByUserWithOpenConvsResponseBody build() {
            return new GetMessagesByUserWithOpenConvsResponseBody(this.messages, this.next_cursor, this.has_more, this.next_interval, this.next_conversation_version, this.conversation_badge_count, this.next_cmd_index, this.hasmore_message_conv_list, this.open_convs_body, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cmd_index(Long l) {
            this.next_cmd_index = l;
            return this;
        }

        public Builder next_conversation_version(Long l) {
            this.next_conversation_version = l;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder next_interval(Long l) {
            this.next_interval = l;
            return this;
        }

        public Builder open_convs_body(GetOpenConvsResponseBody getOpenConvsResponseBody) {
            this.open_convs_body = getOpenConvsResponseBody;
            return this;
        }

        public Builder conversation_badge_count(List<ConversationBadgeCountInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_badge_count = list;
            return this;
        }

        public Builder hasmore_message_conv_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.hasmore_message_conv_list = list;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = ((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37;
            Long l = this.next_cursor;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.next_interval;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l3 = this.next_conversation_version;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode8 = (((i4 + iHashCode4) * 37) + this.conversation_badge_count.hashCode()) * 37;
            Long l4 = this.next_cmd_index;
            if (l4 != null) {
                iHashCode5 = l4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int iHashCode9 = (((iHashCode8 + iHashCode5) * 37) + this.hasmore_message_conv_list.hashCode()) * 37;
            GetOpenConvsResponseBody getOpenConvsResponseBody = this.open_convs_body;
            if (getOpenConvsResponseBody != null) {
                iHashCode7 = getOpenConvsResponseBody.hashCode();
            }
            int i5 = iHashCode9 + iHashCode7;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.next_interval = this.next_interval;
        builder.next_conversation_version = this.next_conversation_version;
        builder.conversation_badge_count = Internal.copyOf("conversation_badge_count", this.conversation_badge_count);
        builder.next_cmd_index = this.next_cmd_index;
        builder.hasmore_message_conv_list = Internal.copyOf("hasmore_message_conv_list", this.hasmore_message_conv_list);
        builder.open_convs_body = this.open_convs_body;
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
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.next_interval != null) {
            sb.append(", next_interval=");
            sb.append(this.next_interval);
        }
        if (this.next_conversation_version != null) {
            sb.append(", next_conversation_version=");
            sb.append(this.next_conversation_version);
        }
        if (!this.conversation_badge_count.isEmpty()) {
            sb.append(", conversation_badge_count=");
            sb.append(this.conversation_badge_count);
        }
        if (this.next_cmd_index != null) {
            sb.append(", next_cmd_index=");
            sb.append(this.next_cmd_index);
        }
        if (!this.hasmore_message_conv_list.isEmpty()) {
            sb.append(", hasmore_message_conv_list=");
            sb.append(this.hasmore_message_conv_list);
        }
        if (this.open_convs_body != null) {
            sb.append(", open_convs_body=");
            sb.append(this.open_convs_body);
        }
        sb.replace(0, 2, "GetMessagesByUserWithOpenConvsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessagesByUserWithOpenConvsResponseBody)) {
            return false;
        }
        GetMessagesByUserWithOpenConvsResponseBody getMessagesByUserWithOpenConvsResponseBody = (GetMessagesByUserWithOpenConvsResponseBody) obj;
        if (unknownFields().equals(getMessagesByUserWithOpenConvsResponseBody.unknownFields()) && this.messages.equals(getMessagesByUserWithOpenConvsResponseBody.messages) && Internal.equals(this.next_cursor, getMessagesByUserWithOpenConvsResponseBody.next_cursor) && Internal.equals(this.has_more, getMessagesByUserWithOpenConvsResponseBody.has_more) && Internal.equals(this.next_interval, getMessagesByUserWithOpenConvsResponseBody.next_interval) && Internal.equals(this.next_conversation_version, getMessagesByUserWithOpenConvsResponseBody.next_conversation_version) && this.conversation_badge_count.equals(getMessagesByUserWithOpenConvsResponseBody.conversation_badge_count) && Internal.equals(this.next_cmd_index, getMessagesByUserWithOpenConvsResponseBody.next_cmd_index) && this.hasmore_message_conv_list.equals(getMessagesByUserWithOpenConvsResponseBody.hasmore_message_conv_list) && Internal.equals(this.open_convs_body, getMessagesByUserWithOpenConvsResponseBody.open_convs_body)) {
            return true;
        }
        return false;
    }

    public GetMessagesByUserWithOpenConvsResponseBody(List<MessageBody> list, Long l, Boolean bool, Long l2, Long l3, List<ConversationBadgeCountInfo> list2, Long l4, List<Long> list3, GetOpenConvsResponseBody getOpenConvsResponseBody) {
        this(list, l, bool, l2, l3, list2, l4, list3, getOpenConvsResponseBody, ByteString.EMPTY);
    }

    public GetMessagesByUserWithOpenConvsResponseBody(List<MessageBody> list, Long l, Boolean bool, Long l2, Long l3, List<ConversationBadgeCountInfo> list2, Long l4, List<Long> list3, GetOpenConvsResponseBody getOpenConvsResponseBody, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.next_cursor = l;
        this.has_more = bool;
        this.next_interval = l2;
        this.next_conversation_version = l3;
        this.conversation_badge_count = Internal.immutableCopyOf("conversation_badge_count", list2);
        this.next_cmd_index = l4;
        this.hasmore_message_conv_list = Internal.immutableCopyOf("hasmore_message_conv_list", list3);
        this.open_convs_body = getOpenConvsResponseBody;
    }
}
