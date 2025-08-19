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
public final class CoverImprData extends Message<CoverImprData, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cover_group_id_list_a")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public List<Long> coverGroupIdListA;

    @SerializedName("cover_group_id_list_b")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public List<Long> coverGroupIdListB;
    public static final Parcelable.Creator<CoverImprData> CREATOR = new C445510HSg(CoverImprData.class);
    public static final ProtoAdapter<CoverImprData> ADAPTER = new ProtoAdapter_CoverImprData();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.coverGroupIdListA);
        parcel.writeList(this.coverGroupIdListB);
    }

    public static final class ProtoAdapter_CoverImprData extends ProtoAdapter<CoverImprData> {
        public ProtoAdapter_CoverImprData() {
            super(FieldEncoding.LENGTH_DELIMITED, CoverImprData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CoverImprData coverImprData) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, coverImprData.coverGroupIdListA) + protoAdapter.asRepeated().encodedSizeWithTag(2, coverImprData.coverGroupIdListB) + coverImprData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CoverImprData decode(ProtoReader protoReader) {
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
                            builder.cover_group_id_list_b.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.cover_group_id_list_a.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CoverImprData coverImprData) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, coverImprData.coverGroupIdListA);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, coverImprData.coverGroupIdListB);
            protoWriter.writeBytes(coverImprData.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CoverImprData, Builder> {
        public List<Long> cover_group_id_list_a = Internal.newMutableList();
        public List<Long> cover_group_id_list_b = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CoverImprData build() {
            return new CoverImprData(this.cover_group_id_list_a, this.cover_group_id_list_b, buildUnknownFields());
        }

        public Builder cover_group_id_list_a(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.cover_group_id_list_a = list;
            return this;
        }

        public Builder cover_group_id_list_b(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.cover_group_id_list_b = list;
            return this;
        }
    }

    public CoverImprData() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.coverGroupIdListA, this.coverGroupIdListB);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cover_group_id_list_a = Internal.copyOf("coverGroupIdListA", this.coverGroupIdListA);
        builder.cover_group_id_list_b = Internal.copyOf("coverGroupIdListB", this.coverGroupIdListB);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Long> list = this.coverGroupIdListA;
        if (list != null && !list.isEmpty()) {
            sb.append(", cover_group_id_list_a=");
            sb.append(this.coverGroupIdListA);
        }
        List<Long> list2 = this.coverGroupIdListB;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", cover_group_id_list_b=");
            sb.append(this.coverGroupIdListB);
        }
        sb.replace(0, 2, "CoverImprData{");
        sb.append('}');
        return sb.toString();
    }

    public CoverImprData(Parcel parcel) {
        super(parcel);
        this.coverGroupIdListA = parcel.readArrayList(CoverImprData.class.getClassLoader());
        this.coverGroupIdListB = parcel.readArrayList(CoverImprData.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CoverImprData)) {
            return false;
        }
        CoverImprData coverImprData = (CoverImprData) obj;
        if (unknownFields().equals(coverImprData.unknownFields()) && Internal.equals(this.coverGroupIdListA, coverImprData.coverGroupIdListA) && Internal.equals(this.coverGroupIdListB, coverImprData.coverGroupIdListB)) {
            return true;
        }
        return false;
    }

    public CoverImprData(List<Long> list, List<Long> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public CoverImprData(List<Long> list, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.coverGroupIdListA = Internal.immutableCopyOf("coverGroupIdListA", list);
        this.coverGroupIdListB = Internal.immutableCopyOf("coverGroupIdListB", list2);
    }
}
