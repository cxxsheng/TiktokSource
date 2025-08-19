package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MarkFriendApplyReadResponseBody extends Message<MarkFriendApplyReadResponseBody, Builder> {
    public static final ProtoAdapter<MarkFriendApplyReadResponseBody> ADAPTER = new ProtoAdapter_MarkFriendApplyReadResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_MarkFriendApplyReadResponseBody extends ProtoAdapter<MarkFriendApplyReadResponseBody> {
        public ProtoAdapter_MarkFriendApplyReadResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkFriendApplyReadResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody) {
            return markFriendApplyReadResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkFriendApplyReadResponseBody redact(MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody) {
            Builder builderNewBuilder = markFriendApplyReadResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkFriendApplyReadResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, MarkFriendApplyReadResponseBody markFriendApplyReadResponseBody) {
            protoWriter.writeBytes(markFriendApplyReadResponseBody.unknownFields());
        }
    }

    public MarkFriendApplyReadResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MarkFriendApplyReadResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public MarkFriendApplyReadResponseBody build() {
            return new MarkFriendApplyReadResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "MarkFriendApplyReadResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof MarkFriendApplyReadResponseBody;
    }

    public MarkFriendApplyReadResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
