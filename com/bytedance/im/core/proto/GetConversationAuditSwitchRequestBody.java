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
public final class GetConversationAuditSwitchRequestBody extends Message<GetConversationAuditSwitchRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;
    public static final ProtoAdapter<GetConversationAuditSwitchRequestBody> ADAPTER = new ProtoAdapter_GetConversationAuditSwitchRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;

    public static final class ProtoAdapter_GetConversationAuditSwitchRequestBody extends ProtoAdapter<GetConversationAuditSwitchRequestBody> {
        public ProtoAdapter_GetConversationAuditSwitchRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationAuditSwitchRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditSwitchRequestBody redact(GetConversationAuditSwitchRequestBody getConversationAuditSwitchRequestBody) {
            Builder builderNewBuilder = getConversationAuditSwitchRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationAuditSwitchRequestBody getConversationAuditSwitchRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getConversationAuditSwitchRequestBody.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, getConversationAuditSwitchRequestBody.conversation_type) + getConversationAuditSwitchRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditSwitchRequestBody decode(ProtoReader protoReader) {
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
                        builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationAuditSwitchRequestBody getConversationAuditSwitchRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getConversationAuditSwitchRequestBody.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getConversationAuditSwitchRequestBody.conversation_type);
            protoWriter.writeBytes(getConversationAuditSwitchRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationAuditSwitchRequestBody, Builder> {
        public Long conv_short_id;
        public Integer conversation_type;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationAuditSwitchRequestBody build() {
            return new GetConversationAuditSwitchRequestBody(this.conv_short_id, this.conversation_type, buildUnknownFields());
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.conversation_type = this.conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.conv_short_id;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.replace(0, 2, "GetConversationAuditSwitchRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationAuditSwitchRequestBody)) {
            return false;
        }
        GetConversationAuditSwitchRequestBody getConversationAuditSwitchRequestBody = (GetConversationAuditSwitchRequestBody) obj;
        if (unknownFields().equals(getConversationAuditSwitchRequestBody.unknownFields()) && Internal.equals(this.conv_short_id, getConversationAuditSwitchRequestBody.conv_short_id) && Internal.equals(this.conversation_type, getConversationAuditSwitchRequestBody.conversation_type)) {
            return true;
        }
        return false;
    }

    public GetConversationAuditSwitchRequestBody(Long l, Integer num) {
        this(l, num, ByteString.EMPTY);
    }

    public GetConversationAuditSwitchRequestBody(Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.conversation_type = num;
    }
}
