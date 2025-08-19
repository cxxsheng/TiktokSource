package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.coremedia.iso.boxes.MetaBox;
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
public final class LVideoEntranceData extends Message<LVideoEntranceData, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MetaBox.TYPE)
    @WireField(adapter = "com.ss.ugc.aweme.LVideoEntrance#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<LVideoEntrance> meta;

    @SerializedName("play")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoEntrance#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<LVideoEntrance> play;
    public static final Parcelable.Creator<LVideoEntranceData> CREATOR = new C445510HSg(LVideoEntranceData.class);
    public static final ProtoAdapter<LVideoEntranceData> ADAPTER = new ProtoAdapter_LVideoEntranceData();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.meta);
        parcel.writeTypedList(this.play);
    }

    public static final class ProtoAdapter_LVideoEntranceData extends ProtoAdapter<LVideoEntranceData> {
        public ProtoAdapter_LVideoEntranceData() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoEntranceData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoEntranceData lVideoEntranceData) {
            ProtoAdapter<LVideoEntrance> protoAdapter = LVideoEntrance.ADAPTER;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, lVideoEntranceData.meta) + protoAdapter.asRepeated().encodedSizeWithTag(2, lVideoEntranceData.play) + lVideoEntranceData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoEntranceData decode(ProtoReader protoReader) {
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
                            builder.play.add(LVideoEntrance.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.meta.add(LVideoEntrance.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LVideoEntranceData lVideoEntranceData) {
            ProtoAdapter<LVideoEntrance> protoAdapter = LVideoEntrance.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, lVideoEntranceData.meta);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, lVideoEntranceData.play);
            protoWriter.writeBytes(lVideoEntranceData.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LVideoEntranceData, Builder> {
        public List<LVideoEntrance> meta = Internal.newMutableList();
        public List<LVideoEntrance> play = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public LVideoEntranceData build() {
            return new LVideoEntranceData(this.meta, this.play, buildUnknownFields());
        }

        public Builder meta(List<LVideoEntrance> list) {
            Internal.checkElementsNotNull(list);
            this.meta = list;
            return this;
        }

        public Builder play(List<LVideoEntrance> list) {
            Internal.checkElementsNotNull(list);
            this.play = list;
            return this;
        }
    }

    public LVideoEntranceData() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.meta, this.play);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.meta = Internal.copyOf(MetaBox.TYPE, this.meta);
        builder.play = Internal.copyOf("play", this.play);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<LVideoEntrance> list = this.meta;
        if (list != null && !list.isEmpty()) {
            sb.append(", meta=");
            sb.append(this.meta);
        }
        List<LVideoEntrance> list2 = this.play;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", play=");
            sb.append(this.play);
        }
        sb.replace(0, 2, "LVideoEntranceData{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoEntranceData(Parcel parcel) {
        super(parcel);
        Parcelable.Creator<LVideoEntrance> creator = LVideoEntrance.CREATOR;
        this.meta = parcel.createTypedArrayList(creator);
        this.play = parcel.createTypedArrayList(creator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoEntranceData)) {
            return false;
        }
        LVideoEntranceData lVideoEntranceData = (LVideoEntranceData) obj;
        if (unknownFields().equals(lVideoEntranceData.unknownFields()) && Internal.equals(this.meta, lVideoEntranceData.meta) && Internal.equals(this.play, lVideoEntranceData.play)) {
            return true;
        }
        return false;
    }

    public LVideoEntranceData(List<LVideoEntrance> list, List<LVideoEntrance> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public LVideoEntranceData(List<LVideoEntrance> list, List<LVideoEntrance> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.meta = Internal.immutableCopyOf(MetaBox.TYPE, list);
        this.play = Internal.immutableCopyOf("play", list2);
    }
}
