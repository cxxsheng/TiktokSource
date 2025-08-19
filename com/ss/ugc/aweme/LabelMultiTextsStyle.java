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
public final class LabelMultiTextsStyle extends Message<LabelMultiTextsStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("layout")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int layout;

    @SerializedName("padding")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public List<Integer> padding;
    public static final Parcelable.Creator<LabelMultiTextsStyle> CREATOR = new C445510HSg(LabelMultiTextsStyle.class);
    public static final ProtoAdapter<LabelMultiTextsStyle> ADAPTER = new ProtoAdapter_LabelMultiTextsStyle();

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

    public static final class ProtoAdapter_LabelMultiTextsStyle extends ProtoAdapter<LabelMultiTextsStyle> {
        public ProtoAdapter_LabelMultiTextsStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelMultiTextsStyle.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelMultiTextsStyle labelMultiTextsStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(labelMultiTextsStyle.layout)) + protoAdapter.asRepeated().encodedSizeWithTag(2, labelMultiTextsStyle.padding) + labelMultiTextsStyle.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelMultiTextsStyle decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, LabelMultiTextsStyle labelMultiTextsStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(labelMultiTextsStyle.layout));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, labelMultiTextsStyle.padding);
            protoWriter.writeBytes(labelMultiTextsStyle.unknownFields());
        }
    }

    public LabelMultiTextsStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelMultiTextsStyle, Builder> {
        public int layout;
        public List<Integer> padding = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public LabelMultiTextsStyle build() {
            return new LabelMultiTextsStyle(Integer.valueOf(this.layout), this.padding, buildUnknownFields());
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
        sb.replace(0, 2, "LabelMultiTextsStyle{");
        sb.append('}');
        return sb.toString();
    }

    public LabelMultiTextsStyle(Parcel parcel) {
        super(parcel);
        this.layout = parcel.readInt();
        this.padding = parcel.readArrayList(LabelMultiTextsStyle.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelMultiTextsStyle)) {
            return false;
        }
        LabelMultiTextsStyle labelMultiTextsStyle = (LabelMultiTextsStyle) obj;
        if (unknownFields().equals(labelMultiTextsStyle.unknownFields()) && Internal.equals(Integer.valueOf(this.layout), Integer.valueOf(labelMultiTextsStyle.layout)) && Internal.equals(this.padding, labelMultiTextsStyle.padding)) {
            return true;
        }
        return false;
    }

    public LabelMultiTextsStyle(Integer num, List<Integer> list) {
        this(num, list, ByteString.EMPTY);
    }

    public LabelMultiTextsStyle(Integer num, List<Integer> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = num.intValue();
        this.padding = Internal.immutableCopyOf("padding", list);
    }
}
