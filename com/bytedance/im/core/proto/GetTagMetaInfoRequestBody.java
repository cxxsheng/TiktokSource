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
public final class GetTagMetaInfoRequestBody extends Message<GetTagMetaInfoRequestBody, Builder> {
    public static final ProtoAdapter<GetTagMetaInfoRequestBody> ADAPTER = new ProtoAdapter_GetTagMetaInfoRequestBody();
    public static final Boolean DEFAULT_FILTER_DELETED_TAG = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean filter_deleted_tag;

    public static final class ProtoAdapter_GetTagMetaInfoRequestBody extends ProtoAdapter<GetTagMetaInfoRequestBody> {
        public ProtoAdapter_GetTagMetaInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetTagMetaInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetTagMetaInfoRequestBody redact(GetTagMetaInfoRequestBody getTagMetaInfoRequestBody) {
            Builder builderNewBuilder = getTagMetaInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetTagMetaInfoRequestBody getTagMetaInfoRequestBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, getTagMetaInfoRequestBody.filter_deleted_tag) + getTagMetaInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetTagMetaInfoRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.filter_deleted_tag(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetTagMetaInfoRequestBody getTagMetaInfoRequestBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, getTagMetaInfoRequestBody.filter_deleted_tag);
            protoWriter.writeBytes(getTagMetaInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetTagMetaInfoRequestBody, Builder> {
        public Boolean filter_deleted_tag;

        @Override // com.squareup.wire.Message.Builder
        public GetTagMetaInfoRequestBody build() {
            return new GetTagMetaInfoRequestBody(this.filter_deleted_tag, buildUnknownFields());
        }

        public Builder filter_deleted_tag(Boolean bool) {
            this.filter_deleted_tag = bool;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Boolean bool = this.filter_deleted_tag;
            if (bool != null) {
                iHashCode = bool.hashCode();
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
        builder.filter_deleted_tag = this.filter_deleted_tag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.filter_deleted_tag != null) {
            sb.append(", filter_deleted_tag=");
            sb.append(this.filter_deleted_tag);
        }
        sb.replace(0, 2, "GetTagMetaInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetTagMetaInfoRequestBody(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetTagMetaInfoRequestBody)) {
            return false;
        }
        GetTagMetaInfoRequestBody getTagMetaInfoRequestBody = (GetTagMetaInfoRequestBody) obj;
        if (unknownFields().equals(getTagMetaInfoRequestBody.unknownFields()) && Internal.equals(this.filter_deleted_tag, getTagMetaInfoRequestBody.filter_deleted_tag)) {
            return true;
        }
        return false;
    }

    public GetTagMetaInfoRequestBody(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.filter_deleted_tag = bool;
    }
}
