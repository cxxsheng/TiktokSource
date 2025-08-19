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
public final class DeleteConversationRequestBody extends Message<DeleteConversationRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer badge_count;

    @WireField(adapter = "com.bytedance.im.core.proto.ConvUnreadUnion#ADAPTER", tag = 20)
    public final ConvUnreadUnion conv_unread_union;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public final Integer delete_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long last_message_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long last_message_index_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<MuteBadgeCountInfo> mute_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer total_thread_important_badge_count;
    public static final ProtoAdapter<DeleteConversationRequestBody> ADAPTER = new ProtoAdapter_DeleteConversationRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_LAST_MESSAGE_INDEX = 0L;
    public static final Long DEFAULT_LAST_MESSAGE_INDEX_V2 = 0L;
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_TOTAL_THREAD_IMPORTANT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_DELETE_ACTION = 0;

    public static final class ProtoAdapter_DeleteConversationRequestBody extends ProtoAdapter<DeleteConversationRequestBody> {
        public ProtoAdapter_DeleteConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, DeleteConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DeleteConversationRequestBody redact(DeleteConversationRequestBody deleteConversationRequestBody) {
            Builder builderNewBuilder = deleteConversationRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.mute_badge_count_infos, MuteBadgeCountInfo.ADAPTER);
            ConvUnreadUnion convUnreadUnion = builderNewBuilder.conv_unread_union;
            if (convUnreadUnion != null) {
                builderNewBuilder.conv_unread_union = ConvUnreadUnion.ADAPTER.redact(convUnreadUnion);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DeleteConversationRequestBody deleteConversationRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, deleteConversationRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, deleteConversationRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, deleteConversationRequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(4, deleteConversationRequestBody.last_message_index) + protoAdapter.encodedSizeWithTag(5, deleteConversationRequestBody.last_message_index_v2) + protoAdapter2.encodedSizeWithTag(6, deleteConversationRequestBody.badge_count) + MuteBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(7, deleteConversationRequestBody.mute_badge_count_infos) + protoAdapter2.encodedSizeWithTag(8, deleteConversationRequestBody.total_thread_important_badge_count) + protoAdapter2.encodedSizeWithTag(18, deleteConversationRequestBody.delete_action) + ConvUnreadUnion.ADAPTER.encodedSizeWithTag(20, deleteConversationRequestBody.conv_unread_union) + deleteConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DeleteConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 18) {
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
                                    builder.last_message_index(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 5:
                                    builder.last_message_index_v2(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 6:
                                    builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 7:
                                    builder.mute_badge_count_infos.add(MuteBadgeCountInfo.ADAPTER.decode(protoReader));
                                    break;
                                case 8:
                                    builder.total_thread_important_badge_count(ProtoAdapter.INT32.decode(protoReader));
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
                        builder.delete_action(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DeleteConversationRequestBody deleteConversationRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, deleteConversationRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, deleteConversationRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, deleteConversationRequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, deleteConversationRequestBody.last_message_index);
            protoAdapter.encodeWithTag(protoWriter, 5, deleteConversationRequestBody.last_message_index_v2);
            protoAdapter2.encodeWithTag(protoWriter, 6, deleteConversationRequestBody.badge_count);
            MuteBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, deleteConversationRequestBody.mute_badge_count_infos);
            protoAdapter2.encodeWithTag(protoWriter, 8, deleteConversationRequestBody.total_thread_important_badge_count);
            protoAdapter2.encodeWithTag(protoWriter, 18, deleteConversationRequestBody.delete_action);
            ConvUnreadUnion.ADAPTER.encodeWithTag(protoWriter, 20, deleteConversationRequestBody.conv_unread_union);
            protoWriter.writeBytes(deleteConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DeleteConversationRequestBody, Builder> {
        public Integer badge_count;
        public ConvUnreadUnion conv_unread_union;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Integer delete_action;
        public Long last_message_index;
        public Long last_message_index_v2;
        public List<MuteBadgeCountInfo> mute_badge_count_infos = Internal.newMutableList();
        public Integer total_thread_important_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public DeleteConversationRequestBody build() {
            return new DeleteConversationRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.last_message_index, this.last_message_index_v2, this.badge_count, this.mute_badge_count_infos, this.total_thread_important_badge_count, this.delete_action, this.conv_unread_union, buildUnknownFields());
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

        public Builder delete_action(Integer num) {
            this.delete_action = num;
            return this;
        }

        public Builder last_message_index(Long l) {
            this.last_message_index = l;
            return this;
        }

        public Builder last_message_index_v2(Long l) {
            this.last_message_index_v2 = l;
            return this;
        }

        public Builder total_thread_important_badge_count(Integer num) {
            this.total_thread_important_badge_count = num;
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
        builder.last_message_index = this.last_message_index;
        builder.last_message_index_v2 = this.last_message_index_v2;
        builder.badge_count = this.badge_count;
        builder.mute_badge_count_infos = Internal.copyOf("mute_badge_count_infos", this.mute_badge_count_infos);
        builder.total_thread_important_badge_count = this.total_thread_important_badge_count;
        builder.delete_action = this.delete_action;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode9 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode10 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode9 + iHashCode) * 37;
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
            Long l2 = this.last_message_index;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.last_message_index_v2;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.badge_count;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int iHashCode11 = (((i6 + iHashCode6) * 37) + this.mute_badge_count_infos.hashCode()) * 37;
            Integer num3 = this.total_thread_important_badge_count;
            if (num3 != null) {
                iHashCode7 = num3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (iHashCode11 + iHashCode7) * 37;
            Integer num4 = this.delete_action;
            if (num4 != null) {
                iHashCode8 = num4.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i8 = (i7 + iHashCode8) * 37;
            ConvUnreadUnion convUnreadUnion = this.conv_unread_union;
            if (convUnreadUnion != null) {
                iHashCode10 = convUnreadUnion.hashCode();
            }
            int i9 = i8 + iHashCode10;
            this.hashCode = i9;
            return i9;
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
        if (this.last_message_index != null) {
            sb.append(", last_message_index=");
            sb.append(this.last_message_index);
        }
        if (this.last_message_index_v2 != null) {
            sb.append(", last_message_index_v2=");
            sb.append(this.last_message_index_v2);
        }
        if (this.badge_count != null) {
            sb.append(", badge_count=");
            sb.append(this.badge_count);
        }
        if (!this.mute_badge_count_infos.isEmpty()) {
            sb.append(", mute_badge_count_infos=");
            sb.append(this.mute_badge_count_infos);
        }
        if (this.total_thread_important_badge_count != null) {
            sb.append(", total_thread_important_badge_count=");
            sb.append(this.total_thread_important_badge_count);
        }
        if (this.delete_action != null) {
            sb.append(", delete_action=");
            sb.append(this.delete_action);
        }
        if (this.conv_unread_union != null) {
            sb.append(", conv_unread_union=");
            sb.append(this.conv_unread_union);
        }
        sb.replace(0, 2, "DeleteConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeleteConversationRequestBody)) {
            return false;
        }
        DeleteConversationRequestBody deleteConversationRequestBody = (DeleteConversationRequestBody) obj;
        if (unknownFields().equals(deleteConversationRequestBody.unknownFields()) && Internal.equals(this.conversation_id, deleteConversationRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, deleteConversationRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, deleteConversationRequestBody.conversation_type) && Internal.equals(this.last_message_index, deleteConversationRequestBody.last_message_index) && Internal.equals(this.last_message_index_v2, deleteConversationRequestBody.last_message_index_v2) && Internal.equals(this.badge_count, deleteConversationRequestBody.badge_count) && this.mute_badge_count_infos.equals(deleteConversationRequestBody.mute_badge_count_infos) && Internal.equals(this.total_thread_important_badge_count, deleteConversationRequestBody.total_thread_important_badge_count) && Internal.equals(this.delete_action, deleteConversationRequestBody.delete_action) && Internal.equals(this.conv_unread_union, deleteConversationRequestBody.conv_unread_union)) {
            return true;
        }
        return false;
    }

    public DeleteConversationRequestBody(String str, Long l, Integer num, Long l2, Long l3, Integer num2, List<MuteBadgeCountInfo> list, Integer num3, Integer num4, ConvUnreadUnion convUnreadUnion) {
        this(str, l, num, l2, l3, num2, list, num3, num4, convUnreadUnion, ByteString.EMPTY);
    }

    public DeleteConversationRequestBody(String str, Long l, Integer num, Long l2, Long l3, Integer num2, List<MuteBadgeCountInfo> list, Integer num3, Integer num4, ConvUnreadUnion convUnreadUnion, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.last_message_index = l2;
        this.last_message_index_v2 = l3;
        this.badge_count = num2;
        this.mute_badge_count_infos = Internal.immutableCopyOf("mute_badge_count_infos", list);
        this.total_thread_important_badge_count = num3;
        this.delete_action = num4;
        this.conv_unread_union = convUnreadUnion;
    }
}
