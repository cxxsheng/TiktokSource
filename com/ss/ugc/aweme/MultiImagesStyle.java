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
public final class MultiImagesStyle extends Message<MultiImagesStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("layout")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int layout;

    @SerializedName("padding")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public List<Integer> padding;
    public static final Parcelable.Creator<MultiImagesStyle> CREATOR = new C445510HSg(MultiImagesStyle.class);
    public static final ProtoAdapter<MultiImagesStyle> ADAPTER = new ProtoAdapter_MultiImagesStyle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.layout);
        parcel.writeList(this.padding);
    }

    public static final class ProtoAdapter_MultiImagesStyle extends ProtoAdapter<MultiImagesStyle> {
        public ProtoAdapter_MultiImagesStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, MultiImagesStyle.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MultiImagesStyle multiImagesStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(multiImagesStyle.layout)) + protoAdapter.asRepeated().encodedSizeWithTag(2, multiImagesStyle.padding) + multiImagesStyle.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MultiImagesStyle decode(ProtoReader protoReader) {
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
                        builder.layout(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MultiImagesStyle multiImagesStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(multiImagesStyle.layout));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, multiImagesStyle.padding);
            protoWriter.writeBytes(multiImagesStyle.unknownFields());
        }
    }

    public MultiImagesStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MultiImagesStyle, Builder> {
        public int layout;
        public List<Integer> padding = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MultiImagesStyle build() {
            return new MultiImagesStyle(Integer.valueOf(this.layout), this.padding, buildUnknownFields());
        }

        public Builder padding(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.padding = list;
            return this;
        }

        public Builder layout(Integer num) {
            if (num == null) {
                return this;
            }
            this.layout = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.layout = this.layout;
        builder.padding = Internal.copyOf("padding", this.padding);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.layout), this.padding);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", layout=");
        sb.append(this.layout);
        List<Integer> list = this.padding;
        if (list != null && !list.isEmpty()) {
            sb.append(", padding=");
            sb.append(this.padding);
        }
        sb.replace(0, 2, "MultiImagesStyle{");
        sb.append('}');
        return sb.toString();
    }

    public MultiImagesStyle(Parcel parcel) {
        super(parcel);
        this.layout = parcel.readInt();
        this.padding = parcel.readArrayList(MultiImagesStyle.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiImagesStyle)) {
            return false;
        }
        MultiImagesStyle multiImagesStyle = (MultiImagesStyle) obj;
        if (unknownFields().equals(multiImagesStyle.unknownFields()) && Internal.equals(Integer.valueOf(this.layout), Integer.valueOf(multiImagesStyle.layout)) && Internal.equals(this.padding, multiImagesStyle.padding)) {
            return true;
        }
        return false;
    }

    public MultiImagesStyle(Integer num, List<Integer> list) {
        this(num, list, ByteString.EMPTY);
    }

    public MultiImagesStyle(Integer num, List<Integer> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = num.intValue();
        this.padding = Internal.immutableCopyOf("padding", list);
    }
}
