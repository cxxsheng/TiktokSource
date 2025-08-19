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
public final class GeneralLabelStruct extends Message<GeneralLabelStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("candidates")
    @WireField(adapter = "com.ss.ugc.aweme.LabelCandidate#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<LabelCandidate> candidates;

    @SerializedName("right_label_candidates")
    @WireField(adapter = "com.ss.ugc.aweme.LabelCandidate#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<LabelCandidate> rightLabelCandidates;

    @SerializedName("strategy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int strategy;
    public static final Parcelable.Creator<GeneralLabelStruct> CREATOR = new C445510HSg(GeneralLabelStruct.class);
    public static final ProtoAdapter<GeneralLabelStruct> ADAPTER = new ProtoAdapter_GeneralLabelStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.strategy);
        parcel.writeTypedList(this.candidates);
        parcel.writeTypedList(this.rightLabelCandidates);
    }

    public static final class ProtoAdapter_GeneralLabelStruct extends ProtoAdapter<GeneralLabelStruct> {
        public ProtoAdapter_GeneralLabelStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, GeneralLabelStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GeneralLabelStruct generalLabelStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(generalLabelStruct.strategy));
            ProtoAdapter<LabelCandidate> protoAdapter = LabelCandidate.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter.asRepeated().encodedSizeWithTag(2, generalLabelStruct.candidates) + protoAdapter.asRepeated().encodedSizeWithTag(3, generalLabelStruct.rightLabelCandidates) + generalLabelStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GeneralLabelStruct decode(ProtoReader protoReader) {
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
                                builder.right_label_candidates.add(LabelCandidate.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.candidates.add(LabelCandidate.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.strategy(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GeneralLabelStruct generalLabelStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(generalLabelStruct.strategy));
            ProtoAdapter<LabelCandidate> protoAdapter = LabelCandidate.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, generalLabelStruct.candidates);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, generalLabelStruct.rightLabelCandidates);
            protoWriter.writeBytes(generalLabelStruct.unknownFields());
        }
    }

    public GeneralLabelStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GeneralLabelStruct, Builder> {
        public List<LabelCandidate> candidates = Internal.newMutableList();
        public List<LabelCandidate> right_label_candidates = Internal.newMutableList();
        public int strategy;

        @Override // com.squareup.wire.Message.Builder
        public GeneralLabelStruct build() {
            return new GeneralLabelStruct(Integer.valueOf(this.strategy), this.candidates, this.right_label_candidates, buildUnknownFields());
        }

        public Builder candidates(List<LabelCandidate> list) {
            Internal.checkElementsNotNull(list);
            this.candidates = list;
            return this;
        }

        public Builder right_label_candidates(List<LabelCandidate> list) {
            Internal.checkElementsNotNull(list);
            this.right_label_candidates = list;
            return this;
        }

        public Builder strategy(Integer num) {
            if (num == null) {
                return this;
            }
            this.strategy = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.strategy), this.candidates, this.rightLabelCandidates);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.strategy = this.strategy;
        builder.candidates = Internal.copyOf("candidates", this.candidates);
        builder.right_label_candidates = Internal.copyOf("rightLabelCandidates", this.rightLabelCandidates);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", strategy=");
        sb.append(this.strategy);
        List<LabelCandidate> list = this.candidates;
        if (list != null && !list.isEmpty()) {
            sb.append(", candidates=");
            sb.append(this.candidates);
        }
        List<LabelCandidate> list2 = this.rightLabelCandidates;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", right_label_candidates=");
            sb.append(this.rightLabelCandidates);
        }
        sb.replace(0, 2, "GeneralLabelStruct{");
        sb.append('}');
        return sb.toString();
    }

    public GeneralLabelStruct(Parcel parcel) {
        super(parcel);
        this.strategy = parcel.readInt();
        Parcelable.Creator<LabelCandidate> creator = LabelCandidate.CREATOR;
        this.candidates = parcel.createTypedArrayList(creator);
        this.rightLabelCandidates = parcel.createTypedArrayList(creator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeneralLabelStruct)) {
            return false;
        }
        GeneralLabelStruct generalLabelStruct = (GeneralLabelStruct) obj;
        if (unknownFields().equals(generalLabelStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.strategy), Integer.valueOf(generalLabelStruct.strategy)) && Internal.equals(this.candidates, generalLabelStruct.candidates) && Internal.equals(this.rightLabelCandidates, generalLabelStruct.rightLabelCandidates)) {
            return true;
        }
        return false;
    }

    public GeneralLabelStruct(Integer num, List<LabelCandidate> list, List<LabelCandidate> list2) {
        this(num, list, list2, ByteString.EMPTY);
    }

    public GeneralLabelStruct(Integer num, List<LabelCandidate> list, List<LabelCandidate> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.strategy = num.intValue();
        this.candidates = Internal.immutableCopyOf("candidates", list);
        this.rightLabelCandidates = Internal.immutableCopyOf("rightLabelCandidates", list2);
    }
}
