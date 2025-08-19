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
public final class BtnTriggerStrategy extends Message<BtnTriggerStrategy, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("animation")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int animation;

    @SerializedName("btn_data_keys")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public List<String> btnDataKeys;

    @SerializedName("play_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int playProgress;

    @SerializedName("stay_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int stayTime;

    @SerializedName("trigger_actions")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public List<Integer> triggerActions;
    public static final Parcelable.Creator<BtnTriggerStrategy> CREATOR = new C445510HSg(BtnTriggerStrategy.class);
    public static final ProtoAdapter<BtnTriggerStrategy> ADAPTER = new ProtoAdapter_BtnTriggerStrategy();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.triggerActions);
        parcel.writeInt(this.playProgress);
        parcel.writeInt(this.animation);
        parcel.writeStringList(this.btnDataKeys);
        parcel.writeInt(this.stayTime);
    }

    public static final class ProtoAdapter_BtnTriggerStrategy extends ProtoAdapter<BtnTriggerStrategy> {
        public ProtoAdapter_BtnTriggerStrategy() {
            super(FieldEncoding.LENGTH_DELIMITED, BtnTriggerStrategy.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BtnTriggerStrategy decode(ProtoReader protoReader) {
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
                                        builder.stay_time(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.btn_data_keys.add(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.animation(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.play_progress(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.trigger_actions.add(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BtnTriggerStrategy btnTriggerStrategy) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, btnTriggerStrategy.triggerActions) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(btnTriggerStrategy.playProgress)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(btnTriggerStrategy.animation)) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(4, btnTriggerStrategy.btnDataKeys) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(btnTriggerStrategy.stayTime)) + btnTriggerStrategy.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BtnTriggerStrategy btnTriggerStrategy) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, btnTriggerStrategy.triggerActions);
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(btnTriggerStrategy.playProgress));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(btnTriggerStrategy.animation));
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 4, btnTriggerStrategy.btnDataKeys);
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(btnTriggerStrategy.stayTime));
            protoWriter.writeBytes(btnTriggerStrategy.unknownFields());
        }
    }

    public BtnTriggerStrategy() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BtnTriggerStrategy, Builder> {
        public int animation;
        public int play_progress;
        public int stay_time;
        public List<Integer> trigger_actions = Internal.newMutableList();
        public List<String> btn_data_keys = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BtnTriggerStrategy build() {
            return new BtnTriggerStrategy(this.trigger_actions, Integer.valueOf(this.play_progress), Integer.valueOf(this.animation), this.btn_data_keys, Integer.valueOf(this.stay_time), buildUnknownFields());
        }

        public Builder btn_data_keys(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.btn_data_keys = list;
            return this;
        }

        public Builder trigger_actions(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.trigger_actions = list;
            return this;
        }

        public Builder animation(Integer num) {
            if (num == null) {
                return this;
            }
            this.animation = num.intValue();
            return this;
        }

        public Builder play_progress(Integer num) {
            if (num == null) {
                return this;
            }
            this.play_progress = num.intValue();
            return this;
        }

        public Builder stay_time(Integer num) {
            if (num == null) {
                return this;
            }
            this.stay_time = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.triggerActions, Integer.valueOf(this.playProgress), Integer.valueOf(this.animation), this.btnDataKeys, Integer.valueOf(this.stayTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.trigger_actions = Internal.copyOf("triggerActions", this.triggerActions);
        builder.play_progress = this.playProgress;
        builder.animation = this.animation;
        builder.btn_data_keys = Internal.copyOf("btnDataKeys", this.btnDataKeys);
        builder.stay_time = this.stayTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Integer> list = this.triggerActions;
        if (list != null && !list.isEmpty()) {
            sb.append(", trigger_actions=");
            sb.append(this.triggerActions);
        }
        sb.append(", play_progress=");
        sb.append(this.playProgress);
        sb.append(", animation=");
        sb.append(this.animation);
        List<String> list2 = this.btnDataKeys;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", btn_data_keys=");
            sb.append(this.btnDataKeys);
        }
        sb.append(", stay_time=");
        sb.append(this.stayTime);
        sb.replace(0, 2, "BtnTriggerStrategy{");
        sb.append('}');
        return sb.toString();
    }

    public BtnTriggerStrategy(Parcel parcel) {
        super(parcel);
        this.triggerActions = parcel.readArrayList(BtnTriggerStrategy.class.getClassLoader());
        this.playProgress = parcel.readInt();
        this.animation = parcel.readInt();
        this.btnDataKeys = parcel.createStringArrayList();
        this.stayTime = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BtnTriggerStrategy)) {
            return false;
        }
        BtnTriggerStrategy btnTriggerStrategy = (BtnTriggerStrategy) obj;
        if (unknownFields().equals(btnTriggerStrategy.unknownFields()) && Internal.equals(this.triggerActions, btnTriggerStrategy.triggerActions) && Internal.equals(Integer.valueOf(this.playProgress), Integer.valueOf(btnTriggerStrategy.playProgress)) && Internal.equals(Integer.valueOf(this.animation), Integer.valueOf(btnTriggerStrategy.animation)) && Internal.equals(this.btnDataKeys, btnTriggerStrategy.btnDataKeys) && Internal.equals(Integer.valueOf(this.stayTime), Integer.valueOf(btnTriggerStrategy.stayTime))) {
            return true;
        }
        return false;
    }

    public BtnTriggerStrategy(List<Integer> list, Integer num, Integer num2, List<String> list2, Integer num3) {
        this(list, num, num2, list2, num3, ByteString.EMPTY);
    }

    public BtnTriggerStrategy(List<Integer> list, Integer num, Integer num2, List<String> list2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.triggerActions = Internal.immutableCopyOf("triggerActions", list);
        this.playProgress = num.intValue();
        this.animation = num2.intValue();
        this.btnDataKeys = Internal.immutableCopyOf("btnDataKeys", list2);
        this.stayTime = num3.intValue();
    }
}
