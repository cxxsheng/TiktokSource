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
public final class BatchGetUserConvListReadIndexResponseBody extends Message<BatchGetUserConvListReadIndexResponseBody, Builder> {
    public static final ProtoAdapter<BatchGetUserConvListReadIndexResponseBody> ADAPTER = new ProtoAdapter_BatchGetUserConvListReadIndexResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationReadInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationReadInfo> read_info;

    public static final class ProtoAdapter_BatchGetUserConvListReadIndexResponseBody extends ProtoAdapter<BatchGetUserConvListReadIndexResponseBody> {
        public ProtoAdapter_BatchGetUserConvListReadIndexResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetUserConvListReadIndexResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody) {
            return ConversationReadInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, batchGetUserConvListReadIndexResponseBody.read_info) + batchGetUserConvListReadIndexResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetUserConvListReadIndexResponseBody redact(BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody) {
            Builder builderNewBuilder = batchGetUserConvListReadIndexResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.read_info, ConversationReadInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetUserConvListReadIndexResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.read_info.add(ConversationReadInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody) {
            ConversationReadInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchGetUserConvListReadIndexResponseBody.read_info);
            protoWriter.writeBytes(batchGetUserConvListReadIndexResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetUserConvListReadIndexResponseBody, Builder> {
        public List<ConversationReadInfo> read_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetUserConvListReadIndexResponseBody build() {
            return new BatchGetUserConvListReadIndexResponseBody(this.read_info, buildUnknownFields());
        }

        public Builder read_info(List<ConversationReadInfo> list) {
            Internal.checkElementsNotNull(list);
            this.read_info = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.read_info.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.read_info = Internal.copyOf("read_info", this.read_info);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.read_info.isEmpty()) {
            sb.append(", read_info=");
            sb.append(this.read_info);
        }
        sb.replace(0, 2, "BatchGetUserConvListReadIndexResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetUserConvListReadIndexResponseBody(List<ConversationReadInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetUserConvListReadIndexResponseBody)) {
            return false;
        }
        BatchGetUserConvListReadIndexResponseBody batchGetUserConvListReadIndexResponseBody = (BatchGetUserConvListReadIndexResponseBody) obj;
        if (unknownFields().equals(batchGetUserConvListReadIndexResponseBody.unknownFields()) && this.read_info.equals(batchGetUserConvListReadIndexResponseBody.read_info)) {
            return true;
        }
        return false;
    }

    public BatchGetUserConvListReadIndexResponseBody(List<ConversationReadInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.read_info = Internal.immutableCopyOf("read_info", list);
    }
}
