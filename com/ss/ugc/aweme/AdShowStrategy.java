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
public final class AdShowStrategy extends Message<AdShowStrategy, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_episode_show_style_details")
    @WireField(adapter = "com.ss.ugc.aweme.AdEpisodeShowStyleDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<AdEpisodeShowStyleDetail> adEpisodeShowStyleDetails;
    public static final Parcelable.Creator<AdShowStrategy> CREATOR = new C445510HSg(AdShowStrategy.class);
    public static final ProtoAdapter<AdShowStrategy> ADAPTER = new ProtoAdapter_AdShowStrategy();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.adEpisodeShowStyleDetails);
    }

    public static final class ProtoAdapter_AdShowStrategy extends ProtoAdapter<AdShowStrategy> {
        public ProtoAdapter_AdShowStrategy() {
            super(FieldEncoding.LENGTH_DELIMITED, AdShowStrategy.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AdShowStrategy adShowStrategy) {
            return AdEpisodeShowStyleDetail.ADAPTER.asRepeated().encodedSizeWithTag(1, adShowStrategy.adEpisodeShowStyleDetails) + adShowStrategy.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AdShowStrategy decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ad_episode_show_style_details.add(AdEpisodeShowStyleDetail.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AdShowStrategy adShowStrategy) {
            AdEpisodeShowStyleDetail.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, adShowStrategy.adEpisodeShowStyleDetails);
            protoWriter.writeBytes(adShowStrategy.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AdShowStrategy, Builder> {
        public List<AdEpisodeShowStyleDetail> ad_episode_show_style_details = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public AdShowStrategy build() {
            return new AdShowStrategy(this.ad_episode_show_style_details, buildUnknownFields());
        }

        public Builder ad_episode_show_style_details(List<AdEpisodeShowStyleDetail> list) {
            Internal.checkElementsNotNull(list);
            this.ad_episode_show_style_details = list;
            return this;
        }
    }

    public AdShowStrategy() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.adEpisodeShowStyleDetails);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ad_episode_show_style_details = Internal.copyOf("adEpisodeShowStyleDetails", this.adEpisodeShowStyleDetails);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<AdEpisodeShowStyleDetail> list = this.adEpisodeShowStyleDetails;
        if (list != null && !list.isEmpty()) {
            sb.append(", ad_episode_show_style_details=");
            sb.append(this.adEpisodeShowStyleDetails);
        }
        sb.replace(0, 2, "AdShowStrategy{");
        sb.append('}');
        return sb.toString();
    }

    public AdShowStrategy(List<AdEpisodeShowStyleDetail> list) {
        this(list, ByteString.EMPTY);
    }

    public AdShowStrategy(Parcel parcel) {
        super(parcel);
        this.adEpisodeShowStyleDetails = parcel.createTypedArrayList(AdEpisodeShowStyleDetail.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdShowStrategy)) {
            return false;
        }
        AdShowStrategy adShowStrategy = (AdShowStrategy) obj;
        if (unknownFields().equals(adShowStrategy.unknownFields()) && Internal.equals(this.adEpisodeShowStyleDetails, adShowStrategy.adEpisodeShowStyleDetails)) {
            return true;
        }
        return false;
    }

    public AdShowStrategy(List<AdEpisodeShowStyleDetail> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.adEpisodeShowStyleDetails = Internal.immutableCopyOf("adEpisodeShowStyleDetails", list);
    }
}
