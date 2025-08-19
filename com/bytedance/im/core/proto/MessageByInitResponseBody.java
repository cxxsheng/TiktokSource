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
public final class MessageByInitResponseBody extends Message<MessageByInitResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long cmd_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long cmd_message_chain_v2_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long cmd_message_conv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long next_init_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long readconv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long user_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long version;
    public static final ProtoAdapter<MessageByInitResponseBody> ADAPTER = new ProtoAdapter_MessageByInitResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_INIT_VERSION = 0L;
    public static final Long DEFAULT_VERSION = 0L;
    public static final Long DEFAULT_USER_CURSOR = 0L;
    public static final Long DEFAULT_CMD_INDEX = 0L;
    public static final Long DEFAULT_READCONV_VERSION = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_CONV_VERSION = 0L;

    public static final class ProtoAdapter_MessageByInitResponseBody extends ProtoAdapter<MessageByInitResponseBody> {
        public ProtoAdapter_MessageByInitResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MessageByInitResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessageByInitResponseBody redact(MessageByInitResponseBody messageByInitResponseBody) {
            Builder builderNewBuilder = messageByInitResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, ConversationMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessageByInitResponseBody messageByInitResponseBody) {
            int iEncodedSizeWithTag = ConversationMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, messageByInitResponseBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(2, messageByInitResponseBody.has_more);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, messageByInitResponseBody.next_init_version) + protoAdapter.encodedSizeWithTag(4, messageByInitResponseBody.version) + protoAdapter.encodedSizeWithTag(5, messageByInitResponseBody.user_cursor) + protoAdapter.encodedSizeWithTag(6, messageByInitResponseBody.cmd_index) + protoAdapter.encodedSizeWithTag(7, messageByInitResponseBody.readconv_version) + protoAdapter.encodedSizeWithTag(8, messageByInitResponseBody.cmd_message_chain_v2_index) + protoAdapter.encodedSizeWithTag(9, messageByInitResponseBody.cmd_message_conv_version) + messageByInitResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessageByInitResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.messages.add(ConversationMessage.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.next_init_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.user_cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.cmd_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.readconv_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.cmd_message_conv_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MessageByInitResponseBody messageByInitResponseBody) {
            ConversationMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, messageByInitResponseBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, messageByInitResponseBody.has_more);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, messageByInitResponseBody.next_init_version);
            protoAdapter.encodeWithTag(protoWriter, 4, messageByInitResponseBody.version);
            protoAdapter.encodeWithTag(protoWriter, 5, messageByInitResponseBody.user_cursor);
            protoAdapter.encodeWithTag(protoWriter, 6, messageByInitResponseBody.cmd_index);
            protoAdapter.encodeWithTag(protoWriter, 7, messageByInitResponseBody.readconv_version);
            protoAdapter.encodeWithTag(protoWriter, 8, messageByInitResponseBody.cmd_message_chain_v2_index);
            protoAdapter.encodeWithTag(protoWriter, 9, messageByInitResponseBody.cmd_message_conv_version);
            protoWriter.writeBytes(messageByInitResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessageByInitResponseBody, Builder> {
        public Long cmd_index;
        public Long cmd_message_chain_v2_index;
        public Long cmd_message_conv_version;
        public Boolean has_more;
        public List<ConversationMessage> messages = Internal.newMutableList();
        public Long next_init_version;
        public Long readconv_version;
        public Long user_cursor;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public MessageByInitResponseBody build() {
            Boolean bool = this.has_more;
            if (bool != null && this.next_init_version != null) {
                return new MessageByInitResponseBody(this.messages, this.has_more, this.next_init_version, this.version, this.user_cursor, this.cmd_index, this.readconv_version, this.cmd_message_chain_v2_index, this.cmd_message_conv_version, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more", this.next_init_version, "next_init_version");
        }

        public Builder cmd_index(Long l) {
            this.cmd_index = l;
            return this;
        }

        public Builder cmd_message_chain_v2_index(Long l) {
            this.cmd_message_chain_v2_index = l;
            return this;
        }

        public Builder cmd_message_conv_version(Long l) {
            this.cmd_message_conv_version = l;
            return this;
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_init_version(Long l) {
            this.next_init_version = l;
            return this;
        }

        public Builder readconv_version(Long l) {
            this.readconv_version = l;
            return this;
        }

        public Builder user_cursor(Long l) {
            this.user_cursor = l;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder messages(List<ConversationMessage> list) {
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
        builder.next_init_version = this.next_init_version;
        builder.version = this.version;
        builder.user_cursor = this.user_cursor;
        builder.cmd_index = this.cmd_index;
        builder.readconv_version = this.readconv_version;
        builder.cmd_message_chain_v2_index = this.cmd_message_chain_v2_index;
        builder.cmd_message_conv_version = this.cmd_message_conv_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = ((((((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.next_init_version.hashCode()) * 37;
            Long l = this.version;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Long l2 = this.user_cursor;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l3 = this.cmd_index;
            if (l3 != null) {
                iHashCode3 = l3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l4 = this.readconv_version;
            if (l4 != null) {
                iHashCode4 = l4.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l5 = this.cmd_message_chain_v2_index;
            if (l5 != null) {
                iHashCode5 = l5.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l6 = this.cmd_message_conv_version;
            if (l6 != null) {
                iHashCode7 = l6.hashCode();
            }
            int i7 = i6 + iHashCode7;
            this.hashCode = i7;
            return i7;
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
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", next_init_version=");
        sb.append(this.next_init_version);
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.user_cursor != null) {
            sb.append(", user_cursor=");
            sb.append(this.user_cursor);
        }
        if (this.cmd_index != null) {
            sb.append(", cmd_index=");
            sb.append(this.cmd_index);
        }
        if (this.readconv_version != null) {
            sb.append(", readconv_version=");
            sb.append(this.readconv_version);
        }
        if (this.cmd_message_chain_v2_index != null) {
            sb.append(", cmd_message_chain_v2_index=");
            sb.append(this.cmd_message_chain_v2_index);
        }
        if (this.cmd_message_conv_version != null) {
            sb.append(", cmd_message_conv_version=");
            sb.append(this.cmd_message_conv_version);
        }
        sb.replace(0, 2, "MessageByInitResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageByInitResponseBody)) {
            return false;
        }
        MessageByInitResponseBody messageByInitResponseBody = (MessageByInitResponseBody) obj;
        if (unknownFields().equals(messageByInitResponseBody.unknownFields()) && this.messages.equals(messageByInitResponseBody.messages) && this.has_more.equals(messageByInitResponseBody.has_more) && this.next_init_version.equals(messageByInitResponseBody.next_init_version) && Internal.equals(this.version, messageByInitResponseBody.version) && Internal.equals(this.user_cursor, messageByInitResponseBody.user_cursor) && Internal.equals(this.cmd_index, messageByInitResponseBody.cmd_index) && Internal.equals(this.readconv_version, messageByInitResponseBody.readconv_version) && Internal.equals(this.cmd_message_chain_v2_index, messageByInitResponseBody.cmd_message_chain_v2_index) && Internal.equals(this.cmd_message_conv_version, messageByInitResponseBody.cmd_message_conv_version)) {
            return true;
        }
        return false;
    }

    public MessageByInitResponseBody(List<ConversationMessage> list, Boolean bool, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7) {
        this(list, bool, l, l2, l3, l4, l5, l6, l7, ByteString.EMPTY);
    }

    public MessageByInitResponseBody(List<ConversationMessage> list, Boolean bool, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.next_init_version = l;
        this.version = l2;
        this.user_cursor = l3;
        this.cmd_index = l4;
        this.readconv_version = l5;
        this.cmd_message_chain_v2_index = l6;
        this.cmd_message_conv_version = l7;
    }
}
