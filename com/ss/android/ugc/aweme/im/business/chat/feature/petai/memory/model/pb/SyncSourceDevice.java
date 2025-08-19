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
public final class SyncSourceDevice extends AndroidMessage<SyncSourceDevice, Builder> {
    public static final ProtoAdapter<SyncSourceDevice> ADAPTER;
    public static final Parcelable.Creator<SyncSourceDevice> CREATOR;
    public static final Integer DEFAULT_APPID;
    public static final Long DEFAULT_VERSION;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public final Integer AppID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public final String DeviceID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public final String Platform;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String UserID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public final Long Version;

    public static final class ProtoAdapter_SyncSourceDevice extends ProtoAdapter<SyncSourceDevice> {
        public ProtoAdapter_SyncSourceDevice() {
            super(FieldEncoding.LENGTH_DELIMITED, SyncSourceDevice.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SyncSourceDevice redact(SyncSourceDevice syncSourceDevice) {
            Builder builderNewBuilder = syncSourceDevice.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SyncSourceDevice syncSourceDevice) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, syncSourceDevice.AppID);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, syncSourceDevice.UserID) + protoAdapter.encodedSizeWithTag(3, syncSourceDevice.DeviceID) + protoAdapter.encodedSizeWithTag(4, syncSourceDevice.Platform) + ProtoAdapter.INT64.encodedSizeWithTag(5, syncSourceDevice.Version) + syncSourceDevice.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SyncSourceDevice decode(ProtoReader protoReader) {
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
                                        builder.Version(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.Platform(ProtoAdapter.STRING.decode(protoReader));
                                }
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
        public void encode(ProtoWriter protoWriter, SyncSourceDevice syncSourceDevice) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, syncSourceDevice.AppID);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, syncSourceDevice.UserID);
            protoAdapter.encodeWithTag(protoWriter, 3, syncSourceDevice.DeviceID);
            protoAdapter.encodeWithTag(protoWriter, 4, syncSourceDevice.Platform);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, syncSourceDevice.Version);
            protoWriter.writeBytes(syncSourceDevice.unknownFields());
        }
    }

    static {
        ProtoAdapter_SyncSourceDevice protoAdapter_SyncSourceDevice = new ProtoAdapter_SyncSourceDevice();
        ADAPTER = protoAdapter_SyncSourceDevice;
        CREATOR = AndroidMessage.newCreator(protoAdapter_SyncSourceDevice);
        DEFAULT_APPID = 0;
        DEFAULT_VERSION = 0L;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((unknownFields().hashCode() * 37) + this.AppID.hashCode()) * 37) + this.UserID.hashCode()) * 37) + this.DeviceID.hashCode()) * 37) + this.Platform.hashCode()) * 37) + this.Version.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.AppID = this.AppID;
        builder.UserID = this.UserID;
        builder.DeviceID = this.DeviceID;
        builder.Platform = this.Platform;
        builder.Version = this.Version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<SyncSourceDevice, Builder> {
        public Integer AppID;
        public String DeviceID;
        public String Platform;
        public String UserID;
        public Long Version;

        @Override // com.squareup.wire.Message.Builder
        public SyncSourceDevice build() {
            Integer num = this.AppID;
            if (num != null && this.UserID != null && this.DeviceID != null && this.Platform != null && this.Version != null) {
                return new SyncSourceDevice(this.AppID, this.UserID, this.DeviceID, this.Platform, this.Version, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "AppID", this.UserID, "UserID", this.DeviceID, "DeviceID", this.Platform, "Platform", this.Version, "Version");
        }

        public Builder AppID(Integer num) {
            this.AppID = num;
            return this;
        }

        public Builder DeviceID(String str) {
            this.DeviceID = str;
            return this;
        }

        public Builder Platform(String str) {
            this.Platform = str;
            return this;
        }

        public Builder UserID(String str) {
            this.UserID = str;
            return this;
        }

        public Builder Version(Long l) {
            this.Version = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", AppID=");
        sb.append(this.AppID);
        sb.append(", UserID=");
        sb.append(this.UserID);
        sb.append(", DeviceID=");
        sb.append(this.DeviceID);
        sb.append(", Platform=");
        sb.append(this.Platform);
        sb.append(", Version=");
        sb.append(this.Version);
        sb.replace(0, 2, "SyncSourceDevice{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SyncSourceDevice)) {
            return false;
        }
        SyncSourceDevice syncSourceDevice = (SyncSourceDevice) obj;
        if (unknownFields().equals(syncSourceDevice.unknownFields()) && this.AppID.equals(syncSourceDevice.AppID) && this.UserID.equals(syncSourceDevice.UserID) && this.DeviceID.equals(syncSourceDevice.DeviceID) && this.Platform.equals(syncSourceDevice.Platform) && this.Version.equals(syncSourceDevice.Version)) {
            return true;
        }
        return false;
    }

    public SyncSourceDevice(Integer num, String str, String str2, String str3, Long l) {
        this(num, str, str2, str3, l, ByteString.EMPTY);
    }

    public SyncSourceDevice(Integer num, String str, String str2, String str3, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.AppID = num;
        this.UserID = str;
        this.DeviceID = str2;
        this.Platform = str3;
        this.Version = l;
    }
}
