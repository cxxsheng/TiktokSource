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
public final class RecallMessageResponseBody extends Message<RecallMessageResponseBody, Builder> {
    public static final ProtoAdapter<RecallMessageResponseBody> ADAPTER = new ProtoAdapter_RecallMessageResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String toast;

    public static final class ProtoAdapter_RecallMessageResponseBody extends ProtoAdapter<RecallMessageResponseBody> {
        public ProtoAdapter_RecallMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, RecallMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RecallMessageResponseBody redact(RecallMessageResponseBody recallMessageResponseBody) {
            Builder builderNewBuilder = recallMessageResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecallMessageResponseBody recallMessageResponseBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, recallMessageResponseBody.toast) + recallMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecallMessageResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.toast(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RecallMessageResponseBody recallMessageResponseBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, recallMessageResponseBody.toast);
            protoWriter.writeBytes(recallMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RecallMessageResponseBody, Builder> {
        public String toast;

        @Override // com.squareup.wire.Message.Builder
        public RecallMessageResponseBody build() {
            return new RecallMessageResponseBody(this.toast, buildUnknownFields());
        }

        public Builder toast(String str) {
            this.toast = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.toast;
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
        builder.toast = this.toast;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.toast != null) {
            sb.append(", toast=");
            sb.append(this.toast);
        }
        sb.replace(0, 2, "RecallMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public RecallMessageResponseBody(String str) {
        this(str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecallMessageResponseBody)) {
            return false;
        }
        RecallMessageResponseBody recallMessageResponseBody = (RecallMessageResponseBody) obj;
        if (unknownFields().equals(recallMessageResponseBody.unknownFields()) && Internal.equals(this.toast, recallMessageResponseBody.toast)) {
            return true;
        }
        return false;
    }

    public RecallMessageResponseBody(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.toast = str;
    }
}
