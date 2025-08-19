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
public final class BatchDeleteConversationRequestBody extends Message<BatchDeleteConversationRequestBody, Builder> {
    public static final ProtoAdapter<BatchDeleteConversationRequestBody> ADAPTER = new ProtoAdapter_BatchDeleteConversationRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeleteConversationRequestBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<DeleteConversationRequestBody> mark_delete_requests;

    public static final class ProtoAdapter_BatchDeleteConversationRequestBody extends ProtoAdapter<BatchDeleteConversationRequestBody> {
        public ProtoAdapter_BatchDeleteConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchDeleteConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchDeleteConversationRequestBody batchDeleteConversationRequestBody) {
            return DeleteConversationRequestBody.ADAPTER.asRepeated().encodedSizeWithTag(1, batchDeleteConversationRequestBody.mark_delete_requests) + batchDeleteConversationRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchDeleteConversationRequestBody redact(BatchDeleteConversationRequestBody batchDeleteConversationRequestBody) {
            Builder builderNewBuilder = batchDeleteConversationRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.mark_delete_requests, DeleteConversationRequestBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchDeleteConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.mark_delete_requests.add(DeleteConversationRequestBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchDeleteConversationRequestBody batchDeleteConversationRequestBody) {
            DeleteConversationRequestBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchDeleteConversationRequestBody.mark_delete_requests);
            protoWriter.writeBytes(batchDeleteConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchDeleteConversationRequestBody, Builder> {
        public List<DeleteConversationRequestBody> mark_delete_requests = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchDeleteConversationRequestBody build() {
            return new BatchDeleteConversationRequestBody(this.mark_delete_requests, buildUnknownFields());
        }

        public Builder mark_delete_requests(List<DeleteConversationRequestBody> list) {
            Internal.checkElementsNotNull(list);
            this.mark_delete_requests = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.mark_delete_requests.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.mark_delete_requests = Internal.copyOf("mark_delete_requests", this.mark_delete_requests);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.mark_delete_requests.isEmpty()) {
            sb.append(", mark_delete_requests=");
            sb.append(this.mark_delete_requests);
        }
        sb.replace(0, 2, "BatchDeleteConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchDeleteConversationRequestBody(List<DeleteConversationRequestBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchDeleteConversationRequestBody)) {
            return false;
        }
        BatchDeleteConversationRequestBody batchDeleteConversationRequestBody = (BatchDeleteConversationRequestBody) obj;
        if (unknownFields().equals(batchDeleteConversationRequestBody.unknownFields()) && this.mark_delete_requests.equals(batchDeleteConversationRequestBody.mark_delete_requests)) {
            return true;
        }
        return false;
    }

    public BatchDeleteConversationRequestBody(List<DeleteConversationRequestBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mark_delete_requests = Internal.immutableCopyOf("mark_delete_requests", list);
    }
}
