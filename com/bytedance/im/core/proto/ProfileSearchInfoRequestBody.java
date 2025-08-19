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
public final class ProfileSearchInfoRequestBody extends Message<ProfileSearchInfoRequestBody, Builder> {
    public static final ProtoAdapter<ProfileSearchInfoRequestBody> ADAPTER = new ProtoAdapter_ProfileSearchInfoRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String search_key;

    public static final class ProtoAdapter_ProfileSearchInfoRequestBody extends ProtoAdapter<ProfileSearchInfoRequestBody> {
        public ProtoAdapter_ProfileSearchInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ProfileSearchInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ProfileSearchInfoRequestBody redact(ProfileSearchInfoRequestBody profileSearchInfoRequestBody) {
            Builder builderNewBuilder = profileSearchInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProfileSearchInfoRequestBody profileSearchInfoRequestBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, profileSearchInfoRequestBody.search_key) + profileSearchInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProfileSearchInfoRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.search_key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProfileSearchInfoRequestBody profileSearchInfoRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, profileSearchInfoRequestBody.search_key);
            protoWriter.writeBytes(profileSearchInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ProfileSearchInfoRequestBody, Builder> {
        public String search_key;

        @Override // com.squareup.wire.Message.Builder
        public ProfileSearchInfoRequestBody build() {
            String str = this.search_key;
            if (str != null) {
                return new ProfileSearchInfoRequestBody(this.search_key, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "search_key");
        }

        public Builder search_key(String str) {
            this.search_key = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.search_key.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.search_key = this.search_key;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", search_key=");
        sb.append(this.search_key);
        sb.replace(0, 2, "ProfileSearchInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public ProfileSearchInfoRequestBody(String str) {
        this(str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProfileSearchInfoRequestBody)) {
            return false;
        }
        ProfileSearchInfoRequestBody profileSearchInfoRequestBody = (ProfileSearchInfoRequestBody) obj;
        if (unknownFields().equals(profileSearchInfoRequestBody.unknownFields()) && this.search_key.equals(profileSearchInfoRequestBody.search_key)) {
            return true;
        }
        return false;
    }

    public ProfileSearchInfoRequestBody(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.search_key = str;
    }
}
