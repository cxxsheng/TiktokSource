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
public final class LabelImageStyle extends Message<LabelImageStyle, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String color;

    @SerializedName("shape")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int shape;

    @SerializedName("size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int size;
    public static final Parcelable.Creator<LabelImageStyle> CREATOR = new C445510HSg(LabelImageStyle.class);
    public static final ProtoAdapter<LabelImageStyle> ADAPTER = new ProtoAdapter_LabelImageStyle();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.shape);
        parcel.writeInt(this.size);
        parcel.writeString(this.color);
    }

    public static final class ProtoAdapter_LabelImageStyle extends ProtoAdapter<LabelImageStyle> {
        public ProtoAdapter_LabelImageStyle() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelImageStyle.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelImageStyle labelImageStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(labelImageStyle.shape)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(labelImageStyle.size)) + ProtoAdapter.STRING.encodedSizeWithTag(3, labelImageStyle.color) + labelImageStyle.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelImageStyle decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.color(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.size(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.shape(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelImageStyle labelImageStyle) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(labelImageStyle.shape));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(labelImageStyle.size));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, labelImageStyle.color);
            protoWriter.writeBytes(labelImageStyle.unknownFields());
        }
    }

    public LabelImageStyle() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelImageStyle, Builder> {
        public String color;
        public int shape;
        public int size;

        @Override // com.squareup.wire.Message.Builder
        public LabelImageStyle build() {
            return new LabelImageStyle(Integer.valueOf(this.shape), Integer.valueOf(this.size), this.color, buildUnknownFields());
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder shape(Integer num) {
            if (num == null) {
                return this;
            }
            this.shape = num.intValue();
            return this;
        }

        public Builder size(Integer num) {
            if (num == null) {
                return this;
            }
            this.size = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.shape = this.shape;
        builder.size = this.size;
        builder.color = this.color;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.shape), Integer.valueOf(this.size), this.color);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", shape=");
        sb.append(this.shape);
        sb.append(", size=");
        sb.append(this.size);
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        sb.replace(0, 2, "LabelImageStyle{");
        sb.append('}');
        return sb.toString();
    }

    public LabelImageStyle(Parcel parcel) {
        super(parcel);
        this.shape = parcel.readInt();
        this.size = parcel.readInt();
        this.color = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelImageStyle)) {
            return false;
        }
        LabelImageStyle labelImageStyle = (LabelImageStyle) obj;
        if (unknownFields().equals(labelImageStyle.unknownFields()) && Internal.equals(Integer.valueOf(this.shape), Integer.valueOf(labelImageStyle.shape)) && Internal.equals(Integer.valueOf(this.size), Integer.valueOf(labelImageStyle.size)) && Internal.equals(this.color, labelImageStyle.color)) {
            return true;
        }
        return false;
    }

    public LabelImageStyle(Integer num, Integer num2, String str) {
        this(num, num2, str, ByteString.EMPTY);
    }

    public LabelImageStyle(Integer num, Integer num2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.shape = num.intValue();
        this.size = num2.intValue();
        this.color = str;
    }
}
