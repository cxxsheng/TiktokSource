package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MarkConversationMessageReadRequestBody extends Message<MarkConversationMessageReadRequestBody, Builder> {
    public static final ProtoAdapter<MarkConversationMessageReadRequestBody> ADAPTER = new ProtoAdapter_MarkConversationMessageReadRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_RECEIVER_INDEX = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long receiver_index;

    public static final class ProtoAdapter_MarkConversationMessageReadRequestBody extends ProtoAdapter<MarkConversationMessageReadRequestBody> {
        public ProtoAdapter_MarkConversationMessageReadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkConversationMessageReadRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationMessageReadRequestBody redact(MarkConversationMessageReadRequestBody markConversationMessageReadRequestBody) {
            Builder builderNewBuilder = markConversationMessageReadRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkConversationMessageReadRequestBody markConversationMessageReadRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, markConversationMessageReadRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, markConversationMessageReadRequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(3, markConversationMessageReadRequestBody.receiver_index) + markConversationMessageReadRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationMessageReadRequestBody decode(ProtoReader protoReader) {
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
                                builder.receiver_index(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MarkConversationMessageReadRequestBody markConversationMessageReadRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, markConversationMessageReadRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, markConversationMessageReadRequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 3, markConversationMessageReadRequestBody.receiver_index);
            protoWriter.writeBytes(markConversationMessageReadRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.receiver_index = this.receiver_index;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<MarkConversationMessageReadRequestBody, Builder> {
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long receiver_index;

        @Override // com.squareup.wire.Message.Builder
        public MarkConversationMessageReadRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.receiver_index != null) {
                return new MarkConversationMessageReadRequestBody(this.conversation_short_id, this.conversation_type, this.receiver_index, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.receiver_index, "receiver_index");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder receiver_index(Long l) {
            this.receiver_index = l;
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
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.receiver_index.hashCode();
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
        sb.append(", receiver_index=");
        sb.append(this.receiver_index);
        sb.replace(0, 2, "MarkConversationMessageReadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkConversationMessageReadRequestBody)) {
            return false;
        }
        MarkConversationMessageReadRequestBody markConversationMessageReadRequestBody = (MarkConversationMessageReadRequestBody) obj;
        if (unknownFields().equals(markConversationMessageReadRequestBody.unknownFields()) && this.conversation_short_id.equals(markConversationMessageReadRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, markConversationMessageReadRequestBody.conversation_type) && this.receiver_index.equals(markConversationMessageReadRequestBody.receiver_index)) {
            return true;
        }
        return false;
    }

    public MarkConversationMessageReadRequestBody(Long l, Integer num, Long l2) {
        this(l, num, l2, ByteString.EMPTY);
    }

    public MarkConversationMessageReadRequestBody(Long l, Integer num, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.receiver_index = l2;
    }
}
