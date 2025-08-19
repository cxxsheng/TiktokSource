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
public final class ImagePreview extends Message<ImagePreview, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String data;

    @SerializedName("meta_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String metaKey;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long type;
    public static final Parcelable.Creator<ImagePreview> CREATOR = new C445510HSg(ImagePreview.class);
    public static final ProtoAdapter<ImagePreview> ADAPTER = new ProtoAdapter_ImagePreview();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.data);
        parcel.writeLong(this.type);
        parcel.writeString(this.metaKey);
    }

    public static final class ProtoAdapter_ImagePreview extends ProtoAdapter<ImagePreview> {
        public ProtoAdapter_ImagePreview() {
            super(FieldEncoding.LENGTH_DELIMITED, ImagePreview.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImagePreview imagePreview) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, imagePreview.data) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(imagePreview.type)) + protoAdapter.encodedSizeWithTag(3, imagePreview.metaKey) + imagePreview.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImagePreview decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.meta_key(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.type(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.data(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImagePreview imagePreview) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imagePreview.data);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(imagePreview.type));
            protoAdapter.encodeWithTag(protoWriter, 3, imagePreview.metaKey);
            protoWriter.writeBytes(imagePreview.unknownFields());
        }
    }

    public ImagePreview() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImagePreview, Builder> {
        public String data;
        public String meta_key;
        public long type;

        @Override // com.squareup.wire.Message.Builder
        public ImagePreview build() {
            return new ImagePreview(this.data, Long.valueOf(this.type), this.meta_key, buildUnknownFields());
        }

        public Builder data(String str) {
            this.data = str;
            return this;
        }

        public Builder meta_key(String str) {
            this.meta_key = str;
            return this;
        }

        public Builder type(Long l) {
            if (l == null) {
                return this;
            }
            this.type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.data = this.data;
        builder.type = this.type;
        builder.meta_key = this.metaKey;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.data, Long.valueOf(this.type), this.metaKey);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.data != null) {
            sb.append(", data=");
            sb.append(this.data);
        }
        sb.append(", type=");
        sb.append(this.type);
        if (this.metaKey != null) {
            sb.append(", meta_key=");
            sb.append(this.metaKey);
        }
        sb.replace(0, 2, "ImagePreview{");
        sb.append('}');
        return sb.toString();
    }

    public ImagePreview(Parcel parcel) {
        super(parcel);
        this.data = parcel.readString();
        this.type = parcel.readLong();
        this.metaKey = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImagePreview)) {
            return false;
        }
        ImagePreview imagePreview = (ImagePreview) obj;
        if (unknownFields().equals(imagePreview.unknownFields()) && Internal.equals(this.data, imagePreview.data) && Internal.equals(Long.valueOf(this.type), Long.valueOf(imagePreview.type)) && Internal.equals(this.metaKey, imagePreview.metaKey)) {
            return true;
        }
        return false;
    }

    public ImagePreview(String str, Long l, String str2) {
        this(str, l, str2, ByteString.EMPTY);
    }

    public ImagePreview(String str, Long l, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.data = str;
        this.type = l.longValue();
        this.metaKey = str2;
    }
}
