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
public final class GetConversationMessagesByTimeResponseBody extends Message<GetConversationMessagesByTimeResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationMessagesByTimeResponseBody> ADAPTER = new ProtoAdapter_GetConversationMessagesByTimeResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 1)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<MessageInfo> message_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_cursor;

    public static final class ProtoAdapter_GetConversationMessagesByTimeResponseBody extends ProtoAdapter<GetConversationMessagesByTimeResponseBody> {
        public ProtoAdapter_GetConversationMessagesByTimeResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationMessagesByTimeResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMessagesByTimeResponseBody redact(GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody) {
            Builder builderNewBuilder = getConversationMessagesByTimeResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.message_list, MessageInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, getConversationMessagesByTimeResponseBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(2, getConversationMessagesByTimeResponseBody.next_cursor) + MessageInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, getConversationMessagesByTimeResponseBody.message_list) + getConversationMessagesByTimeResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMessagesByTimeResponseBody decode(ProtoReader protoReader) {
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
                                builder.message_list.add(MessageInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, getConversationMessagesByTimeResponseBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, getConversationMessagesByTimeResponseBody.next_cursor);
            MessageInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, getConversationMessagesByTimeResponseBody.message_list);
            protoWriter.writeBytes(getConversationMessagesByTimeResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.has_more = this.has_more;
        builder.next_cursor = this.next_cursor;
        builder.message_list = Internal.copyOf("message_list", this.message_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetConversationMessagesByTimeResponseBody, Builder> {
        public Boolean has_more;
        public List<MessageInfo> message_list = Internal.newMutableList();
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationMessagesByTimeResponseBody build() {
            Boolean bool = this.has_more;
            if (bool != null) {
                return new GetConversationMessagesByTimeResponseBody(this.has_more, this.next_cursor, this.message_list, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder message_list(List<MessageInfo> list) {
            Internal.checkElementsNotNull(list);
            this.message_list = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.has_more.hashCode()) * 37;
            Long l = this.next_cursor;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.message_list.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (!this.message_list.isEmpty()) {
            sb.append(", message_list=");
            sb.append(this.message_list);
        }
        sb.replace(0, 2, "GetConversationMessagesByTimeResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationMessagesByTimeResponseBody)) {
            return false;
        }
        GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody = (GetConversationMessagesByTimeResponseBody) obj;
        if (unknownFields().equals(getConversationMessagesByTimeResponseBody.unknownFields()) && this.has_more.equals(getConversationMessagesByTimeResponseBody.has_more) && Internal.equals(this.next_cursor, getConversationMessagesByTimeResponseBody.next_cursor) && this.message_list.equals(getConversationMessagesByTimeResponseBody.message_list)) {
            return true;
        }
        return false;
    }

    public GetConversationMessagesByTimeResponseBody(Boolean bool, Long l, List<MessageInfo> list) {
        this(bool, l, list, ByteString.EMPTY);
    }

    public GetConversationMessagesByTimeResponseBody(Boolean bool, Long l, List<MessageInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.has_more = bool;
        this.next_cursor = l;
        this.message_list = Internal.immutableCopyOf("message_list", list);
    }
}
