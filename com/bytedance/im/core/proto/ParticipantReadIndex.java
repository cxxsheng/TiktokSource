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
public final class ParticipantReadIndex extends Message<ParticipantReadIndex, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long group_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long index_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sec_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<ParticipantReadIndex> ADAPTER = new ProtoAdapter_ParticipantReadIndex();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_INDEX = 0L;
    public static final Long DEFAULT_INDEX_V2 = 0L;
    public static final Long DEFAULT_INDEX_MIN = 0L;
    public static final Long DEFAULT_GROUP_INDEX = 0L;

    public static final class ProtoAdapter_ParticipantReadIndex extends ProtoAdapter<ParticipantReadIndex> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ParticipantReadIndex() {
            super(FieldEncoding.LENGTH_DELIMITED, ParticipantReadIndex.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ParticipantReadIndex redact(ParticipantReadIndex participantReadIndex) {
            Builder builderNewBuilder = participantReadIndex.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ParticipantReadIndex participantReadIndex) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, participantReadIndex.user_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, participantReadIndex.sec_uid) + protoAdapter.encodedSizeWithTag(3, participantReadIndex.index) + protoAdapter.encodedSizeWithTag(4, participantReadIndex.index_v2) + protoAdapter.encodedSizeWithTag(5, participantReadIndex.index_min) + protoAdapter.encodedSizeWithTag(6, participantReadIndex.group_index) + this.ext.encodedSizeWithTag(7, participantReadIndex.ext) + participantReadIndex.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ParticipantReadIndex decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.index_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.index_min(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.group_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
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
        public void encode(ProtoWriter protoWriter, ParticipantReadIndex participantReadIndex) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, participantReadIndex.user_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, participantReadIndex.sec_uid);
            protoAdapter.encodeWithTag(protoWriter, 3, participantReadIndex.index);
            protoAdapter.encodeWithTag(protoWriter, 4, participantReadIndex.index_v2);
            protoAdapter.encodeWithTag(protoWriter, 5, participantReadIndex.index_min);
            protoAdapter.encodeWithTag(protoWriter, 6, participantReadIndex.group_index);
            this.ext.encodeWithTag(protoWriter, 7, participantReadIndex.ext);
            protoWriter.writeBytes(participantReadIndex.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ParticipantReadIndex, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Long group_index;
        public Long index;
        public Long index_min;
        public Long index_v2;
        public String sec_uid;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public ParticipantReadIndex build() {
            return new ParticipantReadIndex(this.user_id, this.sec_uid, this.index, this.index_v2, this.index_min, this.group_index, this.ext, buildUnknownFields());
        }

        public Builder group_index(Long l) {
            this.group_index = l;
            return this;
        }

        public Builder index(Long l) {
            this.index = l;
            return this;
        }

        public Builder index_min(Long l) {
            this.index_min = l;
            return this;
        }

        public Builder index_v2(Long l) {
            this.index_v2 = l;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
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
        builder.user_id = this.user_id;
        builder.sec_uid = this.sec_uid;
        builder.index = this.index;
        builder.index_v2 = this.index_v2;
        builder.index_min = this.index_min;
        builder.group_index = this.group_index;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            String str = this.sec_uid;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.index;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l3 = this.index_v2;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l4 = this.index_min;
            if (l4 != null) {
                iHashCode5 = l4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l5 = this.group_index;
            if (l5 != null) {
                iHashCode7 = l5.hashCode();
            }
            int iHashCode8 = ((i6 + iHashCode7) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode8;
            return iHashCode8;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.sec_uid != null) {
            sb.append(", sec_uid=");
            sb.append(this.sec_uid);
        }
        if (this.index != null) {
            sb.append(", index=");
            sb.append(this.index);
        }
        if (this.index_v2 != null) {
            sb.append(", index_v2=");
            sb.append(this.index_v2);
        }
        if (this.index_min != null) {
            sb.append(", index_min=");
            sb.append(this.index_min);
        }
        if (this.group_index != null) {
            sb.append(", group_index=");
            sb.append(this.group_index);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "ParticipantReadIndex{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ParticipantReadIndex)) {
            return false;
        }
        ParticipantReadIndex participantReadIndex = (ParticipantReadIndex) obj;
        if (unknownFields().equals(participantReadIndex.unknownFields()) && Internal.equals(this.user_id, participantReadIndex.user_id) && Internal.equals(this.sec_uid, participantReadIndex.sec_uid) && Internal.equals(this.index, participantReadIndex.index) && Internal.equals(this.index_v2, participantReadIndex.index_v2) && Internal.equals(this.index_min, participantReadIndex.index_min) && Internal.equals(this.group_index, participantReadIndex.group_index) && this.ext.equals(participantReadIndex.ext)) {
            return true;
        }
        return false;
    }

    public ParticipantReadIndex(Long l, String str, Long l2, Long l3, Long l4, Long l5, Map<String, String> map) {
        this(l, str, l2, l3, l4, l5, map, ByteString.EMPTY);
    }

    public ParticipantReadIndex(Long l, String str, Long l2, Long l3, Long l4, Long l5, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.sec_uid = str;
        this.index = l2;
        this.index_v2 = l3;
        this.index_min = l4;
        this.group_index = l5;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
