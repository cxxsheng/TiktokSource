package com.ss.ugc.live.sdk.msg.unify.data.idl;

import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class UMGWUplinkPacket extends AndroidMessage<UMGWUplinkPacket, Builder> {
    public static final ProtoAdapter<UMGWUplinkPacket> ADAPTER;
    public static final Parcelable.Creator<UMGWUplinkPacket> CREATOR;
    public static final UMGWEventType DEFAULT_EVENT_TYPE;
    public static final Long DEFAULT_UNIQUE_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWEventData#ADAPTER", tag = 3)
    public final UMGWEventData event_data;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWEventType#ADAPTER", tag = 2)
    public final UMGWEventType event_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long unique_id;

    public static final class ProtoAdapter_UMGWUplinkPacket extends ProtoAdapter<UMGWUplinkPacket> {
        public ProtoAdapter_UMGWUplinkPacket() {
            super(FieldEncoding.LENGTH_DELIMITED, UMGWUplinkPacket.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UMGWUplinkPacket redact(UMGWUplinkPacket uMGWUplinkPacket) {
            Builder builderNewBuilder = uMGWUplinkPacket.newBuilder();
            UMGWEventData uMGWEventData = builderNewBuilder.event_data;
            if (uMGWEventData != null) {
                builderNewBuilder.event_data = UMGWEventData.ADAPTER.redact(uMGWEventData);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UMGWUplinkPacket uMGWUplinkPacket) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, uMGWUplinkPacket.unique_id) + UMGWEventType.ADAPTER.encodedSizeWithTag(2, uMGWUplinkPacket.event_type) + UMGWEventData.ADAPTER.encodedSizeWithTag(3, uMGWUplinkPacket.event_data) + uMGWUplinkPacket.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UMGWUplinkPacket decode(ProtoReader protoReader) {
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
                                builder.event_data(UMGWEventData.ADAPTER.decode(protoReader));
                            }
                        } else {
                            try {
                                builder.event_type(UMGWEventType.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.uni12.dat.idl3.UMGWUplinkPacket$ProtoAdapter_UMGWUplinkPacket", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        builder.unique_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UMGWUplinkPacket uMGWUplinkPacket) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, uMGWUplinkPacket.unique_id);
            UMGWEventType.ADAPTER.encodeWithTag(protoWriter, 2, uMGWUplinkPacket.event_type);
            UMGWEventData.ADAPTER.encodeWithTag(protoWriter, 3, uMGWUplinkPacket.event_data);
            protoWriter.writeBytes(uMGWUplinkPacket.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UMGWUplinkPacket, Builder> {
        public UMGWEventData event_data;
        public Long unique_id = 0L;
        public UMGWEventType event_type = UMGWEventType.FETCH;

        @Override // com.squareup.wire.Message.Builder
        public UMGWUplinkPacket build() {
            return new UMGWUplinkPacket(this.unique_id, this.event_type, this.event_data, buildUnknownFields());
        }

        public Builder event_data(UMGWEventData uMGWEventData) {
            this.event_data = uMGWEventData;
            return this;
        }

        public Builder event_type(UMGWEventType uMGWEventType) {
            this.event_type = uMGWEventType;
            return this;
        }

        public Builder unique_id(Long l) {
            this.unique_id = l;
            return this;
        }
    }

    static {
        ProtoAdapter_UMGWUplinkPacket protoAdapter_UMGWUplinkPacket = new ProtoAdapter_UMGWUplinkPacket();
        ADAPTER = protoAdapter_UMGWUplinkPacket;
        CREATOR = AndroidMessage.newCreator(protoAdapter_UMGWUplinkPacket);
        DEFAULT_UNIQUE_ID = 0L;
        DEFAULT_EVENT_TYPE = UMGWEventType.FETCH;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.unique_id = this.unique_id;
        builder.event_type = this.event_type;
        builder.event_data = this.event_data;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.unique_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            UMGWEventType uMGWEventType = this.event_type;
            if (uMGWEventType != null) {
                iHashCode2 = uMGWEventType.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            UMGWEventData uMGWEventData = this.event_data;
            if (uMGWEventData != null) {
                iHashCode4 = uMGWEventData.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.unique_id != null) {
            sb.append(", unique_id=");
            sb.append(this.unique_id);
        }
        if (this.event_type != null) {
            sb.append(", event_type=");
            sb.append(this.event_type);
        }
        if (this.event_data != null) {
            sb.append(", event_data=");
            sb.append(this.event_data);
        }
        sb.replace(0, 2, "UMGWUplinkPacket{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UMGWUplinkPacket)) {
            return false;
        }
        UMGWUplinkPacket uMGWUplinkPacket = (UMGWUplinkPacket) obj;
        if (unknownFields().equals(uMGWUplinkPacket.unknownFields()) && Internal.equals(this.unique_id, uMGWUplinkPacket.unique_id) && Internal.equals(this.event_type, uMGWUplinkPacket.event_type) && Internal.equals(this.event_data, uMGWUplinkPacket.event_data)) {
            return true;
        }
        return false;
    }

    public UMGWUplinkPacket(Long l, UMGWEventType uMGWEventType, UMGWEventData uMGWEventData) {
        this(l, uMGWEventType, uMGWEventData, ByteString.EMPTY);
    }

    public UMGWUplinkPacket(Long l, UMGWEventType uMGWEventType, UMGWEventData uMGWEventData, ByteString byteString) {
        super(ADAPTER, byteString);
        this.unique_id = l;
        this.event_type = uMGWEventType;
        this.event_data = uMGWEventData;
    }
}
