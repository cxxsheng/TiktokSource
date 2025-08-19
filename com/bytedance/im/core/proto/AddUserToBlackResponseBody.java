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
public final class AddUserToBlackResponseBody extends Message<AddUserToBlackResponseBody, Builder> {
    public static final ProtoAdapter<AddUserToBlackResponseBody> ADAPTER = new ProtoAdapter_AddUserToBlackResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.FailedInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FailedInfo> failed_info;

    public static final class ProtoAdapter_AddUserToBlackResponseBody extends ProtoAdapter<AddUserToBlackResponseBody> {
        public ProtoAdapter_AddUserToBlackResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, AddUserToBlackResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AddUserToBlackResponseBody addUserToBlackResponseBody) {
            return FailedInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, addUserToBlackResponseBody.failed_info) + addUserToBlackResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AddUserToBlackResponseBody redact(AddUserToBlackResponseBody addUserToBlackResponseBody) {
            Builder builderNewBuilder = addUserToBlackResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.failed_info, FailedInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AddUserToBlackResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, AddUserToBlackResponseBody addUserToBlackResponseBody) {
            FailedInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, addUserToBlackResponseBody.failed_info);
            protoWriter.writeBytes(addUserToBlackResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AddUserToBlackResponseBody, Builder> {
        public List<FailedInfo> failed_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public AddUserToBlackResponseBody build() {
            return new AddUserToBlackResponseBody(this.failed_info, buildUnknownFields());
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
        sb.replace(0, 2, "AddUserToBlackResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public AddUserToBlackResponseBody(List<FailedInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddUserToBlackResponseBody)) {
            return false;
        }
        AddUserToBlackResponseBody addUserToBlackResponseBody = (AddUserToBlackResponseBody) obj;
        if (unknownFields().equals(addUserToBlackResponseBody.unknownFields()) && this.failed_info.equals(addUserToBlackResponseBody.failed_info)) {
            return true;
        }
        return false;
    }

    public AddUserToBlackResponseBody(List<FailedInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_info = Internal.immutableCopyOf("failed_info", list);
    }
}
