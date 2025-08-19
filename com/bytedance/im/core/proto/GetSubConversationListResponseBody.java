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
public final class GetSubConversationListResponseBody extends Message<GetSubConversationListResponseBody, Builder> {
    public static final ProtoAdapter<GetSubConversationListResponseBody> ADAPTER = new ProtoAdapter_GetSubConversationListResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.SubConversation#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SubConversation> sub_conversation_list;

    public static final class ProtoAdapter_GetSubConversationListResponseBody extends ProtoAdapter<GetSubConversationListResponseBody> {
        public ProtoAdapter_GetSubConversationListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetSubConversationListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetSubConversationListResponseBody getSubConversationListResponseBody) {
            return SubConversation.ADAPTER.asRepeated().encodedSizeWithTag(1, getSubConversationListResponseBody.sub_conversation_list) + getSubConversationListResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationListResponseBody redact(GetSubConversationListResponseBody getSubConversationListResponseBody) {
            Builder builderNewBuilder = getSubConversationListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.sub_conversation_list, SubConversation.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.sub_conversation_list.add(SubConversation.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetSubConversationListResponseBody getSubConversationListResponseBody) {
            SubConversation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getSubConversationListResponseBody.sub_conversation_list);
            protoWriter.writeBytes(getSubConversationListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetSubConversationListResponseBody, Builder> {
        public List<SubConversation> sub_conversation_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetSubConversationListResponseBody build() {
            return new GetSubConversationListResponseBody(this.sub_conversation_list, buildUnknownFields());
        }

        public Builder sub_conversation_list(List<SubConversation> list) {
            Internal.checkElementsNotNull(list);
            this.sub_conversation_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.sub_conversation_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.sub_conversation_list = Internal.copyOf("sub_conversation_list", this.sub_conversation_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.sub_conversation_list.isEmpty()) {
            sb.append(", sub_conversation_list=");
            sb.append(this.sub_conversation_list);
        }
        sb.replace(0, 2, "GetSubConversationListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetSubConversationListResponseBody(List<SubConversation> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetSubConversationListResponseBody)) {
            return false;
        }
        GetSubConversationListResponseBody getSubConversationListResponseBody = (GetSubConversationListResponseBody) obj;
        if (unknownFields().equals(getSubConversationListResponseBody.unknownFields()) && this.sub_conversation_list.equals(getSubConversationListResponseBody.sub_conversation_list)) {
            return true;
        }
        return false;
    }

    public GetSubConversationListResponseBody(List<SubConversation> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sub_conversation_list = Internal.immutableCopyOf("sub_conversation_list", list);
    }
}
