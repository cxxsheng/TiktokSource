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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ImageInsCreationInfo extends Message<ImageInsCreationInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("banner_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String bannerType;

    @SerializedName("button")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String button;

    @SerializedName("dark_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 8)
    public UrlModel darkIcon;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 6)
    public UrlModel icon;

    @SerializedName("log_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String logInfo;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String schema;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int type;
    public static final Parcelable.Creator<ImageInsCreationInfo> CREATOR = new C445510HSg(ImageInsCreationInfo.class);
    public static final ProtoAdapter<ImageInsCreationInfo> ADAPTER = new ProtoAdapter_ImageInsCreationInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.button);
        parcel.writeString(this.schema);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.logInfo);
        parcel.writeParcelable(this.darkIcon, i);
        parcel.writeString(this.bannerType);
    }

    public static final class ProtoAdapter_ImageInsCreationInfo extends ProtoAdapter<ImageInsCreationInfo> {
        public ProtoAdapter_ImageInsCreationInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageInsCreationInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageInsCreationInfo imageInsCreationInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, imageInsCreationInfo.title) + protoAdapter.encodedSizeWithTag(2, imageInsCreationInfo.subTitle) + protoAdapter.encodedSizeWithTag(3, imageInsCreationInfo.button) + protoAdapter.encodedSizeWithTag(4, imageInsCreationInfo.schema) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(imageInsCreationInfo.type));
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, imageInsCreationInfo.icon) + protoAdapter.encodedSizeWithTag(7, imageInsCreationInfo.logInfo) + protoAdapter2.encodedSizeWithTag(8, imageInsCreationInfo.darkIcon) + protoAdapter.encodedSizeWithTag(9, imageInsCreationInfo.bannerType) + imageInsCreationInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageInsCreationInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.button(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.log_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.dark_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.banner_type(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ImageInsCreationInfo imageInsCreationInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imageInsCreationInfo.title);
            protoAdapter.encodeWithTag(protoWriter, 2, imageInsCreationInfo.subTitle);
            protoAdapter.encodeWithTag(protoWriter, 3, imageInsCreationInfo.button);
            protoAdapter.encodeWithTag(protoWriter, 4, imageInsCreationInfo.schema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(imageInsCreationInfo.type));
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 6, imageInsCreationInfo.icon);
            protoAdapter.encodeWithTag(protoWriter, 7, imageInsCreationInfo.logInfo);
            protoAdapter2.encodeWithTag(protoWriter, 8, imageInsCreationInfo.darkIcon);
            protoAdapter.encodeWithTag(protoWriter, 9, imageInsCreationInfo.bannerType);
            protoWriter.writeBytes(imageInsCreationInfo.unknownFields());
        }
    }

    public ImageInsCreationInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageInsCreationInfo, Builder> {
        public String banner_type;
        public String button;
        public UrlModel dark_icon;
        public UrlModel icon;
        public String log_info;
        public String schema;
        public String sub_title;
        public String title;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public ImageInsCreationInfo build() {
            return new ImageInsCreationInfo(this.title, this.sub_title, this.button, this.schema, Integer.valueOf(this.type), this.icon, this.log_info, this.dark_icon, this.banner_type, buildUnknownFields());
        }

        public Builder banner_type(String str) {
            this.banner_type = str;
            return this;
        }

        public Builder button(String str) {
            this.button = str;
            return this;
        }

        public Builder dark_icon(UrlModel urlModel) {
            this.dark_icon = urlModel;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder log_info(String str) {
            this.log_info = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder sub_title(String str) {
            this.sub_title = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.sub_title = this.subTitle;
        builder.button = this.button;
        builder.schema = this.schema;
        builder.type = this.type;
        builder.icon = this.icon;
        builder.log_info = this.logInfo;
        builder.dark_icon = this.darkIcon;
        builder.banner_type = this.bannerType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.subTitle, this.button, this.schema, Integer.valueOf(this.type), this.icon, this.logInfo, this.darkIcon, this.bannerType);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        if (this.button != null) {
            sb.append(", button=");
            sb.append(this.button);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.append(", type=");
        sb.append(this.type);
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.logInfo != null) {
            sb.append(", log_info=");
            sb.append(this.logInfo);
        }
        if (this.darkIcon != null) {
            sb.append(", dark_icon=");
            sb.append(this.darkIcon);
        }
        if (this.bannerType != null) {
            sb.append(", banner_type=");
            sb.append(this.bannerType);
        }
        sb.replace(0, 2, "ImageInsCreationInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ImageInsCreationInfo(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.button = parcel.readString();
        this.schema = parcel.readString();
        this.type = parcel.readInt();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.logInfo = parcel.readString();
        this.darkIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.bannerType = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageInsCreationInfo)) {
            return false;
        }
        ImageInsCreationInfo imageInsCreationInfo = (ImageInsCreationInfo) obj;
        if (unknownFields().equals(imageInsCreationInfo.unknownFields()) && Internal.equals(this.title, imageInsCreationInfo.title) && Internal.equals(this.subTitle, imageInsCreationInfo.subTitle) && Internal.equals(this.button, imageInsCreationInfo.button) && Internal.equals(this.schema, imageInsCreationInfo.schema) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(imageInsCreationInfo.type)) && Internal.equals(this.icon, imageInsCreationInfo.icon) && Internal.equals(this.logInfo, imageInsCreationInfo.logInfo) && Internal.equals(this.darkIcon, imageInsCreationInfo.darkIcon) && Internal.equals(this.bannerType, imageInsCreationInfo.bannerType)) {
            return true;
        }
        return false;
    }

    public ImageInsCreationInfo(String str, String str2, String str3, String str4, Integer num, UrlModel urlModel, String str5, UrlModel urlModel2, String str6) {
        this(str, str2, str3, str4, num, urlModel, str5, urlModel2, str6, ByteString.EMPTY);
    }

    public ImageInsCreationInfo(String str, String str2, String str3, String str4, Integer num, UrlModel urlModel, String str5, UrlModel urlModel2, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subTitle = str2;
        this.button = str3;
        this.schema = str4;
        this.type = num.intValue();
        this.icon = urlModel;
        this.logInfo = str5;
        this.darkIcon = urlModel2;
        this.bannerType = str6;
    }
}
