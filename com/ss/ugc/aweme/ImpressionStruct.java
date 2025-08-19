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
public final class ImpressionStruct extends Message<ImpressionStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("group_id_list_a")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public List<Long> groupIdListA;

    @SerializedName("group_id_list_b")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public List<Long> groupIdListB;

    @SerializedName("group_id_list_c")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public List<Long> groupIdListC;

    @SerializedName("group_id_list_d")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 6)
    public List<Long> groupIdListD;

    @SerializedName("similar_id_list_a")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public List<Long> similarIdListA;

    @SerializedName("similar_id_list_b")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public List<Long> similarIdListB;
    public static final Parcelable.Creator<ImpressionStruct> CREATOR = new C445510HSg(ImpressionStruct.class);
    public static final ProtoAdapter<ImpressionStruct> ADAPTER = new ProtoAdapter_ImpressionStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.groupIdListA);
        parcel.writeList(this.groupIdListB);
        parcel.writeList(this.similarIdListA);
        parcel.writeList(this.similarIdListB);
        parcel.writeList(this.groupIdListC);
        parcel.writeList(this.groupIdListD);
    }

    public static final class ProtoAdapter_ImpressionStruct extends ProtoAdapter<ImpressionStruct> {
        public ProtoAdapter_ImpressionStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImpressionStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImpressionStruct impressionStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, impressionStruct.groupIdListA) + protoAdapter.asRepeated().encodedSizeWithTag(2, impressionStruct.groupIdListB) + protoAdapter.asRepeated().encodedSizeWithTag(3, impressionStruct.similarIdListA) + protoAdapter.asRepeated().encodedSizeWithTag(4, impressionStruct.similarIdListB) + protoAdapter.asRepeated().encodedSizeWithTag(5, impressionStruct.groupIdListC) + protoAdapter.asRepeated().encodedSizeWithTag(6, impressionStruct.groupIdListD) + impressionStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImpressionStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.group_id_list_a.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.group_id_list_b.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.similar_id_list_a.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.similar_id_list_b.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.group_id_list_c.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.group_id_list_d.add(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ImpressionStruct impressionStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, impressionStruct.groupIdListA);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, impressionStruct.groupIdListB);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, impressionStruct.similarIdListA);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, impressionStruct.similarIdListB);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, impressionStruct.groupIdListC);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, impressionStruct.groupIdListD);
            protoWriter.writeBytes(impressionStruct.unknownFields());
        }
    }

    public ImpressionStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImpressionStruct, Builder> {
        public List<Long> group_id_list_a = Internal.newMutableList();
        public List<Long> group_id_list_b = Internal.newMutableList();
        public List<Long> similar_id_list_a = Internal.newMutableList();
        public List<Long> similar_id_list_b = Internal.newMutableList();
        public List<Long> group_id_list_c = Internal.newMutableList();
        public List<Long> group_id_list_d = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ImpressionStruct build() {
            return new ImpressionStruct(this.group_id_list_a, this.group_id_list_b, this.similar_id_list_a, this.similar_id_list_b, this.group_id_list_c, this.group_id_list_d, buildUnknownFields());
        }

        public Builder group_id_list_a(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.group_id_list_a = list;
            return this;
        }

        public Builder group_id_list_b(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.group_id_list_b = list;
            return this;
        }

        public Builder group_id_list_c(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.group_id_list_c = list;
            return this;
        }

        public Builder group_id_list_d(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.group_id_list_d = list;
            return this;
        }

        public Builder similar_id_list_a(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.similar_id_list_a = list;
            return this;
        }

        public Builder similar_id_list_b(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.similar_id_list_b = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.groupIdListA, this.groupIdListB, this.similarIdListA, this.similarIdListB, this.groupIdListC, this.groupIdListD);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.group_id_list_a = Internal.copyOf("groupIdListA", this.groupIdListA);
        builder.group_id_list_b = Internal.copyOf("groupIdListB", this.groupIdListB);
        builder.similar_id_list_a = Internal.copyOf("similarIdListA", this.similarIdListA);
        builder.similar_id_list_b = Internal.copyOf("similarIdListB", this.similarIdListB);
        builder.group_id_list_c = Internal.copyOf("groupIdListC", this.groupIdListC);
        builder.group_id_list_d = Internal.copyOf("groupIdListD", this.groupIdListD);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Long> list = this.groupIdListA;
        if (list != null && !list.isEmpty()) {
            sb.append(", group_id_list_a=");
            sb.append(this.groupIdListA);
        }
        List<Long> list2 = this.groupIdListB;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", group_id_list_b=");
            sb.append(this.groupIdListB);
        }
        List<Long> list3 = this.similarIdListA;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", similar_id_list_a=");
            sb.append(this.similarIdListA);
        }
        List<Long> list4 = this.similarIdListB;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", similar_id_list_b=");
            sb.append(this.similarIdListB);
        }
        List<Long> list5 = this.groupIdListC;
        if (list5 != null && !list5.isEmpty()) {
            sb.append(", group_id_list_c=");
            sb.append(this.groupIdListC);
        }
        List<Long> list6 = this.groupIdListD;
        if (list6 != null && !list6.isEmpty()) {
            sb.append(", group_id_list_d=");
            sb.append(this.groupIdListD);
        }
        sb.replace(0, 2, "ImpressionStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImpressionStruct(Parcel parcel) {
        super(parcel);
        this.groupIdListA = parcel.readArrayList(ImpressionStruct.class.getClassLoader());
        this.groupIdListB = parcel.readArrayList(ImpressionStruct.class.getClassLoader());
        this.similarIdListA = parcel.readArrayList(ImpressionStruct.class.getClassLoader());
        this.similarIdListB = parcel.readArrayList(ImpressionStruct.class.getClassLoader());
        this.groupIdListC = parcel.readArrayList(ImpressionStruct.class.getClassLoader());
        this.groupIdListD = parcel.readArrayList(ImpressionStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImpressionStruct)) {
            return false;
        }
        ImpressionStruct impressionStruct = (ImpressionStruct) obj;
        if (unknownFields().equals(impressionStruct.unknownFields()) && Internal.equals(this.groupIdListA, impressionStruct.groupIdListA) && Internal.equals(this.groupIdListB, impressionStruct.groupIdListB) && Internal.equals(this.similarIdListA, impressionStruct.similarIdListA) && Internal.equals(this.similarIdListB, impressionStruct.similarIdListB) && Internal.equals(this.groupIdListC, impressionStruct.groupIdListC) && Internal.equals(this.groupIdListD, impressionStruct.groupIdListD)) {
            return true;
        }
        return false;
    }

    public ImpressionStruct(List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, List<Long> list5, List<Long> list6) {
        this(list, list2, list3, list4, list5, list6, ByteString.EMPTY);
    }

    public ImpressionStruct(List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, List<Long> list5, List<Long> list6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.groupIdListA = Internal.immutableCopyOf("groupIdListA", list);
        this.groupIdListB = Internal.immutableCopyOf("groupIdListB", list2);
        this.similarIdListA = Internal.immutableCopyOf("similarIdListA", list3);
        this.similarIdListB = Internal.immutableCopyOf("similarIdListB", list4);
        this.groupIdListC = Internal.immutableCopyOf("groupIdListC", list5);
        this.groupIdListD = Internal.immutableCopyOf("groupIdListD", list6);
    }
}
