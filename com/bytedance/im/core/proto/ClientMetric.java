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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ClientMetric extends Message<ClientMetric, Builder> {
    public static final ProtoAdapter<ClientMetric> ADAPTER = new ProtoAdapter_ClientMetric();
    public static final ClientMetricType DEFAULT_METRIC_TYPE = ClientMetricType.COUNTER;
    public static final Long DEFAULT_V = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String k;

    @WireField(adapter = "com.bytedance.im.core.proto.ClientMetricType#ADAPTER", tag = 1)
    public final ClientMetricType metric_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long v;

    public static final class ProtoAdapter_ClientMetric extends ProtoAdapter<ClientMetric> {
        public final ProtoAdapter<Map<String, String>> tags;

        public ProtoAdapter_ClientMetric() {
            super(FieldEncoding.LENGTH_DELIMITED, ClientMetric.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.tags = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClientMetric redact(ClientMetric clientMetric) {
            Builder builderNewBuilder = clientMetric.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClientMetric clientMetric) {
            return ClientMetricType.ADAPTER.encodedSizeWithTag(1, clientMetric.metric_type) + ProtoAdapter.STRING.encodedSizeWithTag(2, clientMetric.k) + ProtoAdapter.INT64.encodedSizeWithTag(3, clientMetric.v) + this.tags.encodedSizeWithTag(4, clientMetric.tags) + clientMetric.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClientMetric decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.tags.putAll(this.tags.decode(protoReader));
                                }
                            } else {
                                builder.v(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.k(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.metric_type(ClientMetricType.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.cli21", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClientMetric clientMetric) {
            ClientMetricType.ADAPTER.encodeWithTag(protoWriter, 1, clientMetric.metric_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, clientMetric.k);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, clientMetric.v);
            this.tags.encodeWithTag(protoWriter, 4, clientMetric.tags);
            protoWriter.writeBytes(clientMetric.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClientMetric, Builder> {
        public String k;
        public ClientMetricType metric_type;
        public Map<String, String> tags = Internal.newMutableMap();
        public Long v;

        @Override // com.squareup.wire.Message.Builder
        public ClientMetric build() {
            return new ClientMetric(this.metric_type, this.k, this.v, this.tags, buildUnknownFields());
        }

        public Builder k(String str) {
            this.k = str;
            return this;
        }

        public Builder metric_type(ClientMetricType clientMetricType) {
            this.metric_type = clientMetricType;
            return this;
        }

        public Builder v(Long l) {
            this.v = l;
            return this;
        }

        public Builder tags(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.tags = map;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            ClientMetricType clientMetricType = this.metric_type;
            int iHashCode4 = 0;
            if (clientMetricType != null) {
                iHashCode = clientMetricType.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            String str = this.k;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.v;
            if (l != null) {
                iHashCode4 = l.hashCode();
            }
            int iHashCode5 = ((i3 + iHashCode4) * 37) + this.tags.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.metric_type = this.metric_type;
        builder.k = this.k;
        builder.v = this.v;
        builder.tags = Internal.copyOf("tags", this.tags);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.metric_type != null) {
            sb.append(", metric_type=");
            sb.append(this.metric_type);
        }
        if (this.k != null) {
            sb.append(", k=");
            sb.append(this.k);
        }
        if (this.v != null) {
            sb.append(", v=");
            sb.append(this.v);
        }
        if (!this.tags.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        sb.replace(0, 2, "ClientMetric{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientMetric)) {
            return false;
        }
        ClientMetric clientMetric = (ClientMetric) obj;
        if (unknownFields().equals(clientMetric.unknownFields()) && Internal.equals(this.metric_type, clientMetric.metric_type) && Internal.equals(this.k, clientMetric.k) && Internal.equals(this.v, clientMetric.v) && this.tags.equals(clientMetric.tags)) {
            return true;
        }
        return false;
    }

    public ClientMetric(ClientMetricType clientMetricType, String str, Long l, Map<String, String> map) {
        this(clientMetricType, str, l, map, ByteString.EMPTY);
    }

    public ClientMetric(ClientMetricType clientMetricType, String str, Long l, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.metric_type = clientMetricType;
        this.k = str;
        this.v = l;
        this.tags = Internal.immutableCopyOf("tags", map);
    }
}
