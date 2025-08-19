package com.ss.ugc.live.sdk.msg.data;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class SdkResponse extends AndroidMessage<SdkResponse, Builder> {
    public static final ProtoAdapter<SdkResponse> ADAPTER;
    public static final Parcelable.Creator<SdkResponse> CREATOR;
    public static final Long DEFAULT_FETCH_INTERVAL;
    public static final Integer DEFAULT_FETCH_TYPE;
    public static final Long DEFAULT_HEARTBEAT_DURATION;
    public static final Boolean DEFAULT_HISTORY_NO_MORE;
    public static final Boolean DEFAULT_NEED_ACK;
    public static final Long DEFAULT_NOW;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long fetch_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer fetch_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long heartbeat_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean history_no_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String internal_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String live_cursor;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.SdkMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SdkMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean need_ack;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long now;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String proxy_server;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String push_server;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String push_server_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, String> route_params;

    public static final class ProtoAdapter_SdkResponse extends ProtoAdapter<SdkResponse> {
        public final ProtoAdapter<Map<String, String>> route_params;

        public ProtoAdapter_SdkResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, SdkResponse.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.route_params = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SdkResponse redact(SdkResponse sdkResponse) {
            Builder builderNewBuilder = sdkResponse.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, SdkMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SdkResponse decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.messages.add(SdkMessage.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.cursor(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.fetch_interval(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.now(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.internal_ext(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.fetch_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.route_params.putAll(this.route_params.decode(protoReader));
                            break;
                        case 8:
                            builder.heartbeat_duration(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.need_ack(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 10:
                            builder.push_server(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.live_cursor(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.history_no_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 13:
                            builder.proxy_server(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.push_server_v2(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(SdkResponse sdkResponse) {
            int iEncodedSizeWithTag = SdkMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, sdkResponse.messages);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, sdkResponse.cursor);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, sdkResponse.fetch_interval) + protoAdapter2.encodedSizeWithTag(4, sdkResponse.now) + protoAdapter.encodedSizeWithTag(5, sdkResponse.internal_ext) + ProtoAdapter.INT32.encodedSizeWithTag(6, sdkResponse.fetch_type) + this.route_params.encodedSizeWithTag(7, sdkResponse.route_params) + protoAdapter2.encodedSizeWithTag(8, sdkResponse.heartbeat_duration);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(9, sdkResponse.need_ack) + protoAdapter.encodedSizeWithTag(10, sdkResponse.push_server) + protoAdapter.encodedSizeWithTag(11, sdkResponse.live_cursor) + protoAdapter3.encodedSizeWithTag(12, sdkResponse.history_no_more) + protoAdapter.encodedSizeWithTag(13, sdkResponse.proxy_server) + protoAdapter.encodedSizeWithTag(14, sdkResponse.push_server_v2) + sdkResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SdkResponse sdkResponse) {
            SdkMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, sdkResponse.messages);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, sdkResponse.cursor);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, sdkResponse.fetch_interval);
            protoAdapter2.encodeWithTag(protoWriter, 4, sdkResponse.now);
            protoAdapter.encodeWithTag(protoWriter, 5, sdkResponse.internal_ext);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, sdkResponse.fetch_type);
            this.route_params.encodeWithTag(protoWriter, 7, sdkResponse.route_params);
            protoAdapter2.encodeWithTag(protoWriter, 8, sdkResponse.heartbeat_duration);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            protoAdapter3.encodeWithTag(protoWriter, 9, sdkResponse.need_ack);
            protoAdapter.encodeWithTag(protoWriter, 10, sdkResponse.push_server);
            protoAdapter.encodeWithTag(protoWriter, 11, sdkResponse.live_cursor);
            protoAdapter3.encodeWithTag(protoWriter, 12, sdkResponse.history_no_more);
            protoAdapter.encodeWithTag(protoWriter, 13, sdkResponse.proxy_server);
            protoAdapter.encodeWithTag(protoWriter, 14, sdkResponse.push_server_v2);
            protoWriter.writeBytes(sdkResponse.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SdkResponse, Builder> {
        public Boolean history_no_more;
        public String live_cursor;
        public List<SdkMessage> messages;
        public Boolean need_ack;
        public String proxy_server;
        public String push_server;
        public String push_server_v2;
        public Map<String, String> route_params;
        public String cursor = "";
        public Long fetch_interval = 0L;
        public Long now = 0L;
        public String internal_ext = "";
        public Integer fetch_type = 0;
        public Long heartbeat_duration = 0L;

        public Builder() {
            Boolean bool = Boolean.FALSE;
            this.need_ack = bool;
            this.push_server = "";
            this.live_cursor = "";
            this.history_no_more = bool;
            this.proxy_server = "";
            this.push_server_v2 = "";
            this.messages = Internal.newMutableList();
            this.route_params = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public SdkResponse build() {
            return new SdkResponse(this.messages, this.cursor, this.fetch_interval, this.now, this.internal_ext, this.fetch_type, this.route_params, this.heartbeat_duration, this.need_ack, this.push_server, this.live_cursor, this.history_no_more, this.proxy_server, this.push_server_v2, buildUnknownFields());
        }

        public Builder cursor(String str) {
            this.cursor = str;
            return this;
        }

        public Builder fetch_interval(Long l) {
            this.fetch_interval = l;
            return this;
        }

        public Builder fetch_type(Integer num) {
            this.fetch_type = num;
            return this;
        }

        public Builder heartbeat_duration(Long l) {
            this.heartbeat_duration = l;
            return this;
        }

        public Builder history_no_more(Boolean bool) {
            this.history_no_more = bool;
            return this;
        }

        public Builder internal_ext(String str) {
            this.internal_ext = str;
            return this;
        }

        public Builder live_cursor(String str) {
            this.live_cursor = str;
            return this;
        }

        public Builder need_ack(Boolean bool) {
            this.need_ack = bool;
            return this;
        }

        public Builder now(Long l) {
            this.now = l;
            return this;
        }

        public Builder proxy_server(String str) {
            this.proxy_server = str;
            return this;
        }

        public Builder push_server(String str) {
            this.push_server = str;
            return this;
        }

        public Builder push_server_v2(String str) {
            this.push_server_v2 = str;
            return this;
        }

        public Builder messages(List<SdkMessage> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }

        public Builder route_params(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.route_params = map;
            return this;
        }
    }

    static {
        ProtoAdapter_SdkResponse protoAdapter_SdkResponse = new ProtoAdapter_SdkResponse();
        ADAPTER = protoAdapter_SdkResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_SdkResponse);
        DEFAULT_FETCH_INTERVAL = 0L;
        DEFAULT_NOW = 0L;
        DEFAULT_FETCH_TYPE = 0;
        DEFAULT_HEARTBEAT_DURATION = 0L;
        Boolean bool = Boolean.FALSE;
        DEFAULT_NEED_ACK = bool;
        DEFAULT_HISTORY_NO_MORE = bool;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.cursor = this.cursor;
        builder.fetch_interval = this.fetch_interval;
        builder.now = this.now;
        builder.internal_ext = this.internal_ext;
        builder.fetch_type = this.fetch_type;
        builder.route_params = Internal.copyOf("route_params", this.route_params);
        builder.heartbeat_duration = this.heartbeat_duration;
        builder.need_ack = this.need_ack;
        builder.push_server = this.push_server;
        builder.live_cursor = this.live_cursor;
        builder.history_no_more = this.history_no_more;
        builder.proxy_server = this.proxy_server;
        builder.push_server_v2 = this.push_server_v2;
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode12 = ((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37;
            String str = this.cursor;
            int iHashCode13 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode12 + iHashCode) * 37;
            Long l = this.fetch_interval;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.now;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.internal_ext;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num = this.fetch_type;
            if (num != null) {
                iHashCode5 = num.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int iHashCode14 = (((i5 + iHashCode5) * 37) + this.route_params.hashCode()) * 37;
            Long l3 = this.heartbeat_duration;
            if (l3 != null) {
                iHashCode6 = l3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (iHashCode14 + iHashCode6) * 37;
            Boolean bool = this.need_ack;
            if (bool != null) {
                iHashCode7 = bool.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i7 = (i6 + iHashCode7) * 37;
            String str3 = this.push_server;
            if (str3 != null) {
                iHashCode8 = str3.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int i8 = (i7 + iHashCode8) * 37;
            String str4 = this.live_cursor;
            if (str4 != null) {
                iHashCode9 = str4.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i9 = (i8 + iHashCode9) * 37;
            Boolean bool2 = this.history_no_more;
            if (bool2 != null) {
                iHashCode10 = bool2.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i10 = (i9 + iHashCode10) * 37;
            String str5 = this.proxy_server;
            if (str5 != null) {
                iHashCode11 = str5.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i11 = (i10 + iHashCode11) * 37;
            String str6 = this.push_server_v2;
            if (str6 != null) {
                iHashCode13 = str6.hashCode();
            }
            int i12 = i11 + iHashCode13;
            this.hashCode = i12;
            return i12;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<SdkMessage> list = this.messages;
        if (list != null && !list.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.fetch_interval != null) {
            sb.append(", fetch_interval=");
            sb.append(this.fetch_interval);
        }
        if (this.now != null) {
            sb.append(", now=");
            sb.append(this.now);
        }
        if (this.internal_ext != null) {
            sb.append(", internal_ext=");
            sb.append(this.internal_ext);
        }
        if (this.fetch_type != null) {
            sb.append(", fetch_type=");
            sb.append(this.fetch_type);
        }
        Map<String, String> map = this.route_params;
        if (map != null && !map.isEmpty()) {
            sb.append(", route_params=");
            sb.append(this.route_params);
        }
        if (this.heartbeat_duration != null) {
            sb.append(", heartbeat_duration=");
            sb.append(this.heartbeat_duration);
        }
        if (this.need_ack != null) {
            sb.append(", need_ack=");
            sb.append(this.need_ack);
        }
        if (this.push_server != null) {
            sb.append(", push_server=");
            sb.append(this.push_server);
        }
        if (this.live_cursor != null) {
            sb.append(", live_cursor=");
            sb.append(this.live_cursor);
        }
        if (this.history_no_more != null) {
            sb.append(", history_no_more=");
            sb.append(this.history_no_more);
        }
        if (this.proxy_server != null) {
            sb.append(", proxy_server=");
            sb.append(this.proxy_server);
        }
        if (this.push_server_v2 != null) {
            sb.append(", push_server_v2=");
            sb.append(this.push_server_v2);
        }
        sb.replace(0, 2, "SdkResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SdkResponse)) {
            return false;
        }
        SdkResponse sdkResponse = (SdkResponse) obj;
        if (unknownFields().equals(sdkResponse.unknownFields()) && this.messages.equals(sdkResponse.messages) && Internal.equals(this.cursor, sdkResponse.cursor) && Internal.equals(this.fetch_interval, sdkResponse.fetch_interval) && Internal.equals(this.now, sdkResponse.now) && Internal.equals(this.internal_ext, sdkResponse.internal_ext) && Internal.equals(this.fetch_type, sdkResponse.fetch_type) && this.route_params.equals(sdkResponse.route_params) && Internal.equals(this.heartbeat_duration, sdkResponse.heartbeat_duration) && Internal.equals(this.need_ack, sdkResponse.need_ack) && Internal.equals(this.push_server, sdkResponse.push_server) && Internal.equals(this.live_cursor, sdkResponse.live_cursor) && Internal.equals(this.history_no_more, sdkResponse.history_no_more) && Internal.equals(this.proxy_server, sdkResponse.proxy_server) && Internal.equals(this.push_server_v2, sdkResponse.push_server_v2)) {
            return true;
        }
        return false;
    }

    public SdkResponse(List<SdkMessage> list, String str, Long l, Long l2, String str2, Integer num, Map<String, String> map, Long l3, Boolean bool, String str3, String str4, Boolean bool2, String str5, String str6) {
        this(list, str, l, l2, str2, num, map, l3, bool, str3, str4, bool2, str5, str6, ByteString.EMPTY);
    }

    public SdkResponse(List<SdkMessage> list, String str, Long l, Long l2, String str2, Integer num, Map<String, String> map, Long l3, Boolean bool, String str3, String str4, Boolean bool2, String str5, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.cursor = str;
        this.fetch_interval = l;
        this.now = l2;
        this.internal_ext = str2;
        this.fetch_type = num;
        this.route_params = Internal.immutableCopyOf("route_params", map);
        this.heartbeat_duration = l3;
        this.need_ack = bool;
        this.push_server = str3;
        this.live_cursor = str4;
        this.history_no_more = bool2;
        this.proxy_server = str5;
        this.push_server_v2 = str6;
    }
}
