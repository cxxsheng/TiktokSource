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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SendUserActionRequestBody extends Message<SendUserActionRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.UserActionType#ADAPTER", tag = 4)
    public final UserActionType action_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> extra;
    public static final ProtoAdapter<SendUserActionRequestBody> ADAPTER = new ProtoAdapter_SendUserActionRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final UserActionType DEFAULT_ACTION_TYPE = UserActionType.ENTER_CONVERSATION;

    public static final class ProtoAdapter_SendUserActionRequestBody extends ProtoAdapter<SendUserActionRequestBody> {
        public final ProtoAdapter<Map<String, String>> extra;

        public ProtoAdapter_SendUserActionRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SendUserActionRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.extra = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SendUserActionRequestBody redact(SendUserActionRequestBody sendUserActionRequestBody) {
            Builder builderNewBuilder = sendUserActionRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SendUserActionRequestBody sendUserActionRequestBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, sendUserActionRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, sendUserActionRequestBody.conversation_type) + ProtoAdapter.INT64.encodedSizeWithTag(3, sendUserActionRequestBody.conversation_short_id) + UserActionType.ADAPTER.encodedSizeWithTag(4, sendUserActionRequestBody.action_type) + this.extra.encodedSizeWithTag(5, sendUserActionRequestBody.extra) + sendUserActionRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SendUserActionRequestBody decode(ProtoReader protoReader) {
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
                                        builder.extra.putAll(this.extra.decode(protoReader));
                                    }
                                } else {
                                    try {
                                        builder.action_type(UserActionType.ADAPTER.decode(protoReader));
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.sen37", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    }
                                }
                            } else {
                                builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SendUserActionRequestBody sendUserActionRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, sendUserActionRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, sendUserActionRequestBody.conversation_type);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, sendUserActionRequestBody.conversation_short_id);
            UserActionType.ADAPTER.encodeWithTag(protoWriter, 4, sendUserActionRequestBody.action_type);
            this.extra.encodeWithTag(protoWriter, 5, sendUserActionRequestBody.extra);
            protoWriter.writeBytes(sendUserActionRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SendUserActionRequestBody, Builder> {
        public UserActionType action_type;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Map<String, String> extra = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public SendUserActionRequestBody build() {
            return new SendUserActionRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.action_type, this.extra, buildUnknownFields());
        }

        public Builder action_type(UserActionType userActionType) {
            this.action_type = userActionType;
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

        public Builder extra(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.extra = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.action_type = this.action_type;
        builder.extra = Internal.copyOf(MiPushMessage.KEY_EXTRA, this.extra);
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
            String str = this.conversation_id;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            UserActionType userActionType = this.action_type;
            if (userActionType != null) {
                iHashCode5 = userActionType.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.extra.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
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
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.action_type != null) {
            sb.append(", action_type=");
            sb.append(this.action_type);
        }
        if (!this.extra.isEmpty()) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "SendUserActionRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendUserActionRequestBody)) {
            return false;
        }
        SendUserActionRequestBody sendUserActionRequestBody = (SendUserActionRequestBody) obj;
        if (unknownFields().equals(sendUserActionRequestBody.unknownFields()) && Internal.equals(this.conversation_id, sendUserActionRequestBody.conversation_id) && Internal.equals(this.conversation_type, sendUserActionRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, sendUserActionRequestBody.conversation_short_id) && Internal.equals(this.action_type, sendUserActionRequestBody.action_type) && this.extra.equals(sendUserActionRequestBody.extra)) {
            return true;
        }
        return false;
    }

    public SendUserActionRequestBody(String str, Integer num, Long l, UserActionType userActionType, Map<String, String> map) {
        this(str, num, l, userActionType, map, ByteString.EMPTY);
    }

    public SendUserActionRequestBody(String str, Integer num, Long l, UserActionType userActionType, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.action_type = userActionType;
        this.extra = Internal.immutableCopyOf(MiPushMessage.KEY_EXTRA, map);
    }
}
