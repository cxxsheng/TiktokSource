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
public final class GetSubConversationListRequestBody extends Message<GetSubConversationListRequestBody, Builder> {
    public static final ProtoAdapter<GetSubConversationListRequestBody> ADAPTER = new ProtoAdapter_GetSubConversationListRequestBody();
    public static final Boolean DEFAULT_INCLUDE_PARTICIPANTS = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean include_participants;

    @WireField(adapter = "com.bytedance.im.core.proto.GetSubConversationListRequestParam#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GetSubConversationListRequestParam> sub_conv_list_req_params;

    public static final class ProtoAdapter_GetSubConversationListRequestBody extends ProtoAdapter<GetSubConversationListRequestBody> {
        public ProtoAdapter_GetSubConversationListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetSubConversationListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationListRequestBody redact(GetSubConversationListRequestBody getSubConversationListRequestBody) {
            Builder builderNewBuilder = getSubConversationListRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.sub_conv_list_req_params, GetSubConversationListRequestParam.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetSubConversationListRequestBody getSubConversationListRequestBody) {
            return GetSubConversationListRequestParam.ADAPTER.asRepeated().encodedSizeWithTag(1, getSubConversationListRequestBody.sub_conv_list_req_params) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getSubConversationListRequestBody.include_participants) + getSubConversationListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationListRequestBody decode(ProtoReader protoReader) {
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
                            builder.include_participants(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.sub_conv_list_req_params.add(GetSubConversationListRequestParam.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetSubConversationListRequestBody getSubConversationListRequestBody) {
            GetSubConversationListRequestParam.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getSubConversationListRequestBody.sub_conv_list_req_params);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getSubConversationListRequestBody.include_participants);
            protoWriter.writeBytes(getSubConversationListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetSubConversationListRequestBody, Builder> {
        public Boolean include_participants;
        public List<GetSubConversationListRequestParam> sub_conv_list_req_params = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetSubConversationListRequestBody build() {
            return new GetSubConversationListRequestBody(this.sub_conv_list_req_params, this.include_participants, buildUnknownFields());
        }

        public Builder include_participants(Boolean bool) {
            this.include_participants = bool;
            return this;
        }

        public Builder sub_conv_list_req_params(List<GetSubConversationListRequestParam> list) {
            Internal.checkElementsNotNull(list);
            this.sub_conv_list_req_params = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.sub_conv_list_req_params = Internal.copyOf("sub_conv_list_req_params", this.sub_conv_list_req_params);
        builder.include_participants = this.include_participants;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.sub_conv_list_req_params.hashCode()) * 37;
            Boolean bool = this.include_participants;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.sub_conv_list_req_params.isEmpty()) {
            sb.append(", sub_conv_list_req_params=");
            sb.append(this.sub_conv_list_req_params);
        }
        if (this.include_participants != null) {
            sb.append(", include_participants=");
            sb.append(this.include_participants);
        }
        sb.replace(0, 2, "GetSubConversationListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetSubConversationListRequestBody)) {
            return false;
        }
        GetSubConversationListRequestBody getSubConversationListRequestBody = (GetSubConversationListRequestBody) obj;
        if (unknownFields().equals(getSubConversationListRequestBody.unknownFields()) && this.sub_conv_list_req_params.equals(getSubConversationListRequestBody.sub_conv_list_req_params) && Internal.equals(this.include_participants, getSubConversationListRequestBody.include_participants)) {
            return true;
        }
        return false;
    }

    public GetSubConversationListRequestBody(List<GetSubConversationListRequestParam> list, Boolean bool) {
        this(list, bool, ByteString.EMPTY);
    }

    public GetSubConversationListRequestBody(List<GetSubConversationListRequestParam> list, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sub_conv_list_req_params = Internal.immutableCopyOf("sub_conv_list_req_params", list);
        this.include_participants = bool;
    }
}
