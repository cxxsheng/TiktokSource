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
public final class BatchUpsertConversationSettingExtInfoResponseBody extends Message<BatchUpsertConversationSettingExtInfoResponseBody, Builder> {
    public static final ProtoAdapter<BatchUpsertConversationSettingExtInfoResponseBody> ADAPTER = new ProtoAdapter_BatchUpsertConversationSettingExtInfoResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> fail_conversation_short_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationSettingInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationSettingInfo> success_setting_infos;

    public static final class ProtoAdapter_BatchUpsertConversationSettingExtInfoResponseBody extends ProtoAdapter<BatchUpsertConversationSettingExtInfoResponseBody> {
        public ProtoAdapter_BatchUpsertConversationSettingExtInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUpsertConversationSettingExtInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpsertConversationSettingExtInfoResponseBody redact(BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody) {
            Builder builderNewBuilder = batchUpsertConversationSettingExtInfoResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.success_setting_infos, ConversationSettingInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody) {
            return ConversationSettingInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, batchUpsertConversationSettingExtInfoResponseBody.success_setting_infos) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, batchUpsertConversationSettingExtInfoResponseBody.fail_conversation_short_ids) + ProtoAdapter.INT32.encodedSizeWithTag(3, batchUpsertConversationSettingExtInfoResponseBody.status) + batchUpsertConversationSettingExtInfoResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpsertConversationSettingExtInfoResponseBody decode(ProtoReader protoReader) {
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
                                builder.status(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.fail_conversation_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.success_setting_infos.add(ConversationSettingInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody) {
            ConversationSettingInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchUpsertConversationSettingExtInfoResponseBody.success_setting_infos);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, batchUpsertConversationSettingExtInfoResponseBody.fail_conversation_short_ids);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, batchUpsertConversationSettingExtInfoResponseBody.status);
            protoWriter.writeBytes(batchUpsertConversationSettingExtInfoResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchUpsertConversationSettingExtInfoResponseBody, Builder> {
        public Integer status;
        public List<ConversationSettingInfo> success_setting_infos = Internal.newMutableList();
        public List<Long> fail_conversation_short_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchUpsertConversationSettingExtInfoResponseBody build() {
            return new BatchUpsertConversationSettingExtInfoResponseBody(this.success_setting_infos, this.fail_conversation_short_ids, this.status, buildUnknownFields());
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder fail_conversation_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.fail_conversation_short_ids = list;
            return this;
        }

        public Builder success_setting_infos(List<ConversationSettingInfo> list) {
            Internal.checkElementsNotNull(list);
            this.success_setting_infos = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.success_setting_infos.hashCode()) * 37) + this.fail_conversation_short_ids.hashCode()) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode = num.hashCode();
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
        builder.success_setting_infos = Internal.copyOf("success_setting_infos", this.success_setting_infos);
        builder.fail_conversation_short_ids = Internal.copyOf("fail_conversation_short_ids", this.fail_conversation_short_ids);
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.success_setting_infos.isEmpty()) {
            sb.append(", success_setting_infos=");
            sb.append(this.success_setting_infos);
        }
        if (!this.fail_conversation_short_ids.isEmpty()) {
            sb.append(", fail_conversation_short_ids=");
            sb.append(this.fail_conversation_short_ids);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        sb.replace(0, 2, "BatchUpsertConversationSettingExtInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUpsertConversationSettingExtInfoResponseBody)) {
            return false;
        }
        BatchUpsertConversationSettingExtInfoResponseBody batchUpsertConversationSettingExtInfoResponseBody = (BatchUpsertConversationSettingExtInfoResponseBody) obj;
        if (unknownFields().equals(batchUpsertConversationSettingExtInfoResponseBody.unknownFields()) && this.success_setting_infos.equals(batchUpsertConversationSettingExtInfoResponseBody.success_setting_infos) && this.fail_conversation_short_ids.equals(batchUpsertConversationSettingExtInfoResponseBody.fail_conversation_short_ids) && Internal.equals(this.status, batchUpsertConversationSettingExtInfoResponseBody.status)) {
            return true;
        }
        return false;
    }

    public BatchUpsertConversationSettingExtInfoResponseBody(List<ConversationSettingInfo> list, List<Long> list2, Integer num) {
        this(list, list2, num, ByteString.EMPTY);
    }

    public BatchUpsertConversationSettingExtInfoResponseBody(List<ConversationSettingInfo> list, List<Long> list2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.success_setting_infos = Internal.immutableCopyOf("success_setting_infos", list);
        this.fail_conversation_short_ids = Internal.immutableCopyOf("fail_conversation_short_ids", list2);
        this.status = num;
    }
}
