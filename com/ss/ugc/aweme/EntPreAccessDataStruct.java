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
public final class EntPreAccessDataStruct extends Message<EntPreAccessDataStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("brand_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String brandId;

    @SerializedName("brand_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String brandName;

    @SerializedName("charge_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int chargeCount;

    @SerializedName("charge_episodes")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public List<Integer> chargeEpisodes;

    @SerializedName("click_report_link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 8)
    public List<String> clickReportLink;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long endTime;

    @SerializedName("show_report_link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public List<String> showReportLink;

    @SerializedName("start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long startTime;
    public static final Parcelable.Creator<EntPreAccessDataStruct> CREATOR = new C445510HSg(EntPreAccessDataStruct.class);
    public static final ProtoAdapter<EntPreAccessDataStruct> ADAPTER = new ProtoAdapter_EntPreAccessDataStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.chargeCount);
        parcel.writeList(this.chargeEpisodes);
        parcel.writeString(this.brandId);
        parcel.writeString(this.brandName);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeStringList(this.showReportLink);
        parcel.writeStringList(this.clickReportLink);
    }

    public static final class ProtoAdapter_EntPreAccessDataStruct extends ProtoAdapter<EntPreAccessDataStruct> {
        public ProtoAdapter_EntPreAccessDataStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EntPreAccessDataStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntPreAccessDataStruct entPreAccessDataStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(entPreAccessDataStruct.chargeCount)) + protoAdapter.asRepeated().encodedSizeWithTag(2, entPreAccessDataStruct.chargeEpisodes);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, entPreAccessDataStruct.brandId) + protoAdapter2.encodedSizeWithTag(4, entPreAccessDataStruct.brandName);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, Long.valueOf(entPreAccessDataStruct.startTime)) + protoAdapter3.encodedSizeWithTag(6, Long.valueOf(entPreAccessDataStruct.endTime)) + protoAdapter2.asRepeated().encodedSizeWithTag(7, entPreAccessDataStruct.showReportLink) + protoAdapter2.asRepeated().encodedSizeWithTag(8, entPreAccessDataStruct.clickReportLink) + entPreAccessDataStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntPreAccessDataStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.charge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.charge_episodes.add(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.brand_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.brand_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.show_report_link.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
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
        public void encode(ProtoWriter protoWriter, EntPreAccessDataStruct entPreAccessDataStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(entPreAccessDataStruct.chargeCount));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, entPreAccessDataStruct.chargeEpisodes);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, entPreAccessDataStruct.brandId);
            protoAdapter2.encodeWithTag(protoWriter, 4, entPreAccessDataStruct.brandName);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 5, Long.valueOf(entPreAccessDataStruct.startTime));
            protoAdapter3.encodeWithTag(protoWriter, 6, Long.valueOf(entPreAccessDataStruct.endTime));
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 7, entPreAccessDataStruct.showReportLink);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 8, entPreAccessDataStruct.clickReportLink);
            protoWriter.writeBytes(entPreAccessDataStruct.unknownFields());
        }
    }

    public EntPreAccessDataStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntPreAccessDataStruct, Builder> {
        public String brand_id;
        public String brand_name;
        public int charge_count;
        public long end_time;
        public long start_time;
        public List<Integer> charge_episodes = Internal.newMutableList();
        public List<String> show_report_link = Internal.newMutableList();
        public List<String> click_report_link = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public EntPreAccessDataStruct build() {
            return new EntPreAccessDataStruct(Integer.valueOf(this.charge_count), this.charge_episodes, this.brand_id, this.brand_name, Long.valueOf(this.start_time), Long.valueOf(this.end_time), this.show_report_link, this.click_report_link, buildUnknownFields());
        }

        public Builder brand_id(String str) {
            this.brand_id = str;
            return this;
        }

        public Builder brand_name(String str) {
            this.brand_name = str;
            return this;
        }

        public Builder charge_episodes(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.charge_episodes = list;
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

        public Builder charge_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.charge_count = num.intValue();
            return this;
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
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
        builder.charge_count = this.chargeCount;
        builder.charge_episodes = Internal.copyOf("chargeEpisodes", this.chargeEpisodes);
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
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.chargeCount), this.chargeEpisodes, this.brandId, this.brandName, Long.valueOf(this.startTime), Long.valueOf(this.endTime), this.showReportLink, this.clickReportLink);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", charge_count=");
        sb.append(this.chargeCount);
        List<Integer> list = this.chargeEpisodes;
        if (list != null && !list.isEmpty()) {
            sb.append(", charge_episodes=");
            sb.append(this.chargeEpisodes);
        }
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
        List<String> list2 = this.showReportLink;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", show_report_link=");
            sb.append(this.showReportLink);
        }
        List<String> list3 = this.clickReportLink;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", click_report_link=");
            sb.append(this.clickReportLink);
        }
        sb.replace(0, 2, "EntPreAccessDataStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EntPreAccessDataStruct(Parcel parcel) {
        super(parcel);
        this.chargeCount = parcel.readInt();
        this.chargeEpisodes = parcel.readArrayList(EntPreAccessDataStruct.class.getClassLoader());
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
        if (!(obj instanceof EntPreAccessDataStruct)) {
            return false;
        }
        EntPreAccessDataStruct entPreAccessDataStruct = (EntPreAccessDataStruct) obj;
        if (unknownFields().equals(entPreAccessDataStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.chargeCount), Integer.valueOf(entPreAccessDataStruct.chargeCount)) && Internal.equals(this.chargeEpisodes, entPreAccessDataStruct.chargeEpisodes) && Internal.equals(this.brandId, entPreAccessDataStruct.brandId) && Internal.equals(this.brandName, entPreAccessDataStruct.brandName) && Internal.equals(Long.valueOf(this.startTime), Long.valueOf(entPreAccessDataStruct.startTime)) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(entPreAccessDataStruct.endTime)) && Internal.equals(this.showReportLink, entPreAccessDataStruct.showReportLink) && Internal.equals(this.clickReportLink, entPreAccessDataStruct.clickReportLink)) {
            return true;
        }
        return false;
    }

    public EntPreAccessDataStruct(Integer num, List<Integer> list, String str, String str2, Long l, Long l2, List<String> list2, List<String> list3) {
        this(num, list, str, str2, l, l2, list2, list3, ByteString.EMPTY);
    }

    public EntPreAccessDataStruct(Integer num, List<Integer> list, String str, String str2, Long l, Long l2, List<String> list2, List<String> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.chargeCount = num.intValue();
        this.chargeEpisodes = Internal.immutableCopyOf("chargeEpisodes", list);
        this.brandId = str;
        this.brandName = str2;
        this.startTime = l.longValue();
        this.endTime = l2.longValue();
        this.showReportLink = Internal.immutableCopyOf("showReportLink", list2);
        this.clickReportLink = Internal.immutableCopyOf("clickReportLink", list3);
    }
}
