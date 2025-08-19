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
public final class IsConvsMemberRequestBody extends Message<IsConvsMemberRequestBody, Builder> {
    public static final ProtoAdapter<IsConvsMemberRequestBody> ADAPTER = new ProtoAdapter_IsConvsMemberRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> conv_short_id;

    public static final class ProtoAdapter_IsConvsMemberRequestBody extends ProtoAdapter<IsConvsMemberRequestBody> {
        public ProtoAdapter_IsConvsMemberRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, IsConvsMemberRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public IsConvsMemberRequestBody redact(IsConvsMemberRequestBody isConvsMemberRequestBody) {
            Builder builderNewBuilder = isConvsMemberRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IsConvsMemberRequestBody isConvsMemberRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, isConvsMemberRequestBody.conv_short_id) + isConvsMemberRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IsConvsMemberRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conv_short_id.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, IsConvsMemberRequestBody isConvsMemberRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, isConvsMemberRequestBody.conv_short_id);
            protoWriter.writeBytes(isConvsMemberRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<IsConvsMemberRequestBody, Builder> {
        public List<Long> conv_short_id = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public IsConvsMemberRequestBody build() {
            return new IsConvsMemberRequestBody(this.conv_short_id, buildUnknownFields());
        }

        public Builder conv_short_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.conv_short_id = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conv_short_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = Internal.copyOf("conv_short_id", this.conv_short_id);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conv_short_id.isEmpty()) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        sb.replace(0, 2, "IsConvsMemberRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public IsConvsMemberRequestBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IsConvsMemberRequestBody)) {
            return false;
        }
        IsConvsMemberRequestBody isConvsMemberRequestBody = (IsConvsMemberRequestBody) obj;
        if (unknownFields().equals(isConvsMemberRequestBody.unknownFields()) && this.conv_short_id.equals(isConvsMemberRequestBody.conv_short_id)) {
            return true;
        }
        return false;
    }

    public IsConvsMemberRequestBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = Internal.immutableCopyOf("conv_short_id", list);
    }
}
