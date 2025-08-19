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
public final class MarkMessageReadRequestBody extends Message<MarkMessageReadRequestBody, Builder> {
    public static final ProtoAdapter<MarkMessageReadRequestBody> ADAPTER = new ProtoAdapter_MarkMessageReadRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> message_ids;

    public static final class ProtoAdapter_MarkMessageReadRequestBody extends ProtoAdapter<MarkMessageReadRequestBody> {
        public ProtoAdapter_MarkMessageReadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMessageReadRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageReadRequestBody redact(MarkMessageReadRequestBody markMessageReadRequestBody) {
            Builder builderNewBuilder = markMessageReadRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMessageReadRequestBody markMessageReadRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, markMessageReadRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, markMessageReadRequestBody.conversation_type) + protoAdapter.asRepeated().encodedSizeWithTag(3, markMessageReadRequestBody.message_ids) + markMessageReadRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageReadRequestBody decode(ProtoReader protoReader) {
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
                                builder.message_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkMessageReadRequestBody markMessageReadRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, markMessageReadRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, markMessageReadRequestBody.conversation_type);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, markMessageReadRequestBody.message_ids);
            protoWriter.writeBytes(markMessageReadRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.message_ids = Internal.copyOf("message_ids", this.message_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<MarkMessageReadRequestBody, Builder> {
        public Long conversation_short_id;
        public Integer conversation_type;
        public List<Long> message_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MarkMessageReadRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null) {
                return new MarkMessageReadRequestBody(this.conversation_short_id, this.conversation_type, this.message_ids, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder message_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.message_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.message_ids.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (!this.message_ids.isEmpty()) {
            sb.append(", message_ids=");
            sb.append(this.message_ids);
        }
        sb.replace(0, 2, "MarkMessageReadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMessageReadRequestBody)) {
            return false;
        }
        MarkMessageReadRequestBody markMessageReadRequestBody = (MarkMessageReadRequestBody) obj;
        if (unknownFields().equals(markMessageReadRequestBody.unknownFields()) && this.conversation_short_id.equals(markMessageReadRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, markMessageReadRequestBody.conversation_type) && this.message_ids.equals(markMessageReadRequestBody.message_ids)) {
            return true;
        }
        return false;
    }

    public MarkMessageReadRequestBody(Long l, Integer num, List<Long> list) {
        this(l, num, list, ByteString.EMPTY);
    }

    public MarkMessageReadRequestBody(Long l, Integer num, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.message_ids = Internal.immutableCopyOf("message_ids", list);
    }
}
