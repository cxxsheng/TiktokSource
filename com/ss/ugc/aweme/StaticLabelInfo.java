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
public final class StaticLabelInfo extends Message<StaticLabelInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("actions")
    @WireField(adapter = "com.ss.ugc.aweme.LabelAction#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<LabelAction> actions;

    @SerializedName("containers")
    @WireField(adapter = "com.ss.ugc.aweme.LabelContainer#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<LabelContainer> containers;

    @SerializedName("data")
    @WireField(adapter = "com.ss.ugc.aweme.LabelData#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<LabelData> data;

    @SerializedName("data_map")
    @WireField(adapter = "com.ss.ugc.aweme.LabelDataMap#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public List<LabelDataMap> dataMap;

    @SerializedName("external_events")
    @WireField(adapter = "com.ss.ugc.aweme.LabelExternalEvent#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public List<LabelExternalEvent> externalEvents;

    @SerializedName("style")
    @WireField(adapter = "com.ss.ugc.aweme.StaticLabelStyle#ADAPTER", tag = 1)
    public StaticLabelStyle style;

    @SerializedName("tracking_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String trackingInfo;
    public static final Parcelable.Creator<StaticLabelInfo> CREATOR = new C445510HSg(StaticLabelInfo.class);
    public static final ProtoAdapter<StaticLabelInfo> ADAPTER = new ProtoAdapter_StaticLabelInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.style, i);
        parcel.writeTypedList(this.containers);
        parcel.writeTypedList(this.actions);
        parcel.writeTypedList(this.data);
        parcel.writeString(this.trackingInfo);
        parcel.writeTypedList(this.dataMap);
        parcel.writeTypedList(this.externalEvents);
    }

    public static final class ProtoAdapter_StaticLabelInfo extends ProtoAdapter<StaticLabelInfo> {
        public ProtoAdapter_StaticLabelInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, StaticLabelInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(StaticLabelInfo staticLabelInfo) {
            return StaticLabelStyle.ADAPTER.encodedSizeWithTag(1, staticLabelInfo.style) + LabelContainer.ADAPTER.asRepeated().encodedSizeWithTag(2, staticLabelInfo.containers) + LabelAction.ADAPTER.asRepeated().encodedSizeWithTag(3, staticLabelInfo.actions) + LabelData.ADAPTER.asRepeated().encodedSizeWithTag(4, staticLabelInfo.data) + ProtoAdapter.STRING.encodedSizeWithTag(5, staticLabelInfo.trackingInfo) + LabelDataMap.ADAPTER.asRepeated().encodedSizeWithTag(6, staticLabelInfo.dataMap) + LabelExternalEvent.ADAPTER.asRepeated().encodedSizeWithTag(7, staticLabelInfo.externalEvents) + staticLabelInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StaticLabelInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.style(StaticLabelStyle.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.containers.add(LabelContainer.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.actions.add(LabelAction.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.data.add(LabelData.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.tracking_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.data_map.add(LabelDataMap.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.external_events.add(LabelExternalEvent.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, StaticLabelInfo staticLabelInfo) {
            StaticLabelStyle.ADAPTER.encodeWithTag(protoWriter, 1, staticLabelInfo.style);
            LabelContainer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, staticLabelInfo.containers);
            LabelAction.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, staticLabelInfo.actions);
            LabelData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, staticLabelInfo.data);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, staticLabelInfo.trackingInfo);
            LabelDataMap.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, staticLabelInfo.dataMap);
            LabelExternalEvent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, staticLabelInfo.externalEvents);
            protoWriter.writeBytes(staticLabelInfo.unknownFields());
        }
    }

    public StaticLabelInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<StaticLabelInfo, Builder> {
        public StaticLabelStyle style;
        public String tracking_info;
        public List<LabelContainer> containers = Internal.newMutableList();
        public List<LabelAction> actions = Internal.newMutableList();
        public List<LabelData> data = Internal.newMutableList();
        public List<LabelDataMap> data_map = Internal.newMutableList();
        public List<LabelExternalEvent> external_events = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public StaticLabelInfo build() {
            return new StaticLabelInfo(this.style, this.containers, this.actions, this.data, this.tracking_info, this.data_map, this.external_events, buildUnknownFields());
        }

        public Builder style(StaticLabelStyle staticLabelStyle) {
            this.style = staticLabelStyle;
            return this;
        }

        public Builder tracking_info(String str) {
            this.tracking_info = str;
            return this;
        }

        public Builder actions(List<LabelAction> list) {
            Internal.checkElementsNotNull(list);
            this.actions = list;
            return this;
        }

        public Builder containers(List<LabelContainer> list) {
            Internal.checkElementsNotNull(list);
            this.containers = list;
            return this;
        }

        public Builder data(List<LabelData> list) {
            Internal.checkElementsNotNull(list);
            this.data = list;
            return this;
        }

        public Builder data_map(List<LabelDataMap> list) {
            Internal.checkElementsNotNull(list);
            this.data_map = list;
            return this;
        }

        public Builder external_events(List<LabelExternalEvent> list) {
            Internal.checkElementsNotNull(list);
            this.external_events = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.style, this.containers, this.actions, this.data, this.trackingInfo, this.dataMap, this.externalEvents);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.style = this.style;
        builder.containers = Internal.copyOf("containers", this.containers);
        builder.actions = Internal.copyOf("actions", this.actions);
        builder.data = Internal.copyOf("data", this.data);
        builder.tracking_info = this.trackingInfo;
        builder.data_map = Internal.copyOf("dataMap", this.dataMap);
        builder.external_events = Internal.copyOf("externalEvents", this.externalEvents);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.style != null) {
            sb.append(", style=");
            sb.append(this.style);
        }
        List<LabelContainer> list = this.containers;
        if (list != null && !list.isEmpty()) {
            sb.append(", containers=");
            sb.append(this.containers);
        }
        List<LabelAction> list2 = this.actions;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", actions=");
            sb.append(this.actions);
        }
        List<LabelData> list3 = this.data;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", data=");
            sb.append(this.data);
        }
        if (this.trackingInfo != null) {
            sb.append(", tracking_info=");
            sb.append(this.trackingInfo);
        }
        List<LabelDataMap> list4 = this.dataMap;
        if (list4 != null && !list4.isEmpty()) {
            sb.append(", data_map=");
            sb.append(this.dataMap);
        }
        List<LabelExternalEvent> list5 = this.externalEvents;
        if (list5 != null && !list5.isEmpty()) {
            sb.append(", external_events=");
            sb.append(this.externalEvents);
        }
        sb.replace(0, 2, "StaticLabelInfo{");
        sb.append('}');
        return sb.toString();
    }

    public StaticLabelInfo(Parcel parcel) {
        super(parcel);
        this.style = (StaticLabelStyle) parcel.readParcelable(StaticLabelStyle.class.getClassLoader());
        this.containers = parcel.createTypedArrayList(LabelContainer.CREATOR);
        this.actions = parcel.createTypedArrayList(LabelAction.CREATOR);
        this.data = parcel.createTypedArrayList(LabelData.CREATOR);
        this.trackingInfo = parcel.readString();
        this.dataMap = parcel.createTypedArrayList(LabelDataMap.CREATOR);
        this.externalEvents = parcel.createTypedArrayList(LabelExternalEvent.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticLabelInfo)) {
            return false;
        }
        StaticLabelInfo staticLabelInfo = (StaticLabelInfo) obj;
        if (unknownFields().equals(staticLabelInfo.unknownFields()) && Internal.equals(this.style, staticLabelInfo.style) && Internal.equals(this.containers, staticLabelInfo.containers) && Internal.equals(this.actions, staticLabelInfo.actions) && Internal.equals(this.data, staticLabelInfo.data) && Internal.equals(this.trackingInfo, staticLabelInfo.trackingInfo) && Internal.equals(this.dataMap, staticLabelInfo.dataMap) && Internal.equals(this.externalEvents, staticLabelInfo.externalEvents)) {
            return true;
        }
        return false;
    }

    public StaticLabelInfo(StaticLabelStyle staticLabelStyle, List<LabelContainer> list, List<LabelAction> list2, List<LabelData> list3, String str, List<LabelDataMap> list4, List<LabelExternalEvent> list5) {
        this(staticLabelStyle, list, list2, list3, str, list4, list5, ByteString.EMPTY);
    }

    public StaticLabelInfo(StaticLabelStyle staticLabelStyle, List<LabelContainer> list, List<LabelAction> list2, List<LabelData> list3, String str, List<LabelDataMap> list4, List<LabelExternalEvent> list5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = staticLabelStyle;
        this.containers = Internal.immutableCopyOf("containers", list);
        this.actions = Internal.immutableCopyOf("actions", list2);
        this.data = Internal.immutableCopyOf("data", list3);
        this.trackingInfo = str;
        this.dataMap = Internal.immutableCopyOf("dataMap", list4);
        this.externalEvents = Internal.immutableCopyOf("externalEvents", list5);
    }
}
