package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.coremedia.iso.boxes.UserBox;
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
public final class LiveShareInfoStruct extends Message<LiveShareInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("room_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long roomId;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int status;

    @SerializedName(UserBox.TYPE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String uuid;
    public static final Parcelable.Creator<LiveShareInfoStruct> CREATOR = new C445510HSg(LiveShareInfoStruct.class);
    public static final ProtoAdapter<LiveShareInfoStruct> ADAPTER = new ProtoAdapter_LiveShareInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.status);
        parcel.writeLong(this.roomId);
        parcel.writeString(this.uuid);
    }

    public static final class ProtoAdapter_LiveShareInfoStruct extends ProtoAdapter<LiveShareInfoStruct> {
        public ProtoAdapter_LiveShareInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveShareInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LiveShareInfoStruct liveShareInfoStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(liveShareInfoStruct.status)) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(liveShareInfoStruct.roomId)) + ProtoAdapter.STRING.encodedSizeWithTag(3, liveShareInfoStruct.uuid) + liveShareInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveShareInfoStruct decode(ProtoReader protoReader) {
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
                                builder.uuid(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.room_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LiveShareInfoStruct liveShareInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(liveShareInfoStruct.status));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(liveShareInfoStruct.roomId));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, liveShareInfoStruct.uuid);
            protoWriter.writeBytes(liveShareInfoStruct.unknownFields());
        }
    }

    public LiveShareInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveShareInfoStruct, Builder> {
        public long room_id;
        public int status;
        public String uuid;

        @Override // com.squareup.wire.Message.Builder
        public LiveShareInfoStruct build() {
            return new LiveShareInfoStruct(Integer.valueOf(this.status), Long.valueOf(this.room_id), this.uuid, buildUnknownFields());
        }

        public Builder uuid(String str) {
            this.uuid = str;
            return this;
        }

        public Builder room_id(Long l) {
            if (l == null) {
                return this;
            }
            this.room_id = l.longValue();
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status = this.status;
        builder.room_id = this.roomId;
        builder.uuid = this.uuid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.status), Long.valueOf(this.roomId), this.uuid);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", room_id=");
        sb.append(this.roomId);
        if (this.uuid != null) {
            sb.append(", uuid=");
            sb.append(this.uuid);
        }
        sb.replace(0, 2, "LiveShareInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LiveShareInfoStruct(Parcel parcel) {
        super(parcel);
        this.status = parcel.readInt();
        this.roomId = parcel.readLong();
        this.uuid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveShareInfoStruct)) {
            return false;
        }
        LiveShareInfoStruct liveShareInfoStruct = (LiveShareInfoStruct) obj;
        if (unknownFields().equals(liveShareInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(liveShareInfoStruct.status)) && Internal.equals(Long.valueOf(this.roomId), Long.valueOf(liveShareInfoStruct.roomId)) && Internal.equals(this.uuid, liveShareInfoStruct.uuid)) {
            return true;
        }
        return false;
    }

    public LiveShareInfoStruct(Integer num, Long l, String str) {
        this(num, l, str, ByteString.EMPTY);
    }

    public LiveShareInfoStruct(Integer num, Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num.intValue();
        this.roomId = l.longValue();
        this.uuid = str;
    }
}
