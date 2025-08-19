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
public final class UpdateBlackUserStateResponseBody extends Message<UpdateBlackUserStateResponseBody, Builder> {
    public static final ProtoAdapter<UpdateBlackUserStateResponseBody> ADAPTER = new ProtoAdapter_UpdateBlackUserStateResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.FailedInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FailedInfo> failed_info;

    public static final class ProtoAdapter_UpdateBlackUserStateResponseBody extends ProtoAdapter<UpdateBlackUserStateResponseBody> {
        public ProtoAdapter_UpdateBlackUserStateResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateBlackUserStateResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody) {
            return FailedInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, updateBlackUserStateResponseBody.failed_info) + updateBlackUserStateResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateBlackUserStateResponseBody redact(UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody) {
            Builder builderNewBuilder = updateBlackUserStateResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.failed_info, FailedInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateBlackUserStateResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody) {
            FailedInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, updateBlackUserStateResponseBody.failed_info);
            protoWriter.writeBytes(updateBlackUserStateResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateBlackUserStateResponseBody, Builder> {
        public List<FailedInfo> failed_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public UpdateBlackUserStateResponseBody build() {
            return new UpdateBlackUserStateResponseBody(this.failed_info, buildUnknownFields());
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
        sb.replace(0, 2, "UpdateBlackUserStateResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public UpdateBlackUserStateResponseBody(List<FailedInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateBlackUserStateResponseBody)) {
            return false;
        }
        UpdateBlackUserStateResponseBody updateBlackUserStateResponseBody = (UpdateBlackUserStateResponseBody) obj;
        if (unknownFields().equals(updateBlackUserStateResponseBody.unknownFields()) && this.failed_info.equals(updateBlackUserStateResponseBody.failed_info)) {
            return true;
        }
        return false;
    }

    public UpdateBlackUserStateResponseBody(List<FailedInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_info = Internal.immutableCopyOf("failed_info", list);
    }
}
