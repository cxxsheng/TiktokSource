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
public final class GetConversationsByTagRequestBody extends Message<GetConversationsByTagRequestBody, Builder> {
    public static final ProtoAdapter<GetConversationsByTagRequestBody> ADAPTER = new ProtoAdapter_GetConversationsByTagRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> user_custom_tag_id;

    public static final class ProtoAdapter_GetConversationsByTagRequestBody extends ProtoAdapter<GetConversationsByTagRequestBody> {
        public ProtoAdapter_GetConversationsByTagRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationsByTagRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsByTagRequestBody redact(GetConversationsByTagRequestBody getConversationsByTagRequestBody) {
            Builder builderNewBuilder = getConversationsByTagRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationsByTagRequestBody getConversationsByTagRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, getConversationsByTagRequestBody.tag_id) + protoAdapter.asRepeated().encodedSizeWithTag(2, getConversationsByTagRequestBody.user_custom_tag_id) + protoAdapter.encodedSizeWithTag(3, getConversationsByTagRequestBody.cursor) + protoAdapter.encodedSizeWithTag(4, getConversationsByTagRequestBody.limit) + getConversationsByTagRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsByTagRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.limit(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.user_custom_tag_id.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.tag_id.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationsByTagRequestBody getConversationsByTagRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, getConversationsByTagRequestBody.tag_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, getConversationsByTagRequestBody.user_custom_tag_id);
            protoAdapter.encodeWithTag(protoWriter, 3, getConversationsByTagRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 4, getConversationsByTagRequestBody.limit);
            protoWriter.writeBytes(getConversationsByTagRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationsByTagRequestBody, Builder> {
        public Long cursor;
        public Long limit;
        public List<Long> tag_id = Internal.newMutableList();
        public List<Long> user_custom_tag_id = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationsByTagRequestBody build() {
            Long l = this.cursor;
            if (l != null && this.limit != null) {
                return new GetConversationsByTagRequestBody(this.tag_id, this.user_custom_tag_id, this.cursor, this.limit, buildUnknownFields());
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

        public Builder tag_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.tag_id = list;
            return this;
        }

        public Builder user_custom_tag_id(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_custom_tag_id = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.tag_id.hashCode()) * 37) + this.user_custom_tag_id.hashCode()) * 37) + this.cursor.hashCode()) * 37) + this.limit.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_id = Internal.copyOf("tag_id", this.tag_id);
        builder.user_custom_tag_id = Internal.copyOf("user_custom_tag_id", this.user_custom_tag_id);
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.tag_id.isEmpty()) {
            sb.append(", tag_id=");
            sb.append(this.tag_id);
        }
        if (!this.user_custom_tag_id.isEmpty()) {
            sb.append(", user_custom_tag_id=");
            sb.append(this.user_custom_tag_id);
        }
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.replace(0, 2, "GetConversationsByTagRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationsByTagRequestBody)) {
            return false;
        }
        GetConversationsByTagRequestBody getConversationsByTagRequestBody = (GetConversationsByTagRequestBody) obj;
        if (unknownFields().equals(getConversationsByTagRequestBody.unknownFields()) && this.tag_id.equals(getConversationsByTagRequestBody.tag_id) && this.user_custom_tag_id.equals(getConversationsByTagRequestBody.user_custom_tag_id) && this.cursor.equals(getConversationsByTagRequestBody.cursor) && this.limit.equals(getConversationsByTagRequestBody.limit)) {
            return true;
        }
        return false;
    }

    public GetConversationsByTagRequestBody(List<Long> list, List<Long> list2, Long l, Long l2) {
        this(list, list2, l, l2, ByteString.EMPTY);
    }

    public GetConversationsByTagRequestBody(List<Long> list, List<Long> list2, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag_id = Internal.immutableCopyOf("tag_id", list);
        this.user_custom_tag_id = Internal.immutableCopyOf("user_custom_tag_id", list2);
        this.cursor = l;
        this.limit = l2;
    }
}
