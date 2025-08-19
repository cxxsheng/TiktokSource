package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MarkMsgGetUnreadCountResponseBody extends Message<MarkMsgGetUnreadCountResponseBody, Builder> {
    public static final ProtoAdapter<MarkMsgGetUnreadCountResponseBody> ADAPTER = new ProtoAdapter_MarkMsgGetUnreadCountResponseBody();
    public static final Long DEFAULT_TOTAL_COUNT = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> failed_tag_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, Long> tag_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long total_count;

    public static final class Builder extends Message.Builder<MarkMsgGetUnreadCountResponseBody, Builder> {
        public Long total_count;
        public Map<Long, Long> tag_unread_count = Internal.newMutableMap();
        public List<Long> failed_tag_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MarkMsgGetUnreadCountResponseBody build() {
            return new MarkMsgGetUnreadCountResponseBody(this.total_count, this.tag_unread_count, this.failed_tag_list, buildUnknownFields());
        }

        public Builder total_count(Long l) {
            this.total_count = l;
            return this;
        }

        public Builder failed_tag_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_tag_list = list;
            return this;
        }

        public Builder tag_unread_count(Map<Long, Long> map) {
            Internal.checkElementsNotNull(map);
            this.tag_unread_count = map;
            return this;
        }
    }

    public static final class ProtoAdapter_MarkMsgGetUnreadCountResponseBody extends ProtoAdapter<MarkMsgGetUnreadCountResponseBody> {
        public final ProtoAdapter<Map<Long, Long>> tag_unread_count;

        public ProtoAdapter_MarkMsgGetUnreadCountResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMsgGetUnreadCountResponseBody.class);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            this.tag_unread_count = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgGetUnreadCountResponseBody redact(MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody) {
            Builder builderNewBuilder = markMsgGetUnreadCountResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, markMsgGetUnreadCountResponseBody.total_count) + this.tag_unread_count.encodedSizeWithTag(2, markMsgGetUnreadCountResponseBody.tag_unread_count) + protoAdapter.asRepeated().encodedSizeWithTag(3, markMsgGetUnreadCountResponseBody.failed_tag_list) + markMsgGetUnreadCountResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgGetUnreadCountResponseBody decode(ProtoReader protoReader) {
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
                                builder.failed_tag_list.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.tag_unread_count.putAll(this.tag_unread_count.decode(protoReader));
                        }
                    } else {
                        builder.total_count(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, markMsgGetUnreadCountResponseBody.total_count);
            this.tag_unread_count.encodeWithTag(protoWriter, 2, markMsgGetUnreadCountResponseBody.tag_unread_count);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, markMsgGetUnreadCountResponseBody.failed_tag_list);
            protoWriter.writeBytes(markMsgGetUnreadCountResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.total_count;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((((iHashCode2 + iHashCode) * 37) + this.tag_unread_count.hashCode()) * 37) + this.failed_tag_list.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.total_count = this.total_count;
        builder.tag_unread_count = Internal.copyOf("tag_unread_count", this.tag_unread_count);
        builder.failed_tag_list = Internal.copyOf("failed_tag_list", this.failed_tag_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.total_count != null) {
            sb.append(", total_count=");
            sb.append(this.total_count);
        }
        if (!this.tag_unread_count.isEmpty()) {
            sb.append(", tag_unread_count=");
            sb.append(this.tag_unread_count);
        }
        if (!this.failed_tag_list.isEmpty()) {
            sb.append(", failed_tag_list=");
            sb.append(this.failed_tag_list);
        }
        sb.replace(0, 2, "MarkMsgGetUnreadCountResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMsgGetUnreadCountResponseBody)) {
            return false;
        }
        MarkMsgGetUnreadCountResponseBody markMsgGetUnreadCountResponseBody = (MarkMsgGetUnreadCountResponseBody) obj;
        if (unknownFields().equals(markMsgGetUnreadCountResponseBody.unknownFields()) && Internal.equals(this.total_count, markMsgGetUnreadCountResponseBody.total_count) && this.tag_unread_count.equals(markMsgGetUnreadCountResponseBody.tag_unread_count) && this.failed_tag_list.equals(markMsgGetUnreadCountResponseBody.failed_tag_list)) {
            return true;
        }
        return false;
    }

    public MarkMsgGetUnreadCountResponseBody(Long l, Map<Long, Long> map, List<Long> list) {
        this(l, map, list, ByteString.EMPTY);
    }

    public MarkMsgGetUnreadCountResponseBody(Long l, Map<Long, Long> map, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.total_count = l;
        this.tag_unread_count = Internal.immutableCopyOf("tag_unread_count", map);
        this.failed_tag_list = Internal.immutableCopyOf("failed_tag_list", list);
    }
}
