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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class DislikeDynamicReasonInfo extends Message<DislikeDynamicReasonInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("button_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String buttonType;

    @SerializedName("client_anchor_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String clientAnchorExtra;

    @SerializedName("icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel iconUrl;

    @SerializedName("server_anchor_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String serverAnchorExtra;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String text;
    public static final Parcelable.Creator<DislikeDynamicReasonInfo> CREATOR = new C445510HSg(DislikeDynamicReasonInfo.class);
    public static final ProtoAdapter<DislikeDynamicReasonInfo> ADAPTER = new ProtoAdapter_DislikeDynamicReasonInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.buttonType);
        parcel.writeString(this.text);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.clientAnchorExtra);
        parcel.writeString(this.serverAnchorExtra);
    }

    public static final class ProtoAdapter_DislikeDynamicReasonInfo extends ProtoAdapter<DislikeDynamicReasonInfo> {
        public ProtoAdapter_DislikeDynamicReasonInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, DislikeDynamicReasonInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DislikeDynamicReasonInfo dislikeDynamicReasonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, dislikeDynamicReasonInfo.buttonType) + protoAdapter.encodedSizeWithTag(2, dislikeDynamicReasonInfo.text) + UrlModel.ADAPTER.encodedSizeWithTag(3, dislikeDynamicReasonInfo.iconUrl) + protoAdapter.encodedSizeWithTag(4, dislikeDynamicReasonInfo.clientAnchorExtra) + protoAdapter.encodedSizeWithTag(5, dislikeDynamicReasonInfo.serverAnchorExtra) + dislikeDynamicReasonInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DislikeDynamicReasonInfo decode(ProtoReader protoReader) {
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
                                        builder.server_anchor_extra(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.client_anchor_extra(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.icon_url(UrlModel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.button_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DislikeDynamicReasonInfo dislikeDynamicReasonInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, dislikeDynamicReasonInfo.buttonType);
            protoAdapter.encodeWithTag(protoWriter, 2, dislikeDynamicReasonInfo.text);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, dislikeDynamicReasonInfo.iconUrl);
            protoAdapter.encodeWithTag(protoWriter, 4, dislikeDynamicReasonInfo.clientAnchorExtra);
            protoAdapter.encodeWithTag(protoWriter, 5, dislikeDynamicReasonInfo.serverAnchorExtra);
            protoWriter.writeBytes(dislikeDynamicReasonInfo.unknownFields());
        }
    }

    public DislikeDynamicReasonInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DislikeDynamicReasonInfo, Builder> {
        public String button_type;
        public String client_anchor_extra;
        public UrlModel icon_url;
        public String server_anchor_extra;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public DislikeDynamicReasonInfo build() {
            return new DislikeDynamicReasonInfo(this.button_type, this.text, this.icon_url, this.client_anchor_extra, this.server_anchor_extra, buildUnknownFields());
        }

        public Builder button_type(String str) {
            this.button_type = str;
            return this;
        }

        public Builder client_anchor_extra(String str) {
            this.client_anchor_extra = str;
            return this;
        }

        public Builder icon_url(UrlModel urlModel) {
            this.icon_url = urlModel;
            return this;
        }

        public Builder server_anchor_extra(String str) {
            this.server_anchor_extra = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.buttonType, this.text, this.iconUrl, this.clientAnchorExtra, this.serverAnchorExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.button_type = this.buttonType;
        builder.text = this.text;
        builder.icon_url = this.iconUrl;
        builder.client_anchor_extra = this.clientAnchorExtra;
        builder.server_anchor_extra = this.serverAnchorExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.buttonType != null) {
            sb.append(", button_type=");
            sb.append(this.buttonType);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        if (this.clientAnchorExtra != null) {
            sb.append(", client_anchor_extra=");
            sb.append(this.clientAnchorExtra);
        }
        if (this.serverAnchorExtra != null) {
            sb.append(", server_anchor_extra=");
            sb.append(this.serverAnchorExtra);
        }
        sb.replace(0, 2, "DislikeDynamicReasonInfo{");
        sb.append('}');
        return sb.toString();
    }

    public DislikeDynamicReasonInfo(Parcel parcel) {
        super(parcel);
        this.buttonType = parcel.readString();
        this.text = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.clientAnchorExtra = parcel.readString();
        this.serverAnchorExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DislikeDynamicReasonInfo)) {
            return false;
        }
        DislikeDynamicReasonInfo dislikeDynamicReasonInfo = (DislikeDynamicReasonInfo) obj;
        if (unknownFields().equals(dislikeDynamicReasonInfo.unknownFields()) && Internal.equals(this.buttonType, dislikeDynamicReasonInfo.buttonType) && Internal.equals(this.text, dislikeDynamicReasonInfo.text) && Internal.equals(this.iconUrl, dislikeDynamicReasonInfo.iconUrl) && Internal.equals(this.clientAnchorExtra, dislikeDynamicReasonInfo.clientAnchorExtra) && Internal.equals(this.serverAnchorExtra, dislikeDynamicReasonInfo.serverAnchorExtra)) {
            return true;
        }
        return false;
    }

    public DislikeDynamicReasonInfo(String str, String str2, UrlModel urlModel, String str3, String str4) {
        this(str, str2, urlModel, str3, str4, ByteString.EMPTY);
    }

    public DislikeDynamicReasonInfo(String str, String str2, UrlModel urlModel, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buttonType = str;
        this.text = str2;
        this.iconUrl = urlModel;
        this.clientAnchorExtra = str3;
        this.serverAnchorExtra = str4;
    }
}
