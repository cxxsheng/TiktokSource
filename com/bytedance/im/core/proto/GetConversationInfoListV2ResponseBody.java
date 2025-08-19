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
public final class GetConversationInfoListV2ResponseBody extends Message<GetConversationInfoListV2ResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationInfoListV2ResponseBody> ADAPTER = new ProtoAdapter_GetConversationInfoListV2ResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoV2#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationInfoV2> conversation_info_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> failed_conversation_short_ids;

    public static final class ProtoAdapter_GetConversationInfoListV2ResponseBody extends ProtoAdapter<GetConversationInfoListV2ResponseBody> {
        public ProtoAdapter_GetConversationInfoListV2ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationInfoListV2ResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationInfoListV2ResponseBody redact(GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody) {
            Builder builderNewBuilder = getConversationInfoListV2ResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversation_info_list, ConversationInfoV2.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody) {
            return ConversationInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(1, getConversationInfoListV2ResponseBody.conversation_info_list) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, getConversationInfoListV2ResponseBody.failed_conversation_short_ids) + getConversationInfoListV2ResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationInfoListV2ResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.failed_conversation_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_info_list.add(ConversationInfoV2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody) {
            ConversationInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getConversationInfoListV2ResponseBody.conversation_info_list);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, getConversationInfoListV2ResponseBody.failed_conversation_short_ids);
            protoWriter.writeBytes(getConversationInfoListV2ResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationInfoListV2ResponseBody, Builder> {
        public List<ConversationInfoV2> conversation_info_list = Internal.newMutableList();
        public List<Long> failed_conversation_short_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationInfoListV2ResponseBody build() {
            return new GetConversationInfoListV2ResponseBody(this.conversation_info_list, this.failed_conversation_short_ids, buildUnknownFields());
        }

        public Builder conversation_info_list(List<ConversationInfoV2> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_info_list = list;
            return this;
        }

        public Builder failed_conversation_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_conversation_short_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.conversation_info_list.hashCode()) * 37) + this.failed_conversation_short_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_info_list = Internal.copyOf("conversation_info_list", this.conversation_info_list);
        builder.failed_conversation_short_ids = Internal.copyOf("failed_conversation_short_ids", this.failed_conversation_short_ids);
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
        if (!this.failed_conversation_short_ids.isEmpty()) {
            sb.append(", failed_conversation_short_ids=");
            sb.append(this.failed_conversation_short_ids);
        }
        sb.replace(0, 2, "GetConversationInfoListV2ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationInfoListV2ResponseBody)) {
            return false;
        }
        GetConversationInfoListV2ResponseBody getConversationInfoListV2ResponseBody = (GetConversationInfoListV2ResponseBody) obj;
        if (unknownFields().equals(getConversationInfoListV2ResponseBody.unknownFields()) && this.conversation_info_list.equals(getConversationInfoListV2ResponseBody.conversation_info_list) && this.failed_conversation_short_ids.equals(getConversationInfoListV2ResponseBody.failed_conversation_short_ids)) {
            return true;
        }
        return false;
    }

    public GetConversationInfoListV2ResponseBody(List<ConversationInfoV2> list, List<Long> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public GetConversationInfoListV2ResponseBody(List<ConversationInfoV2> list, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_info_list = Internal.immutableCopyOf("conversation_info_list", list);
        this.failed_conversation_short_ids = Internal.immutableCopyOf("failed_conversation_short_ids", list2);
    }
}
