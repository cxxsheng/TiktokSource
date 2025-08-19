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
public final class ImageRelatedCardStruct extends Message<ImageRelatedCardStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("image_lynx_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String imageLynxSchema;

    @SerializedName("image_server_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String imageServerData;
    public static final Parcelable.Creator<ImageRelatedCardStruct> CREATOR = new C445510HSg(ImageRelatedCardStruct.class);
    public static final ProtoAdapter<ImageRelatedCardStruct> ADAPTER = new ProtoAdapter_ImageRelatedCardStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.imageLynxSchema);
        parcel.writeString(this.imageServerData);
    }

    public static final class ProtoAdapter_ImageRelatedCardStruct extends ProtoAdapter<ImageRelatedCardStruct> {
        public ProtoAdapter_ImageRelatedCardStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageRelatedCardStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageRelatedCardStruct imageRelatedCardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, imageRelatedCardStruct.imageLynxSchema) + protoAdapter.encodedSizeWithTag(2, imageRelatedCardStruct.imageServerData) + imageRelatedCardStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageRelatedCardStruct decode(ProtoReader protoReader) {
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
                            builder.image_server_data(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.image_lynx_schema(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImageRelatedCardStruct imageRelatedCardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imageRelatedCardStruct.imageLynxSchema);
            protoAdapter.encodeWithTag(protoWriter, 2, imageRelatedCardStruct.imageServerData);
            protoWriter.writeBytes(imageRelatedCardStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ImageRelatedCardStruct, Builder> {
        public String image_lynx_schema;
        public String image_server_data;

        @Override // com.squareup.wire.Message.Builder
        public ImageRelatedCardStruct build() {
            return new ImageRelatedCardStruct(this.image_lynx_schema, this.image_server_data, buildUnknownFields());
        }

        public Builder image_lynx_schema(String str) {
            this.image_lynx_schema = str;
            return this;
        }

        public Builder image_server_data(String str) {
            this.image_server_data = str;
            return this;
        }
    }

    public ImageRelatedCardStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.image_lynx_schema = this.imageLynxSchema;
        builder.image_server_data = this.imageServerData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.imageLynxSchema, this.imageServerData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.imageLynxSchema != null) {
            sb.append(", image_lynx_schema=");
            sb.append(this.imageLynxSchema);
        }
        if (this.imageServerData != null) {
            sb.append(", image_server_data=");
            sb.append(this.imageServerData);
        }
        sb.replace(0, 2, "ImageRelatedCardStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImageRelatedCardStruct(Parcel parcel) {
        super(parcel);
        this.imageLynxSchema = parcel.readString();
        this.imageServerData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageRelatedCardStruct)) {
            return false;
        }
        ImageRelatedCardStruct imageRelatedCardStruct = (ImageRelatedCardStruct) obj;
        if (unknownFields().equals(imageRelatedCardStruct.unknownFields()) && Internal.equals(this.imageLynxSchema, imageRelatedCardStruct.imageLynxSchema) && Internal.equals(this.imageServerData, imageRelatedCardStruct.imageServerData)) {
            return true;
        }
        return false;
    }

    public ImageRelatedCardStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public ImageRelatedCardStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.imageLynxSchema = str;
        this.imageServerData = str2;
    }
}
