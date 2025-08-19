package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetMassConversationMemberInfoResponseBody extends Message<GetMassConversationMemberInfoResponseBody, Builder> {
    public static final ProtoAdapter<GetMassConversationMemberInfoResponseBody> ADAPTER = new ProtoAdapter_GetMassConversationMemberInfoResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MemberInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, MemberInfo> member_infos;

    public static final class Builder extends Message.Builder<GetMassConversationMemberInfoResponseBody, Builder> {
        public Map<Long, MemberInfo> member_infos = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public GetMassConversationMemberInfoResponseBody build() {
            return new GetMassConversationMemberInfoResponseBody(this.member_infos, buildUnknownFields());
        }

        public Builder member_infos(Map<Long, MemberInfo> map) {
            Internal.checkElementsNotNull(map);
            this.member_infos = map;
            return this;
        }
    }

    public static final class ProtoAdapter_GetMassConversationMemberInfoResponseBody extends ProtoAdapter<GetMassConversationMemberInfoResponseBody> {
        public final ProtoAdapter<Map<Long, MemberInfo>> member_infos;

        public ProtoAdapter_GetMassConversationMemberInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMassConversationMemberInfoResponseBody.class);
            this.member_infos = ProtoAdapter.newMapAdapter(ProtoAdapter.INT64, MemberInfo.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody) {
            return this.member_infos.encodedSizeWithTag(1, getMassConversationMemberInfoResponseBody.member_infos) + getMassConversationMemberInfoResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMassConversationMemberInfoResponseBody redact(GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody) {
            Builder builderNewBuilder = getMassConversationMemberInfoResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.member_infos, MemberInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMassConversationMemberInfoResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.member_infos.putAll(this.member_infos.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody) {
            this.member_infos.encodeWithTag(protoWriter, 1, getMassConversationMemberInfoResponseBody.member_infos);
            protoWriter.writeBytes(getMassConversationMemberInfoResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.member_infos.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.member_infos = Internal.copyOf("member_infos", this.member_infos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.member_infos.isEmpty()) {
            sb.append(", member_infos=");
            sb.append(this.member_infos);
        }
        sb.replace(0, 2, "GetMassConversationMemberInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetMassConversationMemberInfoResponseBody(Map<Long, MemberInfo> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMassConversationMemberInfoResponseBody)) {
            return false;
        }
        GetMassConversationMemberInfoResponseBody getMassConversationMemberInfoResponseBody = (GetMassConversationMemberInfoResponseBody) obj;
        if (unknownFields().equals(getMassConversationMemberInfoResponseBody.unknownFields()) && this.member_infos.equals(getMassConversationMemberInfoResponseBody.member_infos)) {
            return true;
        }
        return false;
    }

    public GetMassConversationMemberInfoResponseBody(Map<Long, MemberInfo> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.member_infos = Internal.immutableCopyOf("member_infos", map);
    }
}
