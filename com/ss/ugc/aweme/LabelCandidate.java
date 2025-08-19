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
public final class LabelCandidate extends Message<LabelCandidate, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("business_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String businessId;

    @SerializedName("dynamic_labels")
    @WireField(adapter = "com.ss.ugc.aweme.DynamicLabelsInfo#ADAPTER", tag = 5)
    public DynamicLabelsInfo dynamicLabels;

    @SerializedName("label_group")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String labelGroup;

    @SerializedName("label_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String labelType;

    @SerializedName("priority")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public long priority;

    @SerializedName("static_label")
    @WireField(adapter = "com.ss.ugc.aweme.StaticLabelInfo#ADAPTER", tag = 4)
    public StaticLabelInfo staticLabel;

    @SerializedName("template_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long templateType;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public int type;
    public static final Parcelable.Creator<LabelCandidate> CREATOR = new C445510HSg(LabelCandidate.class);
    public static final ProtoAdapter<LabelCandidate> ADAPTER = new ProtoAdapter_LabelCandidate();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.businessId);
        parcel.writeLong(this.priority);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.staticLabel, i);
        parcel.writeParcelable(this.dynamicLabels, i);
        parcel.writeString(this.labelGroup);
        parcel.writeString(this.labelType);
        parcel.writeLong(this.templateType);
    }

    public static final class ProtoAdapter_LabelCandidate extends ProtoAdapter<LabelCandidate> {
        public ProtoAdapter_LabelCandidate() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelCandidate.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelCandidate labelCandidate) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, labelCandidate.businessId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Long.valueOf(labelCandidate.priority)) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(labelCandidate.type)) + StaticLabelInfo.ADAPTER.encodedSizeWithTag(4, labelCandidate.staticLabel) + DynamicLabelsInfo.ADAPTER.encodedSizeWithTag(5, labelCandidate.dynamicLabels) + protoAdapter.encodedSizeWithTag(6, labelCandidate.labelGroup) + protoAdapter.encodedSizeWithTag(7, labelCandidate.labelType) + protoAdapter2.encodedSizeWithTag(8, Long.valueOf(labelCandidate.templateType)) + labelCandidate.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelCandidate decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.business_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.priority(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.static_label(StaticLabelInfo.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.dynamic_labels(DynamicLabelsInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.label_group(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.label_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.template_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelCandidate labelCandidate) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, labelCandidate.businessId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, Long.valueOf(labelCandidate.priority));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(labelCandidate.type));
            StaticLabelInfo.ADAPTER.encodeWithTag(protoWriter, 4, labelCandidate.staticLabel);
            DynamicLabelsInfo.ADAPTER.encodeWithTag(protoWriter, 5, labelCandidate.dynamicLabels);
            protoAdapter.encodeWithTag(protoWriter, 6, labelCandidate.labelGroup);
            protoAdapter.encodeWithTag(protoWriter, 7, labelCandidate.labelType);
            protoAdapter2.encodeWithTag(protoWriter, 8, Long.valueOf(labelCandidate.templateType));
            protoWriter.writeBytes(labelCandidate.unknownFields());
        }
    }

    public LabelCandidate() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelCandidate, Builder> {
        public String business_id;
        public DynamicLabelsInfo dynamic_labels;
        public String label_group;
        public String label_type;
        public long priority;
        public StaticLabelInfo static_label;
        public long template_type;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public LabelCandidate build() {
            return new LabelCandidate(this.business_id, Long.valueOf(this.priority), Integer.valueOf(this.type), this.static_label, this.dynamic_labels, this.label_group, this.label_type, Long.valueOf(this.template_type), buildUnknownFields());
        }

        public Builder business_id(String str) {
            this.business_id = str;
            return this;
        }

        public Builder dynamic_labels(DynamicLabelsInfo dynamicLabelsInfo) {
            this.dynamic_labels = dynamicLabelsInfo;
            return this;
        }

        public Builder label_group(String str) {
            this.label_group = str;
            return this;
        }

        public Builder label_type(String str) {
            this.label_type = str;
            return this;
        }

        public Builder static_label(StaticLabelInfo staticLabelInfo) {
            this.static_label = staticLabelInfo;
            return this;
        }

        public Builder priority(Long l) {
            if (l == null) {
                return this;
            }
            this.priority = l.longValue();
            return this;
        }

        public Builder template_type(Long l) {
            if (l == null) {
                return this;
            }
            this.template_type = l.longValue();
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
        builder.business_id = this.businessId;
        builder.priority = this.priority;
        builder.type = this.type;
        builder.static_label = this.staticLabel;
        builder.dynamic_labels = this.dynamicLabels;
        builder.label_group = this.labelGroup;
        builder.label_type = this.labelType;
        builder.template_type = this.templateType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.businessId, Long.valueOf(this.priority), Integer.valueOf(this.type), this.staticLabel, this.dynamicLabels, this.labelGroup, this.labelType, Long.valueOf(this.templateType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.businessId != null) {
            sb.append(", business_id=");
            sb.append(this.businessId);
        }
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", type=");
        sb.append(this.type);
        if (this.staticLabel != null) {
            sb.append(", static_label=");
            sb.append(this.staticLabel);
        }
        if (this.dynamicLabels != null) {
            sb.append(", dynamic_labels=");
            sb.append(this.dynamicLabels);
        }
        if (this.labelGroup != null) {
            sb.append(", label_group=");
            sb.append(this.labelGroup);
        }
        if (this.labelType != null) {
            sb.append(", label_type=");
            sb.append(this.labelType);
        }
        sb.append(", template_type=");
        sb.append(this.templateType);
        sb.replace(0, 2, "LabelCandidate{");
        sb.append('}');
        return sb.toString();
    }

    public LabelCandidate(Parcel parcel) {
        super(parcel);
        this.businessId = parcel.readString();
        this.priority = parcel.readLong();
        this.type = parcel.readInt();
        this.staticLabel = (StaticLabelInfo) parcel.readParcelable(StaticLabelInfo.class.getClassLoader());
        this.dynamicLabels = (DynamicLabelsInfo) parcel.readParcelable(DynamicLabelsInfo.class.getClassLoader());
        this.labelGroup = parcel.readString();
        this.labelType = parcel.readString();
        this.templateType = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelCandidate)) {
            return false;
        }
        LabelCandidate labelCandidate = (LabelCandidate) obj;
        if (unknownFields().equals(labelCandidate.unknownFields()) && Internal.equals(this.businessId, labelCandidate.businessId) && Internal.equals(Long.valueOf(this.priority), Long.valueOf(labelCandidate.priority)) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(labelCandidate.type)) && Internal.equals(this.staticLabel, labelCandidate.staticLabel) && Internal.equals(this.dynamicLabels, labelCandidate.dynamicLabels) && Internal.equals(this.labelGroup, labelCandidate.labelGroup) && Internal.equals(this.labelType, labelCandidate.labelType) && Internal.equals(Long.valueOf(this.templateType), Long.valueOf(labelCandidate.templateType))) {
            return true;
        }
        return false;
    }

    public LabelCandidate(String str, Long l, Integer num, StaticLabelInfo staticLabelInfo, DynamicLabelsInfo dynamicLabelsInfo, String str2, String str3, Long l2) {
        this(str, l, num, staticLabelInfo, dynamicLabelsInfo, str2, str3, l2, ByteString.EMPTY);
    }

    public LabelCandidate(String str, Long l, Integer num, StaticLabelInfo staticLabelInfo, DynamicLabelsInfo dynamicLabelsInfo, String str2, String str3, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.businessId = str;
        this.priority = l.longValue();
        this.type = num.intValue();
        this.staticLabel = staticLabelInfo;
        this.dynamicLabels = dynamicLabelsInfo;
        this.labelGroup = str2;
        this.labelType = str3;
        this.templateType = l2.longValue();
    }
}
