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
public final class BatchGetUserConvListReadIndexRequestBody extends Message<BatchGetUserConvListReadIndexRequestBody, Builder> {
    public static final ProtoAdapter<BatchGetUserConvListReadIndexRequestBody> ADAPTER = new ProtoAdapter_BatchGetUserConvListReadIndexRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> conv_short_id;

    public static final class ProtoAdapter_BatchGetUserConvListReadIndexRequestBody extends ProtoAdapter<BatchGetUserConvListReadIndexRequestBody> {
        public ProtoAdapter_BatchGetUserConvListReadIndexRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetUserConvListReadIndexRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetUserConvListReadIndexRequestBody redact(BatchGetUserConvListReadIndexRequestBody batchGetUserConvListReadIndexRequestBody) {
            Builder builderNewBuilder = batchGetUserConvListReadIndexRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetUserConvListReadIndexRequestBody batchGetUserConvListReadIndexRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, batchGetUserConvListReadIndexRequestBody.conv_short_id) + batchGetUserConvListReadIndexRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetUserConvListReadIndexRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conv_short_id.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetUserConvListReadIndexRequestBody batchGetUserConvListReadIndexRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, batchGetUserConvListReadIndexRequestBody.conv_short_id);
            protoWriter.writeBytes(batchGetUserConvListReadIndexRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetUserConvListReadIndexRequestBody, Builder> {
        public List<Long> conv_short_id = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetUserConvListReadIndexRequestBody build() {
            return new BatchGetUserConvListReadIndexRequestBody(this.conv_short_id, buildUnknownFields());
        }

        public Builder conv_short_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.conv_short_id = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conv_short_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = Internal.copyOf("conv_short_id", this.conv_short_id);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conv_short_id.isEmpty()) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        sb.replace(0, 2, "BatchGetUserConvListReadIndexRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetUserConvListReadIndexRequestBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetUserConvListReadIndexRequestBody)) {
            return false;
        }
        BatchGetUserConvListReadIndexRequestBody batchGetUserConvListReadIndexRequestBody = (BatchGetUserConvListReadIndexRequestBody) obj;
        if (unknownFields().equals(batchGetUserConvListReadIndexRequestBody.unknownFields()) && this.conv_short_id.equals(batchGetUserConvListReadIndexRequestBody.conv_short_id)) {
            return true;
        }
        return false;
    }

    public BatchGetUserConvListReadIndexRequestBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = Internal.immutableCopyOf("conv_short_id", list);
    }
}
