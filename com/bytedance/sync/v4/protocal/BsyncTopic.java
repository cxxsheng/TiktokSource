package com.bytedance.sync.v4.protocal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class BsyncTopic extends Message<BsyncTopic, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.Bucket#ADAPTER", tag = 2)
    public final Bucket bucket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long expire_time;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.Flag#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final Flag flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long new_cursor;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.BsyncPacket#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<BsyncPacket> packets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long ref_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 255)
    public final String req_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long sync_id;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.TopicStatus#ADAPTER", tag = 8)
    public final TopicStatus topic_status;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.TopicType#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public final TopicType topic_type;
    public static final ProtoAdapter<BsyncTopic> ADAPTER = new ProtoAdapter_BsyncTopic();
    public static final Flag DEFAULT_FLAG = Flag.None;
    public static final Bucket DEFAULT_BUCKET = Bucket.Device;
    public static final TopicType DEFAULT_TOPIC_TYPE = TopicType.SpecTopic;
    public static final Long DEFAULT_SYNC_ID = 0L;
    public static final Long DEFAULT_REF_CURSOR = 0L;
    public static final Long DEFAULT_NEW_CURSOR = 0L;
    public static final TopicStatus DEFAULT_TOPIC_STATUS = TopicStatus.NotExist;
    public static final Long DEFAULT_EXPIRE_TIME = 0L;

    public static final class ProtoAdapter_BsyncTopic extends ProtoAdapter<BsyncTopic> {
        public ProtoAdapter_BsyncTopic() {
            super(FieldEncoding.LENGTH_DELIMITED, BsyncTopic.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BsyncTopic redact(BsyncTopic bsyncTopic) {
            Builder builderNewBuilder = bsyncTopic.newBuilder();
            Internal.redactElements(builderNewBuilder.packets, BsyncPacket.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BsyncTopic bsyncTopic) {
            int iEncodedSizeWithTag = Flag.ADAPTER.encodedSizeWithTag(1, bsyncTopic.flag) + Bucket.ADAPTER.encodedSizeWithTag(2, bsyncTopic.bucket) + TopicType.ADAPTER.encodedSizeWithTag(3, bsyncTopic.topic_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, bsyncTopic.sync_id) + protoAdapter.encodedSizeWithTag(5, bsyncTopic.ref_cursor) + protoAdapter.encodedSizeWithTag(6, bsyncTopic.new_cursor) + BsyncPacket.ADAPTER.asRepeated().encodedSizeWithTag(7, bsyncTopic.packets) + TopicStatus.ADAPTER.encodedSizeWithTag(8, bsyncTopic.topic_status) + protoAdapter.encodedSizeWithTag(9, bsyncTopic.expire_time) + ProtoAdapter.STRING.encodedSizeWithTag(255, bsyncTopic.req_id) + bsyncTopic.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BsyncTopic decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 255) {
                        switch (iNextTag) {
                            case 1:
                                try {
                                    builder.flag(Flag.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.sy.v4.protocal.BsyncTopic$ProtoAdapter_BsyncTopic", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    break;
                                }
                            case 2:
                                try {
                                    builder.bucket(Bucket.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.sy.v4.protocal.BsyncTopic$ProtoAdapter_BsyncTopic", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                    break;
                                }
                            case 3:
                                try {
                                    builder.topic_type(TopicType.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.sy.v4.protocal.BsyncTopic$ProtoAdapter_BsyncTopic", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                                    break;
                                }
                            case 4:
                                builder.sync_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 5:
                                builder.ref_cursor(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 6:
                                builder.new_cursor(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 7:
                                builder.packets.add(BsyncPacket.ADAPTER.decode(protoReader));
                                break;
                            case 8:
                                try {
                                    builder.topic_status(TopicStatus.ADAPTER.decode(protoReader));
                                    break;
                                } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                                    CatcherTrace.reportThrowable(e4, "c.b.sy.v4.protocal.BsyncTopic$ProtoAdapter_BsyncTopic", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                                    break;
                                }
                            case 9:
                                builder.expire_time(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.req_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BsyncTopic bsyncTopic) {
            Flag.ADAPTER.encodeWithTag(protoWriter, 1, bsyncTopic.flag);
            Bucket.ADAPTER.encodeWithTag(protoWriter, 2, bsyncTopic.bucket);
            TopicType.ADAPTER.encodeWithTag(protoWriter, 3, bsyncTopic.topic_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 4, bsyncTopic.sync_id);
            protoAdapter.encodeWithTag(protoWriter, 5, bsyncTopic.ref_cursor);
            protoAdapter.encodeWithTag(protoWriter, 6, bsyncTopic.new_cursor);
            BsyncPacket.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, bsyncTopic.packets);
            TopicStatus.ADAPTER.encodeWithTag(protoWriter, 8, bsyncTopic.topic_status);
            protoAdapter.encodeWithTag(protoWriter, 9, bsyncTopic.expire_time);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 255, bsyncTopic.req_id);
            protoWriter.writeBytes(bsyncTopic.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BsyncTopic, Builder> {
        public Bucket bucket;
        public Long expire_time;
        public Flag flag;
        public Long new_cursor;
        public List<BsyncPacket> packets = Internal.newMutableList();
        public Long ref_cursor;
        public String req_id;
        public Long sync_id;
        public TopicStatus topic_status;
        public TopicType topic_type;

        @Override // com.squareup.wire.Message.Builder
        public BsyncTopic build() {
            Flag flag = this.flag;
            if (flag != null && this.topic_type != null) {
                return new BsyncTopic(this.flag, this.bucket, this.topic_type, this.sync_id, this.ref_cursor, this.new_cursor, this.packets, this.topic_status, this.expire_time, this.req_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(flag, "flag", this.topic_type, "topic_type");
        }

        public Builder bucket(Bucket bucket) {
            this.bucket = bucket;
            return this;
        }

        public Builder expire_time(Long l) {
            this.expire_time = l;
            return this;
        }

        public Builder flag(Flag flag) {
            this.flag = flag;
            return this;
        }

        public Builder new_cursor(Long l) {
            this.new_cursor = l;
            return this;
        }

        public Builder ref_cursor(Long l) {
            this.ref_cursor = l;
            return this;
        }

        public Builder req_id(String str) {
            this.req_id = str;
            return this;
        }

        public Builder sync_id(Long l) {
            this.sync_id = l;
            return this;
        }

        public Builder topic_status(TopicStatus topicStatus) {
            this.topic_status = topicStatus;
            return this;
        }

        public Builder topic_type(TopicType topicType) {
            this.topic_type = topicType;
            return this;
        }

        public Builder packets(List<BsyncPacket> list) {
            Internal.checkElementsNotNull(list);
            this.packets = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.flag = this.flag;
        builder.bucket = this.bucket;
        builder.topic_type = this.topic_type;
        builder.sync_id = this.sync_id;
        builder.ref_cursor = this.ref_cursor;
        builder.new_cursor = this.new_cursor;
        builder.packets = Internal.copyOf("packets", this.packets);
        builder.topic_status = this.topic_status;
        builder.expire_time = this.expire_time;
        builder.req_id = this.req_id;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = ((unknownFields().hashCode() * 37) + this.flag.hashCode()) * 37;
            Bucket bucket = this.bucket;
            int iHashCode8 = 0;
            if (bucket != null) {
                iHashCode = bucket.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode9 = (((iHashCode7 + iHashCode) * 37) + this.topic_type.hashCode()) * 37;
            Long l = this.sync_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode9 + iHashCode2) * 37;
            Long l2 = this.ref_cursor;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            Long l3 = this.new_cursor;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode10 = (((i3 + iHashCode4) * 37) + this.packets.hashCode()) * 37;
            TopicStatus topicStatus = this.topic_status;
            if (topicStatus != null) {
                iHashCode5 = topicStatus.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i4 = (iHashCode10 + iHashCode5) * 37;
            Long l4 = this.expire_time;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i5 = (i4 + iHashCode6) * 37;
            String str = this.req_id;
            if (str != null) {
                iHashCode8 = str.hashCode();
            }
            int i6 = i5 + iHashCode8;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", flag=");
        sb.append(this.flag);
        if (this.bucket != null) {
            sb.append(", bucket=");
            sb.append(this.bucket);
        }
        sb.append(", topic_type=");
        sb.append(this.topic_type);
        if (this.sync_id != null) {
            sb.append(", sync_id=");
            sb.append(this.sync_id);
        }
        if (this.ref_cursor != null) {
            sb.append(", ref_cursor=");
            sb.append(this.ref_cursor);
        }
        if (this.new_cursor != null) {
            sb.append(", new_cursor=");
            sb.append(this.new_cursor);
        }
        if (!this.packets.isEmpty()) {
            sb.append(", packets=");
            sb.append(this.packets);
        }
        if (this.topic_status != null) {
            sb.append(", topic_status=");
            sb.append(this.topic_status);
        }
        if (this.expire_time != null) {
            sb.append(", expire_time=");
            sb.append(this.expire_time);
        }
        if (this.req_id != null) {
            sb.append(", req_id=");
            sb.append(this.req_id);
        }
        sb.replace(0, 2, "BsyncTopic{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BsyncTopic)) {
            return false;
        }
        BsyncTopic bsyncTopic = (BsyncTopic) obj;
        if (unknownFields().equals(bsyncTopic.unknownFields()) && this.flag.equals(bsyncTopic.flag) && Internal.equals(this.bucket, bsyncTopic.bucket) && this.topic_type.equals(bsyncTopic.topic_type) && Internal.equals(this.sync_id, bsyncTopic.sync_id) && Internal.equals(this.ref_cursor, bsyncTopic.ref_cursor) && Internal.equals(this.new_cursor, bsyncTopic.new_cursor) && this.packets.equals(bsyncTopic.packets) && Internal.equals(this.topic_status, bsyncTopic.topic_status) && Internal.equals(this.expire_time, bsyncTopic.expire_time) && Internal.equals(this.req_id, bsyncTopic.req_id)) {
            return true;
        }
        return false;
    }

    public BsyncTopic(Flag flag, Bucket bucket, TopicType topicType, Long l, Long l2, Long l3, List<BsyncPacket> list, TopicStatus topicStatus, Long l4, String str) {
        this(flag, bucket, topicType, l, l2, l3, list, topicStatus, l4, str, ByteString.EMPTY);
    }

    public BsyncTopic(Flag flag, Bucket bucket, TopicType topicType, Long l, Long l2, Long l3, List<BsyncPacket> list, TopicStatus topicStatus, Long l4, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.flag = flag;
        this.bucket = bucket;
        this.topic_type = topicType;
        this.sync_id = l;
        this.ref_cursor = l2;
        this.new_cursor = l3;
        this.packets = Internal.immutableCopyOf("packets", list);
        this.topic_status = topicStatus;
        this.expire_time = l4;
        this.req_id = str;
    }
}
