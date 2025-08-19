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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LabelMultiImagesInfo extends Message<LabelMultiImagesInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("images")
    @WireField(adapter = "com.ss.ugc.aweme.LabelImageInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<LabelImageInfo> images;

    @SerializedName("style")
    @WireField(adapter = "com.ss.ugc.aweme.MultiImagesStyle#ADAPTER", tag = 2)
    public MultiImagesStyle style;
    public static final Parcelable.Creator<LabelMultiImagesInfo> CREATOR = new C445510HSg(LabelMultiImagesInfo.class);
    public static final ProtoAdapter<LabelMultiImagesInfo> ADAPTER = new ProtoAdapter_LabelMultiImagesInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.images);
        parcel.writeParcelable(this.style, i);
    }

    public static final class ProtoAdapter_LabelMultiImagesInfo extends ProtoAdapter<LabelMultiImagesInfo> {
        public ProtoAdapter_LabelMultiImagesInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelMultiImagesInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelMultiImagesInfo labelMultiImagesInfo) {
            return LabelImageInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, labelMultiImagesInfo.images) + MultiImagesStyle.ADAPTER.encodedSizeWithTag(2, labelMultiImagesInfo.style) + labelMultiImagesInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelMultiImagesInfo decode(ProtoReader protoReader) {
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
                            builder.style(MultiImagesStyle.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.images.add(LabelImageInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelMultiImagesInfo labelMultiImagesInfo) {
            LabelImageInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, labelMultiImagesInfo.images);
            MultiImagesStyle.ADAPTER.encodeWithTag(protoWriter, 2, labelMultiImagesInfo.style);
            protoWriter.writeBytes(labelMultiImagesInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LabelMultiImagesInfo, Builder> {
        public List<LabelImageInfo> images = Internal.newMutableList();
        public MultiImagesStyle style;

        @Override // com.squareup.wire.Message.Builder
        public LabelMultiImagesInfo build() {
            return new LabelMultiImagesInfo(this.images, this.style, buildUnknownFields());
        }

        public Builder style(MultiImagesStyle multiImagesStyle) {
            this.style = multiImagesStyle;
            return this;
        }

        public Builder images(List<LabelImageInfo> list) {
            Internal.checkElementsNotNull(list);
            this.images = list;
            return this;
        }
    }

    public LabelMultiImagesInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.images = Internal.copyOf("images", this.images);
        builder.style = this.style;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.images, this.style);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<LabelImageInfo> list = this.images;
        if (list != null && !list.isEmpty()) {
            sb.append(", images=");
            sb.append(this.images);
        }
        if (this.style != null) {
            sb.append(", style=");
            sb.append(this.style);
        }
        sb.replace(0, 2, "LabelMultiImagesInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LabelMultiImagesInfo(Parcel parcel) {
        super(parcel);
        this.images = parcel.createTypedArrayList(LabelImageInfo.CREATOR);
        this.style = (MultiImagesStyle) parcel.readParcelable(MultiImagesStyle.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelMultiImagesInfo)) {
            return false;
        }
        LabelMultiImagesInfo labelMultiImagesInfo = (LabelMultiImagesInfo) obj;
        if (unknownFields().equals(labelMultiImagesInfo.unknownFields()) && Internal.equals(this.images, labelMultiImagesInfo.images) && Internal.equals(this.style, labelMultiImagesInfo.style)) {
            return true;
        }
        return false;
    }

    public LabelMultiImagesInfo(List<LabelImageInfo> list, MultiImagesStyle multiImagesStyle) {
        this(list, multiImagesStyle, ByteString.EMPTY);
    }

    public LabelMultiImagesInfo(List<LabelImageInfo> list, MultiImagesStyle multiImagesStyle, ByteString byteString) {
        super(ADAPTER, byteString);
        this.images = Internal.immutableCopyOf("images", list);
        this.style = multiImagesStyle;
    }
}
