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
public final class PoiDcardLayer extends Message<PoiDcardLayer, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("template_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String templateData;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;

    @SerializedName("uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String uri;
    public static final Parcelable.Creator<PoiDcardLayer> CREATOR = new C445510HSg(PoiDcardLayer.class);
    public static final ProtoAdapter<PoiDcardLayer> ADAPTER = new ProtoAdapter_PoiDcardLayer();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.uri);
        parcel.writeString(this.templateData);
    }

    public static final class ProtoAdapter_PoiDcardLayer extends ProtoAdapter<PoiDcardLayer> {
        public ProtoAdapter_PoiDcardLayer() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiDcardLayer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiDcardLayer poiDcardLayer) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(poiDcardLayer.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, poiDcardLayer.uri) + protoAdapter.encodedSizeWithTag(3, poiDcardLayer.templateData) + poiDcardLayer.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiDcardLayer decode(ProtoReader protoReader) {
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
                                builder.template_data(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.uri(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PoiDcardLayer poiDcardLayer) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(poiDcardLayer.type));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, poiDcardLayer.uri);
            protoAdapter.encodeWithTag(protoWriter, 3, poiDcardLayer.templateData);
            protoWriter.writeBytes(poiDcardLayer.unknownFields());
        }
    }

    public PoiDcardLayer() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PoiDcardLayer, Builder> {
        public String template_data;
        public int type;
        public String uri;

        @Override // com.squareup.wire.Message.Builder
        public PoiDcardLayer build() {
            return new PoiDcardLayer(Integer.valueOf(this.type), this.uri, this.template_data, buildUnknownFields());
        }

        public Builder template_data(String str) {
            this.template_data = str;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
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
        builder.type = this.type;
        builder.uri = this.uri;
        builder.template_data = this.templateData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.uri, this.templateData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        if (this.templateData != null) {
            sb.append(", template_data=");
            sb.append(this.templateData);
        }
        sb.replace(0, 2, "PoiDcardLayer{");
        sb.append('}');
        return sb.toString();
    }

    public PoiDcardLayer(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.uri = parcel.readString();
        this.templateData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiDcardLayer)) {
            return false;
        }
        PoiDcardLayer poiDcardLayer = (PoiDcardLayer) obj;
        if (unknownFields().equals(poiDcardLayer.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(poiDcardLayer.type)) && Internal.equals(this.uri, poiDcardLayer.uri) && Internal.equals(this.templateData, poiDcardLayer.templateData)) {
            return true;
        }
        return false;
    }

    public PoiDcardLayer(Integer num, String str, String str2) {
        this(num, str, str2, ByteString.EMPTY);
    }

    public PoiDcardLayer(Integer num, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.uri = str;
        this.templateData = str2;
    }
}
