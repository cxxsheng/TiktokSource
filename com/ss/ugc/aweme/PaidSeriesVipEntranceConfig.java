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
public final class PaidSeriesVipEntranceConfig extends Message<PaidSeriesVipEntranceConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("block_ad_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<EntButtonInfo> blockAdButtons;

    @SerializedName("unblock_ad_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<EntButtonInfo> unblockAdButtons;

    @SerializedName("upper_right_buttons")
    @WireField(adapter = "com.ss.ugc.aweme.EntButtonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<EntButtonInfo> upperRightButtons;
    public static final Parcelable.Creator<PaidSeriesVipEntranceConfig> CREATOR = new C445510HSg(PaidSeriesVipEntranceConfig.class);
    public static final ProtoAdapter<PaidSeriesVipEntranceConfig> ADAPTER = new ProtoAdapter_PaidSeriesVipEntranceConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.unblockAdButtons);
        parcel.writeTypedList(this.blockAdButtons);
        parcel.writeTypedList(this.upperRightButtons);
    }

    public static final class ProtoAdapter_PaidSeriesVipEntranceConfig extends ProtoAdapter<PaidSeriesVipEntranceConfig> {
        public ProtoAdapter_PaidSeriesVipEntranceConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, PaidSeriesVipEntranceConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig) {
            ProtoAdapter<EntButtonInfo> protoAdapter = EntButtonInfo.ADAPTER;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, paidSeriesVipEntranceConfig.unblockAdButtons) + protoAdapter.asRepeated().encodedSizeWithTag(2, paidSeriesVipEntranceConfig.blockAdButtons) + protoAdapter.asRepeated().encodedSizeWithTag(3, paidSeriesVipEntranceConfig.upperRightButtons) + paidSeriesVipEntranceConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PaidSeriesVipEntranceConfig decode(ProtoReader protoReader) {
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
                                builder.upper_right_buttons.add(EntButtonInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.block_ad_buttons.add(EntButtonInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.unblock_ad_buttons.add(EntButtonInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig) {
            ProtoAdapter<EntButtonInfo> protoAdapter = EntButtonInfo.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, paidSeriesVipEntranceConfig.unblockAdButtons);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, paidSeriesVipEntranceConfig.blockAdButtons);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, paidSeriesVipEntranceConfig.upperRightButtons);
            protoWriter.writeBytes(paidSeriesVipEntranceConfig.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PaidSeriesVipEntranceConfig, Builder> {
        public List<EntButtonInfo> unblock_ad_buttons = Internal.newMutableList();
        public List<EntButtonInfo> block_ad_buttons = Internal.newMutableList();
        public List<EntButtonInfo> upper_right_buttons = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public PaidSeriesVipEntranceConfig build() {
            return new PaidSeriesVipEntranceConfig(this.unblock_ad_buttons, this.block_ad_buttons, this.upper_right_buttons, buildUnknownFields());
        }

        public Builder block_ad_buttons(List<EntButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.block_ad_buttons = list;
            return this;
        }

        public Builder unblock_ad_buttons(List<EntButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.unblock_ad_buttons = list;
            return this;
        }

        public Builder upper_right_buttons(List<EntButtonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.upper_right_buttons = list;
            return this;
        }
    }

    public PaidSeriesVipEntranceConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.unblockAdButtons, this.blockAdButtons, this.upperRightButtons);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.unblock_ad_buttons = Internal.copyOf("unblockAdButtons", this.unblockAdButtons);
        builder.block_ad_buttons = Internal.copyOf("blockAdButtons", this.blockAdButtons);
        builder.upper_right_buttons = Internal.copyOf("upperRightButtons", this.upperRightButtons);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<EntButtonInfo> list = this.unblockAdButtons;
        if (list != null && !list.isEmpty()) {
            sb.append(", unblock_ad_buttons=");
            sb.append(this.unblockAdButtons);
        }
        List<EntButtonInfo> list2 = this.blockAdButtons;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", block_ad_buttons=");
            sb.append(this.blockAdButtons);
        }
        List<EntButtonInfo> list3 = this.upperRightButtons;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", upper_right_buttons=");
            sb.append(this.upperRightButtons);
        }
        sb.replace(0, 2, "PaidSeriesVipEntranceConfig{");
        sb.append('}');
        return sb.toString();
    }

    public PaidSeriesVipEntranceConfig(Parcel parcel) {
        super(parcel);
        Parcelable.Creator<EntButtonInfo> creator = EntButtonInfo.CREATOR;
        this.unblockAdButtons = parcel.createTypedArrayList(creator);
        this.blockAdButtons = parcel.createTypedArrayList(creator);
        this.upperRightButtons = parcel.createTypedArrayList(creator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PaidSeriesVipEntranceConfig)) {
            return false;
        }
        PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig = (PaidSeriesVipEntranceConfig) obj;
        if (unknownFields().equals(paidSeriesVipEntranceConfig.unknownFields()) && Internal.equals(this.unblockAdButtons, paidSeriesVipEntranceConfig.unblockAdButtons) && Internal.equals(this.blockAdButtons, paidSeriesVipEntranceConfig.blockAdButtons) && Internal.equals(this.upperRightButtons, paidSeriesVipEntranceConfig.upperRightButtons)) {
            return true;
        }
        return false;
    }

    public PaidSeriesVipEntranceConfig(List<EntButtonInfo> list, List<EntButtonInfo> list2, List<EntButtonInfo> list3) {
        this(list, list2, list3, ByteString.EMPTY);
    }

    public PaidSeriesVipEntranceConfig(List<EntButtonInfo> list, List<EntButtonInfo> list2, List<EntButtonInfo> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.unblockAdButtons = Internal.immutableCopyOf("unblockAdButtons", list);
        this.blockAdButtons = Internal.immutableCopyOf("blockAdButtons", list2);
        this.upperRightButtons = Internal.immutableCopyOf("upperRightButtons", list3);
    }
}
