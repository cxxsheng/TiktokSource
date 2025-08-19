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
public final class LoadDeletedConversationRequestBody extends Message<LoadDeletedConversationRequestBody, Builder> {
    public static final ProtoAdapter<LoadDeletedConversationRequestBody> ADAPTER = new ProtoAdapter_LoadDeletedConversationRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = 20;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;

    public static final class ProtoAdapter_LoadDeletedConversationRequestBody extends ProtoAdapter<LoadDeletedConversationRequestBody> {
        public ProtoAdapter_LoadDeletedConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, LoadDeletedConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public LoadDeletedConversationRequestBody redact(LoadDeletedConversationRequestBody loadDeletedConversationRequestBody) {
            Builder builderNewBuilder = loadDeletedConversationRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LoadDeletedConversationRequestBody loadDeletedConversationRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, loadDeletedConversationRequestBody.cursor) + ProtoAdapter.INT32.encodedSizeWithTag(2, loadDeletedConversationRequestBody.limit) + loadDeletedConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LoadDeletedConversationRequestBody decode(ProtoReader protoReader) {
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
                            builder.limit(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LoadDeletedConversationRequestBody loadDeletedConversationRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, loadDeletedConversationRequestBody.cursor);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, loadDeletedConversationRequestBody.limit);
            protoWriter.writeBytes(loadDeletedConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LoadDeletedConversationRequestBody, Builder> {
        public Long cursor;
        public Integer limit;

        @Override // com.squareup.wire.Message.Builder
        public LoadDeletedConversationRequestBody build() {
            return new LoadDeletedConversationRequestBody(this.cursor, this.limit, buildUnknownFields());
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.cursor;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num = this.limit;
            if (num != null) {
                iHashCode3 = num.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        sb.replace(0, 2, "LoadDeletedConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LoadDeletedConversationRequestBody)) {
            return false;
        }
        LoadDeletedConversationRequestBody loadDeletedConversationRequestBody = (LoadDeletedConversationRequestBody) obj;
        if (unknownFields().equals(loadDeletedConversationRequestBody.unknownFields()) && Internal.equals(this.cursor, loadDeletedConversationRequestBody.cursor) && Internal.equals(this.limit, loadDeletedConversationRequestBody.limit)) {
            return true;
        }
        return false;
    }

    public LoadDeletedConversationRequestBody(Long l, Integer num) {
        this(l, num, ByteString.EMPTY);
    }

    public LoadDeletedConversationRequestBody(Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = num;
    }
}
