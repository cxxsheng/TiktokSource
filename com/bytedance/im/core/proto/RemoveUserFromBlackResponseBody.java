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
public final class RemoveUserFromBlackResponseBody extends Message<RemoveUserFromBlackResponseBody, Builder> {
    public static final ProtoAdapter<RemoveUserFromBlackResponseBody> ADAPTER = new ProtoAdapter_RemoveUserFromBlackResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.FailedInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FailedInfo> failed_info;

    public static final class ProtoAdapter_RemoveUserFromBlackResponseBody extends ProtoAdapter<RemoveUserFromBlackResponseBody> {
        public ProtoAdapter_RemoveUserFromBlackResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, RemoveUserFromBlackResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody) {
            return FailedInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, removeUserFromBlackResponseBody.failed_info) + removeUserFromBlackResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RemoveUserFromBlackResponseBody redact(RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody) {
            Builder builderNewBuilder = removeUserFromBlackResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.failed_info, FailedInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RemoveUserFromBlackResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.failed_info.add(FailedInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody) {
            FailedInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, removeUserFromBlackResponseBody.failed_info);
            protoWriter.writeBytes(removeUserFromBlackResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RemoveUserFromBlackResponseBody, Builder> {
        public List<FailedInfo> failed_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public RemoveUserFromBlackResponseBody build() {
            return new RemoveUserFromBlackResponseBody(this.failed_info, buildUnknownFields());
        }

        public Builder failed_info(List<FailedInfo> list) {
            Internal.checkElementsNotNull(list);
            this.failed_info = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.failed_info.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_info = Internal.copyOf("failed_info", this.failed_info);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.failed_info.isEmpty()) {
            sb.append(", failed_info=");
            sb.append(this.failed_info);
        }
        sb.replace(0, 2, "RemoveUserFromBlackResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public RemoveUserFromBlackResponseBody(List<FailedInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoveUserFromBlackResponseBody)) {
            return false;
        }
        RemoveUserFromBlackResponseBody removeUserFromBlackResponseBody = (RemoveUserFromBlackResponseBody) obj;
        if (unknownFields().equals(removeUserFromBlackResponseBody.unknownFields()) && this.failed_info.equals(removeUserFromBlackResponseBody.failed_info)) {
            return true;
        }
        return false;
    }

    public RemoveUserFromBlackResponseBody(List<FailedInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_info = Internal.immutableCopyOf("failed_info", list);
    }
}
