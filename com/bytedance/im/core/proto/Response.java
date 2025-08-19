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
public final class Response extends Message<Response, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ResponseBody#ADAPTER", tag = 6)
    public final ResponseBody body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer cmd;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String error_desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, String> headers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String log_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 110)
    public final String pdes_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long req_user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long request_arrived_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer retry_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long server_execution_end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long start_time_stamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status_code;
    public static final ProtoAdapter<Response> ADAPTER = new ProtoAdapter_Response();
    public static final Integer DEFAULT_CMD = 0;
    public static final Long DEFAULT_SEQUENCE_ID = 0L;
    public static final Integer DEFAULT_STATUS_CODE = 0;
    public static final Integer DEFAULT_INBOX_TYPE = 0;
    public static final Long DEFAULT_START_TIME_STAMP = 0L;
    public static final Long DEFAULT_REQUEST_ARRIVED_TIME = 0L;
    public static final Long DEFAULT_SERVER_EXECUTION_END_TIME = 0L;
    public static final Integer DEFAULT_RETRY_COUNT = 0;
    public static final Long DEFAULT_REQ_USER_ID = 0L;

    public static final class ProtoAdapter_Response extends ProtoAdapter<Response> {
        public final ProtoAdapter<Map<String, String>> headers;

        public ProtoAdapter_Response() {
            super(FieldEncoding.LENGTH_DELIMITED, Response.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.headers = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Response redact(Response response) {
            Builder builderNewBuilder = response.newBuilder();
            ResponseBody responseBody = builderNewBuilder.body;
            if (responseBody != null) {
                builderNewBuilder.body = ResponseBody.ADAPTER.redact(responseBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Response decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 110) {
                        switch (iNextTag) {
                            case 1:
                                builder.cmd(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 2:
                                builder.sequence_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 3:
                                builder.status_code(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 4:
                                builder.error_desc(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 5:
                                builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 6:
                                builder.body(ResponseBody.ADAPTER.decode(protoReader));
                                break;
                            case 7:
                                builder.log_id(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 8:
                                builder.headers.putAll(this.headers.decode(protoReader));
                                break;
                            case 9:
                                builder.start_time_stamp(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 10:
                                builder.request_arrived_time(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 11:
                                builder.server_execution_end_time(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 12:
                                builder.retry_count(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 13:
                                builder.req_user_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.pdes_key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Response response) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, response.cmd);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, response.sequence_id) + protoAdapter.encodedSizeWithTag(3, response.status_code);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, response.error_desc) + protoAdapter.encodedSizeWithTag(5, response.inbox_type) + ResponseBody.ADAPTER.encodedSizeWithTag(6, response.body) + protoAdapter3.encodedSizeWithTag(7, response.log_id) + this.headers.encodedSizeWithTag(8, response.headers) + protoAdapter2.encodedSizeWithTag(9, response.start_time_stamp) + protoAdapter2.encodedSizeWithTag(10, response.request_arrived_time) + protoAdapter2.encodedSizeWithTag(11, response.server_execution_end_time) + protoAdapter.encodedSizeWithTag(12, response.retry_count) + protoAdapter2.encodedSizeWithTag(13, response.req_user_id) + protoAdapter3.encodedSizeWithTag(110, response.pdes_key) + response.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Response response) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, response.cmd);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, response.sequence_id);
            protoAdapter.encodeWithTag(protoWriter, 3, response.status_code);
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            protoAdapter3.encodeWithTag(protoWriter, 4, response.error_desc);
            protoAdapter.encodeWithTag(protoWriter, 5, response.inbox_type);
            ResponseBody.ADAPTER.encodeWithTag(protoWriter, 6, response.body);
            protoAdapter3.encodeWithTag(protoWriter, 7, response.log_id);
            this.headers.encodeWithTag(protoWriter, 8, response.headers);
            protoAdapter2.encodeWithTag(protoWriter, 9, response.start_time_stamp);
            protoAdapter2.encodeWithTag(protoWriter, 10, response.request_arrived_time);
            protoAdapter2.encodeWithTag(protoWriter, 11, response.server_execution_end_time);
            protoAdapter.encodeWithTag(protoWriter, 12, response.retry_count);
            protoAdapter2.encodeWithTag(protoWriter, 13, response.req_user_id);
            protoAdapter3.encodeWithTag(protoWriter, 110, response.pdes_key);
            protoWriter.writeBytes(response.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Response, Builder> {
        public ResponseBody body;
        public Integer cmd;
        public String error_desc;
        public Map<String, String> headers = Internal.newMutableMap();
        public Integer inbox_type;
        public String log_id;
        public String pdes_key;
        public Long req_user_id;
        public Long request_arrived_time;
        public Integer retry_count;
        public Long sequence_id;
        public Long server_execution_end_time;
        public Long start_time_stamp;
        public Integer status_code;

        @Override // com.squareup.wire.Message.Builder
        public Response build() {
            return new Response(this.cmd, this.sequence_id, this.status_code, this.error_desc, this.inbox_type, this.body, this.log_id, this.headers, this.start_time_stamp, this.request_arrived_time, this.server_execution_end_time, this.retry_count, this.req_user_id, this.pdes_key, buildUnknownFields());
        }

        public Builder body(ResponseBody responseBody) {
            this.body = responseBody;
            return this;
        }

        public Builder cmd(Integer num) {
            this.cmd = num;
            return this;
        }

        public Builder error_desc(String str) {
            this.error_desc = str;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder log_id(String str) {
            this.log_id = str;
            return this;
        }

        public Builder pdes_key(String str) {
            this.pdes_key = str;
            return this;
        }

        public Builder req_user_id(Long l) {
            this.req_user_id = l;
            return this;
        }

        public Builder request_arrived_time(Long l) {
            this.request_arrived_time = l;
            return this;
        }

        public Builder retry_count(Integer num) {
            this.retry_count = num;
            return this;
        }

        public Builder sequence_id(Long l) {
            this.sequence_id = l;
            return this;
        }

        public Builder server_execution_end_time(Long l) {
            this.server_execution_end_time = l;
            return this;
        }

        public Builder start_time_stamp(Long l) {
            this.start_time_stamp = l;
            return this;
        }

        public Builder status_code(Integer num) {
            this.status_code = num;
            return this;
        }

        public Builder headers(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.headers = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd = this.cmd;
        builder.sequence_id = this.sequence_id;
        builder.status_code = this.status_code;
        builder.error_desc = this.error_desc;
        builder.inbox_type = this.inbox_type;
        builder.body = this.body;
        builder.log_id = this.log_id;
        builder.headers = Internal.copyOf("headers", this.headers);
        builder.start_time_stamp = this.start_time_stamp;
        builder.request_arrived_time = this.request_arrived_time;
        builder.server_execution_end_time = this.server_execution_end_time;
        builder.retry_count = this.retry_count;
        builder.req_user_id = this.req_user_id;
        builder.pdes_key = this.pdes_key;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode13 = unknownFields().hashCode() * 37;
            Integer num = this.cmd;
            int iHashCode14 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode13 + iHashCode) * 37;
            Long l = this.sequence_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.status_code;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.error_desc;
            if (str != null) {
                iHashCode4 = str.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num3 = this.inbox_type;
            if (num3 != null) {
                iHashCode5 = num3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            ResponseBody responseBody = this.body;
            if (responseBody != null) {
                iHashCode6 = responseBody.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str2 = this.log_id;
            if (str2 != null) {
                iHashCode7 = str2.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int iHashCode15 = (((i7 + iHashCode7) * 37) + this.headers.hashCode()) * 37;
            Long l2 = this.start_time_stamp;
            if (l2 != null) {
                iHashCode8 = l2.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i8 = (iHashCode15 + iHashCode8) * 37;
            Long l3 = this.request_arrived_time;
            if (l3 != null) {
                iHashCode9 = l3.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i9 = (i8 + iHashCode9) * 37;
            Long l4 = this.server_execution_end_time;
            if (l4 != null) {
                iHashCode10 = l4.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (i9 + iHashCode10) * 37;
            Integer num4 = this.retry_count;
            if (num4 != null) {
                iHashCode11 = num4.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            Long l5 = this.req_user_id;
            if (l5 != null) {
                iHashCode12 = l5.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i12 = (i11 + iHashCode12) * 37;
            String str3 = this.pdes_key;
            if (str3 != null) {
                iHashCode14 = str3.hashCode();
            }
            int i13 = i12 + iHashCode14;
            this.hashCode = i13;
            return i13;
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
        if (this.status_code != null) {
            sb.append(", status_code=");
            sb.append(this.status_code);
        }
        if (this.error_desc != null) {
            sb.append(", error_desc=");
            sb.append(this.error_desc);
        }
        if (this.inbox_type != null) {
            sb.append(", inbox_type=");
            sb.append(this.inbox_type);
        }
        if (this.body != null) {
            sb.append(", body=");
            sb.append(this.body);
        }
        if (this.log_id != null) {
            sb.append(", log_id=");
            sb.append(this.log_id);
        }
        if (!this.headers.isEmpty()) {
            sb.append(", headers=");
            sb.append(this.headers);
        }
        if (this.start_time_stamp != null) {
            sb.append(", start_time_stamp=");
            sb.append(this.start_time_stamp);
        }
        if (this.request_arrived_time != null) {
            sb.append(", request_arrived_time=");
            sb.append(this.request_arrived_time);
        }
        if (this.server_execution_end_time != null) {
            sb.append(", server_execution_end_time=");
            sb.append(this.server_execution_end_time);
        }
        if (this.retry_count != null) {
            sb.append(", retry_count=");
            sb.append(this.retry_count);
        }
        if (this.req_user_id != null) {
            sb.append(", req_user_id=");
            sb.append(this.req_user_id);
        }
        if (this.pdes_key != null) {
            sb.append(", pdes_key=");
            sb.append(this.pdes_key);
        }
        sb.replace(0, 2, "Response{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Response)) {
            return false;
        }
        Response response = (Response) obj;
        if (unknownFields().equals(response.unknownFields()) && Internal.equals(this.cmd, response.cmd) && Internal.equals(this.sequence_id, response.sequence_id) && Internal.equals(this.status_code, response.status_code) && Internal.equals(this.error_desc, response.error_desc) && Internal.equals(this.inbox_type, response.inbox_type) && Internal.equals(this.body, response.body) && Internal.equals(this.log_id, response.log_id) && this.headers.equals(response.headers) && Internal.equals(this.start_time_stamp, response.start_time_stamp) && Internal.equals(this.request_arrived_time, response.request_arrived_time) && Internal.equals(this.server_execution_end_time, response.server_execution_end_time) && Internal.equals(this.retry_count, response.retry_count) && Internal.equals(this.req_user_id, response.req_user_id) && Internal.equals(this.pdes_key, response.pdes_key)) {
            return true;
        }
        return false;
    }

    public Response(Integer num, Long l, Integer num2, String str, Integer num3, ResponseBody responseBody, String str2, Map<String, String> map, Long l2, Long l3, Long l4, Integer num4, Long l5, String str3) {
        this(num, l, num2, str, num3, responseBody, str2, map, l2, l3, l4, num4, l5, str3, ByteString.EMPTY);
    }

    public Response(Integer num, Long l, Integer num2, String str, Integer num3, ResponseBody responseBody, String str2, Map<String, String> map, Long l2, Long l3, Long l4, Integer num4, Long l5, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd = num;
        this.sequence_id = l;
        this.status_code = num2;
        this.error_desc = str;
        this.inbox_type = num3;
        this.body = responseBody;
        this.log_id = str2;
        this.headers = Internal.immutableCopyOf("headers", map);
        this.start_time_stamp = l2;
        this.request_arrived_time = l3;
        this.server_execution_end_time = l4;
        this.retry_count = num4;
        this.req_user_id = l5;
        this.pdes_key = str3;
    }
}
