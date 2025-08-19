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
public final class ConversationReadInfo extends Message<ConversationReadInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String ConversationId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long ConversationShortId;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = 10)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteReadBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<MuteReadBadgeCountInfo> mute_read_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long read_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long read_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long read_index_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.ThreadReadBadgeCountInfo#ADAPTER", tag = 7)
    public final ThreadReadBadgeCountInfo thread_read_badge_count_info;
    public static final ProtoAdapter<ConversationReadInfo> ADAPTER = new ProtoAdapter_ConversationReadInfo();
    public static final Long DEFAULT_READ_INDEX = 0L;
    public static final Long DEFAULT_READ_BADGE_COUNT = 0L;
    public static final Long DEFAULT_READ_INDEX_V2 = 0L;
    public static final Long DEFAULT_CONVERSATIONSHORTID = 0L;

    public static final class ProtoAdapter_ConversationReadInfo extends ProtoAdapter<ConversationReadInfo> {
        public ProtoAdapter_ConversationReadInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationReadInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationReadInfo redact(ConversationReadInfo conversationReadInfo) {
            Builder builderNewBuilder = conversationReadInfo.newBuilder();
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
        public int encodedSize(ConversationReadInfo conversationReadInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, conversationReadInfo.read_index) + protoAdapter.encodedSizeWithTag(2, conversationReadInfo.read_badge_count) + protoAdapter.encodedSizeWithTag(3, conversationReadInfo.read_index_v2) + protoAdapter.encodedSizeWithTag(4, conversationReadInfo.ConversationShortId) + ProtoAdapter.STRING.encodedSizeWithTag(5, conversationReadInfo.ConversationId) + MuteReadBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(6, conversationReadInfo.mute_read_badge_count_infos) + ThreadReadBadgeCountInfo.ADAPTER.encodedSizeWithTag(7, conversationReadInfo.thread_read_badge_count_info) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(10, conversationReadInfo.conv_unread_union) + conversationReadInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationReadInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 10) {
                        switch (iNextTag) {
                            case 1:
                                builder.read_index(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 2:
                                builder.read_badge_count(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 3:
                                builder.read_index_v2(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 4:
                                builder.ConversationShortId(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 5:
                                builder.ConversationId(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 6:
                                builder.mute_read_badge_count_infos.add(MuteReadBadgeCountInfo.ADAPTER.decode(protoReader));
                                break;
                            case 7:
                                builder.thread_read_badge_count_info(ThreadReadBadgeCountInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationReadInfo conversationReadInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationReadInfo.read_index);
            protoAdapter.encodeWithTag(protoWriter, 2, conversationReadInfo.read_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 3, conversationReadInfo.read_index_v2);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationReadInfo.ConversationShortId);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, conversationReadInfo.ConversationId);
            MuteReadBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, conversationReadInfo.mute_read_badge_count_infos);
            ThreadReadBadgeCountInfo.ADAPTER.encodeWithTag(protoWriter, 7, conversationReadInfo.thread_read_badge_count_info);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 10, conversationReadInfo.conv_unread_union);
            protoWriter.writeBytes(conversationReadInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.read_index = this.read_index;
        builder.read_badge_count = this.read_badge_count;
        builder.read_index_v2 = this.read_index_v2;
        builder.ConversationShortId = this.ConversationShortId;
        builder.ConversationId = this.ConversationId;
        builder.mute_read_badge_count_infos = Internal.copyOf("mute_read_badge_count_infos", this.mute_read_badge_count_infos);
        builder.thread_read_badge_count_info = this.thread_read_badge_count_info;
        builder.conv_unread_union = this.conv_unread_union;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationReadInfo, Builder> {
        public String ConversationId;
        public Long ConversationShortId;
        public ConvUnreadUnion conv_unread_union;
        public List<MuteReadBadgeCountInfo> mute_read_badge_count_infos = Internal.newMutableList();
        public Long read_badge_count;
        public Long read_index;
        public Long read_index_v2;
        public ThreadReadBadgeCountInfo thread_read_badge_count_info;

        @Override // com.squareup.wire.Message.Builder
        public ConversationReadInfo build() {
            Long l = this.read_index;
            if (l != null && this.read_badge_count != null && this.read_index_v2 != null && this.ConversationShortId != null) {
                return new ConversationReadInfo(this.read_index, this.read_badge_count, this.read_index_v2, this.ConversationShortId, this.ConversationId, this.mute_read_badge_count_infos, this.thread_read_badge_count_info, this.conv_unread_union, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "read_index", this.read_badge_count, "read_badge_count", this.read_index_v2, "read_index_v2", this.ConversationShortId, "ConversationShortId");
        }

        public Builder ConversationId(String str) {
            this.ConversationId = str;
            return this;
        }

        public Builder ConversationShortId(Long l) {
            this.ConversationShortId = l;
            return this;
        }

        public Builder conv_unread_union(ConvUnreadUnion convUnreadUnion) {
            this.conv_unread_union = convUnreadUnion;
            return this;
        }

        public Builder read_badge_count(Long l) {
            this.read_badge_count = l;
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

        public Builder thread_read_badge_count_info(ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
            this.thread_read_badge_count_info = threadReadBadgeCountInfo;
            return this;
        }

        public Builder mute_read_badge_count_infos(List<MuteReadBadgeCountInfo> list) {
            Internal.checkElementsNotNull(list);
            this.mute_read_badge_count_infos = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((((((((unknownFields().hashCode() * 37) + this.read_index.hashCode()) * 37) + this.read_badge_count.hashCode()) * 37) + this.read_index_v2.hashCode()) * 37) + this.ConversationShortId.hashCode()) * 37;
            String str = this.ConversationId;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode5 = (((iHashCode3 + iHashCode) * 37) + this.mute_read_badge_count_infos.hashCode()) * 37;
            ThreadReadBadgeCountInfo threadReadBadgeCountInfo = this.thread_read_badge_count_info;
            if (threadReadBadgeCountInfo != null) {
                iHashCode2 = threadReadBadgeCountInfo.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode5 + iHashCode2) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode4 = convUnreadUnion.hashCode();
            }
            int i3 = i2 + iHashCode4;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", read_index=");
        sb.append(this.read_index);
        sb.append(", read_badge_count=");
        sb.append(this.read_badge_count);
        sb.append(", read_index_v2=");
        sb.append(this.read_index_v2);
        sb.append(", ConversationShortId=");
        sb.append(this.ConversationShortId);
        if (this.ConversationId != null) {
            sb.append(", ConversationId=");
            sb.append(this.ConversationId);
        }
        if (!this.mute_read_badge_count_infos.isEmpty()) {
            sb.append(", mute_read_badge_count_infos=");
            sb.append(this.mute_read_badge_count_infos);
        }
        if (this.thread_read_badge_count_info != null) {
            sb.append(", thread_read_badge_count_info=");
            sb.append(this.thread_read_badge_count_info);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        sb.replace(0, 2, "ConversationReadInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationReadInfo)) {
            return false;
        }
        ConversationReadInfo conversationReadInfo = (ConversationReadInfo) obj;
        if (unknownFields().equals(conversationReadInfo.unknownFields()) && this.read_index.equals(conversationReadInfo.read_index) && this.read_badge_count.equals(conversationReadInfo.read_badge_count) && this.read_index_v2.equals(conversationReadInfo.read_index_v2) && this.ConversationShortId.equals(conversationReadInfo.ConversationShortId) && Internal.equals(this.ConversationId, conversationReadInfo.ConversationId) && this.mute_read_badge_count_infos.equals(conversationReadInfo.mute_read_badge_count_infos) && Internal.equals(this.thread_read_badge_count_info, conversationReadInfo.thread_read_badge_count_info) && Internal.equals(this.conv_unread_union, conversationReadInfo.conv_unread_union)) {
            return true;
        }
        return false;
    }

    public ConversationReadInfo(Long l, Long l2, Long l3, Long l4, String str, List<MuteReadBadgeCountInfo> list, ThreadReadBadgeCountInfo threadReadBadgeCountInfo, ConvUnreadUnion convUnreadUnion) {
        this(l, l2, l3, l4, str, list, threadReadBadgeCountInfo, convUnreadUnion, ByteString.EMPTY);
    }

    public ConversationReadInfo(Long l, Long l2, Long l3, Long l4, String str, List<MuteReadBadgeCountInfo> list, ThreadReadBadgeCountInfo threadReadBadgeCountInfo, ConvUnreadUnion convUnreadUnion, ByteString byteString) {
        super(ADAPTER, byteString);
        this.read_index = l;
        this.read_badge_count = l2;
        this.read_index_v2 = l3;
        this.ConversationShortId = l4;
        this.ConversationId = str;
        this.mute_read_badge_count_infos = Internal.immutableCopyOf("mute_read_badge_count_infos", list);
        this.thread_read_badge_count_info = threadReadBadgeCountInfo;
        this.conv_unread_union = convUnreadUnion;
    }
}
