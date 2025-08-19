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
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FriendCommandMessage extends Message<FriendCommandMessage, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public final Integer app_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long from_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long message_id;

    @WireField(adapter = "com.bytedance.im.core.proto.FriendMessageType#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public final FriendMessageType message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long to_id;
    public static final ProtoAdapter<FriendCommandMessage> ADAPTER = new ProtoAdapter_FriendCommandMessage();
    public static final Integer DEFAULT_APP_ID = 0;
    public static final Long DEFAULT_MESSAGE_ID = 0L;
    public static final FriendMessageType DEFAULT_MESSAGE_TYPE = FriendMessageType.NotUsed;
    public static final Long DEFAULT_INDEX = 0L;
    public static final Long DEFAULT_FROM_ID = 0L;
    public static final Long DEFAULT_TO_ID = 0L;
    public static final Integer DEFAULT_INBOX_TYPE = 0;

    public static final class ProtoAdapter_FriendCommandMessage extends ProtoAdapter<FriendCommandMessage> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_FriendCommandMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendCommandMessage.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public FriendCommandMessage redact(FriendCommandMessage friendCommandMessage) {
            Builder builderNewBuilder = friendCommandMessage.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendCommandMessage friendCommandMessage) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, friendCommandMessage.app_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, friendCommandMessage.message_id) + FriendMessageType.ADAPTER.encodedSizeWithTag(3, friendCommandMessage.message_type) + ProtoAdapter.STRING.encodedSizeWithTag(4, friendCommandMessage.content) + protoAdapter2.encodedSizeWithTag(5, friendCommandMessage.index) + this.ext.encodedSizeWithTag(6, friendCommandMessage.ext) + protoAdapter2.encodedSizeWithTag(7, friendCommandMessage.from_id) + protoAdapter2.encodedSizeWithTag(8, friendCommandMessage.to_id) + protoAdapter.encodedSizeWithTag(9, friendCommandMessage.inbox_type) + friendCommandMessage.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendCommandMessage decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.app_id(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            try {
                                builder.message_type(FriendMessageType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.fri13", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 4:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 7:
                            builder.from_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.to_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FriendCommandMessage friendCommandMessage) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, friendCommandMessage.app_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, friendCommandMessage.message_id);
            FriendMessageType.ADAPTER.encodeWithTag(protoWriter, 3, friendCommandMessage.message_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, friendCommandMessage.content);
            protoAdapter2.encodeWithTag(protoWriter, 5, friendCommandMessage.index);
            this.ext.encodeWithTag(protoWriter, 6, friendCommandMessage.ext);
            protoAdapter2.encodeWithTag(protoWriter, 7, friendCommandMessage.from_id);
            protoAdapter2.encodeWithTag(protoWriter, 8, friendCommandMessage.to_id);
            protoAdapter.encodeWithTag(protoWriter, 9, friendCommandMessage.inbox_type);
            protoWriter.writeBytes(friendCommandMessage.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.app_id = this.app_id;
        builder.message_id = this.message_id;
        builder.message_type = this.message_type;
        builder.content = this.content;
        builder.index = this.index;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.from_id = this.from_id;
        builder.to_id = this.to_id;
        builder.inbox_type = this.inbox_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<FriendCommandMessage, Builder> {
        public Integer app_id;
        public String content;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long from_id;
        public Integer inbox_type;
        public Long index;
        public Long message_id;
        public FriendMessageType message_type;
        public Long to_id;

        @Override // com.squareup.wire.Message.Builder
        public FriendCommandMessage build() {
            Integer num = this.app_id;
            if (num != null && this.message_id != null && this.message_type != null) {
                return new FriendCommandMessage(this.app_id, this.message_id, this.message_type, this.content, this.index, this.ext, this.from_id, this.to_id, this.inbox_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, Constants.APP_ID, this.message_id, "message_id", this.message_type, PushMessageHelper.MESSAGE_TYPE);
        }

        public Builder app_id(Integer num) {
            this.app_id = num;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder from_id(Long l) {
            this.from_id = l;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder index(Long l) {
            this.index = l;
            return this;
        }

        public Builder message_id(Long l) {
            this.message_id = l;
            return this;
        }

        public Builder message_type(FriendMessageType friendMessageType) {
            this.message_type = friendMessageType;
            return this;
        }

        public Builder to_id(Long l) {
            this.to_id = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = ((((((unknownFields().hashCode() * 37) + this.app_id.hashCode()) * 37) + this.message_id.hashCode()) * 37) + this.message_type.hashCode()) * 37;
            String str = this.content;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l = this.index;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode7 = (((i2 + iHashCode2) * 37) + this.ext.hashCode()) * 37;
            Long l2 = this.from_id;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode7 + iHashCode3) * 37;
            Long l3 = this.to_id;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Integer num = this.inbox_type;
            if (num != null) {
                iHashCode6 = num.hashCode();
            }
            int i5 = i4 + iHashCode6;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", app_id=");
        sb.append(this.app_id);
        sb.append(", message_id=");
        sb.append(this.message_id);
        sb.append(", message_type=");
        sb.append(this.message_type);
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.index != null) {
            sb.append(", index=");
            sb.append(this.index);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.from_id != null) {
            sb.append(", from_id=");
            sb.append(this.from_id);
        }
        if (this.to_id != null) {
            sb.append(", to_id=");
            sb.append(this.to_id);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        sb.replace(0, 2, "FriendCommandMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendCommandMessage)) {
            return false;
        }
        FriendCommandMessage friendCommandMessage = (FriendCommandMessage) obj;
        if (unknownFields().equals(friendCommandMessage.unknownFields()) && this.app_id.equals(friendCommandMessage.app_id) && this.message_id.equals(friendCommandMessage.message_id) && this.message_type.equals(friendCommandMessage.message_type) && Internal.equals(this.content, friendCommandMessage.content) && Internal.equals(this.index, friendCommandMessage.index) && this.ext.equals(friendCommandMessage.ext) && Internal.equals(this.from_id, friendCommandMessage.from_id) && Internal.equals(this.to_id, friendCommandMessage.to_id) && Internal.equals(this.inbox_type, friendCommandMessage.inbox_type)) {
            return true;
        }
        return false;
    }

    public FriendCommandMessage(Integer num, Long l, FriendMessageType friendMessageType, String str, Long l2, Map<String, String> map, Long l3, Long l4, Integer num2) {
        this(num, l, friendMessageType, str, l2, map, l3, l4, num2, ByteString.EMPTY);
    }

    public FriendCommandMessage(Integer num, Long l, FriendMessageType friendMessageType, String str, Long l2, Map<String, String> map, Long l3, Long l4, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.app_id = num;
        this.message_id = l;
        this.message_type = friendMessageType;
        this.content = str;
        this.index = l2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.from_id = l3;
        this.to_id = l4;
        this.inbox_type = num2;
    }
}
