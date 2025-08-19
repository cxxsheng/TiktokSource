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
public final class ListCommandMessageRequestBody extends Message<ListCommandMessageRequestBody, Builder> {
    public static final ProtoAdapter<ListCommandMessageRequestBody> ADAPTER = new ProtoAdapter_ListCommandMessageRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final Boolean DEFAULT_REVERSE = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean reverse;

    public static final class ProtoAdapter_ListCommandMessageRequestBody extends ProtoAdapter<ListCommandMessageRequestBody> {
        public ProtoAdapter_ListCommandMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ListCommandMessageRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ListCommandMessageRequestBody redact(ListCommandMessageRequestBody listCommandMessageRequestBody) {
            Builder builderNewBuilder = listCommandMessageRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ListCommandMessageRequestBody listCommandMessageRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, listCommandMessageRequestBody.cursor) + protoAdapter.encodedSizeWithTag(2, listCommandMessageRequestBody.limit) + ProtoAdapter.BOOL.encodedSizeWithTag(3, listCommandMessageRequestBody.reverse) + listCommandMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ListCommandMessageRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.reverse(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ListCommandMessageRequestBody listCommandMessageRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, listCommandMessageRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 2, listCommandMessageRequestBody.limit);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, listCommandMessageRequestBody.reverse);
            protoWriter.writeBytes(listCommandMessageRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.reverse = this.reverse;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ListCommandMessageRequestBody, Builder> {
        public Long cursor;
        public Long limit;
        public Boolean reverse;

        @Override // com.squareup.wire.Message.Builder
        public ListCommandMessageRequestBody build() {
            Long l = this.cursor;
            if (l != null && this.limit != null) {
                return new ListCommandMessageRequestBody(this.cursor, this.limit, this.reverse, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "cursor", this.limit, "limit");
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder reverse(Boolean bool) {
            this.reverse = bool;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.cursor.hashCode()) * 37) + this.limit.hashCode()) * 37;
            Boolean bool = this.reverse;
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
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", limit=");
        sb.append(this.limit);
        if (this.reverse != null) {
            sb.append(", reverse=");
            sb.append(this.reverse);
        }
        sb.replace(0, 2, "ListCommandMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ListCommandMessageRequestBody)) {
            return false;
        }
        ListCommandMessageRequestBody listCommandMessageRequestBody = (ListCommandMessageRequestBody) obj;
        if (unknownFields().equals(listCommandMessageRequestBody.unknownFields()) && this.cursor.equals(listCommandMessageRequestBody.cursor) && this.limit.equals(listCommandMessageRequestBody.limit) && Internal.equals(this.reverse, listCommandMessageRequestBody.reverse)) {
            return true;
        }
        return false;
    }

    public ListCommandMessageRequestBody(Long l, Long l2, Boolean bool) {
        this(l, l2, bool, ByteString.EMPTY);
    }

    public ListCommandMessageRequestBody(Long l, Long l2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = l2;
        this.reverse = bool;
    }
}
