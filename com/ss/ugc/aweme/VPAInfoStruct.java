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
public final class VPAInfoStruct extends Message<VPAInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("show_info_bar_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int showInfoBarType;

    @SerializedName("show_opt_out_button")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showOptOutButton;
    public static final Parcelable.Creator<VPAInfoStruct> CREATOR = new C445510HSg(VPAInfoStruct.class);
    public static final ProtoAdapter<VPAInfoStruct> ADAPTER = new ProtoAdapter_VPAInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showOptOutButton ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showInfoBarType);
    }

    public static final class ProtoAdapter_VPAInfoStruct extends ProtoAdapter<VPAInfoStruct> {
        public ProtoAdapter_VPAInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, VPAInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VPAInfoStruct vPAInfoStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(vPAInfoStruct.showOptOutButton)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(vPAInfoStruct.showInfoBarType)) + vPAInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VPAInfoStruct decode(ProtoReader protoReader) {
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
                            builder.show_info_bar_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.show_opt_out_button(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VPAInfoStruct vPAInfoStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(vPAInfoStruct.showOptOutButton));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(vPAInfoStruct.showInfoBarType));
            protoWriter.writeBytes(vPAInfoStruct.unknownFields());
        }
    }

    public VPAInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VPAInfoStruct, Builder> {
        public int show_info_bar_type;
        public boolean show_opt_out_button;

        @Override // com.squareup.wire.Message.Builder
        public VPAInfoStruct build() {
            return new VPAInfoStruct(Boolean.valueOf(this.show_opt_out_button), Integer.valueOf(this.show_info_bar_type), buildUnknownFields());
        }

        public Builder show_info_bar_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_info_bar_type = num.intValue();
            return this;
        }

        public Builder show_opt_out_button(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_opt_out_button = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_opt_out_button = this.showOptOutButton;
        builder.show_info_bar_type = this.showInfoBarType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showOptOutButton), Integer.valueOf(this.showInfoBarType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_opt_out_button=");
        sb.append(this.showOptOutButton);
        sb.append(", show_info_bar_type=");
        sb.append(this.showInfoBarType);
        sb.replace(0, 2, "VPAInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public VPAInfoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showOptOutButton = z;
        this.showInfoBarType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VPAInfoStruct)) {
            return false;
        }
        VPAInfoStruct vPAInfoStruct = (VPAInfoStruct) obj;
        if (unknownFields().equals(vPAInfoStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.showOptOutButton), Boolean.valueOf(vPAInfoStruct.showOptOutButton)) && Internal.equals(Integer.valueOf(this.showInfoBarType), Integer.valueOf(vPAInfoStruct.showInfoBarType))) {
            return true;
        }
        return false;
    }

    public VPAInfoStruct(Boolean bool, Integer num) {
        this(bool, num, ByteString.EMPTY);
    }

    public VPAInfoStruct(Boolean bool, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showOptOutButton = bool.booleanValue();
        this.showInfoBarType = num.intValue();
    }
}
