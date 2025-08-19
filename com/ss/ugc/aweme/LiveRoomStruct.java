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
public final class LiveRoomStruct extends Message<LiveRoomStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("live_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int liveStatus;

    @SerializedName("room_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String roomData;

    @SerializedName("room_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long roomId;
    public static final Parcelable.Creator<LiveRoomStruct> CREATOR = new C445510HSg(LiveRoomStruct.class);
    public static final ProtoAdapter<LiveRoomStruct> ADAPTER = new ProtoAdapter_LiveRoomStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.roomId);
        parcel.writeInt(this.liveStatus);
        parcel.writeString(this.roomData);
    }

    public static final class ProtoAdapter_LiveRoomStruct extends ProtoAdapter<LiveRoomStruct> {
        public ProtoAdapter_LiveRoomStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveRoomStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LiveRoomStruct liveRoomStruct) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(liveRoomStruct.roomId)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(liveRoomStruct.liveStatus)) + ProtoAdapter.STRING.encodedSizeWithTag(3, liveRoomStruct.roomData) + liveRoomStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveRoomStruct decode(ProtoReader protoReader) {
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
                                builder.room_data(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.live_status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.room_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LiveRoomStruct liveRoomStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(liveRoomStruct.roomId));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(liveRoomStruct.liveStatus));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, liveRoomStruct.roomData);
            protoWriter.writeBytes(liveRoomStruct.unknownFields());
        }
    }

    public LiveRoomStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveRoomStruct, Builder> {
        public int live_status;
        public String room_data;
        public long room_id;

        @Override // com.squareup.wire.Message.Builder
        public LiveRoomStruct build() {
            return new LiveRoomStruct(Long.valueOf(this.room_id), Integer.valueOf(this.live_status), this.room_data, buildUnknownFields());
        }

        public Builder room_data(String str) {
            this.room_data = str;
            return this;
        }

        public Builder live_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.live_status = num.intValue();
            return this;
        }

        public Builder room_id(Long l) {
            if (l == null) {
                return this;
            }
            this.room_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.room_id = this.roomId;
        builder.live_status = this.liveStatus;
        builder.room_data = this.roomData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.roomId), Integer.valueOf(this.liveStatus), this.roomData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", room_id=");
        sb.append(this.roomId);
        sb.append(", live_status=");
        sb.append(this.liveStatus);
        if (this.roomData != null) {
            sb.append(", room_data=");
            sb.append(this.roomData);
        }
        sb.replace(0, 2, "LiveRoomStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LiveRoomStruct(Parcel parcel) {
        super(parcel);
        this.roomId = parcel.readLong();
        this.liveStatus = parcel.readInt();
        this.roomData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveRoomStruct)) {
            return false;
        }
        LiveRoomStruct liveRoomStruct = (LiveRoomStruct) obj;
        if (unknownFields().equals(liveRoomStruct.unknownFields()) && Internal.equals(Long.valueOf(this.roomId), Long.valueOf(liveRoomStruct.roomId)) && Internal.equals(Integer.valueOf(this.liveStatus), Integer.valueOf(liveRoomStruct.liveStatus)) && Internal.equals(this.roomData, liveRoomStruct.roomData)) {
            return true;
        }
        return false;
    }

    public LiveRoomStruct(Long l, Integer num, String str) {
        this(l, num, str, ByteString.EMPTY);
    }

    public LiveRoomStruct(Long l, Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.roomId = l.longValue();
        this.liveStatus = num.intValue();
        this.roomData = str;
    }
}
