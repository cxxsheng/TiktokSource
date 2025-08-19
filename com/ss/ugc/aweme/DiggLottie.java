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
public final class DiggLottie extends Message<DiggLottie, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("can_bomb")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int canBomb;

    @SerializedName("lottie_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String lottieId;
    public static final Parcelable.Creator<DiggLottie> CREATOR = new C445510HSg(DiggLottie.class);
    public static final ProtoAdapter<DiggLottie> ADAPTER = new ProtoAdapter_DiggLottie();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.lottieId);
        parcel.writeInt(this.canBomb);
    }

    public static final class ProtoAdapter_DiggLottie extends ProtoAdapter<DiggLottie> {
        public ProtoAdapter_DiggLottie() {
            super(FieldEncoding.LENGTH_DELIMITED, DiggLottie.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DiggLottie diggLottie) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, diggLottie.lottieId) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(diggLottie.canBomb)) + diggLottie.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DiggLottie decode(ProtoReader protoReader) {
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
                            builder.can_bomb(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.lottie_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DiggLottie diggLottie) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, diggLottie.lottieId);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(diggLottie.canBomb));
            protoWriter.writeBytes(diggLottie.unknownFields());
        }
    }

    public DiggLottie() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DiggLottie, Builder> {
        public int can_bomb;
        public String lottie_id;

        @Override // com.squareup.wire.Message.Builder
        public DiggLottie build() {
            return new DiggLottie(this.lottie_id, Integer.valueOf(this.can_bomb), buildUnknownFields());
        }

        public Builder lottie_id(String str) {
            this.lottie_id = str;
            return this;
        }

        public Builder can_bomb(Integer num) {
            if (num == null) {
                return this;
            }
            this.can_bomb = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.lottie_id = this.lottieId;
        builder.can_bomb = this.canBomb;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.lottieId, Integer.valueOf(this.canBomb));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.lottieId != null) {
            sb.append(", lottie_id=");
            sb.append(this.lottieId);
        }
        sb.append(", can_bomb=");
        sb.append(this.canBomb);
        sb.replace(0, 2, "DiggLottie{");
        sb.append('}');
        return sb.toString();
    }

    public DiggLottie(Parcel parcel) {
        super(parcel);
        this.lottieId = parcel.readString();
        this.canBomb = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiggLottie)) {
            return false;
        }
        DiggLottie diggLottie = (DiggLottie) obj;
        if (unknownFields().equals(diggLottie.unknownFields()) && Internal.equals(this.lottieId, diggLottie.lottieId) && Internal.equals(Integer.valueOf(this.canBomb), Integer.valueOf(diggLottie.canBomb))) {
            return true;
        }
        return false;
    }

    public DiggLottie(String str, Integer num) {
        this(str, num, ByteString.EMPTY);
    }

    public DiggLottie(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.lottieId = str;
        this.canBomb = num.intValue();
    }
}
