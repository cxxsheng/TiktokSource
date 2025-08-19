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
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UpdateConversationParticipantRequestBody extends Message<UpdateConversationParticipantRequestBody, Builder> {
    public static final MarkAction DEFAULT_ACTION;
    public static final Boolean DEFAULT_IS_ALIAS_SET;
    public static final Boolean DEFAULT_IS_AVATAR_URL_SET;
    public static final Boolean DEFAULT_ONLY_UPDATE_MASS_MEMBER_INFO;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MarkAction#ADAPTER", tag = 13)
    public final MarkAction action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String alias;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_alias_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_avatar_url_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 14)
    public final List<String> marks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean only_update_mass_member_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long user_id;
    public static final ProtoAdapter<UpdateConversationParticipantRequestBody> ADAPTER = new ProtoAdapter_UpdateConversationParticipantRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Integer DEFAULT_ROLE = 0;

    public static final class ProtoAdapter_UpdateConversationParticipantRequestBody extends ProtoAdapter<UpdateConversationParticipantRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_UpdateConversationParticipantRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateConversationParticipantRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationParticipantRequestBody redact(UpdateConversationParticipantRequestBody updateConversationParticipantRequestBody) {
            Builder builderNewBuilder = updateConversationParticipantRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateConversationParticipantRequestBody updateConversationParticipantRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, updateConversationParticipantRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, updateConversationParticipantRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, updateConversationParticipantRequestBody.conversation_type) + protoAdapter2.encodedSizeWithTag(4, updateConversationParticipantRequestBody.user_id) + protoAdapter3.encodedSizeWithTag(5, updateConversationParticipantRequestBody.role) + protoAdapter.encodedSizeWithTag(6, updateConversationParticipantRequestBody.alias);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(7, updateConversationParticipantRequestBody.is_alias_set) + protoAdapter4.encodedSizeWithTag(8, updateConversationParticipantRequestBody.only_update_mass_member_info) + this.ext.encodedSizeWithTag(9, updateConversationParticipantRequestBody.ext) + protoAdapter.encodedSizeWithTag(10, updateConversationParticipantRequestBody.avatar_url) + this.biz_ext.encodedSizeWithTag(11, updateConversationParticipantRequestBody.biz_ext) + protoAdapter4.encodedSizeWithTag(12, updateConversationParticipantRequestBody.is_avatar_url_set) + MarkAction.ADAPTER.encodedSizeWithTag(13, updateConversationParticipantRequestBody.action) + protoAdapter.asRepeated().encodedSizeWithTag(14, updateConversationParticipantRequestBody.marks) + updateConversationParticipantRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationParticipantRequestBody decode(ProtoReader protoReader) {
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
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.role(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.alias(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.is_alias_set(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.only_update_mass_member_info(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 10:
                            builder.avatar_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                            break;
                        case 12:
                            builder.is_avatar_url_set(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 13:
                            try {
                                builder.action(MarkAction.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.UpdateConversationParticipantRequestBody$ProtoAdapter_UpdateConversationParticipantRequestBody", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 14:
                            builder.marks.add(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UpdateConversationParticipantRequestBody updateConversationParticipantRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, updateConversationParticipantRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, updateConversationParticipantRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 3, updateConversationParticipantRequestBody.conversation_type);
            protoAdapter2.encodeWithTag(protoWriter, 4, updateConversationParticipantRequestBody.user_id);
            protoAdapter3.encodeWithTag(protoWriter, 5, updateConversationParticipantRequestBody.role);
            protoAdapter.encodeWithTag(protoWriter, 6, updateConversationParticipantRequestBody.alias);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            protoAdapter4.encodeWithTag(protoWriter, 7, updateConversationParticipantRequestBody.is_alias_set);
            protoAdapter4.encodeWithTag(protoWriter, 8, updateConversationParticipantRequestBody.only_update_mass_member_info);
            this.ext.encodeWithTag(protoWriter, 9, updateConversationParticipantRequestBody.ext);
            protoAdapter.encodeWithTag(protoWriter, 10, updateConversationParticipantRequestBody.avatar_url);
            this.biz_ext.encodeWithTag(protoWriter, 11, updateConversationParticipantRequestBody.biz_ext);
            protoAdapter4.encodeWithTag(protoWriter, 12, updateConversationParticipantRequestBody.is_avatar_url_set);
            MarkAction.ADAPTER.encodeWithTag(protoWriter, 13, updateConversationParticipantRequestBody.action);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 14, updateConversationParticipantRequestBody.marks);
            protoWriter.writeBytes(updateConversationParticipantRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateConversationParticipantRequestBody, Builder> {
        public MarkAction action;
        public String alias;
        public String avatar_url;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Boolean is_alias_set;
        public Boolean is_avatar_url_set;
        public Boolean only_update_mass_member_info;
        public Integer role;
        public Long user_id;
        public Map<String, String> ext = Internal.newMutableMap();
        public Map<String, String> biz_ext = Internal.newMutableMap();
        public List<String> marks = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public UpdateConversationParticipantRequestBody build() {
            return new UpdateConversationParticipantRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.user_id, this.role, this.alias, this.is_alias_set, this.only_update_mass_member_info, this.ext, this.avatar_url, this.biz_ext, this.is_avatar_url_set, this.action, this.marks, buildUnknownFields());
        }

        public Builder action(MarkAction markAction) {
            this.action = markAction;
            return this;
        }

        public Builder alias(String str) {
            this.alias = str;
            return this;
        }

        public Builder avatar_url(String str) {
            this.avatar_url = str;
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

        public Builder is_alias_set(Boolean bool) {
            this.is_alias_set = bool;
            return this;
        }

        public Builder is_avatar_url_set(Boolean bool) {
            this.is_avatar_url_set = bool;
            return this;
        }

        public Builder only_update_mass_member_info(Boolean bool) {
            this.only_update_mass_member_info = bool;
            return this;
        }

        public Builder role(Integer num) {
            this.role = num;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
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

        public Builder marks(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.marks = list;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_IS_ALIAS_SET = bool;
        DEFAULT_ONLY_UPDATE_MASS_MEMBER_INFO = bool;
        DEFAULT_IS_AVATAR_URL_SET = bool;
        DEFAULT_ACTION = MarkAction.ADD;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.user_id = this.user_id;
        builder.role = this.role;
        builder.alias = this.alias;
        builder.is_alias_set = this.is_alias_set;
        builder.only_update_mass_member_info = this.only_update_mass_member_info;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.avatar_url = this.avatar_url;
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.is_avatar_url_set = this.is_avatar_url_set;
        builder.action = this.action;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode11 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode12 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode11 + iHashCode) * 37;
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
            Long l2 = this.user_id;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num2 = this.role;
            if (num2 != null) {
                iHashCode5 = num2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str2 = this.alias;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Boolean bool = this.is_alias_set;
            if (bool != null) {
                iHashCode7 = bool.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Boolean bool2 = this.only_update_mass_member_info;
            if (bool2 != null) {
                iHashCode8 = bool2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int iHashCode13 = (((i8 + iHashCode8) * 37) + this.ext.hashCode()) * 37;
            String str3 = this.avatar_url;
            if (str3 != null) {
                iHashCode9 = str3.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int iHashCode14 = (((iHashCode13 + iHashCode9) * 37) + this.biz_ext.hashCode()) * 37;
            Boolean bool3 = this.is_avatar_url_set;
            if (bool3 != null) {
                iHashCode10 = bool3.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i9 = (iHashCode14 + iHashCode10) * 37;
            MarkAction markAction = this.action;
            if (markAction != null) {
                iHashCode12 = markAction.hashCode();
            }
            int iHashCode15 = ((i9 + iHashCode12) * 37) + this.marks.hashCode();
            this.hashCode = iHashCode15;
            return iHashCode15;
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
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.role != null) {
            sb.append(", role=");
            sb.append(this.role);
        }
        if (this.alias != null) {
            sb.append(", alias=");
            sb.append(this.alias);
        }
        if (this.is_alias_set != null) {
            sb.append(", is_alias_set=");
            sb.append(this.is_alias_set);
        }
        if (this.only_update_mass_member_info != null) {
            sb.append(", only_update_mass_member_info=");
            sb.append(this.only_update_mass_member_info);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.avatar_url != null) {
            sb.append(", avatar_url=");
            sb.append(this.avatar_url);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        if (this.is_avatar_url_set != null) {
            sb.append(", is_avatar_url_set=");
            sb.append(this.is_avatar_url_set);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (!this.marks.isEmpty()) {
            sb.append(", marks=");
            sb.append(this.marks);
        }
        sb.replace(0, 2, "UpdateConversationParticipantRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateConversationParticipantRequestBody)) {
            return false;
        }
        UpdateConversationParticipantRequestBody updateConversationParticipantRequestBody = (UpdateConversationParticipantRequestBody) obj;
        if (unknownFields().equals(updateConversationParticipantRequestBody.unknownFields()) && Internal.equals(this.conversation_id, updateConversationParticipantRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, updateConversationParticipantRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, updateConversationParticipantRequestBody.conversation_type) && Internal.equals(this.user_id, updateConversationParticipantRequestBody.user_id) && Internal.equals(this.role, updateConversationParticipantRequestBody.role) && Internal.equals(this.alias, updateConversationParticipantRequestBody.alias) && Internal.equals(this.is_alias_set, updateConversationParticipantRequestBody.is_alias_set) && Internal.equals(this.only_update_mass_member_info, updateConversationParticipantRequestBody.only_update_mass_member_info) && this.ext.equals(updateConversationParticipantRequestBody.ext) && Internal.equals(this.avatar_url, updateConversationParticipantRequestBody.avatar_url) && this.biz_ext.equals(updateConversationParticipantRequestBody.biz_ext) && Internal.equals(this.is_avatar_url_set, updateConversationParticipantRequestBody.is_avatar_url_set) && Internal.equals(this.action, updateConversationParticipantRequestBody.action) && this.marks.equals(updateConversationParticipantRequestBody.marks)) {
            return true;
        }
        return false;
    }

    public UpdateConversationParticipantRequestBody(String str, Long l, Integer num, Long l2, Integer num2, String str2, Boolean bool, Boolean bool2, Map<String, String> map, String str3, Map<String, String> map2, Boolean bool3, MarkAction markAction, List<String> list) {
        this(str, l, num, l2, num2, str2, bool, bool2, map, str3, map2, bool3, markAction, list, ByteString.EMPTY);
    }

    public UpdateConversationParticipantRequestBody(String str, Long l, Integer num, Long l2, Integer num2, String str2, Boolean bool, Boolean bool2, Map<String, String> map, String str3, Map<String, String> map2, Boolean bool3, MarkAction markAction, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.user_id = l2;
        this.role = num2;
        this.alias = str2;
        this.is_alias_set = bool;
        this.only_update_mass_member_info = bool2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.avatar_url = str3;
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map2);
        this.is_avatar_url_set = bool3;
        this.action = markAction;
        this.marks = Internal.immutableCopyOf("marks", list);
    }
}
