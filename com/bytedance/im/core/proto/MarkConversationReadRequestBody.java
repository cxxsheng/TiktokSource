package com.bytedance.im.core.proto;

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
public final class MarkConversationReadRequestBody extends Message<MarkConversationReadRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conv_unread_count;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = 20)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteReadBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MuteReadBadgeCountInfo> mute_read_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer read_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long read_message_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long read_message_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long sub_conversation_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadReadBadgeCountInfo#ADAPTER", tag = 13)
    public final ThreadReadBadgeCountInfo thread_read_badge_count_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String ticket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long total_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Map<Integer, Long> total_unread_count_map;
    public static final ProtoAdapter<MarkConversationReadRequestBody> ADAPTER = new ProtoAdapter_MarkConversationReadRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_READ_MESSAGE_INDEX = 0L;
    public static final Long DEFAULT_CONV_UNREAD_COUNT = 0L;
    public static final Long DEFAULT_TOTAL_UNREAD_COUNT = 0L;
    public static final Long DEFAULT_READ_MESSAGE_INDEX_V2 = 0L;
    public static final Integer DEFAULT_READ_BADGE_COUNT = 0;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Long DEFAULT_SUB_CONVERSATION_SHORT_ID = 0L;

    public static final class ProtoAdapter_MarkConversationReadRequestBody extends ProtoAdapter<MarkConversationReadRequestBody> {
        public final ProtoAdapter<Map<Integer, Long>> total_unread_count_map;

        public ProtoAdapter_MarkConversationReadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkConversationReadRequestBody.class);
            this.total_unread_count_map = ProtoAdapter.newMapAdapter(ProtoAdapter.INT32, ProtoAdapter.INT64);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationReadRequestBody redact(MarkConversationReadRequestBody markConversationReadRequestBody) {
            Builder builderNewBuilder = markConversationReadRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.mute_read_badge_count_infos, MuteReadBadgeCountInfo.ADAPTER);
            ThreadReadBadgeCountInfo threadReadBadgeCountInfo = builderNewBuilder.thread_read_badge_count_info;
            if (threadReadBadgeCountInfo != null) {
                builderNewBuilder.thread_read_badge_count_info = ThreadReadBadgeCountInfo.ADAPTER.redact(threadReadBadgeCountInfo);
            }
            ConvUnreadUnion convUnreadUnion = builderNewBuilder.conv_unread_union;
            if (convUnreadUnion != null) {
                builderNewBuilder.conv_unread_union = ConvUnreadUnion.ADAPTER.redact(convUnreadUnion);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkConversationReadRequestBody markConversationReadRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, markConversationReadRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, markConversationReadRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, markConversationReadRequestBody.conversation_type) + protoAdapter2.encodedSizeWithTag(4, markConversationReadRequestBody.read_message_index) + protoAdapter2.encodedSizeWithTag(5, markConversationReadRequestBody.conv_unread_count) + protoAdapter2.encodedSizeWithTag(6, markConversationReadRequestBody.total_unread_count) + protoAdapter2.encodedSizeWithTag(7, markConversationReadRequestBody.read_message_index_v2) + protoAdapter3.encodedSizeWithTag(8, markConversationReadRequestBody.read_badge_count) + protoAdapter.encodedSizeWithTag(9, markConversationReadRequestBody.ticket) + protoAdapter2.encodedSizeWithTag(10, markConversationReadRequestBody.server_message_id) + MuteReadBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(11, markConversationReadRequestBody.mute_read_badge_count_infos) + protoAdapter2.encodedSizeWithTag(12, markConversationReadRequestBody.sub_conversation_short_id) + ThreadReadBadgeCountInfo.ADAPTER.encodedSizeWithTag(13, markConversationReadRequestBody.thread_read_badge_count_info) + this.total_unread_count_map.encodedSizeWithTag(14, markConversationReadRequestBody.total_unread_count_map) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(20, markConversationReadRequestBody.conv_unread_union) + markConversationReadRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationReadRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 20) {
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
                                builder.read_message_index(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 5:
                                builder.conv_unread_count(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 6:
                                builder.total_unread_count(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 7:
                                builder.read_message_index_v2(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 8:
                                builder.read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 9:
                                builder.ticket(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 10:
                                builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 11:
                                builder.mute_read_badge_count_infos.add(MuteReadBadgeCountInfo.ADAPTER.decode(protoReader));
                                break;
                            case 12:
                                builder.sub_conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 13:
                                builder.thread_read_badge_count_info(ThreadReadBadgeCountInfo.ADAPTER.decode(protoReader));
                                break;
                            case 14:
                                builder.total_unread_count_map.putAll(this.total_unread_count_map.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.conv_unread_union(ConvUnreadUnion.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkConversationReadRequestBody markConversationReadRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, markConversationReadRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, markConversationReadRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 3, markConversationReadRequestBody.conversation_type);
            protoAdapter2.encodeWithTag(protoWriter, 4, markConversationReadRequestBody.read_message_index);
            protoAdapter2.encodeWithTag(protoWriter, 5, markConversationReadRequestBody.conv_unread_count);
            protoAdapter2.encodeWithTag(protoWriter, 6, markConversationReadRequestBody.total_unread_count);
            protoAdapter2.encodeWithTag(protoWriter, 7, markConversationReadRequestBody.read_message_index_v2);
            protoAdapter3.encodeWithTag(protoWriter, 8, markConversationReadRequestBody.read_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 9, markConversationReadRequestBody.ticket);
            protoAdapter2.encodeWithTag(protoWriter, 10, markConversationReadRequestBody.server_message_id);
            MuteReadBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, markConversationReadRequestBody.mute_read_badge_count_infos);
            protoAdapter2.encodeWithTag(protoWriter, 12, markConversationReadRequestBody.sub_conversation_short_id);
            ThreadReadBadgeCountInfo.ADAPTER.encodeWithTag(protoWriter, 13, markConversationReadRequestBody.thread_read_badge_count_info);
            this.total_unread_count_map.encodeWithTag(protoWriter, 14, markConversationReadRequestBody.total_unread_count_map);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 20, markConversationReadRequestBody.conv_unread_union);
            protoWriter.writeBytes(markConversationReadRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkConversationReadRequestBody, Builder> {
        public Long conv_unread_count;
        public ConvUnreadUnion conv_unread_union;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Integer read_badge_count;
        public Long read_message_index;
        public Long read_message_index_v2;
        public Long server_message_id;
        public Long sub_conversation_short_id;
        public ThreadReadBadgeCountInfo thread_read_badge_count_info;
        public String ticket;
        public Long total_unread_count;
        public List<MuteReadBadgeCountInfo> mute_read_badge_count_infos = Internal.newMutableList();
        public Map<Integer, Long> total_unread_count_map = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public MarkConversationReadRequestBody build() {
            return new MarkConversationReadRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.read_message_index, this.conv_unread_count, this.total_unread_count, this.read_message_index_v2, this.read_badge_count, this.ticket, this.server_message_id, this.mute_read_badge_count_infos, this.sub_conversation_short_id, this.thread_read_badge_count_info, this.total_unread_count_map, this.conv_unread_union, buildUnknownFields());
        }

        public Builder conv_unread_count(Long l) {
            this.conv_unread_count = l;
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

        public Builder read_badge_count(Integer num) {
            this.read_badge_count = num;
            return this;
        }

        public Builder read_message_index(Long l) {
            this.read_message_index = l;
            return this;
        }

        public Builder read_message_index_v2(Long l) {
            this.read_message_index_v2 = l;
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

        public Builder thread_read_badge_count_info(ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
            this.thread_read_badge_count_info = threadReadBadgeCountInfo;
            return this;
        }

        public Builder ticket(String str) {
            this.ticket = str;
            return this;
        }

        public Builder total_unread_count(Long l) {
            this.total_unread_count = l;
            return this;
        }

        public Builder mute_read_badge_count_infos(List<MuteReadBadgeCountInfo> list) {
            Internal.checkElementsNotNull(list);
            this.mute_read_badge_count_infos = list;
            return this;
        }

        public Builder total_unread_count_map(Map<Integer, Long> map) {
            Internal.checkElementsNotNull(map);
            this.total_unread_count_map = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.read_message_index = this.read_message_index;
        builder.conv_unread_count = this.conv_unread_count;
        builder.total_unread_count = this.total_unread_count;
        builder.read_message_index_v2 = this.read_message_index_v2;
        builder.read_badge_count = this.read_badge_count;
        builder.ticket = this.ticket;
        builder.server_message_id = this.server_message_id;
        builder.mute_read_badge_count_infos = Internal.copyOf("mute_read_badge_count_infos", this.mute_read_badge_count_infos);
        builder.sub_conversation_short_id = this.sub_conversation_short_id;
        builder.thread_read_badge_count_info = this.thread_read_badge_count_info;
        builder.total_unread_count_map = Internal.copyOf("total_unread_count_map", this.total_unread_count_map);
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode13 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode14 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode13 + iHashCode) * 37;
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
            Long l2 = this.read_message_index;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.conv_unread_count;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l4 = this.total_unread_count;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l5 = this.read_message_index_v2;
            if (l5 != null) {
                iHashCode7 = l5.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Integer num2 = this.read_badge_count;
            if (num2 != null) {
                iHashCode8 = num2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            String str2 = this.ticket;
            if (str2 != null) {
                iHashCode9 = str2.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Long l6 = this.server_message_id;
            if (l6 != null) {
                iHashCode10 = l6.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int iHashCode15 = (((i10 + iHashCode10) * 37) + this.mute_read_badge_count_infos.hashCode()) * 37;
            Long l7 = this.sub_conversation_short_id;
            if (l7 != null) {
                iHashCode11 = l7.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (iHashCode15 + iHashCode11) * 37;
            ThreadReadBadgeCountInfo threadReadBadgeCountInfo = this.thread_read_badge_count_info;
            if (threadReadBadgeCountInfo != null) {
                iHashCode12 = threadReadBadgeCountInfo.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int iHashCode16 = (((i11 + iHashCode12) * 37) + this.total_unread_count_map.hashCode()) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode14 = convUnreadUnion.hashCode();
            }
            int i12 = iHashCode16 + iHashCode14;
            this.hashCode = i12;
            return i12;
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
        if (this.read_message_index != null) {
            sb.append(", read_message_index=");
            sb.append(this.read_message_index);
        }
        if (this.conv_unread_count != null) {
            sb.append(", conv_unread_count=");
            sb.append(this.conv_unread_count);
        }
        if (this.total_unread_count != null) {
            sb.append(", total_unread_count=");
            sb.append(this.total_unread_count);
        }
        if (this.read_message_index_v2 != null) {
            sb.append(", read_message_index_v2=");
            sb.append(this.read_message_index_v2);
        }
        if (this.read_badge_count != null) {
            sb.append(", read_badge_count=");
            sb.append(this.read_badge_count);
        }
        if (this.ticket != null) {
            sb.append(", ticket=");
            sb.append(this.ticket);
        }
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (!this.mute_read_badge_count_infos.isEmpty()) {
            sb.append(", mute_read_badge_count_infos=");
            sb.append(this.mute_read_badge_count_infos);
        }
        if (this.sub_conversation_short_id != null) {
            sb.append(", sub_conversation_short_id=");
            sb.append(this.sub_conversation_short_id);
        }
        if (this.thread_read_badge_count_info != null) {
            sb.append(", thread_read_badge_count_info=");
            sb.append(this.thread_read_badge_count_info);
        }
        if (!this.total_unread_count_map.isEmpty()) {
            sb.append(", total_unread_count_map=");
            sb.append(this.total_unread_count_map);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        sb.replace(0, 2, "MarkConversationReadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkConversationReadRequestBody)) {
            return false;
        }
        MarkConversationReadRequestBody markConversationReadRequestBody = (MarkConversationReadRequestBody) obj;
        if (unknownFields().equals(markConversationReadRequestBody.unknownFields()) && Internal.equals(this.conversation_id, markConversationReadRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, markConversationReadRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, markConversationReadRequestBody.conversation_type) && Internal.equals(this.read_message_index, markConversationReadRequestBody.read_message_index) && Internal.equals(this.conv_unread_count, markConversationReadRequestBody.conv_unread_count) && Internal.equals(this.total_unread_count, markConversationReadRequestBody.total_unread_count) && Internal.equals(this.read_message_index_v2, markConversationReadRequestBody.read_message_index_v2) && Internal.equals(this.read_badge_count, markConversationReadRequestBody.read_badge_count) && Internal.equals(this.ticket, markConversationReadRequestBody.ticket) && Internal.equals(this.server_message_id, markConversationReadRequestBody.server_message_id) && this.mute_read_badge_count_infos.equals(markConversationReadRequestBody.mute_read_badge_count_infos) && Internal.equals(this.sub_conversation_short_id, markConversationReadRequestBody.sub_conversation_short_id) && Internal.equals(this.thread_read_badge_count_info, markConversationReadRequestBody.thread_read_badge_count_info) && this.total_unread_count_map.equals(markConversationReadRequestBody.total_unread_count_map) && Internal.equals(this.conv_unread_union, markConversationReadRequestBody.conv_unread_union)) {
            return true;
        }
        return false;
    }

    public MarkConversationReadRequestBody(String str, Long l, Integer num, Long l2, Long l3, Long l4, Long l5, Integer num2, String str2, Long l6, List<MuteReadBadgeCountInfo> list, Long l7, ThreadReadBadgeCountInfo threadReadBadgeCountInfo, Map<Integer, Long> map, ConvUnreadUnion convUnreadUnion) {
        this(str, l, num, l2, l3, l4, l5, num2, str2, l6, list, l7, threadReadBadgeCountInfo, map, convUnreadUnion, ByteString.EMPTY);
    }

    public MarkConversationReadRequestBody(String str, Long l, Integer num, Long l2, Long l3, Long l4, Long l5, Integer num2, String str2, Long l6, List<MuteReadBadgeCountInfo> list, Long l7, ThreadReadBadgeCountInfo threadReadBadgeCountInfo, Map<Integer, Long> map, ConvUnreadUnion convUnreadUnion, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.read_message_index = l2;
        this.conv_unread_count = l3;
        this.total_unread_count = l4;
        this.read_message_index_v2 = l5;
        this.read_badge_count = num2;
        this.ticket = str2;
        this.server_message_id = l6;
        this.mute_read_badge_count_infos = Internal.immutableCopyOf("mute_read_badge_count_infos", list);
        this.sub_conversation_short_id = l7;
        this.thread_read_badge_count_info = threadReadBadgeCountInfo;
        this.total_unread_count_map = Internal.immutableCopyOf("total_unread_count_map", map);
        this.conv_unread_union = convUnreadUnion;
    }
}
