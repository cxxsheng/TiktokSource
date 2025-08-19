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
public final class FriendInitRequestBody extends Message<FriendInitRequestBody, Builder> {
    public static final ProtoAdapter<FriendInitRequestBody> ADAPTER = new ProtoAdapter_FriendInitRequestBody();
    public static final Long DEFAULT_FRIEND_APPLY_LIMIT = 0L;
    public static final Long DEFAULT_FRIEND_LIMIT = 0L;
    public static final Boolean DEFAULT_WITH_USER_PROFILE = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long friend_apply_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long friend_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean with_user_profile;

    public static final class ProtoAdapter_FriendInitRequestBody extends ProtoAdapter<FriendInitRequestBody> {
        public ProtoAdapter_FriendInitRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendInitRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public FriendInitRequestBody redact(FriendInitRequestBody friendInitRequestBody) {
            Builder builderNewBuilder = friendInitRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendInitRequestBody friendInitRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, friendInitRequestBody.friend_apply_limit) + protoAdapter.encodedSizeWithTag(2, friendInitRequestBody.friend_limit) + ProtoAdapter.BOOL.encodedSizeWithTag(3, friendInitRequestBody.with_user_profile) + friendInitRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendInitRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.with_user_profile(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.friend_limit(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.friend_apply_limit(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FriendInitRequestBody friendInitRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, friendInitRequestBody.friend_apply_limit);
            protoAdapter.encodeWithTag(protoWriter, 2, friendInitRequestBody.friend_limit);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, friendInitRequestBody.with_user_profile);
            protoWriter.writeBytes(friendInitRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FriendInitRequestBody, Builder> {
        public Long friend_apply_limit;
        public Long friend_limit;
        public Boolean with_user_profile;

        @Override // com.squareup.wire.Message.Builder
        public FriendInitRequestBody build() {
            return new FriendInitRequestBody(this.friend_apply_limit, this.friend_limit, this.with_user_profile, buildUnknownFields());
        }

        public Builder friend_apply_limit(Long l) {
            this.friend_apply_limit = l;
            return this;
        }

        public Builder friend_limit(Long l) {
            this.friend_limit = l;
            return this;
        }

        public Builder with_user_profile(Boolean bool) {
            this.with_user_profile = bool;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.friend_apply_limit = this.friend_apply_limit;
        builder.friend_limit = this.friend_limit;
        builder.with_user_profile = this.with_user_profile;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.friend_apply_limit;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l2 = this.friend_limit;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.with_user_profile;
            if (bool != null) {
                iHashCode4 = bool.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.friend_apply_limit != null) {
            sb.append(", friend_apply_limit=");
            sb.append(this.friend_apply_limit);
        }
        if (this.friend_limit != null) {
            sb.append(", friend_limit=");
            sb.append(this.friend_limit);
        }
        if (this.with_user_profile != null) {
            sb.append(", with_user_profile=");
            sb.append(this.with_user_profile);
        }
        sb.replace(0, 2, "FriendInitRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendInitRequestBody)) {
            return false;
        }
        FriendInitRequestBody friendInitRequestBody = (FriendInitRequestBody) obj;
        if (unknownFields().equals(friendInitRequestBody.unknownFields()) && Internal.equals(this.friend_apply_limit, friendInitRequestBody.friend_apply_limit) && Internal.equals(this.friend_limit, friendInitRequestBody.friend_limit) && Internal.equals(this.with_user_profile, friendInitRequestBody.with_user_profile)) {
            return true;
        }
        return false;
    }

    public FriendInitRequestBody(Long l, Long l2, Boolean bool) {
        this(l, l2, bool, ByteString.EMPTY);
    }

    public FriendInitRequestBody(Long l, Long l2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.friend_apply_limit = l;
        this.friend_limit = l2;
        this.with_user_profile = bool;
    }
}
