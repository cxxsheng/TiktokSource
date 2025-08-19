package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetAllRobotsRequestBody extends Message<GetAllRobotsRequestBody, Builder> {
    public static final ProtoAdapter<GetAllRobotsRequestBody> ADAPTER = new ProtoAdapter_GetAllRobotsRequestBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_GetAllRobotsRequestBody extends ProtoAdapter<GetAllRobotsRequestBody> {
        public ProtoAdapter_GetAllRobotsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetAllRobotsRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetAllRobotsRequestBody getAllRobotsRequestBody) {
            return getAllRobotsRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetAllRobotsRequestBody redact(GetAllRobotsRequestBody getAllRobotsRequestBody) {
            Builder builderNewBuilder = getAllRobotsRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetAllRobotsRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetAllRobotsRequestBody getAllRobotsRequestBody) {
            protoWriter.writeBytes(getAllRobotsRequestBody.unknownFields());
        }
    }

    public GetAllRobotsRequestBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GetAllRobotsRequestBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public GetAllRobotsRequestBody build() {
            return new GetAllRobotsRequestBody(buildUnknownFields());
        }
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.replace(0, 2, "GetAllRobotsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof GetAllRobotsRequestBody;
    }

    public GetAllRobotsRequestBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
