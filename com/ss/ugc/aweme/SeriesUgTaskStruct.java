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
public final class SeriesUgTaskStruct extends Message<SeriesUgTaskStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("guide_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String guideText;
    public static final Parcelable.Creator<SeriesUgTaskStruct> CREATOR = new C445510HSg(SeriesUgTaskStruct.class);
    public static final ProtoAdapter<SeriesUgTaskStruct> ADAPTER = new ProtoAdapter_SeriesUgTaskStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.guideText);
    }

    public static final class ProtoAdapter_SeriesUgTaskStruct extends ProtoAdapter<SeriesUgTaskStruct> {
        public ProtoAdapter_SeriesUgTaskStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesUgTaskStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesUgTaskStruct seriesUgTaskStruct) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, seriesUgTaskStruct.guideText) + seriesUgTaskStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesUgTaskStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.guide_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesUgTaskStruct seriesUgTaskStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, seriesUgTaskStruct.guideText);
            protoWriter.writeBytes(seriesUgTaskStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesUgTaskStruct, Builder> {
        public String guide_text;

        @Override // com.squareup.wire.Message.Builder
        public SeriesUgTaskStruct build() {
            return new SeriesUgTaskStruct(this.guide_text, buildUnknownFields());
        }

        public Builder guide_text(String str) {
            this.guide_text = str;
            return this;
        }
    }

    public SeriesUgTaskStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.guideText);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.guide_text = this.guideText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.guideText != null) {
            sb.append(", guide_text=");
            sb.append(this.guideText);
        }
        sb.replace(0, 2, "SeriesUgTaskStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesUgTaskStruct(String str) {
        this(str, ByteString.EMPTY);
    }

    public SeriesUgTaskStruct(Parcel parcel) {
        super(parcel);
        this.guideText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesUgTaskStruct)) {
            return false;
        }
        SeriesUgTaskStruct seriesUgTaskStruct = (SeriesUgTaskStruct) obj;
        if (unknownFields().equals(seriesUgTaskStruct.unknownFields()) && Internal.equals(this.guideText, seriesUgTaskStruct.guideText)) {
            return true;
        }
        return false;
    }

    public SeriesUgTaskStruct(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.guideText = str;
    }
}
