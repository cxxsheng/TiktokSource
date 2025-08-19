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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class HotTrendsLabelStruct extends Message<HotTrendsLabelStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_left_top_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String bgLeftTopColor;

    @SerializedName("bg_right_bottom_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String bgRightBottomColor;

    @SerializedName("hotspot_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long hotspotId;

    @SerializedName("jump_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String jumpSchema;

    @SerializedName("label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String labelText;

    @SerializedName("left_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel leftIcon;

    @SerializedName("right_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 5)
    public UrlModel rightIcon;
    public static final Parcelable.Creator<HotTrendsLabelStruct> CREATOR = new C445510HSg(HotTrendsLabelStruct.class);
    public static final ProtoAdapter<HotTrendsLabelStruct> ADAPTER = new ProtoAdapter_HotTrendsLabelStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.hotspotId);
        parcel.writeString(this.bgLeftTopColor);
        parcel.writeString(this.bgRightBottomColor);
        parcel.writeParcelable(this.leftIcon, i);
        parcel.writeParcelable(this.rightIcon, i);
        parcel.writeString(this.labelText);
        parcel.writeString(this.jumpSchema);
    }

    public static final class ProtoAdapter_HotTrendsLabelStruct extends ProtoAdapter<HotTrendsLabelStruct> {
        public ProtoAdapter_HotTrendsLabelStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, HotTrendsLabelStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotTrendsLabelStruct hotTrendsLabelStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(hotTrendsLabelStruct.hotspotId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, hotTrendsLabelStruct.bgLeftTopColor) + protoAdapter.encodedSizeWithTag(3, hotTrendsLabelStruct.bgRightBottomColor);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, hotTrendsLabelStruct.leftIcon) + protoAdapter2.encodedSizeWithTag(5, hotTrendsLabelStruct.rightIcon) + protoAdapter.encodedSizeWithTag(6, hotTrendsLabelStruct.labelText) + protoAdapter.encodedSizeWithTag(7, hotTrendsLabelStruct.jumpSchema) + hotTrendsLabelStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotTrendsLabelStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.hotspot_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.bg_left_top_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.bg_right_bottom_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.left_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.right_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.label_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.jump_schema(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, HotTrendsLabelStruct hotTrendsLabelStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(hotTrendsLabelStruct.hotspotId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, hotTrendsLabelStruct.bgLeftTopColor);
            protoAdapter.encodeWithTag(protoWriter, 3, hotTrendsLabelStruct.bgRightBottomColor);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 4, hotTrendsLabelStruct.leftIcon);
            protoAdapter2.encodeWithTag(protoWriter, 5, hotTrendsLabelStruct.rightIcon);
            protoAdapter.encodeWithTag(protoWriter, 6, hotTrendsLabelStruct.labelText);
            protoAdapter.encodeWithTag(protoWriter, 7, hotTrendsLabelStruct.jumpSchema);
            protoWriter.writeBytes(hotTrendsLabelStruct.unknownFields());
        }
    }

    public HotTrendsLabelStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HotTrendsLabelStruct, Builder> {
        public String bg_left_top_color;
        public String bg_right_bottom_color;
        public long hotspot_id;
        public String jump_schema;
        public String label_text;
        public UrlModel left_icon;
        public UrlModel right_icon;

        @Override // com.squareup.wire.Message.Builder
        public HotTrendsLabelStruct build() {
            return new HotTrendsLabelStruct(Long.valueOf(this.hotspot_id), this.bg_left_top_color, this.bg_right_bottom_color, this.left_icon, this.right_icon, this.label_text, this.jump_schema, buildUnknownFields());
        }

        public Builder bg_left_top_color(String str) {
            this.bg_left_top_color = str;
            return this;
        }

        public Builder bg_right_bottom_color(String str) {
            this.bg_right_bottom_color = str;
            return this;
        }

        public Builder jump_schema(String str) {
            this.jump_schema = str;
            return this;
        }

        public Builder label_text(String str) {
            this.label_text = str;
            return this;
        }

        public Builder left_icon(UrlModel urlModel) {
            this.left_icon = urlModel;
            return this;
        }

        public Builder right_icon(UrlModel urlModel) {
            this.right_icon = urlModel;
            return this;
        }

        public Builder hotspot_id(Long l) {
            if (l == null) {
                return this;
            }
            this.hotspot_id = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.hotspotId), this.bgLeftTopColor, this.bgRightBottomColor, this.leftIcon, this.rightIcon, this.labelText, this.jumpSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.hotspot_id = this.hotspotId;
        builder.bg_left_top_color = this.bgLeftTopColor;
        builder.bg_right_bottom_color = this.bgRightBottomColor;
        builder.left_icon = this.leftIcon;
        builder.right_icon = this.rightIcon;
        builder.label_text = this.labelText;
        builder.jump_schema = this.jumpSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", hotspot_id=");
        sb.append(this.hotspotId);
        if (this.bgLeftTopColor != null) {
            sb.append(", bg_left_top_color=");
            sb.append(this.bgLeftTopColor);
        }
        if (this.bgRightBottomColor != null) {
            sb.append(", bg_right_bottom_color=");
            sb.append(this.bgRightBottomColor);
        }
        if (this.leftIcon != null) {
            sb.append(", left_icon=");
            sb.append(this.leftIcon);
        }
        if (this.rightIcon != null) {
            sb.append(", right_icon=");
            sb.append(this.rightIcon);
        }
        if (this.labelText != null) {
            sb.append(", label_text=");
            sb.append(this.labelText);
        }
        if (this.jumpSchema != null) {
            sb.append(", jump_schema=");
            sb.append(this.jumpSchema);
        }
        sb.replace(0, 2, "HotTrendsLabelStruct{");
        sb.append('}');
        return sb.toString();
    }

    public HotTrendsLabelStruct(Parcel parcel) {
        super(parcel);
        this.hotspotId = parcel.readLong();
        this.bgLeftTopColor = parcel.readString();
        this.bgRightBottomColor = parcel.readString();
        this.leftIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.rightIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.labelText = parcel.readString();
        this.jumpSchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotTrendsLabelStruct)) {
            return false;
        }
        HotTrendsLabelStruct hotTrendsLabelStruct = (HotTrendsLabelStruct) obj;
        if (unknownFields().equals(hotTrendsLabelStruct.unknownFields()) && Internal.equals(Long.valueOf(this.hotspotId), Long.valueOf(hotTrendsLabelStruct.hotspotId)) && Internal.equals(this.bgLeftTopColor, hotTrendsLabelStruct.bgLeftTopColor) && Internal.equals(this.bgRightBottomColor, hotTrendsLabelStruct.bgRightBottomColor) && Internal.equals(this.leftIcon, hotTrendsLabelStruct.leftIcon) && Internal.equals(this.rightIcon, hotTrendsLabelStruct.rightIcon) && Internal.equals(this.labelText, hotTrendsLabelStruct.labelText) && Internal.equals(this.jumpSchema, hotTrendsLabelStruct.jumpSchema)) {
            return true;
        }
        return false;
    }

    public HotTrendsLabelStruct(Long l, String str, String str2, UrlModel urlModel, UrlModel urlModel2, String str3, String str4) {
        this(l, str, str2, urlModel, urlModel2, str3, str4, ByteString.EMPTY);
    }

    public HotTrendsLabelStruct(Long l, String str, String str2, UrlModel urlModel, UrlModel urlModel2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hotspotId = l.longValue();
        this.bgLeftTopColor = str;
        this.bgRightBottomColor = str2;
        this.leftIcon = urlModel;
        this.rightIcon = urlModel2;
        this.labelText = str3;
        this.jumpSchema = str4;
    }
}
