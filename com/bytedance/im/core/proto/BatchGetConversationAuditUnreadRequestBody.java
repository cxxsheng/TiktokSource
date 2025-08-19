package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BatchGetConversationAuditUnreadRequestBody extends Message<BatchGetConversationAuditUnreadRequestBody, Builder> {
    public static final ProtoAdapter<BatchGetConversationAuditUnreadRequestBody> ADAPTER = new ProtoAdapter_BatchGetConversationAuditUnreadRequestBody();
    public static final Boolean DEFAULT_NEED_LAST_APPLY_INFO = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean need_last_apply_info;

    public static final class Builder extends Message.Builder<BatchGetConversationAuditUnreadRequestBody, Builder> {
        public Boolean need_last_apply_info;
        public List<Long> conv_short_id = Internal.newMutableList();
        public Map<String, String> biz_ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationAuditUnreadRequestBody build() {
            return new BatchGetConversationAuditUnreadRequestBody(this.conv_short_id, this.biz_ext, this.need_last_apply_info, buildUnknownFields());
        }

        public Builder need_last_apply_info(Boolean bool) {
            this.need_last_apply_info = bool;
            return this;
        }

        public Builder biz_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.biz_ext = map;
            return this;
        }

        public Builder conv_short_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.conv_short_id = list;
            return this;
        }
    }

    public static final class ProtoAdapter_BatchGetConversationAuditUnreadRequestBody extends ProtoAdapter<BatchGetConversationAuditUnreadRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;

        public ProtoAdapter_BatchGetConversationAuditUnreadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationAuditUnreadRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationAuditUnreadRequestBody redact(BatchGetConversationAuditUnreadRequestBody batchGetConversationAuditUnreadRequestBody) {
            Builder builderNewBuilder = batchGetConversationAuditUnreadRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationAuditUnreadRequestBody batchGetConversationAuditUnreadRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, batchGetConversationAuditUnreadRequestBody.conv_short_id) + this.biz_ext.encodedSizeWithTag(2, batchGetConversationAuditUnreadRequestBody.biz_ext) + ProtoAdapter.BOOL.encodedSizeWithTag(3, batchGetConversationAuditUnreadRequestBody.need_last_apply_info) + batchGetConversationAuditUnreadRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationAuditUnreadRequestBody decode(ProtoReader protoReader) {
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
                                builder.need_last_apply_info(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, BatchGetConversationAuditUnreadRequestBody batchGetConversationAuditUnreadRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, batchGetConversationAuditUnreadRequestBody.conv_short_id);
            this.biz_ext.encodeWithTag(protoWriter, 2, batchGetConversationAuditUnreadRequestBody.biz_ext);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, batchGetConversationAuditUnreadRequestBody.need_last_apply_info);
            protoWriter.writeBytes(batchGetConversationAuditUnreadRequestBody.unknownFields());
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.conv_short_id.hashCode()) * 37) + this.biz_ext.hashCode()) * 37;
            Boolean bool = this.need_last_apply_info;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = Internal.copyOf("conv_short_id", this.conv_short_id);
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.need_last_apply_info = this.need_last_apply_info;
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
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        if (this.need_last_apply_info != null) {
            sb.append(", need_last_apply_info=");
            sb.append(this.need_last_apply_info);
        }
        sb.replace(0, 2, "BatchGetConversationAuditUnreadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationAuditUnreadRequestBody)) {
            return false;
        }
        BatchGetConversationAuditUnreadRequestBody batchGetConversationAuditUnreadRequestBody = (BatchGetConversationAuditUnreadRequestBody) obj;
        if (unknownFields().equals(batchGetConversationAuditUnreadRequestBody.unknownFields()) && this.conv_short_id.equals(batchGetConversationAuditUnreadRequestBody.conv_short_id) && this.biz_ext.equals(batchGetConversationAuditUnreadRequestBody.biz_ext) && Internal.equals(this.need_last_apply_info, batchGetConversationAuditUnreadRequestBody.need_last_apply_info)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationAuditUnreadRequestBody(List<Long> list, Map<String, String> map, Boolean bool) {
        this(list, map, bool, ByteString.EMPTY);
    }

    public BatchGetConversationAuditUnreadRequestBody(List<Long> list, Map<String, String> map, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = Internal.immutableCopyOf("conv_short_id", list);
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map);
        this.need_last_apply_info = bool;
    }
}
