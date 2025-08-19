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

/* loaded from: classes49.dex */
public final class RelatedVideoExtraStruct extends Message<RelatedVideoExtraStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cover_bg_color")
    @WireField(adapter = "com.ss.ugc.aweme.FallCardCoverBgColor#ADAPTER", tag = 8)
    public FallCardCoverBgColor coverBgColor;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String desc;

    @SerializedName("diversion_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String diversionSchema;

    @SerializedName("diversion_schema_uninstall")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String diversionSchemaUninstall;

    @SerializedName("label_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String labelName;

    @SerializedName("label_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String labelType;

    @SerializedName("querys")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String querys;

    @SerializedName("related_item_diversion_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int relatedItemDiversionType;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String source;

    @SerializedName("tags")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String tags;
    public static final Parcelable.Creator<RelatedVideoExtraStruct> CREATOR = new C445510HSg(RelatedVideoExtraStruct.class);
    public static final ProtoAdapter<RelatedVideoExtraStruct> ADAPTER = new ProtoAdapter_RelatedVideoExtraStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.labelName);
        parcel.writeString(this.labelType);
        parcel.writeString(this.querys);
        parcel.writeString(this.tags);
        parcel.writeInt(this.relatedItemDiversionType);
        parcel.writeString(this.diversionSchema);
        parcel.writeString(this.diversionSchemaUninstall);
        parcel.writeParcelable(this.coverBgColor, i);
        parcel.writeString(this.source);
        parcel.writeString(this.desc);
    }

    public static final class ProtoAdapter_RelatedVideoExtraStruct extends ProtoAdapter<RelatedVideoExtraStruct> {
        public ProtoAdapter_RelatedVideoExtraStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedVideoExtraStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedVideoExtraStruct relatedVideoExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, relatedVideoExtraStruct.labelName) + protoAdapter.encodedSizeWithTag(2, relatedVideoExtraStruct.labelType) + protoAdapter.encodedSizeWithTag(3, relatedVideoExtraStruct.querys) + protoAdapter.encodedSizeWithTag(4, relatedVideoExtraStruct.tags) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(relatedVideoExtraStruct.relatedItemDiversionType)) + protoAdapter.encodedSizeWithTag(6, relatedVideoExtraStruct.diversionSchema) + protoAdapter.encodedSizeWithTag(7, relatedVideoExtraStruct.diversionSchemaUninstall) + FallCardCoverBgColor.ADAPTER.encodedSizeWithTag(8, relatedVideoExtraStruct.coverBgColor) + protoAdapter.encodedSizeWithTag(9, relatedVideoExtraStruct.source) + protoAdapter.encodedSizeWithTag(10, relatedVideoExtraStruct.desc) + relatedVideoExtraStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedVideoExtraStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.label_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.label_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.querys(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.tags(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.related_item_diversion_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.diversion_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.diversion_schema_uninstall(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.cover_bg_color(FallCardCoverBgColor.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RelatedVideoExtraStruct relatedVideoExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, relatedVideoExtraStruct.labelName);
            protoAdapter.encodeWithTag(protoWriter, 2, relatedVideoExtraStruct.labelType);
            protoAdapter.encodeWithTag(protoWriter, 3, relatedVideoExtraStruct.querys);
            protoAdapter.encodeWithTag(protoWriter, 4, relatedVideoExtraStruct.tags);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(relatedVideoExtraStruct.relatedItemDiversionType));
            protoAdapter.encodeWithTag(protoWriter, 6, relatedVideoExtraStruct.diversionSchema);
            protoAdapter.encodeWithTag(protoWriter, 7, relatedVideoExtraStruct.diversionSchemaUninstall);
            FallCardCoverBgColor.ADAPTER.encodeWithTag(protoWriter, 8, relatedVideoExtraStruct.coverBgColor);
            protoAdapter.encodeWithTag(protoWriter, 9, relatedVideoExtraStruct.source);
            protoAdapter.encodeWithTag(protoWriter, 10, relatedVideoExtraStruct.desc);
            protoWriter.writeBytes(relatedVideoExtraStruct.unknownFields());
        }
    }

    public RelatedVideoExtraStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedVideoExtraStruct, Builder> {
        public FallCardCoverBgColor cover_bg_color;
        public String desc;
        public String diversion_schema;
        public String diversion_schema_uninstall;
        public String label_name;
        public String label_type;
        public String querys;
        public int related_item_diversion_type;
        public String source;
        public String tags;

        @Override // com.squareup.wire.Message.Builder
        public RelatedVideoExtraStruct build() {
            return new RelatedVideoExtraStruct(this.label_name, this.label_type, this.querys, this.tags, Integer.valueOf(this.related_item_diversion_type), this.diversion_schema, this.diversion_schema_uninstall, this.cover_bg_color, this.source, this.desc, buildUnknownFields());
        }

        public Builder cover_bg_color(FallCardCoverBgColor fallCardCoverBgColor) {
            this.cover_bg_color = fallCardCoverBgColor;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder diversion_schema(String str) {
            this.diversion_schema = str;
            return this;
        }

        public Builder diversion_schema_uninstall(String str) {
            this.diversion_schema_uninstall = str;
            return this;
        }

        public Builder label_name(String str) {
            this.label_name = str;
            return this;
        }

        public Builder label_type(String str) {
            this.label_type = str;
            return this;
        }

        public Builder querys(String str) {
            this.querys = str;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder tags(String str) {
            this.tags = str;
            return this;
        }

        public Builder related_item_diversion_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.related_item_diversion_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.label_name = this.labelName;
        builder.label_type = this.labelType;
        builder.querys = this.querys;
        builder.tags = this.tags;
        builder.related_item_diversion_type = this.relatedItemDiversionType;
        builder.diversion_schema = this.diversionSchema;
        builder.diversion_schema_uninstall = this.diversionSchemaUninstall;
        builder.cover_bg_color = this.coverBgColor;
        builder.source = this.source;
        builder.desc = this.desc;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.labelName, this.labelType, this.querys, this.tags, Integer.valueOf(this.relatedItemDiversionType), this.diversionSchema, this.diversionSchemaUninstall, this.coverBgColor, this.source, this.desc);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.labelName != null) {
            sb.append(", label_name=");
            sb.append(this.labelName);
        }
        if (this.labelType != null) {
            sb.append(", label_type=");
            sb.append(this.labelType);
        }
        if (this.querys != null) {
            sb.append(", querys=");
            sb.append(this.querys);
        }
        if (this.tags != null) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        sb.append(", related_item_diversion_type=");
        sb.append(this.relatedItemDiversionType);
        if (this.diversionSchema != null) {
            sb.append(", diversion_schema=");
            sb.append(this.diversionSchema);
        }
        if (this.diversionSchemaUninstall != null) {
            sb.append(", diversion_schema_uninstall=");
            sb.append(this.diversionSchemaUninstall);
        }
        if (this.coverBgColor != null) {
            sb.append(", cover_bg_color=");
            sb.append(this.coverBgColor);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        sb.replace(0, 2, "RelatedVideoExtraStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedVideoExtraStruct(Parcel parcel) {
        super(parcel);
        this.labelName = parcel.readString();
        this.labelType = parcel.readString();
        this.querys = parcel.readString();
        this.tags = parcel.readString();
        this.relatedItemDiversionType = parcel.readInt();
        this.diversionSchema = parcel.readString();
        this.diversionSchemaUninstall = parcel.readString();
        this.coverBgColor = (FallCardCoverBgColor) parcel.readParcelable(FallCardCoverBgColor.class.getClassLoader());
        this.source = parcel.readString();
        this.desc = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedVideoExtraStruct)) {
            return false;
        }
        RelatedVideoExtraStruct relatedVideoExtraStruct = (RelatedVideoExtraStruct) obj;
        if (unknownFields().equals(relatedVideoExtraStruct.unknownFields()) && Internal.equals(this.labelName, relatedVideoExtraStruct.labelName) && Internal.equals(this.labelType, relatedVideoExtraStruct.labelType) && Internal.equals(this.querys, relatedVideoExtraStruct.querys) && Internal.equals(this.tags, relatedVideoExtraStruct.tags) && Internal.equals(Integer.valueOf(this.relatedItemDiversionType), Integer.valueOf(relatedVideoExtraStruct.relatedItemDiversionType)) && Internal.equals(this.diversionSchema, relatedVideoExtraStruct.diversionSchema) && Internal.equals(this.diversionSchemaUninstall, relatedVideoExtraStruct.diversionSchemaUninstall) && Internal.equals(this.coverBgColor, relatedVideoExtraStruct.coverBgColor) && Internal.equals(this.source, relatedVideoExtraStruct.source) && Internal.equals(this.desc, relatedVideoExtraStruct.desc)) {
            return true;
        }
        return false;
    }

    public RelatedVideoExtraStruct(String str, String str2, String str3, String str4, Integer num, String str5, String str6, FallCardCoverBgColor fallCardCoverBgColor, String str7, String str8) {
        this(str, str2, str3, str4, num, str5, str6, fallCardCoverBgColor, str7, str8, ByteString.EMPTY);
    }

    public RelatedVideoExtraStruct(String str, String str2, String str3, String str4, Integer num, String str5, String str6, FallCardCoverBgColor fallCardCoverBgColor, String str7, String str8, ByteString byteString) {
        super(ADAPTER, byteString);
        this.labelName = str;
        this.labelType = str2;
        this.querys = str3;
        this.tags = str4;
        this.relatedItemDiversionType = num.intValue();
        this.diversionSchema = str5;
        this.diversionSchemaUninstall = str6;
        this.coverBgColor = fallCardCoverBgColor;
        this.source = str7;
        this.desc = str8;
    }
}
