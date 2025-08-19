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
public final class MarkFriendApplyReadRequestBody extends Message<MarkFriendApplyReadRequestBody, Builder> {
    public static final ProtoAdapter<MarkFriendApplyReadRequestBody> ADAPTER = new ProtoAdapter_MarkFriendApplyReadRequestBody();
    public static final Long DEFAULT_READINDEX = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long ReadIndex;

    public static final class ProtoAdapter_MarkFriendApplyReadRequestBody extends ProtoAdapter<MarkFriendApplyReadRequestBody> {
        public ProtoAdapter_MarkFriendApplyReadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkFriendApplyReadRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkFriendApplyReadRequestBody redact(MarkFriendApplyReadRequestBody markFriendApplyReadRequestBody) {
            Builder builderNewBuilder = markFriendApplyReadRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkFriendApplyReadRequestBody markFriendApplyReadRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, markFriendApplyReadRequestBody.ReadIndex) + markFriendApplyReadRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkFriendApplyReadRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ReadIndex(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkFriendApplyReadRequestBody markFriendApplyReadRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, markFriendApplyReadRequestBody.ReadIndex);
            protoWriter.writeBytes(markFriendApplyReadRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkFriendApplyReadRequestBody, Builder> {
        public Long ReadIndex;

        @Override // com.squareup.wire.Message.Builder
        public MarkFriendApplyReadRequestBody build() {
            Long l = this.ReadIndex;
            if (l != null) {
                return new MarkFriendApplyReadRequestBody(this.ReadIndex, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "ReadIndex");
        }

        public Builder ReadIndex(Long l) {
            this.ReadIndex = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.ReadIndex.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ReadIndex = this.ReadIndex;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", ReadIndex=");
        sb.append(this.ReadIndex);
        sb.replace(0, 2, "MarkFriendApplyReadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public MarkFriendApplyReadRequestBody(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkFriendApplyReadRequestBody)) {
            return false;
        }
        MarkFriendApplyReadRequestBody markFriendApplyReadRequestBody = (MarkFriendApplyReadRequestBody) obj;
        if (unknownFields().equals(markFriendApplyReadRequestBody.unknownFields()) && this.ReadIndex.equals(markFriendApplyReadRequestBody.ReadIndex)) {
            return true;
        }
        return false;
    }

    public MarkFriendApplyReadRequestBody(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ReadIndex = l;
    }
}
