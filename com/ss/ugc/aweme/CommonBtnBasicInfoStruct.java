package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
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
public final class CommonBtnBasicInfoStruct extends Message<CommonBtnBasicInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("btn_datas")
    @WireField(adapter = "com.ss.ugc.aweme.BtnData#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public List<BtnData> btnDatas;

    @SerializedName("btn_group")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_BRAKE)
    public String btnGroup;

    @SerializedName("btn_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String btnName;

    @SerializedName("btn_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String btnType;

    @SerializedName("btn_ui_style")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public int btnUiStyle;

    @SerializedName("buttons")
    @WireField(adapter = "com.ss.ugc.aweme.BtnUnit#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public List<BtnUnit> buttons;

    @SerializedName("exemptions")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public List<Integer> exemptions;

    @SerializedName("exit_experiment_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_GAS)
    public String exitExperimentKey;

    @SerializedName("freq_experiment_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public String freqExperimentKey;

    @SerializedName("tracer_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String tracerInfo;

    @SerializedName("trigger_strategy")
    @WireField(adapter = "com.ss.ugc.aweme.BtnTriggerStrategy#ADAPTER", tag = 20)
    public BtnTriggerStrategy triggerStrategy;
    public static final Parcelable.Creator<CommonBtnBasicInfoStruct> CREATOR = new C445510HSg(CommonBtnBasicInfoStruct.class);
    public static final ProtoAdapter<CommonBtnBasicInfoStruct> ADAPTER = new ProtoAdapter_CommonBtnBasicInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.btnName);
        parcel.writeList(this.exemptions);
        parcel.writeString(this.btnType);
        parcel.writeInt(this.btnUiStyle);
        parcel.writeTypedList(this.buttons);
        parcel.writeTypedList(this.btnDatas);
        parcel.writeString(this.tracerInfo);
        parcel.writeParcelable(this.triggerStrategy, i);
        parcel.writeString(this.freqExperimentKey);
        parcel.writeString(this.exitExperimentKey);
        parcel.writeString(this.btnGroup);
    }

    public static final class ProtoAdapter_CommonBtnBasicInfoStruct extends ProtoAdapter<CommonBtnBasicInfoStruct> {
        public ProtoAdapter_CommonBtnBasicInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonBtnBasicInfoStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommonBtnBasicInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    switch (iNextTag) {
                                        case 10:
                                            builder.buttons.add(BtnUnit.ADAPTER.decode(protoReader));
                                            break;
                                        case 11:
                                            builder.btn_datas.add(BtnData.ADAPTER.decode(protoReader));
                                            break;
                                        case 12:
                                            builder.tracer_info(ProtoAdapter.STRING.decode(protoReader));
                                            break;
                                        default:
                                            switch (iNextTag) {
                                                case 20:
                                                    builder.trigger_strategy(BtnTriggerStrategy.ADAPTER.decode(protoReader));
                                                    break;
                                                case 21:
                                                    builder.freq_experiment_key(ProtoAdapter.STRING.decode(protoReader));
                                                    break;
                                                case MotionEventCompat.AXIS_GAS /* 22 */:
                                                    builder.exit_experiment_key(ProtoAdapter.STRING.decode(protoReader));
                                                    break;
                                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                    builder.btn_group(ProtoAdapter.STRING.decode(protoReader));
                                                    break;
                                                default:
                                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                                    break;
                                            }
                                    }
                                } else {
                                    builder.btn_ui_style(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.btn_type(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.exemptions.add(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.btn_name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommonBtnBasicInfoStruct commonBtnBasicInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, commonBtnBasicInfoStruct.btnName);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.asRepeated().encodedSizeWithTag(2, commonBtnBasicInfoStruct.exemptions) + protoAdapter.encodedSizeWithTag(3, commonBtnBasicInfoStruct.btnType) + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(commonBtnBasicInfoStruct.btnUiStyle)) + BtnUnit.ADAPTER.asRepeated().encodedSizeWithTag(10, commonBtnBasicInfoStruct.buttons) + BtnData.ADAPTER.asRepeated().encodedSizeWithTag(11, commonBtnBasicInfoStruct.btnDatas) + protoAdapter.encodedSizeWithTag(12, commonBtnBasicInfoStruct.tracerInfo) + BtnTriggerStrategy.ADAPTER.encodedSizeWithTag(20, commonBtnBasicInfoStruct.triggerStrategy) + protoAdapter.encodedSizeWithTag(21, commonBtnBasicInfoStruct.freqExperimentKey) + protoAdapter.encodedSizeWithTag(22, commonBtnBasicInfoStruct.exitExperimentKey) + protoAdapter.encodedSizeWithTag(23, commonBtnBasicInfoStruct.btnGroup) + commonBtnBasicInfoStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommonBtnBasicInfoStruct commonBtnBasicInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, commonBtnBasicInfoStruct.btnName);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 2, commonBtnBasicInfoStruct.exemptions);
            protoAdapter.encodeWithTag(protoWriter, 3, commonBtnBasicInfoStruct.btnType);
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(commonBtnBasicInfoStruct.btnUiStyle));
            BtnUnit.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, commonBtnBasicInfoStruct.buttons);
            BtnData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, commonBtnBasicInfoStruct.btnDatas);
            protoAdapter.encodeWithTag(protoWriter, 12, commonBtnBasicInfoStruct.tracerInfo);
            BtnTriggerStrategy.ADAPTER.encodeWithTag(protoWriter, 20, commonBtnBasicInfoStruct.triggerStrategy);
            protoAdapter.encodeWithTag(protoWriter, 21, commonBtnBasicInfoStruct.freqExperimentKey);
            protoAdapter.encodeWithTag(protoWriter, 22, commonBtnBasicInfoStruct.exitExperimentKey);
            protoAdapter.encodeWithTag(protoWriter, 23, commonBtnBasicInfoStruct.btnGroup);
            protoWriter.writeBytes(commonBtnBasicInfoStruct.unknownFields());
        }
    }

    public CommonBtnBasicInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommonBtnBasicInfoStruct, Builder> {
        public String btn_group;
        public String btn_name;
        public String btn_type;
        public int btn_ui_style;
        public String exit_experiment_key;
        public String freq_experiment_key;
        public String tracer_info;
        public BtnTriggerStrategy trigger_strategy;
        public List<Integer> exemptions = Internal.newMutableList();
        public List<BtnUnit> buttons = Internal.newMutableList();
        public List<BtnData> btn_datas = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CommonBtnBasicInfoStruct build() {
            return new CommonBtnBasicInfoStruct(this.btn_name, this.exemptions, this.btn_type, Integer.valueOf(this.btn_ui_style), this.buttons, this.btn_datas, this.tracer_info, this.trigger_strategy, this.freq_experiment_key, this.exit_experiment_key, this.btn_group, buildUnknownFields());
        }

        public Builder btn_group(String str) {
            this.btn_group = str;
            return this;
        }

        public Builder btn_name(String str) {
            this.btn_name = str;
            return this;
        }

        public Builder btn_type(String str) {
            this.btn_type = str;
            return this;
        }

        public Builder exit_experiment_key(String str) {
            this.exit_experiment_key = str;
            return this;
        }

        public Builder freq_experiment_key(String str) {
            this.freq_experiment_key = str;
            return this;
        }

        public Builder tracer_info(String str) {
            this.tracer_info = str;
            return this;
        }

        public Builder trigger_strategy(BtnTriggerStrategy btnTriggerStrategy) {
            this.trigger_strategy = btnTriggerStrategy;
            return this;
        }

        public Builder btn_datas(List<BtnData> list) {
            Internal.checkElementsNotNull(list);
            this.btn_datas = list;
            return this;
        }

        public Builder buttons(List<BtnUnit> list) {
            Internal.checkElementsNotNull(list);
            this.buttons = list;
            return this;
        }

        public Builder exemptions(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.exemptions = list;
            return this;
        }

        public Builder btn_ui_style(Integer num) {
            if (num == null) {
                return this;
            }
            this.btn_ui_style = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.btnName, this.exemptions, this.btnType, Integer.valueOf(this.btnUiStyle), this.buttons, this.btnDatas, this.tracerInfo, this.triggerStrategy, this.freqExperimentKey, this.exitExperimentKey, this.btnGroup);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.btn_name = this.btnName;
        builder.exemptions = Internal.copyOf("exemptions", this.exemptions);
        builder.btn_type = this.btnType;
        builder.btn_ui_style = this.btnUiStyle;
        builder.buttons = Internal.copyOf("buttons", this.buttons);
        builder.btn_datas = Internal.copyOf("btnDatas", this.btnDatas);
        builder.tracer_info = this.tracerInfo;
        builder.trigger_strategy = this.triggerStrategy;
        builder.freq_experiment_key = this.freqExperimentKey;
        builder.exit_experiment_key = this.exitExperimentKey;
        builder.btn_group = this.btnGroup;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.btnName != null) {
            sb.append(", btn_name=");
            sb.append(this.btnName);
        }
        List<Integer> list = this.exemptions;
        if (list != null && !list.isEmpty()) {
            sb.append(", exemptions=");
            sb.append(this.exemptions);
        }
        if (this.btnType != null) {
            sb.append(", btn_type=");
            sb.append(this.btnType);
        }
        sb.append(", btn_ui_style=");
        sb.append(this.btnUiStyle);
        List<BtnUnit> list2 = this.buttons;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", buttons=");
            sb.append(this.buttons);
        }
        List<BtnData> list3 = this.btnDatas;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", btn_datas=");
            sb.append(this.btnDatas);
        }
        if (this.tracerInfo != null) {
            sb.append(", tracer_info=");
            sb.append(this.tracerInfo);
        }
        if (this.triggerStrategy != null) {
            sb.append(", trigger_strategy=");
            sb.append(this.triggerStrategy);
        }
        if (this.freqExperimentKey != null) {
            sb.append(", freq_experiment_key=");
            sb.append(this.freqExperimentKey);
        }
        if (this.exitExperimentKey != null) {
            sb.append(", exit_experiment_key=");
            sb.append(this.exitExperimentKey);
        }
        if (this.btnGroup != null) {
            sb.append(", btn_group=");
            sb.append(this.btnGroup);
        }
        sb.replace(0, 2, "CommonBtnBasicInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommonBtnBasicInfoStruct(Parcel parcel) {
        super(parcel);
        this.btnName = parcel.readString();
        this.exemptions = parcel.readArrayList(CommonBtnBasicInfoStruct.class.getClassLoader());
        this.btnType = parcel.readString();
        this.btnUiStyle = parcel.readInt();
        this.buttons = parcel.createTypedArrayList(BtnUnit.CREATOR);
        this.btnDatas = parcel.createTypedArrayList(BtnData.CREATOR);
        this.tracerInfo = parcel.readString();
        this.triggerStrategy = (BtnTriggerStrategy) parcel.readParcelable(BtnTriggerStrategy.class.getClassLoader());
        this.freqExperimentKey = parcel.readString();
        this.exitExperimentKey = parcel.readString();
        this.btnGroup = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonBtnBasicInfoStruct)) {
            return false;
        }
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = (CommonBtnBasicInfoStruct) obj;
        if (unknownFields().equals(commonBtnBasicInfoStruct.unknownFields()) && Internal.equals(this.btnName, commonBtnBasicInfoStruct.btnName) && Internal.equals(this.exemptions, commonBtnBasicInfoStruct.exemptions) && Internal.equals(this.btnType, commonBtnBasicInfoStruct.btnType) && Internal.equals(Integer.valueOf(this.btnUiStyle), Integer.valueOf(commonBtnBasicInfoStruct.btnUiStyle)) && Internal.equals(this.buttons, commonBtnBasicInfoStruct.buttons) && Internal.equals(this.btnDatas, commonBtnBasicInfoStruct.btnDatas) && Internal.equals(this.tracerInfo, commonBtnBasicInfoStruct.tracerInfo) && Internal.equals(this.triggerStrategy, commonBtnBasicInfoStruct.triggerStrategy) && Internal.equals(this.freqExperimentKey, commonBtnBasicInfoStruct.freqExperimentKey) && Internal.equals(this.exitExperimentKey, commonBtnBasicInfoStruct.exitExperimentKey) && Internal.equals(this.btnGroup, commonBtnBasicInfoStruct.btnGroup)) {
            return true;
        }
        return false;
    }

    public CommonBtnBasicInfoStruct(String str, List<Integer> list, String str2, Integer num, List<BtnUnit> list2, List<BtnData> list3, String str3, BtnTriggerStrategy btnTriggerStrategy, String str4, String str5, String str6) {
        this(str, list, str2, num, list2, list3, str3, btnTriggerStrategy, str4, str5, str6, ByteString.EMPTY);
    }

    public CommonBtnBasicInfoStruct(String str, List<Integer> list, String str2, Integer num, List<BtnUnit> list2, List<BtnData> list3, String str3, BtnTriggerStrategy btnTriggerStrategy, String str4, String str5, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.btnName = str;
        this.exemptions = Internal.immutableCopyOf("exemptions", list);
        this.btnType = str2;
        this.btnUiStyle = num.intValue();
        this.buttons = Internal.immutableCopyOf("buttons", list2);
        this.btnDatas = Internal.immutableCopyOf("btnDatas", list3);
        this.tracerInfo = str3;
        this.triggerStrategy = btnTriggerStrategy;
        this.freqExperimentKey = str4;
        this.exitExperimentKey = str5;
        this.btnGroup = str6;
    }
}
