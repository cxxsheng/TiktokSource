package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetCSBConversationInfoResponseBody extends Message<GetCSBConversationInfoResponseBody, Builder> {
    public static final ProtoAdapter<GetCSBConversationInfoResponseBody> ADAPTER = new ProtoAdapter_GetCSBConversationInfoResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.CSBConversationInfo#ADAPTER", tag = 1)
    public final CSBConversationInfo conversation_info;

    public static final class ProtoAdapter_GetCSBConversationInfoResponseBody extends ProtoAdapter<GetCSBConversationInfoResponseBody> {
        public ProtoAdapter_GetCSBConversationInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBConversationInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody) {
            return CSBConversationInfo.ADAPTER.encodedSizeWithTag(1, getCSBConversationInfoResponseBody.conversation_info) + getCSBConversationInfoResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBConversationInfoResponseBody redact(GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody) {
            Builder builderNewBuilder = getCSBConversationInfoResponseBody.newBuilder();
            CSBConversationInfo cSBConversationInfo = builderNewBuilder.conversation_info;
            if (cSBConversationInfo != null) {
                builderNewBuilder.conversation_info = CSBConversationInfo.ADAPTER.redact(cSBConversationInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBConversationInfoResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_info(CSBConversationInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody) {
            CSBConversationInfo.ADAPTER.encodeWithTag(protoWriter, 1, getCSBConversationInfoResponseBody.conversation_info);
            protoWriter.writeBytes(getCSBConversationInfoResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCSBConversationInfoResponseBody, Builder> {
        public CSBConversationInfo conversation_info;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBConversationInfoResponseBody build() {
            return new GetCSBConversationInfoResponseBody(this.conversation_info, buildUnknownFields());
        }

        public Builder conversation_info(CSBConversationInfo cSBConversationInfo) {
            this.conversation_info = cSBConversationInfo;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            CSBConversationInfo cSBConversationInfo = this.conversation_info;
            if (cSBConversationInfo != null) {
                iHashCode = cSBConversationInfo.hashCode();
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
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_info = this.conversation_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_info != null) {
            sb.append(", conversation_info=");
            sb.append(this.conversation_info);
        }
        sb.replace(0, 2, "GetCSBConversationInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetCSBConversationInfoResponseBody(CSBConversationInfo cSBConversationInfo) {
        this(cSBConversationInfo, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBConversationInfoResponseBody)) {
            return false;
        }
        GetCSBConversationInfoResponseBody getCSBConversationInfoResponseBody = (GetCSBConversationInfoResponseBody) obj;
        if (unknownFields().equals(getCSBConversationInfoResponseBody.unknownFields()) && Internal.equals(this.conversation_info, getCSBConversationInfoResponseBody.conversation_info)) {
            return true;
        }
        return false;
    }

    public GetCSBConversationInfoResponseBody(CSBConversationInfo cSBConversationInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_info = cSBConversationInfo;
    }
}
