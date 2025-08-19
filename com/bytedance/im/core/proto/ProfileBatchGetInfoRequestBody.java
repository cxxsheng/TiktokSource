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
public final class ProfileBatchGetInfoRequestBody extends Message<ProfileBatchGetInfoRequestBody, Builder> {
    public static final ProtoAdapter<ProfileBatchGetInfoRequestBody> ADAPTER = new ProtoAdapter_ProfileBatchGetInfoRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> userids;

    public static final class ProtoAdapter_ProfileBatchGetInfoRequestBody extends ProtoAdapter<ProfileBatchGetInfoRequestBody> {
        public ProtoAdapter_ProfileBatchGetInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ProfileBatchGetInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ProfileBatchGetInfoRequestBody redact(ProfileBatchGetInfoRequestBody profileBatchGetInfoRequestBody) {
            Builder builderNewBuilder = profileBatchGetInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProfileBatchGetInfoRequestBody profileBatchGetInfoRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, profileBatchGetInfoRequestBody.userids) + profileBatchGetInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProfileBatchGetInfoRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.userids.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProfileBatchGetInfoRequestBody profileBatchGetInfoRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, profileBatchGetInfoRequestBody.userids);
            protoWriter.writeBytes(profileBatchGetInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ProfileBatchGetInfoRequestBody, Builder> {
        public List<Long> userids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ProfileBatchGetInfoRequestBody build() {
            return new ProfileBatchGetInfoRequestBody(this.userids, buildUnknownFields());
        }

        public Builder userids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.userids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.userids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.userids = Internal.copyOf("userids", this.userids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.userids.isEmpty()) {
            sb.append(", userids=");
            sb.append(this.userids);
        }
        sb.replace(0, 2, "ProfileBatchGetInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public ProfileBatchGetInfoRequestBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProfileBatchGetInfoRequestBody)) {
            return false;
        }
        ProfileBatchGetInfoRequestBody profileBatchGetInfoRequestBody = (ProfileBatchGetInfoRequestBody) obj;
        if (unknownFields().equals(profileBatchGetInfoRequestBody.unknownFields()) && this.userids.equals(profileBatchGetInfoRequestBody.userids)) {
            return true;
        }
        return false;
    }

    public ProfileBatchGetInfoRequestBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.userids = Internal.immutableCopyOf("userids", list);
    }
}
