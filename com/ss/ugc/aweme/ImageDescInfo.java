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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ImageDescInfo extends Message<ImageDescInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String desc;

    @SerializedName("end_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String endDesc;

    @SerializedName("minor_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String minorDesc;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<ImageDescInfo> CREATOR = new C445510HSg(ImageDescInfo.class);
    public static final ProtoAdapter<ImageDescInfo> ADAPTER = new ProtoAdapter_ImageDescInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.endDesc);
        parcel.writeString(this.minorDesc);
    }

    public static final class ProtoAdapter_ImageDescInfo extends ProtoAdapter<ImageDescInfo> {
        public ProtoAdapter_ImageDescInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageDescInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageDescInfo imageDescInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, imageDescInfo.title) + protoAdapter.encodedSizeWithTag(2, imageDescInfo.desc) + protoAdapter.encodedSizeWithTag(3, imageDescInfo.endDesc) + protoAdapter.encodedSizeWithTag(4, imageDescInfo.minorDesc) + imageDescInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageDescInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.minor_desc(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.end_desc(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImageDescInfo imageDescInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imageDescInfo.title);
            protoAdapter.encodeWithTag(protoWriter, 2, imageDescInfo.desc);
            protoAdapter.encodeWithTag(protoWriter, 3, imageDescInfo.endDesc);
            protoAdapter.encodeWithTag(protoWriter, 4, imageDescInfo.minorDesc);
            protoWriter.writeBytes(imageDescInfo.unknownFields());
        }
    }

    public ImageDescInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageDescInfo, Builder> {
        public String desc;
        public String end_desc;
        public String minor_desc;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public ImageDescInfo build() {
            return new ImageDescInfo(this.title, this.desc, this.end_desc, this.minor_desc, buildUnknownFields());
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder end_desc(String str) {
            this.end_desc = str;
            return this;
        }

        public Builder minor_desc(String str) {
            this.minor_desc = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.desc = this.desc;
        builder.end_desc = this.endDesc;
        builder.minor_desc = this.minorDesc;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.desc, this.endDesc, this.minorDesc);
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
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.endDesc != null) {
            sb.append(", end_desc=");
            sb.append(this.endDesc);
        }
        if (this.minorDesc != null) {
            sb.append(", minor_desc=");
            sb.append(this.minorDesc);
        }
        sb.replace(0, 2, "ImageDescInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ImageDescInfo(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.endDesc = parcel.readString();
        this.minorDesc = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageDescInfo)) {
            return false;
        }
        ImageDescInfo imageDescInfo = (ImageDescInfo) obj;
        if (unknownFields().equals(imageDescInfo.unknownFields()) && Internal.equals(this.title, imageDescInfo.title) && Internal.equals(this.desc, imageDescInfo.desc) && Internal.equals(this.endDesc, imageDescInfo.endDesc) && Internal.equals(this.minorDesc, imageDescInfo.minorDesc)) {
            return true;
        }
        return false;
    }

    public ImageDescInfo(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, ByteString.EMPTY);
    }

    public ImageDescInfo(String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.desc = str2;
        this.endDesc = str3;
        this.minorDesc = str4;
    }
}
