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
public final class SetBlocklistResponseBody extends Message<SetBlocklistResponseBody, Builder> {
    public static final ProtoAdapter<SetBlocklistResponseBody> ADAPTER = new ProtoAdapter_SetBlocklistResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> failed_list;

    public static final class ProtoAdapter_SetBlocklistResponseBody extends ProtoAdapter<SetBlocklistResponseBody> {
        public ProtoAdapter_SetBlocklistResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetBlocklistResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetBlocklistResponseBody redact(SetBlocklistResponseBody setBlocklistResponseBody) {
            Builder builderNewBuilder = setBlocklistResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetBlocklistResponseBody setBlocklistResponseBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, setBlocklistResponseBody.failed_list) + setBlocklistResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetBlocklistResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.failed_list.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SetBlocklistResponseBody setBlocklistResponseBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, setBlocklistResponseBody.failed_list);
            protoWriter.writeBytes(setBlocklistResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetBlocklistResponseBody, Builder> {
        public List<Long> failed_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public SetBlocklistResponseBody build() {
            return new SetBlocklistResponseBody(this.failed_list, buildUnknownFields());
        }

        public Builder failed_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.failed_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_list = Internal.copyOf("failed_list", this.failed_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.failed_list.isEmpty()) {
            sb.append(", failed_list=");
            sb.append(this.failed_list);
        }
        sb.replace(0, 2, "SetBlocklistResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public SetBlocklistResponseBody(List<Long> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetBlocklistResponseBody)) {
            return false;
        }
        SetBlocklistResponseBody setBlocklistResponseBody = (SetBlocklistResponseBody) obj;
        if (unknownFields().equals(setBlocklistResponseBody.unknownFields()) && this.failed_list.equals(setBlocklistResponseBody.failed_list)) {
            return true;
        }
        return false;
    }

    public SetBlocklistResponseBody(List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_list = Internal.immutableCopyOf("failed_list", list);
    }
}
