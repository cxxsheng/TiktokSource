package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ProfileSearchInfoResponseBody extends Message<ProfileSearchInfoResponseBody, Builder> {
    public static final ProtoAdapter<ProfileSearchInfoResponseBody> ADAPTER = new ProtoAdapter_ProfileSearchInfoResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Profile> profile;

    public static final class ProtoAdapter_ProfileSearchInfoResponseBody extends ProtoAdapter<ProfileSearchInfoResponseBody> {
        public ProtoAdapter_ProfileSearchInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ProfileSearchInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProfileSearchInfoResponseBody profileSearchInfoResponseBody) {
            return Profile.ADAPTER.asRepeated().encodedSizeWithTag(1, profileSearchInfoResponseBody.profile) + profileSearchInfoResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ProfileSearchInfoResponseBody redact(ProfileSearchInfoResponseBody profileSearchInfoResponseBody) {
            Builder builderNewBuilder = profileSearchInfoResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.profile, Profile.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProfileSearchInfoResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.profile.add(Profile.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProfileSearchInfoResponseBody profileSearchInfoResponseBody) {
            Profile.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, profileSearchInfoResponseBody.profile);
            protoWriter.writeBytes(profileSearchInfoResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ProfileSearchInfoResponseBody, Builder> {
        public List<Profile> profile = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ProfileSearchInfoResponseBody build() {
            return new ProfileSearchInfoResponseBody(this.profile, buildUnknownFields());
        }

        public Builder profile(List<Profile> list) {
            Internal.checkElementsNotNull(list);
            this.profile = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.profile.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.profile = Internal.copyOf("profile", this.profile);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.profile.isEmpty()) {
            sb.append(", profile=");
            sb.append(this.profile);
        }
        sb.replace(0, 2, "ProfileSearchInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public ProfileSearchInfoResponseBody(List<Profile> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProfileSearchInfoResponseBody)) {
            return false;
        }
        ProfileSearchInfoResponseBody profileSearchInfoResponseBody = (ProfileSearchInfoResponseBody) obj;
        if (unknownFields().equals(profileSearchInfoResponseBody.unknownFields()) && this.profile.equals(profileSearchInfoResponseBody.profile)) {
            return true;
        }
        return false;
    }

    public ProfileSearchInfoResponseBody(List<Profile> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.profile = Internal.immutableCopyOf("profile", list);
    }
}
