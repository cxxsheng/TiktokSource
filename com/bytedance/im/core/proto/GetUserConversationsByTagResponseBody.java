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
public final class GetUserConversationsByTagResponseBody extends Message<GetUserConversationsByTagResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoWithMsg#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationInfoWithMsg> conversations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long next_cursor;
    public static final ProtoAdapter<GetUserConversationsByTagResponseBody> ADAPTER = new ProtoAdapter_GetUserConversationsByTagResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_GetUserConversationsByTagResponseBody extends ProtoAdapter<GetUserConversationsByTagResponseBody> {
        public ProtoAdapter_GetUserConversationsByTagResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUserConversationsByTagResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUserConversationsByTagResponseBody redact(GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody) {
            Builder builderNewBuilder = getUserConversationsByTagResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversations, ConversationInfoWithMsg.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody) {
            return ConversationInfoWithMsg.ADAPTER.asRepeated().encodedSizeWithTag(1, getUserConversationsByTagResponseBody.conversations) + ProtoAdapter.INT64.encodedSizeWithTag(2, getUserConversationsByTagResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getUserConversationsByTagResponseBody.has_more) + getUserConversationsByTagResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUserConversationsByTagResponseBody decode(ProtoReader protoReader) {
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
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversations.add(ConversationInfoWithMsg.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody) {
            ConversationInfoWithMsg.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getUserConversationsByTagResponseBody.conversations);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, getUserConversationsByTagResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getUserConversationsByTagResponseBody.has_more);
            protoWriter.writeBytes(getUserConversationsByTagResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUserConversationsByTagResponseBody, Builder> {
        public List<ConversationInfoWithMsg> conversations = Internal.newMutableList();
        public Boolean has_more;
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public GetUserConversationsByTagResponseBody build() {
            return new GetUserConversationsByTagResponseBody(this.conversations, this.next_cursor, this.has_more, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder conversations(List<ConversationInfoWithMsg> list) {
            Internal.checkElementsNotNull(list);
            this.conversations = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversations = Internal.copyOf("conversations", this.conversations);
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.conversations.hashCode()) * 37;
            Long l = this.next_cursor;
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
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversations.isEmpty()) {
            sb.append(", conversations=");
            sb.append(this.conversations);
        }
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        sb.replace(0, 2, "GetUserConversationsByTagResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserConversationsByTagResponseBody)) {
            return false;
        }
        GetUserConversationsByTagResponseBody getUserConversationsByTagResponseBody = (GetUserConversationsByTagResponseBody) obj;
        if (unknownFields().equals(getUserConversationsByTagResponseBody.unknownFields()) && this.conversations.equals(getUserConversationsByTagResponseBody.conversations) && Internal.equals(this.next_cursor, getUserConversationsByTagResponseBody.next_cursor) && Internal.equals(this.has_more, getUserConversationsByTagResponseBody.has_more)) {
            return true;
        }
        return false;
    }

    public GetUserConversationsByTagResponseBody(List<ConversationInfoWithMsg> list, Long l, Boolean bool) {
        this(list, l, bool, ByteString.EMPTY);
    }

    public GetUserConversationsByTagResponseBody(List<ConversationInfoWithMsg> list, Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversations = Internal.immutableCopyOf("conversations", list);
        this.next_cursor = l;
        this.has_more = bool;
    }
}
