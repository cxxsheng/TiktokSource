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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AnchorStyleInfo extends Message<AnchorStyleInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("default_icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String defaultIcon;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String extra;

    @SerializedName("scene_icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String sceneIcon;
    public static final Parcelable.Creator<AnchorStyleInfo> CREATOR = new C445510HSg(AnchorStyleInfo.class);
    public static final ProtoAdapter<AnchorStyleInfo> ADAPTER = new ProtoAdapter_AnchorStyleInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.defaultIcon);
        parcel.writeString(this.sceneIcon);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_AnchorStyleInfo extends ProtoAdapter<AnchorStyleInfo> {
        public ProtoAdapter_AnchorStyleInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorStyleInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorStyleInfo anchorStyleInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, anchorStyleInfo.defaultIcon) + protoAdapter.encodedSizeWithTag(2, anchorStyleInfo.sceneIcon) + protoAdapter.encodedSizeWithTag(3, anchorStyleInfo.extra) + anchorStyleInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorStyleInfo decode(ProtoReader protoReader) {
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
                                builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.scene_icon(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.default_icon(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorStyleInfo anchorStyleInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, anchorStyleInfo.defaultIcon);
            protoAdapter.encodeWithTag(protoWriter, 2, anchorStyleInfo.sceneIcon);
            protoAdapter.encodeWithTag(protoWriter, 3, anchorStyleInfo.extra);
            protoWriter.writeBytes(anchorStyleInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AnchorStyleInfo, Builder> {
        public String default_icon;
        public String extra;
        public String scene_icon;

        @Override // com.squareup.wire.Message.Builder
        public AnchorStyleInfo build() {
            return new AnchorStyleInfo(this.default_icon, this.scene_icon, this.extra, buildUnknownFields());
        }

        public Builder default_icon(String str) {
            this.default_icon = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder scene_icon(String str) {
            this.scene_icon = str;
            return this;
        }
    }

    public AnchorStyleInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.default_icon = this.defaultIcon;
        builder.scene_icon = this.sceneIcon;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.defaultIcon, this.sceneIcon, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.defaultIcon != null) {
            sb.append(", default_icon=");
            sb.append(this.defaultIcon);
        }
        if (this.sceneIcon != null) {
            sb.append(", scene_icon=");
            sb.append(this.sceneIcon);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "AnchorStyleInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorStyleInfo(Parcel parcel) {
        super(parcel);
        this.defaultIcon = parcel.readString();
        this.sceneIcon = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorStyleInfo)) {
            return false;
        }
        AnchorStyleInfo anchorStyleInfo = (AnchorStyleInfo) obj;
        if (unknownFields().equals(anchorStyleInfo.unknownFields()) && Internal.equals(this.defaultIcon, anchorStyleInfo.defaultIcon) && Internal.equals(this.sceneIcon, anchorStyleInfo.sceneIcon) && Internal.equals(this.extra, anchorStyleInfo.extra)) {
            return true;
        }
        return false;
    }

    public AnchorStyleInfo(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public AnchorStyleInfo(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.defaultIcon = str;
        this.sceneIcon = str2;
        this.extra = str3;
    }
}
