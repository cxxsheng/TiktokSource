package com.bytedance.im.core.proto;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.Exclude;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class Request extends Message<Request, Builder> {
    public static final String DEFAULT_TOKEN = "";
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GAS)
    public final String access;

    @WireField(adapter = "com.bytedance.im.core.proto.AuthType#ADAPTER", tag = 18)
    public final AuthType auth_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String biz;

    @WireField(adapter = "com.bytedance.im.core.proto.RequestBody#ADAPTER", tag = 8)
    public final RequestBody body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String build_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    @Exclude
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final String client_cert;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 101)
    public final String client_data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer cmd;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer config_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    @Exclude
    public final String device_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    @Exclude
    public final String device_platform;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    @Exclude
    public final String device_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final Map<String, String> headers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 103)
    public final String iter_version;

    @WireField(adapter = "com.bytedance.im.core.proto.MsgTrace#ADAPTER", tag = 19)
    public final MsgTrace msg_trace;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    @Exclude
    public final String os_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 110)
    public final Integer pdes_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 102)
    public final String ree_public_key;

    @WireField(adapter = "com.bytedance.im.core.proto.Refer#ADAPTER", tag = 5)
    public final Refer refer;

    @WireField(adapter = "com.bytedance.im.core.proto.HeaderValues#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final Map<String, HeaderValues> req_headers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_TILT)
    public final String request_sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer retry_count;

    @WireField(adapter = "com.bytedance.im.core.proto.Scene#ADAPTER", tag = 26)
    public final Scene scene;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String sdk_cert;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sdk_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 104)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    @Exclude
    public final String token;

    @WireField(adapter = "com.bytedance.im.core.proto.TokenInfo#ADAPTER", tag = MotionEventCompat.AXIS_LTRIGGER)
    public final TokenInfo token_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_BRAKE)
    public final String ts_sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String version_code;
    public static final ProtoAdapter<Request> ADAPTER = new ProtoAdapter_Request();
    public static final Integer DEFAULT_CMD = 0;
    public static final Long DEFAULT_SEQUENCE_ID = 0L;
    public static final Refer DEFAULT_REFER = Refer.REFER_NOT_USED;
    public static final Integer DEFAULT_INBOX_TYPE = 0;
    public static final Integer DEFAULT_CONFIG_ID = 0;
    public static final AuthType DEFAULT_AUTH_TYPE = AuthType.UNKNOWN_AUTH;
    public static final Integer DEFAULT_RETRY_COUNT = 0;
    public static final Long DEFAULT_TIMESTAMP = 0L;
    public static final Integer DEFAULT_PDES_VERSION = 0;

    public static final class ProtoAdapter_Request extends ProtoAdapter<Request> {
        public final ProtoAdapter<Map<String, String>> headers;
        public final ProtoAdapter<Map<String, HeaderValues>> req_headers;

        public ProtoAdapter_Request() {
            super(FieldEncoding.LENGTH_DELIMITED, Request.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.headers = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.req_headers = ProtoAdapter.newMapAdapter(protoAdapter, HeaderValues.ADAPTER);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Request redact(Request request) {
            Builder builderNewBuilder = request.newBuilder();
            RequestBody requestBody = builderNewBuilder.body;
            if (requestBody != null) {
                builderNewBuilder.body = RequestBody.ADAPTER.redact(requestBody);
            }
            TokenInfo tokenInfo = builderNewBuilder.token_info;
            if (tokenInfo != null) {
                builderNewBuilder.token_info = TokenInfo.ADAPTER.redact(tokenInfo);
            }
            MsgTrace msgTrace = builderNewBuilder.msg_trace;
            if (msgTrace != null) {
                builderNewBuilder.msg_trace = MsgTrace.ADAPTER.redact(msgTrace);
            }
            Scene scene = builderNewBuilder.scene;
            if (scene != null) {
                builderNewBuilder.scene = Scene.ADAPTER.redact(scene);
            }
            Internal.redactElements(builderNewBuilder.req_headers, HeaderValues.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Request request) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, request.cmd);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, request.sequence_id);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, request.sdk_version) + protoAdapter3.encodedSizeWithTag(4, request.token) + Refer.ADAPTER.encodedSizeWithTag(5, request.refer) + protoAdapter.encodedSizeWithTag(6, request.inbox_type) + protoAdapter3.encodedSizeWithTag(7, request.build_number) + RequestBody.ADAPTER.encodedSizeWithTag(8, request.body) + protoAdapter3.encodedSizeWithTag(9, request.device_id) + protoAdapter3.encodedSizeWithTag(10, request.channel) + protoAdapter3.encodedSizeWithTag(11, request.device_platform) + protoAdapter3.encodedSizeWithTag(12, request.device_type) + protoAdapter3.encodedSizeWithTag(13, request.os_version) + protoAdapter3.encodedSizeWithTag(14, request.version_code) + this.headers.encodedSizeWithTag(15, request.headers) + protoAdapter.encodedSizeWithTag(16, request.config_id) + TokenInfo.ADAPTER.encodedSizeWithTag(17, request.token_info) + AuthType.ADAPTER.encodedSizeWithTag(18, request.auth_type) + MsgTrace.ADAPTER.encodedSizeWithTag(19, request.msg_trace) + protoAdapter.encodedSizeWithTag(20, request.retry_count) + protoAdapter3.encodedSizeWithTag(21, request.biz) + protoAdapter3.encodedSizeWithTag(22, request.access) + protoAdapter3.encodedSizeWithTag(23, request.ts_sign) + protoAdapter3.encodedSizeWithTag(24, request.sdk_cert) + protoAdapter3.encodedSizeWithTag(25, request.request_sign) + Scene.ADAPTER.encodedSizeWithTag(26, request.scene) + this.req_headers.encodedSizeWithTag(30, request.req_headers) + protoAdapter3.encodedSizeWithTag(100, request.client_cert) + protoAdapter3.encodedSizeWithTag(101, request.client_data) + protoAdapter3.encodedSizeWithTag(102, request.ree_public_key) + protoAdapter3.encodedSizeWithTag(103, request.iter_version) + protoAdapter2.encodedSizeWithTag(104, request.timestamp) + protoAdapter.encodedSizeWithTag(110, request.pdes_version) + request.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Request decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 30) {
                        if (iNextTag != 110) {
                            switch (iNextTag) {
                                case 1:
                                    builder.cmd(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 2:
                                    builder.sequence_id(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 3:
                                    builder.sdk_version(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 4:
                                    builder.token(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 5:
                                    try {
                                        builder.refer(Refer.ADAPTER.decode(protoReader));
                                        break;
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.req25", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                        break;
                                    }
                                case 6:
                                    builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 7:
                                    builder.build_number(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 8:
                                    builder.body(RequestBody.ADAPTER.decode(protoReader));
                                    break;
                                case 9:
                                    builder.device_id(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 10:
                                    builder.channel(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 11:
                                    builder.device_platform(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 12:
                                    builder.device_type(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 13:
                                    builder.os_version(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 14:
                                    builder.version_code(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 15:
                                    builder.headers.putAll(this.headers.decode(protoReader));
                                    break;
                                case 16:
                                    builder.config_id(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                    builder.token_info(TokenInfo.ADAPTER.decode(protoReader));
                                    break;
                                case 18:
                                    try {
                                        builder.auth_type(AuthType.ADAPTER.decode(protoReader));
                                        break;
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.req25", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                        break;
                                    }
                                case 19:
                                    builder.msg_trace(MsgTrace.ADAPTER.decode(protoReader));
                                    break;
                                case 20:
                                    builder.retry_count(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 21:
                                    builder.biz(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case MotionEventCompat.AXIS_GAS /* 22 */:
                                    builder.access(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                    builder.ts_sign(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 24:
                                    builder.sdk_cert(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case MotionEventCompat.AXIS_TILT /* 25 */:
                                    builder.request_sign(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 26:
                                    builder.scene(Scene.ADAPTER.decode(protoReader));
                                    break;
                                default:
                                    switch (iNextTag) {
                                        case 100:
                                            builder.client_cert(ProtoAdapter.STRING.decode(protoReader));
                                            break;
                                        case 101:
                                            builder.client_data(ProtoAdapter.STRING.decode(protoReader));
                                            break;
                                        case 102:
                                            builder.ree_public_key(ProtoAdapter.STRING.decode(protoReader));
                                            break;
                                        case 103:
                                            builder.iter_version(ProtoAdapter.STRING.decode(protoReader));
                                            break;
                                        case 104:
                                            builder.timestamp(ProtoAdapter.INT64.decode(protoReader));
                                            break;
                                        default:
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            break;
                                    }
                            }
                        } else {
                            builder.pdes_version(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.req_headers.putAll(this.req_headers.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Request request) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, request.cmd);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, request.sequence_id);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            protoAdapter3.encodeWithTag(protoWriter, 3, request.sdk_version);
            protoAdapter3.encodeWithTag(protoWriter, 4, request.token);
            Refer.ADAPTER.encodeWithTag(protoWriter, 5, request.refer);
            protoAdapter.encodeWithTag(protoWriter, 6, request.inbox_type);
            protoAdapter3.encodeWithTag(protoWriter, 7, request.build_number);
            RequestBody.ADAPTER.encodeWithTag(protoWriter, 8, request.body);
            protoAdapter3.encodeWithTag(protoWriter, 9, request.device_id);
            protoAdapter3.encodeWithTag(protoWriter, 10, request.channel);
            protoAdapter3.encodeWithTag(protoWriter, 11, request.device_platform);
            protoAdapter3.encodeWithTag(protoWriter, 12, request.device_type);
            protoAdapter3.encodeWithTag(protoWriter, 13, request.os_version);
            protoAdapter3.encodeWithTag(protoWriter, 14, request.version_code);
            this.headers.encodeWithTag(protoWriter, 15, request.headers);
            protoAdapter.encodeWithTag(protoWriter, 16, request.config_id);
            TokenInfo.ADAPTER.encodeWithTag(protoWriter, 17, request.token_info);
            AuthType.ADAPTER.encodeWithTag(protoWriter, 18, request.auth_type);
            MsgTrace.ADAPTER.encodeWithTag(protoWriter, 19, request.msg_trace);
            protoAdapter.encodeWithTag(protoWriter, 20, request.retry_count);
            protoAdapter3.encodeWithTag(protoWriter, 21, request.biz);
            protoAdapter3.encodeWithTag(protoWriter, 22, request.access);
            protoAdapter3.encodeWithTag(protoWriter, 23, request.ts_sign);
            protoAdapter3.encodeWithTag(protoWriter, 24, request.sdk_cert);
            protoAdapter3.encodeWithTag(protoWriter, 25, request.request_sign);
            Scene.ADAPTER.encodeWithTag(protoWriter, 26, request.scene);
            this.req_headers.encodeWithTag(protoWriter, 30, request.req_headers);
            protoAdapter3.encodeWithTag(protoWriter, 100, request.client_cert);
            protoAdapter3.encodeWithTag(protoWriter, 101, request.client_data);
            protoAdapter3.encodeWithTag(protoWriter, 102, request.ree_public_key);
            protoAdapter3.encodeWithTag(protoWriter, 103, request.iter_version);
            protoAdapter2.encodeWithTag(protoWriter, 104, request.timestamp);
            protoAdapter.encodeWithTag(protoWriter, 110, request.pdes_version);
            protoWriter.writeBytes(request.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Request, Builder> {
        public String access;
        public AuthType auth_type;
        public String biz;
        public RequestBody body;
        public String build_number;
        public String channel;
        public String client_cert;
        public String client_data;
        public Integer cmd;
        public Integer config_id;
        public String device_id;
        public String device_platform;
        public String device_type;
        public Integer inbox_type;
        public String iter_version;
        public MsgTrace msg_trace;
        public String os_version;
        public Integer pdes_version;
        public String ree_public_key;
        public Refer refer;
        public String request_sign;
        public Integer retry_count;
        public Scene scene;
        public String sdk_cert;
        public String sdk_version;
        public Long sequence_id;
        public Long timestamp;
        public String token;
        public TokenInfo token_info;
        public String ts_sign;
        public String version_code;
        public Map<String, String> headers = Internal.newMutableMap();
        public Map<String, HeaderValues> req_headers = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public Request build() {
            return new Request(this.cmd, this.sequence_id, this.sdk_version, this.token, this.refer, this.inbox_type, this.build_number, this.body, this.device_id, this.channel, this.device_platform, this.device_type, this.os_version, this.version_code, this.headers, this.config_id, this.token_info, this.auth_type, this.msg_trace, this.retry_count, this.biz, this.access, this.ts_sign, this.sdk_cert, this.request_sign, this.scene, this.req_headers, this.client_cert, this.client_data, this.ree_public_key, this.iter_version, this.timestamp, this.pdes_version, buildUnknownFields());
        }

        public Builder access(String str) {
            this.access = str;
            return this;
        }

        public Builder auth_type(AuthType authType) {
            this.auth_type = authType;
            return this;
        }

        public Builder biz(String str) {
            this.biz = str;
            return this;
        }

        public Builder body(RequestBody requestBody) {
            this.body = requestBody;
            return this;
        }

        public Builder build_number(String str) {
            this.build_number = str;
            return this;
        }

        public Builder channel(String str) {
            this.channel = str;
            return this;
        }

        public Builder client_cert(String str) {
            this.client_cert = str;
            return this;
        }

        public Builder client_data(String str) {
            this.client_data = str;
            return this;
        }

        public Builder cmd(Integer num) {
            this.cmd = num;
            return this;
        }

        public Builder config_id(Integer num) {
            this.config_id = num;
            return this;
        }

        public Builder device_id(String str) {
            this.device_id = str;
            return this;
        }

        public Builder device_platform(String str) {
            this.device_platform = str;
            return this;
        }

        public Builder device_type(String str) {
            this.device_type = str;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder iter_version(String str) {
            this.iter_version = str;
            return this;
        }

        public Builder msg_trace(MsgTrace msgTrace) {
            this.msg_trace = msgTrace;
            return this;
        }

        public Builder os_version(String str) {
            this.os_version = str;
            return this;
        }

        public Builder pdes_version(Integer num) {
            this.pdes_version = num;
            return this;
        }

        public Builder ree_public_key(String str) {
            this.ree_public_key = str;
            return this;
        }

        public Builder refer(Refer refer) {
            this.refer = refer;
            return this;
        }

        public Builder request_sign(String str) {
            this.request_sign = str;
            return this;
        }

        public Builder retry_count(Integer num) {
            this.retry_count = num;
            return this;
        }

        public Builder scene(Scene scene) {
            this.scene = scene;
            return this;
        }

        public Builder sdk_cert(String str) {
            this.sdk_cert = str;
            return this;
        }

        public Builder sdk_version(String str) {
            this.sdk_version = str;
            return this;
        }

        public Builder sequence_id(Long l) {
            this.sequence_id = l;
            return this;
        }

        public Builder timestamp(Long l) {
            this.timestamp = l;
            return this;
        }

        public Builder token(String str) {
            this.token = str;
            return this;
        }

        public Builder token_info(TokenInfo tokenInfo) {
            this.token_info = tokenInfo;
            return this;
        }

        public Builder ts_sign(String str) {
            this.ts_sign = str;
            return this;
        }

        public Builder version_code(String str) {
            this.version_code = str;
            return this;
        }

        public Builder headers(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.headers = map;
            return this;
        }

        public Builder req_headers(Map<String, HeaderValues> map) {
            Internal.checkElementsNotNull(map);
            this.req_headers = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd = this.cmd;
        builder.sequence_id = this.sequence_id;
        builder.sdk_version = this.sdk_version;
        builder.token = this.token;
        builder.refer = this.refer;
        builder.inbox_type = this.inbox_type;
        builder.build_number = this.build_number;
        builder.body = this.body;
        builder.device_id = this.device_id;
        builder.channel = this.channel;
        builder.device_platform = this.device_platform;
        builder.device_type = this.device_type;
        builder.os_version = this.os_version;
        builder.version_code = this.version_code;
        builder.headers = Internal.copyOf("headers", this.headers);
        builder.config_id = this.config_id;
        builder.token_info = this.token_info;
        builder.auth_type = this.auth_type;
        builder.msg_trace = this.msg_trace;
        builder.retry_count = this.retry_count;
        builder.biz = this.biz;
        builder.access = this.access;
        builder.ts_sign = this.ts_sign;
        builder.sdk_cert = this.sdk_cert;
        builder.request_sign = this.request_sign;
        builder.scene = this.scene;
        builder.req_headers = Internal.copyOf("req_headers", this.req_headers);
        builder.client_cert = this.client_cert;
        builder.client_data = this.client_data;
        builder.ree_public_key = this.ree_public_key;
        builder.iter_version = this.iter_version;
        builder.timestamp = this.timestamp;
        builder.pdes_version = this.pdes_version;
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
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        int iHashCode22;
        int iHashCode23;
        int iHashCode24;
        int iHashCode25;
        int iHashCode26;
        int iHashCode27;
        int iHashCode28;
        int iHashCode29;
        int iHashCode30;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode31 = unknownFields().hashCode() * 37;
            Integer num = this.cmd;
            int iHashCode32 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode31 + iHashCode) * 37;
            Long l = this.sequence_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.sdk_version;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.token;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Refer refer = this.refer;
            if (refer != null) {
                iHashCode5 = refer.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.inbox_type;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str3 = this.build_number;
            if (str3 != null) {
                iHashCode7 = str3.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            RequestBody requestBody = this.body;
            if (requestBody != null) {
                iHashCode8 = requestBody.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i9 = (i8 + iHashCode8) * 37;
            String str4 = this.device_id;
            if (str4 != null) {
                iHashCode9 = str4.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i10 = (i9 + iHashCode9) * 37;
            String str5 = this.channel;
            if (str5 != null) {
                iHashCode10 = str5.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i11 = (i10 + iHashCode10) * 37;
            String str6 = this.device_platform;
            if (str6 != null) {
                iHashCode11 = str6.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i12 = (i11 + iHashCode11) * 37;
            String str7 = this.device_type;
            if (str7 != null) {
                iHashCode12 = str7.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i13 = (i12 + iHashCode12) * 37;
            String str8 = this.os_version;
            if (str8 != null) {
                iHashCode13 = str8.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i14 = (i13 + iHashCode13) * 37;
            String str9 = this.version_code;
            if (str9 != null) {
                iHashCode14 = str9.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int iHashCode33 = (((i14 + iHashCode14) * 37) + this.headers.hashCode()) * 37;
            Integer num3 = this.config_id;
            if (num3 != null) {
                iHashCode15 = num3.hashCode();
            } else {
                iHashCode15 = 0;
            }
            int i15 = (iHashCode33 + iHashCode15) * 37;
            TokenInfo tokenInfo = this.token_info;
            if (tokenInfo != null) {
                iHashCode16 = tokenInfo.hashCode();
            } else {
                iHashCode16 = 0;
            }
            int i16 = (i15 + iHashCode16) * 37;
            AuthType authType = this.auth_type;
            if (authType != null) {
                iHashCode17 = authType.hashCode();
            } else {
                iHashCode17 = 0;
            }
            int i17 = (i16 + iHashCode17) * 37;
            MsgTrace msgTrace = this.msg_trace;
            if (msgTrace != null) {
                iHashCode18 = msgTrace.hashCode();
            } else {
                iHashCode18 = 0;
            }
            int i18 = (i17 + iHashCode18) * 37;
            Integer num4 = this.retry_count;
            if (num4 != null) {
                iHashCode19 = num4.hashCode();
            } else {
                iHashCode19 = 0;
            }
            int i19 = (i18 + iHashCode19) * 37;
            String str10 = this.biz;
            if (str10 != null) {
                iHashCode20 = str10.hashCode();
            } else {
                iHashCode20 = 0;
            }
            int i20 = (i19 + iHashCode20) * 37;
            String str11 = this.access;
            if (str11 != null) {
                iHashCode21 = str11.hashCode();
            } else {
                iHashCode21 = 0;
            }
            int i21 = (i20 + iHashCode21) * 37;
            String str12 = this.ts_sign;
            if (str12 != null) {
                iHashCode22 = str12.hashCode();
            } else {
                iHashCode22 = 0;
            }
            int i22 = (i21 + iHashCode22) * 37;
            String str13 = this.sdk_cert;
            if (str13 != null) {
                iHashCode23 = str13.hashCode();
            } else {
                iHashCode23 = 0;
            }
            int i23 = (i22 + iHashCode23) * 37;
            String str14 = this.request_sign;
            if (str14 != null) {
                iHashCode24 = str14.hashCode();
            } else {
                iHashCode24 = 0;
            }
            int i24 = (i23 + iHashCode24) * 37;
            Scene scene = this.scene;
            if (scene != null) {
                iHashCode25 = scene.hashCode();
            } else {
                iHashCode25 = 0;
            }
            int iHashCode34 = (((i24 + iHashCode25) * 37) + this.req_headers.hashCode()) * 37;
            String str15 = this.client_cert;
            if (str15 != null) {
                iHashCode26 = str15.hashCode();
            } else {
                iHashCode26 = 0;
            }
            int i25 = (iHashCode34 + iHashCode26) * 37;
            String str16 = this.client_data;
            if (str16 != null) {
                iHashCode27 = str16.hashCode();
            } else {
                iHashCode27 = 0;
            }
            int i26 = (i25 + iHashCode27) * 37;
            String str17 = this.ree_public_key;
            if (str17 != null) {
                iHashCode28 = str17.hashCode();
            } else {
                iHashCode28 = 0;
            }
            int i27 = (i26 + iHashCode28) * 37;
            String str18 = this.iter_version;
            if (str18 != null) {
                iHashCode29 = str18.hashCode();
            } else {
                iHashCode29 = 0;
            }
            int i28 = (i27 + iHashCode29) * 37;
            Long l2 = this.timestamp;
            if (l2 != null) {
                iHashCode30 = l2.hashCode();
            } else {
                iHashCode30 = 0;
            }
            int i29 = (i28 + iHashCode30) * 37;
            Integer num5 = this.pdes_version;
            if (num5 != null) {
                iHashCode32 = num5.hashCode();
            }
            int i30 = i29 + iHashCode32;
            this.hashCode = i30;
            return i30;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cmd != null) {
            sb.append(", cmd=");
            sb.append(this.cmd);
        }
        if (this.sequence_id != null) {
            sb.append(", sequence_id=");
            sb.append(this.sequence_id);
        }
        if (this.sdk_version != null) {
            sb.append(", sdk_version=");
            sb.append(this.sdk_version);
        }
        if (this.refer != null) {
            sb.append(", refer=");
            sb.append(this.refer);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        if (this.build_number != null) {
            sb.append(", build_number=");
            sb.append(this.build_number);
        }
        if (this.body != null) {
            sb.append(", body=");
            sb.append(this.body);
        }
        if (this.version_code != null) {
            sb.append(", version_code=");
            sb.append(this.version_code);
        }
        if (!this.headers.isEmpty()) {
            sb.append(", headers=");
            sb.append(this.headers);
        }
        if (this.config_id != null) {
            sb.append(", config_id=");
            sb.append(this.config_id);
        }
        if (this.token_info != null) {
            sb.append(", token_info=");
            sb.append(this.token_info);
        }
        if (this.auth_type != null) {
            sb.append(", auth_type=");
            sb.append(this.auth_type);
        }
        if (this.msg_trace != null) {
            sb.append(", msg_trace=");
            sb.append(this.msg_trace);
        }
        if (this.retry_count != null) {
            sb.append(", retry_count=");
            sb.append(this.retry_count);
        }
        if (this.biz != null) {
            sb.append(", biz=");
            sb.append(this.biz);
        }
        if (this.access != null) {
            sb.append(", access=");
            sb.append(this.access);
        }
        if (this.ts_sign != null) {
            sb.append(", ts_sign=");
            sb.append(this.ts_sign);
        }
        if (this.sdk_cert != null) {
            sb.append(", sdk_cert=");
            sb.append(this.sdk_cert);
        }
        if (this.request_sign != null) {
            sb.append(", request_sign=");
            sb.append(this.request_sign);
        }
        if (this.scene != null) {
            sb.append(", scene=");
            sb.append(this.scene);
        }
        if (!this.req_headers.isEmpty()) {
            sb.append(", req_headers=");
            sb.append(this.req_headers);
        }
        if (this.client_cert != null) {
            sb.append(", client_cert=");
            sb.append(this.client_cert);
        }
        if (this.client_data != null) {
            sb.append(", client_data=");
            sb.append(this.client_data);
        }
        if (this.ree_public_key != null) {
            sb.append(", ree_public_key=");
            sb.append(this.ree_public_key);
        }
        if (this.iter_version != null) {
            sb.append(", iter_version=");
            sb.append(this.iter_version);
        }
        if (this.timestamp != null) {
            sb.append(", timestamp=");
            sb.append(this.timestamp);
        }
        if (this.pdes_version != null) {
            sb.append(", pdes_version=");
            sb.append(this.pdes_version);
        }
        sb.replace(0, 2, "Request{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Request)) {
            return false;
        }
        Request request = (Request) obj;
        if (unknownFields().equals(request.unknownFields()) && Internal.equals(this.cmd, request.cmd) && Internal.equals(this.sequence_id, request.sequence_id) && Internal.equals(this.sdk_version, request.sdk_version) && Internal.equals(this.token, request.token) && Internal.equals(this.refer, request.refer) && Internal.equals(this.inbox_type, request.inbox_type) && Internal.equals(this.build_number, request.build_number) && Internal.equals(this.body, request.body) && Internal.equals(this.device_id, request.device_id) && Internal.equals(this.channel, request.channel) && Internal.equals(this.device_platform, request.device_platform) && Internal.equals(this.device_type, request.device_type) && Internal.equals(this.os_version, request.os_version) && Internal.equals(this.version_code, request.version_code) && this.headers.equals(request.headers) && Internal.equals(this.config_id, request.config_id) && Internal.equals(this.token_info, request.token_info) && Internal.equals(this.auth_type, request.auth_type) && Internal.equals(this.msg_trace, request.msg_trace) && Internal.equals(this.retry_count, request.retry_count) && Internal.equals(this.biz, request.biz) && Internal.equals(this.access, request.access) && Internal.equals(this.ts_sign, request.ts_sign) && Internal.equals(this.sdk_cert, request.sdk_cert) && Internal.equals(this.request_sign, request.request_sign) && Internal.equals(this.scene, request.scene) && this.req_headers.equals(request.req_headers) && Internal.equals(this.client_cert, request.client_cert) && Internal.equals(this.client_data, request.client_data) && Internal.equals(this.ree_public_key, request.ree_public_key) && Internal.equals(this.iter_version, request.iter_version) && Internal.equals(this.timestamp, request.timestamp) && Internal.equals(this.pdes_version, request.pdes_version)) {
            return true;
        }
        return false;
    }

    public Request(Integer num, Long l, String str, String str2, Refer refer, Integer num2, String str3, RequestBody requestBody, String str4, String str5, String str6, String str7, String str8, String str9, Map<String, String> map, Integer num3, TokenInfo tokenInfo, AuthType authType, MsgTrace msgTrace, Integer num4, String str10, String str11, String str12, String str13, String str14, Scene scene, Map<String, HeaderValues> map2, String str15, String str16, String str17, String str18, Long l2, Integer num5) {
        this(num, l, str, str2, refer, num2, str3, requestBody, str4, str5, str6, str7, str8, str9, map, num3, tokenInfo, authType, msgTrace, num4, str10, str11, str12, str13, str14, scene, map2, str15, str16, str17, str18, l2, num5, ByteString.EMPTY);
    }

    public Request(Integer num, Long l, String str, String str2, Refer refer, Integer num2, String str3, RequestBody requestBody, String str4, String str5, String str6, String str7, String str8, String str9, Map<String, String> map, Integer num3, TokenInfo tokenInfo, AuthType authType, MsgTrace msgTrace, Integer num4, String str10, String str11, String str12, String str13, String str14, Scene scene, Map<String, HeaderValues> map2, String str15, String str16, String str17, String str18, Long l2, Integer num5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd = num;
        this.sequence_id = l;
        this.sdk_version = str;
        this.token = str2;
        this.refer = refer;
        this.inbox_type = num2;
        this.build_number = str3;
        this.body = requestBody;
        this.device_id = str4;
        this.channel = str5;
        this.device_platform = str6;
        this.device_type = str7;
        this.os_version = str8;
        this.version_code = str9;
        this.headers = Internal.immutableCopyOf("headers", map);
        this.config_id = num3;
        this.token_info = tokenInfo;
        this.auth_type = authType;
        this.msg_trace = msgTrace;
        this.retry_count = num4;
        this.biz = str10;
        this.access = str11;
        this.ts_sign = str12;
        this.sdk_cert = str13;
        this.request_sign = str14;
        this.scene = scene;
        this.req_headers = Internal.immutableCopyOf("req_headers", map2);
        this.client_cert = str15;
        this.client_data = str16;
        this.ree_public_key = str17;
        this.iter_version = str18;
        this.timestamp = l2;
        this.pdes_version = num5;
    }
}
