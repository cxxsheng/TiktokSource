package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetConversationMemberListResponseBody extends Message<GetConversationMemberListResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationMemberListResponseBody> ADAPTER = new ProtoAdapter_GetConversationMemberListResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMemberList#ADAPTER", tag = 1)
    public final ConversationMemberList member_list;

    public static final class ProtoAdapter_GetConversationMemberListResponseBody extends ProtoAdapter<GetConversationMemberListResponseBody> {
        public ProtoAdapter_GetConversationMemberListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationMemberListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationMemberListResponseBody getConversationMemberListResponseBody) {
            return ConversationMemberList.ADAPTER.encodedSizeWithTag(1, getConversationMemberListResponseBody.member_list) + getConversationMemberListResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMemberListResponseBody redact(GetConversationMemberListResponseBody getConversationMemberListResponseBody) {
            Builder builderNewBuilder = getConversationMemberListResponseBody.newBuilder();
            ConversationMemberList conversationMemberList = builderNewBuilder.member_list;
            if (conversationMemberList != null) {
                builderNewBuilder.member_list = ConversationMemberList.ADAPTER.redact(conversationMemberList);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMemberListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.member_list(ConversationMemberList.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationMemberListResponseBody getConversationMemberListResponseBody) {
            ConversationMemberList.ADAPTER.encodeWithTag(protoWriter, 1, getConversationMemberListResponseBody.member_list);
            protoWriter.writeBytes(getConversationMemberListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationMemberListResponseBody, Builder> {
        public ConversationMemberList member_list;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationMemberListResponseBody build() {
            return new GetConversationMemberListResponseBody(this.member_list, buildUnknownFields());
        }

        public Builder member_list(ConversationMemberList conversationMemberList) {
            this.member_list = conversationMemberList;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            ConversationMemberList conversationMemberList = this.member_list;
            if (conversationMemberList != null) {
                iHashCode = conversationMemberList.hashCode();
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
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.member_list = this.member_list;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.member_list != null) {
            sb.append(", member_list=");
            sb.append(this.member_list);
        }
        sb.replace(0, 2, "GetConversationMemberListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationMemberListResponseBody(ConversationMemberList conversationMemberList) {
        this(conversationMemberList, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationMemberListResponseBody)) {
            return false;
        }
        GetConversationMemberListResponseBody getConversationMemberListResponseBody = (GetConversationMemberListResponseBody) obj;
        if (unknownFields().equals(getConversationMemberListResponseBody.unknownFields()) && Internal.equals(this.member_list, getConversationMemberListResponseBody.member_list)) {
            return true;
        }
        return false;
    }

    public GetConversationMemberListResponseBody(ConversationMemberList conversationMemberList, ByteString byteString) {
        super(ADAPTER, byteString);
        this.member_list = conversationMemberList;
    }
}
