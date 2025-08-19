package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class BlockMembersRequestBody extends Message<BlockMembersRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockAction#ADAPTER", tag = 6)
    public final BlockAction block_action;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockStatus#ADAPTER", tag = 1)
    public final BlockStatus block_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, Long> block_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, String> ext;
    public static final ProtoAdapter<BlockMembersRequestBody> ADAPTER = new ProtoAdapter_BlockMembersRequestBody();
    public static final BlockStatus DEFAULT_BLOCK_STATUS = BlockStatus.UNBLOCK;
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final BlockAction DEFAULT_BLOCK_ACTION = BlockAction.SILENT_MEMBER;

    public static final class Builder extends Message.Builder<BlockMembersRequestBody, Builder> {
        public BlockAction block_action;
        public BlockStatus block_status;
        public Long conv_short_id;
        public String conversation_id;
        public Integer conversation_type;
        public Map<Long, Long> block_time = Internal.newMutableMap();
        public Map<String, String> biz_ext = Internal.newMutableMap();
        public Map<String, String> ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public BlockMembersRequestBody build() {
            return new BlockMembersRequestBody(this.block_status, this.block_time, this.conv_short_id, this.conversation_type, this.conversation_id, this.block_action, this.biz_ext, this.ext, buildUnknownFields());
        }

        public Builder block_action(BlockAction blockAction) {
            this.block_action = blockAction;
            return this;
        }

        public Builder block_status(BlockStatus blockStatus) {
            this.block_status = blockStatus;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder biz_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.biz_ext = map;
            return this;
        }

        public Builder block_time(Map<Long, Long> map) {
            Internal.checkElementsNotNull(map);
            this.block_time = map;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public static final class ProtoAdapter_BlockMembersRequestBody extends ProtoAdapter<BlockMembersRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;
        public final ProtoAdapter<Map<Long, Long>> block_time;
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BlockMembersRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BlockMembersRequestBody.class);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            this.block_time = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter2, protoAdapter2);
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter2, protoAdapter2);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BlockMembersRequestBody redact(BlockMembersRequestBody blockMembersRequestBody) {
            Builder builderNewBuilder = blockMembersRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BlockMembersRequestBody blockMembersRequestBody) {
            return BlockStatus.ADAPTER.encodedSizeWithTag(1, blockMembersRequestBody.block_status) + this.block_time.encodedSizeWithTag(2, blockMembersRequestBody.block_time) + ProtoAdapter.INT64.encodedSizeWithTag(3, blockMembersRequestBody.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(4, blockMembersRequestBody.conversation_type) + ProtoAdapter.STRING.encodedSizeWithTag(5, blockMembersRequestBody.conversation_id) + BlockAction.ADAPTER.encodedSizeWithTag(6, blockMembersRequestBody.block_action) + this.biz_ext.encodedSizeWithTag(11, blockMembersRequestBody.biz_ext) + this.ext.encodedSizeWithTag(12, blockMembersRequestBody.ext) + blockMembersRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BlockMembersRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 11) {
                        if (iNextTag != 12) {
                            switch (iNextTag) {
                                case 1:
                                    try {
                                        builder.block_status(BlockStatus.ADAPTER.decode(protoReader));
                                        break;
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.blo7", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                        break;
                                    }
                                case 2:
                                    builder.block_time.putAll(this.block_time.decode(protoReader));
                                    break;
                                case 3:
                                    builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 4:
                                    builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 5:
                                    builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 6:
                                    try {
                                        builder.block_action(BlockAction.ADAPTER.decode(protoReader));
                                        break;
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.blo7", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                        break;
                                    }
                                default:
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    break;
                            }
                        } else {
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BlockMembersRequestBody blockMembersRequestBody) {
            BlockStatus.ADAPTER.encodeWithTag(protoWriter, 1, blockMembersRequestBody.block_status);
            this.block_time.encodeWithTag(protoWriter, 2, blockMembersRequestBody.block_time);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, blockMembersRequestBody.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, blockMembersRequestBody.conversation_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, blockMembersRequestBody.conversation_id);
            BlockAction.ADAPTER.encodeWithTag(protoWriter, 6, blockMembersRequestBody.block_action);
            this.biz_ext.encodeWithTag(protoWriter, 11, blockMembersRequestBody.biz_ext);
            this.ext.encodeWithTag(protoWriter, 12, blockMembersRequestBody.ext);
            protoWriter.writeBytes(blockMembersRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.block_status = this.block_status;
        builder.block_time = Internal.copyOf("block_time", this.block_time);
        builder.conv_short_id = this.conv_short_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_id = this.conversation_id;
        builder.block_action = this.block_action;
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            BlockStatus blockStatus = this.block_status;
            int iHashCode6 = 0;
            if (blockStatus != null) {
                iHashCode = blockStatus.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode7 = (((iHashCode5 + iHashCode) * 37) + this.block_time.hashCode()) * 37;
            Long l = this.conv_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode7 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            String str = this.conversation_id;
            if (str != null) {
                iHashCode4 = str.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            BlockAction blockAction = this.block_action;
            if (blockAction != null) {
                iHashCode6 = blockAction.hashCode();
            }
            int iHashCode8 = ((((i4 + iHashCode6) * 37) + this.biz_ext.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode8;
            return iHashCode8;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.block_status != null) {
            sb.append(", block_status=");
            sb.append(this.block_status);
        }
        if (!this.block_time.isEmpty()) {
            sb.append(", block_time=");
            sb.append(this.block_time);
        }
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.block_action != null) {
            sb.append(", block_action=");
            sb.append(this.block_action);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "BlockMembersRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlockMembersRequestBody)) {
            return false;
        }
        BlockMembersRequestBody blockMembersRequestBody = (BlockMembersRequestBody) obj;
        if (unknownFields().equals(blockMembersRequestBody.unknownFields()) && Internal.equals(this.block_status, blockMembersRequestBody.block_status) && this.block_time.equals(blockMembersRequestBody.block_time) && Internal.equals(this.conv_short_id, blockMembersRequestBody.conv_short_id) && Internal.equals(this.conversation_type, blockMembersRequestBody.conversation_type) && Internal.equals(this.conversation_id, blockMembersRequestBody.conversation_id) && Internal.equals(this.block_action, blockMembersRequestBody.block_action) && this.biz_ext.equals(blockMembersRequestBody.biz_ext) && this.ext.equals(blockMembersRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public BlockMembersRequestBody(BlockStatus blockStatus, Map<Long, Long> map, Long l, Integer num, String str, BlockAction blockAction, Map<String, String> map2, Map<String, String> map3) {
        this(blockStatus, map, l, num, str, blockAction, map2, map3, ByteString.EMPTY);
    }

    public BlockMembersRequestBody(BlockStatus blockStatus, Map<Long, Long> map, Long l, Integer num, String str, BlockAction blockAction, Map<String, String> map2, Map<String, String> map3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.block_status = blockStatus;
        this.block_time = Internal.immutableCopyOf("block_time", map);
        this.conv_short_id = l;
        this.conversation_type = num;
        this.conversation_id = str;
        this.block_action = blockAction;
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map2);
        this.ext = Internal.immutableCopyOf("ext", map3);
    }
}
