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
public final class FriendUserInfo extends Message<FriendUserInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String alias;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long apply_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long apply_time_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long modify_time;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", tag = 4)
    public final Profile profile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<FriendUserInfo> ADAPTER = new ProtoAdapter_FriendUserInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_APPLY_TIME_SECOND = 0L;
    public static final Long DEFAULT_APPLY_TIME = 0L;
    public static final Long DEFAULT_CREATE_TIME = 0L;
    public static final Long DEFAULT_MODIFY_TIME = 0L;

    public static final class ProtoAdapter_FriendUserInfo extends ProtoAdapter<FriendUserInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_FriendUserInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendUserInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public FriendUserInfo redact(FriendUserInfo friendUserInfo) {
            Builder builderNewBuilder = friendUserInfo.newBuilder();
            Profile profile = builderNewBuilder.profile;
            if (profile != null) {
                builderNewBuilder.profile = Profile.ADAPTER.redact(profile);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendUserInfo friendUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, friendUserInfo.user_id) + protoAdapter.encodedSizeWithTag(2, friendUserInfo.apply_time_second) + this.ext.encodedSizeWithTag(3, friendUserInfo.ext) + Profile.ADAPTER.encodedSizeWithTag(4, friendUserInfo.profile) + protoAdapter.encodedSizeWithTag(5, friendUserInfo.apply_time) + protoAdapter.encodedSizeWithTag(6, friendUserInfo.create_time) + ProtoAdapter.STRING.encodedSizeWithTag(7, friendUserInfo.alias) + protoAdapter.encodedSizeWithTag(8, friendUserInfo.modify_time) + friendUserInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendUserInfo decode(ProtoReader protoReader) {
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
                            builder.apply_time_second(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 4:
                            builder.profile(Profile.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.apply_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.alias(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.modify_time(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FriendUserInfo friendUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, friendUserInfo.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, friendUserInfo.apply_time_second);
            this.ext.encodeWithTag(protoWriter, 3, friendUserInfo.ext);
            Profile.ADAPTER.encodeWithTag(protoWriter, 4, friendUserInfo.profile);
            protoAdapter.encodeWithTag(protoWriter, 5, friendUserInfo.apply_time);
            protoAdapter.encodeWithTag(protoWriter, 6, friendUserInfo.create_time);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, friendUserInfo.alias);
            protoAdapter.encodeWithTag(protoWriter, 8, friendUserInfo.modify_time);
            protoWriter.writeBytes(friendUserInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FriendUserInfo, Builder> {
        public String alias;
        public Long apply_time;
        public Long apply_time_second;
        public Long create_time;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long modify_time;
        public Profile profile;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public FriendUserInfo build() {
            return new FriendUserInfo(this.user_id, this.apply_time_second, this.ext, this.profile, this.apply_time, this.create_time, this.alias, this.modify_time, buildUnknownFields());
        }

        public Builder alias(String str) {
            this.alias = str;
            return this;
        }

        public Builder apply_time(Long l) {
            this.apply_time = l;
            return this;
        }

        public Builder apply_time_second(Long l) {
            this.apply_time_second = l;
            return this;
        }

        public Builder create_time(Long l) {
            this.create_time = l;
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
        builder.apply_time_second = this.apply_time_second;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.profile = this.profile;
        builder.apply_time = this.apply_time;
        builder.create_time = this.create_time;
        builder.alias = this.alias;
        builder.modify_time = this.modify_time;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode8 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            Long l2 = this.apply_time_second;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode9 = (((i2 + iHashCode2) * 37) + this.ext.hashCode()) * 37;
            Profile profile = this.profile;
            if (profile != null) {
                iHashCode3 = profile.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode9 + iHashCode3) * 37;
            Long l3 = this.apply_time;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Long l4 = this.create_time;
            if (l4 != null) {
                iHashCode5 = l4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            String str = this.alias;
            if (str != null) {
                iHashCode6 = str.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            Long l5 = this.modify_time;
            if (l5 != null) {
                iHashCode8 = l5.hashCode();
            }
            int i7 = i6 + iHashCode8;
            this.hashCode = i7;
            return i7;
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
        if (this.apply_time_second != null) {
            sb.append(", apply_time_second=");
            sb.append(this.apply_time_second);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.profile != null) {
            sb.append(", profile=");
            sb.append(this.profile);
        }
        if (this.apply_time != null) {
            sb.append(", apply_time=");
            sb.append(this.apply_time);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.alias != null) {
            sb.append(", alias=");
            sb.append(this.alias);
        }
        if (this.modify_time != null) {
            sb.append(", modify_time=");
            sb.append(this.modify_time);
        }
        sb.replace(0, 2, "FriendUserInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendUserInfo)) {
            return false;
        }
        FriendUserInfo friendUserInfo = (FriendUserInfo) obj;
        if (unknownFields().equals(friendUserInfo.unknownFields()) && Internal.equals(this.user_id, friendUserInfo.user_id) && Internal.equals(this.apply_time_second, friendUserInfo.apply_time_second) && this.ext.equals(friendUserInfo.ext) && Internal.equals(this.profile, friendUserInfo.profile) && Internal.equals(this.apply_time, friendUserInfo.apply_time) && Internal.equals(this.create_time, friendUserInfo.create_time) && Internal.equals(this.alias, friendUserInfo.alias) && Internal.equals(this.modify_time, friendUserInfo.modify_time)) {
            return true;
        }
        return false;
    }

    public FriendUserInfo(Long l, Long l2, Map<String, String> map, Profile profile, Long l3, Long l4, String str, Long l5) {
        this(l, l2, map, profile, l3, l4, str, l5, ByteString.EMPTY);
    }

    public FriendUserInfo(Long l, Long l2, Map<String, String> map, Profile profile, Long l3, Long l4, String str, Long l5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.apply_time_second = l2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.profile = profile;
        this.apply_time = l3;
        this.create_time = l4;
        this.alias = str;
        this.modify_time = l5;
    }
}
