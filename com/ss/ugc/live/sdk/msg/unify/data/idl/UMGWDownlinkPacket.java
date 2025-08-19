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
public final class UMGWDownlinkPacket extends AndroidMessage<UMGWDownlinkPacket, Builder> {
    public static final ProtoAdapter<UMGWDownlinkPacket> ADAPTER;
    public static final Parcelable.Creator<UMGWDownlinkPacket> CREATOR;
    public static final UMGWEventType DEFAULT_EVENT_TYPE;
    public static final Long DEFAULT_STATUS_CODE;
    public static final Long DEFAULT_UNIQUE_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWEventData#ADAPTER", tag = 5)
    public final UMGWEventData event_data;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWEventType#ADAPTER", tag = 4)
    public final UMGWEventType event_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long unique_id;

    public static final class ProtoAdapter_UMGWDownlinkPacket extends ProtoAdapter<UMGWDownlinkPacket> {
        public ProtoAdapter_UMGWDownlinkPacket() {
            super(FieldEncoding.LENGTH_DELIMITED, UMGWDownlinkPacket.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UMGWDownlinkPacket redact(UMGWDownlinkPacket uMGWDownlinkPacket) {
            Builder builderNewBuilder = uMGWDownlinkPacket.newBuilder();
            UMGWEventData uMGWEventData = builderNewBuilder.event_data;
            if (uMGWEventData != null) {
                builderNewBuilder.event_data = UMGWEventData.ADAPTER.redact(uMGWEventData);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UMGWDownlinkPacket uMGWDownlinkPacket) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, uMGWDownlinkPacket.status_code) + ProtoAdapter.STRING.encodedSizeWithTag(2, uMGWDownlinkPacket.status_message) + protoAdapter.encodedSizeWithTag(3, uMGWDownlinkPacket.unique_id) + UMGWEventType.ADAPTER.encodedSizeWithTag(4, uMGWDownlinkPacket.event_type) + UMGWEventData.ADAPTER.encodedSizeWithTag(5, uMGWDownlinkPacket.event_data) + uMGWDownlinkPacket.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UMGWDownlinkPacket decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.event_data(UMGWEventData.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    try {
                                        builder.event_type(UMGWEventType.ADAPTER.decode(protoReader));
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.uni12.dat.idl3.UMGWDownlinkPacket$ProtoAdapter_UMGWDownlinkPacket", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    }
                                }
                            } else {
                                builder.unique_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.status_message(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.status_code(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UMGWDownlinkPacket uMGWDownlinkPacket) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, uMGWDownlinkPacket.status_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, uMGWDownlinkPacket.status_message);
            protoAdapter.encodeWithTag(protoWriter, 3, uMGWDownlinkPacket.unique_id);
            UMGWEventType.ADAPTER.encodeWithTag(protoWriter, 4, uMGWDownlinkPacket.event_type);
            UMGWEventData.ADAPTER.encodeWithTag(protoWriter, 5, uMGWDownlinkPacket.event_data);
            protoWriter.writeBytes(uMGWDownlinkPacket.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UMGWDownlinkPacket, Builder> {
        public UMGWEventData event_data;
        public Long status_code = 0L;
        public String status_message = "";
        public Long unique_id = 0L;
        public UMGWEventType event_type = UMGWEventType.FETCH;

        @Override // com.squareup.wire.Message.Builder
        public UMGWDownlinkPacket build() {
            return new UMGWDownlinkPacket(this.status_code, this.status_message, this.unique_id, this.event_type, this.event_data, buildUnknownFields());
        }

        public Builder event_data(UMGWEventData uMGWEventData) {
            this.event_data = uMGWEventData;
            return this;
        }

        public Builder event_type(UMGWEventType uMGWEventType) {
            this.event_type = uMGWEventType;
            return this;
        }

        public Builder status_code(Long l) {
            this.status_code = l;
            return this;
        }

        public Builder status_message(String str) {
            this.status_message = str;
            return this;
        }

        public Builder unique_id(Long l) {
            this.unique_id = l;
            return this;
        }
    }

    static {
        ProtoAdapter_UMGWDownlinkPacket protoAdapter_UMGWDownlinkPacket = new ProtoAdapter_UMGWDownlinkPacket();
        ADAPTER = protoAdapter_UMGWDownlinkPacket;
        CREATOR = AndroidMessage.newCreator(protoAdapter_UMGWDownlinkPacket);
        DEFAULT_STATUS_CODE = 0L;
        DEFAULT_UNIQUE_ID = 0L;
        DEFAULT_EVENT_TYPE = UMGWEventType.FETCH;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status_code = this.status_code;
        builder.status_message = this.status_message;
        builder.unique_id = this.unique_id;
        builder.event_type = this.event_type;
        builder.event_data = this.event_data;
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
            int iHashCode5 = unknownFields().hashCode() * 37;
            Long l = this.status_code;
            int iHashCode6 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            String str = this.status_message;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l2 = this.unique_id;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            UMGWEventType uMGWEventType = this.event_type;
            if (uMGWEventType != null) {
                iHashCode4 = uMGWEventType.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            UMGWEventData uMGWEventData = this.event_data;
            if (uMGWEventData != null) {
                iHashCode6 = uMGWEventData.hashCode();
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
        if (this.status_code != null) {
            sb.append(", status_code=");
            sb.append(this.status_code);
        }
        if (this.status_message != null) {
            sb.append(", status_message=");
            sb.append(this.status_message);
        }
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
        sb.replace(0, 2, "UMGWDownlinkPacket{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UMGWDownlinkPacket)) {
            return false;
        }
        UMGWDownlinkPacket uMGWDownlinkPacket = (UMGWDownlinkPacket) obj;
        if (unknownFields().equals(uMGWDownlinkPacket.unknownFields()) && Internal.equals(this.status_code, uMGWDownlinkPacket.status_code) && Internal.equals(this.status_message, uMGWDownlinkPacket.status_message) && Internal.equals(this.unique_id, uMGWDownlinkPacket.unique_id) && Internal.equals(this.event_type, uMGWDownlinkPacket.event_type) && Internal.equals(this.event_data, uMGWDownlinkPacket.event_data)) {
            return true;
        }
        return false;
    }

    public UMGWDownlinkPacket(Long l, String str, Long l2, UMGWEventType uMGWEventType, UMGWEventData uMGWEventData) {
        this(l, str, l2, uMGWEventType, uMGWEventData, ByteString.EMPTY);
    }

    public UMGWDownlinkPacket(Long l, String str, Long l2, UMGWEventType uMGWEventType, UMGWEventData uMGWEventData, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = l;
        this.status_message = str;
        this.unique_id = l2;
        this.event_type = uMGWEventType;
        this.event_data = uMGWEventData;
    }
}
