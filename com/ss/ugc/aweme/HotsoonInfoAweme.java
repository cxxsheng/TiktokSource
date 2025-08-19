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
public final class HotsoonInfoAweme extends Message<HotsoonInfoAweme, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("card")
    @WireField(adapter = "com.ss.ugc.aweme.HotsoonIncentiveTaskCard#ADAPTER", tag = 2)
    public HotsoonIncentiveTaskCard card;

    @SerializedName("card_ui")
    @WireField(adapter = "com.ss.ugc.aweme.HotsoonDoubleFlowCardUi#ADAPTER", tag = 1)
    public HotsoonDoubleFlowCardUi cardUi;
    public static final Parcelable.Creator<HotsoonInfoAweme> CREATOR = new C445510HSg(HotsoonInfoAweme.class);
    public static final ProtoAdapter<HotsoonInfoAweme> ADAPTER = new ProtoAdapter_HotsoonInfoAweme();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.cardUi, i);
        parcel.writeParcelable(this.card, i);
    }

    public static final class ProtoAdapter_HotsoonInfoAweme extends ProtoAdapter<HotsoonInfoAweme> {
        public ProtoAdapter_HotsoonInfoAweme() {
            super(FieldEncoding.LENGTH_DELIMITED, HotsoonInfoAweme.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotsoonInfoAweme hotsoonInfoAweme) {
            return HotsoonDoubleFlowCardUi.ADAPTER.encodedSizeWithTag(1, hotsoonInfoAweme.cardUi) + HotsoonIncentiveTaskCard.ADAPTER.encodedSizeWithTag(2, hotsoonInfoAweme.card) + hotsoonInfoAweme.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotsoonInfoAweme decode(ProtoReader protoReader) {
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
                            builder.card(HotsoonIncentiveTaskCard.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.card_ui(HotsoonDoubleFlowCardUi.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HotsoonInfoAweme hotsoonInfoAweme) {
            HotsoonDoubleFlowCardUi.ADAPTER.encodeWithTag(protoWriter, 1, hotsoonInfoAweme.cardUi);
            HotsoonIncentiveTaskCard.ADAPTER.encodeWithTag(protoWriter, 2, hotsoonInfoAweme.card);
            protoWriter.writeBytes(hotsoonInfoAweme.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<HotsoonInfoAweme, Builder> {
        public HotsoonIncentiveTaskCard card;
        public HotsoonDoubleFlowCardUi card_ui;

        @Override // com.squareup.wire.Message.Builder
        public HotsoonInfoAweme build() {
            return new HotsoonInfoAweme(this.card_ui, this.card, buildUnknownFields());
        }

        public Builder card(HotsoonIncentiveTaskCard hotsoonIncentiveTaskCard) {
            this.card = hotsoonIncentiveTaskCard;
            return this;
        }

        public Builder card_ui(HotsoonDoubleFlowCardUi hotsoonDoubleFlowCardUi) {
            this.card_ui = hotsoonDoubleFlowCardUi;
            return this;
        }
    }

    public HotsoonInfoAweme() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.card_ui = this.cardUi;
        builder.card = this.card;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cardUi, this.card);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cardUi != null) {
            sb.append(", card_ui=");
            sb.append(this.cardUi);
        }
        if (this.card != null) {
            sb.append(", card=");
            sb.append(this.card);
        }
        sb.replace(0, 2, "HotsoonInfoAweme{");
        sb.append('}');
        return sb.toString();
    }

    public HotsoonInfoAweme(Parcel parcel) {
        super(parcel);
        this.cardUi = (HotsoonDoubleFlowCardUi) parcel.readParcelable(HotsoonDoubleFlowCardUi.class.getClassLoader());
        this.card = (HotsoonIncentiveTaskCard) parcel.readParcelable(HotsoonIncentiveTaskCard.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotsoonInfoAweme)) {
            return false;
        }
        HotsoonInfoAweme hotsoonInfoAweme = (HotsoonInfoAweme) obj;
        if (unknownFields().equals(hotsoonInfoAweme.unknownFields()) && Internal.equals(this.cardUi, hotsoonInfoAweme.cardUi) && Internal.equals(this.card, hotsoonInfoAweme.card)) {
            return true;
        }
        return false;
    }

    public HotsoonInfoAweme(HotsoonDoubleFlowCardUi hotsoonDoubleFlowCardUi, HotsoonIncentiveTaskCard hotsoonIncentiveTaskCard) {
        this(hotsoonDoubleFlowCardUi, hotsoonIncentiveTaskCard, ByteString.EMPTY);
    }

    public HotsoonInfoAweme(HotsoonDoubleFlowCardUi hotsoonDoubleFlowCardUi, HotsoonIncentiveTaskCard hotsoonIncentiveTaskCard, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cardUi = hotsoonDoubleFlowCardUi;
        this.card = hotsoonIncentiveTaskCard;
    }
}
