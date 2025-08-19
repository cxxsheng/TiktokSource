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
public final class ItemEpisodeInfo extends Message<ItemEpisodeInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("start_time_msec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long startTimeMsec;
    public static final Parcelable.Creator<ItemEpisodeInfo> CREATOR = new C445510HSg(ItemEpisodeInfo.class);
    public static final ProtoAdapter<ItemEpisodeInfo> ADAPTER = new ProtoAdapter_ItemEpisodeInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.startTimeMsec);
    }

    public static final class ProtoAdapter_ItemEpisodeInfo extends ProtoAdapter<ItemEpisodeInfo> {
        public ProtoAdapter_ItemEpisodeInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemEpisodeInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemEpisodeInfo itemEpisodeInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(itemEpisodeInfo.startTimeMsec)) + itemEpisodeInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemEpisodeInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.start_time_msec(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemEpisodeInfo itemEpisodeInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(itemEpisodeInfo.startTimeMsec));
            protoWriter.writeBytes(itemEpisodeInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ItemEpisodeInfo, Builder> {
        public long start_time_msec;

        @Override // com.squareup.wire.Message.Builder
        public ItemEpisodeInfo build() {
            return new ItemEpisodeInfo(Long.valueOf(this.start_time_msec), buildUnknownFields());
        }

        public Builder start_time_msec(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time_msec = l.longValue();
            return this;
        }
    }

    public ItemEpisodeInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.startTimeMsec));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.start_time_msec = this.startTimeMsec;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", start_time_msec=");
        sb.append(this.startTimeMsec);
        sb.replace(0, 2, "ItemEpisodeInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ItemEpisodeInfo(Long l) {
        this(l, ByteString.EMPTY);
    }

    public ItemEpisodeInfo(Parcel parcel) {
        super(parcel);
        this.startTimeMsec = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemEpisodeInfo)) {
            return false;
        }
        ItemEpisodeInfo itemEpisodeInfo = (ItemEpisodeInfo) obj;
        if (unknownFields().equals(itemEpisodeInfo.unknownFields()) && Internal.equals(Long.valueOf(this.startTimeMsec), Long.valueOf(itemEpisodeInfo.startTimeMsec))) {
            return true;
        }
        return false;
    }

    public ItemEpisodeInfo(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.startTimeMsec = l.longValue();
    }
}
