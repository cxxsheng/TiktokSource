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
public final class PoiDcardRemoveConditionStruct extends Message<PoiDcardRemoveConditionStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("already_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean alreadyShow;

    @SerializedName("not_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean notShow;

    @SerializedName("not_show_max_alive_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long notShowMaxAliveTime;

    @SerializedName("showing")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean showing;
    public static final Parcelable.Creator<PoiDcardRemoveConditionStruct> CREATOR = new C445510HSg(PoiDcardRemoveConditionStruct.class);
    public static final ProtoAdapter<PoiDcardRemoveConditionStruct> ADAPTER = new ProtoAdapter_PoiDcardRemoveConditionStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.notShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.alreadyShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showing ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.notShowMaxAliveTime);
    }

    public static final class ProtoAdapter_PoiDcardRemoveConditionStruct extends ProtoAdapter<PoiDcardRemoveConditionStruct> {
        public ProtoAdapter_PoiDcardRemoveConditionStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiDcardRemoveConditionStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiDcardRemoveConditionStruct poiDcardRemoveConditionStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(poiDcardRemoveConditionStruct.notShow)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(poiDcardRemoveConditionStruct.alreadyShow)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(poiDcardRemoveConditionStruct.showing)) + ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(poiDcardRemoveConditionStruct.notShowMaxAliveTime)) + poiDcardRemoveConditionStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiDcardRemoveConditionStruct decode(ProtoReader protoReader) {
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
                                    builder.not_show_max_alive_time(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.showing(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.already_show(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.not_show(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PoiDcardRemoveConditionStruct poiDcardRemoveConditionStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(poiDcardRemoveConditionStruct.notShow));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(poiDcardRemoveConditionStruct.alreadyShow));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(poiDcardRemoveConditionStruct.showing));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(poiDcardRemoveConditionStruct.notShowMaxAliveTime));
            protoWriter.writeBytes(poiDcardRemoveConditionStruct.unknownFields());
        }
    }

    public PoiDcardRemoveConditionStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.not_show = this.notShow;
        builder.already_show = this.alreadyShow;
        builder.showing = this.showing;
        builder.not_show_max_alive_time = this.notShowMaxAliveTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<PoiDcardRemoveConditionStruct, Builder> {
        public boolean already_show;
        public boolean not_show;
        public long not_show_max_alive_time;
        public boolean showing;

        @Override // com.squareup.wire.Message.Builder
        public PoiDcardRemoveConditionStruct build() {
            return new PoiDcardRemoveConditionStruct(Boolean.valueOf(this.not_show), Boolean.valueOf(this.already_show), Boolean.valueOf(this.showing), Long.valueOf(this.not_show_max_alive_time), buildUnknownFields());
        }

        public Builder already_show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.already_show = bool.booleanValue();
            return this;
        }

        public Builder not_show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.not_show = bool.booleanValue();
            return this;
        }

        public Builder not_show_max_alive_time(Long l) {
            if (l == null) {
                return this;
            }
            this.not_show_max_alive_time = l.longValue();
            return this;
        }

        public Builder showing(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.showing = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.notShow), Boolean.valueOf(this.alreadyShow), Boolean.valueOf(this.showing), Long.valueOf(this.notShowMaxAliveTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", not_show=");
        sb.append(this.notShow);
        sb.append(", already_show=");
        sb.append(this.alreadyShow);
        sb.append(", showing=");
        sb.append(this.showing);
        sb.append(", not_show_max_alive_time=");
        sb.append(this.notShowMaxAliveTime);
        sb.replace(0, 2, "PoiDcardRemoveConditionStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiDcardRemoveConditionStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.notShow = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.alreadyShow = z2;
        this.showing = parcel.readByte() != 0;
        this.notShowMaxAliveTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiDcardRemoveConditionStruct)) {
            return false;
        }
        PoiDcardRemoveConditionStruct poiDcardRemoveConditionStruct = (PoiDcardRemoveConditionStruct) obj;
        if (unknownFields().equals(poiDcardRemoveConditionStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.notShow), Boolean.valueOf(poiDcardRemoveConditionStruct.notShow)) && Internal.equals(Boolean.valueOf(this.alreadyShow), Boolean.valueOf(poiDcardRemoveConditionStruct.alreadyShow)) && Internal.equals(Boolean.valueOf(this.showing), Boolean.valueOf(poiDcardRemoveConditionStruct.showing)) && Internal.equals(Long.valueOf(this.notShowMaxAliveTime), Long.valueOf(poiDcardRemoveConditionStruct.notShowMaxAliveTime))) {
            return true;
        }
        return false;
    }

    public PoiDcardRemoveConditionStruct(Boolean bool, Boolean bool2, Boolean bool3, Long l) {
        this(bool, bool2, bool3, l, ByteString.EMPTY);
    }

    public PoiDcardRemoveConditionStruct(Boolean bool, Boolean bool2, Boolean bool3, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.notShow = bool.booleanValue();
        this.alreadyShow = bool2.booleanValue();
        this.showing = bool3.booleanValue();
        this.notShowMaxAliveTime = l.longValue();
    }
}
