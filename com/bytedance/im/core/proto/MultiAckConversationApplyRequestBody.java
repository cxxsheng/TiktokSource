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
public final class MultiAckConversationApplyRequestBody extends Message<MultiAckConversationApplyRequestBody, Builder> {
    public static final ProtoAdapter<MultiAckConversationApplyRequestBody> ADAPTER = new ProtoAdapter_MultiAckConversationApplyRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AckApplyEntry#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<AckApplyEntry> apply_list;

    public static final class ProtoAdapter_MultiAckConversationApplyRequestBody extends ProtoAdapter<MultiAckConversationApplyRequestBody> {
        public ProtoAdapter_MultiAckConversationApplyRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MultiAckConversationApplyRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MultiAckConversationApplyRequestBody multiAckConversationApplyRequestBody) {
            return AckApplyEntry.ADAPTER.asRepeated().encodedSizeWithTag(1, multiAckConversationApplyRequestBody.apply_list) + multiAckConversationApplyRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MultiAckConversationApplyRequestBody redact(MultiAckConversationApplyRequestBody multiAckConversationApplyRequestBody) {
            Builder builderNewBuilder = multiAckConversationApplyRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.apply_list, AckApplyEntry.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MultiAckConversationApplyRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.apply_list.add(AckApplyEntry.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MultiAckConversationApplyRequestBody multiAckConversationApplyRequestBody) {
            AckApplyEntry.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, multiAckConversationApplyRequestBody.apply_list);
            protoWriter.writeBytes(multiAckConversationApplyRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MultiAckConversationApplyRequestBody, Builder> {
        public List<AckApplyEntry> apply_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MultiAckConversationApplyRequestBody build() {
            return new MultiAckConversationApplyRequestBody(this.apply_list, buildUnknownFields());
        }

        public Builder apply_list(List<AckApplyEntry> list) {
            Internal.checkElementsNotNull(list);
            this.apply_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.apply_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.apply_list = Internal.copyOf("apply_list", this.apply_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.apply_list.isEmpty()) {
            sb.append(", apply_list=");
            sb.append(this.apply_list);
        }
        sb.replace(0, 2, "MultiAckConversationApplyRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public MultiAckConversationApplyRequestBody(List<AckApplyEntry> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiAckConversationApplyRequestBody)) {
            return false;
        }
        MultiAckConversationApplyRequestBody multiAckConversationApplyRequestBody = (MultiAckConversationApplyRequestBody) obj;
        if (unknownFields().equals(multiAckConversationApplyRequestBody.unknownFields()) && this.apply_list.equals(multiAckConversationApplyRequestBody.apply_list)) {
            return true;
        }
        return false;
    }

    public MultiAckConversationApplyRequestBody(List<AckApplyEntry> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.apply_list = Internal.immutableCopyOf("apply_list", list);
    }
}
