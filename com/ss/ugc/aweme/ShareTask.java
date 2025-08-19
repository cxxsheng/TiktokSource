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
public final class ShareTask extends Message<ShareTask, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("coin_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int coinCount;

    @SerializedName("show_timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int showTimestamp;
    public static final Parcelable.Creator<ShareTask> CREATOR = new C445510HSg(ShareTask.class);
    public static final ProtoAdapter<ShareTask> ADAPTER = new ProtoAdapter_ShareTask();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.showTimestamp);
        parcel.writeInt(this.coinCount);
    }

    public static final class ProtoAdapter_ShareTask extends ProtoAdapter<ShareTask> {
        public ProtoAdapter_ShareTask() {
            super(FieldEncoding.LENGTH_DELIMITED, ShareTask.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ShareTask shareTask) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(shareTask.showTimestamp)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(shareTask.coinCount)) + shareTask.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ShareTask decode(ProtoReader protoReader) {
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
                            builder.coin_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.show_timestamp(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ShareTask shareTask) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(shareTask.showTimestamp));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(shareTask.coinCount));
            protoWriter.writeBytes(shareTask.unknownFields());
        }
    }

    public ShareTask() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ShareTask, Builder> {
        public int coin_count;
        public int show_timestamp;

        @Override // com.squareup.wire.Message.Builder
        public ShareTask build() {
            return new ShareTask(Integer.valueOf(this.show_timestamp), Integer.valueOf(this.coin_count), buildUnknownFields());
        }

        public Builder coin_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.coin_count = num.intValue();
            return this;
        }

        public Builder show_timestamp(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_timestamp = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_timestamp = this.showTimestamp;
        builder.coin_count = this.coinCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.showTimestamp), Integer.valueOf(this.coinCount));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_timestamp=");
        sb.append(this.showTimestamp);
        sb.append(", coin_count=");
        sb.append(this.coinCount);
        sb.replace(0, 2, "ShareTask{");
        sb.append('}');
        return sb.toString();
    }

    public ShareTask(Parcel parcel) {
        super(parcel);
        this.showTimestamp = parcel.readInt();
        this.coinCount = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShareTask)) {
            return false;
        }
        ShareTask shareTask = (ShareTask) obj;
        if (unknownFields().equals(shareTask.unknownFields()) && Internal.equals(Integer.valueOf(this.showTimestamp), Integer.valueOf(shareTask.showTimestamp)) && Internal.equals(Integer.valueOf(this.coinCount), Integer.valueOf(shareTask.coinCount))) {
            return true;
        }
        return false;
    }

    public ShareTask(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public ShareTask(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showTimestamp = num.intValue();
        this.coinCount = num2.intValue();
    }
}
