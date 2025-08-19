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
public final class PrivacyInfoStruct extends Message<PrivacyInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("fail_info")
    @WireField(adapter = "com.ss.ugc.aweme.PrivacyFailInfoStruct#ADAPTER", tag = 2)
    public PrivacyFailInfoStruct failInfo;

    @SerializedName("level")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int level;
    public static final Parcelable.Creator<PrivacyInfoStruct> CREATOR = new C445510HSg(PrivacyInfoStruct.class);
    public static final ProtoAdapter<PrivacyInfoStruct> ADAPTER = new ProtoAdapter_PrivacyInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.level);
        parcel.writeParcelable(this.failInfo, i);
    }

    public static final class ProtoAdapter_PrivacyInfoStruct extends ProtoAdapter<PrivacyInfoStruct> {
        public ProtoAdapter_PrivacyInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PrivacyInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PrivacyInfoStruct privacyInfoStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(privacyInfoStruct.level)) + PrivacyFailInfoStruct.ADAPTER.encodedSizeWithTag(2, privacyInfoStruct.failInfo) + privacyInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PrivacyInfoStruct decode(ProtoReader protoReader) {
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
                            builder.fail_info(PrivacyFailInfoStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.level(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PrivacyInfoStruct privacyInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(privacyInfoStruct.level));
            PrivacyFailInfoStruct.ADAPTER.encodeWithTag(protoWriter, 2, privacyInfoStruct.failInfo);
            protoWriter.writeBytes(privacyInfoStruct.unknownFields());
        }
    }

    public PrivacyInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PrivacyInfoStruct, Builder> {
        public PrivacyFailInfoStruct fail_info;
        public int level;

        @Override // com.squareup.wire.Message.Builder
        public PrivacyInfoStruct build() {
            return new PrivacyInfoStruct(Integer.valueOf(this.level), this.fail_info, buildUnknownFields());
        }

        public Builder fail_info(PrivacyFailInfoStruct privacyFailInfoStruct) {
            this.fail_info = privacyFailInfoStruct;
            return this;
        }

        public Builder level(Integer num) {
            if (num == null) {
                return this;
            }
            this.level = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.level = this.level;
        builder.fail_info = this.failInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.level), this.failInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", level=");
        sb.append(this.level);
        if (this.failInfo != null) {
            sb.append(", fail_info=");
            sb.append(this.failInfo);
        }
        sb.replace(0, 2, "PrivacyInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PrivacyInfoStruct(Parcel parcel) {
        super(parcel);
        this.level = parcel.readInt();
        this.failInfo = (PrivacyFailInfoStruct) parcel.readParcelable(PrivacyFailInfoStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivacyInfoStruct)) {
            return false;
        }
        PrivacyInfoStruct privacyInfoStruct = (PrivacyInfoStruct) obj;
        if (unknownFields().equals(privacyInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.level), Integer.valueOf(privacyInfoStruct.level)) && Internal.equals(this.failInfo, privacyInfoStruct.failInfo)) {
            return true;
        }
        return false;
    }

    public PrivacyInfoStruct(Integer num, PrivacyFailInfoStruct privacyFailInfoStruct) {
        this(num, privacyFailInfoStruct, ByteString.EMPTY);
    }

    public PrivacyInfoStruct(Integer num, PrivacyFailInfoStruct privacyFailInfoStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.level = num.intValue();
        this.failInfo = privacyFailInfoStruct;
    }
}
