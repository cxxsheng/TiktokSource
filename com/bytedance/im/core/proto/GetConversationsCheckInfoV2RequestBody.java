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
public final class GetConversationsCheckInfoV2RequestBody extends Message<GetConversationsCheckInfoV2RequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public final Integer page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long version;
    public static final ProtoAdapter<GetConversationsCheckInfoV2RequestBody> ADAPTER = new ProtoAdapter_GetConversationsCheckInfoV2RequestBody();
    public static final Long DEFAULT_VERSION = 0L;
    public static final Integer DEFAULT_PAGE = 0;

    public static final class ProtoAdapter_GetConversationsCheckInfoV2RequestBody extends ProtoAdapter<GetConversationsCheckInfoV2RequestBody> {
        public ProtoAdapter_GetConversationsCheckInfoV2RequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationsCheckInfoV2RequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoV2RequestBody redact(GetConversationsCheckInfoV2RequestBody getConversationsCheckInfoV2RequestBody) {
            Builder builderNewBuilder = getConversationsCheckInfoV2RequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationsCheckInfoV2RequestBody getConversationsCheckInfoV2RequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getConversationsCheckInfoV2RequestBody.version) + ProtoAdapter.INT32.encodedSizeWithTag(2, getConversationsCheckInfoV2RequestBody.page) + getConversationsCheckInfoV2RequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoV2RequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.page(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationsCheckInfoV2RequestBody getConversationsCheckInfoV2RequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getConversationsCheckInfoV2RequestBody.version);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getConversationsCheckInfoV2RequestBody.page);
            protoWriter.writeBytes(getConversationsCheckInfoV2RequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.version = this.version;
        builder.page = this.page;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetConversationsCheckInfoV2RequestBody, Builder> {
        public Integer page;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationsCheckInfoV2RequestBody build() {
            Integer num = this.page;
            if (num != null) {
                return new GetConversationsCheckInfoV2RequestBody(this.version, this.page, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "page");
        }

        public Builder page(Integer num) {
            this.page = num;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.version;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.page.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        sb.append(", page=");
        sb.append(this.page);
        sb.replace(0, 2, "GetConversationsCheckInfoV2RequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationsCheckInfoV2RequestBody)) {
            return false;
        }
        GetConversationsCheckInfoV2RequestBody getConversationsCheckInfoV2RequestBody = (GetConversationsCheckInfoV2RequestBody) obj;
        if (unknownFields().equals(getConversationsCheckInfoV2RequestBody.unknownFields()) && Internal.equals(this.version, getConversationsCheckInfoV2RequestBody.version) && this.page.equals(getConversationsCheckInfoV2RequestBody.page)) {
            return true;
        }
        return false;
    }

    public GetConversationsCheckInfoV2RequestBody(Long l, Integer num) {
        this(l, num, ByteString.EMPTY);
    }

    public GetConversationsCheckInfoV2RequestBody(Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = l;
        this.page = num;
    }
}
