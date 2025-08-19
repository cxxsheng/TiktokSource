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
public final class FallCardCoverBgColor extends Message<FallCardCoverBgColor, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("for_dark")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String forDark;

    @SerializedName("for_white")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String forWhite;
    public static final Parcelable.Creator<FallCardCoverBgColor> CREATOR = new C445510HSg(FallCardCoverBgColor.class);
    public static final ProtoAdapter<FallCardCoverBgColor> ADAPTER = new ProtoAdapter_FallCardCoverBgColor();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.forWhite);
        parcel.writeString(this.forDark);
    }

    public static final class ProtoAdapter_FallCardCoverBgColor extends ProtoAdapter<FallCardCoverBgColor> {
        public ProtoAdapter_FallCardCoverBgColor() {
            super(FieldEncoding.LENGTH_DELIMITED, FallCardCoverBgColor.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FallCardCoverBgColor fallCardCoverBgColor) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, fallCardCoverBgColor.forWhite) + protoAdapter.encodedSizeWithTag(2, fallCardCoverBgColor.forDark) + fallCardCoverBgColor.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FallCardCoverBgColor decode(ProtoReader protoReader) {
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
                            builder.for_dark(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.for_white(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FallCardCoverBgColor fallCardCoverBgColor) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, fallCardCoverBgColor.forWhite);
            protoAdapter.encodeWithTag(protoWriter, 2, fallCardCoverBgColor.forDark);
            protoWriter.writeBytes(fallCardCoverBgColor.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FallCardCoverBgColor, Builder> {
        public String for_dark;
        public String for_white;

        @Override // com.squareup.wire.Message.Builder
        public FallCardCoverBgColor build() {
            return new FallCardCoverBgColor(this.for_white, this.for_dark, buildUnknownFields());
        }

        public Builder for_dark(String str) {
            this.for_dark = str;
            return this;
        }

        public Builder for_white(String str) {
            this.for_white = str;
            return this;
        }
    }

    public FallCardCoverBgColor() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.for_white = this.forWhite;
        builder.for_dark = this.forDark;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.forWhite, this.forDark);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.forWhite != null) {
            sb.append(", for_white=");
            sb.append(this.forWhite);
        }
        if (this.forDark != null) {
            sb.append(", for_dark=");
            sb.append(this.forDark);
        }
        sb.replace(0, 2, "FallCardCoverBgColor{");
        sb.append('}');
        return sb.toString();
    }

    public FallCardCoverBgColor(Parcel parcel) {
        super(parcel);
        this.forWhite = parcel.readString();
        this.forDark = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FallCardCoverBgColor)) {
            return false;
        }
        FallCardCoverBgColor fallCardCoverBgColor = (FallCardCoverBgColor) obj;
        if (unknownFields().equals(fallCardCoverBgColor.unknownFields()) && Internal.equals(this.forWhite, fallCardCoverBgColor.forWhite) && Internal.equals(this.forDark, fallCardCoverBgColor.forDark)) {
            return true;
        }
        return false;
    }

    public FallCardCoverBgColor(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public FallCardCoverBgColor(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.forWhite = str;
        this.forDark = str2;
    }
}
