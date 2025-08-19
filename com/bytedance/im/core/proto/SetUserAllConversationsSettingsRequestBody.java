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
public final class SetUserAllConversationsSettingsRequestBody extends Message<SetUserAllConversationsSettingsRequestBody, Builder> {
    public static final ProtoAdapter<SetUserAllConversationsSettingsRequestBody> ADAPTER = new ProtoAdapter_SetUserAllConversationsSettingsRequestBody();
    public static final Integer DEFAULT_FAVORITE_TAG = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer favorite_tag;

    public static final class ProtoAdapter_SetUserAllConversationsSettingsRequestBody extends ProtoAdapter<SetUserAllConversationsSettingsRequestBody> {
        public ProtoAdapter_SetUserAllConversationsSettingsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetUserAllConversationsSettingsRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetUserAllConversationsSettingsRequestBody redact(SetUserAllConversationsSettingsRequestBody setUserAllConversationsSettingsRequestBody) {
            Builder builderNewBuilder = setUserAllConversationsSettingsRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetUserAllConversationsSettingsRequestBody setUserAllConversationsSettingsRequestBody) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, setUserAllConversationsSettingsRequestBody.favorite_tag) + setUserAllConversationsSettingsRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetUserAllConversationsSettingsRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.favorite_tag(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SetUserAllConversationsSettingsRequestBody setUserAllConversationsSettingsRequestBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, setUserAllConversationsSettingsRequestBody.favorite_tag);
            protoWriter.writeBytes(setUserAllConversationsSettingsRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetUserAllConversationsSettingsRequestBody, Builder> {
        public Integer favorite_tag;

        @Override // com.squareup.wire.Message.Builder
        public SetUserAllConversationsSettingsRequestBody build() {
            return new SetUserAllConversationsSettingsRequestBody(this.favorite_tag, buildUnknownFields());
        }

        public Builder favorite_tag(Integer num) {
            this.favorite_tag = num;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.favorite_tag;
            if (num != null) {
                iHashCode = num.hashCode();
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
        builder.favorite_tag = this.favorite_tag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.favorite_tag != null) {
            sb.append(", favorite_tag=");
            sb.append(this.favorite_tag);
        }
        sb.replace(0, 2, "SetUserAllConversationsSettingsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public SetUserAllConversationsSettingsRequestBody(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetUserAllConversationsSettingsRequestBody)) {
            return false;
        }
        SetUserAllConversationsSettingsRequestBody setUserAllConversationsSettingsRequestBody = (SetUserAllConversationsSettingsRequestBody) obj;
        if (unknownFields().equals(setUserAllConversationsSettingsRequestBody.unknownFields()) && Internal.equals(this.favorite_tag, setUserAllConversationsSettingsRequestBody.favorite_tag)) {
            return true;
        }
        return false;
    }

    public SetUserAllConversationsSettingsRequestBody(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.favorite_tag = num;
    }
}
