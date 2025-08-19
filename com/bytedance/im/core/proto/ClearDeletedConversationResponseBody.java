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
public final class ClearDeletedConversationResponseBody extends Message<ClearDeletedConversationResponseBody, Builder> {
    public static final ProtoAdapter<ClearDeletedConversationResponseBody> ADAPTER = new ProtoAdapter_ClearDeletedConversationResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.DeletedConversationBasicInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<DeletedConversationBasicInfo> success;

    public static final class ProtoAdapter_ClearDeletedConversationResponseBody extends ProtoAdapter<ClearDeletedConversationResponseBody> {
        public ProtoAdapter_ClearDeletedConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClearDeletedConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClearDeletedConversationResponseBody clearDeletedConversationResponseBody) {
            return DeletedConversationBasicInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, clearDeletedConversationResponseBody.success) + clearDeletedConversationResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClearDeletedConversationResponseBody redact(ClearDeletedConversationResponseBody clearDeletedConversationResponseBody) {
            Builder builderNewBuilder = clearDeletedConversationResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.success, DeletedConversationBasicInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClearDeletedConversationResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.success.add(DeletedConversationBasicInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClearDeletedConversationResponseBody clearDeletedConversationResponseBody) {
            DeletedConversationBasicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, clearDeletedConversationResponseBody.success);
            protoWriter.writeBytes(clearDeletedConversationResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClearDeletedConversationResponseBody, Builder> {
        public List<DeletedConversationBasicInfo> success = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ClearDeletedConversationResponseBody build() {
            return new ClearDeletedConversationResponseBody(this.success, buildUnknownFields());
        }

        public Builder success(List<DeletedConversationBasicInfo> list) {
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
        sb.replace(0, 2, "ClearDeletedConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public ClearDeletedConversationResponseBody(List<DeletedConversationBasicInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClearDeletedConversationResponseBody)) {
            return false;
        }
        ClearDeletedConversationResponseBody clearDeletedConversationResponseBody = (ClearDeletedConversationResponseBody) obj;
        if (unknownFields().equals(clearDeletedConversationResponseBody.unknownFields()) && this.success.equals(clearDeletedConversationResponseBody.success)) {
            return true;
        }
        return false;
    }

    public ClearDeletedConversationResponseBody(List<DeletedConversationBasicInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.success = Internal.immutableCopyOf("success", list);
    }
}
