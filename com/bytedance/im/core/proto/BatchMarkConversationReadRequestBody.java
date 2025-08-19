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
public final class BatchMarkConversationReadRequestBody extends Message<BatchMarkConversationReadRequestBody, Builder> {
    public static final ProtoAdapter<BatchMarkConversationReadRequestBody> ADAPTER = new ProtoAdapter_BatchMarkConversationReadRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkConversationReadRequestBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MarkConversationReadRequestBody> mark_read_requests;

    public static final class ProtoAdapter_BatchMarkConversationReadRequestBody extends ProtoAdapter<BatchMarkConversationReadRequestBody> {
        public ProtoAdapter_BatchMarkConversationReadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchMarkConversationReadRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchMarkConversationReadRequestBody batchMarkConversationReadRequestBody) {
            return MarkConversationReadRequestBody.ADAPTER.asRepeated().encodedSizeWithTag(1, batchMarkConversationReadRequestBody.mark_read_requests) + batchMarkConversationReadRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchMarkConversationReadRequestBody redact(BatchMarkConversationReadRequestBody batchMarkConversationReadRequestBody) {
            Builder builderNewBuilder = batchMarkConversationReadRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.mark_read_requests, MarkConversationReadRequestBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchMarkConversationReadRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.mark_read_requests.add(MarkConversationReadRequestBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchMarkConversationReadRequestBody batchMarkConversationReadRequestBody) {
            MarkConversationReadRequestBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchMarkConversationReadRequestBody.mark_read_requests);
            protoWriter.writeBytes(batchMarkConversationReadRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchMarkConversationReadRequestBody, Builder> {
        public List<MarkConversationReadRequestBody> mark_read_requests = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchMarkConversationReadRequestBody build() {
            return new BatchMarkConversationReadRequestBody(this.mark_read_requests, buildUnknownFields());
        }

        public Builder mark_read_requests(List<MarkConversationReadRequestBody> list) {
            Internal.checkElementsNotNull(list);
            this.mark_read_requests = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.mark_read_requests.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.mark_read_requests = Internal.copyOf("mark_read_requests", this.mark_read_requests);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.mark_read_requests.isEmpty()) {
            sb.append(", mark_read_requests=");
            sb.append(this.mark_read_requests);
        }
        sb.replace(0, 2, "BatchMarkConversationReadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchMarkConversationReadRequestBody(List<MarkConversationReadRequestBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchMarkConversationReadRequestBody)) {
            return false;
        }
        BatchMarkConversationReadRequestBody batchMarkConversationReadRequestBody = (BatchMarkConversationReadRequestBody) obj;
        if (unknownFields().equals(batchMarkConversationReadRequestBody.unknownFields()) && this.mark_read_requests.equals(batchMarkConversationReadRequestBody.mark_read_requests)) {
            return true;
        }
        return false;
    }

    public BatchMarkConversationReadRequestBody(List<MarkConversationReadRequestBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mark_read_requests = Internal.immutableCopyOf("mark_read_requests", list);
    }
}
