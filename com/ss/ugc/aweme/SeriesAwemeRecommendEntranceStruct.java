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
public final class SeriesAwemeRecommendEntranceStruct extends Message<SeriesAwemeRecommendEntranceStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("recommend_entrances")
    @WireField(adapter = "com.ss.ugc.aweme.RecommendEntranceStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<RecommendEntranceStruct> recommendEntrances;
    public static final Parcelable.Creator<SeriesAwemeRecommendEntranceStruct> CREATOR = new C445510HSg(SeriesAwemeRecommendEntranceStruct.class);
    public static final ProtoAdapter<SeriesAwemeRecommendEntranceStruct> ADAPTER = new ProtoAdapter_SeriesAwemeRecommendEntranceStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.recommendEntrances);
    }

    public static final class ProtoAdapter_SeriesAwemeRecommendEntranceStruct extends ProtoAdapter<SeriesAwemeRecommendEntranceStruct> {
        public ProtoAdapter_SeriesAwemeRecommendEntranceStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesAwemeRecommendEntranceStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesAwemeRecommendEntranceStruct seriesAwemeRecommendEntranceStruct) {
            return RecommendEntranceStruct.ADAPTER.asRepeated().encodedSizeWithTag(1, seriesAwemeRecommendEntranceStruct.recommendEntrances) + seriesAwemeRecommendEntranceStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesAwemeRecommendEntranceStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.recommend_entrances.add(RecommendEntranceStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesAwemeRecommendEntranceStruct seriesAwemeRecommendEntranceStruct) {
            RecommendEntranceStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, seriesAwemeRecommendEntranceStruct.recommendEntrances);
            protoWriter.writeBytes(seriesAwemeRecommendEntranceStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesAwemeRecommendEntranceStruct, Builder> {
        public List<RecommendEntranceStruct> recommend_entrances = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public SeriesAwemeRecommendEntranceStruct build() {
            return new SeriesAwemeRecommendEntranceStruct(this.recommend_entrances, buildUnknownFields());
        }

        public Builder recommend_entrances(List<RecommendEntranceStruct> list) {
            Internal.checkElementsNotNull(list);
            this.recommend_entrances = list;
            return this;
        }
    }

    public SeriesAwemeRecommendEntranceStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.recommendEntrances);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.recommend_entrances = Internal.copyOf("recommendEntrances", this.recommendEntrances);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<RecommendEntranceStruct> list = this.recommendEntrances;
        if (list != null && !list.isEmpty()) {
            sb.append(", recommend_entrances=");
            sb.append(this.recommendEntrances);
        }
        sb.replace(0, 2, "SeriesAwemeRecommendEntranceStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesAwemeRecommendEntranceStruct(List<RecommendEntranceStruct> list) {
        this(list, ByteString.EMPTY);
    }

    public SeriesAwemeRecommendEntranceStruct(Parcel parcel) {
        super(parcel);
        this.recommendEntrances = parcel.createTypedArrayList(RecommendEntranceStruct.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesAwemeRecommendEntranceStruct)) {
            return false;
        }
        SeriesAwemeRecommendEntranceStruct seriesAwemeRecommendEntranceStruct = (SeriesAwemeRecommendEntranceStruct) obj;
        if (unknownFields().equals(seriesAwemeRecommendEntranceStruct.unknownFields()) && Internal.equals(this.recommendEntrances, seriesAwemeRecommendEntranceStruct.recommendEntrances)) {
            return true;
        }
        return false;
    }

    public SeriesAwemeRecommendEntranceStruct(List<RecommendEntranceStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.recommendEntrances = Internal.immutableCopyOf("recommendEntrances", list);
    }
}
