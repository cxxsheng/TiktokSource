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
public final class GetSubConversationResponseBody extends Message<GetSubConversationResponseBody, Builder> {
    public static final ProtoAdapter<GetSubConversationResponseBody> ADAPTER = new ProtoAdapter_GetSubConversationResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.SubConversation#ADAPTER", tag = 1)
    public final SubConversation sub_conversation;

    public static final class ProtoAdapter_GetSubConversationResponseBody extends ProtoAdapter<GetSubConversationResponseBody> {
        public ProtoAdapter_GetSubConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetSubConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetSubConversationResponseBody getSubConversationResponseBody) {
            return SubConversation.ADAPTER.encodedSizeWithTag(1, getSubConversationResponseBody.sub_conversation) + getSubConversationResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationResponseBody redact(GetSubConversationResponseBody getSubConversationResponseBody) {
            Builder builderNewBuilder = getSubConversationResponseBody.newBuilder();
            SubConversation subConversation = builderNewBuilder.sub_conversation;
            if (subConversation != null) {
                builderNewBuilder.sub_conversation = SubConversation.ADAPTER.redact(subConversation);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.sub_conversation(SubConversation.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetSubConversationResponseBody getSubConversationResponseBody) {
            SubConversation.ADAPTER.encodeWithTag(protoWriter, 1, getSubConversationResponseBody.sub_conversation);
            protoWriter.writeBytes(getSubConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetSubConversationResponseBody, Builder> {
        public SubConversation sub_conversation;

        @Override // com.squareup.wire.Message.Builder
        public GetSubConversationResponseBody build() {
            return new GetSubConversationResponseBody(this.sub_conversation, buildUnknownFields());
        }

        public Builder sub_conversation(SubConversation subConversation) {
            this.sub_conversation = subConversation;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            SubConversation subConversation = this.sub_conversation;
            if (subConversation != null) {
                iHashCode = subConversation.hashCode();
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
        builder.sub_conversation = this.sub_conversation;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.sub_conversation != null) {
            sb.append(", sub_conversation=");
            sb.append(this.sub_conversation);
        }
        sb.replace(0, 2, "GetSubConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetSubConversationResponseBody(SubConversation subConversation) {
        this(subConversation, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetSubConversationResponseBody)) {
            return false;
        }
        GetSubConversationResponseBody getSubConversationResponseBody = (GetSubConversationResponseBody) obj;
        if (unknownFields().equals(getSubConversationResponseBody.unknownFields()) && Internal.equals(this.sub_conversation, getSubConversationResponseBody.sub_conversation)) {
            return true;
        }
        return false;
    }

    public GetSubConversationResponseBody(SubConversation subConversation, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sub_conversation = subConversation;
    }
}
