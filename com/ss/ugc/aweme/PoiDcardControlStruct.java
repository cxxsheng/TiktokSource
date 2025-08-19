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
public final class PoiDcardControlStruct extends Message<PoiDcardControlStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int action;

    @SerializedName("current_diff_position")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int currentDiffPosition;

    @SerializedName("fallback_aweme")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String fallbackAweme;

    @SerializedName("freq_control_rules")
    @WireField(adapter = "com.ss.ugc.aweme.FreqControlRulesStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public List<FreqControlRulesStruct> freqControlRules;

    @SerializedName("insert_conditions")
    @WireField(adapter = "com.ss.ugc.aweme.PoiDcardInsertCondition#ADAPTER", tag = 9)
    public PoiDcardInsertCondition insertConditions;

    @SerializedName("insert_pos")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int insertPos;

    @SerializedName("insert_pos_mode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int insertPosMode;

    @SerializedName("insert_pos_mode_relative_to_card_types")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 8)
    public List<String> insertPosModeRelativeToCardTypes;

    @SerializedName("page_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String pageId;

    @SerializedName("remove_conditions")
    @WireField(adapter = "com.ss.ugc.aweme.PoiDcardRemoveConditionStruct#ADAPTER", tag = 6)
    public PoiDcardRemoveConditionStruct removeConditions;
    public static final Parcelable.Creator<PoiDcardControlStruct> CREATOR = new C445510HSg(PoiDcardControlStruct.class);
    public static final ProtoAdapter<PoiDcardControlStruct> ADAPTER = new ProtoAdapter_PoiDcardControlStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.action);
        parcel.writeString(this.pageId);
        parcel.writeString(this.fallbackAweme);
        parcel.writeInt(this.insertPosMode);
        parcel.writeInt(this.insertPos);
        parcel.writeParcelable(this.removeConditions, i);
        parcel.writeTypedList(this.freqControlRules);
        parcel.writeStringList(this.insertPosModeRelativeToCardTypes);
        parcel.writeParcelable(this.insertConditions, i);
        parcel.writeInt(this.currentDiffPosition);
    }

    public static final class ProtoAdapter_PoiDcardControlStruct extends ProtoAdapter<PoiDcardControlStruct> {
        public ProtoAdapter_PoiDcardControlStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiDcardControlStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiDcardControlStruct poiDcardControlStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(poiDcardControlStruct.action));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, poiDcardControlStruct.pageId) + protoAdapter2.encodedSizeWithTag(3, poiDcardControlStruct.fallbackAweme) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(poiDcardControlStruct.insertPosMode)) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(poiDcardControlStruct.insertPos)) + PoiDcardRemoveConditionStruct.ADAPTER.encodedSizeWithTag(6, poiDcardControlStruct.removeConditions) + FreqControlRulesStruct.ADAPTER.asRepeated().encodedSizeWithTag(7, poiDcardControlStruct.freqControlRules) + protoAdapter2.asRepeated().encodedSizeWithTag(8, poiDcardControlStruct.insertPosModeRelativeToCardTypes) + PoiDcardInsertCondition.ADAPTER.encodedSizeWithTag(9, poiDcardControlStruct.insertConditions) + protoAdapter.encodedSizeWithTag(10, Integer.valueOf(poiDcardControlStruct.currentDiffPosition)) + poiDcardControlStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiDcardControlStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.action(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.page_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.fallback_aweme(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.insert_pos_mode(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.insert_pos(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.remove_conditions(PoiDcardRemoveConditionStruct.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.freq_control_rules.add(FreqControlRulesStruct.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.insert_pos_mode_relative_to_card_types.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.insert_conditions(PoiDcardInsertCondition.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.current_diff_position(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PoiDcardControlStruct poiDcardControlStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(poiDcardControlStruct.action));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, poiDcardControlStruct.pageId);
            protoAdapter2.encodeWithTag(protoWriter, 3, poiDcardControlStruct.fallbackAweme);
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(poiDcardControlStruct.insertPosMode));
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(poiDcardControlStruct.insertPos));
            PoiDcardRemoveConditionStruct.ADAPTER.encodeWithTag(protoWriter, 6, poiDcardControlStruct.removeConditions);
            FreqControlRulesStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, poiDcardControlStruct.freqControlRules);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 8, poiDcardControlStruct.insertPosModeRelativeToCardTypes);
            PoiDcardInsertCondition.ADAPTER.encodeWithTag(protoWriter, 9, poiDcardControlStruct.insertConditions);
            protoAdapter.encodeWithTag(protoWriter, 10, Integer.valueOf(poiDcardControlStruct.currentDiffPosition));
            protoWriter.writeBytes(poiDcardControlStruct.unknownFields());
        }
    }

    public PoiDcardControlStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PoiDcardControlStruct, Builder> {
        public int action;
        public int current_diff_position;
        public String fallback_aweme;
        public PoiDcardInsertCondition insert_conditions;
        public int insert_pos;
        public int insert_pos_mode;
        public String page_id;
        public PoiDcardRemoveConditionStruct remove_conditions;
        public List<FreqControlRulesStruct> freq_control_rules = Internal.newMutableList();
        public List<String> insert_pos_mode_relative_to_card_types = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public PoiDcardControlStruct build() {
            return new PoiDcardControlStruct(Integer.valueOf(this.action), this.page_id, this.fallback_aweme, Integer.valueOf(this.insert_pos_mode), Integer.valueOf(this.insert_pos), this.remove_conditions, this.freq_control_rules, this.insert_pos_mode_relative_to_card_types, this.insert_conditions, Integer.valueOf(this.current_diff_position), buildUnknownFields());
        }

        public Builder fallback_aweme(String str) {
            this.fallback_aweme = str;
            return this;
        }

        public Builder insert_conditions(PoiDcardInsertCondition poiDcardInsertCondition) {
            this.insert_conditions = poiDcardInsertCondition;
            return this;
        }

        public Builder page_id(String str) {
            this.page_id = str;
            return this;
        }

        public Builder remove_conditions(PoiDcardRemoveConditionStruct poiDcardRemoveConditionStruct) {
            this.remove_conditions = poiDcardRemoveConditionStruct;
            return this;
        }

        public Builder freq_control_rules(List<FreqControlRulesStruct> list) {
            Internal.checkElementsNotNull(list);
            this.freq_control_rules = list;
            return this;
        }

        public Builder insert_pos_mode_relative_to_card_types(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.insert_pos_mode_relative_to_card_types = list;
            return this;
        }

        public Builder action(Integer num) {
            if (num == null) {
                return this;
            }
            this.action = num.intValue();
            return this;
        }

        public Builder current_diff_position(Integer num) {
            if (num == null) {
                return this;
            }
            this.current_diff_position = num.intValue();
            return this;
        }

        public Builder insert_pos(Integer num) {
            if (num == null) {
                return this;
            }
            this.insert_pos = num.intValue();
            return this;
        }

        public Builder insert_pos_mode(Integer num) {
            if (num == null) {
                return this;
            }
            this.insert_pos_mode = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.action), this.pageId, this.fallbackAweme, Integer.valueOf(this.insertPosMode), Integer.valueOf(this.insertPos), this.removeConditions, this.freqControlRules, this.insertPosModeRelativeToCardTypes, this.insertConditions, Integer.valueOf(this.currentDiffPosition));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.action = this.action;
        builder.page_id = this.pageId;
        builder.fallback_aweme = this.fallbackAweme;
        builder.insert_pos_mode = this.insertPosMode;
        builder.insert_pos = this.insertPos;
        builder.remove_conditions = this.removeConditions;
        builder.freq_control_rules = Internal.copyOf("freqControlRules", this.freqControlRules);
        builder.insert_pos_mode_relative_to_card_types = Internal.copyOf("insertPosModeRelativeToCardTypes", this.insertPosModeRelativeToCardTypes);
        builder.insert_conditions = this.insertConditions;
        builder.current_diff_position = this.currentDiffPosition;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", action=");
        sb.append(this.action);
        if (this.pageId != null) {
            sb.append(", page_id=");
            sb.append(this.pageId);
        }
        if (this.fallbackAweme != null) {
            sb.append(", fallback_aweme=");
            sb.append(this.fallbackAweme);
        }
        sb.append(", insert_pos_mode=");
        sb.append(this.insertPosMode);
        sb.append(", insert_pos=");
        sb.append(this.insertPos);
        if (this.removeConditions != null) {
            sb.append(", remove_conditions=");
            sb.append(this.removeConditions);
        }
        List<FreqControlRulesStruct> list = this.freqControlRules;
        if (list != null && !list.isEmpty()) {
            sb.append(", freq_control_rules=");
            sb.append(this.freqControlRules);
        }
        List<String> list2 = this.insertPosModeRelativeToCardTypes;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", insert_pos_mode_relative_to_card_types=");
            sb.append(this.insertPosModeRelativeToCardTypes);
        }
        if (this.insertConditions != null) {
            sb.append(", insert_conditions=");
            sb.append(this.insertConditions);
        }
        sb.append(", current_diff_position=");
        sb.append(this.currentDiffPosition);
        sb.replace(0, 2, "PoiDcardControlStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiDcardControlStruct(Parcel parcel) {
        super(parcel);
        this.action = parcel.readInt();
        this.pageId = parcel.readString();
        this.fallbackAweme = parcel.readString();
        this.insertPosMode = parcel.readInt();
        this.insertPos = parcel.readInt();
        this.removeConditions = (PoiDcardRemoveConditionStruct) parcel.readParcelable(PoiDcardRemoveConditionStruct.class.getClassLoader());
        this.freqControlRules = parcel.createTypedArrayList(FreqControlRulesStruct.CREATOR);
        this.insertPosModeRelativeToCardTypes = parcel.createStringArrayList();
        this.insertConditions = (PoiDcardInsertCondition) parcel.readParcelable(PoiDcardInsertCondition.class.getClassLoader());
        this.currentDiffPosition = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiDcardControlStruct)) {
            return false;
        }
        PoiDcardControlStruct poiDcardControlStruct = (PoiDcardControlStruct) obj;
        if (unknownFields().equals(poiDcardControlStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.action), Integer.valueOf(poiDcardControlStruct.action)) && Internal.equals(this.pageId, poiDcardControlStruct.pageId) && Internal.equals(this.fallbackAweme, poiDcardControlStruct.fallbackAweme) && Internal.equals(Integer.valueOf(this.insertPosMode), Integer.valueOf(poiDcardControlStruct.insertPosMode)) && Internal.equals(Integer.valueOf(this.insertPos), Integer.valueOf(poiDcardControlStruct.insertPos)) && Internal.equals(this.removeConditions, poiDcardControlStruct.removeConditions) && Internal.equals(this.freqControlRules, poiDcardControlStruct.freqControlRules) && Internal.equals(this.insertPosModeRelativeToCardTypes, poiDcardControlStruct.insertPosModeRelativeToCardTypes) && Internal.equals(this.insertConditions, poiDcardControlStruct.insertConditions) && Internal.equals(Integer.valueOf(this.currentDiffPosition), Integer.valueOf(poiDcardControlStruct.currentDiffPosition))) {
            return true;
        }
        return false;
    }

    public PoiDcardControlStruct(Integer num, String str, String str2, Integer num2, Integer num3, PoiDcardRemoveConditionStruct poiDcardRemoveConditionStruct, List<FreqControlRulesStruct> list, List<String> list2, PoiDcardInsertCondition poiDcardInsertCondition, Integer num4) {
        this(num, str, str2, num2, num3, poiDcardRemoveConditionStruct, list, list2, poiDcardInsertCondition, num4, ByteString.EMPTY);
    }

    public PoiDcardControlStruct(Integer num, String str, String str2, Integer num2, Integer num3, PoiDcardRemoveConditionStruct poiDcardRemoveConditionStruct, List<FreqControlRulesStruct> list, List<String> list2, PoiDcardInsertCondition poiDcardInsertCondition, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.action = num.intValue();
        this.pageId = str;
        this.fallbackAweme = str2;
        this.insertPosMode = num2.intValue();
        this.insertPos = num3.intValue();
        this.removeConditions = poiDcardRemoveConditionStruct;
        this.freqControlRules = Internal.immutableCopyOf("freqControlRules", list);
        this.insertPosModeRelativeToCardTypes = Internal.immutableCopyOf("insertPosModeRelativeToCardTypes", list2);
        this.insertConditions = poiDcardInsertCondition;
        this.currentDiffPosition = num4.intValue();
    }
}
