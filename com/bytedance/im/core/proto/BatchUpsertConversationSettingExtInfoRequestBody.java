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
public final class BatchUpsertConversationSettingExtInfoRequestBody extends Message<BatchUpsertConversationSettingExtInfoRequestBody, Builder> {
    public static final ProtoAdapter<BatchUpsertConversationSettingExtInfoRequestBody> ADAPTER = new ProtoAdapter_BatchUpsertConversationSettingExtInfoRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.UpsertConversationSettingExtInfoRequestBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UpsertConversationSettingExtInfoRequestBody> upsert_setting_extra_list;

    public static final class ProtoAdapter_BatchUpsertConversationSettingExtInfoRequestBody extends ProtoAdapter<BatchUpsertConversationSettingExtInfoRequestBody> {
        public ProtoAdapter_BatchUpsertConversationSettingExtInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUpsertConversationSettingExtInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUpsertConversationSettingExtInfoRequestBody batchUpsertConversationSettingExtInfoRequestBody) {
            return UpsertConversationSettingExtInfoRequestBody.ADAPTER.asRepeated().encodedSizeWithTag(1, batchUpsertConversationSettingExtInfoRequestBody.upsert_setting_extra_list) + batchUpsertConversationSettingExtInfoRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpsertConversationSettingExtInfoRequestBody redact(BatchUpsertConversationSettingExtInfoRequestBody batchUpsertConversationSettingExtInfoRequestBody) {
            Builder builderNewBuilder = batchUpsertConversationSettingExtInfoRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.upsert_setting_extra_list, UpsertConversationSettingExtInfoRequestBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpsertConversationSettingExtInfoRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.upsert_setting_extra_list.add(UpsertConversationSettingExtInfoRequestBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchUpsertConversationSettingExtInfoRequestBody batchUpsertConversationSettingExtInfoRequestBody) {
            UpsertConversationSettingExtInfoRequestBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, batchUpsertConversationSettingExtInfoRequestBody.upsert_setting_extra_list);
            protoWriter.writeBytes(batchUpsertConversationSettingExtInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchUpsertConversationSettingExtInfoRequestBody, Builder> {
        public List<UpsertConversationSettingExtInfoRequestBody> upsert_setting_extra_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchUpsertConversationSettingExtInfoRequestBody build() {
            return new BatchUpsertConversationSettingExtInfoRequestBody(this.upsert_setting_extra_list, buildUnknownFields());
        }

        public Builder upsert_setting_extra_list(List<UpsertConversationSettingExtInfoRequestBody> list) {
            Internal.checkElementsNotNull(list);
            this.upsert_setting_extra_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.upsert_setting_extra_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.upsert_setting_extra_list = Internal.copyOf("upsert_setting_extra_list", this.upsert_setting_extra_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.upsert_setting_extra_list.isEmpty()) {
            sb.append(", upsert_setting_extra_list=");
            sb.append(this.upsert_setting_extra_list);
        }
        sb.replace(0, 2, "BatchUpsertConversationSettingExtInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public BatchUpsertConversationSettingExtInfoRequestBody(List<UpsertConversationSettingExtInfoRequestBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUpsertConversationSettingExtInfoRequestBody)) {
            return false;
        }
        BatchUpsertConversationSettingExtInfoRequestBody batchUpsertConversationSettingExtInfoRequestBody = (BatchUpsertConversationSettingExtInfoRequestBody) obj;
        if (unknownFields().equals(batchUpsertConversationSettingExtInfoRequestBody.unknownFields()) && this.upsert_setting_extra_list.equals(batchUpsertConversationSettingExtInfoRequestBody.upsert_setting_extra_list)) {
            return true;
        }
        return false;
    }

    public BatchUpsertConversationSettingExtInfoRequestBody(List<UpsertConversationSettingExtInfoRequestBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.upsert_setting_extra_list = Internal.immutableCopyOf("upsert_setting_extra_list", list);
    }
}
