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
public final class CommentAttitude extends Message<CommentAttitude, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("attitude_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel attitudeIcon;

    @SerializedName("product_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String productInfo;
    public static final Parcelable.Creator<CommentAttitude> CREATOR = new C445510HSg(CommentAttitude.class);
    public static final ProtoAdapter<CommentAttitude> ADAPTER = new ProtoAdapter_CommentAttitude();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.productInfo);
        parcel.writeParcelable(this.attitudeIcon, i);
    }

    public static final class ProtoAdapter_CommentAttitude extends ProtoAdapter<CommentAttitude> {
        public ProtoAdapter_CommentAttitude() {
            super(FieldEncoding.LENGTH_DELIMITED, CommentAttitude.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommentAttitude commentAttitude) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, commentAttitude.productInfo) + UrlModel.ADAPTER.encodedSizeWithTag(2, commentAttitude.attitudeIcon) + commentAttitude.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommentAttitude decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.attitude_icon(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.product_info(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommentAttitude commentAttitude) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, commentAttitude.productInfo);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, commentAttitude.attitudeIcon);
            protoWriter.writeBytes(commentAttitude.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CommentAttitude, Builder> {
        public UrlModel attitude_icon;
        public String product_info;

        @Override // com.squareup.wire.Message.Builder
        public CommentAttitude build() {
            return new CommentAttitude(this.product_info, this.attitude_icon, buildUnknownFields());
        }

        public Builder attitude_icon(UrlModel urlModel) {
            this.attitude_icon = urlModel;
            return this;
        }

        public Builder product_info(String str) {
            this.product_info = str;
            return this;
        }
    }

    public CommentAttitude() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.product_info = this.productInfo;
        builder.attitude_icon = this.attitudeIcon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.productInfo, this.attitudeIcon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.productInfo != null) {
            sb.append(", product_info=");
            sb.append(this.productInfo);
        }
        if (this.attitudeIcon != null) {
            sb.append(", attitude_icon=");
            sb.append(this.attitudeIcon);
        }
        sb.replace(0, 2, "CommentAttitude{");
        sb.append('}');
        return sb.toString();
    }

    public CommentAttitude(Parcel parcel) {
        super(parcel);
        this.productInfo = parcel.readString();
        this.attitudeIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommentAttitude)) {
            return false;
        }
        CommentAttitude commentAttitude = (CommentAttitude) obj;
        if (unknownFields().equals(commentAttitude.unknownFields()) && Internal.equals(this.productInfo, commentAttitude.productInfo) && Internal.equals(this.attitudeIcon, commentAttitude.attitudeIcon)) {
            return true;
        }
        return false;
    }

    public CommentAttitude(String str, UrlModel urlModel) {
        this(str, urlModel, ByteString.EMPTY);
    }

    public CommentAttitude(String str, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.productInfo = str;
        this.attitudeIcon = urlModel;
    }
}
