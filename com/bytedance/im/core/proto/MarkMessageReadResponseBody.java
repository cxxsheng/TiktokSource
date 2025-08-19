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
public final class MarkMessageReadResponseBody extends Message<MarkMessageReadResponseBody, Builder> {
    public static final ProtoAdapter<MarkMessageReadResponseBody> ADAPTER = new ProtoAdapter_MarkMessageReadResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkMessageSuccessInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MarkMessageSuccessInfo> mark_message_success_infos;

    public static final class ProtoAdapter_MarkMessageReadResponseBody extends ProtoAdapter<MarkMessageReadResponseBody> {
        public ProtoAdapter_MarkMessageReadResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMessageReadResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMessageReadResponseBody markMessageReadResponseBody) {
            return MarkMessageSuccessInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, markMessageReadResponseBody.mark_message_success_infos) + markMessageReadResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageReadResponseBody redact(MarkMessageReadResponseBody markMessageReadResponseBody) {
            Builder builderNewBuilder = markMessageReadResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.mark_message_success_infos, MarkMessageSuccessInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMessageReadResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.mark_message_success_infos.add(MarkMessageSuccessInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkMessageReadResponseBody markMessageReadResponseBody) {
            MarkMessageSuccessInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, markMessageReadResponseBody.mark_message_success_infos);
            protoWriter.writeBytes(markMessageReadResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkMessageReadResponseBody, Builder> {
        public List<MarkMessageSuccessInfo> mark_message_success_infos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MarkMessageReadResponseBody build() {
            return new MarkMessageReadResponseBody(this.mark_message_success_infos, buildUnknownFields());
        }

        public Builder mark_message_success_infos(List<MarkMessageSuccessInfo> list) {
            Internal.checkElementsNotNull(list);
            this.mark_message_success_infos = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.mark_message_success_infos.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.mark_message_success_infos = Internal.copyOf("mark_message_success_infos", this.mark_message_success_infos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.mark_message_success_infos.isEmpty()) {
            sb.append(", mark_message_success_infos=");
            sb.append(this.mark_message_success_infos);
        }
        sb.replace(0, 2, "MarkMessageReadResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public MarkMessageReadResponseBody(List<MarkMessageSuccessInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMessageReadResponseBody)) {
            return false;
        }
        MarkMessageReadResponseBody markMessageReadResponseBody = (MarkMessageReadResponseBody) obj;
        if (unknownFields().equals(markMessageReadResponseBody.unknownFields()) && this.mark_message_success_infos.equals(markMessageReadResponseBody.mark_message_success_infos)) {
            return true;
        }
        return false;
    }

    public MarkMessageReadResponseBody(List<MarkMessageSuccessInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mark_message_success_infos = Internal.immutableCopyOf("mark_message_success_infos", list);
    }
}
