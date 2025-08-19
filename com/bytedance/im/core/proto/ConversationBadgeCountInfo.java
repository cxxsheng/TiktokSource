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
public final class ConversationBadgeCountInfo extends Message<ConversationBadgeCountInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public final Integer badge_count;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = 6)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long conversation_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<MuteBadgeCountInfo> mute_badge_count_infos;
    public static final ProtoAdapter<ConversationBadgeCountInfo> ADAPTER = new ProtoAdapter_ConversationBadgeCountInfo();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Long DEFAULT_CONVERSATION_INDEX_V2 = 0L;

    public static final class ProtoAdapter_ConversationBadgeCountInfo extends ProtoAdapter<ConversationBadgeCountInfo> {
        public ProtoAdapter_ConversationBadgeCountInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationBadgeCountInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationBadgeCountInfo redact(ConversationBadgeCountInfo conversationBadgeCountInfo) {
            Builder builderNewBuilder = conversationBadgeCountInfo.newBuilder();
            Internal.redactElements(builderNewBuilder.mute_badge_count_infos, MuteBadgeCountInfo.ADAPTER);
            ConvUnreadUnion convUnreadUnion = builderNewBuilder.conv_unread_union;
            if (convUnreadUnion != null) {
                builderNewBuilder.conv_unread_union = ConvUnreadUnion.ADAPTER.redact(convUnreadUnion);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationBadgeCountInfo conversationBadgeCountInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, conversationBadgeCountInfo.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, conversationBadgeCountInfo.badge_count) + protoAdapter.encodedSizeWithTag(3, conversationBadgeCountInfo.conversation_index_v2) + ProtoAdapter.STRING.encodedSizeWithTag(4, conversationBadgeCountInfo.conversation_id) + MuteBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(5, conversationBadgeCountInfo.mute_badge_count_infos) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(6, conversationBadgeCountInfo.conv_unread_union) + conversationBadgeCountInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationBadgeCountInfo decode(ProtoReader protoReader) {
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
                            builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_index_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.mute_badge_count_infos.add(MuteBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.conv_unread_union(ConvUnreadUnion.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationBadgeCountInfo conversationBadgeCountInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationBadgeCountInfo.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, conversationBadgeCountInfo.badge_count);
            protoAdapter.encodeWithTag(protoWriter, 3, conversationBadgeCountInfo.conversation_index_v2);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, conversationBadgeCountInfo.conversation_id);
            MuteBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, conversationBadgeCountInfo.mute_badge_count_infos);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 6, conversationBadgeCountInfo.conv_unread_union);
            protoWriter.writeBytes(conversationBadgeCountInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.badge_count = this.badge_count;
        builder.conversation_index_v2 = this.conversation_index_v2;
        builder.conversation_id = this.conversation_id;
        builder.mute_badge_count_infos = Internal.copyOf("mute_badge_count_infos", this.mute_badge_count_infos);
        builder.conv_unread_union = this.conv_unread_union;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationBadgeCountInfo, Builder> {
        public Integer badge_count;
        public ConvUnreadUnion conv_unread_union;
        public String conversation_id;
        public Long conversation_index_v2;
        public Long conversation_short_id;
        public List<MuteBadgeCountInfo> mute_badge_count_infos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationBadgeCountInfo build() {
            Long l = this.conversation_short_id;
            if (l != null && this.badge_count != null && this.conversation_index_v2 != null && this.conversation_id != null) {
                return new ConversationBadgeCountInfo(this.conversation_short_id, this.badge_count, this.conversation_index_v2, this.conversation_id, this.mute_badge_count_infos, this.conv_unread_union, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.badge_count, "badge_count", this.conversation_index_v2, "conversation_index_v2", this.conversation_id, "conversation_id");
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

        public Builder conversation_index_v2(Long l) {
            this.conversation_index_v2 = l;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((((((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.badge_count.hashCode()) * 37) + this.conversation_index_v2.hashCode()) * 37) + this.conversation_id.hashCode()) * 37) + this.mute_badge_count_infos.hashCode()) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode = convUnreadUnion.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.append(", badge_count=");
        sb.append(this.badge_count);
        sb.append(", conversation_index_v2=");
        sb.append(this.conversation_index_v2);
        sb.append(", conversation_id=");
        sb.append(this.conversation_id);
        if (!this.mute_badge_count_infos.isEmpty()) {
            sb.append(", mute_badge_count_infos=");
            sb.append(this.mute_badge_count_infos);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        sb.replace(0, 2, "ConversationBadgeCountInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationBadgeCountInfo)) {
            return false;
        }
        ConversationBadgeCountInfo conversationBadgeCountInfo = (ConversationBadgeCountInfo) obj;
        if (unknownFields().equals(conversationBadgeCountInfo.unknownFields()) && this.conversation_short_id.equals(conversationBadgeCountInfo.conversation_short_id) && this.badge_count.equals(conversationBadgeCountInfo.badge_count) && this.conversation_index_v2.equals(conversationBadgeCountInfo.conversation_index_v2) && this.conversation_id.equals(conversationBadgeCountInfo.conversation_id) && this.mute_badge_count_infos.equals(conversationBadgeCountInfo.mute_badge_count_infos) && Internal.equals(this.conv_unread_union, conversationBadgeCountInfo.conv_unread_union)) {
            return true;
        }
        return false;
    }

    public ConversationBadgeCountInfo(Long l, Integer num, Long l2, String str, List<MuteBadgeCountInfo> list, ConvUnreadUnion convUnreadUnion) {
        this(l, num, l2, str, list, convUnreadUnion, ByteString.EMPTY);
    }

    public ConversationBadgeCountInfo(Long l, Integer num, Long l2, String str, List<MuteBadgeCountInfo> list, ConvUnreadUnion convUnreadUnion, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.badge_count = num;
        this.conversation_index_v2 = l2;
        this.conversation_id = str;
        this.mute_badge_count_infos = Internal.immutableCopyOf("mute_badge_count_infos", list);
        this.conv_unread_union = convUnreadUnion;
    }
}
