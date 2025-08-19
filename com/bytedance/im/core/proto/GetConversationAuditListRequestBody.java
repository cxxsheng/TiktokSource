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
public final class GetConversationAuditListRequestBody extends Message<GetConversationAuditListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean no_clear_unread;
    public static final ProtoAdapter<GetConversationAuditListRequestBody> ADAPTER = new ProtoAdapter_GetConversationAuditListRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = 0;
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Boolean DEFAULT_NO_CLEAR_UNREAD = Boolean.FALSE;

    public static final class ProtoAdapter_GetConversationAuditListRequestBody extends ProtoAdapter<GetConversationAuditListRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;

        public ProtoAdapter_GetConversationAuditListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationAuditListRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditListRequestBody redact(GetConversationAuditListRequestBody getConversationAuditListRequestBody) {
            Builder builderNewBuilder = getConversationAuditListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationAuditListRequestBody getConversationAuditListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getConversationAuditListRequestBody.cursor) + ProtoAdapter.INT32.encodedSizeWithTag(2, getConversationAuditListRequestBody.limit) + protoAdapter.encodedSizeWithTag(3, getConversationAuditListRequestBody.conv_short_id) + ProtoAdapter.BOOL.encodedSizeWithTag(4, getConversationAuditListRequestBody.no_clear_unread) + this.biz_ext.encodedSizeWithTag(5, getConversationAuditListRequestBody.biz_ext) + getConversationAuditListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                                    }
                                } else {
                                    builder.no_clear_unread(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            }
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
        public void encode(ProtoWriter protoWriter, GetConversationAuditListRequestBody getConversationAuditListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getConversationAuditListRequestBody.cursor);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getConversationAuditListRequestBody.limit);
            protoAdapter.encodeWithTag(protoWriter, 3, getConversationAuditListRequestBody.conv_short_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, getConversationAuditListRequestBody.no_clear_unread);
            this.biz_ext.encodeWithTag(protoWriter, 5, getConversationAuditListRequestBody.biz_ext);
            protoWriter.writeBytes(getConversationAuditListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationAuditListRequestBody, Builder> {
        public Map<String, String> biz_ext = Internal.newMutableMap();
        public Long conv_short_id;
        public Long cursor;
        public Integer limit;
        public Boolean no_clear_unread;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationAuditListRequestBody build() {
            return new GetConversationAuditListRequestBody(this.cursor, this.limit, this.conv_short_id, this.no_clear_unread, this.biz_ext, buildUnknownFields());
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }

        public Builder no_clear_unread(Boolean bool) {
            this.no_clear_unread = bool;
            return this;
        }

        public Builder biz_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.biz_ext = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.conv_short_id = this.conv_short_id;
        builder.no_clear_unread = this.no_clear_unread;
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Long l = this.cursor;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num = this.limit;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.conv_short_id;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Boolean bool = this.no_clear_unread;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.biz_ext.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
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
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.no_clear_unread != null) {
            sb.append(", no_clear_unread=");
            sb.append(this.no_clear_unread);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        sb.replace(0, 2, "GetConversationAuditListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationAuditListRequestBody)) {
            return false;
        }
        GetConversationAuditListRequestBody getConversationAuditListRequestBody = (GetConversationAuditListRequestBody) obj;
        if (unknownFields().equals(getConversationAuditListRequestBody.unknownFields()) && Internal.equals(this.cursor, getConversationAuditListRequestBody.cursor) && Internal.equals(this.limit, getConversationAuditListRequestBody.limit) && Internal.equals(this.conv_short_id, getConversationAuditListRequestBody.conv_short_id) && Internal.equals(this.no_clear_unread, getConversationAuditListRequestBody.no_clear_unread) && this.biz_ext.equals(getConversationAuditListRequestBody.biz_ext)) {
            return true;
        }
        return false;
    }

    public GetConversationAuditListRequestBody(Long l, Integer num, Long l2, Boolean bool, Map<String, String> map) {
        this(l, num, l2, bool, map, ByteString.EMPTY);
    }

    public GetConversationAuditListRequestBody(Long l, Integer num, Long l2, Boolean bool, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = num;
        this.conv_short_id = l2;
        this.no_clear_unread = bool;
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map);
    }
}
