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
public final class ImageGearedStruct extends Message<ImageGearedStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("images")
    @WireField(adapter = "com.ss.ugc.aweme.ImageUrlStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<ImageUrlStruct> images;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;
    public static final Parcelable.Creator<ImageGearedStruct> CREATOR = new C445510HSg(ImageGearedStruct.class);
    public static final ProtoAdapter<ImageGearedStruct> ADAPTER = new ProtoAdapter_ImageGearedStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeTypedList(this.images);
    }

    public static final class ProtoAdapter_ImageGearedStruct extends ProtoAdapter<ImageGearedStruct> {
        public ProtoAdapter_ImageGearedStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageGearedStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageGearedStruct imageGearedStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, imageGearedStruct.name) + ImageUrlStruct.ADAPTER.asRepeated().encodedSizeWithTag(2, imageGearedStruct.images) + imageGearedStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageGearedStruct decode(ProtoReader protoReader) {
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
                            builder.images.add(ImageUrlStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImageGearedStruct imageGearedStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, imageGearedStruct.name);
            ImageUrlStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, imageGearedStruct.images);
            protoWriter.writeBytes(imageGearedStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ImageGearedStruct, Builder> {
        public List<ImageUrlStruct> images = Internal.newMutableList();
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public ImageGearedStruct build() {
            return new ImageGearedStruct(this.name, this.images, buildUnknownFields());
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder images(List<ImageUrlStruct> list) {
            Internal.checkElementsNotNull(list);
            this.images = list;
            return this;
        }
    }

    public ImageGearedStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.images = Internal.copyOf("images", this.images);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, this.images);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        List<ImageUrlStruct> list = this.images;
        if (list != null && !list.isEmpty()) {
            sb.append(", images=");
            sb.append(this.images);
        }
        sb.replace(0, 2, "ImageGearedStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImageGearedStruct(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.images = parcel.createTypedArrayList(ImageUrlStruct.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageGearedStruct)) {
            return false;
        }
        ImageGearedStruct imageGearedStruct = (ImageGearedStruct) obj;
        if (unknownFields().equals(imageGearedStruct.unknownFields()) && Internal.equals(this.name, imageGearedStruct.name) && Internal.equals(this.images, imageGearedStruct.images)) {
            return true;
        }
        return false;
    }

    public ImageGearedStruct(String str, List<ImageUrlStruct> list) {
        this(str, list, ByteString.EMPTY);
    }

    public ImageGearedStruct(String str, List<ImageUrlStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.images = Internal.immutableCopyOf("images", list);
    }
}
