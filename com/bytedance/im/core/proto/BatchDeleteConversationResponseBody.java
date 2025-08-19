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
public final class BatchDeleteConversationResponseBody extends Message<BatchDeleteConversationResponseBody, Builder> {
    public static final ProtoAdapter<BatchDeleteConversationResponseBody> ADAPTER = new ProtoAdapter_BatchDeleteConversationResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> failed_conversation_short_ids;

    public static final class ProtoAdapter_BatchDeleteConversationResponseBody extends ProtoAdapter<BatchDeleteConversationResponseBody> {
        public ProtoAdapter_BatchDeleteConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchDeleteConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchDeleteConversationResponseBody redact(BatchDeleteConversationResponseBody batchDeleteConversationResponseBody) {
            Builder builderNewBuilder = batchDeleteConversationResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchDeleteConversationResponseBody batchDeleteConversationResponseBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, batchDeleteConversationResponseBody.failed_conversation_short_ids) + batchDeleteConversationResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchDeleteConversationResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.failed_conversation_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchDeleteConversationResponseBody batchDeleteConversationResponseBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, batchDeleteConversationResponseBody.failed_conversation_short_ids);
            protoWriter.writeBytes(batchDeleteConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchDeleteConversationResponseBody, Builder> {
        public List<Long> failed_conversation_short_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchDeleteConversationResponseBody build() {
            return new BatchDeleteConversationResponseBody(this.failed_conversation_short_ids, buildUnknownFields());
        }

        public Builder failed_conversation_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_conversation_short_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.failed_conversation_short_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_conversation_short_ids = Internal.copyOf("failed_conversation_short_ids", this.failed_conversation_short_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.failed_conversation_short_ids.isEmpty()) {
            sb.append(", failed_conversation_short_ids=");
            sb.append(this.failed_conversation_short_ids);
        }
        sb.replace(0, 2, "BatchDeleteConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchDeleteConversationResponseBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchDeleteConversationResponseBody)) {
            return false;
        }
        BatchDeleteConversationResponseBody batchDeleteConversationResponseBody = (BatchDeleteConversationResponseBody) obj;
        if (unknownFields().equals(batchDeleteConversationResponseBody.unknownFields()) && this.failed_conversation_short_ids.equals(batchDeleteConversationResponseBody.failed_conversation_short_ids)) {
            return true;
        }
        return false;
    }

    public BatchDeleteConversationResponseBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_conversation_short_ids = Internal.immutableCopyOf("failed_conversation_short_ids", list);
    }
}
