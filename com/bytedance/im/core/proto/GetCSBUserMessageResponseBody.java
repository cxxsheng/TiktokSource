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
public final class GetCSBUserMessageResponseBody extends Message<GetCSBUserMessageResponseBody, Builder> {
    public static final ProtoAdapter<GetCSBUserMessageResponseBody> ADAPTER = new ProtoAdapter_GetCSBUserMessageResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.GetCSBRecentMessageRespBody#ADAPTER", tag = 1)
    public final GetCSBRecentMessageRespBody messages;

    public static final class ProtoAdapter_GetCSBUserMessageResponseBody extends ProtoAdapter<GetCSBUserMessageResponseBody> {
        public ProtoAdapter_GetCSBUserMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBUserMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBUserMessageResponseBody getCSBUserMessageResponseBody) {
            return GetCSBRecentMessageRespBody.ADAPTER.encodedSizeWithTag(1, getCSBUserMessageResponseBody.messages) + getCSBUserMessageResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBUserMessageResponseBody redact(GetCSBUserMessageResponseBody getCSBUserMessageResponseBody) {
            Builder builderNewBuilder = getCSBUserMessageResponseBody.newBuilder();
            GetCSBRecentMessageRespBody getCSBRecentMessageRespBody = builderNewBuilder.messages;
            if (getCSBRecentMessageRespBody != null) {
                builderNewBuilder.messages = GetCSBRecentMessageRespBody.ADAPTER.redact(getCSBRecentMessageRespBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBUserMessageResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.messages(GetCSBRecentMessageRespBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCSBUserMessageResponseBody getCSBUserMessageResponseBody) {
            GetCSBRecentMessageRespBody.ADAPTER.encodeWithTag(protoWriter, 1, getCSBUserMessageResponseBody.messages);
            protoWriter.writeBytes(getCSBUserMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCSBUserMessageResponseBody, Builder> {
        public GetCSBRecentMessageRespBody messages;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBUserMessageResponseBody build() {
            return new GetCSBUserMessageResponseBody(this.messages, buildUnknownFields());
        }

        public Builder messages(GetCSBRecentMessageRespBody getCSBRecentMessageRespBody) {
            this.messages = getCSBRecentMessageRespBody;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            GetCSBRecentMessageRespBody getCSBRecentMessageRespBody = this.messages;
            if (getCSBRecentMessageRespBody != null) {
                iHashCode = getCSBRecentMessageRespBody.hashCode();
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
        builder.messages = this.messages;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.messages != null) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.replace(0, 2, "GetCSBUserMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetCSBUserMessageResponseBody(GetCSBRecentMessageRespBody getCSBRecentMessageRespBody) {
        this(getCSBRecentMessageRespBody, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBUserMessageResponseBody)) {
            return false;
        }
        GetCSBUserMessageResponseBody getCSBUserMessageResponseBody = (GetCSBUserMessageResponseBody) obj;
        if (unknownFields().equals(getCSBUserMessageResponseBody.unknownFields()) && Internal.equals(this.messages, getCSBUserMessageResponseBody.messages)) {
            return true;
        }
        return false;
    }

    public GetCSBUserMessageResponseBody(GetCSBRecentMessageRespBody getCSBRecentMessageRespBody, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = getCSBRecentMessageRespBody;
    }
}
