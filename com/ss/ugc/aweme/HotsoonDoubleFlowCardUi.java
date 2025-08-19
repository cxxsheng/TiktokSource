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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class HotsoonDoubleFlowCardUi extends Message<HotsoonDoubleFlowCardUi, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("card_info_panel")
    @WireField(adapter = "com.ss.ugc.aweme.HotsoonDoubleFlowCardInfoPanel#ADAPTER", tag = 1)
    public HotsoonDoubleFlowCardInfoPanel cardInfoPanel;

    @SerializedName("cover_aspect_ratio")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public double coverAspectRatio;
    public static final Parcelable.Creator<HotsoonDoubleFlowCardUi> CREATOR = new C445510HSg(HotsoonDoubleFlowCardUi.class);
    public static final ProtoAdapter<HotsoonDoubleFlowCardUi> ADAPTER = new ProtoAdapter_HotsoonDoubleFlowCardUi();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.cardInfoPanel, i);
        parcel.writeDouble(this.coverAspectRatio);
    }

    public static final class ProtoAdapter_HotsoonDoubleFlowCardUi extends ProtoAdapter<HotsoonDoubleFlowCardUi> {
        public ProtoAdapter_HotsoonDoubleFlowCardUi() {
            super(FieldEncoding.LENGTH_DELIMITED, HotsoonDoubleFlowCardUi.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotsoonDoubleFlowCardUi hotsoonDoubleFlowCardUi) {
            return HotsoonDoubleFlowCardInfoPanel.ADAPTER.encodedSizeWithTag(1, hotsoonDoubleFlowCardUi.cardInfoPanel) + ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(hotsoonDoubleFlowCardUi.coverAspectRatio)) + hotsoonDoubleFlowCardUi.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotsoonDoubleFlowCardUi decode(ProtoReader protoReader) {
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
                            builder.cover_aspect_ratio(ProtoAdapter.DOUBLE.decode(protoReader));
                        }
                    } else {
                        builder.card_info_panel(HotsoonDoubleFlowCardInfoPanel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HotsoonDoubleFlowCardUi hotsoonDoubleFlowCardUi) {
            HotsoonDoubleFlowCardInfoPanel.ADAPTER.encodeWithTag(protoWriter, 1, hotsoonDoubleFlowCardUi.cardInfoPanel);
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(hotsoonDoubleFlowCardUi.coverAspectRatio));
            protoWriter.writeBytes(hotsoonDoubleFlowCardUi.unknownFields());
        }
    }

    public HotsoonDoubleFlowCardUi() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HotsoonDoubleFlowCardUi, Builder> {
        public HotsoonDoubleFlowCardInfoPanel card_info_panel;
        public double cover_aspect_ratio;

        @Override // com.squareup.wire.Message.Builder
        public HotsoonDoubleFlowCardUi build() {
            return new HotsoonDoubleFlowCardUi(this.card_info_panel, Double.valueOf(this.cover_aspect_ratio), buildUnknownFields());
        }

        public Builder card_info_panel(HotsoonDoubleFlowCardInfoPanel hotsoonDoubleFlowCardInfoPanel) {
            this.card_info_panel = hotsoonDoubleFlowCardInfoPanel;
            return this;
        }

        public Builder cover_aspect_ratio(Double d) {
            if (d == null) {
                return this;
            }
            this.cover_aspect_ratio = d.doubleValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.card_info_panel = this.cardInfoPanel;
        builder.cover_aspect_ratio = this.coverAspectRatio;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cardInfoPanel, Double.valueOf(this.coverAspectRatio));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cardInfoPanel != null) {
            sb.append(", card_info_panel=");
            sb.append(this.cardInfoPanel);
        }
        sb.append(", cover_aspect_ratio=");
        sb.append(this.coverAspectRatio);
        sb.replace(0, 2, "HotsoonDoubleFlowCardUi{");
        sb.append('}');
        return sb.toString();
    }

    public HotsoonDoubleFlowCardUi(Parcel parcel) {
        super(parcel);
        this.cardInfoPanel = (HotsoonDoubleFlowCardInfoPanel) parcel.readParcelable(HotsoonDoubleFlowCardInfoPanel.class.getClassLoader());
        this.coverAspectRatio = parcel.readDouble();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotsoonDoubleFlowCardUi)) {
            return false;
        }
        HotsoonDoubleFlowCardUi hotsoonDoubleFlowCardUi = (HotsoonDoubleFlowCardUi) obj;
        if (unknownFields().equals(hotsoonDoubleFlowCardUi.unknownFields()) && Internal.equals(this.cardInfoPanel, hotsoonDoubleFlowCardUi.cardInfoPanel) && Internal.equals(Double.valueOf(this.coverAspectRatio), Double.valueOf(hotsoonDoubleFlowCardUi.coverAspectRatio))) {
            return true;
        }
        return false;
    }

    public HotsoonDoubleFlowCardUi(HotsoonDoubleFlowCardInfoPanel hotsoonDoubleFlowCardInfoPanel, Double d) {
        this(hotsoonDoubleFlowCardInfoPanel, d, ByteString.EMPTY);
    }

    public HotsoonDoubleFlowCardUi(HotsoonDoubleFlowCardInfoPanel hotsoonDoubleFlowCardInfoPanel, Double d, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cardInfoPanel = hotsoonDoubleFlowCardInfoPanel;
        this.coverAspectRatio = d.doubleValue();
    }
}
