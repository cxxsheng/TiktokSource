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
public final class ProfileGetInfoRequestBody extends Message<ProfileGetInfoRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean from_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long userid;
    public static final ProtoAdapter<ProfileGetInfoRequestBody> ADAPTER = new ProtoAdapter_ProfileGetInfoRequestBody();
    public static final Long DEFAULT_USERID = 0L;
    public static final Boolean DEFAULT_FROM_SOURCE = Boolean.FALSE;

    public static final class ProtoAdapter_ProfileGetInfoRequestBody extends ProtoAdapter<ProfileGetInfoRequestBody> {
        public ProtoAdapter_ProfileGetInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ProfileGetInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ProfileGetInfoRequestBody redact(ProfileGetInfoRequestBody profileGetInfoRequestBody) {
            Builder builderNewBuilder = profileGetInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProfileGetInfoRequestBody profileGetInfoRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, profileGetInfoRequestBody.userid) + ProtoAdapter.BOOL.encodedSizeWithTag(2, profileGetInfoRequestBody.from_source) + profileGetInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProfileGetInfoRequestBody decode(ProtoReader protoReader) {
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
                            builder.from_source(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.userid(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProfileGetInfoRequestBody profileGetInfoRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, profileGetInfoRequestBody.userid);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, profileGetInfoRequestBody.from_source);
            protoWriter.writeBytes(profileGetInfoRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.userid = this.userid;
        builder.from_source = this.from_source;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ProfileGetInfoRequestBody, Builder> {
        public Boolean from_source;
        public Long userid;

        @Override // com.squareup.wire.Message.Builder
        public ProfileGetInfoRequestBody build() {
            Long l = this.userid;
            if (l != null) {
                return new ProfileGetInfoRequestBody(this.userid, this.from_source, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "userid");
        }

        public Builder from_source(Boolean bool) {
            this.from_source = bool;
            return this;
        }

        public Builder userid(Long l) {
            this.userid = l;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.userid.hashCode()) * 37;
            Boolean bool = this.from_source;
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
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", userid=");
        sb.append(this.userid);
        if (this.from_source != null) {
            sb.append(", from_source=");
            sb.append(this.from_source);
        }
        sb.replace(0, 2, "ProfileGetInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProfileGetInfoRequestBody)) {
            return false;
        }
        ProfileGetInfoRequestBody profileGetInfoRequestBody = (ProfileGetInfoRequestBody) obj;
        if (unknownFields().equals(profileGetInfoRequestBody.unknownFields()) && this.userid.equals(profileGetInfoRequestBody.userid) && Internal.equals(this.from_source, profileGetInfoRequestBody.from_source)) {
            return true;
        }
        return false;
    }

    public ProfileGetInfoRequestBody(Long l, Boolean bool) {
        this(l, bool, ByteString.EMPTY);
    }

    public ProfileGetInfoRequestBody(Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.userid = l;
        this.from_source = bool;
    }
}
