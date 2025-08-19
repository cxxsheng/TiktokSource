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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ClientACKRequestBody extends Message<ClientACKRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long client_time_stamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public final Integer cmd;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String logid;

    @WireField(adapter = "com.bytedance.im.core.proto.NetworkType#ADAPTER", tag = 3)
    public final NetworkType network_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long server_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long start_time_stamp;

    @WireField(adapter = "com.bytedance.im.core.proto.MsgReportType#ADAPTER", tag = 7)
    public final MsgReportType type;
    public static final ProtoAdapter<ClientACKRequestBody> ADAPTER = new ProtoAdapter_ClientACKRequestBody();
    public static final Long DEFAULT_START_TIME_STAMP = 0L;
    public static final Integer DEFAULT_CMD = 0;
    public static final NetworkType DEFAULT_NETWORK_TYPE = NetworkType.UNKNOWN;
    public static final Long DEFAULT_CLIENT_TIME_STAMP = 0L;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final MsgReportType DEFAULT_TYPE = MsgReportType.NOT_USE;

    public static final class ProtoAdapter_ClientACKRequestBody extends ProtoAdapter<ClientACKRequestBody> {
        public ProtoAdapter_ClientACKRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClientACKRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClientACKRequestBody redact(ClientACKRequestBody clientACKRequestBody) {
            Builder builderNewBuilder = clientACKRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClientACKRequestBody clientACKRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, clientACKRequestBody.start_time_stamp) + ProtoAdapter.INT32.encodedSizeWithTag(2, clientACKRequestBody.cmd) + NetworkType.ADAPTER.encodedSizeWithTag(3, clientACKRequestBody.network_type) + ProtoAdapter.STRING.encodedSizeWithTag(4, clientACKRequestBody.logid) + protoAdapter.encodedSizeWithTag(5, clientACKRequestBody.client_time_stamp) + protoAdapter.encodedSizeWithTag(6, clientACKRequestBody.server_message_id) + MsgReportType.ADAPTER.encodedSizeWithTag(7, clientACKRequestBody.type) + clientACKRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClientACKRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.start_time_stamp(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.cmd(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            try {
                                builder.network_type(NetworkType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.cli12", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 4:
                            builder.logid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.client_time_stamp(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            try {
                                builder.type(MsgReportType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.cli12", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                break;
                            }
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
        public void encode(ProtoWriter protoWriter, ClientACKRequestBody clientACKRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, clientACKRequestBody.start_time_stamp);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, clientACKRequestBody.cmd);
            NetworkType.ADAPTER.encodeWithTag(protoWriter, 3, clientACKRequestBody.network_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, clientACKRequestBody.logid);
            protoAdapter.encodeWithTag(protoWriter, 5, clientACKRequestBody.client_time_stamp);
            protoAdapter.encodeWithTag(protoWriter, 6, clientACKRequestBody.server_message_id);
            MsgReportType.ADAPTER.encodeWithTag(protoWriter, 7, clientACKRequestBody.type);
            protoWriter.writeBytes(clientACKRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClientACKRequestBody, Builder> {
        public Long client_time_stamp;
        public Integer cmd;
        public String logid;
        public NetworkType network_type;
        public Long server_message_id;
        public Long start_time_stamp;
        public MsgReportType type;

        @Override // com.squareup.wire.Message.Builder
        public ClientACKRequestBody build() {
            Long l = this.start_time_stamp;
            if (l != null && this.cmd != null) {
                return new ClientACKRequestBody(this.start_time_stamp, this.cmd, this.network_type, this.logid, this.client_time_stamp, this.server_message_id, this.type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "start_time_stamp", this.cmd, "cmd");
        }

        public Builder client_time_stamp(Long l) {
            this.client_time_stamp = l;
            return this;
        }

        public Builder cmd(Integer num) {
            this.cmd = num;
            return this;
        }

        public Builder logid(String str) {
            this.logid = str;
            return this;
        }

        public Builder network_type(NetworkType networkType) {
            this.network_type = networkType;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder start_time_stamp(Long l) {
            this.start_time_stamp = l;
            return this;
        }

        public Builder type(MsgReportType msgReportType) {
            this.type = msgReportType;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.start_time_stamp = this.start_time_stamp;
        builder.cmd = this.cmd;
        builder.network_type = this.network_type;
        builder.logid = this.logid;
        builder.client_time_stamp = this.client_time_stamp;
        builder.server_message_id = this.server_message_id;
        builder.type = this.type;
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
            int iHashCode5 = ((((unknownFields().hashCode() * 37) + this.start_time_stamp.hashCode()) * 37) + this.cmd.hashCode()) * 37;
            NetworkType networkType = this.network_type;
            int iHashCode6 = 0;
            if (networkType != null) {
                iHashCode = networkType.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            String str = this.logid;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.client_time_stamp;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.server_message_id;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            MsgReportType msgReportType = this.type;
            if (msgReportType != null) {
                iHashCode6 = msgReportType.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", start_time_stamp=");
        sb.append(this.start_time_stamp);
        sb.append(", cmd=");
        sb.append(this.cmd);
        if (this.network_type != null) {
            sb.append(", network_type=");
            sb.append(this.network_type);
        }
        if (this.logid != null) {
            sb.append(", logid=");
            sb.append(this.logid);
        }
        if (this.client_time_stamp != null) {
            sb.append(", client_time_stamp=");
            sb.append(this.client_time_stamp);
        }
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        sb.replace(0, 2, "ClientACKRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientACKRequestBody)) {
            return false;
        }
        ClientACKRequestBody clientACKRequestBody = (ClientACKRequestBody) obj;
        if (unknownFields().equals(clientACKRequestBody.unknownFields()) && this.start_time_stamp.equals(clientACKRequestBody.start_time_stamp) && this.cmd.equals(clientACKRequestBody.cmd) && Internal.equals(this.network_type, clientACKRequestBody.network_type) && Internal.equals(this.logid, clientACKRequestBody.logid) && Internal.equals(this.client_time_stamp, clientACKRequestBody.client_time_stamp) && Internal.equals(this.server_message_id, clientACKRequestBody.server_message_id) && Internal.equals(this.type, clientACKRequestBody.type)) {
            return true;
        }
        return false;
    }

    public ClientACKRequestBody(Long l, Integer num, NetworkType networkType, String str, Long l2, Long l3, MsgReportType msgReportType) {
        this(l, num, networkType, str, l2, l3, msgReportType, ByteString.EMPTY);
    }

    public ClientACKRequestBody(Long l, Integer num, NetworkType networkType, String str, Long l2, Long l3, MsgReportType msgReportType, ByteString byteString) {
        super(ADAPTER, byteString);
        this.start_time_stamp = l;
        this.cmd = num;
        this.network_type = networkType;
        this.logid = str;
        this.client_time_stamp = l2;
        this.server_message_id = l3;
        this.type = msgReportType;
    }
}
