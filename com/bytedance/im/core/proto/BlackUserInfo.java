package com.bytedance.im.core.proto;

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
public final class BlackUserInfo extends Message<BlackUserInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.FriendUserInfo#ADAPTER", tag = 6)
    public final FriendUserInfo friend_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long modify_time;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", tag = 3)
    public final Profile profile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<BlackUserInfo> ADAPTER = new ProtoAdapter_BlackUserInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_CREATE_TIME = 0L;
    public static final Long DEFAULT_MODIFY_TIME = 0L;

    public static final class ProtoAdapter_BlackUserInfo extends ProtoAdapter<BlackUserInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BlackUserInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BlackUserInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BlackUserInfo redact(BlackUserInfo blackUserInfo) {
            Builder builderNewBuilder = blackUserInfo.newBuilder();
            Profile profile = builderNewBuilder.profile;
            if (profile != null) {
                builderNewBuilder.profile = Profile.ADAPTER.redact(profile);
            }
            FriendUserInfo friendUserInfo = builderNewBuilder.friend_info;
            if (friendUserInfo != null) {
                builderNewBuilder.friend_info = FriendUserInfo.ADAPTER.redact(friendUserInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BlackUserInfo blackUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, blackUserInfo.user_id) + this.ext.encodedSizeWithTag(2, blackUserInfo.ext) + Profile.ADAPTER.encodedSizeWithTag(3, blackUserInfo.profile) + protoAdapter.encodedSizeWithTag(4, blackUserInfo.create_time) + protoAdapter.encodedSizeWithTag(5, blackUserInfo.modify_time) + FriendUserInfo.ADAPTER.encodedSizeWithTag(6, blackUserInfo.friend_info) + blackUserInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BlackUserInfo decode(ProtoReader protoReader) {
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
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 3:
                            builder.profile(Profile.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.modify_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.friend_info(FriendUserInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BlackUserInfo blackUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, blackUserInfo.user_id);
            this.ext.encodeWithTag(protoWriter, 2, blackUserInfo.ext);
            Profile.ADAPTER.encodeWithTag(protoWriter, 3, blackUserInfo.profile);
            protoAdapter.encodeWithTag(protoWriter, 4, blackUserInfo.create_time);
            protoAdapter.encodeWithTag(protoWriter, 5, blackUserInfo.modify_time);
            FriendUserInfo.ADAPTER.encodeWithTag(protoWriter, 6, blackUserInfo.friend_info);
            protoWriter.writeBytes(blackUserInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BlackUserInfo, Builder> {
        public Long create_time;
        public Map<String, String> ext = Internal.newMutableMap();
        public FriendUserInfo friend_info;
        public Long modify_time;
        public Profile profile;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public BlackUserInfo build() {
            return new BlackUserInfo(this.user_id, this.ext, this.profile, this.create_time, this.modify_time, this.friend_info, buildUnknownFields());
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder friend_info(FriendUserInfo friendUserInfo) {
            this.friend_info = friendUserInfo;
            return this;
        }

        public Builder modify_time(Long l) {
            this.modify_time = l;
            return this;
        }

        public Builder profile(Profile profile) {
            this.profile = profile;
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
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.profile = this.profile;
        builder.create_time = this.create_time;
        builder.modify_time = this.modify_time;
        builder.friend_info = this.friend_info;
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
            Long l = this.user_id;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode7 = (((iHashCode5 + iHashCode) * 37) + this.ext.hashCode()) * 37;
            Profile profile = this.profile;
            if (profile != null) {
                iHashCode2 = profile.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode7 + iHashCode2) * 37;
            Long l2 = this.create_time;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            Long l3 = this.modify_time;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            FriendUserInfo friendUserInfo = this.friend_info;
            if (friendUserInfo != null) {
                iHashCode6 = friendUserInfo.hashCode();
            }
            int i5 = i4 + iHashCode6;
            this.hashCode = i5;
            return i5;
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
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.profile != null) {
            sb.append(", profile=");
            sb.append(this.profile);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.modify_time != null) {
            sb.append(", modify_time=");
            sb.append(this.modify_time);
        }
        if (this.friend_info != null) {
            sb.append(", friend_info=");
            sb.append(this.friend_info);
        }
        sb.replace(0, 2, "BlackUserInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlackUserInfo)) {
            return false;
        }
        BlackUserInfo blackUserInfo = (BlackUserInfo) obj;
        if (unknownFields().equals(blackUserInfo.unknownFields()) && Internal.equals(this.user_id, blackUserInfo.user_id) && this.ext.equals(blackUserInfo.ext) && Internal.equals(this.profile, blackUserInfo.profile) && Internal.equals(this.create_time, blackUserInfo.create_time) && Internal.equals(this.modify_time, blackUserInfo.modify_time) && Internal.equals(this.friend_info, blackUserInfo.friend_info)) {
            return true;
        }
        return false;
    }

    public BlackUserInfo(Long l, Map<String, String> map, Profile profile, Long l2, Long l3, FriendUserInfo friendUserInfo) {
        this(l, map, profile, l2, l3, friendUserInfo, ByteString.EMPTY);
    }

    public BlackUserInfo(Long l, Map<String, String> map, Profile profile, Long l2, Long l3, FriendUserInfo friendUserInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.profile = profile;
        this.create_time = l2;
        this.modify_time = l3;
        this.friend_info = friendUserInfo;
    }
}
