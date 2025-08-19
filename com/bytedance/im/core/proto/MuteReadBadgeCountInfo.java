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
import com.xiaomi.mipush.sdk.PushMessageHelper;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MuteReadBadgeCountInfo extends Message<MuteReadBadgeCountInfo, Builder> {
    public static final ProtoAdapter<MuteReadBadgeCountInfo> ADAPTER = new ProtoAdapter_MuteReadBadgeCountInfo();
    public static final MuteMessageType DEFAULT_MESSAGE_TYPE = MuteMessageType.TYPE_MENTION;
    public static final Integer DEFAULT_READ_BADGE_COUNT = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteMessageType#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final MuteMessageType message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public final Integer read_badge_count;

    public static final class ProtoAdapter_MuteReadBadgeCountInfo extends ProtoAdapter<MuteReadBadgeCountInfo> {
        public ProtoAdapter_MuteReadBadgeCountInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MuteReadBadgeCountInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MuteReadBadgeCountInfo redact(MuteReadBadgeCountInfo muteReadBadgeCountInfo) {
            Builder builderNewBuilder = muteReadBadgeCountInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MuteReadBadgeCountInfo muteReadBadgeCountInfo) {
            return MuteMessageType.ADAPTER.encodedSizeWithTag(1, muteReadBadgeCountInfo.message_type) + ProtoAdapter.INT32.encodedSizeWithTag(2, muteReadBadgeCountInfo.read_badge_count) + muteReadBadgeCountInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MuteReadBadgeCountInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.read_badge_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.message_type(MuteMessageType.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.mut7", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MuteReadBadgeCountInfo muteReadBadgeCountInfo) {
            MuteMessageType.ADAPTER.encodeWithTag(protoWriter, 1, muteReadBadgeCountInfo.message_type);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, muteReadBadgeCountInfo.read_badge_count);
            protoWriter.writeBytes(muteReadBadgeCountInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_type = this.message_type;
        builder.read_badge_count = this.read_badge_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<MuteReadBadgeCountInfo, Builder> {
        public MuteMessageType message_type;
        public Integer read_badge_count;

        @Override // com.squareup.wire.Message.Builder
        public MuteReadBadgeCountInfo build() {
            MuteMessageType muteMessageType = this.message_type;
            if (muteMessageType != null && this.read_badge_count != null) {
                return new MuteReadBadgeCountInfo(this.message_type, this.read_badge_count, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(muteMessageType, PushMessageHelper.MESSAGE_TYPE, this.read_badge_count, "read_badge_count");
        }

        public Builder message_type(MuteMessageType muteMessageType) {
            this.message_type = muteMessageType;
            return this;
        }

        public Builder read_badge_count(Integer num) {
            this.read_badge_count = num;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.message_type.hashCode()) * 37) + this.read_badge_count.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", message_type=");
        sb.append(this.message_type);
        sb.append(", read_badge_count=");
        sb.append(this.read_badge_count);
        sb.replace(0, 2, "MuteReadBadgeCountInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MuteReadBadgeCountInfo)) {
            return false;
        }
        MuteReadBadgeCountInfo muteReadBadgeCountInfo = (MuteReadBadgeCountInfo) obj;
        if (unknownFields().equals(muteReadBadgeCountInfo.unknownFields()) && this.message_type.equals(muteReadBadgeCountInfo.message_type) && this.read_badge_count.equals(muteReadBadgeCountInfo.read_badge_count)) {
            return true;
        }
        return false;
    }

    public MuteReadBadgeCountInfo(MuteMessageType muteMessageType, Integer num) {
        this(muteMessageType, num, ByteString.EMPTY);
    }

    public MuteReadBadgeCountInfo(MuteMessageType muteMessageType, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_type = muteMessageType;
        this.read_badge_count = num;
    }
}
