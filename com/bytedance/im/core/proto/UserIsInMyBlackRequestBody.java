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
public final class UserIsInMyBlackRequestBody extends Message<UserIsInMyBlackRequestBody, Builder> {
    public static final ProtoAdapter<UserIsInMyBlackRequestBody> ADAPTER = new ProtoAdapter_UserIsInMyBlackRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> user_id;

    public static final class ProtoAdapter_UserIsInMyBlackRequestBody extends ProtoAdapter<UserIsInMyBlackRequestBody> {
        public ProtoAdapter_UserIsInMyBlackRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UserIsInMyBlackRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UserIsInMyBlackRequestBody redact(UserIsInMyBlackRequestBody userIsInMyBlackRequestBody) {
            Builder builderNewBuilder = userIsInMyBlackRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UserIsInMyBlackRequestBody userIsInMyBlackRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, userIsInMyBlackRequestBody.user_id) + userIsInMyBlackRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UserIsInMyBlackRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.user_id.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UserIsInMyBlackRequestBody userIsInMyBlackRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, userIsInMyBlackRequestBody.user_id);
            protoWriter.writeBytes(userIsInMyBlackRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UserIsInMyBlackRequestBody, Builder> {
        public List<Long> user_id = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public UserIsInMyBlackRequestBody build() {
            return new UserIsInMyBlackRequestBody(this.user_id, buildUnknownFields());
        }

        public Builder user_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_id = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.user_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = Internal.copyOf("user_id", this.user_id);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.user_id.isEmpty()) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        sb.replace(0, 2, "UserIsInMyBlackRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public UserIsInMyBlackRequestBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserIsInMyBlackRequestBody)) {
            return false;
        }
        UserIsInMyBlackRequestBody userIsInMyBlackRequestBody = (UserIsInMyBlackRequestBody) obj;
        if (unknownFields().equals(userIsInMyBlackRequestBody.unknownFields()) && this.user_id.equals(userIsInMyBlackRequestBody.user_id)) {
            return true;
        }
        return false;
    }

    public UserIsInMyBlackRequestBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = Internal.immutableCopyOf("user_id", list);
    }
}
