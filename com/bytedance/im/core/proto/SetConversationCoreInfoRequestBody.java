package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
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
public final class SetConversationCoreInfoRequestBody extends Message<SetConversationCoreInfoRequestBody, Builder> {
    public static final ProtoAdapter<SetConversationCoreInfoRequestBody> ADAPTER = new ProtoAdapter_SetConversationCoreInfoRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Boolean DEFAULT_IS_AUDIT_QUESTION_SET;
    public static final Boolean DEFAULT_IS_DESC_SET;
    public static final Boolean DEFAULT_IS_ICON_SET;
    public static final Boolean DEFAULT_IS_NAME_SET;
    public static final Boolean DEFAULT_IS_NOTICE_SET;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 31)
    public final String audit_question;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_BRAKE)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 32)
    public final Boolean is_audit_question_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_desc_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_icon_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_name_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_notice_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String notice;

    public static final class ProtoAdapter_SetConversationCoreInfoRequestBody extends ProtoAdapter<SetConversationCoreInfoRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_SetConversationCoreInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetConversationCoreInfoRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationCoreInfoRequestBody redact(SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBody) {
            Builder builderNewBuilder = setConversationCoreInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, setConversationCoreInfoRequestBody.conversation_id) + ProtoAdapter.INT64.encodedSizeWithTag(2, setConversationCoreInfoRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, setConversationCoreInfoRequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(4, setConversationCoreInfoRequestBody.name) + protoAdapter.encodedSizeWithTag(5, setConversationCoreInfoRequestBody.desc) + protoAdapter.encodedSizeWithTag(6, setConversationCoreInfoRequestBody.icon) + protoAdapter.encodedSizeWithTag(7, setConversationCoreInfoRequestBody.notice);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(8, setConversationCoreInfoRequestBody.is_name_set) + protoAdapter2.encodedSizeWithTag(9, setConversationCoreInfoRequestBody.is_desc_set) + protoAdapter2.encodedSizeWithTag(10, setConversationCoreInfoRequestBody.is_icon_set) + protoAdapter2.encodedSizeWithTag(11, setConversationCoreInfoRequestBody.is_notice_set) + this.ext.encodedSizeWithTag(12, setConversationCoreInfoRequestBody.ext) + this.biz_ext.encodedSizeWithTag(23, setConversationCoreInfoRequestBody.biz_ext) + protoAdapter.encodedSizeWithTag(31, setConversationCoreInfoRequestBody.audit_question) + protoAdapter2.encodedSizeWithTag(32, setConversationCoreInfoRequestBody.is_audit_question_set) + setConversationCoreInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationCoreInfoRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 23) {
                        if (iNextTag != 31) {
                            if (iNextTag != 32) {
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
                                        builder.name(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 5:
                                        builder.desc(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 6:
                                        builder.icon(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 7:
                                        builder.notice(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 8:
                                        builder.is_name_set(ProtoAdapter.BOOL.decode(protoReader));
                                        break;
                                    case 9:
                                        builder.is_desc_set(ProtoAdapter.BOOL.decode(protoReader));
                                        break;
                                    case 10:
                                        builder.is_icon_set(ProtoAdapter.BOOL.decode(protoReader));
                                        break;
                                    case 11:
                                        builder.is_notice_set(ProtoAdapter.BOOL.decode(protoReader));
                                        break;
                                    case 12:
                                        builder.ext.putAll(this.ext.decode(protoReader));
                                        break;
                                    default:
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        break;
                                }
                            } else {
                                builder.is_audit_question_set(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.audit_question(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, setConversationCoreInfoRequestBody.conversation_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, setConversationCoreInfoRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, setConversationCoreInfoRequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, setConversationCoreInfoRequestBody.name);
            protoAdapter.encodeWithTag(protoWriter, 5, setConversationCoreInfoRequestBody.desc);
            protoAdapter.encodeWithTag(protoWriter, 6, setConversationCoreInfoRequestBody.icon);
            protoAdapter.encodeWithTag(protoWriter, 7, setConversationCoreInfoRequestBody.notice);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 8, setConversationCoreInfoRequestBody.is_name_set);
            protoAdapter2.encodeWithTag(protoWriter, 9, setConversationCoreInfoRequestBody.is_desc_set);
            protoAdapter2.encodeWithTag(protoWriter, 10, setConversationCoreInfoRequestBody.is_icon_set);
            protoAdapter2.encodeWithTag(protoWriter, 11, setConversationCoreInfoRequestBody.is_notice_set);
            this.ext.encodeWithTag(protoWriter, 12, setConversationCoreInfoRequestBody.ext);
            this.biz_ext.encodeWithTag(protoWriter, 23, setConversationCoreInfoRequestBody.biz_ext);
            protoAdapter.encodeWithTag(protoWriter, 31, setConversationCoreInfoRequestBody.audit_question);
            protoAdapter2.encodeWithTag(protoWriter, 32, setConversationCoreInfoRequestBody.is_audit_question_set);
            protoWriter.writeBytes(setConversationCoreInfoRequestBody.unknownFields());
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_IS_NAME_SET = bool;
        DEFAULT_IS_DESC_SET = bool;
        DEFAULT_IS_ICON_SET = bool;
        DEFAULT_IS_NOTICE_SET = bool;
        DEFAULT_IS_AUDIT_QUESTION_SET = bool;
    }

    public static final class Builder extends Message.Builder<SetConversationCoreInfoRequestBody, Builder> {
        public String audit_question;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public String desc;
        public String icon;
        public Boolean is_audit_question_set;
        public Boolean is_desc_set;
        public Boolean is_icon_set;
        public Boolean is_name_set;
        public Boolean is_notice_set;
        public String name;
        public String notice;
        public Map<String, String> ext = Internal.newMutableMap();
        public Map<String, String> biz_ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public SetConversationCoreInfoRequestBody build() {
            return new SetConversationCoreInfoRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.name, this.desc, this.icon, this.notice, this.is_name_set, this.is_desc_set, this.is_icon_set, this.is_notice_set, this.ext, this.biz_ext, this.audit_question, this.is_audit_question_set, buildUnknownFields());
        }

        public Builder audit_question(String str) {
            this.audit_question = str;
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

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder is_audit_question_set(Boolean bool) {
            this.is_audit_question_set = bool;
            return this;
        }

        public Builder is_desc_set(Boolean bool) {
            this.is_desc_set = bool;
            return this;
        }

        public Builder is_icon_set(Boolean bool) {
            this.is_icon_set = bool;
            return this;
        }

        public Builder is_name_set(Boolean bool) {
            this.is_name_set = bool;
            return this;
        }

        public Builder is_notice_set(Boolean bool) {
            this.is_notice_set = bool;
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

        public Builder biz_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.biz_ext = map;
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
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.name = this.name;
        builder.desc = this.desc;
        builder.icon = this.icon;
        builder.notice = this.notice;
        builder.is_name_set = this.is_name_set;
        builder.is_desc_set = this.is_desc_set;
        builder.is_icon_set = this.is_icon_set;
        builder.is_notice_set = this.is_notice_set;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.audit_question = this.audit_question;
        builder.is_audit_question_set = this.is_audit_question_set;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode13 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode14 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode13 + iHashCode) * 37;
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
            String str2 = this.name;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str3 = this.desc;
            if (str3 != null) {
                iHashCode5 = str3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str4 = this.icon;
            if (str4 != null) {
                iHashCode6 = str4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str5 = this.notice;
            if (str5 != null) {
                iHashCode7 = str5.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Boolean bool = this.is_name_set;
            if (bool != null) {
                iHashCode8 = bool.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Boolean bool2 = this.is_desc_set;
            if (bool2 != null) {
                iHashCode9 = bool2.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Boolean bool3 = this.is_icon_set;
            if (bool3 != null) {
                iHashCode10 = bool3.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            Boolean bool4 = this.is_notice_set;
            if (bool4 != null) {
                iHashCode11 = bool4.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int iHashCode15 = (((((i11 + iHashCode11) * 37) + this.ext.hashCode()) * 37) + this.biz_ext.hashCode()) * 37;
            String str6 = this.audit_question;
            if (str6 != null) {
                iHashCode12 = str6.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (iHashCode15 + iHashCode12) * 37;
            Boolean bool5 = this.is_audit_question_set;
            if (bool5 != null) {
                iHashCode14 = bool5.hashCode();
            }
            int i13 = i12 + iHashCode14;
            this.hashCode = i13;
            return i13;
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
        if (this.notice != null) {
            sb.append(", notice=");
            sb.append(this.notice);
        }
        if (this.is_name_set != null) {
            sb.append(", is_name_set=");
            sb.append(this.is_name_set);
        }
        if (this.is_desc_set != null) {
            sb.append(", is_desc_set=");
            sb.append(this.is_desc_set);
        }
        if (this.is_icon_set != null) {
            sb.append(", is_icon_set=");
            sb.append(this.is_icon_set);
        }
        if (this.is_notice_set != null) {
            sb.append(", is_notice_set=");
            sb.append(this.is_notice_set);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        if (this.audit_question != null) {
            sb.append(", audit_question=");
            sb.append(this.audit_question);
        }
        if (this.is_audit_question_set != null) {
            sb.append(", is_audit_question_set=");
            sb.append(this.is_audit_question_set);
        }
        sb.replace(0, 2, "SetConversationCoreInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetConversationCoreInfoRequestBody)) {
            return false;
        }
        SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBody = (SetConversationCoreInfoRequestBody) obj;
        if (unknownFields().equals(setConversationCoreInfoRequestBody.unknownFields()) && Internal.equals(this.conversation_id, setConversationCoreInfoRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, setConversationCoreInfoRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, setConversationCoreInfoRequestBody.conversation_type) && Internal.equals(this.name, setConversationCoreInfoRequestBody.name) && Internal.equals(this.desc, setConversationCoreInfoRequestBody.desc) && Internal.equals(this.icon, setConversationCoreInfoRequestBody.icon) && Internal.equals(this.notice, setConversationCoreInfoRequestBody.notice) && Internal.equals(this.is_name_set, setConversationCoreInfoRequestBody.is_name_set) && Internal.equals(this.is_desc_set, setConversationCoreInfoRequestBody.is_desc_set) && Internal.equals(this.is_icon_set, setConversationCoreInfoRequestBody.is_icon_set) && Internal.equals(this.is_notice_set, setConversationCoreInfoRequestBody.is_notice_set) && this.ext.equals(setConversationCoreInfoRequestBody.ext) && this.biz_ext.equals(setConversationCoreInfoRequestBody.biz_ext) && Internal.equals(this.audit_question, setConversationCoreInfoRequestBody.audit_question) && Internal.equals(this.is_audit_question_set, setConversationCoreInfoRequestBody.is_audit_question_set)) {
            return true;
        }
        return false;
    }

    public SetConversationCoreInfoRequestBody(String str, Long l, Integer num, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Map<String, String> map, Map<String, String> map2, String str6, Boolean bool5) {
        this(str, l, num, str2, str3, str4, str5, bool, bool2, bool3, bool4, map, map2, str6, bool5, ByteString.EMPTY);
    }

    public SetConversationCoreInfoRequestBody(String str, Long l, Integer num, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Map<String, String> map, Map<String, String> map2, String str6, Boolean bool5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.name = str2;
        this.desc = str3;
        this.icon = str4;
        this.notice = str5;
        this.is_name_set = bool;
        this.is_desc_set = bool2;
        this.is_icon_set = bool3;
        this.is_notice_set = bool4;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map2);
        this.audit_question = str6;
        this.is_audit_question_set = bool5;
    }
}
