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
public final class GetTicketResponseBody extends Message<GetTicketResponseBody, Builder> {
    public static final ProtoAdapter<GetTicketResponseBody> ADAPTER = new ProtoAdapter_GetTicketResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ticket;

    public static final class ProtoAdapter_GetTicketResponseBody extends ProtoAdapter<GetTicketResponseBody> {
        public ProtoAdapter_GetTicketResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetTicketResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetTicketResponseBody redact(GetTicketResponseBody getTicketResponseBody) {
            Builder builderNewBuilder = getTicketResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetTicketResponseBody getTicketResponseBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, getTicketResponseBody.ticket) + getTicketResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetTicketResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ticket(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetTicketResponseBody getTicketResponseBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getTicketResponseBody.ticket);
            protoWriter.writeBytes(getTicketResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetTicketResponseBody, Builder> {
        public String ticket;

        @Override // com.squareup.wire.Message.Builder
        public GetTicketResponseBody build() {
            return new GetTicketResponseBody(this.ticket, buildUnknownFields());
        }

        public Builder ticket(String str) {
            this.ticket = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.ticket;
            if (str != null) {
                iHashCode = str.hashCode();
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
        builder.ticket = this.ticket;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.ticket != null) {
            sb.append(", ticket=");
            sb.append(this.ticket);
        }
        sb.replace(0, 2, "GetTicketResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetTicketResponseBody(String str) {
        this(str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetTicketResponseBody)) {
            return false;
        }
        GetTicketResponseBody getTicketResponseBody = (GetTicketResponseBody) obj;
        if (unknownFields().equals(getTicketResponseBody.unknownFields()) && Internal.equals(this.ticket, getTicketResponseBody.ticket)) {
            return true;
        }
        return false;
    }

    public GetTicketResponseBody(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ticket = str;
    }
}
