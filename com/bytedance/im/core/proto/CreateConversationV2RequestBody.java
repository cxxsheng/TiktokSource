package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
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
public final class CreateConversationV2RequestBody extends Message<CreateConversationV2RequestBody, Builder> {
    public static final ProtoAdapter<CreateConversationV2RequestBody> ADAPTER = new ProtoAdapter_CreateConversationV2RequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Boolean DEFAULT_IS_SUPER_LARGE_GROUP;
    public static final Boolean DEFAULT_PERSISTENT;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String idempotent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_super_large_group;

    @WireField(adapter = "com.bytedance.im.core.proto.MemberParam#ADAPTER", tag = 18)
    public final MemberParam member_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String notice;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> participants;

    @WireField(adapter = "com.bytedance.im.core.proto.ParticipantWithProperty#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<ParticipantWithProperty> participants_obj;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean persistent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String unuse_field1;

    public static final class ProtoAdapter_CreateConversationV2RequestBody extends ProtoAdapter<CreateConversationV2RequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_CreateConversationV2RequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CreateConversationV2RequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CreateConversationV2RequestBody redact(CreateConversationV2RequestBody createConversationV2RequestBody) {
            Builder builderNewBuilder = createConversationV2RequestBody.newBuilder();
            MemberParam memberParam = builderNewBuilder.member_param;
            if (memberParam != null) {
                builderNewBuilder.member_param = MemberParam.ADAPTER.redact(memberParam);
            }
            Internal.redactElements(builderNewBuilder.participants_obj, ParticipantWithProperty.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CreateConversationV2RequestBody createConversationV2RequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, createConversationV2RequestBody.conversation_type) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, createConversationV2RequestBody.participants);
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, createConversationV2RequestBody.persistent);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, createConversationV2RequestBody.idempotent_id) + protoAdapter2.encodedSizeWithTag(6, createConversationV2RequestBody.name) + protoAdapter2.encodedSizeWithTag(7, createConversationV2RequestBody.avatar_url) + protoAdapter2.encodedSizeWithTag(8, createConversationV2RequestBody.description) + protoAdapter.encodedSizeWithTag(9, createConversationV2RequestBody.is_super_large_group) + protoAdapter2.encodedSizeWithTag(15, createConversationV2RequestBody.notice) + this.biz_ext.encodedSizeWithTag(11, createConversationV2RequestBody.biz_ext) + protoAdapter2.encodedSizeWithTag(12, createConversationV2RequestBody.unuse_field1) + this.ext.encodedSizeWithTag(13, createConversationV2RequestBody.ext) + MemberParam.ADAPTER.encodedSizeWithTag(18, createConversationV2RequestBody.member_param) + ParticipantWithProperty.ADAPTER.asRepeated().encodedSizeWithTag(20, createConversationV2RequestBody.participants_obj) + createConversationV2RequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CreateConversationV2RequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.participants.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.persistent(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.idempotent_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                        case 10:
                        case 14:
                        case 16:
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        case 19:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 6:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.avatar_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.description(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.is_super_large_group(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 11:
                            builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                            break;
                        case 12:
                            builder.unuse_field1(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 15:
                            builder.notice(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 18:
                            builder.member_param(MemberParam.ADAPTER.decode(protoReader));
                            break;
                        case 20:
                            builder.participants_obj.add(ParticipantWithProperty.ADAPTER.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CreateConversationV2RequestBody createConversationV2RequestBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, createConversationV2RequestBody.conversation_type);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, createConversationV2RequestBody.participants);
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 3, createConversationV2RequestBody.persistent);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, createConversationV2RequestBody.idempotent_id);
            protoAdapter2.encodeWithTag(protoWriter, 6, createConversationV2RequestBody.name);
            protoAdapter2.encodeWithTag(protoWriter, 7, createConversationV2RequestBody.avatar_url);
            protoAdapter2.encodeWithTag(protoWriter, 8, createConversationV2RequestBody.description);
            protoAdapter.encodeWithTag(protoWriter, 9, createConversationV2RequestBody.is_super_large_group);
            protoAdapter2.encodeWithTag(protoWriter, 15, createConversationV2RequestBody.notice);
            this.biz_ext.encodeWithTag(protoWriter, 11, createConversationV2RequestBody.biz_ext);
            protoAdapter2.encodeWithTag(protoWriter, 12, createConversationV2RequestBody.unuse_field1);
            this.ext.encodeWithTag(protoWriter, 13, createConversationV2RequestBody.ext);
            MemberParam.ADAPTER.encodeWithTag(protoWriter, 18, createConversationV2RequestBody.member_param);
            ParticipantWithProperty.ADAPTER.asRepeated().encodeWithTag(protoWriter, 20, createConversationV2RequestBody.participants_obj);
            protoWriter.writeBytes(createConversationV2RequestBody.unknownFields());
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_PERSISTENT = bool;
        DEFAULT_IS_SUPER_LARGE_GROUP = bool;
    }

    public static final class Builder extends Message.Builder<CreateConversationV2RequestBody, Builder> {
        public String avatar_url;
        public Integer conversation_type;
        public String description;
        public String idempotent_id;
        public Boolean is_super_large_group;
        public MemberParam member_param;
        public String name;
        public String notice;
        public Boolean persistent;
        public String unuse_field1;
        public List<Long> participants = Internal.newMutableList();
        public Map<String, String> biz_ext = Internal.newMutableMap();
        public Map<String, String> ext = Internal.newMutableMap();
        public List<ParticipantWithProperty> participants_obj = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CreateConversationV2RequestBody build() {
            return new CreateConversationV2RequestBody(this.conversation_type, this.participants, this.persistent, this.idempotent_id, this.name, this.avatar_url, this.description, this.is_super_large_group, this.notice, this.biz_ext, this.unuse_field1, this.ext, this.member_param, this.participants_obj, buildUnknownFields());
        }

        public Builder avatar_url(String str) {
            this.avatar_url = str;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder idempotent_id(String str) {
            this.idempotent_id = str;
            return this;
        }

        public Builder is_super_large_group(Boolean bool) {
            this.is_super_large_group = bool;
            return this;
        }

        public Builder member_param(MemberParam memberParam) {
            this.member_param = memberParam;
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

        public Builder persistent(Boolean bool) {
            this.persistent = bool;
            return this;
        }

        public Builder unuse_field1(String str) {
            this.unuse_field1 = str;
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

        public Builder participants(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.participants = list;
            return this;
        }

        public Builder participants_obj(List<ParticipantWithProperty> list) {
            Internal.checkElementsNotNull(list);
            this.participants_obj = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_type = this.conversation_type;
        builder.participants = Internal.copyOf("participants", this.participants);
        builder.persistent = this.persistent;
        builder.idempotent_id = this.idempotent_id;
        builder.name = this.name;
        builder.avatar_url = this.avatar_url;
        builder.description = this.description;
        builder.is_super_large_group = this.is_super_large_group;
        builder.notice = this.notice;
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.unuse_field1 = this.unuse_field1;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.member_param = this.member_param;
        builder.participants_obj = Internal.copyOf("participants_obj", this.participants_obj);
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode10 = unknownFields().hashCode() * 37;
            Integer num = this.conversation_type;
            int iHashCode11 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode12 = (((iHashCode10 + iHashCode) * 37) + this.participants.hashCode()) * 37;
            Boolean bool = this.persistent;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode12 + iHashCode2) * 37;
            String str = this.idempotent_id;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            String str2 = this.name;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            String str3 = this.avatar_url;
            if (str3 != null) {
                iHashCode5 = str3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            String str4 = this.description;
            if (str4 != null) {
                iHashCode6 = str4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            Boolean bool2 = this.is_super_large_group;
            if (bool2 != null) {
                iHashCode7 = bool2.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (i6 + iHashCode7) * 37;
            String str5 = this.notice;
            if (str5 != null) {
                iHashCode8 = str5.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int iHashCode13 = (((i7 + iHashCode8) * 37) + this.biz_ext.hashCode()) * 37;
            String str6 = this.unuse_field1;
            if (str6 != null) {
                iHashCode9 = str6.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int iHashCode14 = (((iHashCode13 + iHashCode9) * 37) + this.ext.hashCode()) * 37;
            MemberParam memberParam = this.member_param;
            if (memberParam != null) {
                iHashCode11 = memberParam.hashCode();
            }
            int iHashCode15 = ((iHashCode14 + iHashCode11) * 37) + this.participants_obj.hashCode();
            this.hashCode = iHashCode15;
            return iHashCode15;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (!this.participants.isEmpty()) {
            sb.append(", participants=");
            sb.append(this.participants);
        }
        if (this.persistent != null) {
            sb.append(", persistent=");
            sb.append(this.persistent);
        }
        if (this.idempotent_id != null) {
            sb.append(", idempotent_id=");
            sb.append(this.idempotent_id);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.avatar_url != null) {
            sb.append(", avatar_url=");
            sb.append(this.avatar_url);
        }
        if (this.description != null) {
            sb.append(", description=");
            sb.append(this.description);
        }
        if (this.is_super_large_group != null) {
            sb.append(", is_super_large_group=");
            sb.append(this.is_super_large_group);
        }
        if (this.notice != null) {
            sb.append(", notice=");
            sb.append(this.notice);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        if (this.unuse_field1 != null) {
            sb.append(", unuse_field1=");
            sb.append(this.unuse_field1);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.member_param != null) {
            sb.append(", member_param=");
            sb.append(this.member_param);
        }
        if (!this.participants_obj.isEmpty()) {
            sb.append(", participants_obj=");
            sb.append(this.participants_obj);
        }
        sb.replace(0, 2, "CreateConversationV2RequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateConversationV2RequestBody)) {
            return false;
        }
        CreateConversationV2RequestBody createConversationV2RequestBody = (CreateConversationV2RequestBody) obj;
        if (unknownFields().equals(createConversationV2RequestBody.unknownFields()) && Internal.equals(this.conversation_type, createConversationV2RequestBody.conversation_type) && this.participants.equals(createConversationV2RequestBody.participants) && Internal.equals(this.persistent, createConversationV2RequestBody.persistent) && Internal.equals(this.idempotent_id, createConversationV2RequestBody.idempotent_id) && Internal.equals(this.name, createConversationV2RequestBody.name) && Internal.equals(this.avatar_url, createConversationV2RequestBody.avatar_url) && Internal.equals(this.description, createConversationV2RequestBody.description) && Internal.equals(this.is_super_large_group, createConversationV2RequestBody.is_super_large_group) && Internal.equals(this.notice, createConversationV2RequestBody.notice) && this.biz_ext.equals(createConversationV2RequestBody.biz_ext) && Internal.equals(this.unuse_field1, createConversationV2RequestBody.unuse_field1) && this.ext.equals(createConversationV2RequestBody.ext) && Internal.equals(this.member_param, createConversationV2RequestBody.member_param) && this.participants_obj.equals(createConversationV2RequestBody.participants_obj)) {
            return true;
        }
        return false;
    }

    public CreateConversationV2RequestBody(Integer num, List<Long> list, Boolean bool, String str, String str2, String str3, String str4, Boolean bool2, String str5, Map<String, String> map, String str6, Map<String, String> map2, MemberParam memberParam, List<ParticipantWithProperty> list2) {
        this(num, list, bool, str, str2, str3, str4, bool2, str5, map, str6, map2, memberParam, list2, ByteString.EMPTY);
    }

    public CreateConversationV2RequestBody(Integer num, List<Long> list, Boolean bool, String str, String str2, String str3, String str4, Boolean bool2, String str5, Map<String, String> map, String str6, Map<String, String> map2, MemberParam memberParam, List<ParticipantWithProperty> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_type = num;
        this.participants = Internal.immutableCopyOf("participants", list);
        this.persistent = bool;
        this.idempotent_id = str;
        this.name = str2;
        this.avatar_url = str3;
        this.description = str4;
        this.is_super_large_group = bool2;
        this.notice = str5;
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map);
        this.unuse_field1 = str6;
        this.ext = Internal.immutableCopyOf("ext", map2);
        this.member_param = memberParam;
        this.participants_obj = Internal.immutableCopyOf("participants_obj", list2);
    }
}
