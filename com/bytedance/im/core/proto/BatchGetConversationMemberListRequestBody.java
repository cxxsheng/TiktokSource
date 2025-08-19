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
public final class BatchGetConversationMemberListRequestBody extends Message<BatchGetConversationMemberListRequestBody, Builder> {
    public static final ProtoAdapter<BatchGetConversationMemberListRequestBody> ADAPTER = new ProtoAdapter_BatchGetConversationMemberListRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationMemberListRequestBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GetConversationMemberListRequestBody> batch_member_list;

    public static final class ProtoAdapter_BatchGetConversationMemberListRequestBody extends ProtoAdapter<BatchGetConversationMemberListRequestBody> {
        public ProtoAdapter_BatchGetConversationMemberListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationMemberListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationMemberListRequestBody batchGetConversationMemberListRequestBody) {
            return GetConversationMemberListRequestBody.ADAPTER.asRepeated().encodedSizeWithTag(1, batchGetConversationMemberListRequestBody.batch_member_list) + batchGetConversationMemberListRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationMemberListRequestBody redact(BatchGetConversationMemberListRequestBody batchGetConversationMemberListRequestBody) {
            Builder builderNewBuilder = batchGetConversationMemberListRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.batch_member_list, GetConversationMemberListRequestBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationMemberListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.batch_member_list.add(GetConversationMemberListRequestBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetConversationMemberListRequestBody batchGetConversationMemberListRequestBody) {
            GetConversationMemberListRequestBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchGetConversationMemberListRequestBody.batch_member_list);
            protoWriter.writeBytes(batchGetConversationMemberListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetConversationMemberListRequestBody, Builder> {
        public List<GetConversationMemberListRequestBody> batch_member_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationMemberListRequestBody build() {
            return new BatchGetConversationMemberListRequestBody(this.batch_member_list, buildUnknownFields());
        }

        public Builder batch_member_list(List<GetConversationMemberListRequestBody> list) {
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
        sb.replace(0, 2, "BatchGetConversationMemberListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetConversationMemberListRequestBody(List<GetConversationMemberListRequestBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationMemberListRequestBody)) {
            return false;
        }
        BatchGetConversationMemberListRequestBody batchGetConversationMemberListRequestBody = (BatchGetConversationMemberListRequestBody) obj;
        if (unknownFields().equals(batchGetConversationMemberListRequestBody.unknownFields()) && this.batch_member_list.equals(batchGetConversationMemberListRequestBody.batch_member_list)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationMemberListRequestBody(List<GetConversationMemberListRequestBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.batch_member_list = Internal.immutableCopyOf("batch_member_list", list);
    }
}
