package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SendMessageResponseBody extends Message<SendMessageResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String client_message_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoV2#ADAPTER", tag = 10)
    public final ConversationInfoV2 conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String filtered_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_async_send;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> msg_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String new_ticket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;
    public static final ProtoAdapter<SendMessageResponseBody> ADAPTER = new ProtoAdapter_SendMessageResponseBody();
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final Boolean DEFAULT_IS_ASYNC_SEND = Boolean.FALSE;

    public static final class ProtoAdapter_SendMessageResponseBody extends ProtoAdapter<SendMessageResponseBody> {
        public final ProtoAdapter<Map<String, String>> msg_tags;

        public ProtoAdapter_SendMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SendMessageResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.msg_tags = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SendMessageResponseBody redact(SendMessageResponseBody sendMessageResponseBody) {
            Builder builderNewBuilder = sendMessageResponseBody.newBuilder();
            ConversationInfoV2 conversationInfoV2 = builderNewBuilder.conversation;
            if (conversationInfoV2 != null) {
                builderNewBuilder.conversation = ConversationInfoV2.ADAPTER.redact(conversationInfoV2);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SendMessageResponseBody sendMessageResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, sendMessageResponseBody.server_message_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, sendMessageResponseBody.extra_info) + ProtoAdapter.INT32.encodedSizeWithTag(3, sendMessageResponseBody.status) + protoAdapter2.encodedSizeWithTag(4, sendMessageResponseBody.client_message_id) + protoAdapter.encodedSizeWithTag(5, sendMessageResponseBody.check_code) + protoAdapter2.encodedSizeWithTag(6, sendMessageResponseBody.check_message) + protoAdapter2.encodedSizeWithTag(7, sendMessageResponseBody.filtered_content) + ProtoAdapter.BOOL.encodedSizeWithTag(8, sendMessageResponseBody.is_async_send) + protoAdapter2.encodedSizeWithTag(9, sendMessageResponseBody.new_ticket) + ConversationInfoV2.ADAPTER.encodedSizeWithTag(10, sendMessageResponseBody.conversation) + this.msg_tags.encodedSizeWithTag(11, sendMessageResponseBody.msg_tags) + sendMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SendMessageResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.filtered_content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.is_async_send(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.new_ticket(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.conversation(ConversationInfoV2.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.msg_tags.putAll(this.msg_tags.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SendMessageResponseBody sendMessageResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, sendMessageResponseBody.server_message_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, sendMessageResponseBody.extra_info);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, sendMessageResponseBody.status);
            protoAdapter2.encodeWithTag(protoWriter, 4, sendMessageResponseBody.client_message_id);
            protoAdapter.encodeWithTag(protoWriter, 5, sendMessageResponseBody.check_code);
            protoAdapter2.encodeWithTag(protoWriter, 6, sendMessageResponseBody.check_message);
            protoAdapter2.encodeWithTag(protoWriter, 7, sendMessageResponseBody.filtered_content);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, sendMessageResponseBody.is_async_send);
            protoAdapter2.encodeWithTag(protoWriter, 9, sendMessageResponseBody.new_ticket);
            ConversationInfoV2.ADAPTER.encodeWithTag(protoWriter, 10, sendMessageResponseBody.conversation);
            this.msg_tags.encodeWithTag(protoWriter, 11, sendMessageResponseBody.msg_tags);
            protoWriter.writeBytes(sendMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SendMessageResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String client_message_id;
        public ConversationInfoV2 conversation;
        public String extra_info;
        public String filtered_content;
        public Boolean is_async_send;
        public Map<String, String> msg_tags = Internal.newMutableMap();
        public String new_ticket;
        public Long server_message_id;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public SendMessageResponseBody build() {
            return new SendMessageResponseBody(this.server_message_id, this.extra_info, this.status, this.client_message_id, this.check_code, this.check_message, this.filtered_content, this.is_async_send, this.new_ticket, this.conversation, this.msg_tags, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder client_message_id(String str) {
            this.client_message_id = str;
            return this;
        }

        public Builder conversation(ConversationInfoV2 conversationInfoV2) {
            this.conversation = conversationInfoV2;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder filtered_content(String str) {
            this.filtered_content = str;
            return this;
        }

        public Builder is_async_send(Boolean bool) {
            this.is_async_send = bool;
            return this;
        }

        public Builder new_ticket(String str) {
            this.new_ticket = str;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder msg_tags(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.msg_tags = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.server_message_id = this.server_message_id;
        builder.extra_info = this.extra_info;
        builder.status = this.status;
        builder.client_message_id = this.client_message_id;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.filtered_content = this.filtered_content;
        builder.is_async_send = this.is_async_send;
        builder.new_ticket = this.new_ticket;
        builder.conversation = this.conversation;
        builder.msg_tags = Internal.copyOf("msg_tags", this.msg_tags);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode10 = unknownFields().hashCode() * 37;
            Long l = this.server_message_id;
            int iHashCode11 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode10 + iHashCode) * 37;
            String str = this.extra_info;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.client_message_id;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l2 = this.check_code;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str3 = this.check_message;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str4 = this.filtered_content;
            if (str4 != null) {
                iHashCode7 = str4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Boolean bool = this.is_async_send;
            if (bool != null) {
                iHashCode8 = bool.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            String str5 = this.new_ticket;
            if (str5 != null) {
                iHashCode9 = str5.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            ConversationInfoV2 conversationInfoV2 = this.conversation;
            if (conversationInfoV2 != null) {
                iHashCode11 = conversationInfoV2.hashCode();
            }
            int iHashCode12 = ((i10 + iHashCode11) * 37) + this.msg_tags.hashCode();
            this.hashCode = iHashCode12;
            return iHashCode12;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.extra_info != null) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.client_message_id != null) {
            sb.append(", client_message_id=");
            sb.append(this.client_message_id);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (this.filtered_content != null) {
            sb.append(", filtered_content=");
            sb.append(this.filtered_content);
        }
        if (this.is_async_send != null) {
            sb.append(", is_async_send=");
            sb.append(this.is_async_send);
        }
        if (this.new_ticket != null) {
            sb.append(", new_ticket=");
            sb.append(this.new_ticket);
        }
        if (this.conversation != null) {
            sb.append(", conversation=");
            sb.append(this.conversation);
        }
        if (!this.msg_tags.isEmpty()) {
            sb.append(", msg_tags=");
            sb.append(this.msg_tags);
        }
        sb.replace(0, 2, "SendMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendMessageResponseBody)) {
            return false;
        }
        SendMessageResponseBody sendMessageResponseBody = (SendMessageResponseBody) obj;
        if (unknownFields().equals(sendMessageResponseBody.unknownFields()) && Internal.equals(this.server_message_id, sendMessageResponseBody.server_message_id) && Internal.equals(this.extra_info, sendMessageResponseBody.extra_info) && Internal.equals(this.status, sendMessageResponseBody.status) && Internal.equals(this.client_message_id, sendMessageResponseBody.client_message_id) && Internal.equals(this.check_code, sendMessageResponseBody.check_code) && Internal.equals(this.check_message, sendMessageResponseBody.check_message) && Internal.equals(this.filtered_content, sendMessageResponseBody.filtered_content) && Internal.equals(this.is_async_send, sendMessageResponseBody.is_async_send) && Internal.equals(this.new_ticket, sendMessageResponseBody.new_ticket) && Internal.equals(this.conversation, sendMessageResponseBody.conversation) && this.msg_tags.equals(sendMessageResponseBody.msg_tags)) {
            return true;
        }
        return false;
    }

    public SendMessageResponseBody(Long l, String str, Integer num, String str2, Long l2, String str3, String str4, Boolean bool, String str5, ConversationInfoV2 conversationInfoV2, Map<String, String> map) {
        this(l, str, num, str2, l2, str3, str4, bool, str5, conversationInfoV2, map, ByteString.EMPTY);
    }

    public SendMessageResponseBody(Long l, String str, Integer num, String str2, Long l2, String str3, String str4, Boolean bool, String str5, ConversationInfoV2 conversationInfoV2, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.server_message_id = l;
        this.extra_info = str;
        this.status = num;
        this.client_message_id = str2;
        this.check_code = l2;
        this.check_message = str3;
        this.filtered_content = str4;
        this.is_async_send = bool;
        this.new_ticket = str5;
        this.conversation = conversationInfoV2;
        this.msg_tags = Internal.immutableCopyOf("msg_tags", map);
    }
}
