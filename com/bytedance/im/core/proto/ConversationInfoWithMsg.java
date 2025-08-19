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
public final class ConversationInfoWithMsg extends Message<ConversationInfoWithMsg, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer badge_count;

    @WireField(adapter = "com.bytedance.im.core.proto.RobotInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 60)
    public final List<RobotInfo> bots;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = 70)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCoreInfo#ADAPTER", tag = 50)
    public final ConversationCoreInfo conversation_core_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationSettingInfo#ADAPTER", tag = 51)
    public final ConversationSettingInfo conversation_setting_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.SubConversation#ADAPTER", tag = 53)
    public final SubConversation current_sub_conv;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantsPage#ADAPTER", tag = 6)
    public final ParticipantsPage first_page_participants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_participant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 52)
    public final Long last_message_indexv2;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", tag = 80)
    public final MessageBody last_msg_body;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MuteBadgeCountInfo> mute_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long online_member_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer participants_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String ticket;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", tag = 20)
    public final Participant user_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long version;
    public static final ProtoAdapter<ConversationInfoWithMsg> ADAPTER = new ProtoAdapter_ConversationInfoWithMsg();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Integer DEFAULT_PARTICIPANTS_COUNT = 0;
    public static final Boolean DEFAULT_IS_PARTICIPANT = Boolean.FALSE;
    public static final Integer DEFAULT_INBOX_TYPE = 0;
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_VERSION = 0L;
    public static final Long DEFAULT_ONLINE_MEMBER_COUNT = 0L;
    public static final Long DEFAULT_LAST_MESSAGE_INDEXV2 = 0L;

    public static final class ProtoAdapter_ConversationInfoWithMsg extends ProtoAdapter<ConversationInfoWithMsg> {
        public ProtoAdapter_ConversationInfoWithMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationInfoWithMsg.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationInfoWithMsg redact(ConversationInfoWithMsg conversationInfoWithMsg) {
            Builder builderNewBuilder = conversationInfoWithMsg.newBuilder();
            ParticipantsPage participantsPage = builderNewBuilder.first_page_participants;
            if (participantsPage != null) {
                builderNewBuilder.first_page_participants = ParticipantsPage.ADAPTER.redact(participantsPage);
            }
            Internal.redactElements(builderNewBuilder.mute_badge_count_infos, MuteBadgeCountInfo.ADAPTER);
            Participant participant = builderNewBuilder.user_info;
            if (participant != null) {
                builderNewBuilder.user_info = Participant.ADAPTER.redact(participant);
            }
            ConversationCoreInfo conversationCoreInfo = builderNewBuilder.conversation_core_info;
            if (conversationCoreInfo != null) {
                builderNewBuilder.conversation_core_info = ConversationCoreInfo.ADAPTER.redact(conversationCoreInfo);
            }
            ConversationSettingInfo conversationSettingInfo = builderNewBuilder.conversation_setting_info;
            if (conversationSettingInfo != null) {
                builderNewBuilder.conversation_setting_info = ConversationSettingInfo.ADAPTER.redact(conversationSettingInfo);
            }
            SubConversation subConversation = builderNewBuilder.current_sub_conv;
            if (subConversation != null) {
                builderNewBuilder.current_sub_conv = SubConversation.ADAPTER.redact(subConversation);
            }
            Internal.redactElements(builderNewBuilder.bots, RobotInfo.ADAPTER);
            ConvUnreadUnion convUnreadUnion = builderNewBuilder.conv_unread_union;
            if (convUnreadUnion != null) {
                builderNewBuilder.conv_unread_union = ConvUnreadUnion.ADAPTER.redact(convUnreadUnion);
            }
            MessageBody messageBody = builderNewBuilder.last_msg_body;
            if (messageBody != null) {
                builderNewBuilder.last_msg_body = MessageBody.ADAPTER.redact(messageBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationInfoWithMsg conversationInfoWithMsg) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationInfoWithMsg.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, conversationInfoWithMsg.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, conversationInfoWithMsg.conversation_type) + protoAdapter.encodedSizeWithTag(4, conversationInfoWithMsg.ticket) + ParticipantsPage.ADAPTER.encodedSizeWithTag(6, conversationInfoWithMsg.first_page_participants) + protoAdapter3.encodedSizeWithTag(7, conversationInfoWithMsg.participants_count) + ProtoAdapter.BOOL.encodedSizeWithTag(8, conversationInfoWithMsg.is_participant) + protoAdapter3.encodedSizeWithTag(9, conversationInfoWithMsg.inbox_type) + protoAdapter3.encodedSizeWithTag(10, conversationInfoWithMsg.badge_count) + MuteBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(11, conversationInfoWithMsg.mute_badge_count_infos) + protoAdapter3.encodedSizeWithTag(12, conversationInfoWithMsg.status) + protoAdapter2.encodedSizeWithTag(13, conversationInfoWithMsg.version) + Participant.ADAPTER.encodedSizeWithTag(20, conversationInfoWithMsg.user_info) + protoAdapter2.encodedSizeWithTag(30, conversationInfoWithMsg.online_member_count) + ConversationCoreInfo.ADAPTER.encodedSizeWithTag(50, conversationInfoWithMsg.conversation_core_info) + ConversationSettingInfo.ADAPTER.encodedSizeWithTag(51, conversationInfoWithMsg.conversation_setting_info) + protoAdapter2.encodedSizeWithTag(52, conversationInfoWithMsg.last_message_indexv2) + SubConversation.ADAPTER.encodedSizeWithTag(53, conversationInfoWithMsg.current_sub_conv) + RobotInfo.ADAPTER.asRepeated().encodedSizeWithTag(60, conversationInfoWithMsg.bots) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(70, conversationInfoWithMsg.conv_unread_union) + MessageBody.ADAPTER.encodedSizeWithTag(80, conversationInfoWithMsg.last_msg_body) + conversationInfoWithMsg.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationInfoWithMsg decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 20) {
                                        if (iNextTag != 30) {
                                            if (iNextTag != 60) {
                                                if (iNextTag != 70) {
                                                    if (iNextTag != 80) {
                                                        switch (iNextTag) {
                                                            case 6:
                                                                builder.first_page_participants(ParticipantsPage.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 7:
                                                                builder.participants_count(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 8:
                                                                builder.is_participant(ProtoAdapter.BOOL.decode(protoReader));
                                                                break;
                                                            case 9:
                                                                builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 10:
                                                                builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 11:
                                                                builder.mute_badge_count_infos.add(MuteBadgeCountInfo.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 12:
                                                                builder.status(ProtoAdapter.INT32.decode(protoReader));
                                                                break;
                                                            case 13:
                                                                builder.version(ProtoAdapter.INT64.decode(protoReader));
                                                                break;
                                                            default:
                                                                switch (iNextTag) {
                                                                    case 50:
                                                                        builder.conversation_core_info(ConversationCoreInfo.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    case 51:
                                                                        builder.conversation_setting_info(ConversationSettingInfo.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    case 52:
                                                                        builder.last_message_indexv2(ProtoAdapter.INT64.decode(protoReader));
                                                                        break;
                                                                    case 53:
                                                                        builder.current_sub_conv(SubConversation.ADAPTER.decode(protoReader));
                                                                        break;
                                                                    default:
                                                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                                                        break;
                                                                }
                                                        }
                                                    } else {
                                                        builder.last_msg_body(MessageBody.ADAPTER.decode(protoReader));
                                                    }
                                                } else {
                                                    builder.conv_unread_union(ConvUnreadUnion.ADAPTER.decode(protoReader));
                                                }
                                            } else {
                                                builder.bots.add(RobotInfo.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            builder.online_member_count(ProtoAdapter.INT64.decode(protoReader));
                                        }
                                    } else {
                                        builder.user_info(Participant.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.ticket(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationInfoWithMsg conversationInfoWithMsg) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationInfoWithMsg.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, conversationInfoWithMsg.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 3, conversationInfoWithMsg.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationInfoWithMsg.ticket);
            ParticipantsPage.ADAPTER.encodeWithTag(protoWriter, 6, conversationInfoWithMsg.first_page_participants);
            protoAdapter3.encodeWithTag(protoWriter, 7, conversationInfoWithMsg.participants_count);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, conversationInfoWithMsg.is_participant);
            protoAdapter3.encodeWithTag(protoWriter, 9, conversationInfoWithMsg.inbox_type);
            protoAdapter3.encodeWithTag(protoWriter, 10, conversationInfoWithMsg.badge_count);
            MuteBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, conversationInfoWithMsg.mute_badge_count_infos);
            protoAdapter3.encodeWithTag(protoWriter, 12, conversationInfoWithMsg.status);
            protoAdapter2.encodeWithTag(protoWriter, 13, conversationInfoWithMsg.version);
            Participant.ADAPTER.encodeWithTag(protoWriter, 20, conversationInfoWithMsg.user_info);
            protoAdapter2.encodeWithTag(protoWriter, 30, conversationInfoWithMsg.online_member_count);
            ConversationCoreInfo.ADAPTER.encodeWithTag(protoWriter, 50, conversationInfoWithMsg.conversation_core_info);
            ConversationSettingInfo.ADAPTER.encodeWithTag(protoWriter, 51, conversationInfoWithMsg.conversation_setting_info);
            protoAdapter2.encodeWithTag(protoWriter, 52, conversationInfoWithMsg.last_message_indexv2);
            SubConversation.ADAPTER.encodeWithTag(protoWriter, 53, conversationInfoWithMsg.current_sub_conv);
            RobotInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 60, conversationInfoWithMsg.bots);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 70, conversationInfoWithMsg.conv_unread_union);
            MessageBody.ADAPTER.encodeWithTag(protoWriter, 80, conversationInfoWithMsg.last_msg_body);
            protoWriter.writeBytes(conversationInfoWithMsg.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationInfoWithMsg, Builder> {
        public Integer badge_count;
        public ConvUnreadUnion conv_unread_union;
        public ConversationCoreInfo conversation_core_info;
        public String conversation_id;
        public ConversationSettingInfo conversation_setting_info;
        public Long conversation_short_id;
        public Integer conversation_type;
        public SubConversation current_sub_conv;
        public ParticipantsPage first_page_participants;
        public Integer inbox_type;
        public Boolean is_participant;
        public Long last_message_indexv2;
        public MessageBody last_msg_body;
        public Long online_member_count;
        public Integer participants_count;
        public Integer status;
        public String ticket;
        public Participant user_info;
        public Long version;
        public List<MuteBadgeCountInfo> mute_badge_count_infos = Internal.newMutableList();
        public List<RobotInfo> bots = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationInfoWithMsg build() {
            return new ConversationInfoWithMsg(this.conversation_id, this.conversation_short_id, this.conversation_type, this.ticket, this.first_page_participants, this.participants_count, this.is_participant, this.inbox_type, this.badge_count, this.mute_badge_count_infos, this.status, this.version, this.user_info, this.online_member_count, this.conversation_core_info, this.conversation_setting_info, this.last_message_indexv2, this.current_sub_conv, this.bots, this.conv_unread_union, this.last_msg_body, buildUnknownFields());
        }

        public Builder badge_count(Integer num) {
            this.badge_count = num;
            return this;
        }

        public Builder conv_unread_union(ConvUnreadUnion convUnreadUnion) {
            this.conv_unread_union = convUnreadUnion;
            return this;
        }

        public Builder conversation_core_info(ConversationCoreInfo conversationCoreInfo) {
            this.conversation_core_info = conversationCoreInfo;
            return this;
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_setting_info(ConversationSettingInfo conversationSettingInfo) {
            this.conversation_setting_info = conversationSettingInfo;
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

        public Builder current_sub_conv(SubConversation subConversation) {
            this.current_sub_conv = subConversation;
            return this;
        }

        public Builder first_page_participants(ParticipantsPage participantsPage) {
            this.first_page_participants = participantsPage;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder is_participant(Boolean bool) {
            this.is_participant = bool;
            return this;
        }

        public Builder last_message_indexv2(Long l) {
            this.last_message_indexv2 = l;
            return this;
        }

        public Builder last_msg_body(MessageBody messageBody) {
            this.last_msg_body = messageBody;
            return this;
        }

        public Builder online_member_count(Long l) {
            this.online_member_count = l;
            return this;
        }

        public Builder participants_count(Integer num) {
            this.participants_count = num;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder ticket(String str) {
            this.ticket = str;
            return this;
        }

        public Builder user_info(Participant participant) {
            this.user_info = participant;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder bots(List<RobotInfo> list) {
            Internal.checkElementsNotNull(list);
            this.bots = list;
            return this;
        }

        public Builder mute_badge_count_infos(List<MuteBadgeCountInfo> list) {
            Internal.checkElementsNotNull(list);
            this.mute_badge_count_infos = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.ticket = this.ticket;
        builder.first_page_participants = this.first_page_participants;
        builder.participants_count = this.participants_count;
        builder.is_participant = this.is_participant;
        builder.inbox_type = this.inbox_type;
        builder.badge_count = this.badge_count;
        builder.mute_badge_count_infos = Internal.copyOf("mute_badge_count_infos", this.mute_badge_count_infos);
        builder.status = this.status;
        builder.version = this.version;
        builder.user_info = this.user_info;
        builder.online_member_count = this.online_member_count;
        builder.conversation_core_info = this.conversation_core_info;
        builder.conversation_setting_info = this.conversation_setting_info;
        builder.last_message_indexv2 = this.last_message_indexv2;
        builder.current_sub_conv = this.current_sub_conv;
        builder.bots = Internal.copyOf("bots", this.bots);
        builder.conv_unread_union = this.conv_unread_union;
        builder.last_msg_body = this.last_msg_body;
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
        int iHashCode18;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode19 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode20 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode19 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.ticket;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            ParticipantsPage participantsPage = this.first_page_participants;
            if (participantsPage != null) {
                iHashCode5 = participantsPage.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.participants_count;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Boolean bool = this.is_participant;
            if (bool != null) {
                iHashCode7 = bool.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Integer num3 = this.inbox_type;
            if (num3 != null) {
                iHashCode8 = num3.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Integer num4 = this.badge_count;
            if (num4 != null) {
                iHashCode9 = num4.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int iHashCode21 = (((i9 + iHashCode9) * 37) + this.mute_badge_count_infos.hashCode()) * 37;
            Integer num5 = this.status;
            if (num5 != null) {
                iHashCode10 = num5.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (iHashCode21 + iHashCode10) * 37;
            Long l2 = this.version;
            if (l2 != null) {
                iHashCode11 = l2.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            Participant participant = this.user_info;
            if (participant != null) {
                iHashCode12 = participant.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (i11 + iHashCode12) * 37;
            Long l3 = this.online_member_count;
            if (l3 != null) {
                iHashCode13 = l3.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i13 = (i12 + iHashCode13) * 37;
            ConversationCoreInfo conversationCoreInfo = this.conversation_core_info;
            if (conversationCoreInfo != null) {
                iHashCode14 = conversationCoreInfo.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i14 = (i13 + iHashCode14) * 37;
            ConversationSettingInfo conversationSettingInfo = this.conversation_setting_info;
            if (conversationSettingInfo != null) {
                iHashCode15 = conversationSettingInfo.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i15 = (i14 + iHashCode15) * 37;
            Long l4 = this.last_message_indexv2;
            if (l4 != null) {
                iHashCode16 = l4.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int i16 = (i15 + iHashCode16) * 37;
            SubConversation subConversation = this.current_sub_conv;
            if (subConversation != null) {
                iHashCode17 = subConversation.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int iHashCode22 = (((i16 + iHashCode17) * 37) + this.bots.hashCode()) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode18 = convUnreadUnion.hashCode();
            } else {
                iHashCode18 = 0;
            }
            int i17 = (iHashCode22 + iHashCode18) * 37;
            MessageBody messageBody = this.last_msg_body;
            if (messageBody != null) {
                iHashCode20 = messageBody.hashCode();
            }
            int i18 = i17 + iHashCode20;
            this.hashCode = i18;
            return i18;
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
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.ticket != null) {
            sb.append(", ticket=");
            sb.append(this.ticket);
        }
        if (this.first_page_participants != null) {
            sb.append(", first_page_participants=");
            sb.append(this.first_page_participants);
        }
        if (this.participants_count != null) {
            sb.append(", participants_count=");
            sb.append(this.participants_count);
        }
        if (this.is_participant != null) {
            sb.append(", is_participant=");
            sb.append(this.is_participant);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        if (this.badge_count != null) {
            sb.append(", badge_count=");
            sb.append(this.badge_count);
        }
        if (!this.mute_badge_count_infos.isEmpty()) {
            sb.append(", mute_badge_count_infos=");
            sb.append(this.mute_badge_count_infos);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.user_info != null) {
            sb.append(", user_info=");
            sb.append(this.user_info);
        }
        if (this.online_member_count != null) {
            sb.append(", online_member_count=");
            sb.append(this.online_member_count);
        }
        if (this.conversation_core_info != null) {
            sb.append(", conversation_core_info=");
            sb.append(this.conversation_core_info);
        }
        if (this.conversation_setting_info != null) {
            sb.append(", conversation_setting_info=");
            sb.append(this.conversation_setting_info);
        }
        if (this.last_message_indexv2 != null) {
            sb.append(", last_message_indexv2=");
            sb.append(this.last_message_indexv2);
        }
        if (this.current_sub_conv != null) {
            sb.append(", current_sub_conv=");
            sb.append(this.current_sub_conv);
        }
        if (!this.bots.isEmpty()) {
            sb.append(", bots=");
            sb.append(this.bots);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        if (this.last_msg_body != null) {
            sb.append(", last_msg_body=");
            sb.append(this.last_msg_body);
        }
        sb.replace(0, 2, "ConversationInfoWithMsg{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationInfoWithMsg)) {
            return false;
        }
        ConversationInfoWithMsg conversationInfoWithMsg = (ConversationInfoWithMsg) obj;
        if (unknownFields().equals(conversationInfoWithMsg.unknownFields()) && Internal.equals(this.conversation_id, conversationInfoWithMsg.conversation_id) && Internal.equals(this.conversation_short_id, conversationInfoWithMsg.conversation_short_id) && Internal.equals(this.conversation_type, conversationInfoWithMsg.conversation_type) && Internal.equals(this.ticket, conversationInfoWithMsg.ticket) && Internal.equals(this.first_page_participants, conversationInfoWithMsg.first_page_participants) && Internal.equals(this.participants_count, conversationInfoWithMsg.participants_count) && Internal.equals(this.is_participant, conversationInfoWithMsg.is_participant) && Internal.equals(this.inbox_type, conversationInfoWithMsg.inbox_type) && Internal.equals(this.badge_count, conversationInfoWithMsg.badge_count) && this.mute_badge_count_infos.equals(conversationInfoWithMsg.mute_badge_count_infos) && Internal.equals(this.status, conversationInfoWithMsg.status) && Internal.equals(this.version, conversationInfoWithMsg.version) && Internal.equals(this.user_info, conversationInfoWithMsg.user_info) && Internal.equals(this.online_member_count, conversationInfoWithMsg.online_member_count) && Internal.equals(this.conversation_core_info, conversationInfoWithMsg.conversation_core_info) && Internal.equals(this.conversation_setting_info, conversationInfoWithMsg.conversation_setting_info) && Internal.equals(this.last_message_indexv2, conversationInfoWithMsg.last_message_indexv2) && Internal.equals(this.current_sub_conv, conversationInfoWithMsg.current_sub_conv) && this.bots.equals(conversationInfoWithMsg.bots) && Internal.equals(this.conv_unread_union, conversationInfoWithMsg.conv_unread_union) && Internal.equals(this.last_msg_body, conversationInfoWithMsg.last_msg_body)) {
            return true;
        }
        return false;
    }

    public ConversationInfoWithMsg(String str, Long l, Integer num, String str2, ParticipantsPage participantsPage, Integer num2, Boolean bool, Integer num3, Integer num4, List<MuteBadgeCountInfo> list, Integer num5, Long l2, Participant participant, Long l3, ConversationCoreInfo conversationCoreInfo, ConversationSettingInfo conversationSettingInfo, Long l4, SubConversation subConversation, List<RobotInfo> list2, ConvUnreadUnion convUnreadUnion, MessageBody messageBody) {
        this(str, l, num, str2, participantsPage, num2, bool, num3, num4, list, num5, l2, participant, l3, conversationCoreInfo, conversationSettingInfo, l4, subConversation, list2, convUnreadUnion, messageBody, ByteString.EMPTY);
    }

    public ConversationInfoWithMsg(String str, Long l, Integer num, String str2, ParticipantsPage participantsPage, Integer num2, Boolean bool, Integer num3, Integer num4, List<MuteBadgeCountInfo> list, Integer num5, Long l2, Participant participant, Long l3, ConversationCoreInfo conversationCoreInfo, ConversationSettingInfo conversationSettingInfo, Long l4, SubConversation subConversation, List<RobotInfo> list2, ConvUnreadUnion convUnreadUnion, MessageBody messageBody, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.ticket = str2;
        this.first_page_participants = participantsPage;
        this.participants_count = num2;
        this.is_participant = bool;
        this.inbox_type = num3;
        this.badge_count = num4;
        this.mute_badge_count_infos = Internal.immutableCopyOf("mute_badge_count_infos", list);
        this.status = num5;
        this.version = l2;
        this.user_info = participant;
        this.online_member_count = l3;
        this.conversation_core_info = conversationCoreInfo;
        this.conversation_setting_info = conversationSettingInfo;
        this.last_message_indexv2 = l4;
        this.current_sub_conv = subConversation;
        this.bots = Internal.immutableCopyOf("bots", list2);
        this.conv_unread_union = convUnreadUnion;
        this.last_msg_body = messageBody;
    }
}
