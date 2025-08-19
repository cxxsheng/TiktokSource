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
public final class FreqControlRulesStruct extends Message<FreqControlRulesStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("continuous_skip_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long continuousSkipCount;

    @SerializedName("exposed_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int exposedCount;

    @SerializedName("scenes")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> scenes;

    @SerializedName("select_range")
    @WireField(adapter = "com.ss.ugc.aweme.SelectRangeStruct#ADAPTER", tag = 3)
    public SelectRangeStruct selectRange;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String type;

    @SerializedName("work_duration_from_range_end")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long workDurationFromRangeEnd;
    public static final Parcelable.Creator<FreqControlRulesStruct> CREATOR = new C445510HSg(FreqControlRulesStruct.class);
    public static final ProtoAdapter<FreqControlRulesStruct> ADAPTER = new ProtoAdapter_FreqControlRulesStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.type);
        parcel.writeStringList(this.scenes);
        parcel.writeParcelable(this.selectRange, i);
        parcel.writeInt(this.exposedCount);
        parcel.writeLong(this.continuousSkipCount);
        parcel.writeLong(this.workDurationFromRangeEnd);
    }

    public static final class ProtoAdapter_FreqControlRulesStruct extends ProtoAdapter<FreqControlRulesStruct> {
        public ProtoAdapter_FreqControlRulesStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FreqControlRulesStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FreqControlRulesStruct freqControlRulesStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, freqControlRulesStruct.type) + protoAdapter.asRepeated().encodedSizeWithTag(2, freqControlRulesStruct.scenes) + SelectRangeStruct.ADAPTER.encodedSizeWithTag(3, freqControlRulesStruct.selectRange) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(freqControlRulesStruct.exposedCount));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, Long.valueOf(freqControlRulesStruct.continuousSkipCount)) + protoAdapter2.encodedSizeWithTag(6, Long.valueOf(freqControlRulesStruct.workDurationFromRangeEnd)) + freqControlRulesStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FreqControlRulesStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.scenes.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.select_range(SelectRangeStruct.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.exposed_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.continuous_skip_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.work_duration_from_range_end(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FreqControlRulesStruct freqControlRulesStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, freqControlRulesStruct.type);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, freqControlRulesStruct.scenes);
            SelectRangeStruct.ADAPTER.encodeWithTag(protoWriter, 3, freqControlRulesStruct.selectRange);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(freqControlRulesStruct.exposedCount));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 5, Long.valueOf(freqControlRulesStruct.continuousSkipCount));
            protoAdapter2.encodeWithTag(protoWriter, 6, Long.valueOf(freqControlRulesStruct.workDurationFromRangeEnd));
            protoWriter.writeBytes(freqControlRulesStruct.unknownFields());
        }
    }

    public FreqControlRulesStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FreqControlRulesStruct, Builder> {
        public long continuous_skip_count;
        public int exposed_count;
        public List<String> scenes = Internal.newMutableList();
        public SelectRangeStruct select_range;
        public String type;
        public long work_duration_from_range_end;

        @Override // com.squareup.wire.Message.Builder
        public FreqControlRulesStruct build() {
            return new FreqControlRulesStruct(this.type, this.scenes, this.select_range, Integer.valueOf(this.exposed_count), Long.valueOf(this.continuous_skip_count), Long.valueOf(this.work_duration_from_range_end), buildUnknownFields());
        }

        public Builder select_range(SelectRangeStruct selectRangeStruct) {
            this.select_range = selectRangeStruct;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder scenes(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.scenes = list;
            return this;
        }

        public Builder continuous_skip_count(Long l) {
            if (l == null) {
                return this;
            }
            this.continuous_skip_count = l.longValue();
            return this;
        }

        public Builder exposed_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.exposed_count = num.intValue();
            return this;
        }

        public Builder work_duration_from_range_end(Long l) {
            if (l == null) {
                return this;
            }
            this.work_duration_from_range_end = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.scenes = Internal.copyOf("scenes", this.scenes);
        builder.select_range = this.selectRange;
        builder.exposed_count = this.exposedCount;
        builder.continuous_skip_count = this.continuousSkipCount;
        builder.work_duration_from_range_end = this.workDurationFromRangeEnd;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.type, this.scenes, this.selectRange, Integer.valueOf(this.exposedCount), Long.valueOf(this.continuousSkipCount), Long.valueOf(this.workDurationFromRangeEnd));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        List<String> list = this.scenes;
        if (list != null && !list.isEmpty()) {
            sb.append(", scenes=");
            sb.append(this.scenes);
        }
        if (this.selectRange != null) {
            sb.append(", select_range=");
            sb.append(this.selectRange);
        }
        sb.append(", exposed_count=");
        sb.append(this.exposedCount);
        sb.append(", continuous_skip_count=");
        sb.append(this.continuousSkipCount);
        sb.append(", work_duration_from_range_end=");
        sb.append(this.workDurationFromRangeEnd);
        sb.replace(0, 2, "FreqControlRulesStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FreqControlRulesStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readString();
        this.scenes = parcel.createStringArrayList();
        this.selectRange = (SelectRangeStruct) parcel.readParcelable(SelectRangeStruct.class.getClassLoader());
        this.exposedCount = parcel.readInt();
        this.continuousSkipCount = parcel.readLong();
        this.workDurationFromRangeEnd = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FreqControlRulesStruct)) {
            return false;
        }
        FreqControlRulesStruct freqControlRulesStruct = (FreqControlRulesStruct) obj;
        if (unknownFields().equals(freqControlRulesStruct.unknownFields()) && Internal.equals(this.type, freqControlRulesStruct.type) && Internal.equals(this.scenes, freqControlRulesStruct.scenes) && Internal.equals(this.selectRange, freqControlRulesStruct.selectRange) && Internal.equals(Integer.valueOf(this.exposedCount), Integer.valueOf(freqControlRulesStruct.exposedCount)) && Internal.equals(Long.valueOf(this.continuousSkipCount), Long.valueOf(freqControlRulesStruct.continuousSkipCount)) && Internal.equals(Long.valueOf(this.workDurationFromRangeEnd), Long.valueOf(freqControlRulesStruct.workDurationFromRangeEnd))) {
            return true;
        }
        return false;
    }

    public FreqControlRulesStruct(String str, List<String> list, SelectRangeStruct selectRangeStruct, Integer num, Long l, Long l2) {
        this(str, list, selectRangeStruct, num, l, l2, ByteString.EMPTY);
    }

    public FreqControlRulesStruct(String str, List<String> list, SelectRangeStruct selectRangeStruct, Integer num, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.scenes = Internal.immutableCopyOf("scenes", list);
        this.selectRange = selectRangeStruct;
        this.exposedCount = num.intValue();
        this.continuousSkipCount = l.longValue();
        this.workDurationFromRangeEnd = l2.longValue();
    }
}
