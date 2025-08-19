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
public final class SetUserAllConversationsSettingsResponseBody extends Message<SetUserAllConversationsSettingsResponseBody, Builder> {
    public static final ProtoAdapter<SetUserAllConversationsSettingsResponseBody> ADAPTER = new ProtoAdapter_SetUserAllConversationsSettingsResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer status;

    public static final class ProtoAdapter_SetUserAllConversationsSettingsResponseBody extends ProtoAdapter<SetUserAllConversationsSettingsResponseBody> {
        public ProtoAdapter_SetUserAllConversationsSettingsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetUserAllConversationsSettingsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetUserAllConversationsSettingsResponseBody redact(SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody) {
            Builder builderNewBuilder = setUserAllConversationsSettingsResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, setUserAllConversationsSettingsResponseBody.status) + setUserAllConversationsSettingsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetUserAllConversationsSettingsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, setUserAllConversationsSettingsResponseBody.status);
            protoWriter.writeBytes(setUserAllConversationsSettingsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetUserAllConversationsSettingsResponseBody, Builder> {
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public SetUserAllConversationsSettingsResponseBody build() {
            return new SetUserAllConversationsSettingsResponseBody(this.status, buildUnknownFields());
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.status;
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
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        sb.replace(0, 2, "SetUserAllConversationsSettingsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public SetUserAllConversationsSettingsResponseBody(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetUserAllConversationsSettingsResponseBody)) {
            return false;
        }
        SetUserAllConversationsSettingsResponseBody setUserAllConversationsSettingsResponseBody = (SetUserAllConversationsSettingsResponseBody) obj;
        if (unknownFields().equals(setUserAllConversationsSettingsResponseBody.unknownFields()) && Internal.equals(this.status, setUserAllConversationsSettingsResponseBody.status)) {
            return true;
        }
        return false;
    }

    public SetUserAllConversationsSettingsResponseBody(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num;
    }
}
