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
public final class YummeRecReason extends Message<YummeRecReason, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("reason_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String reasonType;

    @SerializedName("reason_val")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String reasonVal;

    @SerializedName("show_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String showType;
    public static final Parcelable.Creator<YummeRecReason> CREATOR = new C445510HSg(YummeRecReason.class);
    public static final ProtoAdapter<YummeRecReason> ADAPTER = new ProtoAdapter_YummeRecReason();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.reasonType);
        parcel.writeString(this.showType);
        parcel.writeString(this.reasonVal);
    }

    public static final class ProtoAdapter_YummeRecReason extends ProtoAdapter<YummeRecReason> {
        public ProtoAdapter_YummeRecReason() {
            super(FieldEncoding.LENGTH_DELIMITED, YummeRecReason.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(YummeRecReason yummeRecReason) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, yummeRecReason.reasonType) + protoAdapter.encodedSizeWithTag(2, yummeRecReason.showType) + protoAdapter.encodedSizeWithTag(3, yummeRecReason.reasonVal) + yummeRecReason.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public YummeRecReason decode(ProtoReader protoReader) {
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
                                builder.reason_val(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.show_type(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.reason_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, YummeRecReason yummeRecReason) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, yummeRecReason.reasonType);
            protoAdapter.encodeWithTag(protoWriter, 2, yummeRecReason.showType);
            protoAdapter.encodeWithTag(protoWriter, 3, yummeRecReason.reasonVal);
            protoWriter.writeBytes(yummeRecReason.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<YummeRecReason, Builder> {
        public String reason_type;
        public String reason_val;
        public String show_type;

        @Override // com.squareup.wire.Message.Builder
        public YummeRecReason build() {
            return new YummeRecReason(this.reason_type, this.show_type, this.reason_val, buildUnknownFields());
        }

        public Builder reason_type(String str) {
            this.reason_type = str;
            return this;
        }

        public Builder reason_val(String str) {
            this.reason_val = str;
            return this;
        }

        public Builder show_type(String str) {
            this.show_type = str;
            return this;
        }
    }

    public YummeRecReason() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.reason_type = this.reasonType;
        builder.show_type = this.showType;
        builder.reason_val = this.reasonVal;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.reasonType, this.showType, this.reasonVal);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.reasonType != null) {
            sb.append(", reason_type=");
            sb.append(this.reasonType);
        }
        if (this.showType != null) {
            sb.append(", show_type=");
            sb.append(this.showType);
        }
        if (this.reasonVal != null) {
            sb.append(", reason_val=");
            sb.append(this.reasonVal);
        }
        sb.replace(0, 2, "YummeRecReason{");
        sb.append('}');
        return sb.toString();
    }

    public YummeRecReason(Parcel parcel) {
        super(parcel);
        this.reasonType = parcel.readString();
        this.showType = parcel.readString();
        this.reasonVal = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YummeRecReason)) {
            return false;
        }
        YummeRecReason yummeRecReason = (YummeRecReason) obj;
        if (unknownFields().equals(yummeRecReason.unknownFields()) && Internal.equals(this.reasonType, yummeRecReason.reasonType) && Internal.equals(this.showType, yummeRecReason.showType) && Internal.equals(this.reasonVal, yummeRecReason.reasonVal)) {
            return true;
        }
        return false;
    }

    public YummeRecReason(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public YummeRecReason(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.reasonType = str;
        this.showType = str2;
        this.reasonVal = str3;
    }
}
