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
public final class SeriesUniversalCoverLabel extends Message<SeriesUniversalCoverLabel, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("background_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String backgroundColor;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("text_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String textColor;
    public static final Parcelable.Creator<SeriesUniversalCoverLabel> CREATOR = new C445510HSg(SeriesUniversalCoverLabel.class);
    public static final ProtoAdapter<SeriesUniversalCoverLabel> ADAPTER = new ProtoAdapter_SeriesUniversalCoverLabel();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeString(this.backgroundColor);
    }

    public static final class ProtoAdapter_SeriesUniversalCoverLabel extends ProtoAdapter<SeriesUniversalCoverLabel> {
        public ProtoAdapter_SeriesUniversalCoverLabel() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesUniversalCoverLabel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesUniversalCoverLabel seriesUniversalCoverLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, seriesUniversalCoverLabel.text) + protoAdapter.encodedSizeWithTag(2, seriesUniversalCoverLabel.textColor) + protoAdapter.encodedSizeWithTag(3, seriesUniversalCoverLabel.backgroundColor) + seriesUniversalCoverLabel.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesUniversalCoverLabel decode(ProtoReader protoReader) {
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
                                builder.background_color(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.text_color(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesUniversalCoverLabel seriesUniversalCoverLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesUniversalCoverLabel.text);
            protoAdapter.encodeWithTag(protoWriter, 2, seriesUniversalCoverLabel.textColor);
            protoAdapter.encodeWithTag(protoWriter, 3, seriesUniversalCoverLabel.backgroundColor);
            protoWriter.writeBytes(seriesUniversalCoverLabel.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesUniversalCoverLabel, Builder> {
        public String background_color;
        public String text;
        public String text_color;

        @Override // com.squareup.wire.Message.Builder
        public SeriesUniversalCoverLabel build() {
            return new SeriesUniversalCoverLabel(this.text, this.text_color, this.background_color, buildUnknownFields());
        }

        public Builder background_color(String str) {
            this.background_color = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder text_color(String str) {
            this.text_color = str;
            return this;
        }
    }

    public SeriesUniversalCoverLabel() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.text_color = this.textColor;
        builder.background_color = this.backgroundColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.textColor, this.backgroundColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.textColor != null) {
            sb.append(", text_color=");
            sb.append(this.textColor);
        }
        if (this.backgroundColor != null) {
            sb.append(", background_color=");
            sb.append(this.backgroundColor);
        }
        sb.replace(0, 2, "SeriesUniversalCoverLabel{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesUniversalCoverLabel(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.textColor = parcel.readString();
        this.backgroundColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesUniversalCoverLabel)) {
            return false;
        }
        SeriesUniversalCoverLabel seriesUniversalCoverLabel = (SeriesUniversalCoverLabel) obj;
        if (unknownFields().equals(seriesUniversalCoverLabel.unknownFields()) && Internal.equals(this.text, seriesUniversalCoverLabel.text) && Internal.equals(this.textColor, seriesUniversalCoverLabel.textColor) && Internal.equals(this.backgroundColor, seriesUniversalCoverLabel.backgroundColor)) {
            return true;
        }
        return false;
    }

    public SeriesUniversalCoverLabel(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public SeriesUniversalCoverLabel(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.textColor = str2;
        this.backgroundColor = str3;
    }
}
