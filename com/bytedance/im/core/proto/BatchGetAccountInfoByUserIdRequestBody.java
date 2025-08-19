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
public final class BatchGetAccountInfoByUserIdRequestBody extends Message<BatchGetAccountInfoByUserIdRequestBody, Builder> {
    public static final ProtoAdapter<BatchGetAccountInfoByUserIdRequestBody> ADAPTER = new ProtoAdapter_BatchGetAccountInfoByUserIdRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> user_ids;

    public static final class ProtoAdapter_BatchGetAccountInfoByUserIdRequestBody extends ProtoAdapter<BatchGetAccountInfoByUserIdRequestBody> {
        public ProtoAdapter_BatchGetAccountInfoByUserIdRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetAccountInfoByUserIdRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetAccountInfoByUserIdRequestBody redact(BatchGetAccountInfoByUserIdRequestBody batchGetAccountInfoByUserIdRequestBody) {
            Builder builderNewBuilder = batchGetAccountInfoByUserIdRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetAccountInfoByUserIdRequestBody batchGetAccountInfoByUserIdRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, batchGetAccountInfoByUserIdRequestBody.user_ids) + batchGetAccountInfoByUserIdRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetAccountInfoByUserIdRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.user_ids.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetAccountInfoByUserIdRequestBody batchGetAccountInfoByUserIdRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, batchGetAccountInfoByUserIdRequestBody.user_ids);
            protoWriter.writeBytes(batchGetAccountInfoByUserIdRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetAccountInfoByUserIdRequestBody, Builder> {
        public List<Long> user_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetAccountInfoByUserIdRequestBody build() {
            return new BatchGetAccountInfoByUserIdRequestBody(this.user_ids, buildUnknownFields());
        }

        public Builder user_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.user_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_ids = Internal.copyOf("user_ids", this.user_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.user_ids.isEmpty()) {
            sb.append(", user_ids=");
            sb.append(this.user_ids);
        }
        sb.replace(0, 2, "BatchGetAccountInfoByUserIdRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetAccountInfoByUserIdRequestBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetAccountInfoByUserIdRequestBody)) {
            return false;
        }
        BatchGetAccountInfoByUserIdRequestBody batchGetAccountInfoByUserIdRequestBody = (BatchGetAccountInfoByUserIdRequestBody) obj;
        if (unknownFields().equals(batchGetAccountInfoByUserIdRequestBody.unknownFields()) && this.user_ids.equals(batchGetAccountInfoByUserIdRequestBody.user_ids)) {
            return true;
        }
        return false;
    }

    public BatchGetAccountInfoByUserIdRequestBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_ids = Internal.immutableCopyOf("user_ids", list);
    }
}
