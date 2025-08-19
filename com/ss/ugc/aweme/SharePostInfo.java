package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SharePostInfo extends Message<SharePostInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("is_open_platform")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int isOpenPlatform;

    @SerializedName("need_share_backup")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean needShareBackup;

    @SerializedName("open_platform_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String openPlatformKey;

    @SerializedName("share_backup_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String shareBackupReason;

    @SerializedName("share_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String shareText;

    @SerializedName("share_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String shareType;
    public static final Parcelable.Creator<SharePostInfo> CREATOR = new C445510HSg(SharePostInfo.class);
    public static final ProtoAdapter<SharePostInfo> ADAPTER = new ProtoAdapter_SharePostInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.shareText);
        parcel.writeString(this.shareType);
        parcel.writeInt(this.isOpenPlatform);
        parcel.writeString(this.openPlatformKey);
        parcel.writeString(this.shareBackupReason);
        parcel.writeByte(this.needShareBackup ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_SharePostInfo extends ProtoAdapter<SharePostInfo> {
        public ProtoAdapter_SharePostInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SharePostInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SharePostInfo sharePostInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, sharePostInfo.shareText) + protoAdapter.encodedSizeWithTag(2, sharePostInfo.shareType) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(sharePostInfo.isOpenPlatform)) + protoAdapter.encodedSizeWithTag(4, sharePostInfo.openPlatformKey) + protoAdapter.encodedSizeWithTag(5, sharePostInfo.shareBackupReason) + ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(sharePostInfo.needShareBackup)) + sharePostInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SharePostInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.share_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.share_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.is_open_platform(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.open_platform_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.share_backup_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.need_share_backup(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SharePostInfo sharePostInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, sharePostInfo.shareText);
            protoAdapter.encodeWithTag(protoWriter, 2, sharePostInfo.shareType);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(sharePostInfo.isOpenPlatform));
            protoAdapter.encodeWithTag(protoWriter, 4, sharePostInfo.openPlatformKey);
            protoAdapter.encodeWithTag(protoWriter, 5, sharePostInfo.shareBackupReason);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(sharePostInfo.needShareBackup));
            protoWriter.writeBytes(sharePostInfo.unknownFields());
        }
    }

    public SharePostInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SharePostInfo, Builder> {
        public int is_open_platform;
        public boolean need_share_backup;
        public String open_platform_key;
        public String share_backup_reason;
        public String share_text;
        public String share_type;

        @Override // com.squareup.wire.Message.Builder
        public SharePostInfo build() {
            return new SharePostInfo(this.share_text, this.share_type, Integer.valueOf(this.is_open_platform), this.open_platform_key, this.share_backup_reason, Boolean.valueOf(this.need_share_backup), buildUnknownFields());
        }

        public Builder open_platform_key(String str) {
            this.open_platform_key = str;
            return this;
        }

        public Builder share_backup_reason(String str) {
            this.share_backup_reason = str;
            return this;
        }

        public Builder share_text(String str) {
            this.share_text = str;
            return this;
        }

        public Builder share_type(String str) {
            this.share_type = str;
            return this;
        }

        public Builder is_open_platform(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_open_platform = num.intValue();
            return this;
        }

        public Builder need_share_backup(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.need_share_backup = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.shareText, this.shareType, Integer.valueOf(this.isOpenPlatform), this.openPlatformKey, this.shareBackupReason, Boolean.valueOf(this.needShareBackup));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.share_text = this.shareText;
        builder.share_type = this.shareType;
        builder.is_open_platform = this.isOpenPlatform;
        builder.open_platform_key = this.openPlatformKey;
        builder.share_backup_reason = this.shareBackupReason;
        builder.need_share_backup = this.needShareBackup;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.shareText != null) {
            sb.append(", share_text=");
            sb.append(this.shareText);
        }
        if (this.shareType != null) {
            sb.append(", share_type=");
            sb.append(this.shareType);
        }
        sb.append(", is_open_platform=");
        sb.append(this.isOpenPlatform);
        if (this.openPlatformKey != null) {
            sb.append(", open_platform_key=");
            sb.append(this.openPlatformKey);
        }
        if (this.shareBackupReason != null) {
            sb.append(", share_backup_reason=");
            sb.append(this.shareBackupReason);
        }
        sb.append(", need_share_backup=");
        sb.append(this.needShareBackup);
        sb.replace(0, 2, "SharePostInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SharePostInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.shareText = parcel.readString();
        this.shareType = parcel.readString();
        this.isOpenPlatform = parcel.readInt();
        this.openPlatformKey = parcel.readString();
        this.shareBackupReason = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needShareBackup = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SharePostInfo)) {
            return false;
        }
        SharePostInfo sharePostInfo = (SharePostInfo) obj;
        if (unknownFields().equals(sharePostInfo.unknownFields()) && Internal.equals(this.shareText, sharePostInfo.shareText) && Internal.equals(this.shareType, sharePostInfo.shareType) && Internal.equals(Integer.valueOf(this.isOpenPlatform), Integer.valueOf(sharePostInfo.isOpenPlatform)) && Internal.equals(this.openPlatformKey, sharePostInfo.openPlatformKey) && Internal.equals(this.shareBackupReason, sharePostInfo.shareBackupReason) && Internal.equals(Boolean.valueOf(this.needShareBackup), Boolean.valueOf(sharePostInfo.needShareBackup))) {
            return true;
        }
        return false;
    }

    public SharePostInfo(String str, String str2, Integer num, String str3, String str4, Boolean bool) {
        this(str, str2, num, str3, str4, bool, ByteString.EMPTY);
    }

    public SharePostInfo(String str, String str2, Integer num, String str3, String str4, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.shareText = str;
        this.shareType = str2;
        this.isOpenPlatform = num.intValue();
        this.openPlatformKey = str3;
        this.shareBackupReason = str4;
        this.needShareBackup = bool.booleanValue();
    }
}
