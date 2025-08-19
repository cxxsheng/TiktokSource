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
public final class AnchorAnimation extends Message<AnchorAnimation, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("delay")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long delay;

    @SerializedName("play_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long playProgress;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<AnchorAnimation> CREATOR = new C445510HSg(AnchorAnimation.class);
    public static final ProtoAdapter<AnchorAnimation> ADAPTER = new ProtoAdapter_AnchorAnimation();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeLong(this.delay);
        parcel.writeLong(this.playProgress);
    }

    public static final class ProtoAdapter_AnchorAnimation extends ProtoAdapter<AnchorAnimation> {
        public ProtoAdapter_AnchorAnimation() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorAnimation.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorAnimation anchorAnimation) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(anchorAnimation.type));
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(anchorAnimation.delay)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(anchorAnimation.playProgress)) + anchorAnimation.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorAnimation decode(ProtoReader protoReader) {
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
                                builder.play_progress(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.delay(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, AnchorAnimation anchorAnimation) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(anchorAnimation.type));
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(anchorAnimation.delay));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(anchorAnimation.playProgress));
            protoWriter.writeBytes(anchorAnimation.unknownFields());
        }
    }

    public AnchorAnimation() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorAnimation, Builder> {
        public long delay;
        public long play_progress;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public AnchorAnimation build() {
            return new AnchorAnimation(Integer.valueOf(this.type), Long.valueOf(this.delay), Long.valueOf(this.play_progress), buildUnknownFields());
        }

        public Builder delay(Long l) {
            if (l == null) {
                return this;
            }
            this.delay = l.longValue();
            return this;
        }

        public Builder play_progress(Long l) {
            if (l == null) {
                return this;
            }
            this.play_progress = l.longValue();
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
        builder.delay = this.delay;
        builder.play_progress = this.playProgress;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Long.valueOf(this.delay), Long.valueOf(this.playProgress));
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
        sb.append(", delay=");
        sb.append(this.delay);
        sb.append(", play_progress=");
        sb.append(this.playProgress);
        sb.replace(0, 2, "AnchorAnimation{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorAnimation(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.delay = parcel.readLong();
        this.playProgress = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorAnimation)) {
            return false;
        }
        AnchorAnimation anchorAnimation = (AnchorAnimation) obj;
        if (unknownFields().equals(anchorAnimation.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(anchorAnimation.type)) && Internal.equals(Long.valueOf(this.delay), Long.valueOf(anchorAnimation.delay)) && Internal.equals(Long.valueOf(this.playProgress), Long.valueOf(anchorAnimation.playProgress))) {
            return true;
        }
        return false;
    }

    public AnchorAnimation(Integer num, Long l, Long l2) {
        this(num, l, l2, ByteString.EMPTY);
    }

    public AnchorAnimation(Integer num, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.delay = l.longValue();
        this.playProgress = l2.longValue();
    }
}
