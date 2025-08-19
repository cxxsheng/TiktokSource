package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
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
public final class PoiDcardStruct extends Message<PoiDcardStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("common_biz_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String commonBizData;

    @SerializedName("control_struct")
    @WireField(adapter = "com.ss.ugc.aweme.PoiDcardControlStruct#ADAPTER", tag = 4)
    public PoiDcardControlStruct controlStruct;

    @SerializedName("dcard_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String dcardId;

    @SerializedName("event_track")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String eventTrack;

    @SerializedName("layers")
    @WireField(adapter = "com.ss.ugc.aweme.PoiDcardLayer#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<PoiDcardLayer> layers;

    @SerializedName(Scene.SCENE_SERVICE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String scene;

    @SerializedName("sub_card_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String subCardType;
    public static final Parcelable.Creator<PoiDcardStruct> CREATOR = new C445510HSg(PoiDcardStruct.class);
    public static final ProtoAdapter<PoiDcardStruct> ADAPTER = new ProtoAdapter_PoiDcardStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.scene);
        parcel.writeTypedList(this.layers);
        parcel.writeString(this.commonBizData);
        parcel.writeParcelable(this.controlStruct, i);
        parcel.writeString(this.dcardId);
        parcel.writeString(this.subCardType);
        parcel.writeString(this.eventTrack);
    }

    public static final class ProtoAdapter_PoiDcardStruct extends ProtoAdapter<PoiDcardStruct> {
        public ProtoAdapter_PoiDcardStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiDcardStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiDcardStruct poiDcardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, poiDcardStruct.scene) + PoiDcardLayer.ADAPTER.asRepeated().encodedSizeWithTag(2, poiDcardStruct.layers) + protoAdapter.encodedSizeWithTag(3, poiDcardStruct.commonBizData) + PoiDcardControlStruct.ADAPTER.encodedSizeWithTag(4, poiDcardStruct.controlStruct) + protoAdapter.encodedSizeWithTag(5, poiDcardStruct.dcardId) + protoAdapter.encodedSizeWithTag(6, poiDcardStruct.subCardType) + protoAdapter.encodedSizeWithTag(7, poiDcardStruct.eventTrack) + poiDcardStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiDcardStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.scene(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.layers.add(PoiDcardLayer.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.common_biz_data(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.control_struct(PoiDcardControlStruct.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.dcard_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.sub_card_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.event_track(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PoiDcardStruct poiDcardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, poiDcardStruct.scene);
            PoiDcardLayer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, poiDcardStruct.layers);
            protoAdapter.encodeWithTag(protoWriter, 3, poiDcardStruct.commonBizData);
            PoiDcardControlStruct.ADAPTER.encodeWithTag(protoWriter, 4, poiDcardStruct.controlStruct);
            protoAdapter.encodeWithTag(protoWriter, 5, poiDcardStruct.dcardId);
            protoAdapter.encodeWithTag(protoWriter, 6, poiDcardStruct.subCardType);
            protoAdapter.encodeWithTag(protoWriter, 7, poiDcardStruct.eventTrack);
            protoWriter.writeBytes(poiDcardStruct.unknownFields());
        }
    }

    public PoiDcardStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PoiDcardStruct, Builder> {
        public String common_biz_data;
        public PoiDcardControlStruct control_struct;
        public String dcard_id;
        public String event_track;
        public List<PoiDcardLayer> layers = Internal.newMutableList();
        public String scene;
        public String sub_card_type;

        @Override // com.squareup.wire.Message.Builder
        public PoiDcardStruct build() {
            return new PoiDcardStruct(this.scene, this.layers, this.common_biz_data, this.control_struct, this.dcard_id, this.sub_card_type, this.event_track, buildUnknownFields());
        }

        public Builder common_biz_data(String str) {
            this.common_biz_data = str;
            return this;
        }

        public Builder control_struct(PoiDcardControlStruct poiDcardControlStruct) {
            this.control_struct = poiDcardControlStruct;
            return this;
        }

        public Builder dcard_id(String str) {
            this.dcard_id = str;
            return this;
        }

        public Builder event_track(String str) {
            this.event_track = str;
            return this;
        }

        public Builder scene(String str) {
            this.scene = str;
            return this;
        }

        public Builder sub_card_type(String str) {
            this.sub_card_type = str;
            return this;
        }

        public Builder layers(List<PoiDcardLayer> list) {
            Internal.checkElementsNotNull(list);
            this.layers = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.scene, this.layers, this.commonBizData, this.controlStruct, this.dcardId, this.subCardType, this.eventTrack);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.scene = this.scene;
        builder.layers = Internal.copyOf("layers", this.layers);
        builder.common_biz_data = this.commonBizData;
        builder.control_struct = this.controlStruct;
        builder.dcard_id = this.dcardId;
        builder.sub_card_type = this.subCardType;
        builder.event_track = this.eventTrack;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.scene != null) {
            sb.append(", scene=");
            sb.append(this.scene);
        }
        List<PoiDcardLayer> list = this.layers;
        if (list != null && !list.isEmpty()) {
            sb.append(", layers=");
            sb.append(this.layers);
        }
        if (this.commonBizData != null) {
            sb.append(", common_biz_data=");
            sb.append(this.commonBizData);
        }
        if (this.controlStruct != null) {
            sb.append(", control_struct=");
            sb.append(this.controlStruct);
        }
        if (this.dcardId != null) {
            sb.append(", dcard_id=");
            sb.append(this.dcardId);
        }
        if (this.subCardType != null) {
            sb.append(", sub_card_type=");
            sb.append(this.subCardType);
        }
        if (this.eventTrack != null) {
            sb.append(", event_track=");
            sb.append(this.eventTrack);
        }
        sb.replace(0, 2, "PoiDcardStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiDcardStruct(Parcel parcel) {
        super(parcel);
        this.scene = parcel.readString();
        this.layers = parcel.createTypedArrayList(PoiDcardLayer.CREATOR);
        this.commonBizData = parcel.readString();
        this.controlStruct = (PoiDcardControlStruct) parcel.readParcelable(PoiDcardControlStruct.class.getClassLoader());
        this.dcardId = parcel.readString();
        this.subCardType = parcel.readString();
        this.eventTrack = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiDcardStruct)) {
            return false;
        }
        PoiDcardStruct poiDcardStruct = (PoiDcardStruct) obj;
        if (unknownFields().equals(poiDcardStruct.unknownFields()) && Internal.equals(this.scene, poiDcardStruct.scene) && Internal.equals(this.layers, poiDcardStruct.layers) && Internal.equals(this.commonBizData, poiDcardStruct.commonBizData) && Internal.equals(this.controlStruct, poiDcardStruct.controlStruct) && Internal.equals(this.dcardId, poiDcardStruct.dcardId) && Internal.equals(this.subCardType, poiDcardStruct.subCardType) && Internal.equals(this.eventTrack, poiDcardStruct.eventTrack)) {
            return true;
        }
        return false;
    }

    public PoiDcardStruct(String str, List<PoiDcardLayer> list, String str2, PoiDcardControlStruct poiDcardControlStruct, String str3, String str4, String str5) {
        this(str, list, str2, poiDcardControlStruct, str3, str4, str5, ByteString.EMPTY);
    }

    public PoiDcardStruct(String str, List<PoiDcardLayer> list, String str2, PoiDcardControlStruct poiDcardControlStruct, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.scene = str;
        this.layers = Internal.immutableCopyOf("layers", list);
        this.commonBizData = str2;
        this.controlStruct = poiDcardControlStruct;
        this.dcardId = str3;
        this.subCardType = str4;
        this.eventTrack = str5;
    }
}
