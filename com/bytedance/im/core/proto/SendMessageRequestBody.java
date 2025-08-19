package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.Exclude;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SendMessageRequestBody extends Message<SendMessageRequestBody, Builder> {
    public static final ByteString DEFAULT_AI_CHAT_CONTEXT;
    public static final Boolean DEFAULT_IGNORE_BADGE_COUNT;
    public static final Boolean DEFAULT_ORDERED_MESSAGE;
    public static final Long DEFAULT_PARENT_CONV_SHORT_ID;
    public static final MessagePriority DEFAULT_PRIORITY;
    public static final Long DEFAULT_ROOT_MESSAGE_ID;
    public static final Long DEFAULT_SERVER_MESSAGE_ID;
    public static final Long DEFAULT_SUB_CONVERSATION_SHORT_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 32)
    public final ByteString ai_chat_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, String> client_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String client_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    @Exclude
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean ignore_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 9)
    public final List<Long> mentioned_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 31)
    public final Boolean ordered_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final Long parent_conv_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.MessagePriority#ADAPTER", tag = 16)
    public final MessagePriority priority;

    @WireField(adapter = "com.bytedance.im.core.proto.PropertyItemList#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final Map<String, PropertyItemList> properties;

    @WireField(adapter = "com.bytedance.im.core.proto.ReferencedMessageInfo#ADAPTER", tag = 11)
    public final ReferencedMessageInfo ref_msg_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 19)
    public final String root_client_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long root_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long sub_conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ticket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String unuse_field1;
    public static final ProtoAdapter<SendMessageRequestBody> ADAPTER = new ProtoAdapter_SendMessageRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_MESSAGE_TYPE = 0;

    public static final class ProtoAdapter_SendMessageRequestBody extends ProtoAdapter<SendMessageRequestBody> {
        public final ProtoAdapter<Map<String, String>> client_ext;
        public final ProtoAdapter<Map<String, String>> ext;
        public final ProtoAdapter<Map<String, PropertyItemList>> properties;

        public ProtoAdapter_SendMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SendMessageRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.client_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.properties = ProtoAdapter.newMapAdapter(protoAdapter, PropertyItemList.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SendMessageRequestBody redact(SendMessageRequestBody sendMessageRequestBody) {
            Builder builderNewBuilder = sendMessageRequestBody.newBuilder();
            ReferencedMessageInfo referencedMessageInfo = builderNewBuilder.ref_msg_info;
            if (referencedMessageInfo != null) {
                builderNewBuilder.ref_msg_info = ReferencedMessageInfo.ADAPTER.redact(referencedMessageInfo);
            }
            Internal.redactElements(builderNewBuilder.properties, PropertyItemList.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SendMessageRequestBody sendMessageRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, sendMessageRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, sendMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, sendMessageRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, sendMessageRequestBody.content) + this.ext.encodedSizeWithTag(5, sendMessageRequestBody.ext) + protoAdapter2.encodedSizeWithTag(6, sendMessageRequestBody.message_type) + protoAdapter.encodedSizeWithTag(7, sendMessageRequestBody.ticket) + protoAdapter.encodedSizeWithTag(8, sendMessageRequestBody.client_message_id) + protoAdapter3.asRepeated().encodedSizeWithTag(9, sendMessageRequestBody.mentioned_users);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(10, sendMessageRequestBody.ignore_badge_count) + ReferencedMessageInfo.ADAPTER.encodedSizeWithTag(11, sendMessageRequestBody.ref_msg_info) + this.client_ext.encodedSizeWithTag(12, sendMessageRequestBody.client_ext) + protoAdapter.encodedSizeWithTag(13, sendMessageRequestBody.unuse_field1) + protoAdapter3.encodedSizeWithTag(14, sendMessageRequestBody.sub_conversation_short_id) + protoAdapter3.encodedSizeWithTag(15, sendMessageRequestBody.server_message_id) + MessagePriority.ADAPTER.encodedSizeWithTag(16, sendMessageRequestBody.priority) + protoAdapter3.encodedSizeWithTag(17, sendMessageRequestBody.parent_conv_short_id) + protoAdapter3.encodedSizeWithTag(18, sendMessageRequestBody.root_message_id) + protoAdapter.encodedSizeWithTag(19, sendMessageRequestBody.root_client_message_id) + this.properties.encodedSizeWithTag(30, sendMessageRequestBody.properties) + protoAdapter4.encodedSizeWithTag(31, sendMessageRequestBody.ordered_message) + ProtoAdapter.BYTES.encodedSizeWithTag(32, sendMessageRequestBody.ai_chat_context) + sendMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SendMessageRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 6:
                            builder.message_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.ticket(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.mentioned_users.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.ignore_badge_count(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 11:
                            builder.ref_msg_info(ReferencedMessageInfo.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.client_ext.putAll(this.client_ext.decode(protoReader));
                            break;
                        case 13:
                            builder.unuse_field1(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.sub_conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 15:
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 16:
                            try {
                                builder.priority(MessagePriority.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.sen33", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.parent_conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 18:
                            builder.root_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 19:
                            builder.root_client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            switch (iNextTag) {
                                case 30:
                                    builder.properties.putAll(this.properties.decode(protoReader));
                                    break;
                                case 31:
                                    builder.ordered_message(ProtoAdapter.BOOL.decode(protoReader));
                                    break;
                                case 32:
                                    builder.ai_chat_context(ProtoAdapter.BYTES.decode(protoReader));
                                    break;
                                default:
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    break;
                            }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SendMessageRequestBody sendMessageRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, sendMessageRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, sendMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 3, sendMessageRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, sendMessageRequestBody.content);
            this.ext.encodeWithTag(protoWriter, 5, sendMessageRequestBody.ext);
            protoAdapter2.encodeWithTag(protoWriter, 6, sendMessageRequestBody.message_type);
            protoAdapter.encodeWithTag(protoWriter, 7, sendMessageRequestBody.ticket);
            protoAdapter.encodeWithTag(protoWriter, 8, sendMessageRequestBody.client_message_id);
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 9, sendMessageRequestBody.mentioned_users);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            protoAdapter4.encodeWithTag(protoWriter, 10, sendMessageRequestBody.ignore_badge_count);
            ReferencedMessageInfo.ADAPTER.encodeWithTag(protoWriter, 11, sendMessageRequestBody.ref_msg_info);
            this.client_ext.encodeWithTag(protoWriter, 12, sendMessageRequestBody.client_ext);
            protoAdapter.encodeWithTag(protoWriter, 13, sendMessageRequestBody.unuse_field1);
            protoAdapter3.encodeWithTag(protoWriter, 14, sendMessageRequestBody.sub_conversation_short_id);
            protoAdapter3.encodeWithTag(protoWriter, 15, sendMessageRequestBody.server_message_id);
            MessagePriority.ADAPTER.encodeWithTag(protoWriter, 16, sendMessageRequestBody.priority);
            protoAdapter3.encodeWithTag(protoWriter, 17, sendMessageRequestBody.parent_conv_short_id);
            protoAdapter3.encodeWithTag(protoWriter, 18, sendMessageRequestBody.root_message_id);
            protoAdapter.encodeWithTag(protoWriter, 19, sendMessageRequestBody.root_client_message_id);
            this.properties.encodeWithTag(protoWriter, 30, sendMessageRequestBody.properties);
            protoAdapter4.encodeWithTag(protoWriter, 31, sendMessageRequestBody.ordered_message);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 32, sendMessageRequestBody.ai_chat_context);
            protoWriter.writeBytes(sendMessageRequestBody.unknownFields());
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_IGNORE_BADGE_COUNT = bool;
        DEFAULT_SUB_CONVERSATION_SHORT_ID = 0L;
        DEFAULT_SERVER_MESSAGE_ID = 0L;
        DEFAULT_PRIORITY = MessagePriority.LOW;
        DEFAULT_PARENT_CONV_SHORT_ID = 0L;
        DEFAULT_ROOT_MESSAGE_ID = 0L;
        DEFAULT_ORDERED_MESSAGE = bool;
        DEFAULT_AI_CHAT_CONTEXT = ByteString.EMPTY;
    }

    public static final class Builder extends Message.Builder<SendMessageRequestBody, Builder> {
        public ByteString ai_chat_context;
        public String client_message_id;
        public String content;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Boolean ignore_badge_count;
        public Integer message_type;
        public Boolean ordered_message;
        public Long parent_conv_short_id;
        public MessagePriority priority;
        public ReferencedMessageInfo ref_msg_info;
        public String root_client_message_id;
        public Long root_message_id;
        public Long server_message_id;
        public Long sub_conversation_short_id;
        public String ticket;
        public String unuse_field1;
        public Map<String, String> ext = Internal.newMutableMap();
        public List<Long> mentioned_users = Internal.newMutableList();
        public Map<String, String> client_ext = Internal.newMutableMap();
        public Map<String, PropertyItemList> properties = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public SendMessageRequestBody build() {
            return new SendMessageRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.content, this.ext, this.message_type, this.ticket, this.client_message_id, this.mentioned_users, this.ignore_badge_count, this.ref_msg_info, this.client_ext, this.unuse_field1, this.sub_conversation_short_id, this.server_message_id, this.priority, this.parent_conv_short_id, this.root_message_id, this.root_client_message_id, this.properties, this.ordered_message, this.ai_chat_context, buildUnknownFields());
        }

        public Builder ai_chat_context(ByteString byteString) {
            this.ai_chat_context = byteString;
            return this;
        }

        public Builder client_message_id(String str) {
            this.client_message_id = str;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder ignore_badge_count(Boolean bool) {
            this.ignore_badge_count = bool;
            return this;
        }

        public Builder message_type(Integer num) {
            this.message_type = num;
            return this;
        }

        public Builder ordered_message(Boolean bool) {
            this.ordered_message = bool;
            return this;
        }

        public Builder parent_conv_short_id(Long l) {
            this.parent_conv_short_id = l;
            return this;
        }

        public Builder priority(MessagePriority messagePriority) {
            this.priority = messagePriority;
            return this;
        }

        public Builder ref_msg_info(ReferencedMessageInfo referencedMessageInfo) {
            this.ref_msg_info = referencedMessageInfo;
            return this;
        }

        public Builder root_client_message_id(String str) {
            this.root_client_message_id = str;
            return this;
        }

        public Builder root_message_id(Long l) {
            this.root_message_id = l;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder sub_conversation_short_id(Long l) {
            this.sub_conversation_short_id = l;
            return this;
        }

        public Builder ticket(String str) {
            this.ticket = str;
            return this;
        }

        public Builder unuse_field1(String str) {
            this.unuse_field1 = str;
            return this;
        }

        public Builder client_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.client_ext = map;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder mentioned_users(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.mentioned_users = list;
            return this;
        }

        public Builder properties(Map<String, PropertyItemList> map) {
            Internal.checkElementsNotNull(map);
            this.properties = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.content = this.content;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.message_type = this.message_type;
        builder.ticket = this.ticket;
        builder.client_message_id = this.client_message_id;
        builder.mentioned_users = Internal.copyOf("mentioned_users", this.mentioned_users);
        builder.ignore_badge_count = this.ignore_badge_count;
        builder.ref_msg_info = this.ref_msg_info;
        builder.client_ext = Internal.copyOf("client_ext", this.client_ext);
        builder.unuse_field1 = this.unuse_field1;
        builder.sub_conversation_short_id = this.sub_conversation_short_id;
        builder.server_message_id = this.server_message_id;
        builder.priority = this.priority;
        builder.parent_conv_short_id = this.parent_conv_short_id;
        builder.root_message_id = this.root_message_id;
        builder.root_client_message_id = this.root_client_message_id;
        builder.properties = Internal.copyOf("properties", this.properties);
        builder.ordered_message = this.ordered_message;
        builder.ai_chat_context = this.ai_chat_context;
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
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode18 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode19 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode18 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.content;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode20 = (((i4 + iHashCode4) * 37) + this.ext.hashCode()) * 37;
            Integer num2 = this.message_type;
            if (num2 != null) {
                iHashCode5 = num2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (iHashCode20 + iHashCode5) * 37;
            String str3 = this.ticket;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            String str4 = this.client_message_id;
            if (str4 != null) {
                iHashCode7 = str4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int iHashCode21 = (((i6 + iHashCode7) * 37) + this.mentioned_users.hashCode()) * 37;
            Boolean bool = this.ignore_badge_count;
            if (bool != null) {
                iHashCode8 = bool.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i7 = (iHashCode21 + iHashCode8) * 37;
            ReferencedMessageInfo referencedMessageInfo = this.ref_msg_info;
            if (referencedMessageInfo != null) {
                iHashCode9 = referencedMessageInfo.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int iHashCode22 = (((i7 + iHashCode9) * 37) + this.client_ext.hashCode()) * 37;
            String str5 = this.unuse_field1;
            if (str5 != null) {
                iHashCode10 = str5.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i8 = (iHashCode22 + iHashCode10) * 37;
            Long l2 = this.sub_conversation_short_id;
            if (l2 != null) {
                iHashCode11 = l2.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i9 = (i8 + iHashCode11) * 37;
            Long l3 = this.server_message_id;
            if (l3 != null) {
                iHashCode12 = l3.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i10 = (i9 + iHashCode12) * 37;
            MessagePriority messagePriority = this.priority;
            if (messagePriority != null) {
                iHashCode13 = messagePriority.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i11 = (i10 + iHashCode13) * 37;
            Long l4 = this.parent_conv_short_id;
            if (l4 != null) {
                iHashCode14 = l4.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i12 = (i11 + iHashCode14) * 37;
            Long l5 = this.root_message_id;
            if (l5 != null) {
                iHashCode15 = l5.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i13 = (i12 + iHashCode15) * 37;
            String str6 = this.root_client_message_id;
            if (str6 != null) {
                iHashCode16 = str6.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int iHashCode23 = (((i13 + iHashCode16) * 37) + this.properties.hashCode()) * 37;
            Boolean bool2 = this.ordered_message;
            if (bool2 != null) {
                iHashCode17 = bool2.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int i14 = (iHashCode23 + iHashCode17) * 37;
            ByteString byteString = this.ai_chat_context;
            if (byteString != null) {
                iHashCode19 = byteString.hashCode();
            }
            int i15 = i14 + iHashCode19;
            this.hashCode = i15;
            return i15;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.message_type != null) {
            sb.append(", message_type=");
            sb.append(this.message_type);
        }
        if (this.ticket != null) {
            sb.append(", ticket=");
            sb.append(this.ticket);
        }
        if (this.client_message_id != null) {
            sb.append(", client_message_id=");
            sb.append(this.client_message_id);
        }
        if (!this.mentioned_users.isEmpty()) {
            sb.append(", mentioned_users=");
            sb.append(this.mentioned_users);
        }
        if (this.ignore_badge_count != null) {
            sb.append(", ignore_badge_count=");
            sb.append(this.ignore_badge_count);
        }
        if (this.ref_msg_info != null) {
            sb.append(", ref_msg_info=");
            sb.append(this.ref_msg_info);
        }
        if (!this.client_ext.isEmpty()) {
            sb.append(", client_ext=");
            sb.append(this.client_ext);
        }
        if (this.unuse_field1 != null) {
            sb.append(", unuse_field1=");
            sb.append(this.unuse_field1);
        }
        if (this.sub_conversation_short_id != null) {
            sb.append(", sub_conversation_short_id=");
            sb.append(this.sub_conversation_short_id);
        }
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.priority != null) {
            sb.append(", priority=");
            sb.append(this.priority);
        }
        if (this.parent_conv_short_id != null) {
            sb.append(", parent_conv_short_id=");
            sb.append(this.parent_conv_short_id);
        }
        if (this.root_message_id != null) {
            sb.append(", root_message_id=");
            sb.append(this.root_message_id);
        }
        if (this.root_client_message_id != null) {
            sb.append(", root_client_message_id=");
            sb.append(this.root_client_message_id);
        }
        if (!this.properties.isEmpty()) {
            sb.append(", properties=");
            sb.append(this.properties);
        }
        if (this.ordered_message != null) {
            sb.append(", ordered_message=");
            sb.append(this.ordered_message);
        }
        if (this.ai_chat_context != null) {
            sb.append(", ai_chat_context=");
            sb.append(this.ai_chat_context);
        }
        sb.replace(0, 2, "SendMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendMessageRequestBody)) {
            return false;
        }
        SendMessageRequestBody sendMessageRequestBody = (SendMessageRequestBody) obj;
        if (unknownFields().equals(sendMessageRequestBody.unknownFields()) && Internal.equals(this.conversation_id, sendMessageRequestBody.conversation_id) && Internal.equals(this.conversation_type, sendMessageRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, sendMessageRequestBody.conversation_short_id) && Internal.equals(this.content, sendMessageRequestBody.content) && this.ext.equals(sendMessageRequestBody.ext) && Internal.equals(this.message_type, sendMessageRequestBody.message_type) && Internal.equals(this.ticket, sendMessageRequestBody.ticket) && Internal.equals(this.client_message_id, sendMessageRequestBody.client_message_id) && this.mentioned_users.equals(sendMessageRequestBody.mentioned_users) && Internal.equals(this.ignore_badge_count, sendMessageRequestBody.ignore_badge_count) && Internal.equals(this.ref_msg_info, sendMessageRequestBody.ref_msg_info) && this.client_ext.equals(sendMessageRequestBody.client_ext) && Internal.equals(this.unuse_field1, sendMessageRequestBody.unuse_field1) && Internal.equals(this.sub_conversation_short_id, sendMessageRequestBody.sub_conversation_short_id) && Internal.equals(this.server_message_id, sendMessageRequestBody.server_message_id) && Internal.equals(this.priority, sendMessageRequestBody.priority) && Internal.equals(this.parent_conv_short_id, sendMessageRequestBody.parent_conv_short_id) && Internal.equals(this.root_message_id, sendMessageRequestBody.root_message_id) && Internal.equals(this.root_client_message_id, sendMessageRequestBody.root_client_message_id) && this.properties.equals(sendMessageRequestBody.properties) && Internal.equals(this.ordered_message, sendMessageRequestBody.ordered_message) && Internal.equals(this.ai_chat_context, sendMessageRequestBody.ai_chat_context)) {
            return true;
        }
        return false;
    }

    public SendMessageRequestBody(String str, Integer num, Long l, String str2, Map<String, String> map, Integer num2, String str3, String str4, List<Long> list, Boolean bool, ReferencedMessageInfo referencedMessageInfo, Map<String, String> map2, String str5, Long l2, Long l3, MessagePriority messagePriority, Long l4, Long l5, String str6, Map<String, PropertyItemList> map3, Boolean bool2, ByteString byteString) {
        this(str, num, l, str2, map, num2, str3, str4, list, bool, referencedMessageInfo, map2, str5, l2, l3, messagePriority, l4, l5, str6, map3, bool2, byteString, ByteString.EMPTY);
    }

    public SendMessageRequestBody(String str, Integer num, Long l, String str2, Map<String, String> map, Integer num2, String str3, String str4, List<Long> list, Boolean bool, ReferencedMessageInfo referencedMessageInfo, Map<String, String> map2, String str5, Long l2, Long l3, MessagePriority messagePriority, Long l4, Long l5, String str6, Map<String, PropertyItemList> map3, Boolean bool2, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.content = str2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.message_type = num2;
        this.ticket = str3;
        this.client_message_id = str4;
        this.mentioned_users = Internal.immutableCopyOf("mentioned_users", list);
        this.ignore_badge_count = bool;
        this.ref_msg_info = referencedMessageInfo;
        this.client_ext = Internal.immutableCopyOf("client_ext", map2);
        this.unuse_field1 = str5;
        this.sub_conversation_short_id = l2;
        this.server_message_id = l3;
        this.priority = messagePriority;
        this.parent_conv_short_id = l4;
        this.root_message_id = l5;
        this.root_client_message_id = str6;
        this.properties = Internal.immutableCopyOf("properties", map3);
        this.ordered_message = bool2;
        this.ai_chat_context = byteString;
    }
}
