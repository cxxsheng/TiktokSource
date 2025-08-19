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
public final class DislikeEntityStructOpt extends Message<DislikeEntityStructOpt, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("dimension_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int dimensionId;

    @SerializedName("en_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String enName;

    @SerializedName("pre_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String preText;

    @SerializedName("server_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String serverExtra;

    @SerializedName("sub_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String subText;
    public static final Parcelable.Creator<DislikeEntityStructOpt> CREATOR = new C445510HSg(DislikeEntityStructOpt.class);
    public static final ProtoAdapter<DislikeEntityStructOpt> ADAPTER = new ProtoAdapter_DislikeEntityStructOpt();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dimensionId);
        parcel.writeString(this.preText);
        parcel.writeString(this.subText);
        parcel.writeString(this.serverExtra);
        parcel.writeString(this.enName);
    }

    public static final class ProtoAdapter_DislikeEntityStructOpt extends ProtoAdapter<DislikeEntityStructOpt> {
        public ProtoAdapter_DislikeEntityStructOpt() {
            super(FieldEncoding.LENGTH_DELIMITED, DislikeEntityStructOpt.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DislikeEntityStructOpt dislikeEntityStructOpt) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(dislikeEntityStructOpt.dimensionId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, dislikeEntityStructOpt.preText) + protoAdapter.encodedSizeWithTag(3, dislikeEntityStructOpt.subText) + protoAdapter.encodedSizeWithTag(4, dislikeEntityStructOpt.serverExtra) + protoAdapter.encodedSizeWithTag(5, dislikeEntityStructOpt.enName) + dislikeEntityStructOpt.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DislikeEntityStructOpt decode(ProtoReader protoReader) {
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
                                        builder.en_name(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.server_extra(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.sub_text(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.pre_text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.dimension_id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DislikeEntityStructOpt dislikeEntityStructOpt) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(dislikeEntityStructOpt.dimensionId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, dislikeEntityStructOpt.preText);
            protoAdapter.encodeWithTag(protoWriter, 3, dislikeEntityStructOpt.subText);
            protoAdapter.encodeWithTag(protoWriter, 4, dislikeEntityStructOpt.serverExtra);
            protoAdapter.encodeWithTag(protoWriter, 5, dislikeEntityStructOpt.enName);
            protoWriter.writeBytes(dislikeEntityStructOpt.unknownFields());
        }
    }

    public DislikeEntityStructOpt() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DislikeEntityStructOpt, Builder> {
        public int dimension_id;
        public String en_name;
        public String pre_text;
        public String server_extra;
        public String sub_text;

        @Override // com.squareup.wire.Message.Builder
        public DislikeEntityStructOpt build() {
            return new DislikeEntityStructOpt(Integer.valueOf(this.dimension_id), this.pre_text, this.sub_text, this.server_extra, this.en_name, buildUnknownFields());
        }

        public Builder en_name(String str) {
            this.en_name = str;
            return this;
        }

        public Builder pre_text(String str) {
            this.pre_text = str;
            return this;
        }

        public Builder server_extra(String str) {
            this.server_extra = str;
            return this;
        }

        public Builder sub_text(String str) {
            this.sub_text = str;
            return this;
        }

        public Builder dimension_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.dimension_id = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.dimensionId), this.preText, this.subText, this.serverExtra, this.enName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.dimension_id = this.dimensionId;
        builder.pre_text = this.preText;
        builder.sub_text = this.subText;
        builder.server_extra = this.serverExtra;
        builder.en_name = this.enName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", dimension_id=");
        sb.append(this.dimensionId);
        if (this.preText != null) {
            sb.append(", pre_text=");
            sb.append(this.preText);
        }
        if (this.subText != null) {
            sb.append(", sub_text=");
            sb.append(this.subText);
        }
        if (this.serverExtra != null) {
            sb.append(", server_extra=");
            sb.append(this.serverExtra);
        }
        if (this.enName != null) {
            sb.append(", en_name=");
            sb.append(this.enName);
        }
        sb.replace(0, 2, "DislikeEntityStructOpt{");
        sb.append('}');
        return sb.toString();
    }

    public DislikeEntityStructOpt(Parcel parcel) {
        super(parcel);
        this.dimensionId = parcel.readInt();
        this.preText = parcel.readString();
        this.subText = parcel.readString();
        this.serverExtra = parcel.readString();
        this.enName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DislikeEntityStructOpt)) {
            return false;
        }
        DislikeEntityStructOpt dislikeEntityStructOpt = (DislikeEntityStructOpt) obj;
        if (unknownFields().equals(dislikeEntityStructOpt.unknownFields()) && Internal.equals(Integer.valueOf(this.dimensionId), Integer.valueOf(dislikeEntityStructOpt.dimensionId)) && Internal.equals(this.preText, dislikeEntityStructOpt.preText) && Internal.equals(this.subText, dislikeEntityStructOpt.subText) && Internal.equals(this.serverExtra, dislikeEntityStructOpt.serverExtra) && Internal.equals(this.enName, dislikeEntityStructOpt.enName)) {
            return true;
        }
        return false;
    }

    public DislikeEntityStructOpt(Integer num, String str, String str2, String str3, String str4) {
        this(num, str, str2, str3, str4, ByteString.EMPTY);
    }

    public DislikeEntityStructOpt(Integer num, String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.dimensionId = num.intValue();
        this.preText = str;
        this.subText = str2;
        this.serverExtra = str3;
        this.enName = str4;
    }
}
