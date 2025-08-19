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
public final class ClearConversationMessageV2ResponseBody extends Message<ClearConversationMessageV2ResponseBody, Builder> {
    public static final ProtoAdapter<ClearConversationMessageV2ResponseBody> ADAPTER = new ProtoAdapter_ClearConversationMessageV2ResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String show_empty_conv;

    public static final class ProtoAdapter_ClearConversationMessageV2ResponseBody extends ProtoAdapter<ClearConversationMessageV2ResponseBody> {
        public ProtoAdapter_ClearConversationMessageV2ResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClearConversationMessageV2ResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationMessageV2ResponseBody redact(ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody) {
            Builder builderNewBuilder = clearConversationMessageV2ResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, clearConversationMessageV2ResponseBody.show_empty_conv) + clearConversationMessageV2ResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationMessageV2ResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.show_empty_conv(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, clearConversationMessageV2ResponseBody.show_empty_conv);
            protoWriter.writeBytes(clearConversationMessageV2ResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClearConversationMessageV2ResponseBody, Builder> {
        public String show_empty_conv;

        @Override // com.squareup.wire.Message.Builder
        public ClearConversationMessageV2ResponseBody build() {
            return new ClearConversationMessageV2ResponseBody(this.show_empty_conv, buildUnknownFields());
        }

        public Builder show_empty_conv(String str) {
            this.show_empty_conv = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.show_empty_conv;
            if (str != null) {
                iHashCode = str.hashCode();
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
        builder.show_empty_conv = this.show_empty_conv;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.show_empty_conv != null) {
            sb.append(", show_empty_conv=");
            sb.append(this.show_empty_conv);
        }
        sb.replace(0, 2, "ClearConversationMessageV2ResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public ClearConversationMessageV2ResponseBody(String str) {
        this(str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClearConversationMessageV2ResponseBody)) {
            return false;
        }
        ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody = (ClearConversationMessageV2ResponseBody) obj;
        if (unknownFields().equals(clearConversationMessageV2ResponseBody.unknownFields()) && Internal.equals(this.show_empty_conv, clearConversationMessageV2ResponseBody.show_empty_conv)) {
            return true;
        }
        return false;
    }

    public ClearConversationMessageV2ResponseBody(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.show_empty_conv = str;
    }
}
