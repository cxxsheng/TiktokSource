package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetUploadTokenRequestBody extends Message<GetUploadTokenRequestBody, Builder> {
    public static final ProtoAdapter<GetUploadTokenRequestBody> ADAPTER = new ProtoAdapter_GetUploadTokenRequestBody();
    public static final MediaTokenType DEFAULT_TOKEN_TYPE = MediaTokenType.VSDK;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MediaTokenType#ADAPTER", tag = 2)
    public final MediaTokenType token_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String vsdk_version;

    public static final class ProtoAdapter_GetUploadTokenRequestBody extends ProtoAdapter<GetUploadTokenRequestBody> {
        public ProtoAdapter_GetUploadTokenRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUploadTokenRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUploadTokenRequestBody redact(GetUploadTokenRequestBody getUploadTokenRequestBody) {
            Builder builderNewBuilder = getUploadTokenRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUploadTokenRequestBody getUploadTokenRequestBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, getUploadTokenRequestBody.vsdk_version) + MediaTokenType.ADAPTER.encodedSizeWithTag(2, getUploadTokenRequestBody.token_type) + getUploadTokenRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUploadTokenRequestBody decode(ProtoReader protoReader) {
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
                            try {
                                builder.token_type(MediaTokenType.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get41", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        builder.vsdk_version(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetUploadTokenRequestBody getUploadTokenRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getUploadTokenRequestBody.vsdk_version);
            MediaTokenType.ADAPTER.encodeWithTag(protoWriter, 2, getUploadTokenRequestBody.token_type);
            protoWriter.writeBytes(getUploadTokenRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUploadTokenRequestBody, Builder> {
        public MediaTokenType token_type;
        public String vsdk_version;

        @Override // com.squareup.wire.Message.Builder
        public GetUploadTokenRequestBody build() {
            return new GetUploadTokenRequestBody(this.vsdk_version, this.token_type, buildUnknownFields());
        }

        public Builder token_type(MediaTokenType mediaTokenType) {
            this.token_type = mediaTokenType;
            return this;
        }

        public Builder vsdk_version(String str) {
            this.vsdk_version = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.vsdk_version = this.vsdk_version;
        builder.token_type = this.token_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.vsdk_version;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            MediaTokenType mediaTokenType = this.token_type;
            if (mediaTokenType != null) {
                iHashCode3 = mediaTokenType.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.vsdk_version != null) {
            sb.append(", vsdk_version=");
            sb.append(this.vsdk_version);
        }
        if (this.token_type != null) {
            sb.append(", token_type=");
            sb.append(this.token_type);
        }
        sb.replace(0, 2, "GetUploadTokenRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUploadTokenRequestBody)) {
            return false;
        }
        GetUploadTokenRequestBody getUploadTokenRequestBody = (GetUploadTokenRequestBody) obj;
        if (unknownFields().equals(getUploadTokenRequestBody.unknownFields()) && Internal.equals(this.vsdk_version, getUploadTokenRequestBody.vsdk_version) && Internal.equals(this.token_type, getUploadTokenRequestBody.token_type)) {
            return true;
        }
        return false;
    }

    public GetUploadTokenRequestBody(String str, MediaTokenType mediaTokenType) {
        this(str, mediaTokenType, ByteString.EMPTY);
    }

    public GetUploadTokenRequestBody(String str, MediaTokenType mediaTokenType, ByteString byteString) {
        super(ADAPTER, byteString);
        this.vsdk_version = str;
        this.token_type = mediaTokenType;
    }
}
