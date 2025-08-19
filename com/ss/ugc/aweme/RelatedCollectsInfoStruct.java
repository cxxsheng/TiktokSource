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
public final class RelatedCollectsInfoStruct extends Message<RelatedCollectsInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("high_quality_collects_info")
    @WireField(adapter = "com.ss.ugc.aweme.CollectsInfoStruct#ADAPTER", label = WireField.Label.REQUIRED, tag = 2)
    public CollectsInfoStruct highQualityCollectsInfo;

    @SerializedName("related_high_quality_collects_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int relatedHighQualityCollectsType;
    public static final Parcelable.Creator<RelatedCollectsInfoStruct> CREATOR = new C445510HSg(RelatedCollectsInfoStruct.class);
    public static final ProtoAdapter<RelatedCollectsInfoStruct> ADAPTER = new ProtoAdapter_RelatedCollectsInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.relatedHighQualityCollectsType);
        parcel.writeParcelable(this.highQualityCollectsInfo, i);
    }

    public static final class ProtoAdapter_RelatedCollectsInfoStruct extends ProtoAdapter<RelatedCollectsInfoStruct> {
        public ProtoAdapter_RelatedCollectsInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedCollectsInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedCollectsInfoStruct relatedCollectsInfoStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(relatedCollectsInfoStruct.relatedHighQualityCollectsType)) + CollectsInfoStruct.ADAPTER.encodedSizeWithTag(2, relatedCollectsInfoStruct.highQualityCollectsInfo) + relatedCollectsInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedCollectsInfoStruct decode(ProtoReader protoReader) {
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
                            builder.high_quality_collects_info(CollectsInfoStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.related_high_quality_collects_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedCollectsInfoStruct relatedCollectsInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(relatedCollectsInfoStruct.relatedHighQualityCollectsType));
            CollectsInfoStruct.ADAPTER.encodeWithTag(protoWriter, 2, relatedCollectsInfoStruct.highQualityCollectsInfo);
            protoWriter.writeBytes(relatedCollectsInfoStruct.unknownFields());
        }
    }

    public RelatedCollectsInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedCollectsInfoStruct, Builder> {
        public CollectsInfoStruct high_quality_collects_info;
        public int related_high_quality_collects_type;

        @Override // com.squareup.wire.Message.Builder
        public RelatedCollectsInfoStruct build() {
            return new RelatedCollectsInfoStruct(Integer.valueOf(this.related_high_quality_collects_type), this.high_quality_collects_info, buildUnknownFields());
        }

        public Builder high_quality_collects_info(CollectsInfoStruct collectsInfoStruct) {
            this.high_quality_collects_info = collectsInfoStruct;
            return this;
        }

        public Builder related_high_quality_collects_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.related_high_quality_collects_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.related_high_quality_collects_type = this.relatedHighQualityCollectsType;
        builder.high_quality_collects_info = this.highQualityCollectsInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.relatedHighQualityCollectsType), this.highQualityCollectsInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", related_high_quality_collects_type=");
        sb.append(this.relatedHighQualityCollectsType);
        if (this.highQualityCollectsInfo != null) {
            sb.append(", high_quality_collects_info=");
            sb.append(this.highQualityCollectsInfo);
        }
        sb.replace(0, 2, "RelatedCollectsInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedCollectsInfoStruct(Parcel parcel) {
        super(parcel);
        this.relatedHighQualityCollectsType = parcel.readInt();
        this.highQualityCollectsInfo = (CollectsInfoStruct) parcel.readParcelable(CollectsInfoStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedCollectsInfoStruct)) {
            return false;
        }
        RelatedCollectsInfoStruct relatedCollectsInfoStruct = (RelatedCollectsInfoStruct) obj;
        if (unknownFields().equals(relatedCollectsInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.relatedHighQualityCollectsType), Integer.valueOf(relatedCollectsInfoStruct.relatedHighQualityCollectsType)) && Internal.equals(this.highQualityCollectsInfo, relatedCollectsInfoStruct.highQualityCollectsInfo)) {
            return true;
        }
        return false;
    }

    public RelatedCollectsInfoStruct(Integer num, CollectsInfoStruct collectsInfoStruct) {
        this(num, collectsInfoStruct, ByteString.EMPTY);
    }

    public RelatedCollectsInfoStruct(Integer num, CollectsInfoStruct collectsInfoStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.relatedHighQualityCollectsType = num.intValue();
        this.highQualityCollectsInfo = collectsInfoStruct;
    }
}
