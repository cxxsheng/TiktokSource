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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class HeartbeatPacket extends AndroidMessage<HeartbeatPacket, Builder> {
    public static final ProtoAdapter<HeartbeatPacket> ADAPTER;
    public static final Parcelable.Creator<HeartbeatPacket> CREATOR;
    public static final Long DEFAULT_ROOMID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long roomID;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.HeartbeatPacket$WrdsKeyVersion#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<WrdsKeyVersion> wrdsKeyVersions;

    public static final class WrdsKeyVersion extends AndroidMessage<WrdsKeyVersion, Builder> {
        public static final ProtoAdapter<WrdsKeyVersion> ADAPTER;
        public static final Parcelable.Creator<WrdsKeyVersion> CREATOR;
        public static final Long DEFAULT_VERSION;
        public static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String syncKey;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
        public final Long version;

        public static final class ProtoAdapter_WrdsKeyVersion extends ProtoAdapter<WrdsKeyVersion> {
            public ProtoAdapter_WrdsKeyVersion() {
                super(FieldEncoding.LENGTH_DELIMITED, WrdsKeyVersion.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public WrdsKeyVersion redact(WrdsKeyVersion wrdsKeyVersion) {
                Builder builderNewBuilder = wrdsKeyVersion.newBuilder();
                builderNewBuilder.clearUnknownFields();
                return builderNewBuilder.build();
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(WrdsKeyVersion wrdsKeyVersion) {
                return ProtoAdapter.STRING.encodedSizeWithTag(1, wrdsKeyVersion.syncKey) + ProtoAdapter.INT64.encodedSizeWithTag(2, wrdsKeyVersion.version) + wrdsKeyVersion.unknownFields().size();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            public WrdsKeyVersion decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long jBeginMessage = protoReader.beginMessage();
                while (true) {
                    int iNextTag = protoReader.nextTag();
                    if (iNextTag != -1) {
                        if (iNextTag != 1) {
                            if (iNextTag != 2) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.version(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.syncKey(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(jBeginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter protoWriter, WrdsKeyVersion wrdsKeyVersion) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, wrdsKeyVersion.syncKey);
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, wrdsKeyVersion.version);
                protoWriter.writeBytes(wrdsKeyVersion.unknownFields());
            }
        }

        public static final class Builder extends Message.Builder<WrdsKeyVersion, Builder> {
            public String syncKey = "";
            public Long version = 0L;

            @Override // com.squareup.wire.Message.Builder
            public WrdsKeyVersion build() {
                return new WrdsKeyVersion(this.syncKey, this.version, buildUnknownFields());
            }

            public Builder syncKey(String str) {
                this.syncKey = str;
                return this;
            }

            public Builder version(Long l) {
                this.version = l;
                return this;
            }
        }

        static {
            ProtoAdapter_WrdsKeyVersion protoAdapter_WrdsKeyVersion = new ProtoAdapter_WrdsKeyVersion();
            ADAPTER = protoAdapter_WrdsKeyVersion;
            CREATOR = AndroidMessage.newCreator(protoAdapter_WrdsKeyVersion);
            DEFAULT_VERSION = 0L;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.syncKey = this.syncKey;
            builder.version = this.version;
            builder.addUnknownFields(unknownFields());
            return builder;
        }

        public int hashCode() {
            int iHashCode;
            int i = this.hashCode;
            if (i == 0) {
                int iHashCode2 = unknownFields().hashCode() * 37;
                String str = this.syncKey;
                int iHashCode3 = 0;
                if (str != null) {
                    iHashCode = str.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i2 = (iHashCode2 + iHashCode) * 37;
                Long l = this.version;
                if (l != null) {
                    iHashCode3 = l.hashCode();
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
            if (this.syncKey != null) {
                sb.append(", syncKey=");
                sb.append(this.syncKey);
            }
            if (this.version != null) {
                sb.append(", version=");
                sb.append(this.version);
            }
            sb.replace(0, 2, "WrdsKeyVersion{");
            sb.append('}');
            return sb.toString();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WrdsKeyVersion)) {
                return false;
            }
            WrdsKeyVersion wrdsKeyVersion = (WrdsKeyVersion) obj;
            if (unknownFields().equals(wrdsKeyVersion.unknownFields()) && Internal.equals(this.syncKey, wrdsKeyVersion.syncKey) && Internal.equals(this.version, wrdsKeyVersion.version)) {
                return true;
            }
            return false;
        }

        public WrdsKeyVersion(String str, Long l) {
            this(str, l, ByteString.EMPTY);
        }

        public WrdsKeyVersion(String str, Long l, ByteString byteString) {
            super(ADAPTER, byteString);
            this.syncKey = str;
            this.version = l;
        }
    }

    public static final class ProtoAdapter_HeartbeatPacket extends ProtoAdapter<HeartbeatPacket> {
        public ProtoAdapter_HeartbeatPacket() {
            super(FieldEncoding.LENGTH_DELIMITED, HeartbeatPacket.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public HeartbeatPacket redact(HeartbeatPacket heartbeatPacket) {
            Builder builderNewBuilder = heartbeatPacket.newBuilder();
            Internal.redactElements(builderNewBuilder.wrdsKeyVersions, WrdsKeyVersion.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HeartbeatPacket heartbeatPacket) {
            return WrdsKeyVersion.ADAPTER.asRepeated().encodedSizeWithTag(1, heartbeatPacket.wrdsKeyVersions) + ProtoAdapter.INT64.encodedSizeWithTag(2, heartbeatPacket.roomID) + heartbeatPacket.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HeartbeatPacket decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.roomID(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.wrdsKeyVersions.add(WrdsKeyVersion.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HeartbeatPacket heartbeatPacket) {
            WrdsKeyVersion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, heartbeatPacket.wrdsKeyVersions);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, heartbeatPacket.roomID);
            protoWriter.writeBytes(heartbeatPacket.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<HeartbeatPacket, Builder> {
        public Long roomID = 0L;
        public List<WrdsKeyVersion> wrdsKeyVersions = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public HeartbeatPacket build() {
            return new HeartbeatPacket(this.wrdsKeyVersions, this.roomID, buildUnknownFields());
        }

        public Builder roomID(Long l) {
            this.roomID = l;
            return this;
        }

        public Builder wrdsKeyVersions(List<WrdsKeyVersion> list) {
            Internal.checkElementsNotNull(list);
            this.wrdsKeyVersions = list;
            return this;
        }
    }

    static {
        ProtoAdapter_HeartbeatPacket protoAdapter_HeartbeatPacket = new ProtoAdapter_HeartbeatPacket();
        ADAPTER = protoAdapter_HeartbeatPacket;
        CREATOR = AndroidMessage.newCreator(protoAdapter_HeartbeatPacket);
        DEFAULT_ROOMID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.wrdsKeyVersions = Internal.copyOf("wrdsKeyVersions", this.wrdsKeyVersions);
        builder.roomID = this.roomID;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.wrdsKeyVersions.hashCode()) * 37;
            Long l = this.roomID;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<WrdsKeyVersion> list = this.wrdsKeyVersions;
        if (list != null && !list.isEmpty()) {
            sb.append(", wrdsKeyVersions=");
            sb.append(this.wrdsKeyVersions);
        }
        if (this.roomID != null) {
            sb.append(", roomID=");
            sb.append(this.roomID);
        }
        sb.replace(0, 2, "HeartbeatPacket{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeartbeatPacket)) {
            return false;
        }
        HeartbeatPacket heartbeatPacket = (HeartbeatPacket) obj;
        if (unknownFields().equals(heartbeatPacket.unknownFields()) && this.wrdsKeyVersions.equals(heartbeatPacket.wrdsKeyVersions) && Internal.equals(this.roomID, heartbeatPacket.roomID)) {
            return true;
        }
        return false;
    }

    public HeartbeatPacket(List<WrdsKeyVersion> list, Long l) {
        this(list, l, ByteString.EMPTY);
    }

    public HeartbeatPacket(List<WrdsKeyVersion> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.wrdsKeyVersions = Internal.immutableCopyOf("wrdsKeyVersions", list);
        this.roomID = l;
    }
}
