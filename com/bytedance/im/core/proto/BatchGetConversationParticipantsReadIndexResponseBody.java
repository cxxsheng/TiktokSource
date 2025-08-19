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
public final class BatchGetConversationParticipantsReadIndexResponseBody extends Message<BatchGetConversationParticipantsReadIndexResponseBody, Builder> {
    public static final ProtoAdapter<BatchGetConversationParticipantsReadIndexResponseBody> ADAPTER = new ProtoAdapter_BatchGetConversationParticipantsReadIndexResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationParticipantReadIndex#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationParticipantReadIndex> conversationParticipantsReadIndex;

    public static final class ProtoAdapter_BatchGetConversationParticipantsReadIndexResponseBody extends ProtoAdapter<BatchGetConversationParticipantsReadIndexResponseBody> {
        public ProtoAdapter_BatchGetConversationParticipantsReadIndexResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationParticipantsReadIndexResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody) {
            return ConversationParticipantReadIndex.ADAPTER.asRepeated().encodedSizeWithTag(1, batchGetConversationParticipantsReadIndexResponseBody.conversationParticipantsReadIndex) + batchGetConversationParticipantsReadIndexResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationParticipantsReadIndexResponseBody redact(BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody) {
            Builder builderNewBuilder = batchGetConversationParticipantsReadIndexResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversationParticipantsReadIndex, ConversationParticipantReadIndex.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationParticipantsReadIndexResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversationParticipantsReadIndex.add(ConversationParticipantReadIndex.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody) {
            ConversationParticipantReadIndex.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchGetConversationParticipantsReadIndexResponseBody.conversationParticipantsReadIndex);
            protoWriter.writeBytes(batchGetConversationParticipantsReadIndexResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetConversationParticipantsReadIndexResponseBody, Builder> {
        public List<ConversationParticipantReadIndex> conversationParticipantsReadIndex = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationParticipantsReadIndexResponseBody build() {
            return new BatchGetConversationParticipantsReadIndexResponseBody(this.conversationParticipantsReadIndex, buildUnknownFields());
        }

        public Builder conversationParticipantsReadIndex(List<ConversationParticipantReadIndex> list) {
            Internal.checkElementsNotNull(list);
            this.conversationParticipantsReadIndex = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversationParticipantsReadIndex.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversationParticipantsReadIndex = Internal.copyOf("conversationParticipantsReadIndex", this.conversationParticipantsReadIndex);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversationParticipantsReadIndex.isEmpty()) {
            sb.append(", conversationParticipantsReadIndex=");
            sb.append(this.conversationParticipantsReadIndex);
        }
        sb.replace(0, 2, "BatchGetConversationParticipantsReadIndexResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetConversationParticipantsReadIndexResponseBody(List<ConversationParticipantReadIndex> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationParticipantsReadIndexResponseBody)) {
            return false;
        }
        BatchGetConversationParticipantsReadIndexResponseBody batchGetConversationParticipantsReadIndexResponseBody = (BatchGetConversationParticipantsReadIndexResponseBody) obj;
        if (unknownFields().equals(batchGetConversationParticipantsReadIndexResponseBody.unknownFields()) && this.conversationParticipantsReadIndex.equals(batchGetConversationParticipantsReadIndexResponseBody.conversationParticipantsReadIndex)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationParticipantsReadIndexResponseBody(List<ConversationParticipantReadIndex> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversationParticipantsReadIndex = Internal.immutableCopyOf("conversationParticipantsReadIndex", list);
    }
}
