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
public final class PublishPlusAlienation extends Message<PublishPlusAlienation, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("alienation_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int alienationType;
    public static final Parcelable.Creator<PublishPlusAlienation> CREATOR = new C445510HSg(PublishPlusAlienation.class);
    public static final ProtoAdapter<PublishPlusAlienation> ADAPTER = new ProtoAdapter_PublishPlusAlienation();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.alienationType);
    }

    public static final class ProtoAdapter_PublishPlusAlienation extends ProtoAdapter<PublishPlusAlienation> {
        public ProtoAdapter_PublishPlusAlienation() {
            super(FieldEncoding.LENGTH_DELIMITED, PublishPlusAlienation.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PublishPlusAlienation publishPlusAlienation) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(publishPlusAlienation.alienationType)) + publishPlusAlienation.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PublishPlusAlienation decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.alienation_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PublishPlusAlienation publishPlusAlienation) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(publishPlusAlienation.alienationType));
            protoWriter.writeBytes(publishPlusAlienation.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PublishPlusAlienation, Builder> {
        public int alienation_type;

        @Override // com.squareup.wire.Message.Builder
        public PublishPlusAlienation build() {
            return new PublishPlusAlienation(Integer.valueOf(this.alienation_type), buildUnknownFields());
        }

        public Builder alienation_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.alienation_type = num.intValue();
            return this;
        }
    }

    public PublishPlusAlienation() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.alienationType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.alienation_type = this.alienationType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", alienation_type=");
        sb.append(this.alienationType);
        sb.replace(0, 2, "PublishPlusAlienation{");
        sb.append('}');
        return sb.toString();
    }

    public PublishPlusAlienation(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public PublishPlusAlienation(Parcel parcel) {
        super(parcel);
        this.alienationType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PublishPlusAlienation)) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = (PublishPlusAlienation) obj;
        if (unknownFields().equals(publishPlusAlienation.unknownFields()) && Internal.equals(Integer.valueOf(this.alienationType), Integer.valueOf(publishPlusAlienation.alienationType))) {
            return true;
        }
        return false;
    }

    public PublishPlusAlienation(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.alienationType = num.intValue();
    }
}
