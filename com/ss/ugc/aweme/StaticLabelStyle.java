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
public final class StaticLabelStyle extends Message<StaticLabelStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("container_number")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int containerNumber;

    @SerializedName("padding")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public List<Integer> padding;
    public static final Parcelable.Creator<StaticLabelStyle> CREATOR = new C445510HSg(StaticLabelStyle.class);
    public static final ProtoAdapter<StaticLabelStyle> ADAPTER = new ProtoAdapter_StaticLabelStyle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.containerNumber);
        parcel.writeList(this.padding);
    }

    public static final class ProtoAdapter_StaticLabelStyle extends ProtoAdapter<StaticLabelStyle> {
        public ProtoAdapter_StaticLabelStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, StaticLabelStyle.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(StaticLabelStyle staticLabelStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(staticLabelStyle.containerNumber)) + protoAdapter.asRepeated().encodedSizeWithTag(2, staticLabelStyle.padding) + staticLabelStyle.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StaticLabelStyle decode(ProtoReader protoReader) {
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
                            builder.padding.add(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.container_number(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, StaticLabelStyle staticLabelStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(staticLabelStyle.containerNumber));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, staticLabelStyle.padding);
            protoWriter.writeBytes(staticLabelStyle.unknownFields());
        }
    }

    public StaticLabelStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<StaticLabelStyle, Builder> {
        public int container_number;
        public List<Integer> padding = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public StaticLabelStyle build() {
            return new StaticLabelStyle(Integer.valueOf(this.container_number), this.padding, buildUnknownFields());
        }

        public Builder padding(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.padding = list;
            return this;
        }

        public Builder container_number(Integer num) {
            if (num == null) {
                return this;
            }
            this.container_number = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.container_number = this.containerNumber;
        builder.padding = Internal.copyOf("padding", this.padding);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.containerNumber), this.padding);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", container_number=");
        sb.append(this.containerNumber);
        List<Integer> list = this.padding;
        if (list != null && !list.isEmpty()) {
            sb.append(", padding=");
            sb.append(this.padding);
        }
        sb.replace(0, 2, "StaticLabelStyle{");
        sb.append('}');
        return sb.toString();
    }

    public StaticLabelStyle(Parcel parcel) {
        super(parcel);
        this.containerNumber = parcel.readInt();
        this.padding = parcel.readArrayList(StaticLabelStyle.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticLabelStyle)) {
            return false;
        }
        StaticLabelStyle staticLabelStyle = (StaticLabelStyle) obj;
        if (unknownFields().equals(staticLabelStyle.unknownFields()) && Internal.equals(Integer.valueOf(this.containerNumber), Integer.valueOf(staticLabelStyle.containerNumber)) && Internal.equals(this.padding, staticLabelStyle.padding)) {
            return true;
        }
        return false;
    }

    public StaticLabelStyle(Integer num, List<Integer> list) {
        this(num, list, ByteString.EMPTY);
    }

    public StaticLabelStyle(Integer num, List<Integer> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.containerNumber = num.intValue();
        this.padding = Internal.immutableCopyOf("padding", list);
    }
}
