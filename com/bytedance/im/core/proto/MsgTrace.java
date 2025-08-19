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
public final class MsgTrace extends Message<MsgTrace, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer connStatus;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Map<Integer, Long> metrics;

    @WireField(adapter = "com.bytedance.im.core.proto.MsgTracePath#ADAPTER", tag = 2)
    public final MsgTracePath path;
    public static final ProtoAdapter<MsgTrace> ADAPTER = new ProtoAdapter_MsgTrace();
    public static final MsgTracePath DEFAULT_PATH = MsgTracePath.FROM_UNKNOWN;
    public static final Integer DEFAULT_CONNSTATUS = 0;

    public static final class Builder extends Message.Builder<MsgTrace, Builder> {
        public Integer connStatus;
        public Map<Integer, Long> metrics = Internal.newMutableMap();
        public MsgTracePath path;

        @Override // com.squareup.wire.Message.Builder
        public MsgTrace build() {
            return new MsgTrace(this.metrics, this.path, this.connStatus, buildUnknownFields());
        }

        public Builder connStatus(Integer num) {
            this.connStatus = num;
            return this;
        }

        public Builder path(MsgTracePath msgTracePath) {
            this.path = msgTracePath;
            return this;
        }

        public Builder metrics(Map<Integer, Long> map) {
            Internal.checkElementsNotNull(map);
            this.metrics = map;
            return this;
        }
    }

    public static final class ProtoAdapter_MsgTrace extends ProtoAdapter<MsgTrace> {
        public final ProtoAdapter<Map<Integer, Long>> metrics;

        public ProtoAdapter_MsgTrace() {
            super(FieldEncoding.LENGTH_DELIMITED, MsgTrace.class);
            this.metrics = ProtoAdapter.newMapAdapter(ProtoAdapter.INT32, ProtoAdapter.INT64);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MsgTrace redact(MsgTrace msgTrace) {
            Builder builderNewBuilder = msgTrace.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MsgTrace msgTrace) {
            return this.metrics.encodedSizeWithTag(1, msgTrace.metrics) + MsgTracePath.ADAPTER.encodedSizeWithTag(2, msgTrace.path) + ProtoAdapter.INT32.encodedSizeWithTag(3, msgTrace.connStatus) + msgTrace.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MsgTrace decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.connStatus(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            try {
                                builder.path(MsgTracePath.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.msg24", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        builder.metrics.putAll(this.metrics.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MsgTrace msgTrace) {
            this.metrics.encodeWithTag(protoWriter, 1, msgTrace.metrics);
            MsgTracePath.ADAPTER.encodeWithTag(protoWriter, 2, msgTrace.path);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, msgTrace.connStatus);
            protoWriter.writeBytes(msgTrace.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.metrics = Internal.copyOf("metrics", this.metrics);
        builder.path = this.path;
        builder.connStatus = this.connStatus;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.metrics.hashCode()) * 37;
            MsgTracePath msgTracePath = this.path;
            int iHashCode3 = 0;
            if (msgTracePath != null) {
                iHashCode = msgTracePath.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num = this.connStatus;
            if (num != null) {
                iHashCode3 = num.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.metrics.isEmpty()) {
            sb.append(", metrics=");
            sb.append(this.metrics);
        }
        if (this.path != null) {
            sb.append(", path=");
            sb.append(this.path);
        }
        if (this.connStatus != null) {
            sb.append(", connStatus=");
            sb.append(this.connStatus);
        }
        sb.replace(0, 2, "MsgTrace{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MsgTrace)) {
            return false;
        }
        MsgTrace msgTrace = (MsgTrace) obj;
        if (unknownFields().equals(msgTrace.unknownFields()) && this.metrics.equals(msgTrace.metrics) && Internal.equals(this.path, msgTrace.path) && Internal.equals(this.connStatus, msgTrace.connStatus)) {
            return true;
        }
        return false;
    }

    public MsgTrace(Map<Integer, Long> map, MsgTracePath msgTracePath, Integer num) {
        this(map, msgTracePath, num, ByteString.EMPTY);
    }

    public MsgTrace(Map<Integer, Long> map, MsgTracePath msgTracePath, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.metrics = Internal.immutableCopyOf("metrics", map);
        this.path = msgTracePath;
        this.connStatus = num;
    }
}
