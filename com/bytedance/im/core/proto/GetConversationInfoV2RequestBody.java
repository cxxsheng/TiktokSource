package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetConversationInfoV2RequestBody extends Message<GetConversationInfoV2RequestBody, Builder> {
    public static final ProtoAdapter<GetConversationInfoV2RequestBody> ADAPTER = new ProtoAdapter_GetConversationInfoV2RequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Boolean DEFAULT_NEED_COREINFO_RELATED;
    public static final Boolean DEFAULT_NEED_LAST_CONVINDEXV2;
    public static final Boolean DEFAULT_NEED_SETTINGINFO_RELATED;
    public static final Boolean DEFAULT_NEED_USERINFO_RELATED;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MemberParam#ADAPTER", tag = 9)
    public final MemberParam member_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean need_coreinfo_related;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean need_last_convindexV2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean need_settinginfo_related;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean need_userinfo_related;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 6)
    public final List<Long> user_ids;

    public static final class ProtoAdapter_GetConversationInfoV2RequestBody extends ProtoAdapter<GetConversationInfoV2RequestBody> {
        public ProtoAdapter_GetConversationInfoV2RequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationInfoV2RequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationInfoV2RequestBody redact(GetConversationInfoV2RequestBody getConversationInfoV2RequestBody) {
            Builder builderNewBuilder = getConversationInfoV2RequestBody.newBuilder();
            MemberParam memberParam = builderNewBuilder.member_param;
            if (memberParam != null) {
                builderNewBuilder.member_param = MemberParam.ADAPTER.redact(memberParam);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationInfoV2RequestBody getConversationInfoV2RequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, getConversationInfoV2RequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getConversationInfoV2RequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, getConversationInfoV2RequestBody.conversation_type);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, getConversationInfoV2RequestBody.need_coreinfo_related) + protoAdapter2.encodedSizeWithTag(5, getConversationInfoV2RequestBody.need_userinfo_related) + protoAdapter.asRepeated().encodedSizeWithTag(6, getConversationInfoV2RequestBody.user_ids) + protoAdapter2.encodedSizeWithTag(7, getConversationInfoV2RequestBody.need_settinginfo_related) + protoAdapter2.encodedSizeWithTag(8, getConversationInfoV2RequestBody.need_last_convindexV2) + MemberParam.ADAPTER.encodedSizeWithTag(9, getConversationInfoV2RequestBody.member_param) + getConversationInfoV2RequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationInfoV2RequestBody decode(ProtoReader protoReader) {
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
                            builder.need_coreinfo_related(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.need_userinfo_related(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.user_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.need_settinginfo_related(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.need_last_convindexV2(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.member_param(MemberParam.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetConversationInfoV2RequestBody getConversationInfoV2RequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getConversationInfoV2RequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, getConversationInfoV2RequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getConversationInfoV2RequestBody.conversation_type);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 4, getConversationInfoV2RequestBody.need_coreinfo_related);
            protoAdapter2.encodeWithTag(protoWriter, 5, getConversationInfoV2RequestBody.need_userinfo_related);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, getConversationInfoV2RequestBody.user_ids);
            protoAdapter2.encodeWithTag(protoWriter, 7, getConversationInfoV2RequestBody.need_settinginfo_related);
            protoAdapter2.encodeWithTag(protoWriter, 8, getConversationInfoV2RequestBody.need_last_convindexV2);
            MemberParam.ADAPTER.encodeWithTag(protoWriter, 9, getConversationInfoV2RequestBody.member_param);
            protoWriter.writeBytes(getConversationInfoV2RequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationInfoV2RequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public MemberParam member_param;
        public Boolean need_coreinfo_related;
        public Boolean need_last_convindexV2;
        public Boolean need_settinginfo_related;
        public Boolean need_userinfo_related;
        public List<Long> user_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationInfoV2RequestBody build() {
            return new GetConversationInfoV2RequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.need_coreinfo_related, this.need_userinfo_related, this.user_ids, this.need_settinginfo_related, this.need_last_convindexV2, this.member_param, buildUnknownFields());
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

        public Builder member_param(MemberParam memberParam) {
            this.member_param = memberParam;
            return this;
        }

        public Builder need_coreinfo_related(Boolean bool) {
            this.need_coreinfo_related = bool;
            return this;
        }

        public Builder need_last_convindexV2(Boolean bool) {
            this.need_last_convindexV2 = bool;
            return this;
        }

        public Builder need_settinginfo_related(Boolean bool) {
            this.need_settinginfo_related = bool;
            return this;
        }

        public Builder need_userinfo_related(Boolean bool) {
            this.need_userinfo_related = bool;
            return this;
        }

        public Builder user_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_ids = list;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_NEED_COREINFO_RELATED = bool;
        DEFAULT_NEED_USERINFO_RELATED = bool;
        DEFAULT_NEED_SETTINGINFO_RELATED = bool;
        DEFAULT_NEED_LAST_CONVINDEXV2 = bool;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.need_coreinfo_related = this.need_coreinfo_related;
        builder.need_userinfo_related = this.need_userinfo_related;
        builder.user_ids = Internal.copyOf("user_ids", this.user_ids);
        builder.need_settinginfo_related = this.need_settinginfo_related;
        builder.need_last_convindexV2 = this.need_last_convindexV2;
        builder.member_param = this.member_param;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode8 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode9 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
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
            Boolean bool = this.need_coreinfo_related;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Boolean bool2 = this.need_userinfo_related;
            if (bool2 != null) {
                iHashCode5 = bool2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int iHashCode10 = (((i5 + iHashCode5) * 37) + this.user_ids.hashCode()) * 37;
            Boolean bool3 = this.need_settinginfo_related;
            if (bool3 != null) {
                iHashCode6 = bool3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (iHashCode10 + iHashCode6) * 37;
            Boolean bool4 = this.need_last_convindexV2;
            if (bool4 != null) {
                iHashCode7 = bool4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (i6 + iHashCode7) * 37;
            MemberParam memberParam = this.member_param;
            if (memberParam != null) {
                iHashCode9 = memberParam.hashCode();
            }
            int i8 = i7 + iHashCode9;
            this.hashCode = i8;
            return i8;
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
        if (this.need_coreinfo_related != null) {
            sb.append(", need_coreinfo_related=");
            sb.append(this.need_coreinfo_related);
        }
        if (this.need_userinfo_related != null) {
            sb.append(", need_userinfo_related=");
            sb.append(this.need_userinfo_related);
        }
        if (!this.user_ids.isEmpty()) {
            sb.append(", user_ids=");
            sb.append(this.user_ids);
        }
        if (this.need_settinginfo_related != null) {
            sb.append(", need_settinginfo_related=");
            sb.append(this.need_settinginfo_related);
        }
        if (this.need_last_convindexV2 != null) {
            sb.append(", need_last_convindexV2=");
            sb.append(this.need_last_convindexV2);
        }
        if (this.member_param != null) {
            sb.append(", member_param=");
            sb.append(this.member_param);
        }
        sb.replace(0, 2, "GetConversationInfoV2RequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationInfoV2RequestBody)) {
            return false;
        }
        GetConversationInfoV2RequestBody getConversationInfoV2RequestBody = (GetConversationInfoV2RequestBody) obj;
        if (unknownFields().equals(getConversationInfoV2RequestBody.unknownFields()) && Internal.equals(this.conversation_id, getConversationInfoV2RequestBody.conversation_id) && Internal.equals(this.conversation_short_id, getConversationInfoV2RequestBody.conversation_short_id) && Internal.equals(this.conversation_type, getConversationInfoV2RequestBody.conversation_type) && Internal.equals(this.need_coreinfo_related, getConversationInfoV2RequestBody.need_coreinfo_related) && Internal.equals(this.need_userinfo_related, getConversationInfoV2RequestBody.need_userinfo_related) && this.user_ids.equals(getConversationInfoV2RequestBody.user_ids) && Internal.equals(this.need_settinginfo_related, getConversationInfoV2RequestBody.need_settinginfo_related) && Internal.equals(this.need_last_convindexV2, getConversationInfoV2RequestBody.need_last_convindexV2) && Internal.equals(this.member_param, getConversationInfoV2RequestBody.member_param)) {
            return true;
        }
        return false;
    }

    public GetConversationInfoV2RequestBody(String str, Long l, Integer num, Boolean bool, Boolean bool2, List<Long> list, Boolean bool3, Boolean bool4, MemberParam memberParam) {
        this(str, l, num, bool, bool2, list, bool3, bool4, memberParam, ByteString.EMPTY);
    }

    public GetConversationInfoV2RequestBody(String str, Long l, Integer num, Boolean bool, Boolean bool2, List<Long> list, Boolean bool3, Boolean bool4, MemberParam memberParam, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.need_coreinfo_related = bool;
        this.need_userinfo_related = bool2;
        this.user_ids = Internal.immutableCopyOf("user_ids", list);
        this.need_settinginfo_related = bool3;
        this.need_last_convindexV2 = bool4;
        this.member_param = memberParam;
    }
}
