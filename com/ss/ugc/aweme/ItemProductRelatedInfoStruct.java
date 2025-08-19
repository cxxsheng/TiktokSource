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
public final class ItemProductRelatedInfoStruct extends Message<ItemProductRelatedInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("raw_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String rawData;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int type;
    public static final Parcelable.Creator<ItemProductRelatedInfoStruct> CREATOR = new C445510HSg(ItemProductRelatedInfoStruct.class);
    public static final ProtoAdapter<ItemProductRelatedInfoStruct> ADAPTER = new ProtoAdapter_ItemProductRelatedInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.rawData);
    }

    public static final class ProtoAdapter_ItemProductRelatedInfoStruct extends ProtoAdapter<ItemProductRelatedInfoStruct> {
        public ProtoAdapter_ItemProductRelatedInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemProductRelatedInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemProductRelatedInfoStruct itemProductRelatedInfoStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(itemProductRelatedInfoStruct.type)) + ProtoAdapter.STRING.encodedSizeWithTag(2, itemProductRelatedInfoStruct.rawData) + itemProductRelatedInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemProductRelatedInfoStruct decode(ProtoReader protoReader) {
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
                            builder.raw_data(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ItemProductRelatedInfoStruct itemProductRelatedInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(itemProductRelatedInfoStruct.type));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, itemProductRelatedInfoStruct.rawData);
            protoWriter.writeBytes(itemProductRelatedInfoStruct.unknownFields());
        }
    }

    public ItemProductRelatedInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ItemProductRelatedInfoStruct, Builder> {
        public String raw_data;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public ItemProductRelatedInfoStruct build() {
            return new ItemProductRelatedInfoStruct(Integer.valueOf(this.type), this.raw_data, buildUnknownFields());
        }

        public Builder raw_data(String str) {
            this.raw_data = str;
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
        builder.raw_data = this.rawData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.rawData);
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
        if (this.rawData != null) {
            sb.append(", raw_data=");
            sb.append(this.rawData);
        }
        sb.replace(0, 2, "ItemProductRelatedInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ItemProductRelatedInfoStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.rawData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemProductRelatedInfoStruct)) {
            return false;
        }
        ItemProductRelatedInfoStruct itemProductRelatedInfoStruct = (ItemProductRelatedInfoStruct) obj;
        if (unknownFields().equals(itemProductRelatedInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(itemProductRelatedInfoStruct.type)) && Internal.equals(this.rawData, itemProductRelatedInfoStruct.rawData)) {
            return true;
        }
        return false;
    }

    public ItemProductRelatedInfoStruct(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public ItemProductRelatedInfoStruct(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.rawData = str;
    }
}
