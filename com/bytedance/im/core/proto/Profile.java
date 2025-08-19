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
public final class Profile extends Message<Profile, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String basic_ext_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String detail_ext_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_robot;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long modify_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String nick_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String protrait;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long uid;
    public static final ProtoAdapter<Profile> ADAPTER = new ProtoAdapter_Profile();
    public static final Long DEFAULT_UID = 0L;
    public static final Long DEFAULT_CREATE_TIME = 0L;
    public static final Long DEFAULT_MODIFY_TIME = 0L;
    public static final Boolean DEFAULT_IS_ROBOT = Boolean.FALSE;

    public static final class ProtoAdapter_Profile extends ProtoAdapter<Profile> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_Profile() {
            super(FieldEncoding.LENGTH_DELIMITED, Profile.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Profile redact(Profile profile) {
            Builder builderNewBuilder = profile.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Profile profile) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, profile.nick_name) + protoAdapter.encodedSizeWithTag(2, profile.protrait) + protoAdapter.encodedSizeWithTag(3, profile.basic_ext_info) + protoAdapter.encodedSizeWithTag(4, profile.detail_ext_info);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, profile.uid) + this.ext.encodedSizeWithTag(6, profile.ext) + protoAdapter2.encodedSizeWithTag(7, profile.create_time) + protoAdapter2.encodedSizeWithTag(8, profile.modify_time) + ProtoAdapter.BOOL.encodedSizeWithTag(9, profile.is_robot) + profile.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Profile decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.nick_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.protrait(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.basic_ext_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.detail_ext_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.uid(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 7:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.modify_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.is_robot(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, Profile profile) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, profile.nick_name);
            protoAdapter.encodeWithTag(protoWriter, 2, profile.protrait);
            protoAdapter.encodeWithTag(protoWriter, 3, profile.basic_ext_info);
            protoAdapter.encodeWithTag(protoWriter, 4, profile.detail_ext_info);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 5, profile.uid);
            this.ext.encodeWithTag(protoWriter, 6, profile.ext);
            protoAdapter2.encodeWithTag(protoWriter, 7, profile.create_time);
            protoAdapter2.encodeWithTag(protoWriter, 8, profile.modify_time);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, profile.is_robot);
            protoWriter.writeBytes(profile.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Profile, Builder> {
        public String basic_ext_info;
        public Long create_time;
        public String detail_ext_info;
        public Map<String, String> ext = Internal.newMutableMap();
        public Boolean is_robot;
        public Long modify_time;
        public String nick_name;
        public String protrait;
        public Long uid;

        @Override // com.squareup.wire.Message.Builder
        public Profile build() {
            return new Profile(this.nick_name, this.protrait, this.basic_ext_info, this.detail_ext_info, this.uid, this.ext, this.create_time, this.modify_time, this.is_robot, buildUnknownFields());
        }

        public Builder basic_ext_info(String str) {
            this.basic_ext_info = str;
            return this;
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder detail_ext_info(String str) {
            this.detail_ext_info = str;
            return this;
        }

        public Builder is_robot(Boolean bool) {
            this.is_robot = bool;
            return this;
        }

        public Builder modify_time(Long l) {
            this.modify_time = l;
            return this;
        }

        public Builder nick_name(String str) {
            this.nick_name = str;
            return this;
        }

        public Builder protrait(String str) {
            this.protrait = str;
            return this;
        }

        public Builder uid(Long l) {
            this.uid = l;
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
        builder.nick_name = this.nick_name;
        builder.protrait = this.protrait;
        builder.basic_ext_info = this.basic_ext_info;
        builder.detail_ext_info = this.detail_ext_info;
        builder.uid = this.uid;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.create_time = this.create_time;
        builder.modify_time = this.modify_time;
        builder.is_robot = this.is_robot;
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
            String str = this.nick_name;
            int iHashCode9 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
            String str2 = this.protrait;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str3 = this.basic_ext_info;
            if (str3 != null) {
                iHashCode3 = str3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str4 = this.detail_ext_info;
            if (str4 != null) {
                iHashCode4 = str4.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l = this.uid;
            if (l != null) {
                iHashCode5 = l.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int iHashCode10 = (((i5 + iHashCode5) * 37) + this.ext.hashCode()) * 37;
            Long l2 = this.create_time;
            if (l2 != null) {
                iHashCode6 = l2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (iHashCode10 + iHashCode6) * 37;
            Long l3 = this.modify_time;
            if (l3 != null) {
                iHashCode7 = l3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (i6 + iHashCode7) * 37;
            Boolean bool = this.is_robot;
            if (bool != null) {
                iHashCode9 = bool.hashCode();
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
        if (this.nick_name != null) {
            sb.append(", nick_name=");
            sb.append(this.nick_name);
        }
        if (this.protrait != null) {
            sb.append(", protrait=");
            sb.append(this.protrait);
        }
        if (this.basic_ext_info != null) {
            sb.append(", basic_ext_info=");
            sb.append(this.basic_ext_info);
        }
        if (this.detail_ext_info != null) {
            sb.append(", detail_ext_info=");
            sb.append(this.detail_ext_info);
        }
        if (this.uid != null) {
            sb.append(", uid=");
            sb.append(this.uid);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.modify_time != null) {
            sb.append(", modify_time=");
            sb.append(this.modify_time);
        }
        if (this.is_robot != null) {
            sb.append(", is_robot=");
            sb.append(this.is_robot);
        }
        sb.replace(0, 2, "Profile{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) obj;
        if (unknownFields().equals(profile.unknownFields()) && Internal.equals(this.nick_name, profile.nick_name) && Internal.equals(this.protrait, profile.protrait) && Internal.equals(this.basic_ext_info, profile.basic_ext_info) && Internal.equals(this.detail_ext_info, profile.detail_ext_info) && Internal.equals(this.uid, profile.uid) && this.ext.equals(profile.ext) && Internal.equals(this.create_time, profile.create_time) && Internal.equals(this.modify_time, profile.modify_time) && Internal.equals(this.is_robot, profile.is_robot)) {
            return true;
        }
        return false;
    }

    public Profile(String str, String str2, String str3, String str4, Long l, Map<String, String> map, Long l2, Long l3, Boolean bool) {
        this(str, str2, str3, str4, l, map, l2, l3, bool, ByteString.EMPTY);
    }

    public Profile(String str, String str2, String str3, String str4, Long l, Map<String, String> map, Long l2, Long l3, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.nick_name = str;
        this.protrait = str2;
        this.basic_ext_info = str3;
        this.detail_ext_info = str4;
        this.uid = l;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.create_time = l2;
        this.modify_time = l3;
        this.is_robot = bool;
    }
}
