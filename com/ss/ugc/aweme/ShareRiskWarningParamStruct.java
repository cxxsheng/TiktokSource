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
public final class ShareRiskWarningParamStruct extends Message<ShareRiskWarningParamStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String key;

    @SerializedName("param_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int paramType;

    @SerializedName("target")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public String target;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String text;
    public static final Parcelable.Creator<ShareRiskWarningParamStruct> CREATOR = new C445510HSg(ShareRiskWarningParamStruct.class);
    public static final ProtoAdapter<ShareRiskWarningParamStruct> ADAPTER = new ProtoAdapter_ShareRiskWarningParamStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.paramType);
        parcel.writeString(this.key);
        parcel.writeString(this.text);
        parcel.writeString(this.target);
    }

    public static final class ProtoAdapter_ShareRiskWarningParamStruct extends ProtoAdapter<ShareRiskWarningParamStruct> {
        public ProtoAdapter_ShareRiskWarningParamStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ShareRiskWarningParamStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ShareRiskWarningParamStruct shareRiskWarningParamStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(shareRiskWarningParamStruct.paramType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, shareRiskWarningParamStruct.key) + protoAdapter.encodedSizeWithTag(3, shareRiskWarningParamStruct.text) + protoAdapter.encodedSizeWithTag(4, shareRiskWarningParamStruct.target) + shareRiskWarningParamStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ShareRiskWarningParamStruct decode(ProtoReader protoReader) {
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
                                    builder.target(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.text(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.key(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.param_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ShareRiskWarningParamStruct shareRiskWarningParamStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(shareRiskWarningParamStruct.paramType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, shareRiskWarningParamStruct.key);
            protoAdapter.encodeWithTag(protoWriter, 3, shareRiskWarningParamStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 4, shareRiskWarningParamStruct.target);
            protoWriter.writeBytes(shareRiskWarningParamStruct.unknownFields());
        }
    }

    public ShareRiskWarningParamStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ShareRiskWarningParamStruct, Builder> {
        public String key;
        public int param_type;
        public String target;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public ShareRiskWarningParamStruct build() {
            return new ShareRiskWarningParamStruct(Integer.valueOf(this.param_type), this.key, this.text, this.target, buildUnknownFields());
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder target(String str) {
            this.target = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder param_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.param_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.param_type = this.paramType;
        builder.key = this.key;
        builder.text = this.text;
        builder.target = this.target;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.paramType), this.key, this.text, this.target);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", param_type=");
        sb.append(this.paramType);
        if (this.key != null) {
            sb.append(", key=");
            sb.append(this.key);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.target != null) {
            sb.append(", target=");
            sb.append(this.target);
        }
        sb.replace(0, 2, "ShareRiskWarningParamStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ShareRiskWarningParamStruct(Parcel parcel) {
        super(parcel);
        this.paramType = parcel.readInt();
        this.key = parcel.readString();
        this.text = parcel.readString();
        this.target = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShareRiskWarningParamStruct)) {
            return false;
        }
        ShareRiskWarningParamStruct shareRiskWarningParamStruct = (ShareRiskWarningParamStruct) obj;
        if (unknownFields().equals(shareRiskWarningParamStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.paramType), Integer.valueOf(shareRiskWarningParamStruct.paramType)) && Internal.equals(this.key, shareRiskWarningParamStruct.key) && Internal.equals(this.text, shareRiskWarningParamStruct.text) && Internal.equals(this.target, shareRiskWarningParamStruct.target)) {
            return true;
        }
        return false;
    }

    public ShareRiskWarningParamStruct(Integer num, String str, String str2, String str3) {
        this(num, str, str2, str3, ByteString.EMPTY);
    }

    public ShareRiskWarningParamStruct(Integer num, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.paramType = num.intValue();
        this.key = str;
        this.text = str2;
        this.target = str3;
    }
}
