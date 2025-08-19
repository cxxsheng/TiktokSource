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
public final class GetConversationSettingInfoExtResponseBody extends Message<GetConversationSettingInfoExtResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationSettingInfoExtResponseBody> ADAPTER = new ProtoAdapter_GetConversationSettingInfoExtResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationSettingInfoExt#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationSettingInfoExt> ext_list;

    public static final class ProtoAdapter_GetConversationSettingInfoExtResponseBody extends ProtoAdapter<GetConversationSettingInfoExtResponseBody> {
        public ProtoAdapter_GetConversationSettingInfoExtResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationSettingInfoExtResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody) {
            return ConversationSettingInfoExt.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationSettingInfoExtResponseBody.ext_list) + getConversationSettingInfoExtResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSettingInfoExtResponseBody redact(GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody) {
            Builder builderNewBuilder = getConversationSettingInfoExtResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.ext_list, ConversationSettingInfoExt.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSettingInfoExtResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ext_list.add(ConversationSettingInfoExt.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody) {
            ConversationSettingInfoExt.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationSettingInfoExtResponseBody.ext_list);
            protoWriter.writeBytes(getConversationSettingInfoExtResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationSettingInfoExtResponseBody, Builder> {
        public List<ConversationSettingInfoExt> ext_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationSettingInfoExtResponseBody build() {
            return new GetConversationSettingInfoExtResponseBody(this.ext_list, buildUnknownFields());
        }

        public Builder ext_list(List<ConversationSettingInfoExt> list) {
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
        sb.replace(0, 2, "GetConversationSettingInfoExtResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationSettingInfoExtResponseBody(List<ConversationSettingInfoExt> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationSettingInfoExtResponseBody)) {
            return false;
        }
        GetConversationSettingInfoExtResponseBody getConversationSettingInfoExtResponseBody = (GetConversationSettingInfoExtResponseBody) obj;
        if (unknownFields().equals(getConversationSettingInfoExtResponseBody.unknownFields()) && this.ext_list.equals(getConversationSettingInfoExtResponseBody.ext_list)) {
            return true;
        }
        return false;
    }

    public GetConversationSettingInfoExtResponseBody(List<ConversationSettingInfoExt> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ext_list = Internal.immutableCopyOf("ext_list", list);
    }
}
