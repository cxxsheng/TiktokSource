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
public final class GetConversationSpecifiedMessageListResponseBody extends Message<GetConversationSpecifiedMessageListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> message_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long next_offset;
    public static final ProtoAdapter<GetConversationSpecifiedMessageListResponseBody> ADAPTER = new ProtoAdapter_GetConversationSpecifiedMessageListResponseBody();
    public static final Long DEFAULT_NEXT_OFFSET = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_GetConversationSpecifiedMessageListResponseBody extends ProtoAdapter<GetConversationSpecifiedMessageListResponseBody> {
        public ProtoAdapter_GetConversationSpecifiedMessageListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationSpecifiedMessageListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSpecifiedMessageListResponseBody redact(GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody) {
            Builder builderNewBuilder = getConversationSpecifiedMessageListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.message_list, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationSpecifiedMessageListResponseBody.message_list) + ProtoAdapter.INT64.encodedSizeWithTag(2, getConversationSpecifiedMessageListResponseBody.next_offset) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getConversationSpecifiedMessageListResponseBody.has_more) + getConversationSpecifiedMessageListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSpecifiedMessageListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.next_offset(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.message_list.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationSpecifiedMessageListResponseBody.message_list);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, getConversationSpecifiedMessageListResponseBody.next_offset);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getConversationSpecifiedMessageListResponseBody.has_more);
            protoWriter.writeBytes(getConversationSpecifiedMessageListResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_list = Internal.copyOf("message_list", this.message_list);
        builder.next_offset = this.next_offset;
        builder.has_more = this.has_more;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetConversationSpecifiedMessageListResponseBody, Builder> {
        public Boolean has_more;
        public List<MessageBody> message_list = Internal.newMutableList();
        public Long next_offset;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationSpecifiedMessageListResponseBody build() {
            Long l = this.next_offset;
            if (l != null && this.has_more != null) {
                return new GetConversationSpecifiedMessageListResponseBody(this.message_list, this.next_offset, this.has_more, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "next_offset", this.has_more, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_offset(Long l) {
            this.next_offset = l;
            return this;
        }

        public Builder message_list(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.message_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.message_list.hashCode()) * 37) + this.next_offset.hashCode()) * 37) + this.has_more.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.message_list.isEmpty()) {
            sb.append(", message_list=");
            sb.append(this.message_list);
        }
        sb.append(", next_offset=");
        sb.append(this.next_offset);
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.replace(0, 2, "GetConversationSpecifiedMessageListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationSpecifiedMessageListResponseBody)) {
            return false;
        }
        GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody = (GetConversationSpecifiedMessageListResponseBody) obj;
        if (unknownFields().equals(getConversationSpecifiedMessageListResponseBody.unknownFields()) && this.message_list.equals(getConversationSpecifiedMessageListResponseBody.message_list) && this.next_offset.equals(getConversationSpecifiedMessageListResponseBody.next_offset) && this.has_more.equals(getConversationSpecifiedMessageListResponseBody.has_more)) {
            return true;
        }
        return false;
    }

    public GetConversationSpecifiedMessageListResponseBody(List<MessageBody> list, Long l, Boolean bool) {
        this(list, l, bool, ByteString.EMPTY);
    }

    public GetConversationSpecifiedMessageListResponseBody(List<MessageBody> list, Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_list = Internal.immutableCopyOf("message_list", list);
        this.next_offset = l;
        this.has_more = bool;
    }
}
