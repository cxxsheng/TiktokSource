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
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class PrivacyFailInfoStruct extends Message<PrivacyFailInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("code")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int code;

    @SerializedName("msg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String msg;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String reason;
    public static final Parcelable.Creator<PrivacyFailInfoStruct> CREATOR = new C445510HSg(PrivacyFailInfoStruct.class);
    public static final ProtoAdapter<PrivacyFailInfoStruct> ADAPTER = new ProtoAdapter_PrivacyFailInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.code);
        parcel.writeString(this.reason);
        parcel.writeString(this.msg);
    }

    public static final class ProtoAdapter_PrivacyFailInfoStruct extends ProtoAdapter<PrivacyFailInfoStruct> {
        public ProtoAdapter_PrivacyFailInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PrivacyFailInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PrivacyFailInfoStruct privacyFailInfoStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(privacyFailInfoStruct.code));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, privacyFailInfoStruct.reason) + protoAdapter.encodedSizeWithTag(3, privacyFailInfoStruct.msg) + privacyFailInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PrivacyFailInfoStruct decode(ProtoReader protoReader) {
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
                                builder.msg(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.reason(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.code(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PrivacyFailInfoStruct privacyFailInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(privacyFailInfoStruct.code));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, privacyFailInfoStruct.reason);
            protoAdapter.encodeWithTag(protoWriter, 3, privacyFailInfoStruct.msg);
            protoWriter.writeBytes(privacyFailInfoStruct.unknownFields());
        }
    }

    public PrivacyFailInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PrivacyFailInfoStruct, Builder> {
        public int code;
        public String msg;
        public String reason;

        @Override // com.squareup.wire.Message.Builder
        public PrivacyFailInfoStruct build() {
            return new PrivacyFailInfoStruct(Integer.valueOf(this.code), this.reason, this.msg, buildUnknownFields());
        }

        public Builder msg(String str) {
            this.msg = str;
            return this;
        }

        public Builder reason(String str) {
            this.reason = str;
            return this;
        }

        public Builder code(Integer num) {
            if (num == null) {
                return this;
            }
            this.code = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.code = this.code;
        builder.reason = this.reason;
        builder.msg = this.msg;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.code), this.reason, this.msg);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", code=");
        sb.append(this.code);
        if (this.reason != null) {
            sb.append(", reason=");
            sb.append(this.reason);
        }
        if (this.msg != null) {
            sb.append(", msg=");
            sb.append(this.msg);
        }
        sb.replace(0, 2, "PrivacyFailInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PrivacyFailInfoStruct(Parcel parcel) {
        super(parcel);
        this.code = parcel.readInt();
        this.reason = parcel.readString();
        this.msg = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivacyFailInfoStruct)) {
            return false;
        }
        PrivacyFailInfoStruct privacyFailInfoStruct = (PrivacyFailInfoStruct) obj;
        if (unknownFields().equals(privacyFailInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.code), Integer.valueOf(privacyFailInfoStruct.code)) && Internal.equals(this.reason, privacyFailInfoStruct.reason) && Internal.equals(this.msg, privacyFailInfoStruct.msg)) {
            return true;
        }
        return false;
    }

    public PrivacyFailInfoStruct(Integer num, String str, String str2) {
        this(num, str, str2, ByteString.EMPTY);
    }

    public PrivacyFailInfoStruct(Integer num, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.code = num.intValue();
        this.reason = str;
        this.msg = str2;
    }
}
