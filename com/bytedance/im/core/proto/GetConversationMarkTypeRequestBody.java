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
public final class GetConversationMarkTypeRequestBody extends Message<GetConversationMarkTypeRequestBody, Builder> {
    public static final ProtoAdapter<GetConversationMarkTypeRequestBody> ADAPTER = new ProtoAdapter_GetConversationMarkTypeRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    public static final class ProtoAdapter_GetConversationMarkTypeRequestBody extends ProtoAdapter<GetConversationMarkTypeRequestBody> {
        public ProtoAdapter_GetConversationMarkTypeRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationMarkTypeRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMarkTypeRequestBody redact(GetConversationMarkTypeRequestBody getConversationMarkTypeRequestBody) {
            Builder builderNewBuilder = getConversationMarkTypeRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationMarkTypeRequestBody getConversationMarkTypeRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getConversationMarkTypeRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, getConversationMarkTypeRequestBody.conversation_type) + getConversationMarkTypeRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMarkTypeRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetConversationMarkTypeRequestBody getConversationMarkTypeRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getConversationMarkTypeRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getConversationMarkTypeRequestBody.conversation_type);
            protoWriter.writeBytes(getConversationMarkTypeRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetConversationMarkTypeRequestBody, Builder> {
        public Long conversation_short_id;
        public Integer conversation_type;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationMarkTypeRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null) {
                return new GetConversationMarkTypeRequestBody(this.conversation_short_id, this.conversation_type, buildUnknownFields());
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
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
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
        sb.replace(0, 2, "GetConversationMarkTypeRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationMarkTypeRequestBody)) {
            return false;
        }
        GetConversationMarkTypeRequestBody getConversationMarkTypeRequestBody = (GetConversationMarkTypeRequestBody) obj;
        if (unknownFields().equals(getConversationMarkTypeRequestBody.unknownFields()) && this.conversation_short_id.equals(getConversationMarkTypeRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, getConversationMarkTypeRequestBody.conversation_type)) {
            return true;
        }
        return false;
    }

    public GetConversationMarkTypeRequestBody(Long l, Integer num) {
        this(l, num, ByteString.EMPTY);
    }

    public GetConversationMarkTypeRequestBody(Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.conversation_type = num;
    }
}
