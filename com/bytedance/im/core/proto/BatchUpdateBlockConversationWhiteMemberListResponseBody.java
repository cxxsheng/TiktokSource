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
public final class BatchUpdateBlockConversationWhiteMemberListResponseBody extends Message<BatchUpdateBlockConversationWhiteMemberListResponseBody, Builder> {
    public static final ProtoAdapter<BatchUpdateBlockConversationWhiteMemberListResponseBody> ADAPTER = new ProtoAdapter_BatchUpdateBlockConversationWhiteMemberListResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> failed_members;

    public static final class ProtoAdapter_BatchUpdateBlockConversationWhiteMemberListResponseBody extends ProtoAdapter<BatchUpdateBlockConversationWhiteMemberListResponseBody> {
        public ProtoAdapter_BatchUpdateBlockConversationWhiteMemberListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUpdateBlockConversationWhiteMemberListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateBlockConversationWhiteMemberListResponseBody redact(BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody) {
            Builder builderNewBuilder = batchUpdateBlockConversationWhiteMemberListResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, batchUpdateBlockConversationWhiteMemberListResponseBody.failed_members) + batchUpdateBlockConversationWhiteMemberListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateBlockConversationWhiteMemberListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.failed_members.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, batchUpdateBlockConversationWhiteMemberListResponseBody.failed_members);
            protoWriter.writeBytes(batchUpdateBlockConversationWhiteMemberListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchUpdateBlockConversationWhiteMemberListResponseBody, Builder> {
        public List<Long> failed_members = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchUpdateBlockConversationWhiteMemberListResponseBody build() {
            return new BatchUpdateBlockConversationWhiteMemberListResponseBody(this.failed_members, buildUnknownFields());
        }

        public Builder failed_members(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_members = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.failed_members.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_members = Internal.copyOf("failed_members", this.failed_members);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.failed_members.isEmpty()) {
            sb.append(", failed_members=");
            sb.append(this.failed_members);
        }
        sb.replace(0, 2, "BatchUpdateBlockConversationWhiteMemberListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchUpdateBlockConversationWhiteMemberListResponseBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUpdateBlockConversationWhiteMemberListResponseBody)) {
            return false;
        }
        BatchUpdateBlockConversationWhiteMemberListResponseBody batchUpdateBlockConversationWhiteMemberListResponseBody = (BatchUpdateBlockConversationWhiteMemberListResponseBody) obj;
        if (unknownFields().equals(batchUpdateBlockConversationWhiteMemberListResponseBody.unknownFields()) && this.failed_members.equals(batchUpdateBlockConversationWhiteMemberListResponseBody.failed_members)) {
            return true;
        }
        return false;
    }

    public BatchUpdateBlockConversationWhiteMemberListResponseBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_members = Internal.immutableCopyOf("failed_members", list);
    }
}
