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
public final class BatchGetConversationAuditUnreadResponseBody extends Message<BatchGetConversationAuditUnreadResponseBody, Builder> {
    public static final ProtoAdapter<BatchGetConversationAuditUnreadResponseBody> ADAPTER = new ProtoAdapter_BatchGetConversationAuditUnreadResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationApplyInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Map<Long, ConversationApplyInfo> last_apply_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, Long> unread_count;

    public static final class Builder extends Message.Builder<BatchGetConversationAuditUnreadResponseBody, Builder> {
        public Map<Long, Long> unread_count = Internal.newMutableMap();
        public Map<String, String> ext = Internal.newMutableMap();
        public Map<Long, ConversationApplyInfo> last_apply_info = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationAuditUnreadResponseBody build() {
            return new BatchGetConversationAuditUnreadResponseBody(this.unread_count, this.ext, this.last_apply_info, buildUnknownFields());
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder last_apply_info(Map<Long, ConversationApplyInfo> map) {
            Internal.checkElementsNotNull(map);
            this.last_apply_info = map;
            return this;
        }

        public Builder unread_count(Map<Long, Long> map) {
            Internal.checkElementsNotNull(map);
            this.unread_count = map;
            return this;
        }
    }

    public static final class ProtoAdapter_BatchGetConversationAuditUnreadResponseBody extends ProtoAdapter<BatchGetConversationAuditUnreadResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;
        public final ProtoAdapter<Map<Long, ConversationApplyInfo>> last_apply_info;
        public final ProtoAdapter<Map<Long, Long>> unread_count;

        public ProtoAdapter_BatchGetConversationAuditUnreadResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationAuditUnreadResponseBody.class);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            this.unread_count = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter2, protoAdapter2);
            this.last_apply_info = ProtoAdapter.newMapAdapter(protoAdapter, ConversationApplyInfo.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationAuditUnreadResponseBody redact(BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody) {
            Builder builderNewBuilder = batchGetConversationAuditUnreadResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.last_apply_info, ConversationApplyInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody) {
            return this.unread_count.encodedSizeWithTag(1, batchGetConversationAuditUnreadResponseBody.unread_count) + this.ext.encodedSizeWithTag(2, batchGetConversationAuditUnreadResponseBody.ext) + this.last_apply_info.encodedSizeWithTag(3, batchGetConversationAuditUnreadResponseBody.last_apply_info) + batchGetConversationAuditUnreadResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationAuditUnreadResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.last_apply_info.putAll(this.last_apply_info.decode(protoReader));
                            }
                        } else {
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.unread_count.putAll(this.unread_count.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody) {
            this.unread_count.encodeWithTag(protoWriter, 1, batchGetConversationAuditUnreadResponseBody.unread_count);
            this.ext.encodeWithTag(protoWriter, 2, batchGetConversationAuditUnreadResponseBody.ext);
            this.last_apply_info.encodeWithTag(protoWriter, 3, batchGetConversationAuditUnreadResponseBody.last_apply_info);
            protoWriter.writeBytes(batchGetConversationAuditUnreadResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.unread_count.hashCode()) * 37) + this.ext.hashCode()) * 37) + this.last_apply_info.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.unread_count = Internal.copyOf("unread_count", this.unread_count);
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.last_apply_info = Internal.copyOf("last_apply_info", this.last_apply_info);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.unread_count.isEmpty()) {
            sb.append(", unread_count=");
            sb.append(this.unread_count);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (!this.last_apply_info.isEmpty()) {
            sb.append(", last_apply_info=");
            sb.append(this.last_apply_info);
        }
        sb.replace(0, 2, "BatchGetConversationAuditUnreadResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationAuditUnreadResponseBody)) {
            return false;
        }
        BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody = (BatchGetConversationAuditUnreadResponseBody) obj;
        if (unknownFields().equals(batchGetConversationAuditUnreadResponseBody.unknownFields()) && this.unread_count.equals(batchGetConversationAuditUnreadResponseBody.unread_count) && this.ext.equals(batchGetConversationAuditUnreadResponseBody.ext) && this.last_apply_info.equals(batchGetConversationAuditUnreadResponseBody.last_apply_info)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationAuditUnreadResponseBody(Map<Long, Long> map, Map<String, String> map2, Map<Long, ConversationApplyInfo> map3) {
        this(map, map2, map3, ByteString.EMPTY);
    }

    public BatchGetConversationAuditUnreadResponseBody(Map<Long, Long> map, Map<String, String> map2, Map<Long, ConversationApplyInfo> map3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.unread_count = Internal.immutableCopyOf("unread_count", map);
        this.ext = Internal.immutableCopyOf("ext", map2);
        this.last_apply_info = Internal.immutableCopyOf("last_apply_info", map3);
    }
}
