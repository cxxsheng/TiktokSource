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
public final class AnchorDisplayStrategy extends Message<AnchorDisplayStrategy, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc_suffix_strategy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int descSuffixStrategy;

    @SerializedName("display_control_info")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorDisplayControl#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<AnchorDisplayControl> displayControlInfo;
    public static final Parcelable.Creator<AnchorDisplayStrategy> CREATOR = new C445510HSg(AnchorDisplayStrategy.class);
    public static final ProtoAdapter<AnchorDisplayStrategy> ADAPTER = new ProtoAdapter_AnchorDisplayStrategy();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.descSuffixStrategy);
        parcel.writeTypedList(this.displayControlInfo);
    }

    public static final class ProtoAdapter_AnchorDisplayStrategy extends ProtoAdapter<AnchorDisplayStrategy> {
        public ProtoAdapter_AnchorDisplayStrategy() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorDisplayStrategy.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorDisplayStrategy anchorDisplayStrategy) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(anchorDisplayStrategy.descSuffixStrategy)) + AnchorDisplayControl.ADAPTER.asRepeated().encodedSizeWithTag(2, anchorDisplayStrategy.displayControlInfo) + anchorDisplayStrategy.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorDisplayStrategy decode(ProtoReader protoReader) {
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
                            builder.display_control_info.add(AnchorDisplayControl.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.desc_suffix_strategy(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorDisplayStrategy anchorDisplayStrategy) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(anchorDisplayStrategy.descSuffixStrategy));
            AnchorDisplayControl.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, anchorDisplayStrategy.displayControlInfo);
            protoWriter.writeBytes(anchorDisplayStrategy.unknownFields());
        }
    }

    public AnchorDisplayStrategy() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorDisplayStrategy, Builder> {
        public int desc_suffix_strategy;
        public List<AnchorDisplayControl> display_control_info = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public AnchorDisplayStrategy build() {
            return new AnchorDisplayStrategy(Integer.valueOf(this.desc_suffix_strategy), this.display_control_info, buildUnknownFields());
        }

        public Builder display_control_info(List<AnchorDisplayControl> list) {
            Internal.checkElementsNotNull(list);
            this.display_control_info = list;
            return this;
        }

        public Builder desc_suffix_strategy(Integer num) {
            if (num == null) {
                return this;
            }
            this.desc_suffix_strategy = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.desc_suffix_strategy = this.descSuffixStrategy;
        builder.display_control_info = Internal.copyOf("displayControlInfo", this.displayControlInfo);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.descSuffixStrategy), this.displayControlInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", desc_suffix_strategy=");
        sb.append(this.descSuffixStrategy);
        List<AnchorDisplayControl> list = this.displayControlInfo;
        if (list != null && !list.isEmpty()) {
            sb.append(", display_control_info=");
            sb.append(this.displayControlInfo);
        }
        sb.replace(0, 2, "AnchorDisplayStrategy{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorDisplayStrategy(Parcel parcel) {
        super(parcel);
        this.descSuffixStrategy = parcel.readInt();
        this.displayControlInfo = parcel.createTypedArrayList(AnchorDisplayControl.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorDisplayStrategy)) {
            return false;
        }
        AnchorDisplayStrategy anchorDisplayStrategy = (AnchorDisplayStrategy) obj;
        if (unknownFields().equals(anchorDisplayStrategy.unknownFields()) && Internal.equals(Integer.valueOf(this.descSuffixStrategy), Integer.valueOf(anchorDisplayStrategy.descSuffixStrategy)) && Internal.equals(this.displayControlInfo, anchorDisplayStrategy.displayControlInfo)) {
            return true;
        }
        return false;
    }

    public AnchorDisplayStrategy(Integer num, List<AnchorDisplayControl> list) {
        this(num, list, ByteString.EMPTY);
    }

    public AnchorDisplayStrategy(Integer num, List<AnchorDisplayControl> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.descSuffixStrategy = num.intValue();
        this.displayControlInfo = Internal.immutableCopyOf("displayControlInfo", list);
    }
}
