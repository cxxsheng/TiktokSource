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
public final class CancelAccountRequestBody extends Message<CancelAccountRequestBody, Builder> {
    public static final ProtoAdapter<CancelAccountRequestBody> ADAPTER = new ProtoAdapter_CancelAccountRequestBody();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long user_id;

    public static final class ProtoAdapter_CancelAccountRequestBody extends ProtoAdapter<CancelAccountRequestBody> {
        public ProtoAdapter_CancelAccountRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CancelAccountRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CancelAccountRequestBody redact(CancelAccountRequestBody cancelAccountRequestBody) {
            Builder builderNewBuilder = cancelAccountRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CancelAccountRequestBody cancelAccountRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, cancelAccountRequestBody.user_id) + cancelAccountRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CancelAccountRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CancelAccountRequestBody cancelAccountRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, cancelAccountRequestBody.user_id);
            protoWriter.writeBytes(cancelAccountRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CancelAccountRequestBody, Builder> {
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public CancelAccountRequestBody build() {
            Long l = this.user_id;
            if (l != null) {
                return new CancelAccountRequestBody(this.user_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_id");
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.user_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.replace(0, 2, "CancelAccountRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public CancelAccountRequestBody(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CancelAccountRequestBody)) {
            return false;
        }
        CancelAccountRequestBody cancelAccountRequestBody = (CancelAccountRequestBody) obj;
        if (unknownFields().equals(cancelAccountRequestBody.unknownFields()) && this.user_id.equals(cancelAccountRequestBody.user_id)) {
            return true;
        }
        return false;
    }

    public CancelAccountRequestBody(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
    }
}
