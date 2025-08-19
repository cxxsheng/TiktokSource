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
public final class BatchGetConversationParticipantsReadIndexRequestBody extends Message<BatchGetConversationParticipantsReadIndexRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean min_index_required;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationParticipantsReadIndexRequestParam#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<GetConversationParticipantsReadIndexRequestParam> params;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String request_from;
    public static final ProtoAdapter<BatchGetConversationParticipantsReadIndexRequestBody> ADAPTER = new ProtoAdapter_BatchGetConversationParticipantsReadIndexRequestBody();
    public static final Boolean DEFAULT_MIN_INDEX_REQUIRED = Boolean.FALSE;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;

    public static final class ProtoAdapter_BatchGetConversationParticipantsReadIndexRequestBody extends ProtoAdapter<BatchGetConversationParticipantsReadIndexRequestBody> {
        public ProtoAdapter_BatchGetConversationParticipantsReadIndexRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchGetConversationParticipantsReadIndexRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationParticipantsReadIndexRequestBody redact(BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBody) {
            Builder builderNewBuilder = batchGetConversationParticipantsReadIndexRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.params, GetConversationParticipantsReadIndexRequestParam.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, batchGetConversationParticipantsReadIndexRequestBody.conversation_id) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, batchGetConversationParticipantsReadIndexRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(3, batchGetConversationParticipantsReadIndexRequestBody.request_from) + ProtoAdapter.BOOL.encodedSizeWithTag(4, batchGetConversationParticipantsReadIndexRequestBody.min_index_required) + ProtoAdapter.INT32.encodedSizeWithTag(5, batchGetConversationParticipantsReadIndexRequestBody.conversation_type) + GetConversationParticipantsReadIndexRequestParam.ADAPTER.asRepeated().encodedSizeWithTag(6, batchGetConversationParticipantsReadIndexRequestBody.params) + batchGetConversationParticipantsReadIndexRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BatchGetConversationParticipantsReadIndexRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_id.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_short_id.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.request_from(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.min_index_required(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.params.add(GetConversationParticipantsReadIndexRequestParam.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, batchGetConversationParticipantsReadIndexRequestBody.conversation_id);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, batchGetConversationParticipantsReadIndexRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 3, batchGetConversationParticipantsReadIndexRequestBody.request_from);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, batchGetConversationParticipantsReadIndexRequestBody.min_index_required);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, batchGetConversationParticipantsReadIndexRequestBody.conversation_type);
            GetConversationParticipantsReadIndexRequestParam.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, batchGetConversationParticipantsReadIndexRequestBody.params);
            protoWriter.writeBytes(batchGetConversationParticipantsReadIndexRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BatchGetConversationParticipantsReadIndexRequestBody, Builder> {
        public Integer conversation_type;
        public Boolean min_index_required;
        public String request_from;
        public List<String> conversation_id = Internal.newMutableList();
        public List<Long> conversation_short_id = Internal.newMutableList();
        public List<GetConversationParticipantsReadIndexRequestParam> params = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BatchGetConversationParticipantsReadIndexRequestBody build() {
            return new BatchGetConversationParticipantsReadIndexRequestBody(this.conversation_id, this.conversation_short_id, this.request_from, this.min_index_required, this.conversation_type, this.params, buildUnknownFields());
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder min_index_required(Boolean bool) {
            this.min_index_required = bool;
            return this;
        }

        public Builder request_from(String str) {
            this.request_from = str;
            return this;
        }

        public Builder conversation_id(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_id = list;
            return this;
        }

        public Builder conversation_short_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_short_id = list;
            return this;
        }

        public Builder params(List<GetConversationParticipantsReadIndexRequestParam> list) {
            Internal.checkElementsNotNull(list);
            this.params = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = Internal.copyOf("conversation_id", this.conversation_id);
        builder.conversation_short_id = Internal.copyOf("conversation_short_id", this.conversation_short_id);
        builder.request_from = this.request_from;
        builder.min_index_required = this.min_index_required;
        builder.conversation_type = this.conversation_type;
        builder.params = Internal.copyOf("params", this.params);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((((unknownFields().hashCode() * 37) + this.conversation_id.hashCode()) * 37) + this.conversation_short_id.hashCode()) * 37;
            String str = this.request_from;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Boolean bool = this.min_index_required;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode4 = num.hashCode();
            }
            int iHashCode5 = ((i3 + iHashCode4) * 37) + this.params.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversation_id.isEmpty()) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (!this.conversation_short_id.isEmpty()) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.request_from != null) {
            sb.append(", request_from=");
            sb.append(this.request_from);
        }
        if (this.min_index_required != null) {
            sb.append(", min_index_required=");
            sb.append(this.min_index_required);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (!this.params.isEmpty()) {
            sb.append(", params=");
            sb.append(this.params);
        }
        sb.replace(0, 2, "BatchGetConversationParticipantsReadIndexRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchGetConversationParticipantsReadIndexRequestBody)) {
            return false;
        }
        BatchGetConversationParticipantsReadIndexRequestBody batchGetConversationParticipantsReadIndexRequestBody = (BatchGetConversationParticipantsReadIndexRequestBody) obj;
        if (unknownFields().equals(batchGetConversationParticipantsReadIndexRequestBody.unknownFields()) && this.conversation_id.equals(batchGetConversationParticipantsReadIndexRequestBody.conversation_id) && this.conversation_short_id.equals(batchGetConversationParticipantsReadIndexRequestBody.conversation_short_id) && Internal.equals(this.request_from, batchGetConversationParticipantsReadIndexRequestBody.request_from) && Internal.equals(this.min_index_required, batchGetConversationParticipantsReadIndexRequestBody.min_index_required) && Internal.equals(this.conversation_type, batchGetConversationParticipantsReadIndexRequestBody.conversation_type) && this.params.equals(batchGetConversationParticipantsReadIndexRequestBody.params)) {
            return true;
        }
        return false;
    }

    public BatchGetConversationParticipantsReadIndexRequestBody(List<String> list, List<Long> list2, String str, Boolean bool, Integer num, List<GetConversationParticipantsReadIndexRequestParam> list3) {
        this(list, list2, str, bool, num, list3, ByteString.EMPTY);
    }

    public BatchGetConversationParticipantsReadIndexRequestBody(List<String> list, List<Long> list2, String str, Boolean bool, Integer num, List<GetConversationParticipantsReadIndexRequestParam> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = Internal.immutableCopyOf("conversation_id", list);
        this.conversation_short_id = Internal.immutableCopyOf("conversation_short_id", list2);
        this.request_from = str;
        this.min_index_required = bool;
        this.conversation_type = num;
        this.params = Internal.immutableCopyOf("params", list3);
    }
}
