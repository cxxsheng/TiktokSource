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
public final class EnterpriseImStruct extends Message<EnterpriseImStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("has_im_btn")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hasImBtn;

    @SerializedName("im_schema_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String imSchemaUrl;
    public static final Parcelable.Creator<EnterpriseImStruct> CREATOR = new C445510HSg(EnterpriseImStruct.class);
    public static final ProtoAdapter<EnterpriseImStruct> ADAPTER = new ProtoAdapter_EnterpriseImStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hasImBtn ? (byte) 1 : (byte) 0);
        parcel.writeString(this.imSchemaUrl);
    }

    public static final class ProtoAdapter_EnterpriseImStruct extends ProtoAdapter<EnterpriseImStruct> {
        public ProtoAdapter_EnterpriseImStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EnterpriseImStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EnterpriseImStruct enterpriseImStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(enterpriseImStruct.hasImBtn)) + ProtoAdapter.STRING.encodedSizeWithTag(2, enterpriseImStruct.imSchemaUrl) + enterpriseImStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EnterpriseImStruct decode(ProtoReader protoReader) {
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
                            builder.im_schema_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.has_im_btn(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EnterpriseImStruct enterpriseImStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(enterpriseImStruct.hasImBtn));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, enterpriseImStruct.imSchemaUrl);
            protoWriter.writeBytes(enterpriseImStruct.unknownFields());
        }
    }

    public EnterpriseImStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EnterpriseImStruct, Builder> {
        public boolean has_im_btn;
        public String im_schema_url;

        @Override // com.squareup.wire.Message.Builder
        public EnterpriseImStruct build() {
            return new EnterpriseImStruct(Boolean.valueOf(this.has_im_btn), this.im_schema_url, buildUnknownFields());
        }

        public Builder im_schema_url(String str) {
            this.im_schema_url = str;
            return this;
        }

        public Builder has_im_btn(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_im_btn = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.has_im_btn = this.hasImBtn;
        builder.im_schema_url = this.imSchemaUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hasImBtn), this.imSchemaUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", has_im_btn=");
        sb.append(this.hasImBtn);
        if (this.imSchemaUrl != null) {
            sb.append(", im_schema_url=");
            sb.append(this.imSchemaUrl);
        }
        sb.replace(0, 2, "EnterpriseImStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EnterpriseImStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasImBtn = z;
        this.imSchemaUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EnterpriseImStruct)) {
            return false;
        }
        EnterpriseImStruct enterpriseImStruct = (EnterpriseImStruct) obj;
        if (unknownFields().equals(enterpriseImStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.hasImBtn), Boolean.valueOf(enterpriseImStruct.hasImBtn)) && Internal.equals(this.imSchemaUrl, enterpriseImStruct.imSchemaUrl)) {
            return true;
        }
        return false;
    }

    public EnterpriseImStruct(Boolean bool, String str) {
        this(bool, str, ByteString.EMPTY);
    }

    public EnterpriseImStruct(Boolean bool, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hasImBtn = bool.booleanValue();
        this.imSchemaUrl = str;
    }
}
