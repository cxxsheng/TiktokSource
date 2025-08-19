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
public final class CSBConversationInfo extends Message<CSBConversationInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer conversation_count_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer conversation_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer important_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long min_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer read_badge_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer read_important_badge_count;
    public static final ProtoAdapter<CSBConversationInfo> ADAPTER = new ProtoAdapter_CSBConversationInfo();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_READ_BADGE_COUNT = 0;
    public static final Integer DEFAULT_READ_IMPORTANT_BADGE_COUNT = 0;
    public static final Long DEFAULT_MIN_INDEX = 0L;
    public static final Integer DEFAULT_CONVERSATION_COUNT_STATUS = 0;
    public static final Integer DEFAULT_CONVERSATION_STATUS = 0;
    public static final Integer DEFAULT_BADGE_COUNT = 0;
    public static final Integer DEFAULT_IMPORTANT_BADGE_COUNT = 0;

    public static final class ProtoAdapter_CSBConversationInfo extends ProtoAdapter<CSBConversationInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_CSBConversationInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBConversationInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationInfo redact(CSBConversationInfo cSBConversationInfo) {
            Builder builderNewBuilder = cSBConversationInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBConversationInfo cSBConversationInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, cSBConversationInfo.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, cSBConversationInfo.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, cSBConversationInfo.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, cSBConversationInfo.read_badge_count) + protoAdapter.encodedSizeWithTag(5, cSBConversationInfo.read_important_badge_count) + protoAdapter2.encodedSizeWithTag(6, cSBConversationInfo.min_index) + protoAdapter.encodedSizeWithTag(7, cSBConversationInfo.conversation_count_status) + protoAdapter.encodedSizeWithTag(8, cSBConversationInfo.conversation_status) + protoAdapter.encodedSizeWithTag(9, cSBConversationInfo.badge_count) + protoAdapter.encodedSizeWithTag(10, cSBConversationInfo.important_badge_count) + this.ext.encodedSizeWithTag(11, cSBConversationInfo.ext) + cSBConversationInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBConversationInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.read_important_badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.min_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.conversation_count_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.conversation_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 9:
                            builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.important_badge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CSBConversationInfo cSBConversationInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, cSBConversationInfo.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, cSBConversationInfo.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, cSBConversationInfo.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, cSBConversationInfo.read_badge_count);
            protoAdapter.encodeWithTag(protoWriter, 5, cSBConversationInfo.read_important_badge_count);
            protoAdapter2.encodeWithTag(protoWriter, 6, cSBConversationInfo.min_index);
            protoAdapter.encodeWithTag(protoWriter, 7, cSBConversationInfo.conversation_count_status);
            protoAdapter.encodeWithTag(protoWriter, 8, cSBConversationInfo.conversation_status);
            protoAdapter.encodeWithTag(protoWriter, 9, cSBConversationInfo.badge_count);
            protoAdapter.encodeWithTag(protoWriter, 10, cSBConversationInfo.important_badge_count);
            this.ext.encodeWithTag(protoWriter, 11, cSBConversationInfo.ext);
            protoWriter.writeBytes(cSBConversationInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CSBConversationInfo, Builder> {
        public Integer badge_count;
        public Integer conversation_count_status;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_status;
        public Integer conversation_type;
        public Map<String, String> ext = Internal.newMutableMap();
        public Integer important_badge_count;
        public Long min_index;
        public Integer read_badge_count;
        public Integer read_important_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public CSBConversationInfo build() {
            return new CSBConversationInfo(this.conversation_id, this.conversation_type, this.conversation_short_id, this.read_badge_count, this.read_important_badge_count, this.min_index, this.conversation_count_status, this.conversation_status, this.badge_count, this.important_badge_count, this.ext, buildUnknownFields());
        }

        public Builder badge_count(Integer num) {
            this.badge_count = num;
            return this;
        }

        public Builder conversation_count_status(Integer num) {
            this.conversation_count_status = num;
            return this;
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_status(Integer num) {
            this.conversation_status = num;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder important_badge_count(Integer num) {
            this.important_badge_count = num;
            return this;
        }

        public Builder min_index(Long l) {
            this.min_index = l;
            return this;
        }

        public Builder read_badge_count(Integer num) {
            this.read_badge_count = num;
            return this;
        }

        public Builder read_important_badge_count(Integer num) {
            this.read_important_badge_count = num;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.read_badge_count = this.read_badge_count;
        builder.read_important_badge_count = this.read_important_badge_count;
        builder.min_index = this.min_index;
        builder.conversation_count_status = this.conversation_count_status;
        builder.conversation_status = this.conversation_status;
        builder.badge_count = this.badge_count;
        builder.important_badge_count = this.important_badge_count;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode10 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode11 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode10 + iHashCode) * 37;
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
            Integer num2 = this.read_badge_count;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num3 = this.read_important_badge_count;
            if (num3 != null) {
                iHashCode5 = num3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l2 = this.min_index;
            if (l2 != null) {
                iHashCode6 = l2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Integer num4 = this.conversation_count_status;
            if (num4 != null) {
                iHashCode7 = num4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Integer num5 = this.conversation_status;
            if (num5 != null) {
                iHashCode8 = num5.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Integer num6 = this.badge_count;
            if (num6 != null) {
                iHashCode9 = num6.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Integer num7 = this.important_badge_count;
            if (num7 != null) {
                iHashCode11 = num7.hashCode();
            }
            int iHashCode12 = ((i10 + iHashCode11) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode12;
            return iHashCode12;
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
        if (this.read_badge_count != null) {
            sb.append(", read_badge_count=");
            sb.append(this.read_badge_count);
        }
        if (this.read_important_badge_count != null) {
            sb.append(", read_important_badge_count=");
            sb.append(this.read_important_badge_count);
        }
        if (this.min_index != null) {
            sb.append(", min_index=");
            sb.append(this.min_index);
        }
        if (this.conversation_count_status != null) {
            sb.append(", conversation_count_status=");
            sb.append(this.conversation_count_status);
        }
        if (this.conversation_status != null) {
            sb.append(", conversation_status=");
            sb.append(this.conversation_status);
        }
        if (this.badge_count != null) {
            sb.append(", badge_count=");
            sb.append(this.badge_count);
        }
        if (this.important_badge_count != null) {
            sb.append(", important_badge_count=");
            sb.append(this.important_badge_count);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "CSBConversationInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBConversationInfo)) {
            return false;
        }
        CSBConversationInfo cSBConversationInfo = (CSBConversationInfo) obj;
        if (unknownFields().equals(cSBConversationInfo.unknownFields()) && Internal.equals(this.conversation_id, cSBConversationInfo.conversation_id) && Internal.equals(this.conversation_type, cSBConversationInfo.conversation_type) && Internal.equals(this.conversation_short_id, cSBConversationInfo.conversation_short_id) && Internal.equals(this.read_badge_count, cSBConversationInfo.read_badge_count) && Internal.equals(this.read_important_badge_count, cSBConversationInfo.read_important_badge_count) && Internal.equals(this.min_index, cSBConversationInfo.min_index) && Internal.equals(this.conversation_count_status, cSBConversationInfo.conversation_count_status) && Internal.equals(this.conversation_status, cSBConversationInfo.conversation_status) && Internal.equals(this.badge_count, cSBConversationInfo.badge_count) && Internal.equals(this.important_badge_count, cSBConversationInfo.important_badge_count) && this.ext.equals(cSBConversationInfo.ext)) {
            return true;
        }
        return false;
    }

    public CSBConversationInfo(String str, Integer num, Long l, Integer num2, Integer num3, Long l2, Integer num4, Integer num5, Integer num6, Integer num7, Map<String, String> map) {
        this(str, num, l, num2, num3, l2, num4, num5, num6, num7, map, ByteString.EMPTY);
    }

    public CSBConversationInfo(String str, Integer num, Long l, Integer num2, Integer num3, Long l2, Integer num4, Integer num5, Integer num6, Integer num7, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.read_badge_count = num2;
        this.read_important_badge_count = num3;
        this.min_index = l2;
        this.conversation_count_status = num4;
        this.conversation_status = num5;
        this.badge_count = num6;
        this.important_badge_count = num7;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
