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

/* loaded from: classes49.dex */
public final class FakeHorizontalStruct extends Message<FakeHorizontalStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bottom")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public double bottom;

    @SerializedName("left")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 3)
    public double left;

    @SerializedName("need_default_scale")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean needDefaultScale;

    @SerializedName("right")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 4)
    public double right;

    @SerializedName("top")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 1)
    public double top;
    public static final Parcelable.Creator<FakeHorizontalStruct> CREATOR = new C445510HSg(FakeHorizontalStruct.class);
    public static final ProtoAdapter<FakeHorizontalStruct> ADAPTER = new ProtoAdapter_FakeHorizontalStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeDouble(this.top);
        parcel.writeDouble(this.bottom);
        parcel.writeDouble(this.left);
        parcel.writeDouble(this.right);
        parcel.writeByte(this.needDefaultScale ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_FakeHorizontalStruct extends ProtoAdapter<FakeHorizontalStruct> {
        public ProtoAdapter_FakeHorizontalStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FakeHorizontalStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FakeHorizontalStruct decode(ProtoReader protoReader) {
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
                                        builder.need_default_scale(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.right(ProtoAdapter.DOUBLE.decode(protoReader));
                                }
                            } else {
                                builder.left(ProtoAdapter.DOUBLE.decode(protoReader));
                            }
                        } else {
                            builder.bottom(ProtoAdapter.DOUBLE.decode(protoReader));
                        }
                    } else {
                        builder.top(ProtoAdapter.DOUBLE.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FakeHorizontalStruct fakeHorizontalStruct) {
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            return protoAdapter.encodedSizeWithTag(1, Double.valueOf(fakeHorizontalStruct.top)) + protoAdapter.encodedSizeWithTag(2, Double.valueOf(fakeHorizontalStruct.bottom)) + protoAdapter.encodedSizeWithTag(3, Double.valueOf(fakeHorizontalStruct.left)) + protoAdapter.encodedSizeWithTag(4, Double.valueOf(fakeHorizontalStruct.right)) + ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(fakeHorizontalStruct.needDefaultScale)) + fakeHorizontalStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FakeHorizontalStruct fakeHorizontalStruct) {
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            protoAdapter.encodeWithTag(protoWriter, 1, Double.valueOf(fakeHorizontalStruct.top));
            protoAdapter.encodeWithTag(protoWriter, 2, Double.valueOf(fakeHorizontalStruct.bottom));
            protoAdapter.encodeWithTag(protoWriter, 3, Double.valueOf(fakeHorizontalStruct.left));
            protoAdapter.encodeWithTag(protoWriter, 4, Double.valueOf(fakeHorizontalStruct.right));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(fakeHorizontalStruct.needDefaultScale));
            protoWriter.writeBytes(fakeHorizontalStruct.unknownFields());
        }
    }

    public FakeHorizontalStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FakeHorizontalStruct, Builder> {
        public double bottom;
        public double left;
        public boolean need_default_scale;
        public double right;
        public double top;

        @Override // com.squareup.wire.Message.Builder
        public FakeHorizontalStruct build() {
            return new FakeHorizontalStruct(Double.valueOf(this.top), Double.valueOf(this.bottom), Double.valueOf(this.left), Double.valueOf(this.right), Boolean.valueOf(this.need_default_scale), buildUnknownFields());
        }

        public Builder bottom(Double d) {
            if (d == null) {
                return this;
            }
            this.bottom = d.doubleValue();
            return this;
        }

        public Builder left(Double d) {
            if (d == null) {
                return this;
            }
            this.left = d.doubleValue();
            return this;
        }

        public Builder need_default_scale(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.need_default_scale = bool.booleanValue();
            return this;
        }

        public Builder right(Double d) {
            if (d == null) {
                return this;
            }
            this.right = d.doubleValue();
            return this;
        }

        public Builder top(Double d) {
            if (d == null) {
                return this;
            }
            this.top = d.doubleValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.top = this.top;
        builder.bottom = this.bottom;
        builder.left = this.left;
        builder.right = this.right;
        builder.need_default_scale = this.needDefaultScale;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Double.valueOf(this.top), Double.valueOf(this.bottom), Double.valueOf(this.left), Double.valueOf(this.right), Boolean.valueOf(this.needDefaultScale));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", need_default_scale=");
        sb.append(this.needDefaultScale);
        sb.replace(0, 2, "FakeHorizontalStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FakeHorizontalStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.top = parcel.readDouble();
        this.bottom = parcel.readDouble();
        this.left = parcel.readDouble();
        this.right = parcel.readDouble();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needDefaultScale = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FakeHorizontalStruct)) {
            return false;
        }
        FakeHorizontalStruct fakeHorizontalStruct = (FakeHorizontalStruct) obj;
        if (unknownFields().equals(fakeHorizontalStruct.unknownFields()) && Internal.equals(Double.valueOf(this.top), Double.valueOf(fakeHorizontalStruct.top)) && Internal.equals(Double.valueOf(this.bottom), Double.valueOf(fakeHorizontalStruct.bottom)) && Internal.equals(Double.valueOf(this.left), Double.valueOf(fakeHorizontalStruct.left)) && Internal.equals(Double.valueOf(this.right), Double.valueOf(fakeHorizontalStruct.right)) && Internal.equals(Boolean.valueOf(this.needDefaultScale), Boolean.valueOf(fakeHorizontalStruct.needDefaultScale))) {
            return true;
        }
        return false;
    }

    public FakeHorizontalStruct(Double d, Double d2, Double d3, Double d4, Boolean bool) {
        this(d, d2, d3, d4, bool, ByteString.EMPTY);
    }

    public FakeHorizontalStruct(Double d, Double d2, Double d3, Double d4, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.top = d.doubleValue();
        this.bottom = d2.doubleValue();
        this.left = d3.doubleValue();
        this.right = d4.doubleValue();
        this.needDefaultScale = bool.booleanValue();
    }
}
