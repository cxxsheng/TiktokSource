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
public final class GetMessageInfoByIndexV2ResponseBody extends Message<GetMessageInfoByIndexV2ResponseBody, Builder> {
    public static final ProtoAdapter<GetMessageInfoByIndexV2ResponseBody> ADAPTER = new ProtoAdapter_GetMessageInfoByIndexV2ResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, MessageInfo> infos;

    public static final class Builder extends Message.Builder<GetMessageInfoByIndexV2ResponseBody, Builder> {
        public Map<Long, MessageInfo> infos = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public GetMessageInfoByIndexV2ResponseBody build() {
            return new GetMessageInfoByIndexV2ResponseBody(this.infos, buildUnknownFields());
        }

        public Builder infos(Map<Long, MessageInfo> map) {
            Internal.checkElementsNotNull(map);
            this.infos = map;
            return this;
        }
    }

    public static final class ProtoAdapter_GetMessageInfoByIndexV2ResponseBody extends ProtoAdapter<GetMessageInfoByIndexV2ResponseBody> {
        public final ProtoAdapter<Map<Long, MessageInfo>> infos;

        public ProtoAdapter_GetMessageInfoByIndexV2ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessageInfoByIndexV2ResponseBody.class);
            this.infos = ProtoAdapter.newMapAdapter(ProtoAdapter.INT64, MessageInfo.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody) {
            return this.infos.encodedSizeWithTag(1, getMessageInfoByIndexV2ResponseBody.infos) + getMessageInfoByIndexV2ResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageInfoByIndexV2ResponseBody redact(GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody) {
            Builder builderNewBuilder = getMessageInfoByIndexV2ResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.infos, MessageInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageInfoByIndexV2ResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.infos.putAll(this.infos.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody) {
            this.infos.encodeWithTag(protoWriter, 1, getMessageInfoByIndexV2ResponseBody.infos);
            protoWriter.writeBytes(getMessageInfoByIndexV2ResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.infos.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.infos = Internal.copyOf("infos", this.infos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.infos.isEmpty()) {
            sb.append(", infos=");
            sb.append(this.infos);
        }
        sb.replace(0, 2, "GetMessageInfoByIndexV2ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetMessageInfoByIndexV2ResponseBody(Map<Long, MessageInfo> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessageInfoByIndexV2ResponseBody)) {
            return false;
        }
        GetMessageInfoByIndexV2ResponseBody getMessageInfoByIndexV2ResponseBody = (GetMessageInfoByIndexV2ResponseBody) obj;
        if (unknownFields().equals(getMessageInfoByIndexV2ResponseBody.unknownFields()) && this.infos.equals(getMessageInfoByIndexV2ResponseBody.infos)) {
            return true;
        }
        return false;
    }

    public GetMessageInfoByIndexV2ResponseBody(Map<Long, MessageInfo> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.infos = Internal.immutableCopyOf("infos", map);
    }
}
