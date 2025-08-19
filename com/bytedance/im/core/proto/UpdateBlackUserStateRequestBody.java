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
public final class UpdateBlackUserStateRequestBody extends Message<UpdateBlackUserStateRequestBody, Builder> {
    public static final ProtoAdapter<UpdateBlackUserStateRequestBody> ADAPTER = new ProtoAdapter_UpdateBlackUserStateRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.BlackInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<BlackInfo> black_info;

    public static final class ProtoAdapter_UpdateBlackUserStateRequestBody extends ProtoAdapter<UpdateBlackUserStateRequestBody> {
        public ProtoAdapter_UpdateBlackUserStateRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateBlackUserStateRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateBlackUserStateRequestBody updateBlackUserStateRequestBody) {
            return BlackInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, updateBlackUserStateRequestBody.black_info) + updateBlackUserStateRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateBlackUserStateRequestBody redact(UpdateBlackUserStateRequestBody updateBlackUserStateRequestBody) {
            Builder builderNewBuilder = updateBlackUserStateRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.black_info, BlackInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateBlackUserStateRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.black_info.add(BlackInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateBlackUserStateRequestBody updateBlackUserStateRequestBody) {
            BlackInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, updateBlackUserStateRequestBody.black_info);
            protoWriter.writeBytes(updateBlackUserStateRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateBlackUserStateRequestBody, Builder> {
        public List<BlackInfo> black_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public UpdateBlackUserStateRequestBody build() {
            return new UpdateBlackUserStateRequestBody(this.black_info, buildUnknownFields());
        }

        public Builder black_info(List<BlackInfo> list) {
            Internal.checkElementsNotNull(list);
            this.black_info = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.black_info.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.black_info = Internal.copyOf("black_info", this.black_info);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.black_info.isEmpty()) {
            sb.append(", black_info=");
            sb.append(this.black_info);
        }
        sb.replace(0, 2, "UpdateBlackUserStateRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public UpdateBlackUserStateRequestBody(List<BlackInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateBlackUserStateRequestBody)) {
            return false;
        }
        UpdateBlackUserStateRequestBody updateBlackUserStateRequestBody = (UpdateBlackUserStateRequestBody) obj;
        if (unknownFields().equals(updateBlackUserStateRequestBody.unknownFields()) && this.black_info.equals(updateBlackUserStateRequestBody.black_info)) {
            return true;
        }
        return false;
    }

    public UpdateBlackUserStateRequestBody(List<BlackInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.black_info = Internal.immutableCopyOf("black_info", list);
    }
}
