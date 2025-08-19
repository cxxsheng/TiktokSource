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
public final class ParticipantMinIndex extends Message<ParticipantMinIndex, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sec_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<ParticipantMinIndex> ADAPTER = new ProtoAdapter_ParticipantMinIndex();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_INDEX = 0L;
    public static final Long DEFAULT_INDEX_V2 = 0L;

    public static final class ProtoAdapter_ParticipantMinIndex extends ProtoAdapter<ParticipantMinIndex> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ParticipantMinIndex() {
            super(FieldEncoding.LENGTH_DELIMITED, ParticipantMinIndex.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ParticipantMinIndex redact(ParticipantMinIndex participantMinIndex) {
            Builder builderNewBuilder = participantMinIndex.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ParticipantMinIndex participantMinIndex) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, participantMinIndex.user_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, participantMinIndex.sec_uid) + protoAdapter.encodedSizeWithTag(3, participantMinIndex.index) + protoAdapter.encodedSizeWithTag(4, participantMinIndex.index_v2) + this.ext.encodedSizeWithTag(5, participantMinIndex.ext) + participantMinIndex.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ParticipantMinIndex decode(ProtoReader protoReader) {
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
                                        builder.ext.putAll(this.ext.decode(protoReader));
                                    }
                                } else {
                                    builder.index_v2(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.index(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ParticipantMinIndex participantMinIndex) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, participantMinIndex.user_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, participantMinIndex.sec_uid);
            protoAdapter.encodeWithTag(protoWriter, 3, participantMinIndex.index);
            protoAdapter.encodeWithTag(protoWriter, 4, participantMinIndex.index_v2);
            this.ext.encodeWithTag(protoWriter, 5, participantMinIndex.ext);
            protoWriter.writeBytes(participantMinIndex.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ParticipantMinIndex, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Long index;
        public Long index_v2;
        public String sec_uid;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public ParticipantMinIndex build() {
            return new ParticipantMinIndex(this.user_id, this.sec_uid, this.index, this.index_v2, this.ext, buildUnknownFields());
        }

        public Builder index(Long l) {
            this.index = l;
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
        builder.ext = Internal.copyOf("ext", this.ext);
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
            Long l = this.user_id;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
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
                iHashCode5 = l3.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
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
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "ParticipantMinIndex{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ParticipantMinIndex)) {
            return false;
        }
        ParticipantMinIndex participantMinIndex = (ParticipantMinIndex) obj;
        if (unknownFields().equals(participantMinIndex.unknownFields()) && Internal.equals(this.user_id, participantMinIndex.user_id) && Internal.equals(this.sec_uid, participantMinIndex.sec_uid) && Internal.equals(this.index, participantMinIndex.index) && Internal.equals(this.index_v2, participantMinIndex.index_v2) && this.ext.equals(participantMinIndex.ext)) {
            return true;
        }
        return false;
    }

    public ParticipantMinIndex(Long l, String str, Long l2, Long l3, Map<String, String> map) {
        this(l, str, l2, l3, map, ByteString.EMPTY);
    }

    public ParticipantMinIndex(Long l, String str, Long l2, Long l3, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.sec_uid = str;
        this.index = l2;
        this.index_v2 = l3;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
