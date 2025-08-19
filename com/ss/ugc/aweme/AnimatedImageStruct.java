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
public final class AnimatedImageStruct extends Message<AnimatedImageStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("effect")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int effect;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int type;
    public static final Parcelable.Creator<AnimatedImageStruct> CREATOR = new C445510HSg(AnimatedImageStruct.class);
    public static final ProtoAdapter<AnimatedImageStruct> ADAPTER = new ProtoAdapter_AnimatedImageStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeInt(this.effect);
    }

    public static final class ProtoAdapter_AnimatedImageStruct extends ProtoAdapter<AnimatedImageStruct> {
        public ProtoAdapter_AnimatedImageStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AnimatedImageStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnimatedImageStruct animatedImageStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(animatedImageStruct.type)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(animatedImageStruct.effect)) + animatedImageStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnimatedImageStruct decode(ProtoReader protoReader) {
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
                            builder.effect(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnimatedImageStruct animatedImageStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(animatedImageStruct.type));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(animatedImageStruct.effect));
            protoWriter.writeBytes(animatedImageStruct.unknownFields());
        }
    }

    public AnimatedImageStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnimatedImageStruct, Builder> {
        public int effect;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public AnimatedImageStruct build() {
            return new AnimatedImageStruct(Integer.valueOf(this.type), Integer.valueOf(this.effect), buildUnknownFields());
        }

        public Builder effect(Integer num) {
            if (num == null) {
                return this;
            }
            this.effect = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.effect = this.effect;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Integer.valueOf(this.effect));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.replace(0, 2, "AnimatedImageStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AnimatedImageStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.effect = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnimatedImageStruct)) {
            return false;
        }
        AnimatedImageStruct animatedImageStruct = (AnimatedImageStruct) obj;
        if (unknownFields().equals(animatedImageStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(animatedImageStruct.type)) && Internal.equals(Integer.valueOf(this.effect), Integer.valueOf(animatedImageStruct.effect))) {
            return true;
        }
        return false;
    }

    public AnimatedImageStruct(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public AnimatedImageStruct(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.effect = num2.intValue();
    }
}
