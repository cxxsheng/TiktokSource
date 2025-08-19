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
public final class GetUserConversationListRequestBody extends Message<GetUserConversationListRequestBody, Builder> {
    public static final Integer DEFAULT_CUSTOMED_CON_TYPE;
    public static final Boolean DEFAULT_INCLUDE_REMOVED_GROUP;
    public static final Integer DEFAULT_PUSH_STATUS;
    public static final Boolean DEFAULT_WITH_COLD;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationType#ADAPTER", tag = 3)
    public final ConversationType con_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer customed_con_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer exclude_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean include_removed_group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer include_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long limit;

    @WireField(adapter = "com.bytedance.im.core.proto.MemberParam#ADAPTER", tag = 11)
    public final MemberParam member_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer push_status;

    @WireField(adapter = "com.bytedance.im.core.proto.SortType#ADAPTER", tag = 1)
    public final SortType sort_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean with_cold;
    public static final ProtoAdapter<GetUserConversationListRequestBody> ADAPTER = new ProtoAdapter_GetUserConversationListRequestBody();
    public static final SortType DEFAULT_SORT_TYPE = SortType.JOIN_TIME;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final ConversationType DEFAULT_CON_TYPE = ConversationType.ONE_TO_ONE_CHAT;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final Integer DEFAULT_INCLUDE_ROLE = 0;
    public static final Integer DEFAULT_EXCLUDE_ROLE = 0;

