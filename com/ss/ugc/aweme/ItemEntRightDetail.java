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
public final class ItemEntRightDetail extends Message<ItemEntRightDetail, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("right_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int rightStatus;

    @SerializedName("right_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int rightType;
    public static final Parcelable.Creator<ItemEntRightDetail> CREATOR = new C445510HSg(ItemEntRightDetail.class);
    public static final ProtoAdapter<ItemEntRightDetail> ADAPTER = new ProtoAdapter_ItemEntRightDetail();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.rightType);
        parcel.writeInt(this.rightStatus);
    }

    public static final class ProtoAdapter_ItemEntRightDetail extends ProtoAdapter<ItemEntRightDetail> {
        public ProtoAdapter_ItemEntRightDetail() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemEntRightDetail.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemEntRightDetail itemEntRightDetail) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(itemEntRightDetail.rightType)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(itemEntRightDetail.rightStatus)) + itemEntRightDetail.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemEntRightDetail decode(ProtoReader protoReader) {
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
                            builder.right_status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.right_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemEntRightDetail itemEntRightDetail) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(itemEntRightDetail.rightType));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(itemEntRightDetail.rightStatus));
            protoWriter.writeBytes(itemEntRightDetail.unknownFields());
        }
    }

    public ItemEntRightDetail() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ItemEntRightDetail, Builder> {
        public int right_status;
        public int right_type;

        @Override // com.squareup.wire.Message.Builder
        public ItemEntRightDetail build() {
            return new ItemEntRightDetail(Integer.valueOf(this.right_type), Integer.valueOf(this.right_status), buildUnknownFields());
        }

        public Builder right_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.right_status = num.intValue();
            return this;
        }

        public Builder right_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.right_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.right_type = this.rightType;
        builder.right_status = this.rightStatus;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.rightType), Integer.valueOf(this.rightStatus));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", right_type=");
        sb.append(this.rightType);
        sb.append(", right_status=");
        sb.append(this.rightStatus);
        sb.replace(0, 2, "ItemEntRightDetail{");
        sb.append('}');
        return sb.toString();
    }

    public ItemEntRightDetail(Parcel parcel) {
        super(parcel);
        this.rightType = parcel.readInt();
        this.rightStatus = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemEntRightDetail)) {
            return false;
        }
        ItemEntRightDetail itemEntRightDetail = (ItemEntRightDetail) obj;
        if (unknownFields().equals(itemEntRightDetail.unknownFields()) && Internal.equals(Integer.valueOf(this.rightType), Integer.valueOf(itemEntRightDetail.rightType)) && Internal.equals(Integer.valueOf(this.rightStatus), Integer.valueOf(itemEntRightDetail.rightStatus))) {
            return true;
        }
        return false;
    }

    public ItemEntRightDetail(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public ItemEntRightDetail(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.rightType = num.intValue();
        this.rightStatus = num2.intValue();
    }
}
