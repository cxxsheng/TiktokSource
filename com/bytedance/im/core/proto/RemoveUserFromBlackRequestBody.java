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
public final class RemoveUserFromBlackRequestBody extends Message<RemoveUserFromBlackRequestBody, Builder> {
    public static final ProtoAdapter<RemoveUserFromBlackRequestBody> ADAPTER = new ProtoAdapter_RemoveUserFromBlackRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> user_id;

    public static final class ProtoAdapter_RemoveUserFromBlackRequestBody extends ProtoAdapter<RemoveUserFromBlackRequestBody> {
        public ProtoAdapter_RemoveUserFromBlackRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, RemoveUserFromBlackRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RemoveUserFromBlackRequestBody redact(RemoveUserFromBlackRequestBody removeUserFromBlackRequestBody) {
            Builder builderNewBuilder = removeUserFromBlackRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RemoveUserFromBlackRequestBody removeUserFromBlackRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, removeUserFromBlackRequestBody.user_id) + removeUserFromBlackRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RemoveUserFromBlackRequestBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, RemoveUserFromBlackRequestBody removeUserFromBlackRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, removeUserFromBlackRequestBody.user_id);
            protoWriter.writeBytes(removeUserFromBlackRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RemoveUserFromBlackRequestBody, Builder> {
        public List<Long> user_id = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public RemoveUserFromBlackRequestBody build() {
            return new RemoveUserFromBlackRequestBody(this.user_id, buildUnknownFields());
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
        sb.replace(0, 2, "RemoveUserFromBlackRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public RemoveUserFromBlackRequestBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoveUserFromBlackRequestBody)) {
            return false;
        }
        RemoveUserFromBlackRequestBody removeUserFromBlackRequestBody = (RemoveUserFromBlackRequestBody) obj;
        if (unknownFields().equals(removeUserFromBlackRequestBody.unknownFields()) && this.user_id.equals(removeUserFromBlackRequestBody.user_id)) {
            return true;
        }
        return false;
    }

    public RemoveUserFromBlackRequestBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = Internal.immutableCopyOf("user_id", list);
    }
}