    public static final class ProtoAdapter_GetUserConversationListRequestBody extends ProtoAdapter<GetUserConversationListRequestBody> {
        public ProtoAdapter_GetUserConversationListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUserConversationListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUserConversationListRequestBody redact(GetUserConversationListRequestBody getUserConversationListRequestBody) {
            Builder builderNewBuilder = getUserConversationListRequestBody.newBuilder();
            MemberParam memberParam = builderNewBuilder.member_param;
            if (memberParam != null) {
                builderNewBuilder.member_param = MemberParam.ADAPTER.redact(memberParam);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUserConversationListRequestBody getUserConversationListRequestBody) {
            int iEncodedSizeWithTag = SortType.ADAPTER.encodedSizeWithTag(1, getUserConversationListRequestBody.sort_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getUserConversationListRequestBody.cursor) + ConversationType.ADAPTER.encodedSizeWithTag(3, getUserConversationListRequestBody.con_type) + protoAdapter.encodedSizeWithTag(4, getUserConversationListRequestBody.limit);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(5, getUserConversationListRequestBody.include_role) + protoAdapter2.encodedSizeWithTag(6, getUserConversationListRequestBody.exclude_role);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(7, getUserConversationListRequestBody.include_removed_group) + protoAdapter3.encodedSizeWithTag(8, getUserConversationListRequestBody.with_cold) + protoAdapter2.encodedSizeWithTag(9, getUserConversationListRequestBody.customed_con_type) + protoAdapter2.encodedSizeWithTag(10, getUserConversationListRequestBody.push_status) + MemberParam.ADAPTER.encodedSizeWithTag(11, getUserConversationListRequestBody.member_param) + getUserConversationListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUserConversationListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            try {
                                builder.sort_type(SortType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get28", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 2:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            try {
                                builder.con_type(ConversationType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.get28", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                break;
                            }
                        case 4:
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.include_role(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.exclude_role(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.include_removed_group(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.with_cold(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.customed_con_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.push_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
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
        public void encode(ProtoWriter protoWriter, GetUserConversationListRequestBody getUserConversationListRequestBody) {
            SortType.ADAPTER.encodeWithTag(protoWriter, 1, getUserConversationListRequestBody.sort_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, getUserConversationListRequestBody.cursor);
            ConversationType.ADAPTER.encodeWithTag(protoWriter, 3, getUserConversationListRequestBody.con_type);
            protoAdapter.encodeWithTag(protoWriter, 4, getUserConversationListRequestBody.limit);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 5, getUserConversationListRequestBody.include_role);
            protoAdapter2.encodeWithTag(protoWriter, 6, getUserConversationListRequestBody.exclude_role);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            protoAdapter3.encodeWithTag(protoWriter, 7, getUserConversationListRequestBody.include_removed_group);
            protoAdapter3.encodeWithTag(protoWriter, 8, getUserConversationListRequestBody.with_cold);
            protoAdapter2.encodeWithTag(protoWriter, 9, getUserConversationListRequestBody.customed_con_type);
            protoAdapter2.encodeWithTag(protoWriter, 10, getUserConversationListRequestBody.push_status);
            MemberParam.ADAPTER.encodeWithTag(protoWriter, 11, getUserConversationListRequestBody.member_param);
            protoWriter.writeBytes(getUserConversationListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUserConversationListRequestBody, Builder> {
        public ConversationType con_type;
        public Long cursor;
        public Integer customed_con_type;
        public Integer exclude_role;
        public Boolean include_removed_group;
        public Integer include_role;
        public Long limit;
        public MemberParam member_param;
        public Integer push_status;
        public SortType sort_type;
        public Boolean with_cold;

        @Override // com.squareup.wire.Message.Builder
        public GetUserConversationListRequestBody build() {
            return new GetUserConversationListRequestBody(this.sort_type, this.cursor, this.con_type, this.limit, this.include_role, this.exclude_role, this.include_removed_group, this.with_cold, this.customed_con_type, this.push_status, this.member_param, buildUnknownFields());
        }

        public Builder con_type(ConversationType conversationType) {
            this.con_type = conversationType;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder customed_con_type(Integer num) {
            this.customed_con_type = num;
            return this;
        }

        public Builder exclude_role(Integer num) {
            this.exclude_role = num;
            return this;
        }

        public Builder include_removed_group(Boolean bool) {
            this.include_removed_group = bool;
            return this;
        }

        public Builder include_role(Integer num) {
            this.include_role = num;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder member_param(MemberParam memberParam) {
            this.member_param = memberParam;
            return this;
        }

        public Builder push_status(Integer num) {
            this.push_status = num;
            return this;
        }

        public Builder sort_type(SortType sortType) {
            this.sort_type = sortType;
            return this;
        }

        public Builder with_cold(Boolean bool) {
            this.with_cold = bool;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_INCLUDE_REMOVED_GROUP = bool;
        DEFAULT_WITH_COLD = bool;
        DEFAULT_CUSTOMED_CON_TYPE = 0;
        DEFAULT_PUSH_STATUS = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.sort_type = this.sort_type;
        builder.cursor = this.cursor;
        builder.con_type = this.con_type;
        builder.limit = this.limit;
        builder.include_role = this.include_role;
        builder.exclude_role = this.exclude_role;
        builder.include_removed_group = this.include_removed_group;
        builder.with_cold = this.with_cold;
        builder.customed_con_type = this.customed_con_type;
        builder.push_status = this.push_status;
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
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode11 = unknownFields().hashCode() * 37;
            SortType sortType = this.sort_type;
            int iHashCode12 = 0;
            if (sortType != null) {
                iHashCode = sortType.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode11 + iHashCode) * 37;
            Long l = this.cursor;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            ConversationType conversationType = this.con_type;
            if (conversationType != null) {
                iHashCode3 = conversationType.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.limit;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num = this.include_role;
            if (num != null) {
                iHashCode5 = num.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.exclude_role;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Boolean bool = this.include_removed_group;
            if (bool != null) {
                iHashCode7 = bool.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Boolean bool2 = this.with_cold;
            if (bool2 != null) {
                iHashCode8 = bool2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            Integer num3 = this.customed_con_type;
            if (num3 != null) {
                iHashCode9 = num3.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            Integer num4 = this.push_status;
            if (num4 != null) {
                iHashCode10 = num4.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            MemberParam memberParam = this.member_param;
            if (memberParam != null) {
                iHashCode12 = memberParam.hashCode();
            }
            int i12 = i11 + iHashCode12;
            this.hashCode = i12;
            return i12;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.sort_type != null) {
            sb.append(", sort_type=");
            sb.append(this.sort_type);
        }
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.con_type != null) {
            sb.append(", con_type=");
            sb.append(this.con_type);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.include_role != null) {
            sb.append(", include_role=");
            sb.append(this.include_role);
        }
        if (this.exclude_role != null) {
            sb.append(", exclude_role=");
            sb.append(this.exclude_role);
        }
        if (this.include_removed_group != null) {
            sb.append(", include_removed_group=");
            sb.append(this.include_removed_group);
        }
        if (this.with_cold != null) {
            sb.append(", with_cold=");
            sb.append(this.with_cold);
        }
        if (this.customed_con_type != null) {
            sb.append(", customed_con_type=");
            sb.append(this.customed_con_type);
        }
        if (this.push_status != null) {
            sb.append(", push_status=");
            sb.append(this.push_status);
        }
        if (this.member_param != null) {
            sb.append(", member_param=");
            sb.append(this.member_param);
        }
        sb.replace(0, 2, "GetUserConversationListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserConversationListRequestBody)) {
            return false;
        }
        GetUserConversationListRequestBody getUserConversationListRequestBody = (GetUserConversationListRequestBody) obj;
        if (unknownFields().equals(getUserConversationListRequestBody.unknownFields()) && Internal.equals(this.sort_type, getUserConversationListRequestBody.sort_type) && Internal.equals(this.cursor, getUserConversationListRequestBody.cursor) && Internal.equals(this.con_type, getUserConversationListRequestBody.con_type) && Internal.equals(this.limit, getUserConversationListRequestBody.limit) && Internal.equals(this.include_role, getUserConversationListRequestBody.include_role) && Internal.equals(this.exclude_role, getUserConversationListRequestBody.exclude_role) && Internal.equals(this.include_removed_group, getUserConversationListRequestBody.include_removed_group) && Internal.equals(this.with_cold, getUserConversationListRequestBody.with_cold) && Internal.equals(this.customed_con_type, getUserConversationListRequestBody.customed_con_type) && Internal.equals(this.push_status, getUserConversationListRequestBody.push_status) && Internal.equals(this.member_param, getUserConversationListRequestBody.member_param)) {
            return true;
        }
        return false;
    }

    public GetUserConversationListRequestBody(SortType sortType, Long l, ConversationType conversationType, Long l2, Integer num, Integer num2, Boolean bool, Boolean bool2, Integer num3, Integer num4, MemberParam memberParam) {
        this(sortType, l, conversationType, l2, num, num2, bool, bool2, num3, num4, memberParam, ByteString.EMPTY);
    }

    public GetUserConversationListRequestBody(SortType sortType, Long l, ConversationType conversationType, Long l2, Integer num, Integer num2, Boolean bool, Boolean bool2, Integer num3, Integer num4, MemberParam memberParam, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sort_type = sortType;
        this.cursor = l;
        this.con_type = conversationType;
        this.limit = l2;
        this.include_role = num;
        this.exclude_role = num2;
        this.include_removed_group = bool;
        this.with_cold = bool2;
        this.customed_con_type = num3;
        this.push_status = num4;
        this.member_param = memberParam;
    }
}
