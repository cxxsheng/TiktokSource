package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UserIsInMyBlackResponseBody extends Message<UserIsInMyBlackResponseBody, Builder> {
    public static final ProtoAdapter<UserIsInMyBlackResponseBody> ADAPTER = new ProtoAdapter_UserIsInMyBlackResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, Boolean> isIn;

    public static final class Builder extends Message.Builder<UserIsInMyBlackResponseBody, Builder> {
        public Map<Long, Boolean> isIn = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public UserIsInMyBlackResponseBody build() {
            return new UserIsInMyBlackResponseBody(this.isIn, buildUnknownFields());
        }

        public Builder isIn(Map<Long, Boolean> map) {
            Internal.checkElementsNotNull(map);
            this.isIn = map;
            return this;
        }
    }

    public static final class ProtoAdapter_UserIsInMyBlackResponseBody extends ProtoAdapter<UserIsInMyBlackResponseBody> {
        public final ProtoAdapter<Map<Long, Boolean>> isIn;

        public ProtoAdapter_UserIsInMyBlackResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UserIsInMyBlackResponseBody.class);
            this.isIn = ProtoAdapter.newMapAdapter(ProtoAdapter.INT64, ProtoAdapter.BOOL);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UserIsInMyBlackResponseBody redact(UserIsInMyBlackResponseBody userIsInMyBlackResponseBody) {
            Builder builderNewBuilder = userIsInMyBlackResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UserIsInMyBlackResponseBody userIsInMyBlackResponseBody) {
            return this.isIn.encodedSizeWithTag(1, userIsInMyBlackResponseBody.isIn) + userIsInMyBlackResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UserIsInMyBlackResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.isIn.putAll(this.isIn.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UserIsInMyBlackResponseBody userIsInMyBlackResponseBody) {
            this.isIn.encodeWithTag(protoWriter, 1, userIsInMyBlackResponseBody.isIn);
            protoWriter.writeBytes(userIsInMyBlackResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.isIn.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.isIn = Internal.copyOf("isIn", this.isIn);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.isIn.isEmpty()) {
            sb.append(", isIn=");
            sb.append(this.isIn);
        }
        sb.replace(0, 2, "UserIsInMyBlackResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public UserIsInMyBlackResponseBody(Map<Long, Boolean> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserIsInMyBlackResponseBody)) {
            return false;
        }
        UserIsInMyBlackResponseBody userIsInMyBlackResponseBody = (UserIsInMyBlackResponseBody) obj;
        if (unknownFields().equals(userIsInMyBlackResponseBody.unknownFields()) && this.isIn.equals(userIsInMyBlackResponseBody.isIn)) {
            return true;
        }
        return false;
    }

    public UserIsInMyBlackResponseBody(Map<Long, Boolean> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isIn = Internal.immutableCopyOf("isIn", map);
    }
}
