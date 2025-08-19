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
public final class MarkMsgUnreadCountReportRequestBody extends Message<MarkMsgUnreadCountReportRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Map<Long, Long> tag_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_unread_count;
    public static final ProtoAdapter<MarkMsgUnreadCountReportRequestBody> ADAPTER = new ProtoAdapter_MarkMsgUnreadCountReportRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_TOTAL_UNREAD_COUNT = 0L;

    public static final class ProtoAdapter_MarkMsgUnreadCountReportRequestBody extends ProtoAdapter<MarkMsgUnreadCountReportRequestBody> {
        public final ProtoAdapter<Map<Long, Long>> tag_unread_count;

        public ProtoAdapter_MarkMsgUnreadCountReportRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMsgUnreadCountReportRequestBody.class);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            this.tag_unread_count = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgUnreadCountReportRequestBody redact(MarkMsgUnreadCountReportRequestBody markMsgUnreadCountReportRequestBody) {
            Builder builderNewBuilder = markMsgUnreadCountReportRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMsgUnreadCountReportRequestBody markMsgUnreadCountReportRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, markMsgUnreadCountReportRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, markMsgUnreadCountReportRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, markMsgUnreadCountReportRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, markMsgUnreadCountReportRequestBody.total_unread_count) + this.tag_unread_count.encodedSizeWithTag(5, markMsgUnreadCountReportRequestBody.tag_unread_count) + markMsgUnreadCountReportRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgUnreadCountReportRequestBody decode(ProtoReader protoReader) {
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
                                        builder.tag_unread_count.putAll(this.tag_unread_count.decode(protoReader));
                                    }
                                } else {
                                    builder.total_unread_count(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkMsgUnreadCountReportRequestBody markMsgUnreadCountReportRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, markMsgUnreadCountReportRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, markMsgUnreadCountReportRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, markMsgUnreadCountReportRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, markMsgUnreadCountReportRequestBody.total_unread_count);
            this.tag_unread_count.encodeWithTag(protoWriter, 5, markMsgUnreadCountReportRequestBody.tag_unread_count);
            protoWriter.writeBytes(markMsgUnreadCountReportRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkMsgUnreadCountReportRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Map<Long, Long> tag_unread_count = Internal.newMutableMap();
        public Long total_unread_count;

        @Override // com.squareup.wire.Message.Builder
        public MarkMsgUnreadCountReportRequestBody build() {
            return new MarkMsgUnreadCountReportRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.total_unread_count, this.tag_unread_count, buildUnknownFields());
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder total_unread_count(Long l) {
            this.total_unread_count = l;
            return this;
        }

        public Builder tag_unread_count(Map<Long, Long> map) {
            Internal.checkElementsNotNull(map);
            this.tag_unread_count = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.total_unread_count = this.total_unread_count;
        builder.tag_unread_count = Internal.copyOf("tag_unread_count", this.tag_unread_count);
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
            String str = this.conversation_id;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.total_unread_count;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.tag_unread_count.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.total_unread_count != null) {
            sb.append(", total_unread_count=");
            sb.append(this.total_unread_count);
        }
        if (!this.tag_unread_count.isEmpty()) {
            sb.append(", tag_unread_count=");
            sb.append(this.tag_unread_count);
        }
        sb.replace(0, 2, "MarkMsgUnreadCountReportRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMsgUnreadCountReportRequestBody)) {
            return false;
        }
        MarkMsgUnreadCountReportRequestBody markMsgUnreadCountReportRequestBody = (MarkMsgUnreadCountReportRequestBody) obj;
        if (unknownFields().equals(markMsgUnreadCountReportRequestBody.unknownFields()) && Internal.equals(this.conversation_id, markMsgUnreadCountReportRequestBody.conversation_id) && Internal.equals(this.conversation_type, markMsgUnreadCountReportRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, markMsgUnreadCountReportRequestBody.conversation_short_id) && Internal.equals(this.total_unread_count, markMsgUnreadCountReportRequestBody.total_unread_count) && this.tag_unread_count.equals(markMsgUnreadCountReportRequestBody.tag_unread_count)) {
            return true;
        }
        return false;
    }

    public MarkMsgUnreadCountReportRequestBody(String str, Integer num, Long l, Long l2, Map<Long, Long> map) {
        this(str, num, l, l2, map, ByteString.EMPTY);
    }

    public MarkMsgUnreadCountReportRequestBody(String str, Integer num, Long l, Long l2, Map<Long, Long> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.total_unread_count = l2;
        this.tag_unread_count = Internal.immutableCopyOf("tag_unread_count", map);
    }
}
