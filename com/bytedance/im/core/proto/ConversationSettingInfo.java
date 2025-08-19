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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationSettingInfo extends Message<ConversationSettingInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = 31)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = MotionEventCompat.AXIS_GENERIC_2)
    public final Boolean ext_full;

    @WireField(adapter = "com.bytedance.im.core.proto.ExtVersion#ADAPTER", label = WireField.Label.REPEATED, tag = 32)
    public final List<ExtVersion> ext_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer favorite;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long min_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long min_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer mute;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteReadBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_LTRIGGER)
    public final List<MuteReadBadgeCountInfo> mute_read_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer push_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer read_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long read_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long read_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long set_favorite_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long set_top_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long setting_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer stick_on_top;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadReadBadgeCountInfo#ADAPTER", tag = 19)
    public final ThreadReadBadgeCountInfo thread_read_badge_count_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long version;
    public static final ProtoAdapter<ConversationSettingInfo> ADAPTER = new ProtoAdapter_ConversationSettingInfo();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_MIN_INDEX = 0L;
    public static final Long DEFAULT_READ_INDEX = 0L;
    public static final Integer DEFAULT_MUTE = 0;
    public static final Integer DEFAULT_STICK_ON_TOP = 0;
    public static final Integer DEFAULT_INBOX_TYPE = 0;
    public static final Long DEFAULT_SETTING_VERSION = 0L;
    public static final Integer DEFAULT_FAVORITE = 0;
    public static final Long DEFAULT_SET_TOP_TIME = 0L;
    public static final Long DEFAULT_SET_FAVORITE_TIME = 0L;
    public static final Long DEFAULT_READ_INDEX_V2 = 0L;
    public static final Long DEFAULT_MIN_INDEX_V2 = 0L;
    public static final Integer DEFAULT_READ_BADGE_COUNT = 0;
    public static final Long DEFAULT_VERSION = 0L;
    public static final Integer DEFAULT_PUSH_STATUS = 0;
    public static final Boolean DEFAULT_EXT_FULL = Boolean.FALSE;

    public static final class ProtoAdapter_ConversationSettingInfo extends ProtoAdapter<ConversationSettingInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ConversationSettingInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationSettingInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationSettingInfo redact(ConversationSettingInfo conversationSettingInfo) {
            Builder builderNewBuilder = conversationSettingInfo.newBuilder();
            Internal.redactElements(builderNewBuilder.mute_read_badge_count_infos, MuteReadBadgeCountInfo.ADAPTER);
            ThreadReadBadgeCountInfo threadReadBadgeCountInfo = builderNewBuilder.thread_read_badge_count_info;
            if (threadReadBadgeCountInfo != null) {
                builderNewBuilder.thread_read_badge_count_info = ThreadReadBadgeCountInfo.ADAPTER.redact(threadReadBadgeCountInfo);
            }
            ConvUnreadUnion convUnreadUnion = builderNewBuilder.conv_unread_union;
            if (convUnreadUnion != null) {
                builderNewBuilder.conv_unread_union = ConvUnreadUnion.ADAPTER.redact(convUnreadUnion);
            }
            Internal.redactElements(builderNewBuilder.ext_version, ExtVersion.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationSettingInfo conversationSettingInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, conversationSettingInfo.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, conversationSettingInfo.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, conversationSettingInfo.conversation_type) + protoAdapter.encodedSizeWithTag(4, conversationSettingInfo.min_index) + protoAdapter.encodedSizeWithTag(5, conversationSettingInfo.read_index) + protoAdapter2.encodedSizeWithTag(6, conversationSettingInfo.mute) + protoAdapter2.encodedSizeWithTag(7, conversationSettingInfo.stick_on_top) + protoAdapter2.encodedSizeWithTag(8, conversationSettingInfo.inbox_type) + this.ext.encodedSizeWithTag(9, conversationSettingInfo.ext) + protoAdapter.encodedSizeWithTag(10, conversationSettingInfo.setting_version) + protoAdapter2.encodedSizeWithTag(11, conversationSettingInfo.favorite) + protoAdapter.encodedSizeWithTag(12, conversationSettingInfo.set_top_time) + protoAdapter.encodedSizeWithTag(13, conversationSettingInfo.set_favorite_time) + protoAdapter.encodedSizeWithTag(14, conversationSettingInfo.read_index_v2) + protoAdapter.encodedSizeWithTag(15, conversationSettingInfo.min_index_v2) + protoAdapter2.encodedSizeWithTag(16, conversationSettingInfo.read_badge_count) + MuteReadBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(17, conversationSettingInfo.mute_read_badge_count_infos) + protoAdapter.encodedSizeWithTag(18, conversationSettingInfo.version) + ThreadReadBadgeCountInfo.ADAPTER.encodedSizeWithTag(19, conversationSettingInfo.thread_read_badge_count_info) + protoAdapter2.encodedSizeWithTag(30, conversationSettingInfo.push_status) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(31, conversationSettingInfo.conv_unread_union) + ExtVersion.ADAPTER.asRepeated().encodedSizeWithTag(32, conversationSettingInfo.ext_version) + ProtoAdapter.BOOL.encodedSizeWithTag(33, conversationSettingInfo.ext_full) + conversationSettingInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationSettingInfo decode(ProtoReader protoReader) {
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
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.min_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.read_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.mute(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.stick_on_top(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 9:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 10:
                            builder.setting_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.favorite(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 12:
                            builder.set_top_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 13:
                            builder.set_favorite_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 14:
                            builder.read_index_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 15:
                            builder.min_index_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 16:
                            builder.read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.mute_read_badge_count_infos.add(MuteReadBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 18:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 19:
                            builder.thread_read_badge_count_info(ThreadReadBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        default:
                            switch (iNextTag) {
                                case 30:
                                    builder.push_status(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 31:
                                    builder.conv_unread_union(ConvUnreadUnion.ADAPTER.decode(protoReader));
                                    break;
                                case 32:
                                    builder.ext_version.add(ExtVersion.ADAPTER.decode(protoReader));
                                    break;
                                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                    builder.ext_full(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationSettingInfo conversationSettingInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, conversationSettingInfo.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, conversationSettingInfo.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, conversationSettingInfo.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationSettingInfo.min_index);
            protoAdapter.encodeWithTag(protoWriter, 5, conversationSettingInfo.read_index);
            protoAdapter2.encodeWithTag(protoWriter, 6, conversationSettingInfo.mute);
            protoAdapter2.encodeWithTag(protoWriter, 7, conversationSettingInfo.stick_on_top);
            protoAdapter2.encodeWithTag(protoWriter, 8, conversationSettingInfo.inbox_type);
            this.ext.encodeWithTag(protoWriter, 9, conversationSettingInfo.ext);
            protoAdapter.encodeWithTag(protoWriter, 10, conversationSettingInfo.setting_version);
            protoAdapter2.encodeWithTag(protoWriter, 11, conversationSettingInfo.favorite);
            protoAdapter.encodeWithTag(protoWriter, 12, conversationSettingInfo.set_top_time);
            protoAdapter.encodeWithTag(protoWriter, 13, conversationSettingInfo.set_favorite_time);
            protoAdapter.encodeWithTag(protoWriter, 14, conversationSettingInfo.read_index_v2);
            protoAdapter.encodeWithTag(protoWriter, 15, conversationSettingInfo.min_index_v2);
            protoAdapter2.encodeWithTag(protoWriter, 16, conversationSettingInfo.read_badge_count);
            MuteReadBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 17, conversationSettingInfo.mute_read_badge_count_infos);
            protoAdapter.encodeWithTag(protoWriter, 18, conversationSettingInfo.version);
            ThreadReadBadgeCountInfo.ADAPTER.encodeWithTag(protoWriter, 19, conversationSettingInfo.thread_read_badge_count_info);
            protoAdapter2.encodeWithTag(protoWriter, 30, conversationSettingInfo.push_status);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 31, conversationSettingInfo.conv_unread_union);
            ExtVersion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 32, conversationSettingInfo.ext_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 33, conversationSettingInfo.ext_full);
            protoWriter.writeBytes(conversationSettingInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationSettingInfo, Builder> {
        public ConvUnreadUnion conv_unread_union;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Boolean ext_full;
        public Integer favorite;
        public Integer inbox_type;
        public Long min_index;
        public Long min_index_v2;
        public Integer mute;
        public Integer push_status;
        public Integer read_badge_count;
        public Long read_index;
        public Long read_index_v2;
        public Long set_favorite_time;
        public Long set_top_time;
        public Long setting_version;
        public Integer stick_on_top;
        public ThreadReadBadgeCountInfo thread_read_badge_count_info;
        public Long version;
        public Map<String, String> ext = Internal.newMutableMap();
        public List<MuteReadBadgeCountInfo> mute_read_badge_count_infos = Internal.newMutableList();
        public List<ExtVersion> ext_version = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationSettingInfo build() {
            return new ConversationSettingInfo(this.conversation_id, this.conversation_short_id, this.conversation_type, this.min_index, this.read_index, this.mute, this.stick_on_top, this.inbox_type, this.ext, this.setting_version, this.favorite, this.set_top_time, this.set_favorite_time, this.read_index_v2, this.min_index_v2, this.read_badge_count, this.mute_read_badge_count_infos, this.version, this.thread_read_badge_count_info, this.push_status, this.conv_unread_union, this.ext_version, this.ext_full, buildUnknownFields());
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

        public Builder ext_full(Boolean bool) {
            this.ext_full = bool;
            return this;
        }

        public Builder favorite(Integer num) {
            this.favorite = num;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder min_index(Long l) {
            this.min_index = l;
            return this;
        }

        public Builder min_index_v2(Long l) {
            this.min_index_v2 = l;
            return this;
        }

        public Builder mute(Integer num) {
            this.mute = num;
            return this;
        }

        public Builder push_status(Integer num) {
            this.push_status = num;
            return this;
        }

        public Builder read_badge_count(Integer num) {
            this.read_badge_count = num;
            return this;
        }

        public Builder read_index(Long l) {
            this.read_index = l;
            return this;
        }

        public Builder read_index_v2(Long l) {
            this.read_index_v2 = l;
            return this;
        }

        public Builder set_favorite_time(Long l) {
            this.set_favorite_time = l;
            return this;
        }

        public Builder set_top_time(Long l) {
            this.set_top_time = l;
            return this;
        }

        public Builder setting_version(Long l) {
            this.setting_version = l;
            return this;
        }

        public Builder stick_on_top(Integer num) {
            this.stick_on_top = num;
            return this;
        }

        public Builder thread_read_badge_count_info(ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
            this.thread_read_badge_count_info = threadReadBadgeCountInfo;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder ext_version(List<ExtVersion> list) {
            Internal.checkElementsNotNull(list);
            this.ext_version = list;
            return this;
        }

        public Builder mute_read_badge_count_infos(List<MuteReadBadgeCountInfo> list) {
            Internal.checkElementsNotNull(list);
            this.mute_read_badge_count_infos = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.min_index = this.min_index;
        builder.read_index = this.read_index;
        builder.mute = this.mute;
        builder.stick_on_top = this.stick_on_top;
        builder.inbox_type = this.inbox_type;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.setting_version = this.setting_version;
        builder.favorite = this.favorite;
        builder.set_top_time = this.set_top_time;
        builder.set_favorite_time = this.set_favorite_time;
        builder.read_index_v2 = this.read_index_v2;
        builder.min_index_v2 = this.min_index_v2;
        builder.read_badge_count = this.read_badge_count;
        builder.mute_read_badge_count_infos = Internal.copyOf("mute_read_badge_count_infos", this.mute_read_badge_count_infos);
        builder.version = this.version;
        builder.thread_read_badge_count_info = this.thread_read_badge_count_info;
        builder.push_status = this.push_status;
        builder.conv_unread_union = this.conv_unread_union;
        builder.ext_version = Internal.copyOf("ext_version", this.ext_version);
        builder.ext_full = this.ext_full;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode20 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode21 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode20 + iHashCode) * 37;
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
            Long l2 = this.min_index;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.read_index;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.mute;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Integer num3 = this.stick_on_top;
            if (num3 != null) {
                iHashCode7 = num3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Integer num4 = this.inbox_type;
            if (num4 != null) {
                iHashCode8 = num4.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int iHashCode22 = (((i8 + iHashCode8) * 37) + this.ext.hashCode()) * 37;
            Long l4 = this.setting_version;
            if (l4 != null) {
                iHashCode9 = l4.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i9 = (iHashCode22 + iHashCode9) * 37;
            Integer num5 = this.favorite;
            if (num5 != null) {
                iHashCode10 = num5.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (i9 + iHashCode10) * 37;
            Long l5 = this.set_top_time;
            if (l5 != null) {
                iHashCode11 = l5.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            Long l6 = this.set_favorite_time;
            if (l6 != null) {
                iHashCode12 = l6.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (i11 + iHashCode12) * 37;
            Long l7 = this.read_index_v2;
            if (l7 != null) {
                iHashCode13 = l7.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i13 = (i12 + iHashCode13) * 37;
            Long l8 = this.min_index_v2;
            if (l8 != null) {
                iHashCode14 = l8.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i14 = (i13 + iHashCode14) * 37;
            Integer num6 = this.read_badge_count;
            if (num6 != null) {
                iHashCode15 = num6.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int iHashCode23 = (((i14 + iHashCode15) * 37) + this.mute_read_badge_count_infos.hashCode()) * 37;
            Long l9 = this.version;
            if (l9 != null) {
                iHashCode16 = l9.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int i15 = (iHashCode23 + iHashCode16) * 37;
            ThreadReadBadgeCountInfo threadReadBadgeCountInfo = this.thread_read_badge_count_info;
            if (threadReadBadgeCountInfo != null) {
                iHashCode17 = threadReadBadgeCountInfo.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int i16 = (i15 + iHashCode17) * 37;
            Integer num7 = this.push_status;
            if (num7 != null) {
                iHashCode18 = num7.hashCode();
            } else {
                iHashCode18 = 0;
            }
            int i17 = (i16 + iHashCode18) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode19 = convUnreadUnion.hashCode();
            } else {
                iHashCode19 = 0;
            }
            int iHashCode24 = (((i17 + iHashCode19) * 37) + this.ext_version.hashCode()) * 37;
            Boolean bool = this.ext_full;
            if (bool != null) {
                iHashCode21 = bool.hashCode();
            }
            int i18 = iHashCode24 + iHashCode21;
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
        if (this.min_index != null) {
            sb.append(", min_index=");
            sb.append(this.min_index);
        }
        if (this.read_index != null) {
            sb.append(", read_index=");
            sb.append(this.read_index);
        }
        if (this.mute != null) {
            sb.append(", mute=");
            sb.append(this.mute);
        }
        if (this.stick_on_top != null) {
            sb.append(", stick_on_top=");
            sb.append(this.stick_on_top);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.setting_version != null) {
            sb.append(", setting_version=");
            sb.append(this.setting_version);
        }
        if (this.favorite != null) {
            sb.append(", favorite=");
            sb.append(this.favorite);
        }
        if (this.set_top_time != null) {
            sb.append(", set_top_time=");
            sb.append(this.set_top_time);
        }
        if (this.set_favorite_time != null) {
            sb.append(", set_favorite_time=");
            sb.append(this.set_favorite_time);
        }
        if (this.read_index_v2 != null) {
            sb.append(", read_index_v2=");
            sb.append(this.read_index_v2);
        }
        if (this.min_index_v2 != null) {
            sb.append(", min_index_v2=");
            sb.append(this.min_index_v2);
        }
        if (this.read_badge_count != null) {
            sb.append(", read_badge_count=");
            sb.append(this.read_badge_count);
        }
        if (!this.mute_read_badge_count_infos.isEmpty()) {
            sb.append(", mute_read_badge_count_infos=");
            sb.append(this.mute_read_badge_count_infos);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.thread_read_badge_count_info != null) {
            sb.append(", thread_read_badge_count_info=");
            sb.append(this.thread_read_badge_count_info);
        }
        if (this.push_status != null) {
            sb.append(", push_status=");
            sb.append(this.push_status);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        if (!this.ext_version.isEmpty()) {
            sb.append(", ext_version=");
            sb.append(this.ext_version);
        }
        if (this.ext_full != null) {
            sb.append(", ext_full=");
            sb.append(this.ext_full);
        }
        sb.replace(0, 2, "ConversationSettingInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationSettingInfo)) {
            return false;
        }
        ConversationSettingInfo conversationSettingInfo = (ConversationSettingInfo) obj;
        if (unknownFields().equals(conversationSettingInfo.unknownFields()) && Internal.equals(this.conversation_id, conversationSettingInfo.conversation_id) && Internal.equals(this.conversation_short_id, conversationSettingInfo.conversation_short_id) && Internal.equals(this.conversation_type, conversationSettingInfo.conversation_type) && Internal.equals(this.min_index, conversationSettingInfo.min_index) && Internal.equals(this.read_index, conversationSettingInfo.read_index) && Internal.equals(this.mute, conversationSettingInfo.mute) && Internal.equals(this.stick_on_top, conversationSettingInfo.stick_on_top) && Internal.equals(this.inbox_type, conversationSettingInfo.inbox_type) && this.ext.equals(conversationSettingInfo.ext) && Internal.equals(this.setting_version, conversationSettingInfo.setting_version) && Internal.equals(this.favorite, conversationSettingInfo.favorite) && Internal.equals(this.set_top_time, conversationSettingInfo.set_top_time) && Internal.equals(this.set_favorite_time, conversationSettingInfo.set_favorite_time) && Internal.equals(this.read_index_v2, conversationSettingInfo.read_index_v2) && Internal.equals(this.min_index_v2, conversationSettingInfo.min_index_v2) && Internal.equals(this.read_badge_count, conversationSettingInfo.read_badge_count) && this.mute_read_badge_count_infos.equals(conversationSettingInfo.mute_read_badge_count_infos) && Internal.equals(this.version, conversationSettingInfo.version) && Internal.equals(this.thread_read_badge_count_info, conversationSettingInfo.thread_read_badge_count_info) && Internal.equals(this.push_status, conversationSettingInfo.push_status) && Internal.equals(this.conv_unread_union, conversationSettingInfo.conv_unread_union) && this.ext_version.equals(conversationSettingInfo.ext_version) && Internal.equals(this.ext_full, conversationSettingInfo.ext_full)) {
            return true;
        }
        return false;
    }

    public ConversationSettingInfo(String str, Long l, Integer num, Long l2, Long l3, Integer num2, Integer num3, Integer num4, Map<String, String> map, Long l4, Integer num5, Long l5, Long l6, Long l7, Long l8, Integer num6, List<MuteReadBadgeCountInfo> list, Long l9, ThreadReadBadgeCountInfo threadReadBadgeCountInfo, Integer num7, ConvUnreadUnion convUnreadUnion, List<ExtVersion> list2, Boolean bool) {
        this(str, l, num, l2, l3, num2, num3, num4, map, l4, num5, l5, l6, l7, l8, num6, list, l9, threadReadBadgeCountInfo, num7, convUnreadUnion, list2, bool, ByteString.EMPTY);
    }

    public ConversationSettingInfo(String str, Long l, Integer num, Long l2, Long l3, Integer num2, Integer num3, Integer num4, Map<String, String> map, Long l4, Integer num5, Long l5, Long l6, Long l7, Long l8, Integer num6, List<MuteReadBadgeCountInfo> list, Long l9, ThreadReadBadgeCountInfo threadReadBadgeCountInfo, Integer num7, ConvUnreadUnion convUnreadUnion, List<ExtVersion> list2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.min_index = l2;
        this.read_index = l3;
        this.mute = num2;
        this.stick_on_top = num3;
        this.inbox_type = num4;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.setting_version = l4;
        this.favorite = num5;
        this.set_top_time = l5;
        this.set_favorite_time = l6;
        this.read_index_v2 = l7;
        this.min_index_v2 = l8;
        this.read_badge_count = num6;
        this.mute_read_badge_count_infos = Internal.immutableCopyOf("mute_read_badge_count_infos", list);
        this.version = l9;
        this.thread_read_badge_count_info = threadReadBadgeCountInfo;
        this.push_status = num7;
        this.conv_unread_union = convUnreadUnion;
        this.ext_version = Internal.immutableCopyOf("ext_version", list2);
        this.ext_full = bool;
    }
}
