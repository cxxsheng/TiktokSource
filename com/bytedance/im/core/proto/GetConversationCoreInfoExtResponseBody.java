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
public final class GetConversationCoreInfoExtResponseBody extends Message<GetConversationCoreInfoExtResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationCoreInfoExtResponseBody> ADAPTER = new ProtoAdapter_GetConversationCoreInfoExtResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCoreInfoExt#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationCoreInfoExt> ext_list;

    public static final class ProtoAdapter_GetConversationCoreInfoExtResponseBody extends ProtoAdapter<GetConversationCoreInfoExtResponseBody> {
        public ProtoAdapter_GetConversationCoreInfoExtResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationCoreInfoExtResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody) {
            return ConversationCoreInfoExt.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationCoreInfoExtResponseBody.ext_list) + getConversationCoreInfoExtResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationCoreInfoExtResponseBody redact(GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody) {
            Builder builderNewBuilder = getConversationCoreInfoExtResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.ext_list, ConversationCoreInfoExt.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationCoreInfoExtResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ext_list.add(ConversationCoreInfoExt.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody) {
            ConversationCoreInfoExt.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationCoreInfoExtResponseBody.ext_list);
            protoWriter.writeBytes(getConversationCoreInfoExtResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationCoreInfoExtResponseBody, Builder> {
        public List<ConversationCoreInfoExt> ext_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationCoreInfoExtResponseBody build() {
            return new GetConversationCoreInfoExtResponseBody(this.ext_list, buildUnknownFields());
        }

        public Builder ext_list(List<ConversationCoreInfoExt> list) {
            Internal.checkElementsNotNull(list);
            this.ext_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.ext_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ext_list = Internal.copyOf("ext_list", this.ext_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.ext_list.isEmpty()) {
            sb.append(", ext_list=");
            sb.append(this.ext_list);
        }
        sb.replace(0, 2, "GetConversationCoreInfoExtResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationCoreInfoExtResponseBody(List<ConversationCoreInfoExt> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationCoreInfoExtResponseBody)) {
            return false;
        }
        GetConversationCoreInfoExtResponseBody getConversationCoreInfoExtResponseBody = (GetConversationCoreInfoExtResponseBody) obj;
        if (unknownFields().equals(getConversationCoreInfoExtResponseBody.unknownFields()) && this.ext_list.equals(getConversationCoreInfoExtResponseBody.ext_list)) {
            return true;
        }
        return false;
    }

    public GetConversationCoreInfoExtResponseBody(List<ConversationCoreInfoExt> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ext_list = Internal.immutableCopyOf("ext_list", list);
    }
}
