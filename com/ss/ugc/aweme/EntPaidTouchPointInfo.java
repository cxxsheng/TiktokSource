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
public final class EntPaidTouchPointInfo extends Message<EntPaidTouchPointInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("suction_bottom_info")
    @WireField(adapter = "com.ss.ugc.aweme.SuctionBottomInfo#ADAPTER", tag = 1)
    public SuctionBottomInfo suctionBottomInfo;
    public static final Parcelable.Creator<EntPaidTouchPointInfo> CREATOR = new C445510HSg(EntPaidTouchPointInfo.class);
    public static final ProtoAdapter<EntPaidTouchPointInfo> ADAPTER = new ProtoAdapter_EntPaidTouchPointInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.suctionBottomInfo, i);
    }

    public static final class ProtoAdapter_EntPaidTouchPointInfo extends ProtoAdapter<EntPaidTouchPointInfo> {
        public ProtoAdapter_EntPaidTouchPointInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EntPaidTouchPointInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntPaidTouchPointInfo entPaidTouchPointInfo) {
            return SuctionBottomInfo.ADAPTER.encodedSizeWithTag(1, entPaidTouchPointInfo.suctionBottomInfo) + entPaidTouchPointInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntPaidTouchPointInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.suction_bottom_info(SuctionBottomInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntPaidTouchPointInfo entPaidTouchPointInfo) {
            SuctionBottomInfo.ADAPTER.encodeWithTag(protoWriter, 1, entPaidTouchPointInfo.suctionBottomInfo);
            protoWriter.writeBytes(entPaidTouchPointInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EntPaidTouchPointInfo, Builder> {
        public SuctionBottomInfo suction_bottom_info;

        @Override // com.squareup.wire.Message.Builder
        public EntPaidTouchPointInfo build() {
            return new EntPaidTouchPointInfo(this.suction_bottom_info, buildUnknownFields());
        }

        public Builder suction_bottom_info(SuctionBottomInfo suctionBottomInfo) {
            this.suction_bottom_info = suctionBottomInfo;
            return this;
        }
    }

    public EntPaidTouchPointInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.suctionBottomInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.suction_bottom_info = this.suctionBottomInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.suctionBottomInfo != null) {
            sb.append(", suction_bottom_info=");
            sb.append(this.suctionBottomInfo);
        }
        sb.replace(0, 2, "EntPaidTouchPointInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EntPaidTouchPointInfo(SuctionBottomInfo suctionBottomInfo) {
        this(suctionBottomInfo, ByteString.EMPTY);
    }

    public EntPaidTouchPointInfo(Parcel parcel) {
        super(parcel);
        this.suctionBottomInfo = (SuctionBottomInfo) parcel.readParcelable(SuctionBottomInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntPaidTouchPointInfo)) {
            return false;
        }
        EntPaidTouchPointInfo entPaidTouchPointInfo = (EntPaidTouchPointInfo) obj;
        if (unknownFields().equals(entPaidTouchPointInfo.unknownFields()) && Internal.equals(this.suctionBottomInfo, entPaidTouchPointInfo.suctionBottomInfo)) {
            return true;
        }
        return false;
    }

    public EntPaidTouchPointInfo(SuctionBottomInfo suctionBottomInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.suctionBottomInfo = suctionBottomInfo;
    }
}
