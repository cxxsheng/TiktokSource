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
public final class AnimationConfig extends Message<AnimationConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("animation_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int animationType;

    @SerializedName("play_millisecond")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public List<Integer> playMillisecond;
    public static final Parcelable.Creator<AnimationConfig> CREATOR = new C445510HSg(AnimationConfig.class);
    public static final ProtoAdapter<AnimationConfig> ADAPTER = new ProtoAdapter_AnimationConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.playMillisecond);
        parcel.writeInt(this.animationType);
    }

    public static final class ProtoAdapter_AnimationConfig extends ProtoAdapter<AnimationConfig> {
        public ProtoAdapter_AnimationConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, AnimationConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnimationConfig animationConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, animationConfig.playMillisecond) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(animationConfig.animationType)) + animationConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnimationConfig decode(ProtoReader protoReader) {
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
                            builder.animation_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.play_millisecond.add(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnimationConfig animationConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, animationConfig.playMillisecond);
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(animationConfig.animationType));
            protoWriter.writeBytes(animationConfig.unknownFields());
        }
    }

    public AnimationConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnimationConfig, Builder> {
        public int animation_type;
        public List<Integer> play_millisecond = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public AnimationConfig build() {
            return new AnimationConfig(this.play_millisecond, Integer.valueOf(this.animation_type), buildUnknownFields());
        }

        public Builder play_millisecond(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.play_millisecond = list;
            return this;
        }

        public Builder animation_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.animation_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_millisecond = Internal.copyOf("playMillisecond", this.playMillisecond);
        builder.animation_type = this.animationType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.playMillisecond, Integer.valueOf(this.animationType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Integer> list = this.playMillisecond;
        if (list != null && !list.isEmpty()) {
            sb.append(", play_millisecond=");
            sb.append(this.playMillisecond);
        }
        sb.append(", animation_type=");
        sb.append(this.animationType);
        sb.replace(0, 2, "AnimationConfig{");
        sb.append('}');
        return sb.toString();
    }

    public AnimationConfig(Parcel parcel) {
        super(parcel);
        this.playMillisecond = parcel.readArrayList(AnimationConfig.class.getClassLoader());
        this.animationType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnimationConfig)) {
            return false;
        }
        AnimationConfig animationConfig = (AnimationConfig) obj;
        if (unknownFields().equals(animationConfig.unknownFields()) && Internal.equals(this.playMillisecond, animationConfig.playMillisecond) && Internal.equals(Integer.valueOf(this.animationType), Integer.valueOf(animationConfig.animationType))) {
            return true;
        }
        return false;
    }

    public AnimationConfig(List<Integer> list, Integer num) {
        this(list, num, ByteString.EMPTY);
    }

    public AnimationConfig(List<Integer> list, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playMillisecond = Internal.immutableCopyOf("playMillisecond", list);
        this.animationType = num.intValue();
    }
}
