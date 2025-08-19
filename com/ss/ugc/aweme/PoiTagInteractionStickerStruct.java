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
public final class PoiTagInteractionStickerStruct extends Message<PoiTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("poi_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String poiId;
    public static final Parcelable.Creator<PoiTagInteractionStickerStruct> CREATOR = new C445510HSg(PoiTagInteractionStickerStruct.class);
    public static final ProtoAdapter<PoiTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_PoiTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.poiId);
    }

    public static final class ProtoAdapter_PoiTagInteractionStickerStruct extends ProtoAdapter<PoiTagInteractionStickerStruct> {
        public ProtoAdapter_PoiTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiTagInteractionStickerStruct poiTagInteractionStickerStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, poiTagInteractionStickerStruct.poiId) + poiTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiTagInteractionStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PoiTagInteractionStickerStruct poiTagInteractionStickerStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, poiTagInteractionStickerStruct.poiId);
            protoWriter.writeBytes(poiTagInteractionStickerStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PoiTagInteractionStickerStruct, Builder> {
        public String poi_id;

        @Override // com.squareup.wire.Message.Builder
        public PoiTagInteractionStickerStruct build() {
            return new PoiTagInteractionStickerStruct(this.poi_id, buildUnknownFields());
        }

        public Builder poi_id(String str) {
            this.poi_id = str;
            return this;
        }
    }

    public PoiTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.poiId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.poi_id = this.poiId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.poiId != null) {
            sb.append(", poi_id=");
            sb.append(this.poiId);
        }
        sb.replace(0, 2, "PoiTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiTagInteractionStickerStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public PoiTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.poiId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiTagInteractionStickerStruct)) {
            return false;
        }
        PoiTagInteractionStickerStruct poiTagInteractionStickerStruct = (PoiTagInteractionStickerStruct) obj;
        if (unknownFields().equals(poiTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.poiId, poiTagInteractionStickerStruct.poiId)) {
            return true;
        }
        return false;
    }

    public PoiTagInteractionStickerStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.poiId = str;
    }
}
