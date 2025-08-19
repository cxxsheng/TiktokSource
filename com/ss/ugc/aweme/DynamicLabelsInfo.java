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
public final class DynamicLabelsInfo extends Message<DynamicLabelsInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("config")
    @WireField(adapter = "com.ss.ugc.aweme.AnimationConfig#ADAPTER", tag = 2)
    public AnimationConfig config;

    @SerializedName("labels")
    @WireField(adapter = "com.ss.ugc.aweme.StaticLabelInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<StaticLabelInfo> labels;
    public static final Parcelable.Creator<DynamicLabelsInfo> CREATOR = new C445510HSg(DynamicLabelsInfo.class);
    public static final ProtoAdapter<DynamicLabelsInfo> ADAPTER = new ProtoAdapter_DynamicLabelsInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.labels);
        parcel.writeParcelable(this.config, i);
    }

    public static final class ProtoAdapter_DynamicLabelsInfo extends ProtoAdapter<DynamicLabelsInfo> {
        public ProtoAdapter_DynamicLabelsInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, DynamicLabelsInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DynamicLabelsInfo dynamicLabelsInfo) {
            return StaticLabelInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, dynamicLabelsInfo.labels) + AnimationConfig.ADAPTER.encodedSizeWithTag(2, dynamicLabelsInfo.config) + dynamicLabelsInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DynamicLabelsInfo decode(ProtoReader protoReader) {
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
                            builder.config(AnimationConfig.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.labels.add(StaticLabelInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DynamicLabelsInfo dynamicLabelsInfo) {
            StaticLabelInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dynamicLabelsInfo.labels);
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 2, dynamicLabelsInfo.config);
            protoWriter.writeBytes(dynamicLabelsInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DynamicLabelsInfo, Builder> {
        public AnimationConfig config;
        public List<StaticLabelInfo> labels = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public DynamicLabelsInfo build() {
            return new DynamicLabelsInfo(this.labels, this.config, buildUnknownFields());
        }

        public Builder config(AnimationConfig animationConfig) {
            this.config = animationConfig;
            return this;
        }

        public Builder labels(List<StaticLabelInfo> list) {
            Internal.checkElementsNotNull(list);
            this.labels = list;
            return this;
        }
    }

    public DynamicLabelsInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.labels = Internal.copyOf("labels", this.labels);
        builder.config = this.config;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.labels, this.config);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<StaticLabelInfo> list = this.labels;
        if (list != null && !list.isEmpty()) {
            sb.append(", labels=");
            sb.append(this.labels);
        }
        if (this.config != null) {
            sb.append(", config=");
            sb.append(this.config);
        }
        sb.replace(0, 2, "DynamicLabelsInfo{");
        sb.append('}');
        return sb.toString();
    }

    public DynamicLabelsInfo(Parcel parcel) {
        super(parcel);
        this.labels = parcel.createTypedArrayList(StaticLabelInfo.CREATOR);
        this.config = (AnimationConfig) parcel.readParcelable(AnimationConfig.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicLabelsInfo)) {
            return false;
        }
        DynamicLabelsInfo dynamicLabelsInfo = (DynamicLabelsInfo) obj;
        if (unknownFields().equals(dynamicLabelsInfo.unknownFields()) && Internal.equals(this.labels, dynamicLabelsInfo.labels) && Internal.equals(this.config, dynamicLabelsInfo.config)) {
            return true;
        }
        return false;
    }

    public DynamicLabelsInfo(List<StaticLabelInfo> list, AnimationConfig animationConfig) {
        this(list, animationConfig, ByteString.EMPTY);
    }

    public DynamicLabelsInfo(List<StaticLabelInfo> list, AnimationConfig animationConfig, ByteString byteString) {
        super(ADAPTER, byteString);
        this.labels = Internal.immutableCopyOf("labels", list);
        this.config = animationConfig;
    }
}
