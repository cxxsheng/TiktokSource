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
public final class ConversationCoreInfo extends Message<ConversationCoreInfo, Builder> {
    public static final Boolean DEFAULT_BLOCK_NORMAL_ONLY;
    public static final BlockSource DEFAULT_BLOCK_SOURCE;
    public static final Long DEFAULT_CREATE_TIME;
    public static final Long DEFAULT_CREATOR_UID;
    public static final Boolean DEFAULT_EXT_FULL;
    public static final Long DEFAULT_LEFT_BLOCK_TIME;
    public static final Integer DEFAULT_MODE;
    public static final Long DEFAULT_PARENT_CONV_SHORT_ID;
    public static final Long DEFAULT_ROOT_MESSAGE_ID;
    public static final Integer DEFAULT_STATUS;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean block_normal_only;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockSource#ADAPTER", tag = 40)
    public final BlockSource block_source;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockStatus#ADAPTER", tag = 14)
    public final BlockStatus block_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final Long creator_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = MotionEventCompat.AXIS_GENERIC_12)
    public final Boolean ext_full;

    @WireField(adapter = "com.bytedance.im.core.proto.ExtVersion#ADAPTER", label = WireField.Label.REPEATED, tag = MotionEventCompat.AXIS_GENERIC_11)
    public final List<ExtVersion> ext_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long info_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_GENERIC_10)
    public final Long left_block_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String notice;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_GENERIC_14)
    public final Long parent_conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GENERIC_15)
    public final String root_client_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_GENERIC_13)
    public final Long root_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String sec_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MotionEventCompat.AXIS_GENERIC_16)
    public final Integer status;
    public static final ProtoAdapter<ConversationCoreInfo> ADAPTER = new ProtoAdapter_ConversationCoreInfo();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_INFO_VERSION = 0L;
    public static final Integer DEFAULT_INBOX_TYPE = 0;
    public static final Long DEFAULT_OWNER = 0L;
    public static final BlockStatus DEFAULT_BLOCK_STATUS = BlockStatus.UNBLOCK;

    public static final class ProtoAdapter_ConversationCoreInfo extends ProtoAdapter<ConversationCoreInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ConversationCoreInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationCoreInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreInfo redact(ConversationCoreInfo conversationCoreInfo) {
            Builder builderNewBuilder = conversationCoreInfo.newBuilder();
            Internal.redactElements(builderNewBuilder.ext_version, ExtVersion.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationCoreInfo conversationCoreInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationCoreInfo.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, conversationCoreInfo.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, conversationCoreInfo.conversation_type) + protoAdapter2.encodedSizeWithTag(4, conversationCoreInfo.info_version) + protoAdapter.encodedSizeWithTag(5, conversationCoreInfo.name) + protoAdapter.encodedSizeWithTag(6, conversationCoreInfo.desc) + protoAdapter.encodedSizeWithTag(7, conversationCoreInfo.icon) + protoAdapter3.encodedSizeWithTag(8, conversationCoreInfo.inbox_type) + protoAdapter.encodedSizeWithTag(9, conversationCoreInfo.notice) + this.ext.encodedSizeWithTag(11, conversationCoreInfo.ext) + protoAdapter2.encodedSizeWithTag(12, conversationCoreInfo.owner) + protoAdapter.encodedSizeWithTag(13, conversationCoreInfo.sec_owner) + BlockStatus.ADAPTER.encodedSizeWithTag(14, conversationCoreInfo.block_status);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(15, conversationCoreInfo.block_normal_only) + protoAdapter3.encodedSizeWithTag(16, conversationCoreInfo.mode) + protoAdapter2.encodedSizeWithTag(17, conversationCoreInfo.creator_uid) + protoAdapter2.encodedSizeWithTag(18, conversationCoreInfo.create_time) + BlockSource.ADAPTER.encodedSizeWithTag(40, conversationCoreInfo.block_source) + protoAdapter2.encodedSizeWithTag(41, conversationCoreInfo.left_block_time) + ExtVersion.ADAPTER.asRepeated().encodedSizeWithTag(42, conversationCoreInfo.ext_version) + protoAdapter4.encodedSizeWithTag(43, conversationCoreInfo.ext_full) + protoAdapter2.encodedSizeWithTag(44, conversationCoreInfo.root_message_id) + protoAdapter2.encodedSizeWithTag(45, conversationCoreInfo.parent_conv_short_id) + protoAdapter.encodedSizeWithTag(46, conversationCoreInfo.root_client_message_id) + protoAdapter3.encodedSizeWithTag(47, conversationCoreInfo.status) + conversationCoreInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreInfo decode(ProtoReader protoReader) {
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
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.info_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.icon(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 9:
                            builder.notice(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            switch (iNextTag) {
                                case 11:
                                    builder.ext.putAll(this.ext.decode(protoReader));
                                    break;
                                case 12:
                                    builder.owner(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 13:
                                    builder.sec_owner(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 14:
                                    try {
                                        builder.block_status(BlockStatus.ADAPTER.decode(protoReader));
                                        break;
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.con48", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                        break;
                                    }
                                case 15:
                                    builder.block_normal_only(ProtoAdapter.BOOL.decode(protoReader));
                                    break;
                                case 16:
                                    builder.mode(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                    builder.creator_uid(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 18:
                                    builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                default:
                                    switch (iNextTag) {
                                        case 40:
                                            try {
                                                builder.block_source(BlockSource.ADAPTER.decode(protoReader));
                                                break;
                                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.con48", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                                break;
                                            }
                                        case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                            builder.left_block_time(ProtoAdapter.INT64.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                            builder.ext_version.add(ExtVersion.ADAPTER.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                            builder.ext_full(ProtoAdapter.BOOL.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                            builder.root_message_id(ProtoAdapter.INT64.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                            builder.parent_conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                            builder.root_client_message_id(ProtoAdapter.STRING.decode(protoReader));
                                            break;
                                        case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                                            break;
                                        default:
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            break;
                                    }
                            }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationCoreInfo conversationCoreInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationCoreInfo.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, conversationCoreInfo.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 3, conversationCoreInfo.conversation_type);
            protoAdapter2.encodeWithTag(protoWriter, 4, conversationCoreInfo.info_version);
            protoAdapter.encodeWithTag(protoWriter, 5, conversationCoreInfo.name);
            protoAdapter.encodeWithTag(protoWriter, 6, conversationCoreInfo.desc);
            protoAdapter.encodeWithTag(protoWriter, 7, conversationCoreInfo.icon);
            protoAdapter3.encodeWithTag(protoWriter, 8, conversationCoreInfo.inbox_type);
            protoAdapter.encodeWithTag(protoWriter, 9, conversationCoreInfo.notice);
            this.ext.encodeWithTag(protoWriter, 11, conversationCoreInfo.ext);
            protoAdapter2.encodeWithTag(protoWriter, 12, conversationCoreInfo.owner);
            protoAdapter.encodeWithTag(protoWriter, 13, conversationCoreInfo.sec_owner);
            BlockStatus.ADAPTER.encodeWithTag(protoWriter, 14, conversationCoreInfo.block_status);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            protoAdapter4.encodeWithTag(protoWriter, 15, conversationCoreInfo.block_normal_only);
            protoAdapter3.encodeWithTag(protoWriter, 16, conversationCoreInfo.mode);
            protoAdapter2.encodeWithTag(protoWriter, 17, conversationCoreInfo.creator_uid);
            protoAdapter2.encodeWithTag(protoWriter, 18, conversationCoreInfo.create_time);
            BlockSource.ADAPTER.encodeWithTag(protoWriter, 40, conversationCoreInfo.block_source);
            protoAdapter2.encodeWithTag(protoWriter, 41, conversationCoreInfo.left_block_time);
            ExtVersion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 42, conversationCoreInfo.ext_version);
            protoAdapter4.encodeWithTag(protoWriter, 43, conversationCoreInfo.ext_full);
            protoAdapter2.encodeWithTag(protoWriter, 44, conversationCoreInfo.root_message_id);
            protoAdapter2.encodeWithTag(protoWriter, 45, conversationCoreInfo.parent_conv_short_id);
            protoAdapter.encodeWithTag(protoWriter, 46, conversationCoreInfo.root_client_message_id);
            protoAdapter3.encodeWithTag(protoWriter, 47, conversationCoreInfo.status);
            protoWriter.writeBytes(conversationCoreInfo.unknownFields());
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_BLOCK_NORMAL_ONLY = bool;
        DEFAULT_MODE = 0;
        DEFAULT_CREATOR_UID = 0L;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_BLOCK_SOURCE = BlockSource.BlockType_None;
        DEFAULT_LEFT_BLOCK_TIME = 0L;
        DEFAULT_EXT_FULL = bool;
        DEFAULT_ROOT_MESSAGE_ID = 0L;
        DEFAULT_PARENT_CONV_SHORT_ID = 0L;
        DEFAULT_STATUS = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.info_version = this.info_version;
        builder.name = this.name;
        builder.desc = this.desc;
        builder.icon = this.icon;
        builder.inbox_type = this.inbox_type;
        builder.notice = this.notice;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.owner = this.owner;
        builder.sec_owner = this.sec_owner;
        builder.block_status = this.block_status;
        builder.block_normal_only = this.block_normal_only;
        builder.mode = this.mode;
        builder.creator_uid = this.creator_uid;
        builder.create_time = this.create_time;
        builder.block_source = this.block_source;
        builder.left_block_time = this.left_block_time;
        builder.ext_version = Internal.copyOf("ext_version", this.ext_version);
        builder.ext_full = this.ext_full;
        builder.root_message_id = this.root_message_id;
        builder.parent_conv_short_id = this.parent_conv_short_id;
        builder.root_client_message_id = this.root_client_message_id;
        builder.status = this.status;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationCoreInfo, Builder> {
        public Boolean block_normal_only;
        public BlockSource block_source;
        public BlockStatus block_status;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long create_time;
        public Long creator_uid;
        public String desc;
        public Boolean ext_full;
        public String icon;
        public Integer inbox_type;
        public Long info_version;
        public Long left_block_time;
        public Integer mode;
        public String name;
        public String notice;
        public Long owner;
        public Long parent_conv_short_id;
        public String root_client_message_id;
        public Long root_message_id;
        public String sec_owner;
        public Integer status;
        public Map<String, String> ext = Internal.newMutableMap();
        public List<ExtVersion> ext_version = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationCoreInfo build() {
            return new ConversationCoreInfo(this.conversation_id, this.conversation_short_id, this.conversation_type, this.info_version, this.name, this.desc, this.icon, this.inbox_type, this.notice, this.ext, this.owner, this.sec_owner, this.block_status, this.block_normal_only, this.mode, this.creator_uid, this.create_time, this.block_source, this.left_block_time, this.ext_version, this.ext_full, this.root_message_id, this.parent_conv_short_id, this.root_client_message_id, this.status, buildUnknownFields());
        }

        public Builder block_normal_only(Boolean bool) {
            this.block_normal_only = bool;
            return this;
        }

        public Builder block_source(BlockSource blockSource) {
            this.block_source = blockSource;
            return this;
        }

        public Builder block_status(BlockStatus blockStatus) {
            this.block_status = blockStatus;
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

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder creator_uid(Long l) {
            this.creator_uid = l;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder ext_full(Boolean bool) {
            this.ext_full = bool;
            return this;
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder info_version(Long l) {
            this.info_version = l;
            return this;
        }

        public Builder left_block_time(Long l) {
            this.left_block_time = l;
            return this;
        }

        public Builder mode(Integer num) {
            this.mode = num;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder notice(String str) {
            this.notice = str;
            return this;
        }

        public Builder owner(Long l) {
            this.owner = l;
            return this;
        }

        public Builder parent_conv_short_id(Long l) {
            this.parent_conv_short_id = l;
            return this;
        }

        public Builder root_client_message_id(String str) {
            this.root_client_message_id = str;
            return this;
        }

        public Builder root_message_id(Long l) {
            this.root_message_id = l;
            return this;
        }

        public Builder sec_owner(String str) {
            this.sec_owner = str;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder ext_version(List<ExtVersion> list) {
            Internal.checkElementsNotNull(list);
            this.ext_version = list;
            return this;
        }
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
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        int iHashCode22;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode23 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode24 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode23 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.info_version;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.name;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str3 = this.desc;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str4 = this.icon;
            if (str4 != null) {
                iHashCode7 = str4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Integer num2 = this.inbox_type;
            if (num2 != null) {
                iHashCode8 = num2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            String str5 = this.notice;
            if (str5 != null) {
                iHashCode9 = str5.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int iHashCode25 = (((i9 + iHashCode9) * 37) + this.ext.hashCode()) * 37;
            Long l3 = this.owner;
            if (l3 != null) {
                iHashCode10 = l3.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (iHashCode25 + iHashCode10) * 37;
            String str6 = this.sec_owner;
            if (str6 != null) {
                iHashCode11 = str6.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            BlockStatus blockStatus = this.block_status;
            if (blockStatus != null) {
                iHashCode12 = blockStatus.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (i11 + iHashCode12) * 37;
            Boolean bool = this.block_normal_only;
            if (bool != null) {
                iHashCode13 = bool.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i13 = (i12 + iHashCode13) * 37;
            Integer num3 = this.mode;
            if (num3 != null) {
                iHashCode14 = num3.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i14 = (i13 + iHashCode14) * 37;
            Long l4 = this.creator_uid;
            if (l4 != null) {
                iHashCode15 = l4.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i15 = (i14 + iHashCode15) * 37;
            Long l5 = this.create_time;
            if (l5 != null) {
                iHashCode16 = l5.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int i16 = (i15 + iHashCode16) * 37;
            BlockSource blockSource = this.block_source;
            if (blockSource != null) {
                iHashCode17 = blockSource.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int i17 = (i16 + iHashCode17) * 37;
            Long l6 = this.left_block_time;
            if (l6 != null) {
                iHashCode18 = l6.hashCode();
            } else {
                iHashCode18 = 0;
            }
            int iHashCode26 = (((i17 + iHashCode18) * 37) + this.ext_version.hashCode()) * 37;
            Boolean bool2 = this.ext_full;
            if (bool2 != null) {
                iHashCode19 = bool2.hashCode();
            } else {
                iHashCode19 = 0;
            }
            int i18 = (iHashCode26 + iHashCode19) * 37;
            Long l7 = this.root_message_id;
            if (l7 != null) {
                iHashCode20 = l7.hashCode();
            } else {
                iHashCode20 = 0;
            }
            int i19 = (i18 + iHashCode20) * 37;
            Long l8 = this.parent_conv_short_id;
            if (l8 != null) {
                iHashCode21 = l8.hashCode();
            } else {
                iHashCode21 = 0;
            }
            int i20 = (i19 + iHashCode21) * 37;
            String str7 = this.root_client_message_id;
            if (str7 != null) {
                iHashCode22 = str7.hashCode();
            } else {
                iHashCode22 = 0;
            }
            int i21 = (i20 + iHashCode22) * 37;
            Integer num4 = this.status;
            if (num4 != null) {
                iHashCode24 = num4.hashCode();
            }
            int i22 = i21 + iHashCode24;
            this.hashCode = i22;
            return i22;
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
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.info_version != null) {
            sb.append(", info_version=");
            sb.append(this.info_version);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        if (this.notice != null) {
            sb.append(", notice=");
            sb.append(this.notice);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.owner != null) {
            sb.append(", owner=");
            sb.append(this.owner);
        }
        if (this.sec_owner != null) {
            sb.append(", sec_owner=");
            sb.append(this.sec_owner);
        }
        if (this.block_status != null) {
            sb.append(", block_status=");
            sb.append(this.block_status);
        }
        if (this.block_normal_only != null) {
            sb.append(", block_normal_only=");
            sb.append(this.block_normal_only);
        }
        if (this.mode != null) {
            sb.append(", mode=");
            sb.append(this.mode);
        }
        if (this.creator_uid != null) {
            sb.append(", creator_uid=");
            sb.append(this.creator_uid);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.block_source != null) {
            sb.append(", block_source=");
            sb.append(this.block_source);
        }
        if (this.left_block_time != null) {
            sb.append(", left_block_time=");
            sb.append(this.left_block_time);
        }
        if (!this.ext_version.isEmpty()) {
            sb.append(", ext_version=");
            sb.append(this.ext_version);
        }
        if (this.ext_full != null) {
            sb.append(", ext_full=");
            sb.append(this.ext_full);
        }
        if (this.root_message_id != null) {
            sb.append(", root_message_id=");
            sb.append(this.root_message_id);
        }
        if (this.parent_conv_short_id != null) {
            sb.append(", parent_conv_short_id=");
            sb.append(this.parent_conv_short_id);
        }
        if (this.root_client_message_id != null) {
            sb.append(", root_client_message_id=");
            sb.append(this.root_client_message_id);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        sb.replace(0, 2, "ConversationCoreInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationCoreInfo)) {
            return false;
        }
        ConversationCoreInfo conversationCoreInfo = (ConversationCoreInfo) obj;
        if (unknownFields().equals(conversationCoreInfo.unknownFields()) && Internal.equals(this.conversation_id, conversationCoreInfo.conversation_id) && Internal.equals(this.conversation_short_id, conversationCoreInfo.conversation_short_id) && Internal.equals(this.conversation_type, conversationCoreInfo.conversation_type) && Internal.equals(this.info_version, conversationCoreInfo.info_version) && Internal.equals(this.name, conversationCoreInfo.name) && Internal.equals(this.desc, conversationCoreInfo.desc) && Internal.equals(this.icon, conversationCoreInfo.icon) && Internal.equals(this.inbox_type, conversationCoreInfo.inbox_type) && Internal.equals(this.notice, conversationCoreInfo.notice) && this.ext.equals(conversationCoreInfo.ext) && Internal.equals(this.owner, conversationCoreInfo.owner) && Internal.equals(this.sec_owner, conversationCoreInfo.sec_owner) && Internal.equals(this.block_status, conversationCoreInfo.block_status) && Internal.equals(this.block_normal_only, conversationCoreInfo.block_normal_only) && Internal.equals(this.mode, conversationCoreInfo.mode) && Internal.equals(this.creator_uid, conversationCoreInfo.creator_uid) && Internal.equals(this.create_time, conversationCoreInfo.create_time) && Internal.equals(this.block_source, conversationCoreInfo.block_source) && Internal.equals(this.left_block_time, conversationCoreInfo.left_block_time) && this.ext_version.equals(conversationCoreInfo.ext_version) && Internal.equals(this.ext_full, conversationCoreInfo.ext_full) && Internal.equals(this.root_message_id, conversationCoreInfo.root_message_id) && Internal.equals(this.parent_conv_short_id, conversationCoreInfo.parent_conv_short_id) && Internal.equals(this.root_client_message_id, conversationCoreInfo.root_client_message_id) && Internal.equals(this.status, conversationCoreInfo.status)) {
            return true;
        }
        return false;
    }

    public ConversationCoreInfo(String str, Long l, Integer num, Long l2, String str2, String str3, String str4, Integer num2, String str5, Map<String, String> map, Long l3, String str6, BlockStatus blockStatus, Boolean bool, Integer num3, Long l4, Long l5, BlockSource blockSource, Long l6, List<ExtVersion> list, Boolean bool2, Long l7, Long l8, String str7, Integer num4) {
        this(str, l, num, l2, str2, str3, str4, num2, str5, map, l3, str6, blockStatus, bool, num3, l4, l5, blockSource, l6, list, bool2, l7, l8, str7, num4, ByteString.EMPTY);
    }

    public ConversationCoreInfo(String str, Long l, Integer num, Long l2, String str2, String str3, String str4, Integer num2, String str5, Map<String, String> map, Long l3, String str6, BlockStatus blockStatus, Boolean bool, Integer num3, Long l4, Long l5, BlockSource blockSource, Long l6, List<ExtVersion> list, Boolean bool2, Long l7, Long l8, String str7, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.info_version = l2;
        this.name = str2;
        this.desc = str3;
        this.icon = str4;
        this.inbox_type = num2;
        this.notice = str5;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.owner = l3;
        this.sec_owner = str6;
        this.block_status = blockStatus;
        this.block_normal_only = bool;
        this.mode = num3;
        this.creator_uid = l4;
        this.create_time = l5;
        this.block_source = blockSource;
        this.left_block_time = l6;
        this.ext_version = Internal.immutableCopyOf("ext_version", list);
        this.ext_full = bool2;
        this.root_message_id = l7;
        this.parent_conv_short_id = l8;
        this.root_client_message_id = str7;
        this.status = num4;
    }
}
