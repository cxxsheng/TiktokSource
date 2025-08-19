package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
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
public final class ConversationRecentMessage extends Message<ConversationRecentMessage, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer badge_count;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = 20)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<MessageBody> ext_messages;

    @WireField(adapter = "com.bytedance.im.core.proto.HintInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<HintInfo> hint_infos;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<MuteBadgeCountInfo> mute_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long parent_conv_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationReadInfo#ADAPTER", tag = 21)
    public final ConversationReadInfo recent_read_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String root_client_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long root_message_id;

    @WireField(adapter = "com.bytedance.im.core.proto.StrangerInfo#ADAPTER", tag = 8)
    public final StrangerInfo stranger_info;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadBadgeCountInfo#ADAPTER", tag = 13)
    public final ThreadBadgeCountInfo thread_badge_count_info;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadProperty#ADAPTER", tag = 16)
    public final ThreadProperty thread_property;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long version;
    public static final ProtoAdapter<ConversationRecentMessage> ADAPTER = new ProtoAdapter_ConversationRecentMessage();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_VERSION = 0L;
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_PARENT_CONV_SHORT_ID = 0L;
    public static final Long DEFAULT_ROOT_MESSAGE_ID = 0L;

    public static final class ProtoAdapter_ConversationRecentMessage extends ProtoAdapter<ConversationRecentMessage> {
        public ProtoAdapter_ConversationRecentMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationRecentMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationRecentMessage redact(ConversationRecentMessage conversationRecentMessage) {
            Builder builderNewBuilder = conversationRecentMessage.newBuilder();
            List<MessageBody> list = builderNewBuilder.messages;
            ProtoAdapter<MessageBody> protoAdapter = MessageBody.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(builderNewBuilder.ext_messages, protoAdapter);
            StrangerInfo strangerInfo = builderNewBuilder.stranger_info;
            if (strangerInfo != null) {
                builderNewBuilder.stranger_info = StrangerInfo.ADAPTER.redact(strangerInfo);
            }
            Internal.redactElements(builderNewBuilder.mute_badge_count_infos, MuteBadgeCountInfo.ADAPTER);
            Internal.redactElements(builderNewBuilder.hint_infos, HintInfo.ADAPTER);
            ThreadBadgeCountInfo threadBadgeCountInfo = builderNewBuilder.thread_badge_count_info;
            if (threadBadgeCountInfo != null) {
                builderNewBuilder.thread_badge_count_info = ThreadBadgeCountInfo.ADAPTER.redact(threadBadgeCountInfo);
            }
            ThreadProperty threadProperty = builderNewBuilder.thread_property;
            if (threadProperty != null) {
                builderNewBuilder.thread_property = ThreadProperty.ADAPTER.redact(threadProperty);
            }
            ConvUnreadUnion convUnreadUnion = builderNewBuilder.conv_unread_union;
            if (convUnreadUnion != null) {
                builderNewBuilder.conv_unread_union = ConvUnreadUnion.ADAPTER.redact(convUnreadUnion);
            }
            ConversationReadInfo conversationReadInfo = builderNewBuilder.recent_read_info;
            if (conversationReadInfo != null) {
                builderNewBuilder.recent_read_info = ConversationReadInfo.ADAPTER.redact(conversationReadInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationRecentMessage conversationRecentMessage) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationRecentMessage.conversation_short_id);
            ProtoAdapter<MessageBody> protoAdapter2 = MessageBody.ADAPTER;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.asRepeated().encodedSizeWithTag(2, conversationRecentMessage.messages) + protoAdapter.encodedSizeWithTag(3, conversationRecentMessage.version);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, conversationRecentMessage.badge_count);
            ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(5, conversationRecentMessage.conversation_id) + protoAdapter2.asRepeated().encodedSizeWithTag(6, conversationRecentMessage.ext_messages) + StrangerInfo.ADAPTER.encodedSizeWithTag(8, conversationRecentMessage.stranger_info) + MuteBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(9, conversationRecentMessage.mute_badge_count_infos) + HintInfo.ADAPTER.asRepeated().encodedSizeWithTag(10, conversationRecentMessage.hint_infos) + protoAdapter3.encodedSizeWithTag(11, conversationRecentMessage.conversation_type) + protoAdapter.encodedSizeWithTag(12, conversationRecentMessage.parent_conv_short_id) + ThreadBadgeCountInfo.ADAPTER.encodedSizeWithTag(13, conversationRecentMessage.thread_badge_count_info) + protoAdapter.encodedSizeWithTag(14, conversationRecentMessage.root_message_id) + protoAdapter4.encodedSizeWithTag(15, conversationRecentMessage.root_client_message_id) + ThreadProperty.ADAPTER.encodedSizeWithTag(16, conversationRecentMessage.thread_property) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(20, conversationRecentMessage.conv_unread_union) + ConversationReadInfo.ADAPTER.encodedSizeWithTag(21, conversationRecentMessage.recent_read_info) + conversationRecentMessage.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationRecentMessage decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.ext_messages.add(MessageBody.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        case 18:
                        case 19:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 8:
                            builder.stranger_info(StrangerInfo.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.mute_badge_count_infos.add(MuteBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.hint_infos.add(HintInfo.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 12:
                            builder.parent_conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 13:
                            builder.thread_badge_count_info(ThreadBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 14:
                            builder.root_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 15:
                            builder.root_client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 16:
                            builder.thread_property(ThreadProperty.ADAPTER.decode(protoReader));
                            break;
                        case 20:
                            builder.conv_unread_union(ConvUnreadUnion.ADAPTER.decode(protoReader));
                            break;
                        case 21:
                            builder.recent_read_info(ConversationReadInfo.ADAPTER.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationRecentMessage conversationRecentMessage) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationRecentMessage.conversation_short_id);
            ProtoAdapter<MessageBody> protoAdapter2 = MessageBody.ADAPTER;
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 2, conversationRecentMessage.messages);
            protoAdapter.encodeWithTag(protoWriter, 3, conversationRecentMessage.version);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 4, conversationRecentMessage.badge_count);
            ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
            protoAdapter4.encodeWithTag(protoWriter, 5, conversationRecentMessage.conversation_id);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 6, conversationRecentMessage.ext_messages);
            StrangerInfo.ADAPTER.encodeWithTag(protoWriter, 8, conversationRecentMessage.stranger_info);
            MuteBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, conversationRecentMessage.mute_badge_count_infos);
            HintInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, conversationRecentMessage.hint_infos);
            protoAdapter3.encodeWithTag(protoWriter, 11, conversationRecentMessage.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 12, conversationRecentMessage.parent_conv_short_id);
            ThreadBadgeCountInfo.ADAPTER.encodeWithTag(protoWriter, 13, conversationRecentMessage.thread_badge_count_info);
            protoAdapter.encodeWithTag(protoWriter, 14, conversationRecentMessage.root_message_id);
            protoAdapter4.encodeWithTag(protoWriter, 15, conversationRecentMessage.root_client_message_id);
            ThreadProperty.ADAPTER.encodeWithTag(protoWriter, 16, conversationRecentMessage.thread_property);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 20, conversationRecentMessage.conv_unread_union);
            ConversationReadInfo.ADAPTER.encodeWithTag(protoWriter, 21, conversationRecentMessage.recent_read_info);
            protoWriter.writeBytes(conversationRecentMessage.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.version = this.version;
        builder.badge_count = this.badge_count;
        builder.conversation_id = this.conversation_id;
        builder.ext_messages = Internal.copyOf("ext_messages", this.ext_messages);
        builder.stranger_info = this.stranger_info;
        builder.mute_badge_count_infos = Internal.copyOf("mute_badge_count_infos", this.mute_badge_count_infos);
        builder.hint_infos = Internal.copyOf("hint_infos", this.hint_infos);
        builder.conversation_type = this.conversation_type;
        builder.parent_conv_short_id = this.parent_conv_short_id;
        builder.thread_badge_count_info = this.thread_badge_count_info;
        builder.root_message_id = this.root_message_id;
        builder.root_client_message_id = this.root_client_message_id;
        builder.thread_property = this.thread_property;
        builder.conv_unread_union = this.conv_unread_union;
        builder.recent_read_info = this.recent_read_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationRecentMessage, Builder> {
        public Integer badge_count;
        public ConvUnreadUnion conv_unread_union;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long parent_conv_short_id;
        public ConversationReadInfo recent_read_info;
        public String root_client_message_id;
        public Long root_message_id;
        public StrangerInfo stranger_info;
        public ThreadBadgeCountInfo thread_badge_count_info;
        public ThreadProperty thread_property;
        public Long version;
        public List<MessageBody> messages = Internal.newMutableList();
        public List<MessageBody> ext_messages = Internal.newMutableList();
        public List<MuteBadgeCountInfo> mute_badge_count_infos = Internal.newMutableList();
        public List<HintInfo> hint_infos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationRecentMessage build() {
            Long l = this.conversation_short_id;
            if (l != null && this.version != null && this.conversation_id != null) {
                return new ConversationRecentMessage(this.conversation_short_id, this.messages, this.version, this.badge_count, this.conversation_id, this.ext_messages, this.stranger_info, this.mute_badge_count_infos, this.hint_infos, this.conversation_type, this.parent_conv_short_id, this.thread_badge_count_info, this.root_message_id, this.root_client_message_id, this.thread_property, this.conv_unread_union, this.recent_read_info, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.version, "version", this.conversation_id, "conversation_id");
        }

        public Builder badge_count(Integer num) {
            this.badge_count = num;
            return this;
        }

        public Builder conv_unread_union(ConvUnreadUnion convUnreadUnion) {
            this.conv_unread_union = convUnreadUnion;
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

        public Builder parent_conv_short_id(Long l) {
            this.parent_conv_short_id = l;
            return this;
        }

        public Builder recent_read_info(ConversationReadInfo conversationReadInfo) {
            this.recent_read_info = conversationReadInfo;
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

        public Builder stranger_info(StrangerInfo strangerInfo) {
            this.stranger_info = strangerInfo;
            return this;
        }

        public Builder thread_badge_count_info(ThreadBadgeCountInfo threadBadgeCountInfo) {
            this.thread_badge_count_info = threadBadgeCountInfo;
            return this;
        }

        public Builder thread_property(ThreadProperty threadProperty) {
            this.thread_property = threadProperty;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder ext_messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.ext_messages = list;
            return this;
        }

        public Builder hint_infos(List<HintInfo> list) {
            Internal.checkElementsNotNull(list);
            this.hint_infos = list;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }

        public Builder mute_badge_count_infos(List<MuteBadgeCountInfo> list) {
            Internal.checkElementsNotNull(list);
            this.mute_badge_count_infos = list;
            return this;
        }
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
            int iHashCode10 = ((((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.messages.hashCode()) * 37) + this.version.hashCode()) * 37;
            Integer num = this.badge_count;
            int iHashCode11 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode12 = (((((iHashCode10 + iHashCode) * 37) + this.conversation_id.hashCode()) * 37) + this.ext_messages.hashCode()) * 37;
            StrangerInfo strangerInfo = this.stranger_info;
            if (strangerInfo != null) {
                iHashCode2 = strangerInfo.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode13 = (((((iHashCode12 + iHashCode2) * 37) + this.mute_badge_count_infos.hashCode()) * 37) + this.hint_infos.hashCode()) * 37;
            Integer num2 = this.conversation_type;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i2 = (iHashCode13 + iHashCode3) * 37;
            Long l = this.parent_conv_short_id;
            if (l != null) {
                iHashCode4 = l.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i3 = (i2 + iHashCode4) * 37;
            ThreadBadgeCountInfo threadBadgeCountInfo = this.thread_badge_count_info;
            if (threadBadgeCountInfo != null) {
                iHashCode5 = threadBadgeCountInfo.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i4 = (i3 + iHashCode5) * 37;
            Long l2 = this.root_message_id;
            if (l2 != null) {
                iHashCode6 = l2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i5 = (i4 + iHashCode6) * 37;
            String str = this.root_client_message_id;
            if (str != null) {
                iHashCode7 = str.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i6 = (i5 + iHashCode7) * 37;
            ThreadProperty threadProperty = this.thread_property;
            if (threadProperty != null) {
                iHashCode8 = threadProperty.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i7 = (i6 + iHashCode8) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode9 = convUnreadUnion.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i8 = (i7 + iHashCode9) * 37;
            ConversationReadInfo conversationReadInfo = this.recent_read_info;
            if (conversationReadInfo != null) {
                iHashCode11 = conversationReadInfo.hashCode();
            }
            int i9 = i8 + iHashCode11;
            this.hashCode = i9;
            return i9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", version=");
        sb.append(this.version);
        if (this.badge_count != null) {
            sb.append(", badge_count=");
            sb.append(this.badge_count);
        }
        sb.append(", conversation_id=");
        sb.append(this.conversation_id);
        if (!this.ext_messages.isEmpty()) {
            sb.append(", ext_messages=");
            sb.append(this.ext_messages);
        }
        if (this.stranger_info != null) {
            sb.append(", stranger_info=");
            sb.append(this.stranger_info);
        }
        if (!this.mute_badge_count_infos.isEmpty()) {
            sb.append(", mute_badge_count_infos=");
            sb.append(this.mute_badge_count_infos);
        }
        if (!this.hint_infos.isEmpty()) {
            sb.append(", hint_infos=");
            sb.append(this.hint_infos);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.parent_conv_short_id != null) {
            sb.append(", parent_conv_short_id=");
            sb.append(this.parent_conv_short_id);
        }
        if (this.thread_badge_count_info != null) {
            sb.append(", thread_badge_count_info=");
            sb.append(this.thread_badge_count_info);
        }
        if (this.root_message_id != null) {
            sb.append(", root_message_id=");
            sb.append(this.root_message_id);
        }
        if (this.root_client_message_id != null) {
            sb.append(", root_client_message_id=");
            sb.append(this.root_client_message_id);
        }
        if (this.thread_property != null) {
            sb.append(", thread_property=");
            sb.append(this.thread_property);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        if (this.recent_read_info != null) {
            sb.append(", recent_read_info=");
            sb.append(this.recent_read_info);
        }
        sb.replace(0, 2, "ConversationRecentMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationRecentMessage)) {
            return false;
        }
        ConversationRecentMessage conversationRecentMessage = (ConversationRecentMessage) obj;
        if (unknownFields().equals(conversationRecentMessage.unknownFields()) && this.conversation_short_id.equals(conversationRecentMessage.conversation_short_id) && this.messages.equals(conversationRecentMessage.messages) && this.version.equals(conversationRecentMessage.version) && Internal.equals(this.badge_count, conversationRecentMessage.badge_count) && this.conversation_id.equals(conversationRecentMessage.conversation_id) && this.ext_messages.equals(conversationRecentMessage.ext_messages) && Internal.equals(this.stranger_info, conversationRecentMessage.stranger_info) && this.mute_badge_count_infos.equals(conversationRecentMessage.mute_badge_count_infos) && this.hint_infos.equals(conversationRecentMessage.hint_infos) && Internal.equals(this.conversation_type, conversationRecentMessage.conversation_type) && Internal.equals(this.parent_conv_short_id, conversationRecentMessage.parent_conv_short_id) && Internal.equals(this.thread_badge_count_info, conversationRecentMessage.thread_badge_count_info) && Internal.equals(this.root_message_id, conversationRecentMessage.root_message_id) && Internal.equals(this.root_client_message_id, conversationRecentMessage.root_client_message_id) && Internal.equals(this.thread_property, conversationRecentMessage.thread_property) && Internal.equals(this.conv_unread_union, conversationRecentMessage.conv_unread_union) && Internal.equals(this.recent_read_info, conversationRecentMessage.recent_read_info)) {
            return true;
        }
        return false;
    }

    public ConversationRecentMessage(Long l, List<MessageBody> list, Long l2, Integer num, String str, List<MessageBody> list2, StrangerInfo strangerInfo, List<MuteBadgeCountInfo> list3, List<HintInfo> list4, Integer num2, Long l3, ThreadBadgeCountInfo threadBadgeCountInfo, Long l4, String str2, ThreadProperty threadProperty, ConvUnreadUnion convUnreadUnion, ConversationReadInfo conversationReadInfo) {
        this(l, list, l2, num, str, list2, strangerInfo, list3, list4, num2, l3, threadBadgeCountInfo, l4, str2, threadProperty, convUnreadUnion, conversationReadInfo, ByteString.EMPTY);
    }

    public ConversationRecentMessage(Long l, List<MessageBody> list, Long l2, Integer num, String str, List<MessageBody> list2, StrangerInfo strangerInfo, List<MuteBadgeCountInfo> list3, List<HintInfo> list4, Integer num2, Long l3, ThreadBadgeCountInfo threadBadgeCountInfo, Long l4, String str2, ThreadProperty threadProperty, ConvUnreadUnion convUnreadUnion, ConversationReadInfo conversationReadInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.version = l2;
        this.badge_count = num;
        this.conversation_id = str;
        this.ext_messages = Internal.immutableCopyOf("ext_messages", list2);
        this.stranger_info = strangerInfo;
        this.mute_badge_count_infos = Internal.immutableCopyOf("mute_badge_count_infos", list3);
        this.hint_infos = Internal.immutableCopyOf("hint_infos", list4);
        this.conversation_type = num2;
        this.parent_conv_short_id = l3;
        this.thread_badge_count_info = threadBadgeCountInfo;
        this.root_message_id = l4;
        this.root_client_message_id = str2;
        this.thread_property = threadProperty;
        this.conv_unread_union = convUnreadUnion;
        this.recent_read_info = conversationReadInfo;
    }
}
