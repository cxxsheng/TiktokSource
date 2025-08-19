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
public final class AnchorDetailPageInfo extends Message<AnchorDetailPageInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("app_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String appName;

    @SerializedName("detail_page_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String detailPageDesc;

    @SerializedName("detail_page_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String detailPageTitle;

    @SerializedName("lynx_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String lynxInfo;

    @SerializedName("nav_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String navTitle;

    @SerializedName("panel_height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int panelHeight;
    public static final Parcelable.Creator<AnchorDetailPageInfo> CREATOR = new C445510HSg(AnchorDetailPageInfo.class);
    public static final ProtoAdapter<AnchorDetailPageInfo> ADAPTER = new ProtoAdapter_AnchorDetailPageInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.panelHeight);
        parcel.writeString(this.detailPageTitle);
        parcel.writeString(this.detailPageDesc);
        parcel.writeString(this.lynxInfo);
        parcel.writeString(this.appName);
        parcel.writeString(this.navTitle);
    }

    public static final class ProtoAdapter_AnchorDetailPageInfo extends ProtoAdapter<AnchorDetailPageInfo> {
        public ProtoAdapter_AnchorDetailPageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorDetailPageInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorDetailPageInfo anchorDetailPageInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(anchorDetailPageInfo.panelHeight));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, anchorDetailPageInfo.detailPageTitle) + protoAdapter.encodedSizeWithTag(4, anchorDetailPageInfo.detailPageDesc) + protoAdapter.encodedSizeWithTag(5, anchorDetailPageInfo.lynxInfo) + protoAdapter.encodedSizeWithTag(6, anchorDetailPageInfo.appName) + protoAdapter.encodedSizeWithTag(7, anchorDetailPageInfo.navTitle) + anchorDetailPageInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorDetailPageInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 2:
                            builder.panel_height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.detail_page_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.detail_page_desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.lynx_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.app_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.nav_title(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, AnchorDetailPageInfo anchorDetailPageInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(anchorDetailPageInfo.panelHeight));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, anchorDetailPageInfo.detailPageTitle);
            protoAdapter.encodeWithTag(protoWriter, 4, anchorDetailPageInfo.detailPageDesc);
            protoAdapter.encodeWithTag(protoWriter, 5, anchorDetailPageInfo.lynxInfo);
            protoAdapter.encodeWithTag(protoWriter, 6, anchorDetailPageInfo.appName);
            protoAdapter.encodeWithTag(protoWriter, 7, anchorDetailPageInfo.navTitle);
            protoWriter.writeBytes(anchorDetailPageInfo.unknownFields());
        }
    }

    public AnchorDetailPageInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorDetailPageInfo, Builder> {
        public String app_name;
        public String detail_page_desc;
        public String detail_page_title;
        public String lynx_info;
        public String nav_title;
        public int panel_height;

        @Override // com.squareup.wire.Message.Builder
        public AnchorDetailPageInfo build() {
            return new AnchorDetailPageInfo(Integer.valueOf(this.panel_height), this.detail_page_title, this.detail_page_desc, this.lynx_info, this.app_name, this.nav_title, buildUnknownFields());
        }

        public Builder app_name(String str) {
            this.app_name = str;
            return this;
        }

        public Builder detail_page_desc(String str) {
            this.detail_page_desc = str;
            return this;
        }

        public Builder detail_page_title(String str) {
            this.detail_page_title = str;
            return this;
        }

        public Builder lynx_info(String str) {
            this.lynx_info = str;
            return this;
        }

        public Builder nav_title(String str) {
            this.nav_title = str;
            return this;
        }

        public Builder panel_height(Integer num) {
            if (num == null) {
                return this;
            }
            this.panel_height = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.panelHeight), this.detailPageTitle, this.detailPageDesc, this.lynxInfo, this.appName, this.navTitle);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.panel_height = this.panelHeight;
        builder.detail_page_title = this.detailPageTitle;
        builder.detail_page_desc = this.detailPageDesc;
        builder.lynx_info = this.lynxInfo;
        builder.app_name = this.appName;
        builder.nav_title = this.navTitle;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", panel_height=");
        sb.append(this.panelHeight);
        if (this.detailPageTitle != null) {
            sb.append(", detail_page_title=");
            sb.append(this.detailPageTitle);
        }
        if (this.detailPageDesc != null) {
            sb.append(", detail_page_desc=");
            sb.append(this.detailPageDesc);
        }
        if (this.lynxInfo != null) {
            sb.append(", lynx_info=");
            sb.append(this.lynxInfo);
        }
        if (this.appName != null) {
            sb.append(", app_name=");
            sb.append(this.appName);
        }
        if (this.navTitle != null) {
            sb.append(", nav_title=");
            sb.append(this.navTitle);
        }
        sb.replace(0, 2, "AnchorDetailPageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorDetailPageInfo(Parcel parcel) {
        super(parcel);
        this.panelHeight = parcel.readInt();
        this.detailPageTitle = parcel.readString();
        this.detailPageDesc = parcel.readString();
        this.lynxInfo = parcel.readString();
        this.appName = parcel.readString();
        this.navTitle = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorDetailPageInfo)) {
            return false;
        }
        AnchorDetailPageInfo anchorDetailPageInfo = (AnchorDetailPageInfo) obj;
        if (unknownFields().equals(anchorDetailPageInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.panelHeight), Integer.valueOf(anchorDetailPageInfo.panelHeight)) && Internal.equals(this.detailPageTitle, anchorDetailPageInfo.detailPageTitle) && Internal.equals(this.detailPageDesc, anchorDetailPageInfo.detailPageDesc) && Internal.equals(this.lynxInfo, anchorDetailPageInfo.lynxInfo) && Internal.equals(this.appName, anchorDetailPageInfo.appName) && Internal.equals(this.navTitle, anchorDetailPageInfo.navTitle)) {
            return true;
        }
        return false;
    }

    public AnchorDetailPageInfo(Integer num, String str, String str2, String str3, String str4, String str5) {
        this(num, str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public AnchorDetailPageInfo(Integer num, String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.panelHeight = num.intValue();
        this.detailPageTitle = str;
        this.detailPageDesc = str2;
        this.lynxInfo = str3;
        this.appName = str4;
        this.navTitle = str5;
    }
}
