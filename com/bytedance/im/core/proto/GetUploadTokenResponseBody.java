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
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetUploadTokenResponseBody extends Message<GetUploadTokenResponseBody, Builder> {
    public static final String DEFAULT_TOKEN = "";
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String access_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String current_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> hosts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String secret_access_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String service_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String space_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    @WireField(adapter = "com.bytedance.im.core.proto.MediaTokenType#ADAPTER", tag = 4)
    public final MediaTokenType token_type;
    public static final ProtoAdapter<GetUploadTokenResponseBody> ADAPTER = new ProtoAdapter_GetUploadTokenResponseBody();
    public static final MediaTokenType DEFAULT_TOKEN_TYPE = MediaTokenType.VSDK;

    public static final class ProtoAdapter_GetUploadTokenResponseBody extends ProtoAdapter<GetUploadTokenResponseBody> {
        public ProtoAdapter_GetUploadTokenResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUploadTokenResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUploadTokenResponseBody redact(GetUploadTokenResponseBody getUploadTokenResponseBody) {
            Builder builderNewBuilder = getUploadTokenResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUploadTokenResponseBody getUploadTokenResponseBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, getUploadTokenResponseBody.access_key) + protoAdapter.asRepeated().encodedSizeWithTag(2, getUploadTokenResponseBody.hosts) + protoAdapter.encodedSizeWithTag(3, getUploadTokenResponseBody.token) + MediaTokenType.ADAPTER.encodedSizeWithTag(4, getUploadTokenResponseBody.token_type) + protoAdapter.encodedSizeWithTag(5, getUploadTokenResponseBody.secret_access_key) + protoAdapter.encodedSizeWithTag(6, getUploadTokenResponseBody.space_name) + protoAdapter.encodedSizeWithTag(7, getUploadTokenResponseBody.service_id) + protoAdapter.encodedSizeWithTag(8, getUploadTokenResponseBody.expire_time) + protoAdapter.encodedSizeWithTag(9, getUploadTokenResponseBody.current_time) + getUploadTokenResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUploadTokenResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.access_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.hosts.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.token(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.token_type(MediaTokenType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get123", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.secret_access_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.space_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.service_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.expire_time(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.current_time(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetUploadTokenResponseBody getUploadTokenResponseBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, getUploadTokenResponseBody.access_key);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, getUploadTokenResponseBody.hosts);
            protoAdapter.encodeWithTag(protoWriter, 3, getUploadTokenResponseBody.token);
            MediaTokenType.ADAPTER.encodeWithTag(protoWriter, 4, getUploadTokenResponseBody.token_type);
            protoAdapter.encodeWithTag(protoWriter, 5, getUploadTokenResponseBody.secret_access_key);
            protoAdapter.encodeWithTag(protoWriter, 6, getUploadTokenResponseBody.space_name);
            protoAdapter.encodeWithTag(protoWriter, 7, getUploadTokenResponseBody.service_id);
            protoAdapter.encodeWithTag(protoWriter, 8, getUploadTokenResponseBody.expire_time);
            protoAdapter.encodeWithTag(protoWriter, 9, getUploadTokenResponseBody.current_time);
            protoWriter.writeBytes(getUploadTokenResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUploadTokenResponseBody, Builder> {
        public String access_key;
        public String current_time;
        public String expire_time;
        public List<String> hosts = Internal.newMutableList();
        public String secret_access_key;
        public String service_id;
        public String space_name;
        public String token;
        public MediaTokenType token_type;

        @Override // com.squareup.wire.Message.Builder
        public GetUploadTokenResponseBody build() {
            return new GetUploadTokenResponseBody(this.access_key, this.hosts, this.token, this.token_type, this.secret_access_key, this.space_name, this.service_id, this.expire_time, this.current_time, buildUnknownFields());
        }

        public Builder access_key(String str) {
            this.access_key = str;
            return this;
        }

        public Builder current_time(String str) {
            this.current_time = str;
            return this;
        }

        public Builder expire_time(String str) {
            this.expire_time = str;
            return this;
        }

        public Builder secret_access_key(String str) {
            this.secret_access_key = str;
            return this;
        }

        public Builder service_id(String str) {
            this.service_id = str;
            return this;
        }

        public Builder space_name(String str) {
            this.space_name = str;
            return this;
        }

        public Builder token(String str) {
            this.token = str;
            return this;
        }

        public Builder token_type(MediaTokenType mediaTokenType) {
            this.token_type = mediaTokenType;
            return this;
        }

        public Builder hosts(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.hosts = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.access_key = this.access_key;
        builder.hosts = Internal.copyOf("hosts", this.hosts);
        builder.token = this.token;
        builder.token_type = this.token_type;
        builder.secret_access_key = this.secret_access_key;
        builder.space_name = this.space_name;
        builder.service_id = this.service_id;
        builder.expire_time = this.expire_time;
        builder.current_time = this.current_time;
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
            String str = this.access_key;
            int iHashCode9 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode10 = (((iHashCode8 + iHashCode) * 37) + this.hosts.hashCode()) * 37;
            String str2 = this.token;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode10 + iHashCode2) * 37;
            MediaTokenType mediaTokenType = this.token_type;
            if (mediaTokenType != null) {
                iHashCode3 = mediaTokenType.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            String str3 = this.secret_access_key;
            if (str3 != null) {
                iHashCode4 = str3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            String str4 = this.space_name;
            if (str4 != null) {
                iHashCode5 = str4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            String str5 = this.service_id;
            if (str5 != null) {
                iHashCode6 = str5.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            String str6 = this.expire_time;
            if (str6 != null) {
                iHashCode7 = str6.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (i6 + iHashCode7) * 37;
            String str7 = this.current_time;
            if (str7 != null) {
                iHashCode9 = str7.hashCode();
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
        if (this.access_key != null) {
            sb.append(", access_key=");
            sb.append(this.access_key);
        }
        if (!this.hosts.isEmpty()) {
            sb.append(", hosts=");
            sb.append(this.hosts);
        }
        if (this.token != null) {
            sb.append(", token=");
            sb.append(this.token);
        }
        if (this.token_type != null) {
            sb.append(", token_type=");
            sb.append(this.token_type);
        }
        if (this.secret_access_key != null) {
            sb.append(", secret_access_key=");
            sb.append(this.secret_access_key);
        }
        if (this.space_name != null) {
            sb.append(", space_name=");
            sb.append(this.space_name);
        }
        if (this.service_id != null) {
            sb.append(", service_id=");
            sb.append(this.service_id);
        }
        if (this.expire_time != null) {
            sb.append(", expire_time=");
            sb.append(this.expire_time);
        }
        if (this.current_time != null) {
            sb.append(", current_time=");
            sb.append(this.current_time);
        }
        sb.replace(0, 2, "GetUploadTokenResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUploadTokenResponseBody)) {
            return false;
        }
        GetUploadTokenResponseBody getUploadTokenResponseBody = (GetUploadTokenResponseBody) obj;
        if (unknownFields().equals(getUploadTokenResponseBody.unknownFields()) && Internal.equals(this.access_key, getUploadTokenResponseBody.access_key) && this.hosts.equals(getUploadTokenResponseBody.hosts) && Internal.equals(this.token, getUploadTokenResponseBody.token) && Internal.equals(this.token_type, getUploadTokenResponseBody.token_type) && Internal.equals(this.secret_access_key, getUploadTokenResponseBody.secret_access_key) && Internal.equals(this.space_name, getUploadTokenResponseBody.space_name) && Internal.equals(this.service_id, getUploadTokenResponseBody.service_id) && Internal.equals(this.expire_time, getUploadTokenResponseBody.expire_time) && Internal.equals(this.current_time, getUploadTokenResponseBody.current_time)) {
            return true;
        }
        return false;
    }

    public GetUploadTokenResponseBody(String str, List<String> list, String str2, MediaTokenType mediaTokenType, String str3, String str4, String str5, String str6, String str7) {
        this(str, list, str2, mediaTokenType, str3, str4, str5, str6, str7, ByteString.EMPTY);
    }

    public GetUploadTokenResponseBody(String str, List<String> list, String str2, MediaTokenType mediaTokenType, String str3, String str4, String str5, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.access_key = str;
        this.hosts = Internal.immutableCopyOf("hosts", list);
        this.token = str2;
        this.token_type = mediaTokenType;
        this.secret_access_key = str3;
        this.space_name = str4;
        this.service_id = str5;
        this.expire_time = str6;
        this.current_time = str7;
    }
}
