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
public final class GetConversationMarkTypeResponseBody extends Message<GetConversationMarkTypeResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationMarkTypeResponseBody> ADAPTER = new ProtoAdapter_GetConversationMarkTypeResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> mark_types;

    public static final class ProtoAdapter_GetConversationMarkTypeResponseBody extends ProtoAdapter<GetConversationMarkTypeResponseBody> {
        public ProtoAdapter_GetConversationMarkTypeResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationMarkTypeResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMarkTypeResponseBody redact(GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody) {
            Builder builderNewBuilder = getConversationMarkTypeResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, getConversationMarkTypeResponseBody.mark_types) + getConversationMarkTypeResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMarkTypeResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.mark_types.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, getConversationMarkTypeResponseBody.mark_types);
            protoWriter.writeBytes(getConversationMarkTypeResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationMarkTypeResponseBody, Builder> {
        public List<String> mark_types = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationMarkTypeResponseBody build() {
            return new GetConversationMarkTypeResponseBody(this.mark_types, buildUnknownFields());
        }

        public Builder mark_types(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.mark_types = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.mark_types.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.mark_types = Internal.copyOf("mark_types", this.mark_types);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.mark_types.isEmpty()) {
            sb.append(", mark_types=");
            sb.append(this.mark_types);
        }
        sb.replace(0, 2, "GetConversationMarkTypeResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationMarkTypeResponseBody(List<String> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationMarkTypeResponseBody)) {
            return false;
        }
        GetConversationMarkTypeResponseBody getConversationMarkTypeResponseBody = (GetConversationMarkTypeResponseBody) obj;
        if (unknownFields().equals(getConversationMarkTypeResponseBody.unknownFields()) && this.mark_types.equals(getConversationMarkTypeResponseBody.mark_types)) {
            return true;
        }
        return false;
    }

    public GetConversationMarkTypeResponseBody(List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mark_types = Internal.immutableCopyOf("mark_types", list);
    }
}
