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
public final class GetMessagesCheckInfoInConversationResponseBody extends Message<GetMessagesCheckInfoInConversationResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cursor_reverse_next;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 15)
    public final List<Long> index_v2_list;

    @WireField(adapter = "com.bytedance.im.core.proto.MessagesCheckInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessagesCheckInfo> msgs_checkinfo_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer real_msg_total_count;
    public static final ProtoAdapter<GetMessagesCheckInfoInConversationResponseBody> ADAPTER = new ProtoAdapter_GetMessagesCheckInfoInConversationResponseBody();
    public static final Integer DEFAULT_REAL_MSG_TOTAL_COUNT = 0;
    public static final Long DEFAULT_CURSOR_REVERSE_NEXT = 0L;

    public static final class ProtoAdapter_GetMessagesCheckInfoInConversationResponseBody extends ProtoAdapter<GetMessagesCheckInfoInConversationResponseBody> {
        public ProtoAdapter_GetMessagesCheckInfoInConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessagesCheckInfoInConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesCheckInfoInConversationResponseBody redact(GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody) {
            Builder builderNewBuilder = getMessagesCheckInfoInConversationResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.msgs_checkinfo_list, MessagesCheckInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody) {
            int iEncodedSizeWithTag = MessagesCheckInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getMessagesCheckInfoInConversationResponseBody.msgs_checkinfo_list) + ProtoAdapter.INT32.encodedSizeWithTag(2, getMessagesCheckInfoInConversationResponseBody.real_msg_total_count);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, getMessagesCheckInfoInConversationResponseBody.cursor_reverse_next) + protoAdapter.asRepeated().encodedSizeWithTag(15, getMessagesCheckInfoInConversationResponseBody.index_v2_list) + getMessagesCheckInfoInConversationResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesCheckInfoInConversationResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 4) {
                                if (iNextTag != 15) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.index_v2_list.add(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.cursor_reverse_next(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.real_msg_total_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.msgs_checkinfo_list.add(MessagesCheckInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody) {
            MessagesCheckInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getMessagesCheckInfoInConversationResponseBody.msgs_checkinfo_list);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getMessagesCheckInfoInConversationResponseBody.real_msg_total_count);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 4, getMessagesCheckInfoInConversationResponseBody.cursor_reverse_next);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 15, getMessagesCheckInfoInConversationResponseBody.index_v2_list);
            protoWriter.writeBytes(getMessagesCheckInfoInConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessagesCheckInfoInConversationResponseBody, Builder> {
        public Long cursor_reverse_next;
        public Integer real_msg_total_count;
        public List<MessagesCheckInfo> msgs_checkinfo_list = Internal.newMutableList();
        public List<Long> index_v2_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetMessagesCheckInfoInConversationResponseBody build() {
            return new GetMessagesCheckInfoInConversationResponseBody(this.msgs_checkinfo_list, this.real_msg_total_count, this.cursor_reverse_next, this.index_v2_list, buildUnknownFields());
        }

        public Builder cursor_reverse_next(Long l) {
            this.cursor_reverse_next = l;
            return this;
        }

        public Builder real_msg_total_count(Integer num) {
            this.real_msg_total_count = num;
            return this;
        }

        public Builder index_v2_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.index_v2_list = list;
            return this;
        }

        public Builder msgs_checkinfo_list(List<MessagesCheckInfo> list) {
            Internal.checkElementsNotNull(list);
            this.msgs_checkinfo_list = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.msgs_checkinfo_list.hashCode()) * 37;
            Integer num = this.real_msg_total_count;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l = this.cursor_reverse_next;
            if (l != null) {
                iHashCode3 = l.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.index_v2_list.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.msgs_checkinfo_list = Internal.copyOf("msgs_checkinfo_list", this.msgs_checkinfo_list);
        builder.real_msg_total_count = this.real_msg_total_count;
        builder.cursor_reverse_next = this.cursor_reverse_next;
        builder.index_v2_list = Internal.copyOf("index_v2_list", this.index_v2_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.msgs_checkinfo_list.isEmpty()) {
            sb.append(", msgs_checkinfo_list=");
            sb.append(this.msgs_checkinfo_list);
        }
        if (this.real_msg_total_count != null) {
            sb.append(", real_msg_total_count=");
            sb.append(this.real_msg_total_count);
        }
        if (this.cursor_reverse_next != null) {
            sb.append(", cursor_reverse_next=");
            sb.append(this.cursor_reverse_next);
        }
        if (!this.index_v2_list.isEmpty()) {
            sb.append(", index_v2_list=");
            sb.append(this.index_v2_list);
        }
        sb.replace(0, 2, "GetMessagesCheckInfoInConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessagesCheckInfoInConversationResponseBody)) {
            return false;
        }
        GetMessagesCheckInfoInConversationResponseBody getMessagesCheckInfoInConversationResponseBody = (GetMessagesCheckInfoInConversationResponseBody) obj;
        if (unknownFields().equals(getMessagesCheckInfoInConversationResponseBody.unknownFields()) && this.msgs_checkinfo_list.equals(getMessagesCheckInfoInConversationResponseBody.msgs_checkinfo_list) && Internal.equals(this.real_msg_total_count, getMessagesCheckInfoInConversationResponseBody.real_msg_total_count) && Internal.equals(this.cursor_reverse_next, getMessagesCheckInfoInConversationResponseBody.cursor_reverse_next) && this.index_v2_list.equals(getMessagesCheckInfoInConversationResponseBody.index_v2_list)) {
            return true;
        }
        return false;
    }

    public GetMessagesCheckInfoInConversationResponseBody(List<MessagesCheckInfo> list, Integer num, Long l, List<Long> list2) {
        this(list, num, l, list2, ByteString.EMPTY);
    }

    public GetMessagesCheckInfoInConversationResponseBody(List<MessagesCheckInfo> list, Integer num, Long l, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.msgs_checkinfo_list = Internal.immutableCopyOf("msgs_checkinfo_list", list);
        this.real_msg_total_count = num;
        this.cursor_reverse_next = l;
        this.index_v2_list = Internal.immutableCopyOf("index_v2_list", list2);
    }
}
