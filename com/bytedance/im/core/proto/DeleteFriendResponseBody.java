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
public final class DeleteFriendResponseBody extends Message<DeleteFriendResponseBody, Builder> {
    public static final ProtoAdapter<DeleteFriendResponseBody> ADAPTER = new ProtoAdapter_DeleteFriendResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.FailedInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FailedInfo> FailedInfos;

    public static final class ProtoAdapter_DeleteFriendResponseBody extends ProtoAdapter<DeleteFriendResponseBody> {
        public ProtoAdapter_DeleteFriendResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, DeleteFriendResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DeleteFriendResponseBody deleteFriendResponseBody) {
            return FailedInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, deleteFriendResponseBody.FailedInfos) + deleteFriendResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DeleteFriendResponseBody redact(DeleteFriendResponseBody deleteFriendResponseBody) {
            Builder builderNewBuilder = deleteFriendResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.FailedInfos, FailedInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DeleteFriendResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.FailedInfos.add(FailedInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DeleteFriendResponseBody deleteFriendResponseBody) {
            FailedInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, deleteFriendResponseBody.FailedInfos);
            protoWriter.writeBytes(deleteFriendResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DeleteFriendResponseBody, Builder> {
        public List<FailedInfo> FailedInfos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public DeleteFriendResponseBody build() {
            return new DeleteFriendResponseBody(this.FailedInfos, buildUnknownFields());
        }

        public Builder FailedInfos(List<FailedInfo> list) {
            Internal.checkElementsNotNull(list);
            this.FailedInfos = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.FailedInfos.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.FailedInfos = Internal.copyOf("FailedInfos", this.FailedInfos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.FailedInfos.isEmpty()) {
            sb.append(", FailedInfos=");
            sb.append(this.FailedInfos);
        }
        sb.replace(0, 2, "DeleteFriendResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public DeleteFriendResponseBody(List<FailedInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeleteFriendResponseBody)) {
            return false;
        }
        DeleteFriendResponseBody deleteFriendResponseBody = (DeleteFriendResponseBody) obj;
        if (unknownFields().equals(deleteFriendResponseBody.unknownFields()) && this.FailedInfos.equals(deleteFriendResponseBody.FailedInfos)) {
            return true;
        }
        return false;
    }

    public DeleteFriendResponseBody(List<FailedInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.FailedInfos = Internal.immutableCopyOf("FailedInfos", list);
    }
}
