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
public final class AnchorSceneInfo extends Message<AnchorSceneInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("dark_icon_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String darkIconUrl;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String extra;

    @SerializedName("func_desc")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextInfo#ADAPTER", tag = 6)
    public AnchorTextInfo funcDesc;

    @SerializedName("is_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean isShow;

    @SerializedName("light_icon_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String lightIconUrl;

    @SerializedName("scene_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int sceneType;

    @SerializedName("sub_desc")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorTextInfo#ADAPTER", tag = 5)
    public AnchorTextInfo subDesc;

    @SerializedName("tracer_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String tracerInfo;
    public static final Parcelable.Creator<AnchorSceneInfo> CREATOR = new C445510HSg(AnchorSceneInfo.class);
    public static final ProtoAdapter<AnchorSceneInfo> ADAPTER = new ProtoAdapter_AnchorSceneInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.sceneType);
        parcel.writeByte(this.isShow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.tracerInfo);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.subDesc, i);
        parcel.writeParcelable(this.funcDesc, i);
        parcel.writeString(this.lightIconUrl);
        parcel.writeString(this.darkIconUrl);
    }

    public static final class ProtoAdapter_AnchorSceneInfo extends ProtoAdapter<AnchorSceneInfo> {
        public ProtoAdapter_AnchorSceneInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorSceneInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorSceneInfo anchorSceneInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(anchorSceneInfo.sceneType)) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(anchorSceneInfo.isShow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, anchorSceneInfo.tracerInfo) + protoAdapter.encodedSizeWithTag(4, anchorSceneInfo.extra);
            ProtoAdapter<AnchorTextInfo> protoAdapter2 = AnchorTextInfo.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(5, anchorSceneInfo.subDesc) + protoAdapter2.encodedSizeWithTag(6, anchorSceneInfo.funcDesc) + protoAdapter.encodedSizeWithTag(7, anchorSceneInfo.lightIconUrl) + protoAdapter.encodedSizeWithTag(8, anchorSceneInfo.darkIconUrl) + anchorSceneInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorSceneInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.scene_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.is_show(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.tracer_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.sub_desc(AnchorTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.func_desc(AnchorTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.light_icon_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.dark_icon_url(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, AnchorSceneInfo anchorSceneInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(anchorSceneInfo.sceneType));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(anchorSceneInfo.isShow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, anchorSceneInfo.tracerInfo);
            protoAdapter.encodeWithTag(protoWriter, 4, anchorSceneInfo.extra);
            ProtoAdapter<AnchorTextInfo> protoAdapter2 = AnchorTextInfo.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 5, anchorSceneInfo.subDesc);
            protoAdapter2.encodeWithTag(protoWriter, 6, anchorSceneInfo.funcDesc);
            protoAdapter.encodeWithTag(protoWriter, 7, anchorSceneInfo.lightIconUrl);
            protoAdapter.encodeWithTag(protoWriter, 8, anchorSceneInfo.darkIconUrl);
            protoWriter.writeBytes(anchorSceneInfo.unknownFields());
        }
    }

    public AnchorSceneInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorSceneInfo, Builder> {
        public String dark_icon_url;
        public String extra;
        public AnchorTextInfo func_desc;
        public boolean is_show;
        public String light_icon_url;
        public int scene_type;
        public AnchorTextInfo sub_desc;
        public String tracer_info;

        @Override // com.squareup.wire.Message.Builder
        public AnchorSceneInfo build() {
            return new AnchorSceneInfo(Integer.valueOf(this.scene_type), Boolean.valueOf(this.is_show), this.tracer_info, this.extra, this.sub_desc, this.func_desc, this.light_icon_url, this.dark_icon_url, buildUnknownFields());
        }

        public Builder dark_icon_url(String str) {
            this.dark_icon_url = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder func_desc(AnchorTextInfo anchorTextInfo) {
            this.func_desc = anchorTextInfo;
            return this;
        }

        public Builder light_icon_url(String str) {
            this.light_icon_url = str;
            return this;
        }

        public Builder sub_desc(AnchorTextInfo anchorTextInfo) {
            this.sub_desc = anchorTextInfo;
            return this;
        }

        public Builder tracer_info(String str) {
            this.tracer_info = str;
            return this;
        }

        public Builder is_show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_show = bool.booleanValue();
            return this;
        }

        public Builder scene_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.scene_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.scene_type = this.sceneType;
        builder.is_show = this.isShow;
        builder.tracer_info = this.tracerInfo;
        builder.extra = this.extra;
        builder.sub_desc = this.subDesc;
        builder.func_desc = this.funcDesc;
        builder.light_icon_url = this.lightIconUrl;
        builder.dark_icon_url = this.darkIconUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.sceneType), Boolean.valueOf(this.isShow), this.tracerInfo, this.extra, this.subDesc, this.funcDesc, this.lightIconUrl, this.darkIconUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", scene_type=");
        sb.append(this.sceneType);
        sb.append(", is_show=");
        sb.append(this.isShow);
        if (this.tracerInfo != null) {
            sb.append(", tracer_info=");
            sb.append(this.tracerInfo);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.subDesc != null) {
            sb.append(", sub_desc=");
            sb.append(this.subDesc);
        }
        if (this.funcDesc != null) {
            sb.append(", func_desc=");
            sb.append(this.funcDesc);
        }
        if (this.lightIconUrl != null) {
            sb.append(", light_icon_url=");
            sb.append(this.lightIconUrl);
        }
        if (this.darkIconUrl != null) {
            sb.append(", dark_icon_url=");
            sb.append(this.darkIconUrl);
        }
        sb.replace(0, 2, "AnchorSceneInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorSceneInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.sceneType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isShow = z;
        this.tracerInfo = parcel.readString();
        this.extra = parcel.readString();
        this.subDesc = (AnchorTextInfo) parcel.readParcelable(AnchorTextInfo.class.getClassLoader());
        this.funcDesc = (AnchorTextInfo) parcel.readParcelable(AnchorTextInfo.class.getClassLoader());
        this.lightIconUrl = parcel.readString();
        this.darkIconUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorSceneInfo)) {
            return false;
        }
        AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) obj;
        if (unknownFields().equals(anchorSceneInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.sceneType), Integer.valueOf(anchorSceneInfo.sceneType)) && Internal.equals(Boolean.valueOf(this.isShow), Boolean.valueOf(anchorSceneInfo.isShow)) && Internal.equals(this.tracerInfo, anchorSceneInfo.tracerInfo) && Internal.equals(this.extra, anchorSceneInfo.extra) && Internal.equals(this.subDesc, anchorSceneInfo.subDesc) && Internal.equals(this.funcDesc, anchorSceneInfo.funcDesc) && Internal.equals(this.lightIconUrl, anchorSceneInfo.lightIconUrl) && Internal.equals(this.darkIconUrl, anchorSceneInfo.darkIconUrl)) {
            return true;
        }
        return false;
    }

    public AnchorSceneInfo(Integer num, Boolean bool, String str, String str2, AnchorTextInfo anchorTextInfo, AnchorTextInfo anchorTextInfo2, String str3, String str4) {
        this(num, bool, str, str2, anchorTextInfo, anchorTextInfo2, str3, str4, ByteString.EMPTY);
    }

    public AnchorSceneInfo(Integer num, Boolean bool, String str, String str2, AnchorTextInfo anchorTextInfo, AnchorTextInfo anchorTextInfo2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sceneType = num.intValue();
        this.isShow = bool.booleanValue();
        this.tracerInfo = str;
        this.extra = str2;
        this.subDesc = anchorTextInfo;
        this.funcDesc = anchorTextInfo2;
        this.lightIconUrl = str3;
        this.darkIconUrl = str4;
    }
}
