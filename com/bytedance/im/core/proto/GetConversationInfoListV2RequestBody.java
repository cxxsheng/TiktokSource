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
public final class GetConversationInfoListV2RequestBody extends Message<GetConversationInfoListV2RequestBody, Builder> {
    public static final ProtoAdapter<GetConversationInfoListV2RequestBody> ADAPTER = new ProtoAdapter_GetConversationInfoListV2RequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.GetConversationInfoV2RequestBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GetConversationInfoV2RequestBody> conversation_info_list;

    public static final class ProtoAdapter_GetConversationInfoListV2RequestBody extends ProtoAdapter<GetConversationInfoListV2RequestBody> {
        public ProtoAdapter_GetConversationInfoListV2RequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationInfoListV2RequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationInfoListV2RequestBody getConversationInfoListV2RequestBody) {
            return GetConversationInfoV2RequestBody.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationInfoListV2RequestBody.conversation_info_list) + getConversationInfoListV2RequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationInfoListV2RequestBody redact(GetConversationInfoListV2RequestBody getConversationInfoListV2RequestBody) {
            Builder builderNewBuilder = getConversationInfoListV2RequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversation_info_list, GetConversationInfoV2RequestBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationInfoListV2RequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_info_list.add(GetConversationInfoV2RequestBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationInfoListV2RequestBody getConversationInfoListV2RequestBody) {
            GetConversationInfoV2RequestBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationInfoListV2RequestBody.conversation_info_list);
            protoWriter.writeBytes(getConversationInfoListV2RequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationInfoListV2RequestBody, Builder> {
        public List<GetConversationInfoV2RequestBody> conversation_info_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationInfoListV2RequestBody build() {
            return new GetConversationInfoListV2RequestBody(this.conversation_info_list, buildUnknownFields());
        }

        public Builder conversation_info_list(List<GetConversationInfoV2RequestBody> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_info_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.conversation_info_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_info_list = Internal.copyOf("conversation_info_list", this.conversation_info_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversation_info_list.isEmpty()) {
            sb.append(", conversation_info_list=");
            sb.append(this.conversation_info_list);
        }
        sb.replace(0, 2, "GetConversationInfoListV2RequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationInfoListV2RequestBody(List<GetConversationInfoV2RequestBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationInfoListV2RequestBody)) {
            return false;
        }
        GetConversationInfoListV2RequestBody getConversationInfoListV2RequestBody = (GetConversationInfoListV2RequestBody) obj;
        if (unknownFields().equals(getConversationInfoListV2RequestBody.unknownFields()) && this.conversation_info_list.equals(getConversationInfoListV2RequestBody.conversation_info_list)) {
            return true;
        }
        return false;
    }

    public GetConversationInfoListV2RequestBody(List<GetConversationInfoV2RequestBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_info_list = Internal.immutableCopyOf("conversation_info_list", list);
    }
}
