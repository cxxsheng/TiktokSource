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
public final class ConversationApplyInfo extends Message<ConversationApplyInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long apply_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String apply_reason;

    @WireField(adapter = "com.bytedance.im.core.proto.ApplyStatusCode#ADAPTER", tag = 4)
    public final ApplyStatusCode apply_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long invite_user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long modify_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long modify_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String sec_invite_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String sec_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<ConversationApplyInfo> ADAPTER = new ProtoAdapter_ConversationApplyInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final ApplyStatusCode DEFAULT_APPLY_STATUS = ApplyStatusCode.APPLYING;
    public static final Long DEFAULT_APPLY_ID = 0L;
    public static final Long DEFAULT_CREATE_TIME = 0L;
    public static final Long DEFAULT_MODIFY_TIME = 0L;
    public static final Long DEFAULT_MODIFY_USER = 0L;
    public static final Long DEFAULT_INVITE_USER_ID = 0L;

    public static final class ProtoAdapter_ConversationApplyInfo extends ProtoAdapter<ConversationApplyInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ConversationApplyInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationApplyInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationApplyInfo redact(ConversationApplyInfo conversationApplyInfo) {
            Builder builderNewBuilder = conversationApplyInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationApplyInfo conversationApplyInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationApplyInfo.user_id) + protoAdapter.encodedSizeWithTag(2, conversationApplyInfo.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, conversationApplyInfo.conversation_type) + ApplyStatusCode.ADAPTER.encodedSizeWithTag(4, conversationApplyInfo.apply_status) + protoAdapter.encodedSizeWithTag(5, conversationApplyInfo.apply_id) + protoAdapter.encodedSizeWithTag(6, conversationApplyInfo.create_time) + protoAdapter.encodedSizeWithTag(7, conversationApplyInfo.modify_time) + protoAdapter.encodedSizeWithTag(8, conversationApplyInfo.modify_user);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(9, conversationApplyInfo.sec_uid) + protoAdapter.encodedSizeWithTag(10, conversationApplyInfo.invite_user_id) + protoAdapter2.encodedSizeWithTag(11, conversationApplyInfo.sec_invite_uid) + this.ext.encodedSizeWithTag(12, conversationApplyInfo.ext) + protoAdapter2.encodedSizeWithTag(13, conversationApplyInfo.apply_reason) + conversationApplyInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationApplyInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.apply_status(ApplyStatusCode.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.con104", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.apply_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.modify_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.modify_user(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.invite_user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.sec_invite_uid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 13:
                            builder.apply_reason(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationApplyInfo conversationApplyInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationApplyInfo.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, conversationApplyInfo.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, conversationApplyInfo.conversation_type);
            ApplyStatusCode.ADAPTER.encodeWithTag(protoWriter, 4, conversationApplyInfo.apply_status);
            protoAdapter.encodeWithTag(protoWriter, 5, conversationApplyInfo.apply_id);
            protoAdapter.encodeWithTag(protoWriter, 6, conversationApplyInfo.create_time);
            protoAdapter.encodeWithTag(protoWriter, 7, conversationApplyInfo.modify_time);
            protoAdapter.encodeWithTag(protoWriter, 8, conversationApplyInfo.modify_user);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 9, conversationApplyInfo.sec_uid);
            protoAdapter.encodeWithTag(protoWriter, 10, conversationApplyInfo.invite_user_id);
            protoAdapter2.encodeWithTag(protoWriter, 11, conversationApplyInfo.sec_invite_uid);
            this.ext.encodeWithTag(protoWriter, 12, conversationApplyInfo.ext);
            protoAdapter2.encodeWithTag(protoWriter, 13, conversationApplyInfo.apply_reason);
            protoWriter.writeBytes(conversationApplyInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationApplyInfo, Builder> {
        public Long apply_id;
        public String apply_reason;
        public ApplyStatusCode apply_status;
        public Long conv_short_id;
        public Integer conversation_type;
        public Long create_time;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long invite_user_id;
        public Long modify_time;
        public Long modify_user;
        public String sec_invite_uid;
        public String sec_uid;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public ConversationApplyInfo build() {
            return new ConversationApplyInfo(this.user_id, this.conv_short_id, this.conversation_type, this.apply_status, this.apply_id, this.create_time, this.modify_time, this.modify_user, this.sec_uid, this.invite_user_id, this.sec_invite_uid, this.ext, this.apply_reason, buildUnknownFields());
        }

        public Builder apply_id(Long l) {
            this.apply_id = l;
            return this;
        }

        public Builder apply_reason(String str) {
            this.apply_reason = str;
            return this;
        }

        public Builder apply_status(ApplyStatusCode applyStatusCode) {
            this.apply_status = applyStatusCode;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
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

        public Builder invite_user_id(Long l) {
            this.invite_user_id = l;
            return this;
        }

        public Builder modify_time(Long l) {
            this.modify_time = l;
            return this;
        }

        public Builder modify_user(Long l) {
            this.modify_user = l;
            return this;
        }

        public Builder sec_invite_uid(String str) {
            this.sec_invite_uid = str;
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
        builder.conv_short_id = this.conv_short_id;
        builder.conversation_type = this.conversation_type;
        builder.apply_status = this.apply_status;
        builder.apply_id = this.apply_id;
        builder.create_time = this.create_time;
        builder.modify_time = this.modify_time;
        builder.modify_user = this.modify_user;
        builder.sec_uid = this.sec_uid;
        builder.invite_user_id = this.invite_user_id;
        builder.sec_invite_uid = this.sec_invite_uid;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.apply_reason = this.apply_reason;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode12 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode13 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode12 + iHashCode) * 37;
            Long l2 = this.conv_short_id;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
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
            ApplyStatusCode applyStatusCode = this.apply_status;
            if (applyStatusCode != null) {
                iHashCode4 = applyStatusCode.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.apply_id;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Long l4 = this.create_time;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l5 = this.modify_time;
            if (l5 != null) {
                iHashCode7 = l5.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Long l6 = this.modify_user;
            if (l6 != null) {
                iHashCode8 = l6.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            String str = this.sec_uid;
            if (str != null) {
                iHashCode9 = str.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Long l7 = this.invite_user_id;
            if (l7 != null) {
                iHashCode10 = l7.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            String str2 = this.sec_invite_uid;
            if (str2 != null) {
                iHashCode11 = str2.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int iHashCode14 = (((i11 + iHashCode11) * 37) + this.ext.hashCode()) * 37;
            String str3 = this.apply_reason;
            if (str3 != null) {
                iHashCode13 = str3.hashCode();
            }
            int i12 = iHashCode14 + iHashCode13;
            this.hashCode = i12;
            return i12;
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
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.apply_status != null) {
            sb.append(", apply_status=");
            sb.append(this.apply_status);
        }
        if (this.apply_id != null) {
            sb.append(", apply_id=");
            sb.append(this.apply_id);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.modify_time != null) {
            sb.append(", modify_time=");
            sb.append(this.modify_time);
        }
        if (this.modify_user != null) {
            sb.append(", modify_user=");
            sb.append(this.modify_user);
        }
        if (this.sec_uid != null) {
            sb.append(", sec_uid=");
            sb.append(this.sec_uid);
        }
        if (this.invite_user_id != null) {
            sb.append(", invite_user_id=");
            sb.append(this.invite_user_id);
        }
        if (this.sec_invite_uid != null) {
            sb.append(", sec_invite_uid=");
            sb.append(this.sec_invite_uid);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.apply_reason != null) {
            sb.append(", apply_reason=");
            sb.append(this.apply_reason);
        }
        sb.replace(0, 2, "ConversationApplyInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationApplyInfo)) {
            return false;
        }
        ConversationApplyInfo conversationApplyInfo = (ConversationApplyInfo) obj;
        if (unknownFields().equals(conversationApplyInfo.unknownFields()) && Internal.equals(this.user_id, conversationApplyInfo.user_id) && Internal.equals(this.conv_short_id, conversationApplyInfo.conv_short_id) && Internal.equals(this.conversation_type, conversationApplyInfo.conversation_type) && Internal.equals(this.apply_status, conversationApplyInfo.apply_status) && Internal.equals(this.apply_id, conversationApplyInfo.apply_id) && Internal.equals(this.create_time, conversationApplyInfo.create_time) && Internal.equals(this.modify_time, conversationApplyInfo.modify_time) && Internal.equals(this.modify_user, conversationApplyInfo.modify_user) && Internal.equals(this.sec_uid, conversationApplyInfo.sec_uid) && Internal.equals(this.invite_user_id, conversationApplyInfo.invite_user_id) && Internal.equals(this.sec_invite_uid, conversationApplyInfo.sec_invite_uid) && this.ext.equals(conversationApplyInfo.ext) && Internal.equals(this.apply_reason, conversationApplyInfo.apply_reason)) {
            return true;
        }
        return false;
    }

    public ConversationApplyInfo(Long l, Long l2, Integer num, ApplyStatusCode applyStatusCode, Long l3, Long l4, Long l5, Long l6, String str, Long l7, String str2, Map<String, String> map, String str3) {
        this(l, l2, num, applyStatusCode, l3, l4, l5, l6, str, l7, str2, map, str3, ByteString.EMPTY);
    }

    public ConversationApplyInfo(Long l, Long l2, Integer num, ApplyStatusCode applyStatusCode, Long l3, Long l4, Long l5, Long l6, String str, Long l7, String str2, Map<String, String> map, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.conv_short_id = l2;
        this.conversation_type = num;
        this.apply_status = applyStatusCode;
        this.apply_id = l3;
        this.create_time = l4;
        this.modify_time = l5;
        this.modify_user = l6;
        this.sec_uid = str;
        this.invite_user_id = l7;
        this.sec_invite_uid = str2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.apply_reason = str3;
    }
}
