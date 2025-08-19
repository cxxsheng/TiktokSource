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
public final class RestoreDeletedConversationRequestBody extends Message<RestoreDeletedConversationRequestBody, Builder> {
    public static final ProtoAdapter<RestoreDeletedConversationRequestBody> ADAPTER = new ProtoAdapter_RestoreDeletedConversationRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.RestoreDeletedConversationRequestInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RestoreDeletedConversationRequestInfo> conversations;

    public static final class ProtoAdapter_RestoreDeletedConversationRequestBody extends ProtoAdapter<RestoreDeletedConversationRequestBody> {
        public ProtoAdapter_RestoreDeletedConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, RestoreDeletedConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RestoreDeletedConversationRequestBody restoreDeletedConversationRequestBody) {
            return RestoreDeletedConversationRequestInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, restoreDeletedConversationRequestBody.conversations) + restoreDeletedConversationRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationRequestBody redact(RestoreDeletedConversationRequestBody restoreDeletedConversationRequestBody) {
            Builder builderNewBuilder = restoreDeletedConversationRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversations, RestoreDeletedConversationRequestInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversations.add(RestoreDeletedConversationRequestInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RestoreDeletedConversationRequestBody restoreDeletedConversationRequestBody) {
            RestoreDeletedConversationRequestInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, restoreDeletedConversationRequestBody.conversations);
            protoWriter.writeBytes(restoreDeletedConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RestoreDeletedConversationRequestBody, Builder> {
        public List<RestoreDeletedConversationRequestInfo> conversations = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public RestoreDeletedConversationRequestBody build() {
            return new RestoreDeletedConversationRequestBody(this.conversations, buildUnknownFields());
        }

        public Builder conversations(List<RestoreDeletedConversationRequestInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conversations = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversations.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversations = Internal.copyOf("conversations", this.conversations);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversations.isEmpty()) {
            sb.append(", conversations=");
            sb.append(this.conversations);
        }
        sb.replace(0, 2, "RestoreDeletedConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public RestoreDeletedConversationRequestBody(List<RestoreDeletedConversationRequestInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestoreDeletedConversationRequestBody)) {
            return false;
        }
        RestoreDeletedConversationRequestBody restoreDeletedConversationRequestBody = (RestoreDeletedConversationRequestBody) obj;
        if (unknownFields().equals(restoreDeletedConversationRequestBody.unknownFields()) && this.conversations.equals(restoreDeletedConversationRequestBody.conversations)) {
            return true;
        }
        return false;
    }

    public RestoreDeletedConversationRequestBody(List<RestoreDeletedConversationRequestInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversations = Internal.immutableCopyOf("conversations", list);
    }
}
