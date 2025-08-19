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
public final class WaterMarkInfo extends Message<WaterMarkInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel icon;

    @SerializedName("position")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int position;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int type;
    public static final Parcelable.Creator<WaterMarkInfo> CREATOR = new C445510HSg(WaterMarkInfo.class);
    public static final ProtoAdapter<WaterMarkInfo> ADAPTER = new ProtoAdapter_WaterMarkInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.icon, i);
        parcel.writeInt(this.position);
        parcel.writeInt(this.type);
    }

    public static final class ProtoAdapter_WaterMarkInfo extends ProtoAdapter<WaterMarkInfo> {
        public ProtoAdapter_WaterMarkInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, WaterMarkInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WaterMarkInfo waterMarkInfo) {
            int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, waterMarkInfo.icon);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(waterMarkInfo.position)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(waterMarkInfo.type)) + waterMarkInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WaterMarkInfo decode(ProtoReader protoReader) {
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
                                builder.type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.position(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.icon(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, WaterMarkInfo waterMarkInfo) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, waterMarkInfo.icon);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(waterMarkInfo.position));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(waterMarkInfo.type));
            protoWriter.writeBytes(waterMarkInfo.unknownFields());
        }
    }

    public WaterMarkInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<WaterMarkInfo, Builder> {
        public UrlModel icon;
        public int position;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public WaterMarkInfo build() {
            return new WaterMarkInfo(this.icon, Integer.valueOf(this.position), Integer.valueOf(this.type), buildUnknownFields());
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder position(Integer num) {
            if (num == null) {
                return this;
            }
            this.position = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon = this.icon;
        builder.position = this.position;
        builder.type = this.type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.icon, Integer.valueOf(this.position), Integer.valueOf(this.type));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", type=");
        sb.append(this.type);
        sb.replace(0, 2, "WaterMarkInfo{");
        sb.append('}');
        return sb.toString();
    }

    public WaterMarkInfo(Parcel parcel) {
        super(parcel);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.position = parcel.readInt();
        this.type = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WaterMarkInfo)) {
            return false;
        }
        WaterMarkInfo waterMarkInfo = (WaterMarkInfo) obj;
        if (unknownFields().equals(waterMarkInfo.unknownFields()) && Internal.equals(this.icon, waterMarkInfo.icon) && Internal.equals(Integer.valueOf(this.position), Integer.valueOf(waterMarkInfo.position)) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(waterMarkInfo.type))) {
            return true;
        }
        return false;
    }

    public WaterMarkInfo(UrlModel urlModel, Integer num, Integer num2) {
        this(urlModel, num, num2, ByteString.EMPTY);
    }

    public WaterMarkInfo(UrlModel urlModel, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = urlModel;
        this.position = num.intValue();
        this.type = num2.intValue();
    }
}
