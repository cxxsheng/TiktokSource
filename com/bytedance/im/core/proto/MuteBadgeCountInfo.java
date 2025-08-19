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
public final class MuteBadgeCountInfo extends Message<MuteBadgeCountInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public final Integer badge_count;

    @WireField(adapter = "com.bytedance.im.core.proto.MuteMessageType#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final MuteMessageType message_type;
    public static final ProtoAdapter<MuteBadgeCountInfo> ADAPTER = new ProtoAdapter_MuteBadgeCountInfo();
    public static final MuteMessageType DEFAULT_MESSAGE_TYPE = MuteMessageType.TYPE_MENTION;
    public static final Integer DEFAULT_BADGE_COUNT = 0;

    public static final class ProtoAdapter_MuteBadgeCountInfo extends ProtoAdapter<MuteBadgeCountInfo> {
        public ProtoAdapter_MuteBadgeCountInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MuteBadgeCountInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MuteBadgeCountInfo redact(MuteBadgeCountInfo muteBadgeCountInfo) {
            Builder builderNewBuilder = muteBadgeCountInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MuteBadgeCountInfo muteBadgeCountInfo) {
            return MuteMessageType.ADAPTER.encodedSizeWithTag(1, muteBadgeCountInfo.message_type) + ProtoAdapter.INT32.encodedSizeWithTag(2, muteBadgeCountInfo.badge_count) + muteBadgeCountInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MuteBadgeCountInfo decode(ProtoReader protoReader) {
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
                            builder.badge_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.message_type(MuteMessageType.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.mut6", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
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
        public void encode(ProtoWriter protoWriter, MuteBadgeCountInfo muteBadgeCountInfo) {
            MuteMessageType.ADAPTER.encodeWithTag(protoWriter, 1, muteBadgeCountInfo.message_type);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, muteBadgeCountInfo.badge_count);
            protoWriter.writeBytes(muteBadgeCountInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_type = this.message_type;
        builder.badge_count = this.badge_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<MuteBadgeCountInfo, Builder> {
        public Integer badge_count;
        public MuteMessageType message_type;

        @Override // com.squareup.wire.Message.Builder
        public MuteBadgeCountInfo build() {
            MuteMessageType muteMessageType = this.message_type;
            if (muteMessageType != null && this.badge_count != null) {
                return new MuteBadgeCountInfo(this.message_type, this.badge_count, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(muteMessageType, PushMessageHelper.MESSAGE_TYPE, this.badge_count, "badge_count");
        }

        public Builder badge_count(Integer num) {
            this.badge_count = num;
            return this;
        }

        public Builder message_type(MuteMessageType muteMessageType) {
            this.message_type = muteMessageType;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.message_type.hashCode()) * 37) + this.badge_count.hashCode();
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
        sb.append(", badge_count=");
        sb.append(this.badge_count);
        sb.replace(0, 2, "MuteBadgeCountInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MuteBadgeCountInfo)) {
            return false;
        }
        MuteBadgeCountInfo muteBadgeCountInfo = (MuteBadgeCountInfo) obj;
        if (unknownFields().equals(muteBadgeCountInfo.unknownFields()) && this.message_type.equals(muteBadgeCountInfo.message_type) && this.badge_count.equals(muteBadgeCountInfo.badge_count)) {
            return true;
        }
        return false;
    }

    public MuteBadgeCountInfo(MuteMessageType muteMessageType, Integer num) {
        this(muteMessageType, num, ByteString.EMPTY);
    }

    public MuteBadgeCountInfo(MuteMessageType muteMessageType, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_type = muteMessageType;
        this.badge_count = num;
    }
}
