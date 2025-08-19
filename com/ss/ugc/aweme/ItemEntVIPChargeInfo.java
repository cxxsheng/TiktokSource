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
public final class ItemEntVIPChargeInfo extends Message<ItemEntVIPChargeInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ent_vip_configs")
    @WireField(adapter = "com.ss.ugc.aweme.ItemEntVIPConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<ItemEntVIPConfig> entVipConfigs;
    public static final Parcelable.Creator<ItemEntVIPChargeInfo> CREATOR = new C445510HSg(ItemEntVIPChargeInfo.class);
    public static final ProtoAdapter<ItemEntVIPChargeInfo> ADAPTER = new ProtoAdapter_ItemEntVIPChargeInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.entVipConfigs);
    }

    public static final class ProtoAdapter_ItemEntVIPChargeInfo extends ProtoAdapter<ItemEntVIPChargeInfo> {
        public ProtoAdapter_ItemEntVIPChargeInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemEntVIPChargeInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemEntVIPChargeInfo itemEntVIPChargeInfo) {
            return ItemEntVIPConfig.ADAPTER.asRepeated().encodedSizeWithTag(1, itemEntVIPChargeInfo.entVipConfigs) + itemEntVIPChargeInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemEntVIPChargeInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ent_vip_configs.add(ItemEntVIPConfig.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemEntVIPChargeInfo itemEntVIPChargeInfo) {
            ItemEntVIPConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, itemEntVIPChargeInfo.entVipConfigs);
            protoWriter.writeBytes(itemEntVIPChargeInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ItemEntVIPChargeInfo, Builder> {
        public List<ItemEntVIPConfig> ent_vip_configs = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ItemEntVIPChargeInfo build() {
            return new ItemEntVIPChargeInfo(this.ent_vip_configs, buildUnknownFields());
        }

        public Builder ent_vip_configs(List<ItemEntVIPConfig> list) {
            Internal.checkElementsNotNull(list);
            this.ent_vip_configs = list;
            return this;
        }
    }

    public ItemEntVIPChargeInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.entVipConfigs);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ent_vip_configs = Internal.copyOf("entVipConfigs", this.entVipConfigs);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<ItemEntVIPConfig> list = this.entVipConfigs;
        if (list != null && !list.isEmpty()) {
            sb.append(", ent_vip_configs=");
            sb.append(this.entVipConfigs);
        }
        sb.replace(0, 2, "ItemEntVIPChargeInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ItemEntVIPChargeInfo(List<ItemEntVIPConfig> list) {
        this(list, ByteString.EMPTY);
    }

    public ItemEntVIPChargeInfo(Parcel parcel) {
        super(parcel);
        this.entVipConfigs = parcel.createTypedArrayList(ItemEntVIPConfig.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemEntVIPChargeInfo)) {
            return false;
        }
        ItemEntVIPChargeInfo itemEntVIPChargeInfo = (ItemEntVIPChargeInfo) obj;
        if (unknownFields().equals(itemEntVIPChargeInfo.unknownFields()) && Internal.equals(this.entVipConfigs, itemEntVIPChargeInfo.entVipConfigs)) {
            return true;
        }
        return false;
    }

    public ItemEntVIPChargeInfo(List<ItemEntVIPConfig> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.entVipConfigs = Internal.immutableCopyOf("entVipConfigs", list);
    }
}
