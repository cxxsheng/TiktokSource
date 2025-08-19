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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BlockConversationRequestBody extends Message<BlockConversationRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean block_normal_only;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockStatus#ADAPTER", tag = 4)
    public final BlockStatus block_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.SpeakPermissionMode#ADAPTER", tag = 6)
    public final SpeakPermissionMode speak_permission_mode;
    public static final ProtoAdapter<BlockConversationRequestBody> ADAPTER = new ProtoAdapter_BlockConversationRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final BlockStatus DEFAULT_BLOCK_STATUS = BlockStatus.UNBLOCK;
    public static final Boolean DEFAULT_BLOCK_NORMAL_ONLY = Boolean.FALSE;
    public static final SpeakPermissionMode DEFAULT_SPEAK_PERMISSION_MODE = SpeakPermissionMode.ALL;

    public static final class ProtoAdapter_BlockConversationRequestBody extends ProtoAdapter<BlockConversationRequestBody> {
        public ProtoAdapter_BlockConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BlockConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BlockConversationRequestBody redact(BlockConversationRequestBody blockConversationRequestBody) {
            Builder builderNewBuilder = blockConversationRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BlockConversationRequestBody blockConversationRequestBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, blockConversationRequestBody.conversation_id) + ProtoAdapter.INT64.encodedSizeWithTag(2, blockConversationRequestBody.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, blockConversationRequestBody.conversation_type) + BlockStatus.ADAPTER.encodedSizeWithTag(4, blockConversationRequestBody.block_status) + ProtoAdapter.BOOL.encodedSizeWithTag(5, blockConversationRequestBody.block_normal_only) + SpeakPermissionMode.ADAPTER.encodedSizeWithTag(6, blockConversationRequestBody.speak_permission_mode) + blockConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BlockConversationRequestBody decode(ProtoReader protoReader) {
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
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.block_status(BlockStatus.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.blo6", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.block_normal_only(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            try {
                                builder.speak_permission_mode(SpeakPermissionMode.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.blo6", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                break;
                            }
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
        public void encode(ProtoWriter protoWriter, BlockConversationRequestBody blockConversationRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, blockConversationRequestBody.conversation_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, blockConversationRequestBody.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, blockConversationRequestBody.conversation_type);
            BlockStatus.ADAPTER.encodeWithTag(protoWriter, 4, blockConversationRequestBody.block_status);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, blockConversationRequestBody.block_normal_only);
            SpeakPermissionMode.ADAPTER.encodeWithTag(protoWriter, 6, blockConversationRequestBody.speak_permission_mode);
            protoWriter.writeBytes(blockConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BlockConversationRequestBody, Builder> {
        public Boolean block_normal_only;
        public BlockStatus block_status;
        public Long conv_short_id;
        public String conversation_id;
        public Integer conversation_type;
        public SpeakPermissionMode speak_permission_mode;

        @Override // com.squareup.wire.Message.Builder
        public BlockConversationRequestBody build() {
            return new BlockConversationRequestBody(this.conversation_id, this.conv_short_id, this.conversation_type, this.block_status, this.block_normal_only, this.speak_permission_mode, buildUnknownFields());
        }

        public Builder block_normal_only(Boolean bool) {
            this.block_normal_only = bool;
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

        public Builder speak_permission_mode(SpeakPermissionMode speakPermissionMode) {
            this.speak_permission_mode = speakPermissionMode;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conv_short_id = this.conv_short_id;
        builder.conversation_type = this.conversation_type;
        builder.block_status = this.block_status;
        builder.block_normal_only = this.block_normal_only;
        builder.speak_permission_mode = this.speak_permission_mode;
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
            String str = this.conversation_id;
            int iHashCode7 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Long l = this.conv_short_id;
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
            BlockStatus blockStatus = this.block_status;
            if (blockStatus != null) {
                iHashCode4 = blockStatus.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Boolean bool = this.block_normal_only;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            SpeakPermissionMode speakPermissionMode = this.speak_permission_mode;
            if (speakPermissionMode != null) {
                iHashCode7 = speakPermissionMode.hashCode();
            }
            int i7 = i6 + iHashCode7;
            this.hashCode = i7;
            return i7;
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
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.block_status != null) {
            sb.append(", block_status=");
            sb.append(this.block_status);
        }
        if (this.block_normal_only != null) {
            sb.append(", block_normal_only=");
            sb.append(this.block_normal_only);
        }
        if (this.speak_permission_mode != null) {
            sb.append(", speak_permission_mode=");
            sb.append(this.speak_permission_mode);
        }
        sb.replace(0, 2, "BlockConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlockConversationRequestBody)) {
            return false;
        }
        BlockConversationRequestBody blockConversationRequestBody = (BlockConversationRequestBody) obj;
        if (unknownFields().equals(blockConversationRequestBody.unknownFields()) && Internal.equals(this.conversation_id, blockConversationRequestBody.conversation_id) && Internal.equals(this.conv_short_id, blockConversationRequestBody.conv_short_id) && Internal.equals(this.conversation_type, blockConversationRequestBody.conversation_type) && Internal.equals(this.block_status, blockConversationRequestBody.block_status) && Internal.equals(this.block_normal_only, blockConversationRequestBody.block_normal_only) && Internal.equals(this.speak_permission_mode, blockConversationRequestBody.speak_permission_mode)) {
            return true;
        }
        return false;
    }

    public BlockConversationRequestBody(String str, Long l, Integer num, BlockStatus blockStatus, Boolean bool, SpeakPermissionMode speakPermissionMode) {
        this(str, l, num, blockStatus, bool, speakPermissionMode, ByteString.EMPTY);
    }

    public BlockConversationRequestBody(String str, Long l, Integer num, BlockStatus blockStatus, Boolean bool, SpeakPermissionMode speakPermissionMode, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conv_short_id = l;
        this.conversation_type = num;
        this.block_status = blockStatus;
        this.block_normal_only = bool;
        this.speak_permission_mode = speakPermissionMode;
    }
}
