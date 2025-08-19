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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CommerceLabelStruct extends Message<CommerceLabelStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("label_header")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String labelHeader;

    @SerializedName("label_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel labelIcon;

    @SerializedName("label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String labelText;

    @SerializedName("label_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int labelType;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String schema;
    public static final Parcelable.Creator<CommerceLabelStruct> CREATOR = new C445510HSg(CommerceLabelStruct.class);
    public static final ProtoAdapter<CommerceLabelStruct> ADAPTER = new ProtoAdapter_CommerceLabelStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.labelType);
        parcel.writeParcelable(this.labelIcon, i);
        parcel.writeString(this.labelHeader);
        parcel.writeString(this.labelText);
        parcel.writeString(this.schema);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_CommerceLabelStruct extends ProtoAdapter<CommerceLabelStruct> {
        public ProtoAdapter_CommerceLabelStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommerceLabelStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommerceLabelStruct commerceLabelStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(commerceLabelStruct.labelType)) + UrlModel.ADAPTER.encodedSizeWithTag(2, commerceLabelStruct.labelIcon);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, commerceLabelStruct.labelHeader) + protoAdapter.encodedSizeWithTag(4, commerceLabelStruct.labelText) + protoAdapter.encodedSizeWithTag(5, commerceLabelStruct.schema) + protoAdapter.encodedSizeWithTag(6, commerceLabelStruct.extra) + commerceLabelStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommerceLabelStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.label_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.label_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.label_header(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.label_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CommerceLabelStruct commerceLabelStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(commerceLabelStruct.labelType));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, commerceLabelStruct.labelIcon);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, commerceLabelStruct.labelHeader);
            protoAdapter.encodeWithTag(protoWriter, 4, commerceLabelStruct.labelText);
            protoAdapter.encodeWithTag(protoWriter, 5, commerceLabelStruct.schema);
            protoAdapter.encodeWithTag(protoWriter, 6, commerceLabelStruct.extra);
            protoWriter.writeBytes(commerceLabelStruct.unknownFields());
        }
    }

    public CommerceLabelStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommerceLabelStruct, Builder> {
        public String extra;
        public String label_header;
        public UrlModel label_icon;
        public String label_text;
        public int label_type;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public CommerceLabelStruct build() {
            return new CommerceLabelStruct(Integer.valueOf(this.label_type), this.label_icon, this.label_header, this.label_text, this.schema, this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder label_header(String str) {
            this.label_header = str;
            return this;
        }

        public Builder label_icon(UrlModel urlModel) {
            this.label_icon = urlModel;
            return this;
        }

        public Builder label_text(String str) {
            this.label_text = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder label_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.label_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.labelType), this.labelIcon, this.labelHeader, this.labelText, this.schema, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.label_type = this.labelType;
        builder.label_icon = this.labelIcon;
        builder.label_header = this.labelHeader;
        builder.label_text = this.labelText;
        builder.schema = this.schema;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", label_type=");
        sb.append(this.labelType);
        if (this.labelIcon != null) {
            sb.append(", label_icon=");
            sb.append(this.labelIcon);
        }
        if (this.labelHeader != null) {
            sb.append(", label_header=");
            sb.append(this.labelHeader);
        }
        if (this.labelText != null) {
            sb.append(", label_text=");
            sb.append(this.labelText);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "CommerceLabelStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommerceLabelStruct(Parcel parcel) {
        super(parcel);
        this.labelType = parcel.readInt();
        this.labelIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.labelHeader = parcel.readString();
        this.labelText = parcel.readString();
        this.schema = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommerceLabelStruct)) {
            return false;
        }
        CommerceLabelStruct commerceLabelStruct = (CommerceLabelStruct) obj;
        if (unknownFields().equals(commerceLabelStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.labelType), Integer.valueOf(commerceLabelStruct.labelType)) && Internal.equals(this.labelIcon, commerceLabelStruct.labelIcon) && Internal.equals(this.labelHeader, commerceLabelStruct.labelHeader) && Internal.equals(this.labelText, commerceLabelStruct.labelText) && Internal.equals(this.schema, commerceLabelStruct.schema) && Internal.equals(this.extra, commerceLabelStruct.extra)) {
            return true;
        }
        return false;
    }

    public CommerceLabelStruct(Integer num, UrlModel urlModel, String str, String str2, String str3, String str4) {
        this(num, urlModel, str, str2, str3, str4, ByteString.EMPTY);
    }

    public CommerceLabelStruct(Integer num, UrlModel urlModel, String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.labelType = num.intValue();
        this.labelIcon = urlModel;
        this.labelHeader = str;
        this.labelText = str2;
        this.schema = str3;
        this.extra = str4;
    }
}
