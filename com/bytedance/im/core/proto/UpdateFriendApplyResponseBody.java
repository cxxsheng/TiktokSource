package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UpdateFriendApplyResponseBody extends Message<UpdateFriendApplyResponseBody, Builder> {
    public static final ProtoAdapter<UpdateFriendApplyResponseBody> ADAPTER = new ProtoAdapter_UpdateFriendApplyResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_UpdateFriendApplyResponseBody extends ProtoAdapter<UpdateFriendApplyResponseBody> {
        public ProtoAdapter_UpdateFriendApplyResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateFriendApplyResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateFriendApplyResponseBody updateFriendApplyResponseBody) {
            return updateFriendApplyResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendApplyResponseBody redact(UpdateFriendApplyResponseBody updateFriendApplyResponseBody) {
            Builder builderNewBuilder = updateFriendApplyResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendApplyResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, UpdateFriendApplyResponseBody updateFriendApplyResponseBody) {
            protoWriter.writeBytes(updateFriendApplyResponseBody.unknownFields());
        }
    }

    public UpdateFriendApplyResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<UpdateFriendApplyResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public UpdateFriendApplyResponseBody build() {
            return new UpdateFriendApplyResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "UpdateFriendApplyResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof UpdateFriendApplyResponseBody;
    }

    public UpdateFriendApplyResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
