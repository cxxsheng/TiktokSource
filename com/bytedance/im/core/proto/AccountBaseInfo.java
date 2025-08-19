package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class AccountBaseInfo extends Message<AccountBaseInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 9)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String email;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String login_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String mobile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String screen_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<AccountBaseInfo> ADAPTER = new ProtoAdapter_AccountBaseInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Integer DEFAULT_GENDER = 0;
    public static final Long DEFAULT_CREATE_TIME = 0L;

    public static final class ProtoAdapter_AccountBaseInfo extends ProtoAdapter<AccountBaseInfo> {
        public ProtoAdapter_AccountBaseInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AccountBaseInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AccountBaseInfo redact(AccountBaseInfo accountBaseInfo) {
            Builder builderNewBuilder = accountBaseInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AccountBaseInfo accountBaseInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, accountBaseInfo.user_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, accountBaseInfo.screen_name) + protoAdapter2.encodedSizeWithTag(3, accountBaseInfo.avatar_url) + protoAdapter2.encodedSizeWithTag(4, accountBaseInfo.description) + ProtoAdapter.INT32.encodedSizeWithTag(5, accountBaseInfo.gender) + protoAdapter2.encodedSizeWithTag(6, accountBaseInfo.email) + protoAdapter2.encodedSizeWithTag(7, accountBaseInfo.login_name) + protoAdapter2.encodedSizeWithTag(8, accountBaseInfo.mobile) + protoAdapter.encodedSizeWithTag(9, accountBaseInfo.create_time) + accountBaseInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AccountBaseInfo decode(ProtoReader protoReader) {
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
                            builder.screen_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.avatar_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.description(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.gender(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.email(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.login_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.mobile(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, AccountBaseInfo accountBaseInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, accountBaseInfo.user_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, accountBaseInfo.screen_name);
            protoAdapter2.encodeWithTag(protoWriter, 3, accountBaseInfo.avatar_url);
            protoAdapter2.encodeWithTag(protoWriter, 4, accountBaseInfo.description);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, accountBaseInfo.gender);
            protoAdapter2.encodeWithTag(protoWriter, 6, accountBaseInfo.email);
            protoAdapter2.encodeWithTag(protoWriter, 7, accountBaseInfo.login_name);
            protoAdapter2.encodeWithTag(protoWriter, 8, accountBaseInfo.mobile);
            protoAdapter.encodeWithTag(protoWriter, 9, accountBaseInfo.create_time);
            protoWriter.writeBytes(accountBaseInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AccountBaseInfo, Builder> {
        public String avatar_url;
        public Long create_time;
        public String description;
        public String email;
        public Integer gender;
        public String login_name;
        public String mobile;
        public String screen_name;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public AccountBaseInfo build() {
            Long l = this.user_id;
            if (l != null && this.create_time != null) {
                return new AccountBaseInfo(this.user_id, this.screen_name, this.avatar_url, this.description, this.gender, this.email, this.login_name, this.mobile, this.create_time, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_id", this.create_time, "create_time");
        }

        public Builder avatar_url(String str) {
            this.avatar_url = str;
            return this;
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder email(String str) {
            this.email = str;
            return this;
        }

        public Builder gender(Integer num) {
            this.gender = num;
            return this;
        }

        public Builder login_name(String str) {
            this.login_name = str;
            return this;
        }

        public Builder mobile(String str) {
            this.mobile = str;
            return this;
        }

        public Builder screen_name(String str) {
            this.screen_name = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.screen_name = this.screen_name;
        builder.avatar_url = this.avatar_url;
        builder.description = this.description;
        builder.gender = this.gender;
        builder.email = this.email;
        builder.login_name = this.login_name;
        builder.mobile = this.mobile;
        builder.create_time = this.create_time;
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
            int iHashCode7 = ((unknownFields().hashCode() * 37) + this.user_id.hashCode()) * 37;
            String str = this.screen_name;
            int iHashCode8 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            String str2 = this.avatar_url;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str3 = this.description;
            if (str3 != null) {
                iHashCode3 = str3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num = this.gender;
            if (num != null) {
                iHashCode4 = num.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str4 = this.email;
            if (str4 != null) {
                iHashCode5 = str4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str5 = this.login_name;
            if (str5 != null) {
                iHashCode6 = str5.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str6 = this.mobile;
            if (str6 != null) {
                iHashCode8 = str6.hashCode();
            }
            int iHashCode9 = ((i7 + iHashCode8) * 37) + this.create_time.hashCode();
            this.hashCode = iHashCode9;
            return iHashCode9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_id=");
        sb.append(this.user_id);
        if (this.screen_name != null) {
            sb.append(", screen_name=");
            sb.append(this.screen_name);
        }
        if (this.avatar_url != null) {
            sb.append(", avatar_url=");
            sb.append(this.avatar_url);
        }
        if (this.description != null) {
            sb.append(", description=");
            sb.append(this.description);
        }
        if (this.gender != null) {
            sb.append(", gender=");
            sb.append(this.gender);
        }
        if (this.email != null) {
            sb.append(", email=");
            sb.append(this.email);
        }
        if (this.login_name != null) {
            sb.append(", login_name=");
            sb.append(this.login_name);
        }
        if (this.mobile != null) {
            sb.append(", mobile=");
            sb.append(this.mobile);
        }
        sb.append(", create_time=");
        sb.append(this.create_time);
        sb.replace(0, 2, "AccountBaseInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AccountBaseInfo)) {
            return false;
        }
        AccountBaseInfo accountBaseInfo = (AccountBaseInfo) obj;
        if (unknownFields().equals(accountBaseInfo.unknownFields()) && this.user_id.equals(accountBaseInfo.user_id) && Internal.equals(this.screen_name, accountBaseInfo.screen_name) && Internal.equals(this.avatar_url, accountBaseInfo.avatar_url) && Internal.equals(this.description, accountBaseInfo.description) && Internal.equals(this.gender, accountBaseInfo.gender) && Internal.equals(this.email, accountBaseInfo.email) && Internal.equals(this.login_name, accountBaseInfo.login_name) && Internal.equals(this.mobile, accountBaseInfo.mobile) && this.create_time.equals(accountBaseInfo.create_time)) {
            return true;
        }
        return false;
    }

    public AccountBaseInfo(Long l, String str, String str2, String str3, Integer num, String str4, String str5, String str6, Long l2) {
        this(l, str, str2, str3, num, str4, str5, str6, l2, ByteString.EMPTY);
    }

    public AccountBaseInfo(Long l, String str, String str2, String str3, Integer num, String str4, String str5, String str6, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.screen_name = str;
        this.avatar_url = str2;
        this.description = str3;
        this.gender = num;
        this.email = str4;
        this.login_name = str5;
        this.mobile = str6;
        this.create_time = l2;
    }
}
