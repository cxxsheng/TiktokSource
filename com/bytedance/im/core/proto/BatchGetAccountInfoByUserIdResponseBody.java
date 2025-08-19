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
public final class BatchGetAccountInfoByUserIdResponseBody extends Message<BatchGetAccountInfoByUserIdResponseBody, Builder> {
    public static final ProtoAdapter<BatchGetAccountInfoByUserIdResponseBody> ADAPTER = new ProtoAdapter_BatchGetAccountInfoByUserIdResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AccountBaseInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, AccountBaseInfo> account_base_infos;

    public static final class Builder extends Message.Builder<BatchGetAccountInfoByUserIdResponseBody, Builder> {
        public Map<Long, AccountBaseInfo> account_base_infos = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetAccountInfoByUserIdResponseBody build() {
            return new BatchGetAccountInfoByUserIdResponseBody(this.account_base_infos, buildUnknownFields());
        }

        public Builder account_base_infos(Map<Long, AccountBaseInfo> map) {
            Internal.checkElementsNotNull(map);
            this.account_base_infos = map;
            return this;
        }
    }

    public static final class ProtoAdapter_BatchGetAccountInfoByUserIdResponseBody extends ProtoAdapter<BatchGetAccountInfoByUserIdResponseBody> {
        public final ProtoAdapter<Map<Long, AccountBaseInfo>> account_base_infos;

        public ProtoAdapter_BatchGetAccountInfoByUserIdResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetAccountInfoByUserIdResponseBody.class);
            this.account_base_infos = ProtoAdapter.newMapAdapter(ProtoAdapter.INT64, AccountBaseInfo.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody) {
            return this.account_base_infos.encodedSizeWithTag(1, batchGetAccountInfoByUserIdResponseBody.account_base_infos) + batchGetAccountInfoByUserIdResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetAccountInfoByUserIdResponseBody redact(BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody) {
            Builder builderNewBuilder = batchGetAccountInfoByUserIdResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.account_base_infos, AccountBaseInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetAccountInfoByUserIdResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.account_base_infos.putAll(this.account_base_infos.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody) {
            this.account_base_infos.encodeWithTag(protoWriter, 1, batchGetAccountInfoByUserIdResponseBody.account_base_infos);
            protoWriter.writeBytes(batchGetAccountInfoByUserIdResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.account_base_infos.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.account_base_infos = Internal.copyOf("account_base_infos", this.account_base_infos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.account_base_infos.isEmpty()) {
            sb.append(", account_base_infos=");
            sb.append(this.account_base_infos);
        }
        sb.replace(0, 2, "BatchGetAccountInfoByUserIdResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchGetAccountInfoByUserIdResponseBody(Map<Long, AccountBaseInfo> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetAccountInfoByUserIdResponseBody)) {
            return false;
        }
        BatchGetAccountInfoByUserIdResponseBody batchGetAccountInfoByUserIdResponseBody = (BatchGetAccountInfoByUserIdResponseBody) obj;
        if (unknownFields().equals(batchGetAccountInfoByUserIdResponseBody.unknownFields()) && this.account_base_infos.equals(batchGetAccountInfoByUserIdResponseBody.account_base_infos)) {
            return true;
        }
        return false;
    }

    public BatchGetAccountInfoByUserIdResponseBody(Map<Long, AccountBaseInfo> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.account_base_infos = Internal.immutableCopyOf("account_base_infos", map);
    }
}
