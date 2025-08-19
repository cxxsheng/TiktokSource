package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SyncTargetDevice extends AndroidMessage<SyncTargetDevice, Builder> {
    public static final ProtoAdapter<SyncTargetDevice> ADAPTER;
    public static final Parcelable.Creator<SyncTargetDevice> CREATOR;
    public static final Integer DEFAULT_APPID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer AppID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String DeviceID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String UserID;

    public static final class ProtoAdapter_SyncTargetDevice extends ProtoAdapter<SyncTargetDevice> {
        public ProtoAdapter_SyncTargetDevice() {
            super(FieldEncoding.LENGTH_DELIMITED, SyncTargetDevice.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SyncTargetDevice redact(SyncTargetDevice syncTargetDevice) {
            Builder builderNewBuilder = syncTargetDevice.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SyncTargetDevice syncTargetDevice) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, syncTargetDevice.AppID);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, syncTargetDevice.UserID) + protoAdapter.encodedSizeWithTag(3, syncTargetDevice.DeviceID) + syncTargetDevice.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SyncTargetDevice decode(ProtoReader protoReader) {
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
                                builder.DeviceID(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.UserID(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.AppID(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SyncTargetDevice syncTargetDevice) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, syncTargetDevice.AppID);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, syncTargetDevice.UserID);
            protoAdapter.encodeWithTag(protoWriter, 3, syncTargetDevice.DeviceID);
            protoWriter.writeBytes(syncTargetDevice.unknownFields());
        }
    }

    static {
        ProtoAdapter_SyncTargetDevice protoAdapter_SyncTargetDevice = new ProtoAdapter_SyncTargetDevice();
        ADAPTER = protoAdapter_SyncTargetDevice;
        CREATOR = AndroidMessage.newCreator(protoAdapter_SyncTargetDevice);
        DEFAULT_APPID = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.AppID = this.AppID;
        builder.UserID = this.UserID;
        builder.DeviceID = this.DeviceID;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<SyncTargetDevice, Builder> {
        public Integer AppID;
        public String DeviceID;
        public String UserID;

        @Override // com.squareup.wire.Message.Builder
        public SyncTargetDevice build() {
            String str = this.UserID;
            if (str != null) {
                return new SyncTargetDevice(this.AppID, this.UserID, this.DeviceID, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "UserID");
        }

        public Builder AppID(Integer num) {
            this.AppID = num;
            return this;
        }

        public Builder DeviceID(String str) {
            this.DeviceID = str;
            return this;
        }

        public Builder UserID(String str) {
            this.UserID = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.AppID;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode4 = (((iHashCode2 + iHashCode) * 37) + this.UserID.hashCode()) * 37;
            String str = this.DeviceID;
            if (str != null) {
                iHashCode3 = str.hashCode();
            }
            int i2 = iHashCode4 + iHashCode3;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.AppID != null) {
            sb.append(", AppID=");
            sb.append(this.AppID);
        }
        sb.append(", UserID=");
        sb.append(this.UserID);
        if (this.DeviceID != null) {
            sb.append(", DeviceID=");
            sb.append(this.DeviceID);
        }
        sb.replace(0, 2, "SyncTargetDevice{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SyncTargetDevice)) {
            return false;
        }
        SyncTargetDevice syncTargetDevice = (SyncTargetDevice) obj;
        if (unknownFields().equals(syncTargetDevice.unknownFields()) && Internal.equals(this.AppID, syncTargetDevice.AppID) && this.UserID.equals(syncTargetDevice.UserID) && Internal.equals(this.DeviceID, syncTargetDevice.DeviceID)) {
            return true;
        }
        return false;
    }

    public SyncTargetDevice(Integer num, String str, String str2) {
        this(num, str, str2, ByteString.EMPTY);
    }

    public SyncTargetDevice(Integer num, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.AppID = num;
        this.UserID = str;
        this.DeviceID = str2;
    }
}
