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
public final class HitTaskInfo extends Message<HitTaskInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("compeleted_task_cnt")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int compeletedTaskCnt;

    @SerializedName("total_task_cnt")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int totalTaskCnt;
    public static final Parcelable.Creator<HitTaskInfo> CREATOR = new C445510HSg(HitTaskInfo.class);
    public static final ProtoAdapter<HitTaskInfo> ADAPTER = new ProtoAdapter_HitTaskInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.compeletedTaskCnt);
        parcel.writeInt(this.totalTaskCnt);
    }

    public static final class ProtoAdapter_HitTaskInfo extends ProtoAdapter<HitTaskInfo> {
        public ProtoAdapter_HitTaskInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, HitTaskInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HitTaskInfo hitTaskInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(hitTaskInfo.compeletedTaskCnt)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(hitTaskInfo.totalTaskCnt)) + hitTaskInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HitTaskInfo decode(ProtoReader protoReader) {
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
                            builder.total_task_cnt(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.compeleted_task_cnt(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HitTaskInfo hitTaskInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(hitTaskInfo.compeletedTaskCnt));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(hitTaskInfo.totalTaskCnt));
            protoWriter.writeBytes(hitTaskInfo.unknownFields());
        }
    }

    public HitTaskInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HitTaskInfo, Builder> {
        public int compeleted_task_cnt;
        public int total_task_cnt;

        @Override // com.squareup.wire.Message.Builder
        public HitTaskInfo build() {
            return new HitTaskInfo(Integer.valueOf(this.compeleted_task_cnt), Integer.valueOf(this.total_task_cnt), buildUnknownFields());
        }

        public Builder compeleted_task_cnt(Integer num) {
            if (num == null) {
                return this;
            }
            this.compeleted_task_cnt = num.intValue();
            return this;
        }

        public Builder total_task_cnt(Integer num) {
            if (num == null) {
                return this;
            }
            this.total_task_cnt = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.compeleted_task_cnt = this.compeletedTaskCnt;
        builder.total_task_cnt = this.totalTaskCnt;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.compeletedTaskCnt), Integer.valueOf(this.totalTaskCnt));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", compeleted_task_cnt=");
        sb.append(this.compeletedTaskCnt);
        sb.append(", total_task_cnt=");
        sb.append(this.totalTaskCnt);
        sb.replace(0, 2, "HitTaskInfo{");
        sb.append('}');
        return sb.toString();
    }

    public HitTaskInfo(Parcel parcel) {
        super(parcel);
        this.compeletedTaskCnt = parcel.readInt();
        this.totalTaskCnt = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HitTaskInfo)) {
            return false;
        }
        HitTaskInfo hitTaskInfo = (HitTaskInfo) obj;
        if (unknownFields().equals(hitTaskInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.compeletedTaskCnt), Integer.valueOf(hitTaskInfo.compeletedTaskCnt)) && Internal.equals(Integer.valueOf(this.totalTaskCnt), Integer.valueOf(hitTaskInfo.totalTaskCnt))) {
            return true;
        }
        return false;
    }

    public HitTaskInfo(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public HitTaskInfo(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.compeletedTaskCnt = num.intValue();
        this.totalTaskCnt = num2.intValue();
    }
}
