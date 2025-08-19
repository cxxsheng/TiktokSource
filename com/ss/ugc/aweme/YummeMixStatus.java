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
public final class YummeMixStatus extends Message<YummeMixStatus, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("is_collected")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int isCollected;
    public static final Parcelable.Creator<YummeMixStatus> CREATOR = new C445510HSg(YummeMixStatus.class);
    public static final ProtoAdapter<YummeMixStatus> ADAPTER = new ProtoAdapter_YummeMixStatus();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.isCollected);
    }

    public static final class ProtoAdapter_YummeMixStatus extends ProtoAdapter<YummeMixStatus> {
        public ProtoAdapter_YummeMixStatus() {
            super(FieldEncoding.LENGTH_DELIMITED, YummeMixStatus.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(YummeMixStatus yummeMixStatus) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(yummeMixStatus.isCollected)) + yummeMixStatus.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public YummeMixStatus decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.is_collected(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, YummeMixStatus yummeMixStatus) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(yummeMixStatus.isCollected));
            protoWriter.writeBytes(yummeMixStatus.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<YummeMixStatus, Builder> {
        public int is_collected;

        @Override // com.squareup.wire.Message.Builder
        public YummeMixStatus build() {
            return new YummeMixStatus(Integer.valueOf(this.is_collected), buildUnknownFields());
        }

        public Builder is_collected(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_collected = num.intValue();
            return this;
        }
    }

    public YummeMixStatus() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.isCollected));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_collected = this.isCollected;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_collected=");
        sb.append(this.isCollected);
        sb.replace(0, 2, "YummeMixStatus{");
        sb.append('}');
        return sb.toString();
    }

    public YummeMixStatus(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public YummeMixStatus(Parcel parcel) {
        super(parcel);
        this.isCollected = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YummeMixStatus)) {
            return false;
        }
        YummeMixStatus yummeMixStatus = (YummeMixStatus) obj;
        if (unknownFields().equals(yummeMixStatus.unknownFields()) && Internal.equals(Integer.valueOf(this.isCollected), Integer.valueOf(yummeMixStatus.isCollected))) {
            return true;
        }
        return false;
    }

    public YummeMixStatus(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isCollected = num.intValue();
    }
}
