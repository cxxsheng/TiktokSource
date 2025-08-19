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
public final class ContainerStyle extends Message<ContainerStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("border_radius")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int borderRadius;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String color;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int height;

    @SerializedName("padding")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public List<Integer> padding;

    @SerializedName("transparency")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int transparency;
    public static final Parcelable.Creator<ContainerStyle> CREATOR = new C445510HSg(ContainerStyle.class);
    public static final ProtoAdapter<ContainerStyle> ADAPTER = new ProtoAdapter_ContainerStyle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.color);
        parcel.writeInt(this.transparency);
        parcel.writeInt(this.borderRadius);
        parcel.writeList(this.padding);
        parcel.writeInt(this.height);
    }

    public static final class ProtoAdapter_ContainerStyle extends ProtoAdapter<ContainerStyle> {
        public ProtoAdapter_ContainerStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, ContainerStyle.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ContainerStyle decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.height(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.padding.add(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.border_radius(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.transparency(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.color(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ContainerStyle containerStyle) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, containerStyle.color);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(containerStyle.transparency)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(containerStyle.borderRadius)) + protoAdapter.asRepeated().encodedSizeWithTag(4, containerStyle.padding) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(containerStyle.height)) + containerStyle.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ContainerStyle containerStyle) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, containerStyle.color);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(containerStyle.transparency));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(containerStyle.borderRadius));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, containerStyle.padding);
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(containerStyle.height));
            protoWriter.writeBytes(containerStyle.unknownFields());
        }
    }

    public ContainerStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ContainerStyle, Builder> {
        public int border_radius;
        public String color;
        public int height;
        public List<Integer> padding = Internal.newMutableList();
        public int transparency;

        @Override // com.squareup.wire.Message.Builder
        public ContainerStyle build() {
            return new ContainerStyle(this.color, Integer.valueOf(this.transparency), Integer.valueOf(this.border_radius), this.padding, Integer.valueOf(this.height), buildUnknownFields());
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder padding(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.padding = list;
            return this;
        }

        public Builder border_radius(Integer num) {
            if (num == null) {
                return this;
            }
            this.border_radius = num.intValue();
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
            return this;
        }

        public Builder transparency(Integer num) {
            if (num == null) {
                return this;
            }
            this.transparency = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.color, Integer.valueOf(this.transparency), Integer.valueOf(this.borderRadius), this.padding, Integer.valueOf(this.height));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.color = this.color;
        builder.transparency = this.transparency;
        builder.border_radius = this.borderRadius;
        builder.padding = Internal.copyOf("padding", this.padding);
        builder.height = this.height;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        sb.append(", transparency=");
        sb.append(this.transparency);
        sb.append(", border_radius=");
        sb.append(this.borderRadius);
        List<Integer> list = this.padding;
        if (list != null && !list.isEmpty()) {
            sb.append(", padding=");
            sb.append(this.padding);
        }
        sb.append(", height=");
        sb.append(this.height);
        sb.replace(0, 2, "ContainerStyle{");
        sb.append('}');
        return sb.toString();
    }

    public ContainerStyle(Parcel parcel) {
        super(parcel);
        this.color = parcel.readString();
        this.transparency = parcel.readInt();
        this.borderRadius = parcel.readInt();
        this.padding = parcel.readArrayList(ContainerStyle.class.getClassLoader());
        this.height = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContainerStyle)) {
            return false;
        }
        ContainerStyle containerStyle = (ContainerStyle) obj;
        if (unknownFields().equals(containerStyle.unknownFields()) && Internal.equals(this.color, containerStyle.color) && Internal.equals(Integer.valueOf(this.transparency), Integer.valueOf(containerStyle.transparency)) && Internal.equals(Integer.valueOf(this.borderRadius), Integer.valueOf(containerStyle.borderRadius)) && Internal.equals(this.padding, containerStyle.padding) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(containerStyle.height))) {
            return true;
        }
        return false;
    }

    public ContainerStyle(String str, Integer num, Integer num2, List<Integer> list, Integer num3) {
        this(str, num, num2, list, num3, ByteString.EMPTY);
    }

    public ContainerStyle(String str, Integer num, Integer num2, List<Integer> list, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
        this.transparency = num.intValue();
        this.borderRadius = num2.intValue();
        this.padding = Internal.immutableCopyOf("padding", list);
        this.height = num3.intValue();
    }
}
