package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UpdateFriendResponseBody extends Message<UpdateFriendResponseBody, Builder> {
    public static final ProtoAdapter<UpdateFriendResponseBody> ADAPTER = new ProtoAdapter_UpdateFriendResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_UpdateFriendResponseBody extends ProtoAdapter<UpdateFriendResponseBody> {
        public ProtoAdapter_UpdateFriendResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateFriendResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateFriendResponseBody updateFriendResponseBody) {
            return updateFriendResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendResponseBody redact(UpdateFriendResponseBody updateFriendResponseBody) {
            Builder builderNewBuilder = updateFriendResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, UpdateFriendResponseBody updateFriendResponseBody) {
            protoWriter.writeBytes(updateFriendResponseBody.unknownFields());
        }
    }

    public UpdateFriendResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<UpdateFriendResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public UpdateFriendResponseBody build() {
            return new UpdateFriendResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "UpdateFriendResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof UpdateFriendResponseBody;
    }

    public UpdateFriendResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
