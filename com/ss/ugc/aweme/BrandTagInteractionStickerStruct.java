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
public final class BrandTagInteractionStickerStruct extends Message<BrandTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("brand_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String brandId;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;
    public static final Parcelable.Creator<BrandTagInteractionStickerStruct> CREATOR = new C445510HSg(BrandTagInteractionStickerStruct.class);
    public static final ProtoAdapter<BrandTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_BrandTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.brandId);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_BrandTagInteractionStickerStruct extends ProtoAdapter<BrandTagInteractionStickerStruct> {
        public ProtoAdapter_BrandTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, BrandTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BrandTagInteractionStickerStruct brandTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, brandTagInteractionStickerStruct.brandId) + protoAdapter.encodedSizeWithTag(2, brandTagInteractionStickerStruct.schema) + brandTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BrandTagInteractionStickerStruct decode(ProtoReader protoReader) {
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
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.brand_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BrandTagInteractionStickerStruct brandTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, brandTagInteractionStickerStruct.brandId);
            protoAdapter.encodeWithTag(protoWriter, 2, brandTagInteractionStickerStruct.schema);
            protoWriter.writeBytes(brandTagInteractionStickerStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BrandTagInteractionStickerStruct, Builder> {
        public String brand_id;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public BrandTagInteractionStickerStruct build() {
            return new BrandTagInteractionStickerStruct(this.brand_id, this.schema, buildUnknownFields());
        }

        public Builder brand_id(String str) {
            this.brand_id = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }
    }

    public BrandTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.brand_id = this.brandId;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.brandId, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.brandId != null) {
            sb.append(", brand_id=");
            sb.append(this.brandId);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "BrandTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public BrandTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.brandId = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrandTagInteractionStickerStruct)) {
            return false;
        }
        BrandTagInteractionStickerStruct brandTagInteractionStickerStruct = (BrandTagInteractionStickerStruct) obj;
        if (unknownFields().equals(brandTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.brandId, brandTagInteractionStickerStruct.brandId) && Internal.equals(this.schema, brandTagInteractionStickerStruct.schema)) {
            return true;
        }
        return false;
    }

    public BrandTagInteractionStickerStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public BrandTagInteractionStickerStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.brandId = str;
        this.schema = str2;
    }
}
