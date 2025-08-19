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
public final class ClearConversationAuditUnreadRequestBody extends Message<ClearConversationAuditUnreadRequestBody, Builder> {
    public static final ProtoAdapter<ClearConversationAuditUnreadRequestBody> ADAPTER = new ProtoAdapter_ClearConversationAuditUnreadRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conv_short_id;

    public static final class ProtoAdapter_ClearConversationAuditUnreadRequestBody extends ProtoAdapter<ClearConversationAuditUnreadRequestBody> {
        public ProtoAdapter_ClearConversationAuditUnreadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClearConversationAuditUnreadRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationAuditUnreadRequestBody redact(ClearConversationAuditUnreadRequestBody clearConversationAuditUnreadRequestBody) {
            Builder builderNewBuilder = clearConversationAuditUnreadRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClearConversationAuditUnreadRequestBody clearConversationAuditUnreadRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, clearConversationAuditUnreadRequestBody.conv_short_id) + clearConversationAuditUnreadRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationAuditUnreadRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ClearConversationAuditUnreadRequestBody clearConversationAuditUnreadRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, clearConversationAuditUnreadRequestBody.conv_short_id);
            protoWriter.writeBytes(clearConversationAuditUnreadRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClearConversationAuditUnreadRequestBody, Builder> {
        public Long conv_short_id;

        @Override // com.squareup.wire.Message.Builder
        public ClearConversationAuditUnreadRequestBody build() {
            return new ClearConversationAuditUnreadRequestBody(this.conv_short_id, buildUnknownFields());
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.conv_short_id;
            if (l != null) {
                iHashCode = l.hashCode();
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
        builder.conv_short_id = this.conv_short_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        sb.replace(0, 2, "ClearConversationAuditUnreadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public ClearConversationAuditUnreadRequestBody(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClearConversationAuditUnreadRequestBody)) {
            return false;
        }
        ClearConversationAuditUnreadRequestBody clearConversationAuditUnreadRequestBody = (ClearConversationAuditUnreadRequestBody) obj;
        if (unknownFields().equals(clearConversationAuditUnreadRequestBody.unknownFields()) && Internal.equals(this.conv_short_id, clearConversationAuditUnreadRequestBody.conv_short_id)) {
            return true;
        }
        return false;
    }

    public ClearConversationAuditUnreadRequestBody(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
    }
}
