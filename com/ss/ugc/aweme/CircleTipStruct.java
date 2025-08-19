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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CircleTipStruct extends Message<CircleTipStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("common_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String commonSchema;

    @SerializedName("content_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int contentType;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("schema_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String schemaType;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("user_role")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int userRole;
    public static final Parcelable.Creator<CircleTipStruct> CREATOR = new C445510HSg(CircleTipStruct.class);
    public static final ProtoAdapter<CircleTipStruct> ADAPTER = new ProtoAdapter_CircleTipStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeInt(this.userRole);
        parcel.writeInt(this.contentType);
        parcel.writeString(this.commonSchema);
        parcel.writeString(this.text);
        parcel.writeString(this.schemaType);
    }

    public static final class ProtoAdapter_CircleTipStruct extends ProtoAdapter<CircleTipStruct> {
        public ProtoAdapter_CircleTipStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CircleTipStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CircleTipStruct circleTipStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, circleTipStruct.id) + protoAdapter.encodedSizeWithTag(2, circleTipStruct.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(circleTipStruct.userRole)) + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(circleTipStruct.contentType)) + protoAdapter.encodedSizeWithTag(5, circleTipStruct.commonSchema) + protoAdapter.encodedSizeWithTag(6, circleTipStruct.text) + protoAdapter.encodedSizeWithTag(7, circleTipStruct.schemaType) + circleTipStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CircleTipStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.user_role(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.content_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.common_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.schema_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CircleTipStruct circleTipStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, circleTipStruct.id);
            protoAdapter.encodeWithTag(protoWriter, 2, circleTipStruct.title);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(circleTipStruct.userRole));
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(circleTipStruct.contentType));
            protoAdapter.encodeWithTag(protoWriter, 5, circleTipStruct.commonSchema);
            protoAdapter.encodeWithTag(protoWriter, 6, circleTipStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 7, circleTipStruct.schemaType);
            protoWriter.writeBytes(circleTipStruct.unknownFields());
        }
    }

    public CircleTipStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CircleTipStruct, Builder> {
        public String common_schema;
        public int content_type;
        public String id;
        public String schema_type;
        public String text;
        public String title;
        public int user_role;

        @Override // com.squareup.wire.Message.Builder
        public CircleTipStruct build() {
            return new CircleTipStruct(this.id, this.title, Integer.valueOf(this.user_role), Integer.valueOf(this.content_type), this.common_schema, this.text, this.schema_type, buildUnknownFields());
        }

        public Builder common_schema(String str) {
            this.common_schema = str;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder schema_type(String str) {
            this.schema_type = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder content_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.content_type = num.intValue();
            return this;
        }

        public Builder user_role(Integer num) {
            if (num == null) {
                return this;
            }
            this.user_role = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.title = this.title;
        builder.user_role = this.userRole;
        builder.content_type = this.contentType;
        builder.common_schema = this.commonSchema;
        builder.text = this.text;
        builder.schema_type = this.schemaType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.title, Integer.valueOf(this.userRole), Integer.valueOf(this.contentType), this.commonSchema, this.text, this.schemaType);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", user_role=");
        sb.append(this.userRole);
        sb.append(", content_type=");
        sb.append(this.contentType);
        if (this.commonSchema != null) {
            sb.append(", common_schema=");
            sb.append(this.commonSchema);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.schemaType != null) {
            sb.append(", schema_type=");
            sb.append(this.schemaType);
        }
        sb.replace(0, 2, "CircleTipStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CircleTipStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.title = parcel.readString();
        this.userRole = parcel.readInt();
        this.contentType = parcel.readInt();
        this.commonSchema = parcel.readString();
        this.text = parcel.readString();
        this.schemaType = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CircleTipStruct)) {
            return false;
        }
        CircleTipStruct circleTipStruct = (CircleTipStruct) obj;
        if (unknownFields().equals(circleTipStruct.unknownFields()) && Internal.equals(this.id, circleTipStruct.id) && Internal.equals(this.title, circleTipStruct.title) && Internal.equals(Integer.valueOf(this.userRole), Integer.valueOf(circleTipStruct.userRole)) && Internal.equals(Integer.valueOf(this.contentType), Integer.valueOf(circleTipStruct.contentType)) && Internal.equals(this.commonSchema, circleTipStruct.commonSchema) && Internal.equals(this.text, circleTipStruct.text) && Internal.equals(this.schemaType, circleTipStruct.schemaType)) {
            return true;
        }
        return false;
    }

    public CircleTipStruct(String str, String str2, Integer num, Integer num2, String str3, String str4, String str5) {
        this(str, str2, num, num2, str3, str4, str5, ByteString.EMPTY);
    }

    public CircleTipStruct(String str, String str2, Integer num, Integer num2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.userRole = num.intValue();
        this.contentType = num2.intValue();
        this.commonSchema = str3;
        this.text = str4;
        this.schemaType = str5;
    }
}
