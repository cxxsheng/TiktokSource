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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AwemeLiteButtonStruct extends Message<AwemeLiteButtonStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("play_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int playTime;

    @SerializedName("reward_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String rewardNum;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<AwemeLiteButtonStruct> CREATOR = new C445510HSg(AwemeLiteButtonStruct.class);
    public static final ProtoAdapter<AwemeLiteButtonStruct> ADAPTER = new ProtoAdapter_AwemeLiteButtonStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.schema);
        parcel.writeString(this.rewardNum);
        parcel.writeInt(this.playTime);
    }

    public static final class ProtoAdapter_AwemeLiteButtonStruct extends ProtoAdapter<AwemeLiteButtonStruct> {
        public ProtoAdapter_AwemeLiteButtonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AwemeLiteButtonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AwemeLiteButtonStruct awemeLiteButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, awemeLiteButtonStruct.title) + protoAdapter.encodedSizeWithTag(2, awemeLiteButtonStruct.schema) + protoAdapter.encodedSizeWithTag(3, awemeLiteButtonStruct.rewardNum) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(awemeLiteButtonStruct.playTime)) + awemeLiteButtonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AwemeLiteButtonStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.play_time(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.reward_num(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AwemeLiteButtonStruct awemeLiteButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, awemeLiteButtonStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 2, awemeLiteButtonStruct.schema);
            protoAdapter.encodeWithTag(protoWriter, 3, awemeLiteButtonStruct.rewardNum);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(awemeLiteButtonStruct.playTime));
            protoWriter.writeBytes(awemeLiteButtonStruct.unknownFields());
        }
    }

    public AwemeLiteButtonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AwemeLiteButtonStruct, Builder> {
        public int play_time;
        public String reward_num;
        public String schema;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public AwemeLiteButtonStruct build() {
            return new AwemeLiteButtonStruct(this.title, this.schema, this.reward_num, Integer.valueOf(this.play_time), buildUnknownFields());
        }

        public Builder reward_num(String str) {
            this.reward_num = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder play_time(Integer num) {
            if (num == null) {
                return this;
            }
            this.play_time = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.schema = this.schema;
        builder.reward_num = this.rewardNum;
        builder.play_time = this.playTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.schema, this.rewardNum, Integer.valueOf(this.playTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.rewardNum != null) {
            sb.append(", reward_num=");
            sb.append(this.rewardNum);
        }
        sb.append(", play_time=");
        sb.append(this.playTime);
        sb.replace(0, 2, "AwemeLiteButtonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AwemeLiteButtonStruct(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.schema = parcel.readString();
        this.rewardNum = parcel.readString();
        this.playTime = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AwemeLiteButtonStruct)) {
            return false;
        }
        AwemeLiteButtonStruct awemeLiteButtonStruct = (AwemeLiteButtonStruct) obj;
        if (unknownFields().equals(awemeLiteButtonStruct.unknownFields()) && Internal.equals(this.title, awemeLiteButtonStruct.title) && Internal.equals(this.schema, awemeLiteButtonStruct.schema) && Internal.equals(this.rewardNum, awemeLiteButtonStruct.rewardNum) && Internal.equals(Integer.valueOf(this.playTime), Integer.valueOf(awemeLiteButtonStruct.playTime))) {
            return true;
        }
        return false;
    }

    public AwemeLiteButtonStruct(String str, String str2, String str3, Integer num) {
        this(str, str2, str3, num, ByteString.EMPTY);
    }

    public AwemeLiteButtonStruct(String str, String str2, String str3, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.schema = str2;
        this.rewardNum = str3;
        this.playTime = num.intValue();
    }
}
