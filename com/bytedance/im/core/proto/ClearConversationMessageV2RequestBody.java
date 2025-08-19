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
public final class ClearConversationMessageV2RequestBody extends Message<ClearConversationMessageV2RequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long last_message_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long last_message_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long last_message_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer last_msg_badge_count;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteBadgeCountInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<MuteBadgeCountInfo> mute_badge_count_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer total_thread_important_badge_count;
    public static final ProtoAdapter<ClearConversationMessageV2RequestBody> ADAPTER = new ProtoAdapter_ClearConversationMessageV2RequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_LAST_MESSAGE_INDEX = 0L;
    public static final Long DEFAULT_LAST_MESSAGE_INDEX_V2 = 0L;
    public static final Integer DEFAULT_LAST_MSG_BADGE_COUNT = 0;
    public static final Long DEFAULT_LAST_MESSAGE_TIME = 0L;
    public static final Integer DEFAULT_TOTAL_THREAD_IMPORTANT_BADGE_COUNT = 0;

    public static final class ProtoAdapter_ClearConversationMessageV2RequestBody extends ProtoAdapter<ClearConversationMessageV2RequestBody> {
        public ProtoAdapter_ClearConversationMessageV2RequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClearConversationMessageV2RequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationMessageV2RequestBody redact(ClearConversationMessageV2RequestBody clearConversationMessageV2RequestBody) {
            Builder builderNewBuilder = clearConversationMessageV2RequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.mute_badge_count_infos, MuteBadgeCountInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClearConversationMessageV2RequestBody clearConversationMessageV2RequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, clearConversationMessageV2RequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, clearConversationMessageV2RequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, clearConversationMessageV2RequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(4, clearConversationMessageV2RequestBody.last_message_index) + protoAdapter.encodedSizeWithTag(5, clearConversationMessageV2RequestBody.last_message_index_v2) + protoAdapter2.encodedSizeWithTag(6, clearConversationMessageV2RequestBody.last_msg_badge_count) + MuteBadgeCountInfo.ADAPTER.asRepeated().encodedSizeWithTag(7, clearConversationMessageV2RequestBody.mute_badge_count_infos) + protoAdapter.encodedSizeWithTag(8, clearConversationMessageV2RequestBody.last_message_time) + protoAdapter2.encodedSizeWithTag(9, clearConversationMessageV2RequestBody.total_thread_important_badge_count) + clearConversationMessageV2RequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationMessageV2RequestBody decode(ProtoReader protoReader) {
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
                            builder.last_message_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.last_message_index_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.last_msg_badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.mute_badge_count_infos.add(MuteBadgeCountInfo.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.last_message_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.total_thread_important_badge_count(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ClearConversationMessageV2RequestBody clearConversationMessageV2RequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, clearConversationMessageV2RequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, clearConversationMessageV2RequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, clearConversationMessageV2RequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, clearConversationMessageV2RequestBody.last_message_index);
            protoAdapter.encodeWithTag(protoWriter, 5, clearConversationMessageV2RequestBody.last_message_index_v2);
            protoAdapter2.encodeWithTag(protoWriter, 6, clearConversationMessageV2RequestBody.last_msg_badge_count);
            MuteBadgeCountInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, clearConversationMessageV2RequestBody.mute_badge_count_infos);
            protoAdapter.encodeWithTag(protoWriter, 8, clearConversationMessageV2RequestBody.last_message_time);
            protoAdapter2.encodeWithTag(protoWriter, 9, clearConversationMessageV2RequestBody.total_thread_important_badge_count);
            protoWriter.writeBytes(clearConversationMessageV2RequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClearConversationMessageV2RequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long last_message_index;
        public Long last_message_index_v2;
        public Long last_message_time;
        public Integer last_msg_badge_count;
        public List<MuteBadgeCountInfo> mute_badge_count_infos = Internal.newMutableList();
        public Integer total_thread_important_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public ClearConversationMessageV2RequestBody build() {
            return new ClearConversationMessageV2RequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.last_message_index, this.last_message_index_v2, this.last_msg_badge_count, this.mute_badge_count_infos, this.last_message_time, this.total_thread_important_badge_count, buildUnknownFields());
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

        public Builder last_message_index(Long l) {
            this.last_message_index = l;
            return this;
        }

        public Builder last_message_index_v2(Long l) {
            this.last_message_index_v2 = l;
            return this;
        }

        public Builder last_message_time(Long l) {
            this.last_message_time = l;
            return this;
        }

        public Builder last_msg_badge_count(Integer num) {
            this.last_msg_badge_count = num;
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
        builder.last_msg_badge_count = this.last_msg_badge_count;
        builder.mute_badge_count_infos = Internal.copyOf("mute_badge_count_infos", this.mute_badge_count_infos);
        builder.last_message_time = this.last_message_time;
        builder.total_thread_important_badge_count = this.total_thread_important_badge_count;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode8 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode9 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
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
            Integer num2 = this.last_msg_badge_count;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int iHashCode10 = (((i6 + iHashCode6) * 37) + this.mute_badge_count_infos.hashCode()) * 37;
            Long l4 = this.last_message_time;
            if (l4 != null) {
                iHashCode7 = l4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (iHashCode10 + iHashCode7) * 37;
            Integer num3 = this.total_thread_important_badge_count;
            if (num3 != null) {
                iHashCode9 = num3.hashCode();
            }
            int i8 = i7 + iHashCode9;
            this.hashCode = i8;
            return i8;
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
        if (this.last_msg_badge_count != null) {
            sb.append(", last_msg_badge_count=");
            sb.append(this.last_msg_badge_count);
        }
        if (!this.mute_badge_count_infos.isEmpty()) {
            sb.append(", mute_badge_count_infos=");
            sb.append(this.mute_badge_count_infos);
        }
        if (this.last_message_time != null) {
            sb.append(", last_message_time=");
            sb.append(this.last_message_time);
        }
        if (this.total_thread_important_badge_count != null) {
            sb.append(", total_thread_important_badge_count=");
            sb.append(this.total_thread_important_badge_count);
        }
        sb.replace(0, 2, "ClearConversationMessageV2RequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClearConversationMessageV2RequestBody)) {
            return false;
        }
        ClearConversationMessageV2RequestBody clearConversationMessageV2RequestBody = (ClearConversationMessageV2RequestBody) obj;
        if (unknownFields().equals(clearConversationMessageV2RequestBody.unknownFields()) && Internal.equals(this.conversation_id, clearConversationMessageV2RequestBody.conversation_id) && Internal.equals(this.conversation_short_id, clearConversationMessageV2RequestBody.conversation_short_id) && Internal.equals(this.conversation_type, clearConversationMessageV2RequestBody.conversation_type) && Internal.equals(this.last_message_index, clearConversationMessageV2RequestBody.last_message_index) && Internal.equals(this.last_message_index_v2, clearConversationMessageV2RequestBody.last_message_index_v2) && Internal.equals(this.last_msg_badge_count, clearConversationMessageV2RequestBody.last_msg_badge_count) && this.mute_badge_count_infos.equals(clearConversationMessageV2RequestBody.mute_badge_count_infos) && Internal.equals(this.last_message_time, clearConversationMessageV2RequestBody.last_message_time) && Internal.equals(this.total_thread_important_badge_count, clearConversationMessageV2RequestBody.total_thread_important_badge_count)) {
            return true;
        }
        return false;
    }

    public ClearConversationMessageV2RequestBody(String str, Long l, Integer num, Long l2, Long l3, Integer num2, List<MuteBadgeCountInfo> list, Long l4, Integer num3) {
        this(str, l, num, l2, l3, num2, list, l4, num3, ByteString.EMPTY);
    }

    public ClearConversationMessageV2RequestBody(String str, Long l, Integer num, Long l2, Long l3, Integer num2, List<MuteBadgeCountInfo> list, Long l4, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.last_message_index = l2;
        this.last_message_index_v2 = l3;
        this.last_msg_badge_count = num2;
        this.mute_badge_count_infos = Internal.immutableCopyOf("mute_badge_count_infos", list);
        this.last_message_time = l4;
        this.total_thread_important_badge_count = num3;
    }
}
