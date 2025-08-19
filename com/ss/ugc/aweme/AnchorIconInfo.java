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
public final class AnchorIconInfo extends Message<AnchorIconInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel iconUrl;
    public static final Parcelable.Creator<AnchorIconInfo> CREATOR = new C445510HSg(AnchorIconInfo.class);
    public static final ProtoAdapter<AnchorIconInfo> ADAPTER = new ProtoAdapter_AnchorIconInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.iconUrl, i);
    }

    public static final class ProtoAdapter_AnchorIconInfo extends ProtoAdapter<AnchorIconInfo> {
        public ProtoAdapter_AnchorIconInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorIconInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorIconInfo anchorIconInfo) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, anchorIconInfo.iconUrl) + anchorIconInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorIconInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.icon_url(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorIconInfo anchorIconInfo) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, anchorIconInfo.iconUrl);
            protoWriter.writeBytes(anchorIconInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AnchorIconInfo, Builder> {
        public UrlModel icon_url;

        @Override // com.squareup.wire.Message.Builder
        public AnchorIconInfo build() {
            return new AnchorIconInfo(this.icon_url, buildUnknownFields());
        }

        public Builder icon_url(UrlModel urlModel) {
            this.icon_url = urlModel;
            return this;
        }
    }

    public AnchorIconInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.iconUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon_url = this.iconUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        sb.replace(0, 2, "AnchorIconInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorIconInfo(UrlModel urlModel) {
        this(urlModel, ByteString.EMPTY);
    }

    public AnchorIconInfo(Parcel parcel) {
        super(parcel);
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorIconInfo)) {
            return false;
        }
        AnchorIconInfo anchorIconInfo = (AnchorIconInfo) obj;
        if (unknownFields().equals(anchorIconInfo.unknownFields()) && Internal.equals(this.iconUrl, anchorIconInfo.iconUrl)) {
            return true;
        }
        return false;
    }

    public AnchorIconInfo(UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.iconUrl = urlModel;
    }
}
