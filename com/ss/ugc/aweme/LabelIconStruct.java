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
public final class LabelIconStruct extends Message<LabelIconStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon_img")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel iconImg;

    @SerializedName("position")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int position;

    @SerializedName("scale")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int scale;
    public static final Parcelable.Creator<LabelIconStruct> CREATOR = new C445510HSg(LabelIconStruct.class);
    public static final ProtoAdapter<LabelIconStruct> ADAPTER = new ProtoAdapter_LabelIconStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.iconImg, i);
        parcel.writeInt(this.position);
        parcel.writeInt(this.scale);
    }

    public static final class ProtoAdapter_LabelIconStruct extends ProtoAdapter<LabelIconStruct> {
        public ProtoAdapter_LabelIconStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelIconStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelIconStruct labelIconStruct) {
            int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, labelIconStruct.iconImg);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(labelIconStruct.position)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(labelIconStruct.scale)) + labelIconStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelIconStruct decode(ProtoReader protoReader) {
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
                                builder.scale(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.position(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.icon_img(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelIconStruct labelIconStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, labelIconStruct.iconImg);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(labelIconStruct.position));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(labelIconStruct.scale));
            protoWriter.writeBytes(labelIconStruct.unknownFields());
        }
    }

    public LabelIconStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelIconStruct, Builder> {
        public UrlModel icon_img;
        public int position;
        public int scale;

        @Override // com.squareup.wire.Message.Builder
        public LabelIconStruct build() {
            return new LabelIconStruct(this.icon_img, Integer.valueOf(this.position), Integer.valueOf(this.scale), buildUnknownFields());
        }

        public Builder icon_img(UrlModel urlModel) {
            this.icon_img = urlModel;
            return this;
        }

        public Builder position(Integer num) {
            if (num == null) {
                return this;
            }
            this.position = num.intValue();
            return this;
        }

        public Builder scale(Integer num) {
            if (num == null) {
                return this;
            }
            this.scale = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon_img = this.iconImg;
        builder.position = this.position;
        builder.scale = this.scale;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.iconImg, Integer.valueOf(this.position), Integer.valueOf(this.scale));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.iconImg != null) {
            sb.append(", icon_img=");
            sb.append(this.iconImg);
        }
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.replace(0, 2, "LabelIconStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LabelIconStruct(Parcel parcel) {
        super(parcel);
        this.iconImg = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.position = parcel.readInt();
        this.scale = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelIconStruct)) {
            return false;
        }
        LabelIconStruct labelIconStruct = (LabelIconStruct) obj;
        if (unknownFields().equals(labelIconStruct.unknownFields()) && Internal.equals(this.iconImg, labelIconStruct.iconImg) && Internal.equals(Integer.valueOf(this.position), Integer.valueOf(labelIconStruct.position)) && Internal.equals(Integer.valueOf(this.scale), Integer.valueOf(labelIconStruct.scale))) {
            return true;
        }
        return false;
    }

    public LabelIconStruct(UrlModel urlModel, Integer num, Integer num2) {
        this(urlModel, num, num2, ByteString.EMPTY);
    }

    public LabelIconStruct(UrlModel urlModel, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.iconImg = urlModel;
        this.position = num.intValue();
        this.scale = num2.intValue();
    }
}
