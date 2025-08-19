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

/* loaded from: classes40.dex */
public final class RelatedVideoStruct extends Message<RelatedVideoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("aweme_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String awemeId;

    @SerializedName("bar_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String barName;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String extra;

    @SerializedName("item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String itemId;

    @SerializedName("jump_confirm_param")
    @WireField(adapter = "com.ss.ugc.aweme.JumpConfirmParam#ADAPTER", tag = 11)
    public JumpConfirmParam jumpConfirmParam;

    @SerializedName("jump_confirm_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String jumpConfirmTitle;

    @SerializedName("jump_style")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int jumpStyle;

    @SerializedName("jump_xigua_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int jumpXiguaType;

    @SerializedName("show_bar")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showBar;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String source;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int type;
    public static final Parcelable.Creator<RelatedVideoStruct> CREATOR = new C445510HSg(RelatedVideoStruct.class);
    public static final ProtoAdapter<RelatedVideoStruct> ADAPTER = new ProtoAdapter_RelatedVideoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showBar ? (byte) 1 : (byte) 0);
        parcel.writeString(this.barName);
        parcel.writeString(this.itemId);
        parcel.writeString(this.awemeId);
        parcel.writeString(this.source);
        parcel.writeInt(this.jumpStyle);
        parcel.writeInt(this.type);
        parcel.writeString(this.extra);
        parcel.writeString(this.jumpConfirmTitle);
        parcel.writeInt(this.jumpXiguaType);
        parcel.writeParcelable(this.jumpConfirmParam, i);
    }

    public static final class ProtoAdapter_RelatedVideoStruct extends ProtoAdapter<RelatedVideoStruct> {
        public ProtoAdapter_RelatedVideoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedVideoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedVideoStruct relatedVideoStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(relatedVideoStruct.showBar));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, relatedVideoStruct.barName) + protoAdapter.encodedSizeWithTag(3, relatedVideoStruct.itemId) + protoAdapter.encodedSizeWithTag(4, relatedVideoStruct.awemeId) + protoAdapter.encodedSizeWithTag(5, relatedVideoStruct.source);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(relatedVideoStruct.jumpStyle)) + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(relatedVideoStruct.type)) + protoAdapter.encodedSizeWithTag(8, relatedVideoStruct.extra) + protoAdapter.encodedSizeWithTag(9, relatedVideoStruct.jumpConfirmTitle) + protoAdapter2.encodedSizeWithTag(10, Integer.valueOf(relatedVideoStruct.jumpXiguaType)) + JumpConfirmParam.ADAPTER.encodedSizeWithTag(11, relatedVideoStruct.jumpConfirmParam) + relatedVideoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedVideoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.show_bar(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.bar_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.item_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.aweme_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.jump_style(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.jump_confirm_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.jump_xigua_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                            builder.jump_confirm_param(JumpConfirmParam.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RelatedVideoStruct relatedVideoStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(relatedVideoStruct.showBar));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, relatedVideoStruct.barName);
            protoAdapter.encodeWithTag(protoWriter, 3, relatedVideoStruct.itemId);
            protoAdapter.encodeWithTag(protoWriter, 4, relatedVideoStruct.awemeId);
            protoAdapter.encodeWithTag(protoWriter, 5, relatedVideoStruct.source);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(relatedVideoStruct.jumpStyle));
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(relatedVideoStruct.type));
            protoAdapter.encodeWithTag(protoWriter, 8, relatedVideoStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 9, relatedVideoStruct.jumpConfirmTitle);
            protoAdapter2.encodeWithTag(protoWriter, 10, Integer.valueOf(relatedVideoStruct.jumpXiguaType));
            JumpConfirmParam.ADAPTER.encodeWithTag(protoWriter, 11, relatedVideoStruct.jumpConfirmParam);
            protoWriter.writeBytes(relatedVideoStruct.unknownFields());
        }
    }

    public RelatedVideoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedVideoStruct, Builder> {
        public String aweme_id;
        public String bar_name;
        public String extra;
        public String item_id;
        public JumpConfirmParam jump_confirm_param;
        public String jump_confirm_title;
        public int jump_style;
        public int jump_xigua_type;
        public boolean show_bar;
        public String source;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public RelatedVideoStruct build() {
            return new RelatedVideoStruct(Boolean.valueOf(this.show_bar), this.bar_name, this.item_id, this.aweme_id, this.source, Integer.valueOf(this.jump_style), Integer.valueOf(this.type), this.extra, this.jump_confirm_title, Integer.valueOf(this.jump_xigua_type), this.jump_confirm_param, buildUnknownFields());
        }

        public Builder aweme_id(String str) {
            this.aweme_id = str;
            return this;
        }

        public Builder bar_name(String str) {
            this.bar_name = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder item_id(String str) {
            this.item_id = str;
            return this;
        }

        public Builder jump_confirm_param(JumpConfirmParam jumpConfirmParam) {
            this.jump_confirm_param = jumpConfirmParam;
            return this;
        }

        public Builder jump_confirm_title(String str) {
            this.jump_confirm_title = str;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder jump_style(Integer num) {
            if (num == null) {
                return this;
            }
            this.jump_style = num.intValue();
            return this;
        }

        public Builder jump_xigua_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.jump_xigua_type = num.intValue();
            return this;
        }

        public Builder show_bar(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_bar = bool.booleanValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_bar = this.showBar;
        builder.bar_name = this.barName;
        builder.item_id = this.itemId;
        builder.aweme_id = this.awemeId;
        builder.source = this.source;
        builder.jump_style = this.jumpStyle;
        builder.type = this.type;
        builder.extra = this.extra;
        builder.jump_confirm_title = this.jumpConfirmTitle;
        builder.jump_xigua_type = this.jumpXiguaType;
        builder.jump_confirm_param = this.jumpConfirmParam;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showBar), this.barName, this.itemId, this.awemeId, this.source, Integer.valueOf(this.jumpStyle), Integer.valueOf(this.type), this.extra, this.jumpConfirmTitle, Integer.valueOf(this.jumpXiguaType), this.jumpConfirmParam);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_bar=");
        sb.append(this.showBar);
        if (this.barName != null) {
            sb.append(", bar_name=");
            sb.append(this.barName);
        }
        if (this.itemId != null) {
            sb.append(", item_id=");
            sb.append(this.itemId);
        }
        if (this.awemeId != null) {
            sb.append(", aweme_id=");
            sb.append(this.awemeId);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        sb.append(", jump_style=");
        sb.append(this.jumpStyle);
        sb.append(", type=");
        sb.append(this.type);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.jumpConfirmTitle != null) {
            sb.append(", jump_confirm_title=");
            sb.append(this.jumpConfirmTitle);
        }
        sb.append(", jump_xigua_type=");
        sb.append(this.jumpXiguaType);
        if (this.jumpConfirmParam != null) {
            sb.append(", jump_confirm_param=");
            sb.append(this.jumpConfirmParam);
        }
        sb.replace(0, 2, "RelatedVideoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedVideoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showBar = z;
        this.barName = parcel.readString();
        this.itemId = parcel.readString();
        this.awemeId = parcel.readString();
        this.source = parcel.readString();
        this.jumpStyle = parcel.readInt();
        this.type = parcel.readInt();
        this.extra = parcel.readString();
        this.jumpConfirmTitle = parcel.readString();
        this.jumpXiguaType = parcel.readInt();
        this.jumpConfirmParam = (JumpConfirmParam) parcel.readParcelable(JumpConfirmParam.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedVideoStruct)) {
            return false;
        }
        RelatedVideoStruct relatedVideoStruct = (RelatedVideoStruct) obj;
        if (unknownFields().equals(relatedVideoStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.showBar), Boolean.valueOf(relatedVideoStruct.showBar)) && Internal.equals(this.barName, relatedVideoStruct.barName) && Internal.equals(this.itemId, relatedVideoStruct.itemId) && Internal.equals(this.awemeId, relatedVideoStruct.awemeId) && Internal.equals(this.source, relatedVideoStruct.source) && Internal.equals(Integer.valueOf(this.jumpStyle), Integer.valueOf(relatedVideoStruct.jumpStyle)) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(relatedVideoStruct.type)) && Internal.equals(this.extra, relatedVideoStruct.extra) && Internal.equals(this.jumpConfirmTitle, relatedVideoStruct.jumpConfirmTitle) && Internal.equals(Integer.valueOf(this.jumpXiguaType), Integer.valueOf(relatedVideoStruct.jumpXiguaType)) && Internal.equals(this.jumpConfirmParam, relatedVideoStruct.jumpConfirmParam)) {
            return true;
        }
        return false;
    }

    public RelatedVideoStruct(Boolean bool, String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, Integer num3, JumpConfirmParam jumpConfirmParam) {
        this(bool, str, str2, str3, str4, num, num2, str5, str6, num3, jumpConfirmParam, ByteString.EMPTY);
    }

    public RelatedVideoStruct(Boolean bool, String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, Integer num3, JumpConfirmParam jumpConfirmParam, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showBar = bool.booleanValue();
        this.barName = str;
        this.itemId = str2;
        this.awemeId = str3;
        this.source = str4;
        this.jumpStyle = num.intValue();
        this.type = num2.intValue();
        this.extra = str5;
        this.jumpConfirmTitle = str6;
        this.jumpXiguaType = num3.intValue();
        this.jumpConfirmParam = jumpConfirmParam;
    }
}
