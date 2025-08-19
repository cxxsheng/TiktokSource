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
public final class RestoreDeletedConversationResponseBody extends Message<RestoreDeletedConversationResponseBody, Builder> {
    public static final ProtoAdapter<RestoreDeletedConversationResponseBody> ADAPTER = new ProtoAdapter_RestoreDeletedConversationResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.RestoreDeletedConversationResponseInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RestoreDeletedConversationResponseInfo> success;

    public static final class ProtoAdapter_RestoreDeletedConversationResponseBody extends ProtoAdapter<RestoreDeletedConversationResponseBody> {
        public ProtoAdapter_RestoreDeletedConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, RestoreDeletedConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody) {
            return RestoreDeletedConversationResponseInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, restoreDeletedConversationResponseBody.success) + restoreDeletedConversationResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationResponseBody redact(RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody) {
            Builder builderNewBuilder = restoreDeletedConversationResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.success, RestoreDeletedConversationResponseInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RestoreDeletedConversationResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.success.add(RestoreDeletedConversationResponseInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody) {
            RestoreDeletedConversationResponseInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, restoreDeletedConversationResponseBody.success);
            protoWriter.writeBytes(restoreDeletedConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RestoreDeletedConversationResponseBody, Builder> {
        public List<RestoreDeletedConversationResponseInfo> success = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public RestoreDeletedConversationResponseBody build() {
            return new RestoreDeletedConversationResponseBody(this.success, buildUnknownFields());
        }

        public Builder success(List<RestoreDeletedConversationResponseInfo> list) {
            Internal.checkElementsNotNull(list);
            this.success = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.success.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.success = Internal.copyOf("success", this.success);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.success.isEmpty()) {
            sb.append(", success=");
            sb.append(this.success);
        }
        sb.replace(0, 2, "RestoreDeletedConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public RestoreDeletedConversationResponseBody(List<RestoreDeletedConversationResponseInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestoreDeletedConversationResponseBody)) {
            return false;
        }
        RestoreDeletedConversationResponseBody restoreDeletedConversationResponseBody = (RestoreDeletedConversationResponseBody) obj;
        if (unknownFields().equals(restoreDeletedConversationResponseBody.unknownFields()) && this.success.equals(restoreDeletedConversationResponseBody.success)) {
            return true;
        }
        return false;
    }

    public RestoreDeletedConversationResponseBody(List<RestoreDeletedConversationResponseInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.success = Internal.immutableCopyOf("success", list);
    }
}
