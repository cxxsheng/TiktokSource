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
public final class ConversationInfoV2 extends Message<ConversationInfoV2, Builder> {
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

    @WireField(adapter = "com.bytedance.im.core.proto.DiffMemberInfo#ADAPTER", tag = 18)
    public final DiffMemberInfo diff_member_info;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantsPage#ADAPTER", tag = 6)
    public final ParticipantsPage first_page_participants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_participant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 52)
    public final Long last_message_indexv2;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MuteBadgeCountInfo> mute_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long online_member_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer participants_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer status;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadBadgeCountInfo#ADAPTER", tag = 14)
    public final ThreadBadgeCountInfo thread_badge_count_info;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadProperty#ADAPTER", tag = 15)
    public final ThreadProperty thread_property;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String ticket;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", tag = 20)
    public final Participant user_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long version;
    public static final ProtoAdapter<ConversationInfoV2> ADAPTER = new ProtoAdapter_ConversationInfoV2();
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

    public static final class ProtoAdapter_ConversationInfoV2 extends ProtoAdapter<ConversationInfoV2> {
        public ProtoAdapter_ConversationInfoV2() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationInfoV2.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationInfoV2 conversationInfoV2) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationInfoV2.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, conversationInfoV2.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, conversationInfoV2.conversation_type) + protoAdapter.encodedSizeWithTag(4, conversationInfoV2.ticket) + ParticipantsPage.ADAPTER.encodedSizeWithTag(6, conversationInfoV2.first_page_participants) + protoAdapter3.encodedSizeWithTag(7, conversationInfoV2.participants_count) + ProtoAdapter.BOOL.encodedSizeWithTag(8, conversationInfoV2.is_participant) + protoAdapter3.encodedSizeWithTag(9, conversationInfoV2.inbox_type) + protoAdapter3.encodedSizeWithTag(10, conversationInfoV2.badge_count) + MuteBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(11, conversationInfoV2.mute_badge_count_infos) + protoAdapter3.encodedSizeWithTag(12, conversationInfoV2.status) + protoAdapter2.encodedSizeWithTag(13, conversationInfoV2.version) + ThreadBadgeCountInfo.ADAPTER.encodedSizeWithTag(14, conversationInfoV2.thread_badge_count_info) + ThreadProperty.ADAPTER.encodedSizeWithTag(15, conversationInfoV2.thread_property) + DiffMemberInfo.ADAPTER.encodedSizeWithTag(18, conversationInfoV2.diff_member_info) + Participant.ADAPTER.encodedSizeWithTag(20, conversationInfoV2.user_info) + protoAdapter2.encodedSizeWithTag(30, conversationInfoV2.online_member_count) + ConversationCoreInfo.ADAPTER.encodedSizeWithTag(50, conversationInfoV2.conversation_core_info) + ConversationSettingInfo.ADAPTER.encodedSizeWithTag(51, conversationInfoV2.conversation_setting_info) + protoAdapter2.encodedSizeWithTag(52, conversationInfoV2.last_message_indexv2) + SubConversation.ADAPTER.encodedSizeWithTag(53, conversationInfoV2.current_sub_conv) + RobotInfo.ADAPTER.asRepeated().encodedSizeWithTag(60, conversationInfoV2.bots) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(70, conversationInfoV2.conv_unread_union) + conversationInfoV2.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationInfoV2 redact(ConversationInfoV2 conversationInfoV2) {
            Builder builderNewBuilder = conversationInfoV2.newBuilder();
            ParticipantsPage participantsPage = builderNewBuilder.first_page_participants;
            if (participantsPage != null) {
                builderNewBuilder.first_page_participants = ParticipantsPage.ADAPTER.redact(participantsPage);
            }
            Internal.redactElements(builderNewBuilder.mute_badge_count_infos, MuteBadgeCountInfo.ADAPTER);
            ThreadBadgeCountInfo threadBadgeCountInfo = builderNewBuilder.thread_badge_count_info;
            if (threadBadgeCountInfo != null) {
                builderNewBuilder.thread_badge_count_info = ThreadBadgeCountInfo.ADAPTER.redact(threadBadgeCountInfo);
            }
            ThreadProperty threadProperty = builderNewBuilder.thread_property;
            if (threadProperty != null) {
                builderNewBuilder.thread_property = ThreadProperty.ADAPTER.redact(threadProperty);
            }
            DiffMemberInfo diffMemberInfo = builderNewBuilder.diff_member_info;
            if (diffMemberInfo != null) {
                builderNewBuilder.diff_member_info = DiffMemberInfo.ADAPTER.redact(diffMemberInfo);
            }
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
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationInfoV2 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 18) {
                                        if (iNextTag != 20) {
                                            if (iNextTag != 30) {
                                                if (iNextTag != 60) {
                                                    if (iNextTag != 70) {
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
                                                            case 14:
                                                                builder.thread_badge_count_info(ThreadBadgeCountInfo.ADAPTER.decode(protoReader));
                                                                break;
                                                            case 15:
                                                                builder.thread_property(ThreadProperty.ADAPTER.decode(protoReader));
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
                                        builder.diff_member_info(DiffMemberInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationInfoV2 conversationInfoV2) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationInfoV2.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, conversationInfoV2.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 3, conversationInfoV2.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationInfoV2.ticket);
            ParticipantsPage.ADAPTER.encodeWithTag(protoWriter, 6, conversationInfoV2.first_page_participants);
            protoAdapter3.encodeWithTag(protoWriter, 7, conversationInfoV2.participants_count);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, conversationInfoV2.is_participant);
            protoAdapter3.encodeWithTag(protoWriter, 9, conversationInfoV2.inbox_type);
            protoAdapter3.encodeWithTag(protoWriter, 10, conversationInfoV2.badge_count);
            MuteBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, conversationInfoV2.mute_badge_count_infos);
            protoAdapter3.encodeWithTag(protoWriter, 12, conversationInfoV2.status);
            protoAdapter2.encodeWithTag(protoWriter, 13, conversationInfoV2.version);
            ThreadBadgeCountInfo.ADAPTER.encodeWithTag(protoWriter, 14, conversationInfoV2.thread_badge_count_info);
            ThreadProperty.ADAPTER.encodeWithTag(protoWriter, 15, conversationInfoV2.thread_property);
            DiffMemberInfo.ADAPTER.encodeWithTag(protoWriter, 18, conversationInfoV2.diff_member_info);
            Participant.ADAPTER.encodeWithTag(protoWriter, 20, conversationInfoV2.user_info);
            protoAdapter2.encodeWithTag(protoWriter, 30, conversationInfoV2.online_member_count);
            ConversationCoreInfo.ADAPTER.encodeWithTag(protoWriter, 50, conversationInfoV2.conversation_core_info);
            ConversationSettingInfo.ADAPTER.encodeWithTag(protoWriter, 51, conversationInfoV2.conversation_setting_info);
            protoAdapter2.encodeWithTag(protoWriter, 52, conversationInfoV2.last_message_indexv2);
            SubConversation.ADAPTER.encodeWithTag(protoWriter, 53, conversationInfoV2.current_sub_conv);
            RobotInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 60, conversationInfoV2.bots);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 70, conversationInfoV2.conv_unread_union);
            protoWriter.writeBytes(conversationInfoV2.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationInfoV2, Builder> {
        public Integer badge_count;
        public ConvUnreadUnion conv_unread_union;
        public ConversationCoreInfo conversation_core_info;
        public String conversation_id;
        public ConversationSettingInfo conversation_setting_info;
        public Long conversation_short_id;
        public Integer conversation_type;
        public SubConversation current_sub_conv;
        public DiffMemberInfo diff_member_info;
        public ParticipantsPage first_page_participants;
        public Integer inbox_type;
        public Boolean is_participant;
        public Long last_message_indexv2;
        public Long online_member_count;
        public Integer participants_count;
        public Integer status;
        public ThreadBadgeCountInfo thread_badge_count_info;
        public ThreadProperty thread_property;
        public String ticket;
        public Participant user_info;
        public Long version;
        public List<MuteBadgeCountInfo> mute_badge_count_infos = Internal.newMutableList();
        public List<RobotInfo> bots = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationInfoV2 build() {
            return new ConversationInfoV2(this.conversation_id, this.conversation_short_id, this.conversation_type, this.ticket, this.first_page_participants, this.participants_count, this.is_participant, this.inbox_type, this.badge_count, this.mute_badge_count_infos, this.status, this.version, this.thread_badge_count_info, this.thread_property, this.diff_member_info, this.user_info, this.online_member_count, this.conversation_core_info, this.conversation_setting_info, this.last_message_indexv2, this.current_sub_conv, this.bots, this.conv_unread_union, buildUnknownFields());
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

        public Builder diff_member_info(DiffMemberInfo diffMemberInfo) {
            this.diff_member_info = diffMemberInfo;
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

        public Builder thread_badge_count_info(ThreadBadgeCountInfo threadBadgeCountInfo) {
            this.thread_badge_count_info = threadBadgeCountInfo;
            return this;
        }

        public Builder thread_property(ThreadProperty threadProperty) {
            this.thread_property = threadProperty;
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
        builder.thread_badge_count_info = this.thread_badge_count_info;
        builder.thread_property = this.thread_property;
        builder.diff_member_info = this.diff_member_info;
        builder.user_info = this.user_info;
        builder.online_member_count = this.online_member_count;
        builder.conversation_core_info = this.conversation_core_info;
        builder.conversation_setting_info = this.conversation_setting_info;
        builder.last_message_indexv2 = this.last_message_indexv2;
        builder.current_sub_conv = this.current_sub_conv;
        builder.bots = Internal.copyOf("bots", this.bots);
        builder.conv_unread_union = this.conv_unread_union;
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
        int iHashCode19;
        int iHashCode20;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode21 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode22 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode21 + iHashCode) * 37;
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
            int iHashCode23 = (((i9 + iHashCode9) * 37) + this.mute_badge_count_infos.hashCode()) * 37;
            Integer num5 = this.status;
            if (num5 != null) {
                iHashCode10 = num5.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (iHashCode23 + iHashCode10) * 37;
            Long l2 = this.version;
            if (l2 != null) {
                iHashCode11 = l2.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            ThreadBadgeCountInfo threadBadgeCountInfo = this.thread_badge_count_info;
            if (threadBadgeCountInfo != null) {
                iHashCode12 = threadBadgeCountInfo.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (i11 + iHashCode12) * 37;
            ThreadProperty threadProperty = this.thread_property;
            if (threadProperty != null) {
                iHashCode13 = threadProperty.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i13 = (i12 + iHashCode13) * 37;
            DiffMemberInfo diffMemberInfo = this.diff_member_info;
            if (diffMemberInfo != null) {
                iHashCode14 = diffMemberInfo.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i14 = (i13 + iHashCode14) * 37;
            Participant participant = this.user_info;
            if (participant != null) {
                iHashCode15 = participant.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i15 = (i14 + iHashCode15) * 37;
            Long l3 = this.online_member_count;
            if (l3 != null) {
                iHashCode16 = l3.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int i16 = (i15 + iHashCode16) * 37;
            ConversationCoreInfo conversationCoreInfo = this.conversation_core_info;
            if (conversationCoreInfo != null) {
                iHashCode17 = conversationCoreInfo.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int i17 = (i16 + iHashCode17) * 37;
            ConversationSettingInfo conversationSettingInfo = this.conversation_setting_info;
            if (conversationSettingInfo != null) {
                iHashCode18 = conversationSettingInfo.hashCode();
            } else {
                iHashCode18 = 0;
            }
            int i18 = (i17 + iHashCode18) * 37;
            Long l4 = this.last_message_indexv2;
            if (l4 != null) {
                iHashCode19 = l4.hashCode();
            } else {
                iHashCode19 = 0;
            }
            int i19 = (i18 + iHashCode19) * 37;
            SubConversation subConversation = this.current_sub_conv;
            if (subConversation != null) {
                iHashCode20 = subConversation.hashCode();
            } else {
                iHashCode20 = 0;
            }
            int iHashCode24 = (((i19 + iHashCode20) * 37) + this.bots.hashCode()) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode22 = convUnreadUnion.hashCode();
            }
            int i20 = iHashCode24 + iHashCode22;
            this.hashCode = i20;
            return i20;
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
        if (this.thread_badge_count_info != null) {
            sb.append(", thread_badge_count_info=");
            sb.append(this.thread_badge_count_info);
        }
        if (this.thread_property != null) {
            sb.append(", thread_property=");
            sb.append(this.thread_property);
        }
        if (this.diff_member_info != null) {
            sb.append(", diff_member_info=");
            sb.append(this.diff_member_info);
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
        sb.replace(0, 2, "ConversationInfoV2{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationInfoV2)) {
            return false;
        }
        ConversationInfoV2 conversationInfoV2 = (ConversationInfoV2) obj;
        if (unknownFields().equals(conversationInfoV2.unknownFields()) && Internal.equals(this.conversation_id, conversationInfoV2.conversation_id) && Internal.equals(this.conversation_short_id, conversationInfoV2.conversation_short_id) && Internal.equals(this.conversation_type, conversationInfoV2.conversation_type) && Internal.equals(this.ticket, conversationInfoV2.ticket) && Internal.equals(this.first_page_participants, conversationInfoV2.first_page_participants) && Internal.equals(this.participants_count, conversationInfoV2.participants_count) && Internal.equals(this.is_participant, conversationInfoV2.is_participant) && Internal.equals(this.inbox_type, conversationInfoV2.inbox_type) && Internal.equals(this.badge_count, conversationInfoV2.badge_count) && this.mute_badge_count_infos.equals(conversationInfoV2.mute_badge_count_infos) && Internal.equals(this.status, conversationInfoV2.status) && Internal.equals(this.version, conversationInfoV2.version) && Internal.equals(this.thread_badge_count_info, conversationInfoV2.thread_badge_count_info) && Internal.equals(this.thread_property, conversationInfoV2.thread_property) && Internal.equals(this.diff_member_info, conversationInfoV2.diff_member_info) && Internal.equals(this.user_info, conversationInfoV2.user_info) && Internal.equals(this.online_member_count, conversationInfoV2.online_member_count) && Internal.equals(this.conversation_core_info, conversationInfoV2.conversation_core_info) && Internal.equals(this.conversation_setting_info, conversationInfoV2.conversation_setting_info) && Internal.equals(this.last_message_indexv2, conversationInfoV2.last_message_indexv2) && Internal.equals(this.current_sub_conv, conversationInfoV2.current_sub_conv) && this.bots.equals(conversationInfoV2.bots) && Internal.equals(this.conv_unread_union, conversationInfoV2.conv_unread_union)) {
            return true;
        }
        return false;
    }

    public ConversationInfoV2(String str, Long l, Integer num, String str2, ParticipantsPage participantsPage, Integer num2, Boolean bool, Integer num3, Integer num4, List<MuteBadgeCountInfo> list, Integer num5, Long l2, ThreadBadgeCountInfo threadBadgeCountInfo, ThreadProperty threadProperty, DiffMemberInfo diffMemberInfo, Participant participant, Long l3, ConversationCoreInfo conversationCoreInfo, ConversationSettingInfo conversationSettingInfo, Long l4, SubConversation subConversation, List<RobotInfo> list2, ConvUnreadUnion convUnreadUnion) {
        this(str, l, num, str2, participantsPage, num2, bool, num3, num4, list, num5, l2, threadBadgeCountInfo, threadProperty, diffMemberInfo, participant, l3, conversationCoreInfo, conversationSettingInfo, l4, subConversation, list2, convUnreadUnion, ByteString.EMPTY);
    }

    public ConversationInfoV2(String str, Long l, Integer num, String str2, ParticipantsPage participantsPage, Integer num2, Boolean bool, Integer num3, Integer num4, List<MuteBadgeCountInfo> list, Integer num5, Long l2, ThreadBadgeCountInfo threadBadgeCountInfo, ThreadProperty threadProperty, DiffMemberInfo diffMemberInfo, Participant participant, Long l3, ConversationCoreInfo conversationCoreInfo, ConversationSettingInfo conversationSettingInfo, Long l4, SubConversation subConversation, List<RobotInfo> list2, ConvUnreadUnion convUnreadUnion, ByteString byteString) {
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
        this.thread_badge_count_info = threadBadgeCountInfo;
        this.thread_property = threadProperty;
        this.diff_member_info = diffMemberInfo;
        this.user_info = participant;
        this.online_member_count = l3;
        this.conversation_core_info = conversationCoreInfo;
        this.conversation_setting_info = conversationSettingInfo;
        this.last_message_indexv2 = l4;
        this.current_sub_conv = subConversation;
        this.bots = Internal.immutableCopyOf("bots", list2);
        this.conv_unread_union = convUnreadUnion;
    }
}
