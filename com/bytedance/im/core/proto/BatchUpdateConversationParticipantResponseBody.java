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
public final class BatchUpdateConversationParticipantResponseBody extends Message<BatchUpdateConversationParticipantResponseBody, Builder> {
    public static final ProtoAdapter<BatchUpdateConversationParticipantResponseBody> ADAPTER = new ProtoAdapter_BatchUpdateConversationParticipantResponseBody();
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateConversationParticipantResult#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UpdateConversationParticipantResult> callback_failed_participants;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateConversationParticipantResult#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<UpdateConversationParticipantResult> failed_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> failed_participants;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateConversationParticipantResult#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UpdateConversationParticipantResult> success_participants;

    public static final class ProtoAdapter_BatchUpdateConversationParticipantResponseBody extends ProtoAdapter<BatchUpdateConversationParticipantResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BatchUpdateConversationParticipantResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchUpdateConversationParticipantResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateConversationParticipantResponseBody redact(BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody) {
            Builder builderNewBuilder = batchUpdateConversationParticipantResponseBody.newBuilder();
            List<UpdateConversationParticipantResult> list = builderNewBuilder.success_participants;
            ProtoAdapter<UpdateConversationParticipantResult> protoAdapter = UpdateConversationParticipantResult.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(builderNewBuilder.callback_failed_participants, protoAdapter);
            Internal.redactElements(builderNewBuilder.failed_infos, protoAdapter);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody) {
            ProtoAdapter<UpdateConversationParticipantResult> protoAdapter = UpdateConversationParticipantResult.ADAPTER;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, batchUpdateConversationParticipantResponseBody.success_participants) + protoAdapter.asRepeated().encodedSizeWithTag(2, batchUpdateConversationParticipantResponseBody.callback_failed_participants);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.asRepeated().encodedSizeWithTag(3, batchUpdateConversationParticipantResponseBody.failed_participants) + protoAdapter2.encodedSizeWithTag(4, batchUpdateConversationParticipantResponseBody.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(5, batchUpdateConversationParticipantResponseBody.check_message) + protoAdapter.asRepeated().encodedSizeWithTag(6, batchUpdateConversationParticipantResponseBody.failed_infos) + this.ext.encodedSizeWithTag(7, batchUpdateConversationParticipantResponseBody.ext) + batchUpdateConversationParticipantResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchUpdateConversationParticipantResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.success_participants.add(UpdateConversationParticipantResult.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.callback_failed_participants.add(UpdateConversationParticipantResult.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.failed_participants.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.failed_infos.add(UpdateConversationParticipantResult.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody) {
            ProtoAdapter<UpdateConversationParticipantResult> protoAdapter = UpdateConversationParticipantResult.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, batchUpdateConversationParticipantResponseBody.success_participants);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, batchUpdateConversationParticipantResponseBody.callback_failed_participants);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 3, batchUpdateConversationParticipantResponseBody.failed_participants);
            protoAdapter2.encodeWithTag(protoWriter, 4, batchUpdateConversationParticipantResponseBody.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, batchUpdateConversationParticipantResponseBody.check_message);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, batchUpdateConversationParticipantResponseBody.failed_infos);
            this.ext.encodeWithTag(protoWriter, 7, batchUpdateConversationParticipantResponseBody.ext);
            protoWriter.writeBytes(batchUpdateConversationParticipantResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchUpdateConversationParticipantResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public List<UpdateConversationParticipantResult> success_participants = Internal.newMutableList();
        public List<UpdateConversationParticipantResult> callback_failed_participants = Internal.newMutableList();
        public List<Long> failed_participants = Internal.newMutableList();
        public List<UpdateConversationParticipantResult> failed_infos = Internal.newMutableList();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BatchUpdateConversationParticipantResponseBody build() {
            return new BatchUpdateConversationParticipantResponseBody(this.success_participants, this.callback_failed_participants, this.failed_participants, this.check_code, this.check_message, this.failed_infos, this.ext, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder callback_failed_participants(List<UpdateConversationParticipantResult> list) {
            Internal.checkElementsNotNull(list);
            this.callback_failed_participants = list;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder failed_infos(List<UpdateConversationParticipantResult> list) {
            Internal.checkElementsNotNull(list);
            this.failed_infos = list;
            return this;
        }

        public Builder failed_participants(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_participants = list;
            return this;
        }

        public Builder success_participants(List<UpdateConversationParticipantResult> list) {
            Internal.checkElementsNotNull(list);
            this.success_participants = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((((unknownFields().hashCode() * 37) + this.success_participants.hashCode()) * 37) + this.callback_failed_participants.hashCode()) * 37) + this.failed_participants.hashCode()) * 37;
            Long l = this.check_code;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode3 = str.hashCode();
            }
            int iHashCode4 = ((((i2 + iHashCode3) * 37) + this.failed_infos.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.success_participants = Internal.copyOf("success_participants", this.success_participants);
        builder.callback_failed_participants = Internal.copyOf("callback_failed_participants", this.callback_failed_participants);
        builder.failed_participants = Internal.copyOf("failed_participants", this.failed_participants);
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.failed_infos = Internal.copyOf("failed_infos", this.failed_infos);
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.success_participants.isEmpty()) {
            sb.append(", success_participants=");
            sb.append(this.success_participants);
        }
        if (!this.callback_failed_participants.isEmpty()) {
            sb.append(", callback_failed_participants=");
            sb.append(this.callback_failed_participants);
        }
        if (!this.failed_participants.isEmpty()) {
            sb.append(", failed_participants=");
            sb.append(this.failed_participants);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        if (!this.failed_infos.isEmpty()) {
            sb.append(", failed_infos=");
            sb.append(this.failed_infos);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "BatchUpdateConversationParticipantResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchUpdateConversationParticipantResponseBody)) {
            return false;
        }
        BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody = (BatchUpdateConversationParticipantResponseBody) obj;
        if (unknownFields().equals(batchUpdateConversationParticipantResponseBody.unknownFields()) && this.success_participants.equals(batchUpdateConversationParticipantResponseBody.success_participants) && this.callback_failed_participants.equals(batchUpdateConversationParticipantResponseBody.callback_failed_participants) && this.failed_participants.equals(batchUpdateConversationParticipantResponseBody.failed_participants) && Internal.equals(this.check_code, batchUpdateConversationParticipantResponseBody.check_code) && Internal.equals(this.check_message, batchUpdateConversationParticipantResponseBody.check_message) && this.failed_infos.equals(batchUpdateConversationParticipantResponseBody.failed_infos) && this.ext.equals(batchUpdateConversationParticipantResponseBody.ext)) {
            return true;
        }
        return false;
    }

    public BatchUpdateConversationParticipantResponseBody(List<UpdateConversationParticipantResult> list, List<UpdateConversationParticipantResult> list2, List<Long> list3, Long l, String str, List<UpdateConversationParticipantResult> list4, Map<String, String> map) {
        this(list, list2, list3, l, str, list4, map, ByteString.EMPTY);
    }

    public BatchUpdateConversationParticipantResponseBody(List<UpdateConversationParticipantResult> list, List<UpdateConversationParticipantResult> list2, List<Long> list3, Long l, String str, List<UpdateConversationParticipantResult> list4, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.success_participants = Internal.immutableCopyOf("success_participants", list);
        this.callback_failed_participants = Internal.immutableCopyOf("callback_failed_participants", list2);
        this.failed_participants = Internal.immutableCopyOf("failed_participants", list3);
        this.check_code = l;
        this.check_message = str;
        this.failed_infos = Internal.immutableCopyOf("failed_infos", list4);
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
