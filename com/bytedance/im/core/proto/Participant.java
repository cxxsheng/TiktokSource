package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class Participant extends Message<Participant, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String alias;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 40)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String biz_role;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockSource#ADAPTER", tag = 20)
    public final BlockSource block_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 31)
    public final Long block_time;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockStatus#ADAPTER", tag = 6)
    public final BlockStatus blocked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String group_symbol;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long left_block_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_GENERIC_10)
    public final List<String> marks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer online_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 32)
    public final Long operate_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String sec_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sort_order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long version;
    public static final ProtoAdapter<Participant> ADAPTER = new ProtoAdapter_Participant();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_SORT_ORDER = 0L;
    public static final Integer DEFAULT_ROLE = 0;
    public static final BlockStatus DEFAULT_BLOCKED = BlockStatus.UNBLOCK;
    public static final Long DEFAULT_LEFT_BLOCK_TIME = 0L;
    public static final Long DEFAULT_VERSION = 0L;
    public static final BlockSource DEFAULT_BLOCK_SOURCE = BlockSource.BlockType_None;
    public static final Integer DEFAULT_ONLINE_STATUS = 0;
    public static final Long DEFAULT_BLOCK_TIME = 0L;
    public static final Long DEFAULT_OPERATE_TIME = 0L;

    public static final class ProtoAdapter_Participant extends ProtoAdapter<Participant> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_Participant() {
            super(FieldEncoding.LENGTH_DELIMITED, Participant.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Participant redact(Participant participant) {
            Builder builderNewBuilder = participant.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Participant participant) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, participant.user_id) + protoAdapter.encodedSizeWithTag(2, participant.sort_order);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, participant.role);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, participant.alias) + protoAdapter3.encodedSizeWithTag(5, participant.sec_uid) + BlockStatus.ADAPTER.encodedSizeWithTag(6, participant.blocked) + protoAdapter.encodedSizeWithTag(7, participant.left_block_time) + this.ext.encodedSizeWithTag(8, participant.ext) + protoAdapter.encodedSizeWithTag(9, participant.version) + protoAdapter3.encodedSizeWithTag(10, participant.biz_role) + protoAdapter3.encodedSizeWithTag(11, participant.group_symbol) + BlockSource.ADAPTER.encodedSizeWithTag(20, participant.block_source) + protoAdapter2.encodedSizeWithTag(30, participant.online_status) + protoAdapter.encodedSizeWithTag(31, participant.block_time) + protoAdapter.encodedSizeWithTag(32, participant.operate_time) + protoAdapter3.encodedSizeWithTag(40, participant.avatar_url) + protoAdapter3.asRepeated().encodedSizeWithTag(41, participant.marks) + participant.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Participant decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 20) {
                        if (iNextTag != 40) {
                            if (iNextTag != 41) {
                                switch (iNextTag) {
                                    case 1:
                                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                                        break;
                                    case 2:
                                        builder.sort_order(ProtoAdapter.INT64.decode(protoReader));
                                        break;
                                    case 3:
                                        builder.role(ProtoAdapter.INT32.decode(protoReader));
                                        break;
                                    case 4:
                                        builder.alias(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 5:
                                        builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 6:
                                        try {
                                            builder.blocked(BlockStatus.ADAPTER.decode(protoReader));
                                            break;
                                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.par24", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                            break;
                                        }
                                    case 7:
                                        builder.left_block_time(ProtoAdapter.INT64.decode(protoReader));
                                        break;
                                    case 8:
                                        builder.ext.putAll(this.ext.decode(protoReader));
                                        break;
                                    case 9:
                                        builder.version(ProtoAdapter.INT64.decode(protoReader));
                                        break;
                                    case 10:
                                        builder.biz_role(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 11:
                                        builder.group_symbol(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    default:
                                        switch (iNextTag) {
                                            case 30:
                                                builder.online_status(ProtoAdapter.INT32.decode(protoReader));
                                                break;
                                            case 31:
                                                builder.block_time(ProtoAdapter.INT64.decode(protoReader));
                                                break;
                                            case 32:
                                                builder.operate_time(ProtoAdapter.INT64.decode(protoReader));
                                                break;
                                            default:
                                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                                break;
                                        }
                                }
                            } else {
                                builder.marks.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.avatar_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.block_source(BlockSource.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.par24", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Participant participant) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, participant.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, participant.sort_order);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, participant.role);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            protoAdapter3.encodeWithTag(protoWriter, 4, participant.alias);
            protoAdapter3.encodeWithTag(protoWriter, 5, participant.sec_uid);
            BlockStatus.ADAPTER.encodeWithTag(protoWriter, 6, participant.blocked);
            protoAdapter.encodeWithTag(protoWriter, 7, participant.left_block_time);
            this.ext.encodeWithTag(protoWriter, 8, participant.ext);
            protoAdapter.encodeWithTag(protoWriter, 9, participant.version);
            protoAdapter3.encodeWithTag(protoWriter, 10, participant.biz_role);
            protoAdapter3.encodeWithTag(protoWriter, 11, participant.group_symbol);
            BlockSource.ADAPTER.encodeWithTag(protoWriter, 20, participant.block_source);
            protoAdapter2.encodeWithTag(protoWriter, 30, participant.online_status);
            protoAdapter.encodeWithTag(protoWriter, 31, participant.block_time);
            protoAdapter.encodeWithTag(protoWriter, 32, participant.operate_time);
            protoAdapter3.encodeWithTag(protoWriter, 40, participant.avatar_url);
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 41, participant.marks);
            protoWriter.writeBytes(participant.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Participant, Builder> {
        public String alias;
        public String avatar_url;
        public String biz_role;
        public BlockSource block_source;
        public Long block_time;
        public BlockStatus blocked;
        public String group_symbol;
        public Long left_block_time;
        public Integer online_status;
        public Long operate_time;
        public Integer role;
        public String sec_uid;
        public Long sort_order;
        public Long user_id;
        public Long version;
        public Map<String, String> ext = Internal.newMutableMap();
        public List<String> marks = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public Participant build() {
            return new Participant(this.user_id, this.sort_order, this.role, this.alias, this.sec_uid, this.blocked, this.left_block_time, this.ext, this.version, this.biz_role, this.group_symbol, this.block_source, this.online_status, this.block_time, this.operate_time, this.avatar_url, this.marks, buildUnknownFields());
        }

        public Builder alias(String str) {
            this.alias = str;
            return this;
        }

        public Builder avatar_url(String str) {
            this.avatar_url = str;
            return this;
        }

        public Builder biz_role(String str) {
            this.biz_role = str;
            return this;
        }

        public Builder block_source(BlockSource blockSource) {
            this.block_source = blockSource;
            return this;
        }

        public Builder block_time(Long l) {
            this.block_time = l;
            return this;
        }

        public Builder blocked(BlockStatus blockStatus) {
            this.blocked = blockStatus;
            return this;
        }

        public Builder group_symbol(String str) {
            this.group_symbol = str;
            return this;
        }

        public Builder left_block_time(Long l) {
            this.left_block_time = l;
            return this;
        }

        public Builder online_status(Integer num) {
            this.online_status = num;
            return this;
        }

        public Builder operate_time(Long l) {
            this.operate_time = l;
            return this;
        }

        public Builder role(Integer num) {
            this.role = num;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder sort_order(Long l) {
            this.sort_order = l;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder marks(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.marks = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.sort_order = this.sort_order;
        builder.role = this.role;
        builder.alias = this.alias;
        builder.sec_uid = this.sec_uid;
        builder.blocked = this.blocked;
        builder.left_block_time = this.left_block_time;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.version = this.version;
        builder.biz_role = this.biz_role;
        builder.group_symbol = this.group_symbol;
        builder.block_source = this.block_source;
        builder.online_status = this.online_status;
        builder.block_time = this.block_time;
        builder.operate_time = this.operate_time;
        builder.avatar_url = this.avatar_url;
        builder.marks = Internal.copyOf("marks", this.marks);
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
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode15 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode16 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode15 + iHashCode) * 37;
            Long l2 = this.sort_order;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.role;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.alias;
            if (str != null) {
                iHashCode4 = str.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.sec_uid;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            BlockStatus blockStatus = this.blocked;
            if (blockStatus != null) {
                iHashCode6 = blockStatus.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l3 = this.left_block_time;
            if (l3 != null) {
                iHashCode7 = l3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int iHashCode17 = (((i7 + iHashCode7) * 37) + this.ext.hashCode()) * 37;
            Long l4 = this.version;
            if (l4 != null) {
                iHashCode8 = l4.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i8 = (iHashCode17 + iHashCode8) * 37;
            String str3 = this.biz_role;
            if (str3 != null) {
                iHashCode9 = str3.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i9 = (i8 + iHashCode9) * 37;
            String str4 = this.group_symbol;
            if (str4 != null) {
                iHashCode10 = str4.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (i9 + iHashCode10) * 37;
            BlockSource blockSource = this.block_source;
            if (blockSource != null) {
                iHashCode11 = blockSource.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            Integer num2 = this.online_status;
            if (num2 != null) {
                iHashCode12 = num2.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (i11 + iHashCode12) * 37;
            Long l5 = this.block_time;
            if (l5 != null) {
                iHashCode13 = l5.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i13 = (i12 + iHashCode13) * 37;
            Long l6 = this.operate_time;
            if (l6 != null) {
                iHashCode14 = l6.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i14 = (i13 + iHashCode14) * 37;
            String str5 = this.avatar_url;
            if (str5 != null) {
                iHashCode16 = str5.hashCode();
            }
            int iHashCode18 = ((i14 + iHashCode16) * 37) + this.marks.hashCode();
            this.hashCode = iHashCode18;
            return iHashCode18;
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
        if (this.sort_order != null) {
            sb.append(", sort_order=");
            sb.append(this.sort_order);
        }
        if (this.role != null) {
            sb.append(", role=");
            sb.append(this.role);
        }
        if (this.alias != null) {
            sb.append(", alias=");
            sb.append(this.alias);
        }
        if (this.sec_uid != null) {
            sb.append(", sec_uid=");
            sb.append(this.sec_uid);
        }
        if (this.blocked != null) {
            sb.append(", blocked=");
            sb.append(this.blocked);
        }
        if (this.left_block_time != null) {
            sb.append(", left_block_time=");
            sb.append(this.left_block_time);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.biz_role != null) {
            sb.append(", biz_role=");
            sb.append(this.biz_role);
        }
        if (this.group_symbol != null) {
            sb.append(", group_symbol=");
            sb.append(this.group_symbol);
        }
        if (this.block_source != null) {
            sb.append(", block_source=");
            sb.append(this.block_source);
        }
        if (this.online_status != null) {
            sb.append(", online_status=");
            sb.append(this.online_status);
        }
        if (this.block_time != null) {
            sb.append(", block_time=");
            sb.append(this.block_time);
        }
        if (this.operate_time != null) {
            sb.append(", operate_time=");
            sb.append(this.operate_time);
        }
        if (this.avatar_url != null) {
            sb.append(", avatar_url=");
            sb.append(this.avatar_url);
        }
        if (!this.marks.isEmpty()) {
            sb.append(", marks=");
            sb.append(this.marks);
        }
        sb.replace(0, 2, "Participant{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Participant)) {
            return false;
        }
        Participant participant = (Participant) obj;
        if (unknownFields().equals(participant.unknownFields()) && Internal.equals(this.user_id, participant.user_id) && Internal.equals(this.sort_order, participant.sort_order) && Internal.equals(this.role, participant.role) && Internal.equals(this.alias, participant.alias) && Internal.equals(this.sec_uid, participant.sec_uid) && Internal.equals(this.blocked, participant.blocked) && Internal.equals(this.left_block_time, participant.left_block_time) && this.ext.equals(participant.ext) && Internal.equals(this.version, participant.version) && Internal.equals(this.biz_role, participant.biz_role) && Internal.equals(this.group_symbol, participant.group_symbol) && Internal.equals(this.block_source, participant.block_source) && Internal.equals(this.online_status, participant.online_status) && Internal.equals(this.block_time, participant.block_time) && Internal.equals(this.operate_time, participant.operate_time) && Internal.equals(this.avatar_url, participant.avatar_url) && this.marks.equals(participant.marks)) {
            return true;
        }
        return false;
    }

    public Participant(Long l, Long l2, Integer num, String str, String str2, BlockStatus blockStatus, Long l3, Map<String, String> map, Long l4, String str3, String str4, BlockSource blockSource, Integer num2, Long l5, Long l6, String str5, List<String> list) {
        this(l, l2, num, str, str2, blockStatus, l3, map, l4, str3, str4, blockSource, num2, l5, l6, str5, list, ByteString.EMPTY);
    }

    public Participant(Long l, Long l2, Integer num, String str, String str2, BlockStatus blockStatus, Long l3, Map<String, String> map, Long l4, String str3, String str4, BlockSource blockSource, Integer num2, Long l5, Long l6, String str5, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.sort_order = l2;
        this.role = num;
        this.alias = str;
        this.sec_uid = str2;
        this.blocked = blockStatus;
        this.left_block_time = l3;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.version = l4;
        this.biz_role = str3;
        this.group_symbol = str4;
        this.block_source = blockSource;
        this.online_status = num2;
        this.block_time = l5;
        this.operate_time = l6;
        this.avatar_url = str5;
        this.marks = Internal.immutableCopyOf("marks", list);
    }
}
