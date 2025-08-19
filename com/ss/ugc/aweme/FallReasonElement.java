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
public final class FallReasonElement extends Message<FallReasonElement, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("image")
    @WireField(adapter = "com.ss.ugc.aweme.ReasonImageInfo#ADAPTER", tag = 2)
    public ReasonImageInfo image;

    @SerializedName("text")
    @WireField(adapter = "com.ss.ugc.aweme.ReasonTextInfo#ADAPTER", tag = 1)
    public ReasonTextInfo text;
    public static final Parcelable.Creator<FallReasonElement> CREATOR = new C445510HSg(FallReasonElement.class);
    public static final ProtoAdapter<FallReasonElement> ADAPTER = new ProtoAdapter_FallReasonElement();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.text, i);
        parcel.writeParcelable(this.image, i);
    }

    public static final class ProtoAdapter_FallReasonElement extends ProtoAdapter<FallReasonElement> {
        public ProtoAdapter_FallReasonElement() {
            super(FieldEncoding.LENGTH_DELIMITED, FallReasonElement.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FallReasonElement fallReasonElement) {
            return ReasonTextInfo.ADAPTER.encodedSizeWithTag(1, fallReasonElement.text) + ReasonImageInfo.ADAPTER.encodedSizeWithTag(2, fallReasonElement.image) + fallReasonElement.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FallReasonElement decode(ProtoReader protoReader) {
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
                            builder.image(ReasonImageInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.text(ReasonTextInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FallReasonElement fallReasonElement) {
            ReasonTextInfo.ADAPTER.encodeWithTag(protoWriter, 1, fallReasonElement.text);
            ReasonImageInfo.ADAPTER.encodeWithTag(protoWriter, 2, fallReasonElement.image);
            protoWriter.writeBytes(fallReasonElement.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<FallReasonElement, Builder> {
        public ReasonImageInfo image;
        public ReasonTextInfo text;

        @Override // com.squareup.wire.Message.Builder
        public FallReasonElement build() {
            return new FallReasonElement(this.text, this.image, buildUnknownFields());
        }

        public Builder image(ReasonImageInfo reasonImageInfo) {
            this.image = reasonImageInfo;
            return this;
        }

        public Builder text(ReasonTextInfo reasonTextInfo) {
            this.text = reasonTextInfo;
            return this;
        }
    }

    public FallReasonElement() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.image = this.image;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.image);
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
        if (this.image != null) {
            sb.append(", image=");
            sb.append(this.image);
        }
        sb.replace(0, 2, "FallReasonElement{");
        sb.append('}');
        return sb.toString();
    }

    public FallReasonElement(Parcel parcel) {
        super(parcel);
        this.text = (ReasonTextInfo) parcel.readParcelable(ReasonTextInfo.class.getClassLoader());
        this.image = (ReasonImageInfo) parcel.readParcelable(ReasonImageInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FallReasonElement)) {
            return false;
        }
        FallReasonElement fallReasonElement = (FallReasonElement) obj;
        if (unknownFields().equals(fallReasonElement.unknownFields()) && Internal.equals(this.text, fallReasonElement.text) && Internal.equals(this.image, fallReasonElement.image)) {
            return true;
        }
        return false;
    }

    public FallReasonElement(ReasonTextInfo reasonTextInfo, ReasonImageInfo reasonImageInfo) {
        this(reasonTextInfo, reasonImageInfo, ByteString.EMPTY);
    }

    public FallReasonElement(ReasonTextInfo reasonTextInfo, ReasonImageInfo reasonImageInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = reasonTextInfo;
        this.image = reasonImageInfo;
    }
}
