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
public final class CrowdPayControllerInfo extends Message<CrowdPayControllerInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("play_finish_rate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int playFinishRate;

    @SerializedName("show_diagnoses")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showDiagnoses;

    @SerializedName("task_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String taskId;
    public static final Parcelable.Creator<CrowdPayControllerInfo> CREATOR = new C445510HSg(CrowdPayControllerInfo.class);
    public static final ProtoAdapter<CrowdPayControllerInfo> ADAPTER = new ProtoAdapter_CrowdPayControllerInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showDiagnoses ? (byte) 1 : (byte) 0);
        parcel.writeString(this.taskId);
        parcel.writeInt(this.playFinishRate);
    }

    public static final class ProtoAdapter_CrowdPayControllerInfo extends ProtoAdapter<CrowdPayControllerInfo> {
        public ProtoAdapter_CrowdPayControllerInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, CrowdPayControllerInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CrowdPayControllerInfo crowdPayControllerInfo) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(crowdPayControllerInfo.showDiagnoses)) + ProtoAdapter.STRING.encodedSizeWithTag(2, crowdPayControllerInfo.taskId) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(crowdPayControllerInfo.playFinishRate)) + crowdPayControllerInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CrowdPayControllerInfo decode(ProtoReader protoReader) {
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
                                builder.play_finish_rate(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.task_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.show_diagnoses(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CrowdPayControllerInfo crowdPayControllerInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(crowdPayControllerInfo.showDiagnoses));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, crowdPayControllerInfo.taskId);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(crowdPayControllerInfo.playFinishRate));
            protoWriter.writeBytes(crowdPayControllerInfo.unknownFields());
        }
    }

    public CrowdPayControllerInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CrowdPayControllerInfo, Builder> {
        public int play_finish_rate;
        public boolean show_diagnoses;
        public String task_id;

        @Override // com.squareup.wire.Message.Builder
        public CrowdPayControllerInfo build() {
            return new CrowdPayControllerInfo(Boolean.valueOf(this.show_diagnoses), this.task_id, Integer.valueOf(this.play_finish_rate), buildUnknownFields());
        }

        public Builder task_id(String str) {
            this.task_id = str;
            return this;
        }

        public Builder play_finish_rate(Integer num) {
            if (num == null) {
                return this;
            }
            this.play_finish_rate = num.intValue();
            return this;
        }

        public Builder show_diagnoses(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_diagnoses = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_diagnoses = this.showDiagnoses;
        builder.task_id = this.taskId;
        builder.play_finish_rate = this.playFinishRate;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showDiagnoses), this.taskId, Integer.valueOf(this.playFinishRate));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_diagnoses=");
        sb.append(this.showDiagnoses);
        if (this.taskId != null) {
            sb.append(", task_id=");
            sb.append(this.taskId);
        }
        sb.append(", play_finish_rate=");
        sb.append(this.playFinishRate);
        sb.replace(0, 2, "CrowdPayControllerInfo{");
        sb.append('}');
        return sb.toString();
    }

    public CrowdPayControllerInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showDiagnoses = z;
        this.taskId = parcel.readString();
        this.playFinishRate = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrowdPayControllerInfo)) {
            return false;
        }
        CrowdPayControllerInfo crowdPayControllerInfo = (CrowdPayControllerInfo) obj;
        if (unknownFields().equals(crowdPayControllerInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.showDiagnoses), Boolean.valueOf(crowdPayControllerInfo.showDiagnoses)) && Internal.equals(this.taskId, crowdPayControllerInfo.taskId) && Internal.equals(Integer.valueOf(this.playFinishRate), Integer.valueOf(crowdPayControllerInfo.playFinishRate))) {
            return true;
        }
        return false;
    }

    public CrowdPayControllerInfo(Boolean bool, String str, Integer num) {
        this(bool, str, num, ByteString.EMPTY);
    }

    public CrowdPayControllerInfo(Boolean bool, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showDiagnoses = bool.booleanValue();
        this.taskId = str;
        this.playFinishRate = num.intValue();
    }
}
