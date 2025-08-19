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
public final class CancelAccountResponseBody extends Message<CancelAccountResponseBody, Builder> {
    public static final ProtoAdapter<CancelAccountResponseBody> ADAPTER = new ProtoAdapter_CancelAccountResponseBody();
    public static final Boolean DEFAULT_CANCEL_RESULT = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 1)
    public final Boolean cancel_result;

    public static final class ProtoAdapter_CancelAccountResponseBody extends ProtoAdapter<CancelAccountResponseBody> {
        public ProtoAdapter_CancelAccountResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CancelAccountResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CancelAccountResponseBody redact(CancelAccountResponseBody cancelAccountResponseBody) {
            Builder builderNewBuilder = cancelAccountResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CancelAccountResponseBody cancelAccountResponseBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, cancelAccountResponseBody.cancel_result) + cancelAccountResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CancelAccountResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.cancel_result(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CancelAccountResponseBody cancelAccountResponseBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, cancelAccountResponseBody.cancel_result);
            protoWriter.writeBytes(cancelAccountResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CancelAccountResponseBody, Builder> {
        public Boolean cancel_result;

        @Override // com.squareup.wire.Message.Builder
        public CancelAccountResponseBody build() {
            Boolean bool = this.cancel_result;
            if (bool != null) {
                return new CancelAccountResponseBody(this.cancel_result, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "cancel_result");
        }

        public Builder cancel_result(Boolean bool) {
            this.cancel_result = bool;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.cancel_result.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cancel_result = this.cancel_result;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", cancel_result=");
        sb.append(this.cancel_result);
        sb.replace(0, 2, "CancelAccountResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public CancelAccountResponseBody(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CancelAccountResponseBody)) {
            return false;
        }
        CancelAccountResponseBody cancelAccountResponseBody = (CancelAccountResponseBody) obj;
        if (unknownFields().equals(cancelAccountResponseBody.unknownFields()) && this.cancel_result.equals(cancelAccountResponseBody.cancel_result)) {
            return true;
        }
        return false;
    }

    public CancelAccountResponseBody(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cancel_result = bool;
    }
}
