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
public final class BtnPropertyStruct extends Message<BtnPropertyStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("btn_icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String btnIcon;

    @SerializedName("btn_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String btnSchema;

    @SerializedName("btn_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String btnText;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int status;
    public static final Parcelable.Creator<BtnPropertyStruct> CREATOR = new C445510HSg(BtnPropertyStruct.class);
    public static final ProtoAdapter<BtnPropertyStruct> ADAPTER = new ProtoAdapter_BtnPropertyStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.btnText);
        parcel.writeString(this.btnSchema);
        parcel.writeInt(this.status);
        parcel.writeString(this.btnIcon);
    }

    public static final class ProtoAdapter_BtnPropertyStruct extends ProtoAdapter<BtnPropertyStruct> {
        public ProtoAdapter_BtnPropertyStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, BtnPropertyStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BtnPropertyStruct btnPropertyStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, btnPropertyStruct.btnText) + protoAdapter.encodedSizeWithTag(2, btnPropertyStruct.btnSchema) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(btnPropertyStruct.status)) + protoAdapter.encodedSizeWithTag(4, btnPropertyStruct.btnIcon) + btnPropertyStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BtnPropertyStruct decode(ProtoReader protoReader) {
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
                                    builder.btn_icon(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.status(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.btn_schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.btn_text(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BtnPropertyStruct btnPropertyStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, btnPropertyStruct.btnText);
            protoAdapter.encodeWithTag(protoWriter, 2, btnPropertyStruct.btnSchema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(btnPropertyStruct.status));
            protoAdapter.encodeWithTag(protoWriter, 4, btnPropertyStruct.btnIcon);
            protoWriter.writeBytes(btnPropertyStruct.unknownFields());
        }
    }

    public BtnPropertyStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BtnPropertyStruct, Builder> {
        public String btn_icon;
        public String btn_schema;
        public String btn_text;
        public int status;

        @Override // com.squareup.wire.Message.Builder
        public BtnPropertyStruct build() {
            return new BtnPropertyStruct(this.btn_text, this.btn_schema, Integer.valueOf(this.status), this.btn_icon, buildUnknownFields());
        }

        public Builder btn_icon(String str) {
            this.btn_icon = str;
            return this;
        }

        public Builder btn_schema(String str) {
            this.btn_schema = str;
            return this;
        }

        public Builder btn_text(String str) {
            this.btn_text = str;
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.btn_text = this.btnText;
        builder.btn_schema = this.btnSchema;
        builder.status = this.status;
        builder.btn_icon = this.btnIcon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.btnText, this.btnSchema, Integer.valueOf(this.status), this.btnIcon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.btnText != null) {
            sb.append(", btn_text=");
            sb.append(this.btnText);
        }
        if (this.btnSchema != null) {
            sb.append(", btn_schema=");
            sb.append(this.btnSchema);
        }
        sb.append(", status=");
        sb.append(this.status);
        if (this.btnIcon != null) {
            sb.append(", btn_icon=");
            sb.append(this.btnIcon);
        }
        sb.replace(0, 2, "BtnPropertyStruct{");
        sb.append('}');
        return sb.toString();
    }

    public BtnPropertyStruct(Parcel parcel) {
        super(parcel);
        this.btnText = parcel.readString();
        this.btnSchema = parcel.readString();
        this.status = parcel.readInt();
        this.btnIcon = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BtnPropertyStruct)) {
            return false;
        }
        BtnPropertyStruct btnPropertyStruct = (BtnPropertyStruct) obj;
        if (unknownFields().equals(btnPropertyStruct.unknownFields()) && Internal.equals(this.btnText, btnPropertyStruct.btnText) && Internal.equals(this.btnSchema, btnPropertyStruct.btnSchema) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(btnPropertyStruct.status)) && Internal.equals(this.btnIcon, btnPropertyStruct.btnIcon)) {
            return true;
        }
        return false;
    }

    public BtnPropertyStruct(String str, String str2, Integer num, String str3) {
        this(str, str2, num, str3, ByteString.EMPTY);
    }

    public BtnPropertyStruct(String str, String str2, Integer num, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.btnText = str;
        this.btnSchema = str2;
        this.status = num.intValue();
        this.btnIcon = str3;
    }
}
