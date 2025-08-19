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
public final class BatchDeleteStrangerConversationRequestBody extends Message<BatchDeleteStrangerConversationRequestBody, Builder> {
    public static final ProtoAdapter<BatchDeleteStrangerConversationRequestBody> ADAPTER = new ProtoAdapter_BatchDeleteStrangerConversationRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeleteStrangerConversationRequestBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<DeleteStrangerConversationRequestBody> mark_delete_requests;

    public static final class ProtoAdapter_BatchDeleteStrangerConversationRequestBody extends ProtoAdapter<BatchDeleteStrangerConversationRequestBody> {
        public ProtoAdapter_BatchDeleteStrangerConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchDeleteStrangerConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchDeleteStrangerConversationRequestBody batchDeleteStrangerConversationRequestBody) {
            return DeleteStrangerConversationRequestBody.ADAPTER.asRepeated().encodedSizeWithTag(1, batchDeleteStrangerConversationRequestBody.mark_delete_requests) + batchDeleteStrangerConversationRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchDeleteStrangerConversationRequestBody redact(BatchDeleteStrangerConversationRequestBody batchDeleteStrangerConversationRequestBody) {
            Builder builderNewBuilder = batchDeleteStrangerConversationRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.mark_delete_requests, DeleteStrangerConversationRequestBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchDeleteStrangerConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.mark_delete_requests.add(DeleteStrangerConversationRequestBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchDeleteStrangerConversationRequestBody batchDeleteStrangerConversationRequestBody) {
            DeleteStrangerConversationRequestBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchDeleteStrangerConversationRequestBody.mark_delete_requests);
            protoWriter.writeBytes(batchDeleteStrangerConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchDeleteStrangerConversationRequestBody, Builder> {
        public List<DeleteStrangerConversationRequestBody> mark_delete_requests = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchDeleteStrangerConversationRequestBody build() {
            return new BatchDeleteStrangerConversationRequestBody(this.mark_delete_requests, buildUnknownFields());
        }

        public Builder mark_delete_requests(List<DeleteStrangerConversationRequestBody> list) {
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
        sb.replace(0, 2, "BatchDeleteStrangerConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchDeleteStrangerConversationRequestBody(List<DeleteStrangerConversationRequestBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchDeleteStrangerConversationRequestBody)) {
            return false;
        }
        BatchDeleteStrangerConversationRequestBody batchDeleteStrangerConversationRequestBody = (BatchDeleteStrangerConversationRequestBody) obj;
        if (unknownFields().equals(batchDeleteStrangerConversationRequestBody.unknownFields()) && this.mark_delete_requests.equals(batchDeleteStrangerConversationRequestBody.mark_delete_requests)) {
            return true;
        }
        return false;
    }

    public BatchDeleteStrangerConversationRequestBody(List<DeleteStrangerConversationRequestBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mark_delete_requests = Internal.immutableCopyOf("mark_delete_requests", list);
    }
}
