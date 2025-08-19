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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class JumpTabInfoStruct extends Message<JumpTabInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("app_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String appSchema;

    @SerializedName("applet_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String appletSchema;

    @SerializedName("biz_scene")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public int bizScene;

    @SerializedName("client_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String clientExtra;

    @SerializedName("icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 7)
    public UrlModel iconUrl;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String id;

    @SerializedName("insert_aweme_ids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public List<Long> insertAwemeIds;

    @SerializedName("jump_confirm_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String jumpConfirmTitle;

    @SerializedName("sort_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String sortExtra;

    @SerializedName("strategy_value")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 5)
    public int strategyValue;

    @SerializedName("style_value")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 6)
    public int styleValue;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String title;
    public static final Parcelable.Creator<JumpTabInfoStruct> CREATOR = new C445510HSg(JumpTabInfoStruct.class);
    public static final ProtoAdapter<JumpTabInfoStruct> ADAPTER = new ProtoAdapter_JumpTabInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.text);
        parcel.writeInt(this.bizScene);
        parcel.writeInt(this.strategyValue);
        parcel.writeInt(this.styleValue);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.appletSchema);
        parcel.writeString(this.jumpConfirmTitle);
        parcel.writeString(this.appSchema);
        parcel.writeList(this.insertAwemeIds);
        parcel.writeString(this.sortExtra);
        parcel.writeString(this.clientExtra);
    }

    public static final class ProtoAdapter_JumpTabInfoStruct extends ProtoAdapter<JumpTabInfoStruct> {
        public ProtoAdapter_JumpTabInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, JumpTabInfoStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public JumpTabInfoStruct decode(ProtoReader protoReader) {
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
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.biz_scene(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.strategy_value(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.style_value(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.icon_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.applet_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.jump_confirm_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.app_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.insert_aweme_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.sort_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.client_extra(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(JumpTabInfoStruct jumpTabInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, jumpTabInfoStruct.id) + protoAdapter.encodedSizeWithTag(2, jumpTabInfoStruct.title) + protoAdapter.encodedSizeWithTag(3, jumpTabInfoStruct.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(jumpTabInfoStruct.bizScene)) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(jumpTabInfoStruct.strategyValue)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(jumpTabInfoStruct.styleValue)) + UrlModel.ADAPTER.encodedSizeWithTag(7, jumpTabInfoStruct.iconUrl) + protoAdapter.encodedSizeWithTag(8, jumpTabInfoStruct.appletSchema) + protoAdapter.encodedSizeWithTag(9, jumpTabInfoStruct.jumpConfirmTitle) + protoAdapter.encodedSizeWithTag(10, jumpTabInfoStruct.appSchema) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(11, jumpTabInfoStruct.insertAwemeIds) + protoAdapter.encodedSizeWithTag(12, jumpTabInfoStruct.sortExtra) + protoAdapter.encodedSizeWithTag(13, jumpTabInfoStruct.clientExtra) + jumpTabInfoStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, JumpTabInfoStruct jumpTabInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, jumpTabInfoStruct.id);
            protoAdapter.encodeWithTag(protoWriter, 2, jumpTabInfoStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 3, jumpTabInfoStruct.text);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(jumpTabInfoStruct.bizScene));
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(jumpTabInfoStruct.strategyValue));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(jumpTabInfoStruct.styleValue));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 7, jumpTabInfoStruct.iconUrl);
            protoAdapter.encodeWithTag(protoWriter, 8, jumpTabInfoStruct.appletSchema);
            protoAdapter.encodeWithTag(protoWriter, 9, jumpTabInfoStruct.jumpConfirmTitle);
            protoAdapter.encodeWithTag(protoWriter, 10, jumpTabInfoStruct.appSchema);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 11, jumpTabInfoStruct.insertAwemeIds);
            protoAdapter.encodeWithTag(protoWriter, 12, jumpTabInfoStruct.sortExtra);
            protoAdapter.encodeWithTag(protoWriter, 13, jumpTabInfoStruct.clientExtra);
            protoWriter.writeBytes(jumpTabInfoStruct.unknownFields());
        }
    }

    public JumpTabInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<JumpTabInfoStruct, Builder> {
        public String app_schema;
        public String applet_schema;
        public int biz_scene;
        public String client_extra;
        public UrlModel icon_url;
        public String id;
        public List<Long> insert_aweme_ids = Internal.newMutableList();
        public String jump_confirm_title;
        public String sort_extra;
        public int strategy_value;
        public int style_value;
        public String text;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public JumpTabInfoStruct build() {
            return new JumpTabInfoStruct(this.id, this.title, this.text, Integer.valueOf(this.biz_scene), Integer.valueOf(this.strategy_value), Integer.valueOf(this.style_value), this.icon_url, this.applet_schema, this.jump_confirm_title, this.app_schema, this.insert_aweme_ids, this.sort_extra, this.client_extra, buildUnknownFields());
        }

        public Builder app_schema(String str) {
            this.app_schema = str;
            return this;
        }

        public Builder applet_schema(String str) {
            this.applet_schema = str;
            return this;
        }

        public Builder client_extra(String str) {
            this.client_extra = str;
            return this;
        }

        public Builder icon_url(UrlModel urlModel) {
            this.icon_url = urlModel;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder jump_confirm_title(String str) {
            this.jump_confirm_title = str;
            return this;
        }

        public Builder sort_extra(String str) {
            this.sort_extra = str;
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

        public Builder insert_aweme_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.insert_aweme_ids = list;
            return this;
        }

        public Builder biz_scene(Integer num) {
            if (num == null) {
                return this;
            }
            this.biz_scene = num.intValue();
            return this;
        }

        public Builder strategy_value(Integer num) {
            if (num == null) {
                return this;
            }
            this.strategy_value = num.intValue();
            return this;
        }

        public Builder style_value(Integer num) {
            if (num == null) {
                return this;
            }
            this.style_value = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.title, this.text, Integer.valueOf(this.bizScene), Integer.valueOf(this.strategyValue), Integer.valueOf(this.styleValue), this.iconUrl, this.appletSchema, this.jumpConfirmTitle, this.appSchema, this.insertAwemeIds, this.sortExtra, this.clientExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.title = this.title;
        builder.text = this.text;
        builder.biz_scene = this.bizScene;
        builder.strategy_value = this.strategyValue;
        builder.style_value = this.styleValue;
        builder.icon_url = this.iconUrl;
        builder.applet_schema = this.appletSchema;
        builder.jump_confirm_title = this.jumpConfirmTitle;
        builder.app_schema = this.appSchema;
        builder.insert_aweme_ids = Internal.copyOf("insertAwemeIds", this.insertAwemeIds);
        builder.sort_extra = this.sortExtra;
        builder.client_extra = this.clientExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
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
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.append(", biz_scene=");
        sb.append(this.bizScene);
        sb.append(", strategy_value=");
        sb.append(this.strategyValue);
        sb.append(", style_value=");
        sb.append(this.styleValue);
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        if (this.appletSchema != null) {
            sb.append(", applet_schema=");
            sb.append(this.appletSchema);
        }
        if (this.jumpConfirmTitle != null) {
            sb.append(", jump_confirm_title=");
            sb.append(this.jumpConfirmTitle);
        }
        if (this.appSchema != null) {
            sb.append(", app_schema=");
            sb.append(this.appSchema);
        }
        List<Long> list = this.insertAwemeIds;
        if (list != null && !list.isEmpty()) {
            sb.append(", insert_aweme_ids=");
            sb.append(this.insertAwemeIds);
        }
        if (this.sortExtra != null) {
            sb.append(", sort_extra=");
            sb.append(this.sortExtra);
        }
        if (this.clientExtra != null) {
            sb.append(", client_extra=");
            sb.append(this.clientExtra);
        }
        sb.replace(0, 2, "JumpTabInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public JumpTabInfoStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.title = parcel.readString();
        this.text = parcel.readString();
        this.bizScene = parcel.readInt();
        this.strategyValue = parcel.readInt();
        this.styleValue = parcel.readInt();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.appletSchema = parcel.readString();
        this.jumpConfirmTitle = parcel.readString();
        this.appSchema = parcel.readString();
        this.insertAwemeIds = parcel.readArrayList(JumpTabInfoStruct.class.getClassLoader());
        this.sortExtra = parcel.readString();
        this.clientExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JumpTabInfoStruct)) {
            return false;
        }
        JumpTabInfoStruct jumpTabInfoStruct = (JumpTabInfoStruct) obj;
        if (unknownFields().equals(jumpTabInfoStruct.unknownFields()) && Internal.equals(this.id, jumpTabInfoStruct.id) && Internal.equals(this.title, jumpTabInfoStruct.title) && Internal.equals(this.text, jumpTabInfoStruct.text) && Internal.equals(Integer.valueOf(this.bizScene), Integer.valueOf(jumpTabInfoStruct.bizScene)) && Internal.equals(Integer.valueOf(this.strategyValue), Integer.valueOf(jumpTabInfoStruct.strategyValue)) && Internal.equals(Integer.valueOf(this.styleValue), Integer.valueOf(jumpTabInfoStruct.styleValue)) && Internal.equals(this.iconUrl, jumpTabInfoStruct.iconUrl) && Internal.equals(this.appletSchema, jumpTabInfoStruct.appletSchema) && Internal.equals(this.jumpConfirmTitle, jumpTabInfoStruct.jumpConfirmTitle) && Internal.equals(this.appSchema, jumpTabInfoStruct.appSchema) && Internal.equals(this.insertAwemeIds, jumpTabInfoStruct.insertAwemeIds) && Internal.equals(this.sortExtra, jumpTabInfoStruct.sortExtra) && Internal.equals(this.clientExtra, jumpTabInfoStruct.clientExtra)) {
            return true;
        }
        return false;
    }

    public JumpTabInfoStruct(String str, String str2, String str3, Integer num, Integer num2, Integer num3, UrlModel urlModel, String str4, String str5, String str6, List<Long> list, String str7, String str8) {
        this(str, str2, str3, num, num2, num3, urlModel, str4, str5, str6, list, str7, str8, ByteString.EMPTY);
    }

    public JumpTabInfoStruct(String str, String str2, String str3, Integer num, Integer num2, Integer num3, UrlModel urlModel, String str4, String str5, String str6, List<Long> list, String str7, String str8, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.text = str3;
        this.bizScene = num.intValue();
        this.strategyValue = num2.intValue();
        this.styleValue = num3.intValue();
        this.iconUrl = urlModel;
        this.appletSchema = str4;
        this.jumpConfirmTitle = str5;
        this.appSchema = str6;
        this.insertAwemeIds = Internal.immutableCopyOf("insertAwemeIds", list);
        this.sortExtra = str7;
        this.clientExtra = str8;
    }
}
