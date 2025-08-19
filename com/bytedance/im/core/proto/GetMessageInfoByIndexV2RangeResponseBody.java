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
public final class GetMessageInfoByIndexV2RangeResponseBody extends Message<GetMessageInfoByIndexV2RangeResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_index_in_conversation_v2;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<ConversationMessage> thread_messages;
    public static final ProtoAdapter<GetMessageInfoByIndexV2RangeResponseBody> ADAPTER = new ProtoAdapter_GetMessageInfoByIndexV2RangeResponseBody();
    public static final Long DEFAULT_NEXT_INDEX_IN_CONVERSATION_V2 = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_GetMessageInfoByIndexV2RangeResponseBody extends ProtoAdapter<GetMessageInfoByIndexV2RangeResponseBody> {
        public ProtoAdapter_GetMessageInfoByIndexV2RangeResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessageInfoByIndexV2RangeResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageInfoByIndexV2RangeResponseBody redact(GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody) {
            Builder builderNewBuilder = getMessageInfoByIndexV2RangeResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.infos, MessageInfo.ADAPTER);
            Internal.redactElements(builderNewBuilder.thread_messages, ConversationMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody) {
            return MessageInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getMessageInfoByIndexV2RangeResponseBody.infos) + ProtoAdapter.INT64.encodedSizeWithTag(2, getMessageInfoByIndexV2RangeResponseBody.next_index_in_conversation_v2) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getMessageInfoByIndexV2RangeResponseBody.has_more) + ConversationMessage.ADAPTER.asRepeated().encodedSizeWithTag(4, getMessageInfoByIndexV2RangeResponseBody.thread_messages) + getMessageInfoByIndexV2RangeResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageInfoByIndexV2RangeResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.thread_messages.add(ConversationMessage.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.next_index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.infos.add(MessageInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody) {
            MessageInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getMessageInfoByIndexV2RangeResponseBody.infos);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, getMessageInfoByIndexV2RangeResponseBody.next_index_in_conversation_v2);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getMessageInfoByIndexV2RangeResponseBody.has_more);
            ConversationMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, getMessageInfoByIndexV2RangeResponseBody.thread_messages);
            protoWriter.writeBytes(getMessageInfoByIndexV2RangeResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessageInfoByIndexV2RangeResponseBody, Builder> {
        public Boolean has_more;
        public Long next_index_in_conversation_v2;
        public List<MessageInfo> infos = Internal.newMutableList();
        public List<ConversationMessage> thread_messages = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetMessageInfoByIndexV2RangeResponseBody build() {
            return new GetMessageInfoByIndexV2RangeResponseBody(this.infos, this.next_index_in_conversation_v2, this.has_more, this.thread_messages, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_index_in_conversation_v2(Long l) {
            this.next_index_in_conversation_v2 = l;
            return this;
        }

        public Builder infos(List<MessageInfo> list) {
            Internal.checkElementsNotNull(list);
            this.infos = list;
            return this;
        }

        public Builder thread_messages(List<ConversationMessage> list) {
            Internal.checkElementsNotNull(list);
            this.thread_messages = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.infos.hashCode()) * 37;
            Long l = this.next_index_in_conversation_v2;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            }
            int iHashCode4 = ((i2 + iHashCode3) * 37) + this.thread_messages.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.infos = Internal.copyOf("infos", this.infos);
        builder.next_index_in_conversation_v2 = this.next_index_in_conversation_v2;
        builder.has_more = this.has_more;
        builder.thread_messages = Internal.copyOf("thread_messages", this.thread_messages);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.infos.isEmpty()) {
            sb.append(", infos=");
            sb.append(this.infos);
        }
        if (this.next_index_in_conversation_v2 != null) {
            sb.append(", next_index_in_conversation_v2=");
            sb.append(this.next_index_in_conversation_v2);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (!this.thread_messages.isEmpty()) {
            sb.append(", thread_messages=");
            sb.append(this.thread_messages);
        }
        sb.replace(0, 2, "GetMessageInfoByIndexV2RangeResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessageInfoByIndexV2RangeResponseBody)) {
            return false;
        }
        GetMessageInfoByIndexV2RangeResponseBody getMessageInfoByIndexV2RangeResponseBody = (GetMessageInfoByIndexV2RangeResponseBody) obj;
        if (unknownFields().equals(getMessageInfoByIndexV2RangeResponseBody.unknownFields()) && this.infos.equals(getMessageInfoByIndexV2RangeResponseBody.infos) && Internal.equals(this.next_index_in_conversation_v2, getMessageInfoByIndexV2RangeResponseBody.next_index_in_conversation_v2) && Internal.equals(this.has_more, getMessageInfoByIndexV2RangeResponseBody.has_more) && this.thread_messages.equals(getMessageInfoByIndexV2RangeResponseBody.thread_messages)) {
            return true;
        }
        return false;
    }

    public GetMessageInfoByIndexV2RangeResponseBody(List<MessageInfo> list, Long l, Boolean bool, List<ConversationMessage> list2) {
        this(list, l, bool, list2, ByteString.EMPTY);
    }

    public GetMessageInfoByIndexV2RangeResponseBody(List<MessageInfo> list, Long l, Boolean bool, List<ConversationMessage> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.infos = Internal.immutableCopyOf("infos", list);
        this.next_index_in_conversation_v2 = l;
        this.has_more = bool;
        this.thread_messages = Internal.immutableCopyOf("thread_messages", list2);
    }
}
