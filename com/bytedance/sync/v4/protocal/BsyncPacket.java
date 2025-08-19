package com.bytedance.sync.v4.protocal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BsyncPacket extends Message<BsyncPacket, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.PacketCtrl#ADAPTER", tag = 5)
    public final PacketCtrl ctrl;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.BsyncCursor#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final BsyncCursor cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long expire_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 256)
    public final Map<String, String> extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String logid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String msgid;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.BsyncPayload#ADAPTER", tag = 2)
    public final BsyncPayload payload;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.PacketStatus#ADAPTER", tag = 3)
    public final PacketStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 255)
    public final Long ts;
    public static final ProtoAdapter<BsyncPacket> ADAPTER = new ProtoAdapter_BsyncPacket();
    public static final PacketStatus DEFAULT_STATUS = PacketStatus.Full;
    public static final Long DEFAULT_EXPIRE_TS = 0L;
    public static final PacketCtrl DEFAULT_CTRL = PacketCtrl.Noop;
    public static final Long DEFAULT_TS = 0L;

    public static final class ProtoAdapter_BsyncPacket extends ProtoAdapter<BsyncPacket> {
        public final ProtoAdapter<Map<String, String>> extra;

        public ProtoAdapter_BsyncPacket() {
            super(FieldEncoding.LENGTH_DELIMITED, BsyncPacket.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.extra = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BsyncPacket redact(BsyncPacket bsyncPacket) {
            Builder builderNewBuilder = bsyncPacket.newBuilder();
            builderNewBuilder.cursor = BsyncCursor.ADAPTER.redact(builderNewBuilder.cursor);
            BsyncPayload bsyncPayload = builderNewBuilder.payload;
            if (bsyncPayload != null) {
                builderNewBuilder.payload = BsyncPayload.ADAPTER.redact(bsyncPayload);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BsyncPacket bsyncPacket) {
            int iEncodedSizeWithTag = BsyncCursor.ADAPTER.encodedSizeWithTag(1, bsyncPacket.cursor) + BsyncPayload.ADAPTER.encodedSizeWithTag(2, bsyncPacket.payload) + PacketStatus.ADAPTER.encodedSizeWithTag(3, bsyncPacket.status);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, bsyncPacket.expire_ts) + PacketCtrl.ADAPTER.encodedSizeWithTag(5, bsyncPacket.ctrl);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(6, bsyncPacket.msgid) + protoAdapter2.encodedSizeWithTag(7, bsyncPacket.logid) + protoAdapter.encodedSizeWithTag(255, bsyncPacket.ts) + this.extra.encodedSizeWithTag(256, bsyncPacket.extra) + bsyncPacket.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BsyncPacket decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 255) {
                        if (iNextTag != 256) {
                            switch (iNextTag) {
                                case 1:
                                    builder.cursor(BsyncCursor.ADAPTER.decode(protoReader));
                                    break;
                                case 2:
                                    builder.payload(BsyncPayload.ADAPTER.decode(protoReader));
                                    break;
                                case 3:
                                    try {
                                        builder.status(PacketStatus.ADAPTER.decode(protoReader));
                                        break;
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.sy.v4.protocal.BsyncPacket$ProtoAdapter_BsyncPacket", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                        break;
                                    }
                                case 4:
                                    builder.expire_ts(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 5:
                                    try {
                                        builder.ctrl(PacketCtrl.ADAPTER.decode(protoReader));
                                        break;
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.sy.v4.protocal.BsyncPacket$ProtoAdapter_BsyncPacket", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                        break;
                                    }
                                case 6:
                                    builder.msgid(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 7:
                                    builder.logid(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                default:
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    break;
                            }
                        } else {
                            builder.extra.putAll(this.extra.decode(protoReader));
                        }
                    } else {
                        builder.ts(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BsyncPacket bsyncPacket) {
            BsyncCursor.ADAPTER.encodeWithTag(protoWriter, 1, bsyncPacket.cursor);
            BsyncPayload.ADAPTER.encodeWithTag(protoWriter, 2, bsyncPacket.payload);
            PacketStatus.ADAPTER.encodeWithTag(protoWriter, 3, bsyncPacket.status);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 4, bsyncPacket.expire_ts);
            PacketCtrl.ADAPTER.encodeWithTag(protoWriter, 5, bsyncPacket.ctrl);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 6, bsyncPacket.msgid);
            protoAdapter2.encodeWithTag(protoWriter, 7, bsyncPacket.logid);
            protoAdapter.encodeWithTag(protoWriter, 255, bsyncPacket.ts);
            this.extra.encodeWithTag(protoWriter, 256, bsyncPacket.extra);
            protoWriter.writeBytes(bsyncPacket.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BsyncPacket, Builder> {
        public PacketCtrl ctrl;
        public BsyncCursor cursor;
        public Long expire_ts;
        public Map<String, String> extra = Internal.newMutableMap();
        public String logid;
        public String msgid;
        public BsyncPayload payload;
        public PacketStatus status;
        public Long ts;

        @Override // com.squareup.wire.Message.Builder
        public BsyncPacket build() {
            BsyncCursor bsyncCursor = this.cursor;
            if (bsyncCursor != null) {
                return new BsyncPacket(this.cursor, this.payload, this.status, this.expire_ts, this.ctrl, this.msgid, this.logid, this.ts, this.extra, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bsyncCursor, "cursor");
        }

        public Builder ctrl(PacketCtrl packetCtrl) {
            this.ctrl = packetCtrl;
            return this;
        }

        public Builder cursor(BsyncCursor bsyncCursor) {
            this.cursor = bsyncCursor;
            return this;
        }

        public Builder expire_ts(Long l) {
            this.expire_ts = l;
            return this;
        }

        public Builder logid(String str) {
            this.logid = str;
            return this;
        }

        public Builder msgid(String str) {
            this.msgid = str;
            return this;
        }

        public Builder payload(BsyncPayload bsyncPayload) {
            this.payload = bsyncPayload;
            return this;
        }

        public Builder status(PacketStatus packetStatus) {
            this.status = packetStatus;
            return this;
        }

        public Builder ts(Long l) {
            this.ts = l;
            return this;
        }

        public Builder extra(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.extra = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.payload = this.payload;
        builder.status = this.status;
        builder.expire_ts = this.expire_ts;
        builder.ctrl = this.ctrl;
        builder.msgid = this.msgid;
        builder.logid = this.logid;
        builder.ts = this.ts;
        builder.extra = Internal.copyOf(MiPushMessage.KEY_EXTRA, this.extra);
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
            int iHashCode7 = ((unknownFields().hashCode() * 37) + this.cursor.hashCode()) * 37;
            BsyncPayload bsyncPayload = this.payload;
            int iHashCode8 = 0;
            if (bsyncPayload != null) {
                iHashCode = bsyncPayload.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            PacketStatus packetStatus = this.status;
            if (packetStatus != null) {
                iHashCode2 = packetStatus.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.expire_ts;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            PacketCtrl packetCtrl = this.ctrl;
            if (packetCtrl != null) {
                iHashCode4 = packetCtrl.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str = this.msgid;
            if (str != null) {
                iHashCode5 = str.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str2 = this.logid;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l2 = this.ts;
            if (l2 != null) {
                iHashCode8 = l2.hashCode();
            }
            int iHashCode9 = ((i7 + iHashCode8) * 37) + this.extra.hashCode();
            this.hashCode = iHashCode9;
            return iHashCode9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", cursor=");
        sb.append(this.cursor);
        if (this.payload != null) {
            sb.append(", payload=");
            sb.append(this.payload);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.expire_ts != null) {
            sb.append(", expire_ts=");
            sb.append(this.expire_ts);
        }
        if (this.ctrl != null) {
            sb.append(", ctrl=");
            sb.append(this.ctrl);
        }
        if (this.msgid != null) {
            sb.append(", msgid=");
            sb.append(this.msgid);
        }
        if (this.logid != null) {
            sb.append(", logid=");
            sb.append(this.logid);
        }
        if (this.ts != null) {
            sb.append(", ts=");
            sb.append(this.ts);
        }
        if (!this.extra.isEmpty()) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "BsyncPacket{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BsyncPacket)) {
            return false;
        }
        BsyncPacket bsyncPacket = (BsyncPacket) obj;
        if (unknownFields().equals(bsyncPacket.unknownFields()) && this.cursor.equals(bsyncPacket.cursor) && Internal.equals(this.payload, bsyncPacket.payload) && Internal.equals(this.status, bsyncPacket.status) && Internal.equals(this.expire_ts, bsyncPacket.expire_ts) && Internal.equals(this.ctrl, bsyncPacket.ctrl) && Internal.equals(this.msgid, bsyncPacket.msgid) && Internal.equals(this.logid, bsyncPacket.logid) && Internal.equals(this.ts, bsyncPacket.ts) && this.extra.equals(bsyncPacket.extra)) {
            return true;
        }
        return false;
    }

    public BsyncPacket(BsyncCursor bsyncCursor, BsyncPayload bsyncPayload, PacketStatus packetStatus, Long l, PacketCtrl packetCtrl, String str, String str2, Long l2, Map<String, String> map) {
        this(bsyncCursor, bsyncPayload, packetStatus, l, packetCtrl, str, str2, l2, map, ByteString.EMPTY);
    }

    public BsyncPacket(BsyncCursor bsyncCursor, BsyncPayload bsyncPayload, PacketStatus packetStatus, Long l, PacketCtrl packetCtrl, String str, String str2, Long l2, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = bsyncCursor;
        this.payload = bsyncPayload;
        this.status = packetStatus;
        this.expire_ts = l;
        this.ctrl = packetCtrl;
        this.msgid = str;
        this.logid = str2;
        this.ts = l2;
        this.extra = Internal.immutableCopyOf(MiPushMessage.KEY_EXTRA, map);
    }
}
