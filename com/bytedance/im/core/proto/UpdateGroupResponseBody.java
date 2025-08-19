package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UpdateGroupResponseBody extends Message<UpdateGroupResponseBody, Builder> {
    public static final ProtoAdapter<UpdateGroupResponseBody> ADAPTER = new ProtoAdapter_UpdateGroupResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_UpdateGroupResponseBody extends ProtoAdapter<UpdateGroupResponseBody> {
        public ProtoAdapter_UpdateGroupResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateGroupResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateGroupResponseBody updateGroupResponseBody) {
            return updateGroupResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateGroupResponseBody redact(UpdateGroupResponseBody updateGroupResponseBody) {
            Builder builderNewBuilder = updateGroupResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateGroupResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, UpdateGroupResponseBody updateGroupResponseBody) {
            protoWriter.writeBytes(updateGroupResponseBody.unknownFields());
        }
    }

    public UpdateGroupResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<UpdateGroupResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public UpdateGroupResponseBody build() {
            return new UpdateGroupResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "UpdateGroupResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof UpdateGroupResponseBody;
    }

    public UpdateGroupResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
