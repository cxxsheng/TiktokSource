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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RewardStatisticsStruct extends Message<RewardStatisticsStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel icon;

    @SerializedName("result")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String result;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String schema;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public Integer status;

    @SerializedName("task_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String taskType;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public Integer type;
    public static final Parcelable.Creator<RewardStatisticsStruct> CREATOR = new C445510HSg(RewardStatisticsStruct.class);
    public static final ProtoAdapter<RewardStatisticsStruct> ADAPTER = new ProtoAdapter_RewardStatisticsStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        parcel.writeString(this.result);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.schema);
        parcel.writeString(this.taskType);
    }

    public static final class ProtoAdapter_RewardStatisticsStruct extends ProtoAdapter<RewardStatisticsStruct> {
        public ProtoAdapter_RewardStatisticsStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RewardStatisticsStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RewardStatisticsStruct rewardStatisticsStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, rewardStatisticsStruct.type) + protoAdapter.encodedSizeWithTag(2, rewardStatisticsStruct.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, rewardStatisticsStruct.result) + UrlModel.ADAPTER.encodedSizeWithTag(4, rewardStatisticsStruct.icon) + protoAdapter2.encodedSizeWithTag(5, rewardStatisticsStruct.schema) + protoAdapter2.encodedSizeWithTag(6, rewardStatisticsStruct.taskType) + rewardStatisticsStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RewardStatisticsStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.result(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.task_type(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RewardStatisticsStruct rewardStatisticsStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, rewardStatisticsStruct.type);
            protoAdapter.encodeWithTag(protoWriter, 2, rewardStatisticsStruct.status);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, rewardStatisticsStruct.result);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, rewardStatisticsStruct.icon);
            protoAdapter2.encodeWithTag(protoWriter, 5, rewardStatisticsStruct.schema);
            protoAdapter2.encodeWithTag(protoWriter, 6, rewardStatisticsStruct.taskType);
            protoWriter.writeBytes(rewardStatisticsStruct.unknownFields());
        }
    }

    public RewardStatisticsStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RewardStatisticsStruct, Builder> {
        public UrlModel icon;
        public String result;
        public String schema;
        public Integer status;
        public String task_type;
        public Integer type;

        @Override // com.squareup.wire.Message.Builder
        public RewardStatisticsStruct build() {
            return new RewardStatisticsStruct(this.type, this.status, this.result, this.icon, this.schema, this.task_type, buildUnknownFields());
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder result(String str) {
            this.result = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder task_type(String str) {
            this.task_type = str;
            return this;
        }

        public Builder type(Integer num) {
            this.type = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.status = this.status;
        builder.result = this.result;
        builder.icon = this.icon;
        builder.schema = this.schema;
        builder.task_type = this.taskType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            Integer num = this.type;
            int iHashCode7 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Integer num2 = this.status;
            if (num2 != null) {
                iHashCode2 = num2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.result;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            UrlModel urlModel = this.icon;
            if (urlModel != null) {
                iHashCode4 = urlModel.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.schema;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str3 = this.taskType;
            if (str3 != null) {
                iHashCode7 = str3.hashCode();
            }
            int i7 = i6 + iHashCode7;
            this.hashCode = i7;
            return i7;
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
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.result != null) {
            sb.append(", result=");
            sb.append(this.result);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.taskType != null) {
            sb.append(", task_type=");
            sb.append(this.taskType);
        }
        sb.replace(0, 2, "RewardStatisticsStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RewardStatisticsStruct(Parcel parcel) {
        super(parcel);
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        this.result = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.schema = parcel.readString();
        this.taskType = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RewardStatisticsStruct)) {
            return false;
        }
        RewardStatisticsStruct rewardStatisticsStruct = (RewardStatisticsStruct) obj;
        if (unknownFields().equals(rewardStatisticsStruct.unknownFields()) && Internal.equals(this.type, rewardStatisticsStruct.type) && Internal.equals(this.status, rewardStatisticsStruct.status) && Internal.equals(this.result, rewardStatisticsStruct.result) && Internal.equals(this.icon, rewardStatisticsStruct.icon) && Internal.equals(this.schema, rewardStatisticsStruct.schema) && Internal.equals(this.taskType, rewardStatisticsStruct.taskType)) {
            return true;
        }
        return false;
    }

    public RewardStatisticsStruct(Integer num, Integer num2, String str, UrlModel urlModel, String str2, String str3) {
        this(num, num2, str, urlModel, str2, str3, ByteString.EMPTY);
    }

    public RewardStatisticsStruct(Integer num, Integer num2, String str, UrlModel urlModel, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num;
        this.status = num2;
        this.result = str;
        this.icon = urlModel;
        this.schema = str2;
        this.taskType = str3;
    }
}
