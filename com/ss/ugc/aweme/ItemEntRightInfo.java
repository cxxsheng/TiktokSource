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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ItemEntRightInfo extends Message<ItemEntRightInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ent_rights")
    @WireField(adapter = "com.ss.ugc.aweme.ItemEntRightDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<ItemEntRightDetail> entRights;

    @SerializedName("right_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int rightStatus;
    public static final Parcelable.Creator<ItemEntRightInfo> CREATOR = new C445510HSg(ItemEntRightInfo.class);
    public static final ProtoAdapter<ItemEntRightInfo> ADAPTER = new ProtoAdapter_ItemEntRightInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.entRights);
        parcel.writeInt(this.rightStatus);
    }

    public static final class ProtoAdapter_ItemEntRightInfo extends ProtoAdapter<ItemEntRightInfo> {
        public ProtoAdapter_ItemEntRightInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemEntRightInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemEntRightInfo itemEntRightInfo) {
            return ItemEntRightDetail.ADAPTER.asRepeated().encodedSizeWithTag(1, itemEntRightInfo.entRights) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(itemEntRightInfo.rightStatus)) + itemEntRightInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemEntRightInfo decode(ProtoReader protoReader) {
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
                        builder.ent_rights.add(ItemEntRightDetail.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemEntRightInfo itemEntRightInfo) {
            ItemEntRightDetail.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, itemEntRightInfo.entRights);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(itemEntRightInfo.rightStatus));
            protoWriter.writeBytes(itemEntRightInfo.unknownFields());
        }
    }

    public ItemEntRightInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ItemEntRightInfo, Builder> {
        public List<ItemEntRightDetail> ent_rights = Internal.newMutableList();
        public int right_status;

        @Override // com.squareup.wire.Message.Builder
        public ItemEntRightInfo build() {
            return new ItemEntRightInfo(this.ent_rights, Integer.valueOf(this.right_status), buildUnknownFields());
        }

        public Builder ent_rights(List<ItemEntRightDetail> list) {
            Internal.checkElementsNotNull(list);
            this.ent_rights = list;
            return this;
        }

        public Builder right_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.right_status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ent_rights = Internal.copyOf("entRights", this.entRights);
        builder.right_status = this.rightStatus;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.entRights, Integer.valueOf(this.rightStatus));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<ItemEntRightDetail> list = this.entRights;
        if (list != null && !list.isEmpty()) {
            sb.append(", ent_rights=");
            sb.append(this.entRights);
        }
        sb.append(", right_status=");
        sb.append(this.rightStatus);
        sb.replace(0, 2, "ItemEntRightInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ItemEntRightInfo(Parcel parcel) {
        super(parcel);
        this.entRights = parcel.createTypedArrayList(ItemEntRightDetail.CREATOR);
        this.rightStatus = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemEntRightInfo)) {
            return false;
        }
        ItemEntRightInfo itemEntRightInfo = (ItemEntRightInfo) obj;
        if (unknownFields().equals(itemEntRightInfo.unknownFields()) && Internal.equals(this.entRights, itemEntRightInfo.entRights) && Internal.equals(Integer.valueOf(this.rightStatus), Integer.valueOf(itemEntRightInfo.rightStatus))) {
            return true;
        }
        return false;
    }

    public ItemEntRightInfo(List<ItemEntRightDetail> list, Integer num) {
        this(list, num, ByteString.EMPTY);
    }

    public ItemEntRightInfo(List<ItemEntRightDetail> list, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.entRights = Internal.immutableCopyOf("entRights", list);
        this.rightStatus = num.intValue();
    }
}
