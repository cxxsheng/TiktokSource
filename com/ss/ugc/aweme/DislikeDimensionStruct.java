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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class DislikeDimensionStruct extends Message<DislikeDimensionStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("dimension_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int dimensionId;

    @SerializedName("en_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String enName;

    @SerializedName("entitys")
    @WireField(adapter = "com.ss.ugc.aweme.DislikeEntityStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<DislikeEntityStruct> entitys;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel icon;
    public static final Parcelable.Creator<DislikeDimensionStruct> CREATOR = new C445510HSg(DislikeDimensionStruct.class);
    public static final ProtoAdapter<DislikeDimensionStruct> ADAPTER = new ProtoAdapter_DislikeDimensionStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dimensionId);
        parcel.writeParcelable(this.icon, i);
        parcel.writeTypedList(this.entitys);
        parcel.writeString(this.enName);
    }

    public static final class ProtoAdapter_DislikeDimensionStruct extends ProtoAdapter<DislikeDimensionStruct> {
        public ProtoAdapter_DislikeDimensionStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DislikeDimensionStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DislikeDimensionStruct dislikeDimensionStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(dislikeDimensionStruct.dimensionId)) + UrlModel.ADAPTER.encodedSizeWithTag(2, dislikeDimensionStruct.icon) + DislikeEntityStruct.ADAPTER.asRepeated().encodedSizeWithTag(3, dislikeDimensionStruct.entitys) + ProtoAdapter.STRING.encodedSizeWithTag(4, dislikeDimensionStruct.enName) + dislikeDimensionStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DislikeDimensionStruct decode(ProtoReader protoReader) {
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
                                    builder.en_name(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.entitys.add(DislikeEntityStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.dimension_id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DislikeDimensionStruct dislikeDimensionStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(dislikeDimensionStruct.dimensionId));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, dislikeDimensionStruct.icon);
            DislikeEntityStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, dislikeDimensionStruct.entitys);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dislikeDimensionStruct.enName);
            protoWriter.writeBytes(dislikeDimensionStruct.unknownFields());
        }
    }

    public DislikeDimensionStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DislikeDimensionStruct, Builder> {
        public int dimension_id;
        public String en_name;
        public List<DislikeEntityStruct> entitys = Internal.newMutableList();
        public UrlModel icon;

        @Override // com.squareup.wire.Message.Builder
        public DislikeDimensionStruct build() {
            return new DislikeDimensionStruct(Integer.valueOf(this.dimension_id), this.icon, this.entitys, this.en_name, buildUnknownFields());
        }

        public Builder en_name(String str) {
            this.en_name = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder entitys(List<DislikeEntityStruct> list) {
            Internal.checkElementsNotNull(list);
            this.entitys = list;
            return this;
        }

        public Builder dimension_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.dimension_id = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.dimensionId), this.icon, this.entitys, this.enName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.dimension_id = this.dimensionId;
        builder.icon = this.icon;
        builder.entitys = Internal.copyOf("entitys", this.entitys);
        builder.en_name = this.enName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", dimension_id=");
        sb.append(this.dimensionId);
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        List<DislikeEntityStruct> list = this.entitys;
        if (list != null && !list.isEmpty()) {
            sb.append(", entitys=");
            sb.append(this.entitys);
        }
        if (this.enName != null) {
            sb.append(", en_name=");
            sb.append(this.enName);
        }
        sb.replace(0, 2, "DislikeDimensionStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DislikeDimensionStruct(Parcel parcel) {
        super(parcel);
        this.dimensionId = parcel.readInt();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.entitys = parcel.createTypedArrayList(DislikeEntityStruct.CREATOR);
        this.enName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DislikeDimensionStruct)) {
            return false;
        }
        DislikeDimensionStruct dislikeDimensionStruct = (DislikeDimensionStruct) obj;
        if (unknownFields().equals(dislikeDimensionStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.dimensionId), Integer.valueOf(dislikeDimensionStruct.dimensionId)) && Internal.equals(this.icon, dislikeDimensionStruct.icon) && Internal.equals(this.entitys, dislikeDimensionStruct.entitys) && Internal.equals(this.enName, dislikeDimensionStruct.enName)) {
            return true;
        }
        return false;
    }

    public DislikeDimensionStruct(Integer num, UrlModel urlModel, List<DislikeEntityStruct> list, String str) {
        this(num, urlModel, list, str, ByteString.EMPTY);
    }

    public DislikeDimensionStruct(Integer num, UrlModel urlModel, List<DislikeEntityStruct> list, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.dimensionId = num.intValue();
        this.icon = urlModel;
        this.entitys = Internal.immutableCopyOf("entitys", list);
        this.enName = str;
    }
}
