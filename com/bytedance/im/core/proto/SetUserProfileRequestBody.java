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
public final class SetUserProfileRequestBody extends Message<SetUserProfileRequestBody, Builder> {
    public static final ProtoAdapter<SetUserProfileRequestBody> ADAPTER = new ProtoAdapter_SetUserProfileRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final Profile profile;

    public static final class ProtoAdapter_SetUserProfileRequestBody extends ProtoAdapter<SetUserProfileRequestBody> {
        public ProtoAdapter_SetUserProfileRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetUserProfileRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetUserProfileRequestBody setUserProfileRequestBody) {
            return Profile.ADAPTER.encodedSizeWithTag(1, setUserProfileRequestBody.profile) + setUserProfileRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetUserProfileRequestBody redact(SetUserProfileRequestBody setUserProfileRequestBody) {
            Builder builderNewBuilder = setUserProfileRequestBody.newBuilder();
            builderNewBuilder.profile = Profile.ADAPTER.redact(builderNewBuilder.profile);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetUserProfileRequestBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, SetUserProfileRequestBody setUserProfileRequestBody) {
            Profile.ADAPTER.encodeWithTag(protoWriter, 1, setUserProfileRequestBody.profile);
            protoWriter.writeBytes(setUserProfileRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetUserProfileRequestBody, Builder> {
        public Profile profile;

        @Override // com.squareup.wire.Message.Builder
        public SetUserProfileRequestBody build() {
            Profile profile = this.profile;
            if (profile != null) {
                return new SetUserProfileRequestBody(this.profile, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(profile, "profile");
        }

        public Builder profile(Profile profile) {
            this.profile = profile;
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
        builder.profile = this.profile;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", profile=");
        sb.append(this.profile);
        sb.replace(0, 2, "SetUserProfileRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public SetUserProfileRequestBody(Profile profile) {
        this(profile, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetUserProfileRequestBody)) {
            return false;
        }
        SetUserProfileRequestBody setUserProfileRequestBody = (SetUserProfileRequestBody) obj;
        if (unknownFields().equals(setUserProfileRequestBody.unknownFields()) && this.profile.equals(setUserProfileRequestBody.profile)) {
            return true;
        }
        return false;
    }

    public SetUserProfileRequestBody(Profile profile, ByteString byteString) {
        super(ADAPTER, byteString);
        this.profile = profile;
    }
}
