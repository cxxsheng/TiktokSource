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
public final class LifeCardImagePoiInfo extends Message<LifeCardImagePoiInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("backend_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String backendType;

    @SerializedName("city_code")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String cityCode;

    @SerializedName("poi_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String poiId;
    public static final Parcelable.Creator<LifeCardImagePoiInfo> CREATOR = new C445510HSg(LifeCardImagePoiInfo.class);
    public static final ProtoAdapter<LifeCardImagePoiInfo> ADAPTER = new ProtoAdapter_LifeCardImagePoiInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.poiId);
        parcel.writeString(this.backendType);
        parcel.writeString(this.cityCode);
    }

    public static final class ProtoAdapter_LifeCardImagePoiInfo extends ProtoAdapter<LifeCardImagePoiInfo> {
        public ProtoAdapter_LifeCardImagePoiInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LifeCardImagePoiInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifeCardImagePoiInfo lifeCardImagePoiInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lifeCardImagePoiInfo.poiId) + protoAdapter.encodedSizeWithTag(2, lifeCardImagePoiInfo.backendType) + protoAdapter.encodedSizeWithTag(3, lifeCardImagePoiInfo.cityCode) + lifeCardImagePoiInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifeCardImagePoiInfo decode(ProtoReader protoReader) {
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
                                builder.city_code(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.backend_type(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.poi_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LifeCardImagePoiInfo lifeCardImagePoiInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lifeCardImagePoiInfo.poiId);
            protoAdapter.encodeWithTag(protoWriter, 2, lifeCardImagePoiInfo.backendType);
            protoAdapter.encodeWithTag(protoWriter, 3, lifeCardImagePoiInfo.cityCode);
            protoWriter.writeBytes(lifeCardImagePoiInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LifeCardImagePoiInfo, Builder> {
        public String backend_type;
        public String city_code;
        public String poi_id;

        @Override // com.squareup.wire.Message.Builder
        public LifeCardImagePoiInfo build() {
            return new LifeCardImagePoiInfo(this.poi_id, this.backend_type, this.city_code, buildUnknownFields());
        }

        public Builder backend_type(String str) {
            this.backend_type = str;
            return this;
        }

        public Builder city_code(String str) {
            this.city_code = str;
            return this;
        }

        public Builder poi_id(String str) {
            this.poi_id = str;
            return this;
        }
    }

    public LifeCardImagePoiInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.poi_id = this.poiId;
        builder.backend_type = this.backendType;
        builder.city_code = this.cityCode;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.poiId, this.backendType, this.cityCode);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.poiId != null) {
            sb.append(", poi_id=");
            sb.append(this.poiId);
        }
        if (this.backendType != null) {
            sb.append(", backend_type=");
            sb.append(this.backendType);
        }
        if (this.cityCode != null) {
            sb.append(", city_code=");
            sb.append(this.cityCode);
        }
        sb.replace(0, 2, "LifeCardImagePoiInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LifeCardImagePoiInfo(Parcel parcel) {
        super(parcel);
        this.poiId = parcel.readString();
        this.backendType = parcel.readString();
        this.cityCode = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifeCardImagePoiInfo)) {
            return false;
        }
        LifeCardImagePoiInfo lifeCardImagePoiInfo = (LifeCardImagePoiInfo) obj;
        if (unknownFields().equals(lifeCardImagePoiInfo.unknownFields()) && Internal.equals(this.poiId, lifeCardImagePoiInfo.poiId) && Internal.equals(this.backendType, lifeCardImagePoiInfo.backendType) && Internal.equals(this.cityCode, lifeCardImagePoiInfo.cityCode)) {
            return true;
        }
        return false;
    }

    public LifeCardImagePoiInfo(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public LifeCardImagePoiInfo(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.poiId = str;
        this.backendType = str2;
        this.cityCode = str3;
    }
}
