package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetFriendApplyListRequestBody extends Message<GetFriendApplyListRequestBody, Builder> {
    public static final Boolean DEFAULT_GET_TOTAL_COUNT;
    public static final Integer DEFAULT_STATUS;
    public static final Boolean DEFAULT_WITH_USER_PROFILE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean get_total_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean with_user_profile;
    public static final ProtoAdapter<GetFriendApplyListRequestBody> ADAPTER = new ProtoAdapter_GetFriendApplyListRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;

    public static final class ProtoAdapter_GetFriendApplyListRequestBody extends ProtoAdapter<GetFriendApplyListRequestBody> {
        public ProtoAdapter_GetFriendApplyListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetFriendApplyListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendApplyListRequestBody redact(GetFriendApplyListRequestBody getFriendApplyListRequestBody) {
            Builder builderNewBuilder = getFriendApplyListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetFriendApplyListRequestBody getFriendApplyListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getFriendApplyListRequestBody.cursor) + protoAdapter.encodedSizeWithTag(2, getFriendApplyListRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, getFriendApplyListRequestBody.get_total_count) + ProtoAdapter.INT32.encodedSizeWithTag(4, getFriendApplyListRequestBody.status) + protoAdapter2.encodedSizeWithTag(5, getFriendApplyListRequestBody.with_user_profile) + getFriendApplyListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetFriendApplyListRequestBody decode(ProtoReader protoReader) {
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
                                        builder.with_user_profile(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.status(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.get_total_count(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetFriendApplyListRequestBody getFriendApplyListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getFriendApplyListRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 2, getFriendApplyListRequestBody.limit);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 3, getFriendApplyListRequestBody.get_total_count);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, getFriendApplyListRequestBody.status);
            protoAdapter2.encodeWithTag(protoWriter, 5, getFriendApplyListRequestBody.with_user_profile);
            protoWriter.writeBytes(getFriendApplyListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetFriendApplyListRequestBody, Builder> {
        public Long cursor;
        public Boolean get_total_count;
        public Long limit;
        public Integer status;
        public Boolean with_user_profile;

        @Override // com.squareup.wire.Message.Builder
        public GetFriendApplyListRequestBody build() {
            return new GetFriendApplyListRequestBody(this.cursor, this.limit, this.get_total_count, this.status, this.with_user_profile, buildUnknownFields());
        }

        public Builder cursor(Long l) {
            this.cursor = l;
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
        DEFAULT_WITH_USER_PROFILE = bool;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.get_total_count = this.get_total_count;
        builder.status = this.status;
        builder.with_user_profile = this.with_user_profile;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            Long l = this.cursor;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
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
            Boolean bool2 = this.with_user_profile;
            if (bool2 != null) {
                iHashCode6 = bool2.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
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
        if (this.with_user_profile != null) {
            sb.append(", with_user_profile=");
            sb.append(this.with_user_profile);
        }
        sb.replace(0, 2, "GetFriendApplyListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetFriendApplyListRequestBody)) {
            return false;
        }
        GetFriendApplyListRequestBody getFriendApplyListRequestBody = (GetFriendApplyListRequestBody) obj;
        if (unknownFields().equals(getFriendApplyListRequestBody.unknownFields()) && Internal.equals(this.cursor, getFriendApplyListRequestBody.cursor) && Internal.equals(this.limit, getFriendApplyListRequestBody.limit) && Internal.equals(this.get_total_count, getFriendApplyListRequestBody.get_total_count) && Internal.equals(this.status, getFriendApplyListRequestBody.status) && Internal.equals(this.with_user_profile, getFriendApplyListRequestBody.with_user_profile)) {
            return true;
        }
        return false;
    }

    public GetFriendApplyListRequestBody(Long l, Long l2, Boolean bool, Integer num, Boolean bool2) {
        this(l, l2, bool, num, bool2, ByteString.EMPTY);
    }

    public GetFriendApplyListRequestBody(Long l, Long l2, Boolean bool, Integer num, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = l2;
        this.get_total_count = bool;
        this.status = num;
        this.with_user_profile = bool2;
    }
}
