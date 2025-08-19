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
public final class DeleteFriendRequestBody extends Message<DeleteFriendRequestBody, Builder> {
    public static final ProtoAdapter<DeleteFriendRequestBody> ADAPTER = new ProtoAdapter_DeleteFriendRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> user_ids;

    public static final class ProtoAdapter_DeleteFriendRequestBody extends ProtoAdapter<DeleteFriendRequestBody> {
        public ProtoAdapter_DeleteFriendRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, DeleteFriendRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DeleteFriendRequestBody redact(DeleteFriendRequestBody deleteFriendRequestBody) {
            Builder builderNewBuilder = deleteFriendRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DeleteFriendRequestBody deleteFriendRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, deleteFriendRequestBody.user_id) + protoAdapter.asRepeated().encodedSizeWithTag(2, deleteFriendRequestBody.user_ids) + deleteFriendRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DeleteFriendRequestBody decode(ProtoReader protoReader) {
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
                            builder.user_ids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, DeleteFriendRequestBody deleteFriendRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, deleteFriendRequestBody.user_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, deleteFriendRequestBody.user_ids);
            protoWriter.writeBytes(deleteFriendRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DeleteFriendRequestBody, Builder> {
        public List<Long> user_id = Internal.newMutableList();
        public List<Long> user_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public DeleteFriendRequestBody build() {
            return new DeleteFriendRequestBody(this.user_id, this.user_ids, buildUnknownFields());
        }

        public Builder user_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_id = list;
            return this;
        }

        public Builder user_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.user_id.hashCode()) * 37) + this.user_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = Internal.copyOf("user_id", this.user_id);
        builder.user_ids = Internal.copyOf("user_ids", this.user_ids);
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
        if (!this.user_ids.isEmpty()) {
            sb.append(", user_ids=");
            sb.append(this.user_ids);
        }
        sb.replace(0, 2, "DeleteFriendRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeleteFriendRequestBody)) {
            return false;
        }
        DeleteFriendRequestBody deleteFriendRequestBody = (DeleteFriendRequestBody) obj;
        if (unknownFields().equals(deleteFriendRequestBody.unknownFields()) && this.user_id.equals(deleteFriendRequestBody.user_id) && this.user_ids.equals(deleteFriendRequestBody.user_ids)) {
            return true;
        }
        return false;
    }

    public DeleteFriendRequestBody(List<Long> list, List<Long> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public DeleteFriendRequestBody(List<Long> list, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = Internal.immutableCopyOf("user_id", list);
        this.user_ids = Internal.immutableCopyOf("user_ids", list2);
    }
}
