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
public final class SeriesBarTagInfo extends Message<SeriesBarTagInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int height;

    @SerializedName("icon_for_bar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel iconForBar;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int width;
    public static final Parcelable.Creator<SeriesBarTagInfo> CREATOR = new C445510HSg(SeriesBarTagInfo.class);
    public static final ProtoAdapter<SeriesBarTagInfo> ADAPTER = new ProtoAdapter_SeriesBarTagInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.iconForBar, i);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }

    public static final class ProtoAdapter_SeriesBarTagInfo extends ProtoAdapter<SeriesBarTagInfo> {
        public ProtoAdapter_SeriesBarTagInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesBarTagInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesBarTagInfo seriesBarTagInfo) {
            int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, seriesBarTagInfo.iconForBar);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(seriesBarTagInfo.width)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(seriesBarTagInfo.height)) + seriesBarTagInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesBarTagInfo decode(ProtoReader protoReader) {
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
                                builder.height(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.icon_for_bar(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesBarTagInfo seriesBarTagInfo) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, seriesBarTagInfo.iconForBar);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(seriesBarTagInfo.width));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(seriesBarTagInfo.height));
            protoWriter.writeBytes(seriesBarTagInfo.unknownFields());
        }
    }

    public SeriesBarTagInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesBarTagInfo, Builder> {
        public int height;
        public UrlModel icon_for_bar;
        public int width;

        @Override // com.squareup.wire.Message.Builder
        public SeriesBarTagInfo build() {
            return new SeriesBarTagInfo(this.icon_for_bar, Integer.valueOf(this.width), Integer.valueOf(this.height), buildUnknownFields());
        }

        public Builder icon_for_bar(UrlModel urlModel) {
            this.icon_for_bar = urlModel;
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
            return this;
        }

        public Builder width(Integer num) {
            if (num == null) {
                return this;
            }
            this.width = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon_for_bar = this.iconForBar;
        builder.width = this.width;
        builder.height = this.height;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.iconForBar, Integer.valueOf(this.width), Integer.valueOf(this.height));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.iconForBar != null) {
            sb.append(", icon_for_bar=");
            sb.append(this.iconForBar);
        }
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.replace(0, 2, "SeriesBarTagInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesBarTagInfo(Parcel parcel) {
        super(parcel);
        this.iconForBar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesBarTagInfo)) {
            return false;
        }
        SeriesBarTagInfo seriesBarTagInfo = (SeriesBarTagInfo) obj;
        if (unknownFields().equals(seriesBarTagInfo.unknownFields()) && Internal.equals(this.iconForBar, seriesBarTagInfo.iconForBar) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(seriesBarTagInfo.width)) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(seriesBarTagInfo.height))) {
            return true;
        }
        return false;
    }

    public SeriesBarTagInfo(UrlModel urlModel, Integer num, Integer num2) {
        this(urlModel, num, num2, ByteString.EMPTY);
    }

    public SeriesBarTagInfo(UrlModel urlModel, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.iconForBar = urlModel;
        this.width = num.intValue();
        this.height = num2.intValue();
    }
}
