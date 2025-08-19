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
public final class GalileoPadTextcropStruct extends Message<GalileoPadTextcropStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("android_d_h_cut_ratio")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public List<Long> androidDHCutRatio;

    @SerializedName("android_d_v_cut_ratio")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public List<Long> androidDVCutRatio;

    @SerializedName("ipad_d_h_cut_ratio")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public List<Long> ipadDHCutRatio;

    @SerializedName("ipad_d_v_cut_ratio")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public List<Long> ipadDVCutRatio;

    @SerializedName("pc_blocked_area_ratio")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 6)
    public List<Long> pcBlockedAreaRatio;

    @SerializedName("version")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long version;
    public static final Parcelable.Creator<GalileoPadTextcropStruct> CREATOR = new C445510HSg(GalileoPadTextcropStruct.class);
    public static final ProtoAdapter<GalileoPadTextcropStruct> ADAPTER = new ProtoAdapter_GalileoPadTextcropStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.ipadDHCutRatio);
        parcel.writeList(this.ipadDVCutRatio);
        parcel.writeList(this.androidDHCutRatio);
        parcel.writeList(this.androidDVCutRatio);
        parcel.writeLong(this.version);
        parcel.writeList(this.pcBlockedAreaRatio);
    }

    public static final class ProtoAdapter_GalileoPadTextcropStruct extends ProtoAdapter<GalileoPadTextcropStruct> {
        public ProtoAdapter_GalileoPadTextcropStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, GalileoPadTextcropStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GalileoPadTextcropStruct galileoPadTextcropStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, galileoPadTextcropStruct.ipadDHCutRatio) + protoAdapter.asRepeated().encodedSizeWithTag(2, galileoPadTextcropStruct.ipadDVCutRatio) + protoAdapter.asRepeated().encodedSizeWithTag(3, galileoPadTextcropStruct.androidDHCutRatio) + protoAdapter.asRepeated().encodedSizeWithTag(4, galileoPadTextcropStruct.androidDVCutRatio) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(galileoPadTextcropStruct.version)) + protoAdapter.asRepeated().encodedSizeWithTag(6, galileoPadTextcropStruct.pcBlockedAreaRatio) + galileoPadTextcropStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GalileoPadTextcropStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.ipad_d_h_cut_ratio.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.ipad_d_v_cut_ratio.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.android_d_h_cut_ratio.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.android_d_v_cut_ratio.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.pc_blocked_area_ratio.add(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GalileoPadTextcropStruct galileoPadTextcropStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, galileoPadTextcropStruct.ipadDHCutRatio);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, galileoPadTextcropStruct.ipadDVCutRatio);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, galileoPadTextcropStruct.androidDHCutRatio);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, galileoPadTextcropStruct.androidDVCutRatio);
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(galileoPadTextcropStruct.version));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, galileoPadTextcropStruct.pcBlockedAreaRatio);
            protoWriter.writeBytes(galileoPadTextcropStruct.unknownFields());
        }
    }

    public GalileoPadTextcropStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GalileoPadTextcropStruct, Builder> {
        public long version;
        public List<Long> ipad_d_h_cut_ratio = Internal.newMutableList();
        public List<Long> ipad_d_v_cut_ratio = Internal.newMutableList();
        public List<Long> android_d_h_cut_ratio = Internal.newMutableList();
        public List<Long> android_d_v_cut_ratio = Internal.newMutableList();
        public List<Long> pc_blocked_area_ratio = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GalileoPadTextcropStruct build() {
            return new GalileoPadTextcropStruct(this.ipad_d_h_cut_ratio, this.ipad_d_v_cut_ratio, this.android_d_h_cut_ratio, this.android_d_v_cut_ratio, Long.valueOf(this.version), this.pc_blocked_area_ratio, buildUnknownFields());
        }

        public Builder android_d_h_cut_ratio(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.android_d_h_cut_ratio = list;
            return this;
        }

        public Builder android_d_v_cut_ratio(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.android_d_v_cut_ratio = list;
            return this;
        }

        public Builder ipad_d_h_cut_ratio(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.ipad_d_h_cut_ratio = list;
            return this;
        }

        public Builder ipad_d_v_cut_ratio(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.ipad_d_v_cut_ratio = list;
            return this;
        }

        public Builder pc_blocked_area_ratio(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.pc_blocked_area_ratio = list;
            return this;
        }

        public Builder version(Long l) {
            if (l == null) {
                return this;
            }
            this.version = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.ipadDHCutRatio, this.ipadDVCutRatio, this.androidDHCutRatio, this.androidDVCutRatio, Long.valueOf(this.version), this.pcBlockedAreaRatio);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ipad_d_h_cut_ratio = Internal.copyOf("ipadDHCutRatio", this.ipadDHCutRatio);
        builder.ipad_d_v_cut_ratio = Internal.copyOf("ipadDVCutRatio", this.ipadDVCutRatio);
        builder.android_d_h_cut_ratio = Internal.copyOf("androidDHCutRatio", this.androidDHCutRatio);
        builder.android_d_v_cut_ratio = Internal.copyOf("androidDVCutRatio", this.androidDVCutRatio);
        builder.version = this.version;
        builder.pc_blocked_area_ratio = Internal.copyOf("pcBlockedAreaRatio", this.pcBlockedAreaRatio);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Long> list = this.ipadDHCutRatio;
        if (list != null && !list.isEmpty()) {
            sb.append(", ipad_d_h_cut_ratio=");
            sb.append(this.ipadDHCutRatio);
        }
        List<Long> list2 = this.ipadDVCutRatio;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", ipad_d_v_cut_ratio=");
            sb.append(this.ipadDVCutRatio);
        }
        List<Long> list3 = this.androidDHCutRatio;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", android_d_h_cut_ratio=");
            sb.append(this.androidDHCutRatio);
        }
        List<Long> list4 = this.androidDVCutRatio;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", android_d_v_cut_ratio=");
            sb.append(this.androidDVCutRatio);
        }
        sb.append(", version=");
        sb.append(this.version);
        List<Long> list5 = this.pcBlockedAreaRatio;
        if (list5 != null && !list5.isEmpty()) {
            sb.append(", pc_blocked_area_ratio=");
            sb.append(this.pcBlockedAreaRatio);
        }
        sb.replace(0, 2, "GalileoPadTextcropStruct{");
        sb.append('}');
        return sb.toString();
    }

    public GalileoPadTextcropStruct(Parcel parcel) {
        super(parcel);
        this.ipadDHCutRatio = parcel.readArrayList(GalileoPadTextcropStruct.class.getClassLoader());
        this.ipadDVCutRatio = parcel.readArrayList(GalileoPadTextcropStruct.class.getClassLoader());
        this.androidDHCutRatio = parcel.readArrayList(GalileoPadTextcropStruct.class.getClassLoader());
        this.androidDVCutRatio = parcel.readArrayList(GalileoPadTextcropStruct.class.getClassLoader());
        this.version = parcel.readLong();
        this.pcBlockedAreaRatio = parcel.readArrayList(GalileoPadTextcropStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GalileoPadTextcropStruct)) {
            return false;
        }
        GalileoPadTextcropStruct galileoPadTextcropStruct = (GalileoPadTextcropStruct) obj;
        if (unknownFields().equals(galileoPadTextcropStruct.unknownFields()) && Internal.equals(this.ipadDHCutRatio, galileoPadTextcropStruct.ipadDHCutRatio) && Internal.equals(this.ipadDVCutRatio, galileoPadTextcropStruct.ipadDVCutRatio) && Internal.equals(this.androidDHCutRatio, galileoPadTextcropStruct.androidDHCutRatio) && Internal.equals(this.androidDVCutRatio, galileoPadTextcropStruct.androidDVCutRatio) && Internal.equals(Long.valueOf(this.version), Long.valueOf(galileoPadTextcropStruct.version)) && Internal.equals(this.pcBlockedAreaRatio, galileoPadTextcropStruct.pcBlockedAreaRatio)) {
            return true;
        }
        return false;
    }

    public GalileoPadTextcropStruct(List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, Long l, List<Long> list5) {
        this(list, list2, list3, list4, l, list5, ByteString.EMPTY);
    }

    public GalileoPadTextcropStruct(List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, Long l, List<Long> list5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ipadDHCutRatio = Internal.immutableCopyOf("ipadDHCutRatio", list);
        this.ipadDVCutRatio = Internal.immutableCopyOf("ipadDVCutRatio", list2);
        this.androidDHCutRatio = Internal.immutableCopyOf("androidDHCutRatio", list3);
        this.androidDVCutRatio = Internal.immutableCopyOf("androidDVCutRatio", list4);
        this.version = l.longValue();
        this.pcBlockedAreaRatio = Internal.immutableCopyOf("pcBlockedAreaRatio", list5);
    }
}
