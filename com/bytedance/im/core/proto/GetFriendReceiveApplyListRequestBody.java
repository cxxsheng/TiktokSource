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
public final class GetFriendReceiveApplyListRequestBody extends Message<GetFriendReceiveApplyListRequestBody, Builder> {
    public static final MessageDirection DEFAULT_DIRECTION;
    public static final Boolean DEFAULT_GET_TOTAL_COUNT;
    public static final Boolean DEFAULT_NEED_READ_INDEX;
    public static final Boolean DEFAULT_NEED_UNREAD_COUNT;
    public static final Integer DEFAULT_STATUS;
    public static final Boolean DEFAULT_WITH_USER_PROFILE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageDirection#ADAPTER", tag = 5)
    public final MessageDirection direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean get_total_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean need_read_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean need_unread_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean with_user_profile;
    public static final ProtoAdapter<GetFriendReceiveApplyListRequestBody> ADAPTER = new ProtoAdapter_GetFriendReceiveApplyListRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;

    public static final class ProtoAdapter_GetFriendReceiveApplyListRequestBody extends ProtoAdapter<GetFriendReceiveApplyListRequestBody> {
        public ProtoAdapter_GetFriendReceiveApplyListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetFriendReceiveApplyListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendReceiveApplyListRequestBody redact(GetFriendReceiveApplyListRequestBody getFriendReceiveApplyListRequestBody) {
            Builder builderNewBuilder = getFriendReceiveApplyListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetFriendReceiveApplyListRequestBody getFriendReceiveApplyListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getFriendReceiveApplyListRequestBody.cursor) + protoAdapter.encodedSizeWithTag(2, getFriendReceiveApplyListRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, getFriendReceiveApplyListRequestBody.get_total_count) + ProtoAdapter.INT32.encodedSizeWithTag(4, getFriendReceiveApplyListRequestBody.status) + MessageDirection.ADAPTER.encodedSizeWithTag(5, getFriendReceiveApplyListRequestBody.direction) + protoAdapter2.encodedSizeWithTag(6, getFriendReceiveApplyListRequestBody.need_read_index) + protoAdapter2.encodedSizeWithTag(7, getFriendReceiveApplyListRequestBody.need_unread_count) + protoAdapter2.encodedSizeWithTag(8, getFriendReceiveApplyListRequestBody.with_user_profile) + getFriendReceiveApplyListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendReceiveApplyListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.get_total_count(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            try {
                                builder.direction(MessageDirection.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get55", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 6:
                            builder.need_read_index(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.need_unread_count(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.with_user_profile(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetFriendReceiveApplyListRequestBody getFriendReceiveApplyListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getFriendReceiveApplyListRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 2, getFriendReceiveApplyListRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 3, getFriendReceiveApplyListRequestBody.get_total_count);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, getFriendReceiveApplyListRequestBody.status);
            MessageDirection.ADAPTER.encodeWithTag(protoWriter, 5, getFriendReceiveApplyListRequestBody.direction);
            protoAdapter2.encodeWithTag(protoWriter, 6, getFriendReceiveApplyListRequestBody.need_read_index);
            protoAdapter2.encodeWithTag(protoWriter, 7, getFriendReceiveApplyListRequestBody.need_unread_count);
            protoAdapter2.encodeWithTag(protoWriter, 8, getFriendReceiveApplyListRequestBody.with_user_profile);
            protoWriter.writeBytes(getFriendReceiveApplyListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetFriendReceiveApplyListRequestBody, Builder> {
        public Long cursor;
        public MessageDirection direction;
        public Boolean get_total_count;
        public Long limit;
        public Boolean need_read_index;
        public Boolean need_unread_count;
        public Integer status;
        public Boolean with_user_profile;

        @Override // com.squareup.wire.Message.Builder
        public GetFriendReceiveApplyListRequestBody build() {
            return new GetFriendReceiveApplyListRequestBody(this.cursor, this.limit, this.get_total_count, this.status, this.direction, this.need_read_index, this.need_unread_count, this.with_user_profile, buildUnknownFields());
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder direction(MessageDirection messageDirection) {
            this.direction = messageDirection;
            return this;
        }

        public Builder get_total_count(Boolean bool) {
            this.get_total_count = bool;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder need_read_index(Boolean bool) {
            this.need_read_index = bool;
            return this;
        }

        public Builder need_unread_count(Boolean bool) {
            this.need_unread_count = bool;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder with_user_profile(Boolean bool) {
            this.with_user_profile = bool;
            return this;
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_GET_TOTAL_COUNT = bool;
        DEFAULT_STATUS = 0;
        DEFAULT_DIRECTION = MessageDirection.OLDER;
        DEFAULT_NEED_READ_INDEX = bool;
        DEFAULT_NEED_UNREAD_COUNT = bool;
        DEFAULT_WITH_USER_PROFILE = bool;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.get_total_count = this.get_total_count;
        builder.status = this.status;
        builder.direction = this.direction;
        builder.need_read_index = this.need_read_index;
        builder.need_unread_count = this.need_unread_count;
        builder.with_user_profile = this.with_user_profile;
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
            Long l = this.cursor;
            int iHashCode9 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
            Long l2 = this.limit;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.get_total_count;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode4 = num.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            MessageDirection messageDirection = this.direction;
            if (messageDirection != null) {
                iHashCode5 = messageDirection.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Boolean bool2 = this.need_read_index;
            if (bool2 != null) {
                iHashCode6 = bool2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Boolean bool3 = this.need_unread_count;
            if (bool3 != null) {
                iHashCode7 = bool3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Boolean bool4 = this.with_user_profile;
            if (bool4 != null) {
                iHashCode9 = bool4.hashCode();
            }
            int i9 = i8 + iHashCode9;
            this.hashCode = i9;
            return i9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.get_total_count != null) {
            sb.append(", get_total_count=");
            sb.append(this.get_total_count);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.direction != null) {
            sb.append(", direction=");
            sb.append(this.direction);
        }
        if (this.need_read_index != null) {
            sb.append(", need_read_index=");
            sb.append(this.need_read_index);
        }
        if (this.need_unread_count != null) {
            sb.append(", need_unread_count=");
            sb.append(this.need_unread_count);
        }
        if (this.with_user_profile != null) {
            sb.append(", with_user_profile=");
            sb.append(this.with_user_profile);
        }
        sb.replace(0, 2, "GetFriendReceiveApplyListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetFriendReceiveApplyListRequestBody)) {
            return false;
        }
        GetFriendReceiveApplyListRequestBody getFriendReceiveApplyListRequestBody = (GetFriendReceiveApplyListRequestBody) obj;
        if (unknownFields().equals(getFriendReceiveApplyListRequestBody.unknownFields()) && Internal.equals(this.cursor, getFriendReceiveApplyListRequestBody.cursor) && Internal.equals(this.limit, getFriendReceiveApplyListRequestBody.limit) && Internal.equals(this.get_total_count, getFriendReceiveApplyListRequestBody.get_total_count) && Internal.equals(this.status, getFriendReceiveApplyListRequestBody.status) && Internal.equals(this.direction, getFriendReceiveApplyListRequestBody.direction) && Internal.equals(this.need_read_index, getFriendReceiveApplyListRequestBody.need_read_index) && Internal.equals(this.need_unread_count, getFriendReceiveApplyListRequestBody.need_unread_count) && Internal.equals(this.with_user_profile, getFriendReceiveApplyListRequestBody.with_user_profile)) {
            return true;
        }
        return false;
    }

    public GetFriendReceiveApplyListRequestBody(Long l, Long l2, Boolean bool, Integer num, MessageDirection messageDirection, Boolean bool2, Boolean bool3, Boolean bool4) {
        this(l, l2, bool, num, messageDirection, bool2, bool3, bool4, ByteString.EMPTY);
    }

    public GetFriendReceiveApplyListRequestBody(Long l, Long l2, Boolean bool, Integer num, MessageDirection messageDirection, Boolean bool2, Boolean bool3, Boolean bool4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = l2;
        this.get_total_count = bool;
        this.status = num;
        this.direction = messageDirection;
        this.need_read_index = bool2;
        this.need_unread_count = bool3;
        this.with_user_profile = bool4;
    }
}
