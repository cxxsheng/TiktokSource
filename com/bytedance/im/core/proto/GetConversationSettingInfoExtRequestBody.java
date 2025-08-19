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
public final class GetConversationSettingInfoExtRequestBody extends Message<GetConversationSettingInfoExtRequestBody, Builder> {
    public static final ProtoAdapter<GetConversationSettingInfoExtRequestBody> ADAPTER = new ProtoAdapter_GetConversationSettingInfoExtRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> ext_key;

    public static final class ProtoAdapter_GetConversationSettingInfoExtRequestBody extends ProtoAdapter<GetConversationSettingInfoExtRequestBody> {
        public ProtoAdapter_GetConversationSettingInfoExtRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationSettingInfoExtRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSettingInfoExtRequestBody redact(GetConversationSettingInfoExtRequestBody getConversationSettingInfoExtRequestBody) {
            Builder builderNewBuilder = getConversationSettingInfoExtRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationSettingInfoExtRequestBody getConversationSettingInfoExtRequestBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, getConversationSettingInfoExtRequestBody.conv_short_id) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, getConversationSettingInfoExtRequestBody.ext_key) + getConversationSettingInfoExtRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSettingInfoExtRequestBody decode(ProtoReader protoReader) {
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
                            builder.ext_key.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.conv_short_id.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationSettingInfoExtRequestBody getConversationSettingInfoExtRequestBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, getConversationSettingInfoExtRequestBody.conv_short_id);
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, getConversationSettingInfoExtRequestBody.ext_key);
            protoWriter.writeBytes(getConversationSettingInfoExtRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationSettingInfoExtRequestBody, Builder> {
        public List<Long> conv_short_id = Internal.newMutableList();
        public List<String> ext_key = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationSettingInfoExtRequestBody build() {
            return new GetConversationSettingInfoExtRequestBody(this.conv_short_id, this.ext_key, buildUnknownFields());
        }

        public Builder conv_short_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.conv_short_id = list;
            return this;
        }

        public Builder ext_key(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.ext_key = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.conv_short_id.hashCode()) * 37) + this.ext_key.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = Internal.copyOf("conv_short_id", this.conv_short_id);
        builder.ext_key = Internal.copyOf("ext_key", this.ext_key);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conv_short_id.isEmpty()) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (!this.ext_key.isEmpty()) {
            sb.append(", ext_key=");
            sb.append(this.ext_key);
        }
        sb.replace(0, 2, "GetConversationSettingInfoExtRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationSettingInfoExtRequestBody)) {
            return false;
        }
        GetConversationSettingInfoExtRequestBody getConversationSettingInfoExtRequestBody = (GetConversationSettingInfoExtRequestBody) obj;
        if (unknownFields().equals(getConversationSettingInfoExtRequestBody.unknownFields()) && this.conv_short_id.equals(getConversationSettingInfoExtRequestBody.conv_short_id) && this.ext_key.equals(getConversationSettingInfoExtRequestBody.ext_key)) {
            return true;
        }
        return false;
    }

    public GetConversationSettingInfoExtRequestBody(List<Long> list, List<String> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public GetConversationSettingInfoExtRequestBody(List<Long> list, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = Internal.immutableCopyOf("conv_short_id", list);
        this.ext_key = Internal.immutableCopyOf("ext_key", list2);
    }
}
