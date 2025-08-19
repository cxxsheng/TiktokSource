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
public final class AnchorContainer extends Message<AnchorContainer, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String color;

    @SerializedName("radius")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int radius;
    public static final Parcelable.Creator<AnchorContainer> CREATOR = new C445510HSg(AnchorContainer.class);
    public static final ProtoAdapter<AnchorContainer> ADAPTER = new ProtoAdapter_AnchorContainer();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.radius);
        parcel.writeString(this.color);
    }

    public static final class ProtoAdapter_AnchorContainer extends ProtoAdapter<AnchorContainer> {
        public ProtoAdapter_AnchorContainer() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorContainer anchorContainer) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(anchorContainer.radius)) + ProtoAdapter.STRING.encodedSizeWithTag(2, anchorContainer.color) + anchorContainer.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorContainer decode(ProtoReader protoReader) {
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
                            builder.color(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.radius(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorContainer anchorContainer) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(anchorContainer.radius));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, anchorContainer.color);
            protoWriter.writeBytes(anchorContainer.unknownFields());
        }
    }

    public AnchorContainer() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorContainer, Builder> {
        public String color;
        public int radius;

        @Override // com.squareup.wire.Message.Builder
        public AnchorContainer build() {
            return new AnchorContainer(Integer.valueOf(this.radius), this.color, buildUnknownFields());
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder radius(Integer num) {
            if (num == null) {
                return this;
            }
            this.radius = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.radius = this.radius;
        builder.color = this.color;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.radius), this.color);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", radius=");
        sb.append(this.radius);
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        sb.replace(0, 2, "AnchorContainer{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorContainer(Parcel parcel) {
        super(parcel);
        this.radius = parcel.readInt();
        this.color = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorContainer)) {
            return false;
        }
        AnchorContainer anchorContainer = (AnchorContainer) obj;
        if (unknownFields().equals(anchorContainer.unknownFields()) && Internal.equals(Integer.valueOf(this.radius), Integer.valueOf(anchorContainer.radius)) && Internal.equals(this.color, anchorContainer.color)) {
            return true;
        }
        return false;
    }

    public AnchorContainer(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public AnchorContainer(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.radius = num.intValue();
        this.color = str;
    }
}
