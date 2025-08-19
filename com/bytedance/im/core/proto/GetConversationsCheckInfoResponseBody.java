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
public final class GetConversationsCheckInfoResponseBody extends Message<GetConversationsCheckInfoResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationsCheckInfoResponseBody> ADAPTER = new ProtoAdapter_GetConversationsCheckInfoResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCheckInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationCheckInfo> conversation_checkinfo_list;

    public static final class ProtoAdapter_GetConversationsCheckInfoResponseBody extends ProtoAdapter<GetConversationsCheckInfoResponseBody> {
        public ProtoAdapter_GetConversationsCheckInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationsCheckInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody) {
            return ConversationCheckInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationsCheckInfoResponseBody.conversation_checkinfo_list) + getConversationsCheckInfoResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoResponseBody redact(GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody) {
            Builder builderNewBuilder = getConversationsCheckInfoResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversation_checkinfo_list, ConversationCheckInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_checkinfo_list.add(ConversationCheckInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody) {
            ConversationCheckInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationsCheckInfoResponseBody.conversation_checkinfo_list);
            protoWriter.writeBytes(getConversationsCheckInfoResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationsCheckInfoResponseBody, Builder> {
        public List<ConversationCheckInfo> conversation_checkinfo_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationsCheckInfoResponseBody build() {
            return new GetConversationsCheckInfoResponseBody(this.conversation_checkinfo_list, buildUnknownFields());
        }

        public Builder conversation_checkinfo_list(List<ConversationCheckInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_checkinfo_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversation_checkinfo_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_checkinfo_list = Internal.copyOf("conversation_checkinfo_list", this.conversation_checkinfo_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversation_checkinfo_list.isEmpty()) {
            sb.append(", conversation_checkinfo_list=");
            sb.append(this.conversation_checkinfo_list);
        }
        sb.replace(0, 2, "GetConversationsCheckInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationsCheckInfoResponseBody(List<ConversationCheckInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationsCheckInfoResponseBody)) {
            return false;
        }
        GetConversationsCheckInfoResponseBody getConversationsCheckInfoResponseBody = (GetConversationsCheckInfoResponseBody) obj;
        if (unknownFields().equals(getConversationsCheckInfoResponseBody.unknownFields()) && this.conversation_checkinfo_list.equals(getConversationsCheckInfoResponseBody.conversation_checkinfo_list)) {
            return true;
        }
        return false;
    }

    public GetConversationsCheckInfoResponseBody(List<ConversationCheckInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_checkinfo_list = Internal.immutableCopyOf("conversation_checkinfo_list", list);
    }
}
