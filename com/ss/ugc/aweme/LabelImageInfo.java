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
public final class LabelImageInfo extends Message<LabelImageInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("image")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel image;

    @SerializedName("style")
    @WireField(adapter = "com.ss.ugc.aweme.LabelImageStyle#ADAPTER", tag = 3)
    public LabelImageStyle style;
    public static final Parcelable.Creator<LabelImageInfo> CREATOR = new C445510HSg(LabelImageInfo.class);
    public static final ProtoAdapter<LabelImageInfo> ADAPTER = new ProtoAdapter_LabelImageInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.image, i);
        parcel.writeParcelable(this.style, i);
    }

    public static final class ProtoAdapter_LabelImageInfo extends ProtoAdapter<LabelImageInfo> {
        public ProtoAdapter_LabelImageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelImageInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelImageInfo labelImageInfo) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, labelImageInfo.image) + LabelImageStyle.ADAPTER.encodedSizeWithTag(3, labelImageInfo.style) + labelImageInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelImageInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 3) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.style(LabelImageStyle.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.image(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelImageInfo labelImageInfo) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, labelImageInfo.image);
            LabelImageStyle.ADAPTER.encodeWithTag(protoWriter, 3, labelImageInfo.style);
            protoWriter.writeBytes(labelImageInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LabelImageInfo, Builder> {
        public UrlModel image;
        public LabelImageStyle style;

        @Override // com.squareup.wire.Message.Builder
        public LabelImageInfo build() {
            return new LabelImageInfo(this.image, this.style, buildUnknownFields());
        }

        public Builder image(UrlModel urlModel) {
            this.image = urlModel;
            return this;
        }

        public Builder style(LabelImageStyle labelImageStyle) {
            this.style = labelImageStyle;
            return this;
        }
    }

    public LabelImageInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.image = this.image;
        builder.style = this.style;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.image, this.style);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.image != null) {
            sb.append(", image=");
            sb.append(this.image);
        }
        if (this.style != null) {
            sb.append(", style=");
            sb.append(this.style);
        }
        sb.replace(0, 2, "LabelImageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LabelImageInfo(Parcel parcel) {
        super(parcel);
        this.image = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.style = (LabelImageStyle) parcel.readParcelable(LabelImageStyle.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelImageInfo)) {
            return false;
        }
        LabelImageInfo labelImageInfo = (LabelImageInfo) obj;
        if (unknownFields().equals(labelImageInfo.unknownFields()) && Internal.equals(this.image, labelImageInfo.image) && Internal.equals(this.style, labelImageInfo.style)) {
            return true;
        }
        return false;
    }

    public LabelImageInfo(UrlModel urlModel, LabelImageStyle labelImageStyle) {
        this(urlModel, labelImageStyle, ByteString.EMPTY);
    }

    public LabelImageInfo(UrlModel urlModel, LabelImageStyle labelImageStyle, ByteString byteString) {
        super(ADAPTER, byteString);
        this.image = urlModel;
        this.style = labelImageStyle;
    }
}
