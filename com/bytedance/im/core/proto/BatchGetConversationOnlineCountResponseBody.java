package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BatchGetConversationOnlineCountResponseBody extends Message<BatchGetConversationOnlineCountResponseBody, Builder> {
    public static final ProtoAdapter<BatchGetConversationOnlineCountResponseBody> ADAPTER = new ProtoAdapter_BatchGetConversationOnlineCountResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, Long> conversation_online_counts;

    public static final class Builder extends Message.Builder<BatchGetConversationOnlineCountResponseBody, Builder> {
        public Map<Long, Long> conversation_online_counts = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationOnlineCountResponseBody build() {
            return new BatchGetConversationOnlineCountResponseBody(this.conversation_online_counts, buildUnknownFields());
        }

        public Builder conversation_online_counts(Map<Long, Long> map) {
            Internal.checkElementsNotNull(map);
            this.conversation_online_counts = map;
            return this;
        }
    }

    public static final class ProtoAdapter_BatchGetConversationOnlineCountResponseBody extends ProtoAdapter<BatchGetConversationOnlineCountResponseBody> {
        public final ProtoAdapter<Map<Long, Long>> conversation_online_counts;

        public ProtoAdapter_BatchGetConversationOnlineCountResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationOnlineCountResponseBody.class);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            this.conversation_online_counts = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationOnlineCountResponseBody redact(BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody) {
            Builder builderNewBuilder = batchGetConversationOnlineCountResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody) {
            return this.conversation_online_counts.encodedSizeWithTag(1, batchGetConversationOnlineCountResponseBody.conversation_online_counts) + batchGetConversationOnlineCountResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationOnlineCountResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_online_counts.putAll(this.conversation_online_counts.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody) {
            this.conversation_online_counts.encodeWithTag(protoWriter, 1, batchGetConversationOnlineCountResponseBody.conversation_online_counts);
            protoWriter.writeBytes(batchGetConversationOnlineCountResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversation_online_counts.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_online_counts = Internal.copyOf("conversation_online_counts", this.conversation_online_counts);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversation_online_counts.isEmpty()) {
            sb.append(", conversation_online_counts=");
            sb.append(this.conversation_online_counts);
        }
        sb.replace(0, 2, "BatchGetConversationOnlineCountResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetConversationOnlineCountResponseBody(Map<Long, Long> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationOnlineCountResponseBody)) {
            return false;
        }
        BatchGetConversationOnlineCountResponseBody batchGetConversationOnlineCountResponseBody = (BatchGetConversationOnlineCountResponseBody) obj;
        if (unknownFields().equals(batchGetConversationOnlineCountResponseBody.unknownFields()) && this.conversation_online_counts.equals(batchGetConversationOnlineCountResponseBody.conversation_online_counts)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationOnlineCountResponseBody(Map<Long, Long> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_online_counts = Internal.immutableCopyOf("conversation_online_counts", map);
    }
}
