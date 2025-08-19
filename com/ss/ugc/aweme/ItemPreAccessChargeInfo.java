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
public final class ItemPreAccessChargeInfo extends Message<ItemPreAccessChargeInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("brand_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String brandId;

    @SerializedName("brand_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String brandName;

    @SerializedName("click_report_link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public List<String> clickReportLink;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long endTime;

    @SerializedName("has_paid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hasPaid;

    @SerializedName("show_report_link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public List<String> showReportLink;

    @SerializedName("start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long startTime;
    public static final Parcelable.Creator<ItemPreAccessChargeInfo> CREATOR = new C445510HSg(ItemPreAccessChargeInfo.class);
    public static final ProtoAdapter<ItemPreAccessChargeInfo> ADAPTER = new ProtoAdapter_ItemPreAccessChargeInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hasPaid ? (byte) 1 : (byte) 0);
        parcel.writeString(this.brandId);
        parcel.writeString(this.brandName);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeStringList(this.showReportLink);
        parcel.writeStringList(this.clickReportLink);
    }

    public static final class ProtoAdapter_ItemPreAccessChargeInfo extends ProtoAdapter<ItemPreAccessChargeInfo> {
        public ProtoAdapter_ItemPreAccessChargeInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemPreAccessChargeInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemPreAccessChargeInfo itemPreAccessChargeInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(itemPreAccessChargeInfo.hasPaid));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, itemPreAccessChargeInfo.brandId) + protoAdapter.encodedSizeWithTag(3, itemPreAccessChargeInfo.brandName);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, Long.valueOf(itemPreAccessChargeInfo.startTime)) + protoAdapter2.encodedSizeWithTag(5, Long.valueOf(itemPreAccessChargeInfo.endTime)) + protoAdapter.asRepeated().encodedSizeWithTag(6, itemPreAccessChargeInfo.showReportLink) + protoAdapter.asRepeated().encodedSizeWithTag(7, itemPreAccessChargeInfo.clickReportLink) + itemPreAccessChargeInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemPreAccessChargeInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.has_paid(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.brand_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.brand_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.show_report_link.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.click_report_link.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemPreAccessChargeInfo itemPreAccessChargeInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(itemPreAccessChargeInfo.hasPaid));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, itemPreAccessChargeInfo.brandId);
            protoAdapter.encodeWithTag(protoWriter, 3, itemPreAccessChargeInfo.brandName);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 4, Long.valueOf(itemPreAccessChargeInfo.startTime));
            protoAdapter2.encodeWithTag(protoWriter, 5, Long.valueOf(itemPreAccessChargeInfo.endTime));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, itemPreAccessChargeInfo.showReportLink);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, itemPreAccessChargeInfo.clickReportLink);
            protoWriter.writeBytes(itemPreAccessChargeInfo.unknownFields());
        }
    }

    public ItemPreAccessChargeInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ItemPreAccessChargeInfo, Builder> {
        public String brand_id;
        public String brand_name;
        public long end_time;
        public boolean has_paid;
        public long start_time;
        public List<String> show_report_link = Internal.newMutableList();
        public List<String> click_report_link = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ItemPreAccessChargeInfo build() {
            return new ItemPreAccessChargeInfo(Boolean.valueOf(this.has_paid), this.brand_id, this.brand_name, Long.valueOf(this.start_time), Long.valueOf(this.end_time), this.show_report_link, this.click_report_link, buildUnknownFields());
        }

        public Builder brand_id(String str) {
            this.brand_id = str;
            return this;
        }

        public Builder brand_name(String str) {
            this.brand_name = str;
            return this;
        }

        public Builder click_report_link(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.click_report_link = list;
            return this;
        }

        public Builder show_report_link(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.show_report_link = list;
            return this;
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
            return this;
        }

        public Builder has_paid(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_paid = bool.booleanValue();
            return this;
        }

        public Builder start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.has_paid = this.hasPaid;
        builder.brand_id = this.brandId;
        builder.brand_name = this.brandName;
        builder.start_time = this.startTime;
        builder.end_time = this.endTime;
        builder.show_report_link = Internal.copyOf("showReportLink", this.showReportLink);
        builder.click_report_link = Internal.copyOf("clickReportLink", this.clickReportLink);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hasPaid), this.brandId, this.brandName, Long.valueOf(this.startTime), Long.valueOf(this.endTime), this.showReportLink, this.clickReportLink);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", has_paid=");
        sb.append(this.hasPaid);
        if (this.brandId != null) {
            sb.append(", brand_id=");
            sb.append(this.brandId);
        }
        if (this.brandName != null) {
            sb.append(", brand_name=");
            sb.append(this.brandName);
        }
        sb.append(", start_time=");
        sb.append(this.startTime);
        sb.append(", end_time=");
        sb.append(this.endTime);
        List<String> list = this.showReportLink;
        if (list != null && !list.isEmpty()) {
            sb.append(", show_report_link=");
            sb.append(this.showReportLink);
        }
        List<String> list2 = this.clickReportLink;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", click_report_link=");
            sb.append(this.clickReportLink);
        }
        sb.replace(0, 2, "ItemPreAccessChargeInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ItemPreAccessChargeInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasPaid = z;
        this.brandId = parcel.readString();
        this.brandName = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.showReportLink = parcel.createStringArrayList();
        this.clickReportLink = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemPreAccessChargeInfo)) {
            return false;
        }
        ItemPreAccessChargeInfo itemPreAccessChargeInfo = (ItemPreAccessChargeInfo) obj;
        if (unknownFields().equals(itemPreAccessChargeInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.hasPaid), Boolean.valueOf(itemPreAccessChargeInfo.hasPaid)) && Internal.equals(this.brandId, itemPreAccessChargeInfo.brandId) && Internal.equals(this.brandName, itemPreAccessChargeInfo.brandName) && Internal.equals(Long.valueOf(this.startTime), Long.valueOf(itemPreAccessChargeInfo.startTime)) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(itemPreAccessChargeInfo.endTime)) && Internal.equals(this.showReportLink, itemPreAccessChargeInfo.showReportLink) && Internal.equals(this.clickReportLink, itemPreAccessChargeInfo.clickReportLink)) {
            return true;
        }
        return false;
    }

    public ItemPreAccessChargeInfo(Boolean bool, String str, String str2, Long l, Long l2, List<String> list, List<String> list2) {
        this(bool, str, str2, l, l2, list, list2, ByteString.EMPTY);
    }

    public ItemPreAccessChargeInfo(Boolean bool, String str, String str2, Long l, Long l2, List<String> list, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hasPaid = bool.booleanValue();
        this.brandId = str;
        this.brandName = str2;
        this.startTime = l.longValue();
        this.endTime = l2.longValue();
        this.showReportLink = Internal.immutableCopyOf("showReportLink", list);
        this.clickReportLink = Internal.immutableCopyOf("clickReportLink", list2);
    }
}
