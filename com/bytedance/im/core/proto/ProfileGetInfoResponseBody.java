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
public final class ProfileGetInfoResponseBody extends Message<ProfileGetInfoResponseBody, Builder> {
    public static final ProtoAdapter<ProfileGetInfoResponseBody> ADAPTER = new ProtoAdapter_ProfileGetInfoResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", tag = 1)
    public final Profile profile;

    public static final class ProtoAdapter_ProfileGetInfoResponseBody extends ProtoAdapter<ProfileGetInfoResponseBody> {
        public ProtoAdapter_ProfileGetInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ProfileGetInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProfileGetInfoResponseBody profileGetInfoResponseBody) {
            return Profile.ADAPTER.encodedSizeWithTag(1, profileGetInfoResponseBody.profile) + profileGetInfoResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ProfileGetInfoResponseBody redact(ProfileGetInfoResponseBody profileGetInfoResponseBody) {
            Builder builderNewBuilder = profileGetInfoResponseBody.newBuilder();
            Profile profile = builderNewBuilder.profile;
            if (profile != null) {
                builderNewBuilder.profile = Profile.ADAPTER.redact(profile);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProfileGetInfoResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.profile(Profile.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProfileGetInfoResponseBody profileGetInfoResponseBody) {
            Profile.ADAPTER.encodeWithTag(protoWriter, 1, profileGetInfoResponseBody.profile);
            protoWriter.writeBytes(profileGetInfoResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ProfileGetInfoResponseBody, Builder> {
        public Profile profile;

        @Override // com.squareup.wire.Message.Builder
        public ProfileGetInfoResponseBody build() {
            return new ProfileGetInfoResponseBody(this.profile, buildUnknownFields());
        }

        public Builder profile(Profile profile) {
            this.profile = profile;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Profile profile = this.profile;
            if (profile != null) {
                iHashCode = profile.hashCode();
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
        builder.profile = this.profile;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.profile != null) {
            sb.append(", profile=");
            sb.append(this.profile);
        }
        sb.replace(0, 2, "ProfileGetInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public ProfileGetInfoResponseBody(Profile profile) {
        this(profile, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProfileGetInfoResponseBody)) {
            return false;
        }
        ProfileGetInfoResponseBody profileGetInfoResponseBody = (ProfileGetInfoResponseBody) obj;
        if (unknownFields().equals(profileGetInfoResponseBody.unknownFields()) && Internal.equals(this.profile, profileGetInfoResponseBody.profile)) {
            return true;
        }
        return false;
    }

    public ProfileGetInfoResponseBody(Profile profile, ByteString byteString) {
        super(ADAPTER, byteString);
        this.profile = profile;
    }
}
