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
public final class ProfileBatchGetInfoResponseBody extends Message<ProfileBatchGetInfoResponseBody, Builder> {
    public static final ProtoAdapter<ProfileBatchGetInfoResponseBody> ADAPTER = new ProtoAdapter_ProfileBatchGetInfoResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> failed_uids;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Profile> profiles;

    public static final class ProtoAdapter_ProfileBatchGetInfoResponseBody extends ProtoAdapter<ProfileBatchGetInfoResponseBody> {
        public ProtoAdapter_ProfileBatchGetInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ProfileBatchGetInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ProfileBatchGetInfoResponseBody redact(ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody) {
            Builder builderNewBuilder = profileBatchGetInfoResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.profiles, Profile.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody) {
            return Profile.ADAPTER.asRepeated().encodedSizeWithTag(1, profileBatchGetInfoResponseBody.profiles) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, profileBatchGetInfoResponseBody.failed_uids) + profileBatchGetInfoResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProfileBatchGetInfoResponseBody decode(ProtoReader protoReader) {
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
                            builder.failed_uids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.profiles.add(Profile.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody) {
            Profile.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, profileBatchGetInfoResponseBody.profiles);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, profileBatchGetInfoResponseBody.failed_uids);
            protoWriter.writeBytes(profileBatchGetInfoResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ProfileBatchGetInfoResponseBody, Builder> {
        public List<Profile> profiles = Internal.newMutableList();
        public List<Long> failed_uids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ProfileBatchGetInfoResponseBody build() {
            return new ProfileBatchGetInfoResponseBody(this.profiles, this.failed_uids, buildUnknownFields());
        }

        public Builder failed_uids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_uids = list;
            return this;
        }

        public Builder profiles(List<Profile> list) {
            Internal.checkElementsNotNull(list);
            this.profiles = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.profiles.hashCode()) * 37) + this.failed_uids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.profiles = Internal.copyOf("profiles", this.profiles);
        builder.failed_uids = Internal.copyOf("failed_uids", this.failed_uids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.profiles.isEmpty()) {
            sb.append(", profiles=");
            sb.append(this.profiles);
        }
        if (!this.failed_uids.isEmpty()) {
            sb.append(", failed_uids=");
            sb.append(this.failed_uids);
        }
        sb.replace(0, 2, "ProfileBatchGetInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProfileBatchGetInfoResponseBody)) {
            return false;
        }
        ProfileBatchGetInfoResponseBody profileBatchGetInfoResponseBody = (ProfileBatchGetInfoResponseBody) obj;
        if (unknownFields().equals(profileBatchGetInfoResponseBody.unknownFields()) && this.profiles.equals(profileBatchGetInfoResponseBody.profiles) && this.failed_uids.equals(profileBatchGetInfoResponseBody.failed_uids)) {
            return true;
        }
        return false;
    }

    public ProfileBatchGetInfoResponseBody(List<Profile> list, List<Long> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public ProfileBatchGetInfoResponseBody(List<Profile> list, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.profiles = Internal.immutableCopyOf("profiles", list);
        this.failed_uids = Internal.immutableCopyOf("failed_uids", list2);
    }
}
