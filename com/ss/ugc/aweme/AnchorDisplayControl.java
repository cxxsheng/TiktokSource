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
public final class AnchorDisplayControl extends Message<AnchorDisplayControl, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("module_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int moduleType;

    @SerializedName("strategy_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int strategyType;

    @SerializedName("value")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String value;
    public static final Parcelable.Creator<AnchorDisplayControl> CREATOR = new C445510HSg(AnchorDisplayControl.class);
    public static final ProtoAdapter<AnchorDisplayControl> ADAPTER = new ProtoAdapter_AnchorDisplayControl();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.moduleType);
        parcel.writeInt(this.strategyType);
        parcel.writeString(this.value);
    }

    public static final class ProtoAdapter_AnchorDisplayControl extends ProtoAdapter<AnchorDisplayControl> {
        public ProtoAdapter_AnchorDisplayControl() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorDisplayControl.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorDisplayControl anchorDisplayControl) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(anchorDisplayControl.moduleType)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(anchorDisplayControl.strategyType)) + ProtoAdapter.STRING.encodedSizeWithTag(3, anchorDisplayControl.value) + anchorDisplayControl.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorDisplayControl decode(ProtoReader protoReader) {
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
                                builder.value(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.strategy_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.module_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorDisplayControl anchorDisplayControl) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(anchorDisplayControl.moduleType));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(anchorDisplayControl.strategyType));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, anchorDisplayControl.value);
            protoWriter.writeBytes(anchorDisplayControl.unknownFields());
        }
    }

    public AnchorDisplayControl() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorDisplayControl, Builder> {
        public int module_type;
        public int strategy_type;
        public String value;

        @Override // com.squareup.wire.Message.Builder
        public AnchorDisplayControl build() {
            return new AnchorDisplayControl(Integer.valueOf(this.module_type), Integer.valueOf(this.strategy_type), this.value, buildUnknownFields());
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }

        public Builder module_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.module_type = num.intValue();
            return this;
        }

        public Builder strategy_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.strategy_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.module_type = this.moduleType;
        builder.strategy_type = this.strategyType;
        builder.value = this.value;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.moduleType), Integer.valueOf(this.strategyType), this.value);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", module_type=");
        sb.append(this.moduleType);
        sb.append(", strategy_type=");
        sb.append(this.strategyType);
        if (this.value != null) {
            sb.append(", value=");
            sb.append(this.value);
        }
        sb.replace(0, 2, "AnchorDisplayControl{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorDisplayControl(Parcel parcel) {
        super(parcel);
        this.moduleType = parcel.readInt();
        this.strategyType = parcel.readInt();
        this.value = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorDisplayControl)) {
            return false;
        }
        AnchorDisplayControl anchorDisplayControl = (AnchorDisplayControl) obj;
        if (unknownFields().equals(anchorDisplayControl.unknownFields()) && Internal.equals(Integer.valueOf(this.moduleType), Integer.valueOf(anchorDisplayControl.moduleType)) && Internal.equals(Integer.valueOf(this.strategyType), Integer.valueOf(anchorDisplayControl.strategyType)) && Internal.equals(this.value, anchorDisplayControl.value)) {
            return true;
        }
        return false;
    }

    public AnchorDisplayControl(Integer num, Integer num2, String str) {
        this(num, num2, str, ByteString.EMPTY);
    }

    public AnchorDisplayControl(Integer num, Integer num2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.moduleType = num.intValue();
        this.strategyType = num2.intValue();
        this.value = str;
    }
}
