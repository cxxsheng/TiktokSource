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
public final class ClearDeletedConversationRequestBody extends Message<ClearDeletedConversationRequestBody, Builder> {
    public static final ProtoAdapter<ClearDeletedConversationRequestBody> ADAPTER = new ProtoAdapter_ClearDeletedConversationRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeletedConversationBasicInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<DeletedConversationBasicInfo> conversations;

    public static final class ProtoAdapter_ClearDeletedConversationRequestBody extends ProtoAdapter<ClearDeletedConversationRequestBody> {
        public ProtoAdapter_ClearDeletedConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClearDeletedConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClearDeletedConversationRequestBody clearDeletedConversationRequestBody) {
            return DeletedConversationBasicInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, clearDeletedConversationRequestBody.conversations) + clearDeletedConversationRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClearDeletedConversationRequestBody redact(ClearDeletedConversationRequestBody clearDeletedConversationRequestBody) {
            Builder builderNewBuilder = clearDeletedConversationRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversations, DeletedConversationBasicInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClearDeletedConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversations.add(DeletedConversationBasicInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClearDeletedConversationRequestBody clearDeletedConversationRequestBody) {
            DeletedConversationBasicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, clearDeletedConversationRequestBody.conversations);
            protoWriter.writeBytes(clearDeletedConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClearDeletedConversationRequestBody, Builder> {
        public List<DeletedConversationBasicInfo> conversations = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ClearDeletedConversationRequestBody build() {
            return new ClearDeletedConversationRequestBody(this.conversations, buildUnknownFields());
        }

        public Builder conversations(List<DeletedConversationBasicInfo> list) {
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
        sb.replace(0, 2, "ClearDeletedConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public ClearDeletedConversationRequestBody(List<DeletedConversationBasicInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClearDeletedConversationRequestBody)) {
            return false;
        }
        ClearDeletedConversationRequestBody clearDeletedConversationRequestBody = (ClearDeletedConversationRequestBody) obj;
        if (unknownFields().equals(clearDeletedConversationRequestBody.unknownFields()) && this.conversations.equals(clearDeletedConversationRequestBody.conversations)) {
            return true;
        }
        return false;
    }

    public ClearDeletedConversationRequestBody(List<DeletedConversationBasicInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversations = Internal.immutableCopyOf("conversations", list);
    }
}
