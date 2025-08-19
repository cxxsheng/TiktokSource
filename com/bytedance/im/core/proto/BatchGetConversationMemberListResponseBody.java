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
public final class BatchGetConversationMemberListResponseBody extends Message<BatchGetConversationMemberListResponseBody, Builder> {
    public static final ProtoAdapter<BatchGetConversationMemberListResponseBody> ADAPTER = new ProtoAdapter_BatchGetConversationMemberListResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMemberList#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationMemberList> batch_member_list;

    public static final class ProtoAdapter_BatchGetConversationMemberListResponseBody extends ProtoAdapter<BatchGetConversationMemberListResponseBody> {
        public ProtoAdapter_BatchGetConversationMemberListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationMemberListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody) {
            return ConversationMemberList.ADAPTER.asRepeated().encodedSizeWithTag(1, batchGetConversationMemberListResponseBody.batch_member_list) + batchGetConversationMemberListResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationMemberListResponseBody redact(BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody) {
            Builder builderNewBuilder = batchGetConversationMemberListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.batch_member_list, ConversationMemberList.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationMemberListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.batch_member_list.add(ConversationMemberList.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody) {
            ConversationMemberList.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchGetConversationMemberListResponseBody.batch_member_list);
            protoWriter.writeBytes(batchGetConversationMemberListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetConversationMemberListResponseBody, Builder> {
        public List<ConversationMemberList> batch_member_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationMemberListResponseBody build() {
            return new BatchGetConversationMemberListResponseBody(this.batch_member_list, buildUnknownFields());
        }

        public Builder batch_member_list(List<ConversationMemberList> list) {
            Internal.checkElementsNotNull(list);
            this.batch_member_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.batch_member_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.batch_member_list = Internal.copyOf("batch_member_list", this.batch_member_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.batch_member_list.isEmpty()) {
            sb.append(", batch_member_list=");
            sb.append(this.batch_member_list);
        }
        sb.replace(0, 2, "BatchGetConversationMemberListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetConversationMemberListResponseBody(List<ConversationMemberList> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationMemberListResponseBody)) {
            return false;
        }
        BatchGetConversationMemberListResponseBody batchGetConversationMemberListResponseBody = (BatchGetConversationMemberListResponseBody) obj;
        if (unknownFields().equals(batchGetConversationMemberListResponseBody.unknownFields()) && this.batch_member_list.equals(batchGetConversationMemberListResponseBody.batch_member_list)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationMemberListResponseBody(List<ConversationMemberList> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.batch_member_list = Internal.immutableCopyOf("batch_member_list", list);
    }
}
