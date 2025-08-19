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
public final class BatchGetConversationOnlineCountRequestBody extends Message<BatchGetConversationOnlineCountRequestBody, Builder> {
    public static final ProtoAdapter<BatchGetConversationOnlineCountRequestBody> ADAPTER = new ProtoAdapter_BatchGetConversationOnlineCountRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> conversation_short_ids;

    public static final class ProtoAdapter_BatchGetConversationOnlineCountRequestBody extends ProtoAdapter<BatchGetConversationOnlineCountRequestBody> {
        public ProtoAdapter_BatchGetConversationOnlineCountRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationOnlineCountRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationOnlineCountRequestBody redact(BatchGetConversationOnlineCountRequestBody batchGetConversationOnlineCountRequestBody) {
            Builder builderNewBuilder = batchGetConversationOnlineCountRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationOnlineCountRequestBody batchGetConversationOnlineCountRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, batchGetConversationOnlineCountRequestBody.conversation_short_ids) + batchGetConversationOnlineCountRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationOnlineCountRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetConversationOnlineCountRequestBody batchGetConversationOnlineCountRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, batchGetConversationOnlineCountRequestBody.conversation_short_ids);
            protoWriter.writeBytes(batchGetConversationOnlineCountRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetConversationOnlineCountRequestBody, Builder> {
        public List<Long> conversation_short_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationOnlineCountRequestBody build() {
            return new BatchGetConversationOnlineCountRequestBody(this.conversation_short_ids, buildUnknownFields());
        }

        public Builder conversation_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_short_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversation_short_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_ids = Internal.copyOf("conversation_short_ids", this.conversation_short_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversation_short_ids.isEmpty()) {
            sb.append(", conversation_short_ids=");
            sb.append(this.conversation_short_ids);
        }
        sb.replace(0, 2, "BatchGetConversationOnlineCountRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetConversationOnlineCountRequestBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationOnlineCountRequestBody)) {
            return false;
        }
        BatchGetConversationOnlineCountRequestBody batchGetConversationOnlineCountRequestBody = (BatchGetConversationOnlineCountRequestBody) obj;
        if (unknownFields().equals(batchGetConversationOnlineCountRequestBody.unknownFields()) && this.conversation_short_ids.equals(batchGetConversationOnlineCountRequestBody.conversation_short_ids)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationOnlineCountRequestBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_ids = Internal.immutableCopyOf("conversation_short_ids", list);
    }
}
