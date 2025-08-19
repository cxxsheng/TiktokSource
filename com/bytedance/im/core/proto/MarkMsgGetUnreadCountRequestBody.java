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
public final class MarkMsgGetUnreadCountRequestBody extends Message<MarkMsgGetUnreadCountRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean get_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public final List<Long> tags;
    public static final ProtoAdapter<MarkMsgGetUnreadCountRequestBody> ADAPTER = new ProtoAdapter_MarkMsgGetUnreadCountRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Boolean DEFAULT_GET_TOTAL = Boolean.FALSE;

    public static final class ProtoAdapter_MarkMsgGetUnreadCountRequestBody extends ProtoAdapter<MarkMsgGetUnreadCountRequestBody> {
        public ProtoAdapter_MarkMsgGetUnreadCountRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMsgGetUnreadCountRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgGetUnreadCountRequestBody redact(MarkMsgGetUnreadCountRequestBody markMsgGetUnreadCountRequestBody) {
            Builder builderNewBuilder = markMsgGetUnreadCountRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMsgGetUnreadCountRequestBody markMsgGetUnreadCountRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, markMsgGetUnreadCountRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, markMsgGetUnreadCountRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, markMsgGetUnreadCountRequestBody.conversation_short_id) + ProtoAdapter.BOOL.encodedSizeWithTag(4, markMsgGetUnreadCountRequestBody.get_total) + protoAdapter.asRepeated().encodedSizeWithTag(5, markMsgGetUnreadCountRequestBody.tags) + markMsgGetUnreadCountRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgGetUnreadCountRequestBody decode(ProtoReader protoReader) {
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
                                        builder.tags.add(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.get_total(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MarkMsgGetUnreadCountRequestBody markMsgGetUnreadCountRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, markMsgGetUnreadCountRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, markMsgGetUnreadCountRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, markMsgGetUnreadCountRequestBody.conversation_short_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, markMsgGetUnreadCountRequestBody.get_total);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, markMsgGetUnreadCountRequestBody.tags);
            protoWriter.writeBytes(markMsgGetUnreadCountRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkMsgGetUnreadCountRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Boolean get_total;
        public List<Long> tags = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MarkMsgGetUnreadCountRequestBody build() {
            return new MarkMsgGetUnreadCountRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.get_total, this.tags, buildUnknownFields());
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

        public Builder get_total(Boolean bool) {
            this.get_total = bool;
            return this;
        }

        public Builder tags(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.tags = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.get_total = this.get_total;
        builder.tags = Internal.copyOf("tags", this.tags);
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
            Boolean bool = this.get_total;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.tags.hashCode();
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
        if (this.get_total != null) {
            sb.append(", get_total=");
            sb.append(this.get_total);
        }
        if (!this.tags.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        sb.replace(0, 2, "MarkMsgGetUnreadCountRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMsgGetUnreadCountRequestBody)) {
            return false;
        }
        MarkMsgGetUnreadCountRequestBody markMsgGetUnreadCountRequestBody = (MarkMsgGetUnreadCountRequestBody) obj;
        if (unknownFields().equals(markMsgGetUnreadCountRequestBody.unknownFields()) && Internal.equals(this.conversation_id, markMsgGetUnreadCountRequestBody.conversation_id) && Internal.equals(this.conversation_type, markMsgGetUnreadCountRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, markMsgGetUnreadCountRequestBody.conversation_short_id) && Internal.equals(this.get_total, markMsgGetUnreadCountRequestBody.get_total) && this.tags.equals(markMsgGetUnreadCountRequestBody.tags)) {
            return true;
        }
        return false;
    }

    public MarkMsgGetUnreadCountRequestBody(String str, Integer num, Long l, Boolean bool, List<Long> list) {
        this(str, num, l, bool, list, ByteString.EMPTY);
    }

    public MarkMsgGetUnreadCountRequestBody(String str, Integer num, Long l, Boolean bool, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.get_total = bool;
        this.tags = Internal.immutableCopyOf("tags", list);
    }
}
