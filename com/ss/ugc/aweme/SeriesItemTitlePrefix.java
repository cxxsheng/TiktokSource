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
public final class SeriesItemTitlePrefix extends Message<SeriesItemTitlePrefix, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;
    public static final Parcelable.Creator<SeriesItemTitlePrefix> CREATOR = new C445510HSg(SeriesItemTitlePrefix.class);
    public static final ProtoAdapter<SeriesItemTitlePrefix> ADAPTER = new ProtoAdapter_SeriesItemTitlePrefix();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
    }

    public static final class ProtoAdapter_SeriesItemTitlePrefix extends ProtoAdapter<SeriesItemTitlePrefix> {
        public ProtoAdapter_SeriesItemTitlePrefix() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesItemTitlePrefix.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesItemTitlePrefix seriesItemTitlePrefix) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, seriesItemTitlePrefix.text) + seriesItemTitlePrefix.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesItemTitlePrefix decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SeriesItemTitlePrefix seriesItemTitlePrefix) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, seriesItemTitlePrefix.text);
            protoWriter.writeBytes(seriesItemTitlePrefix.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesItemTitlePrefix, Builder> {
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public SeriesItemTitlePrefix build() {
            return new SeriesItemTitlePrefix(this.text, buildUnknownFields());
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public SeriesItemTitlePrefix() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.replace(0, 2, "SeriesItemTitlePrefix{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesItemTitlePrefix(String str) {
        this(str, ByteString.EMPTY);
    }

    public SeriesItemTitlePrefix(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesItemTitlePrefix)) {
            return false;
        }
        SeriesItemTitlePrefix seriesItemTitlePrefix = (SeriesItemTitlePrefix) obj;
        if (unknownFields().equals(seriesItemTitlePrefix.unknownFields()) && Internal.equals(this.text, seriesItemTitlePrefix.text)) {
            return true;
        }
        return false;
    }

    public SeriesItemTitlePrefix(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
    }
}
