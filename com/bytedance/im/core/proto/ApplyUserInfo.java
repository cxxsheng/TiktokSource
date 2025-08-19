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
public final class ApplyUserInfo extends Message<ApplyUserInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long answer_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String apply_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long apply_time_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long from_user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long index;

    @WireField(adapter = "com.bytedance.im.core.proto.Profile#ADAPTER", tag = 5)
    public final Profile profile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long to_user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<ApplyUserInfo> ADAPTER = new ProtoAdapter_ApplyUserInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_APPLY_TIME_SECOND = 0L;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_INDEX = 0L;
    public static final Long DEFAULT_FROM_USER_ID = 0L;
    public static final Long DEFAULT_ANSWER_TIME = 0L;
    public static final Long DEFAULT_TO_USER_ID = 0L;

    public static final class ProtoAdapter_ApplyUserInfo extends ProtoAdapter<ApplyUserInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ApplyUserInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ApplyUserInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ApplyUserInfo redact(ApplyUserInfo applyUserInfo) {
            Builder builderNewBuilder = applyUserInfo.newBuilder();
            Profile profile = builderNewBuilder.profile;
            if (profile != null) {
                builderNewBuilder.profile = Profile.ADAPTER.redact(profile);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ApplyUserInfo applyUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, applyUserInfo.user_id) + protoAdapter.encodedSizeWithTag(2, applyUserInfo.apply_time_second) + this.ext.encodedSizeWithTag(3, applyUserInfo.ext) + ProtoAdapter.INT32.encodedSizeWithTag(4, applyUserInfo.status) + Profile.ADAPTER.encodedSizeWithTag(5, applyUserInfo.profile) + protoAdapter.encodedSizeWithTag(6, applyUserInfo.index) + protoAdapter.encodedSizeWithTag(7, applyUserInfo.from_user_id) + ProtoAdapter.STRING.encodedSizeWithTag(8, applyUserInfo.apply_id) + protoAdapter.encodedSizeWithTag(9, applyUserInfo.answer_time) + protoAdapter.encodedSizeWithTag(10, applyUserInfo.to_user_id) + applyUserInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ApplyUserInfo decode(ProtoReader protoReader) {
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
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.profile(Profile.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.from_user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.apply_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.answer_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.to_user_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ApplyUserInfo applyUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, applyUserInfo.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, applyUserInfo.apply_time_second);
            this.ext.encodeWithTag(protoWriter, 3, applyUserInfo.ext);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, applyUserInfo.status);
            Profile.ADAPTER.encodeWithTag(protoWriter, 5, applyUserInfo.profile);
            protoAdapter.encodeWithTag(protoWriter, 6, applyUserInfo.index);
            protoAdapter.encodeWithTag(protoWriter, 7, applyUserInfo.from_user_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, applyUserInfo.apply_id);
            protoAdapter.encodeWithTag(protoWriter, 9, applyUserInfo.answer_time);
            protoAdapter.encodeWithTag(protoWriter, 10, applyUserInfo.to_user_id);
            protoWriter.writeBytes(applyUserInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ApplyUserInfo, Builder> {
        public Long answer_time;
        public String apply_id;
        public Long apply_time_second;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long from_user_id;
        public Long index;
        public Profile profile;
        public Integer status;
        public Long to_user_id;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public ApplyUserInfo build() {
            return new ApplyUserInfo(this.user_id, this.apply_time_second, this.ext, this.status, this.profile, this.index, this.from_user_id, this.apply_id, this.answer_time, this.to_user_id, buildUnknownFields());
        }

        public Builder answer_time(Long l) {
            this.answer_time = l;
            return this;
        }

        public Builder apply_id(String str) {
            this.apply_id = str;
            return this;
        }

        public Builder apply_time_second(Long l) {
            this.apply_time_second = l;
            return this;
        }

        public Builder from_user_id(Long l) {
            this.from_user_id = l;
            return this;
        }

        public Builder index(Long l) {
            this.index = l;
            return this;
        }

        public Builder profile(Profile profile) {
            this.profile = profile;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder to_user_id(Long l) {
            this.to_user_id = l;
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
        builder.status = this.status;
        builder.profile = this.profile;
        builder.index = this.index;
        builder.from_user_id = this.from_user_id;
        builder.apply_id = this.apply_id;
        builder.answer_time = this.answer_time;
        builder.to_user_id = this.to_user_id;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode9 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode10 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode9 + iHashCode) * 37;
            Long l2 = this.apply_time_second;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode11 = (((i2 + iHashCode2) * 37) + this.ext.hashCode()) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode11 + iHashCode3) * 37;
            Profile profile = this.profile;
            if (profile != null) {
                iHashCode4 = profile.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Long l3 = this.index;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            Long l4 = this.from_user_id;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            String str = this.apply_id;
            if (str != null) {
                iHashCode7 = str.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (i6 + iHashCode7) * 37;
            Long l5 = this.answer_time;
            if (l5 != null) {
                iHashCode8 = l5.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i8 = (i7 + iHashCode8) * 37;
            Long l6 = this.to_user_id;
            if (l6 != null) {
                iHashCode10 = l6.hashCode();
            }
            int i9 = i8 + iHashCode10;
            this.hashCode = i9;
            return i9;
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
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.profile != null) {
            sb.append(", profile=");
            sb.append(this.profile);
        }
        if (this.index != null) {
            sb.append(", index=");
            sb.append(this.index);
        }
        if (this.from_user_id != null) {
            sb.append(", from_user_id=");
            sb.append(this.from_user_id);
        }
        if (this.apply_id != null) {
            sb.append(", apply_id=");
            sb.append(this.apply_id);
        }
        if (this.answer_time != null) {
            sb.append(", answer_time=");
            sb.append(this.answer_time);
        }
        if (this.to_user_id != null) {
            sb.append(", to_user_id=");
            sb.append(this.to_user_id);
        }
        sb.replace(0, 2, "ApplyUserInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ApplyUserInfo)) {
            return false;
        }
        ApplyUserInfo applyUserInfo = (ApplyUserInfo) obj;
        if (unknownFields().equals(applyUserInfo.unknownFields()) && Internal.equals(this.user_id, applyUserInfo.user_id) && Internal.equals(this.apply_time_second, applyUserInfo.apply_time_second) && this.ext.equals(applyUserInfo.ext) && Internal.equals(this.status, applyUserInfo.status) && Internal.equals(this.profile, applyUserInfo.profile) && Internal.equals(this.index, applyUserInfo.index) && Internal.equals(this.from_user_id, applyUserInfo.from_user_id) && Internal.equals(this.apply_id, applyUserInfo.apply_id) && Internal.equals(this.answer_time, applyUserInfo.answer_time) && Internal.equals(this.to_user_id, applyUserInfo.to_user_id)) {
            return true;
        }
        return false;
    }

    public ApplyUserInfo(Long l, Long l2, Map<String, String> map, Integer num, Profile profile, Long l3, Long l4, String str, Long l5, Long l6) {
        this(l, l2, map, num, profile, l3, l4, str, l5, l6, ByteString.EMPTY);
    }

    public ApplyUserInfo(Long l, Long l2, Map<String, String> map, Integer num, Profile profile, Long l3, Long l4, String str, Long l5, Long l6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.apply_time_second = l2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.status = num;
        this.profile = profile;
        this.index = l3;
        this.from_user_id = l4;
        this.apply_id = str;
        this.answer_time = l5;
        this.to_user_id = l6;
    }
}
