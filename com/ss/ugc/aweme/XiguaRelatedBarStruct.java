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

/* loaded from: classes40.dex */
public final class XiguaRelatedBarStruct extends Message<XiguaRelatedBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("dy_group_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public long dyGroupId;

    @SerializedName("dy_user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public long dyUserId;

    @SerializedName("group_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public long groupId;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel icon;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("jump_confirm_param")
    @WireField(adapter = "com.ss.ugc.aweme.JumpConfirmParam#ADAPTER", tag = 14)
    public JumpConfirmParam jumpConfirmParam;

    @SerializedName("jump_confirm_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String jumpConfirmTitle;

    @SerializedName("open_app_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String openAppSchema;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String openUrl;

    @SerializedName("right_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String rightDesc;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int type;

    @SerializedName("user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public long userId;

    @SerializedName("video_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public String videoType;
    public static final Parcelable.Creator<XiguaRelatedBarStruct> CREATOR = new C445510HSg(XiguaRelatedBarStruct.class);
    public static final ProtoAdapter<XiguaRelatedBarStruct> ADAPTER = new ProtoAdapter_XiguaRelatedBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.openUrl);
        parcel.writeInt(this.type);
        parcel.writeString(this.openAppSchema);
        parcel.writeString(this.rightDesc);
        parcel.writeString(this.jumpConfirmTitle);
        parcel.writeLong(this.groupId);
        parcel.writeLong(this.userId);
        parcel.writeLong(this.dyGroupId);
        parcel.writeLong(this.dyUserId);
        parcel.writeString(this.videoType);
        parcel.writeParcelable(this.jumpConfirmParam, i);
    }

    public static final class ProtoAdapter_XiguaRelatedBarStruct extends ProtoAdapter<XiguaRelatedBarStruct> {
        public ProtoAdapter_XiguaRelatedBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, XiguaRelatedBarStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public XiguaRelatedBarStruct decode(ProtoReader protoReader) {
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
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.open_app_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.right_desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.jump_confirm_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.group_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.dy_group_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.dy_user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 13:
                            builder.video_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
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
        public int encodedSize(XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, xiguaRelatedBarStruct.id) + UrlModel.ADAPTER.encodedSizeWithTag(2, xiguaRelatedBarStruct.icon) + protoAdapter.encodedSizeWithTag(3, xiguaRelatedBarStruct.title) + protoAdapter.encodedSizeWithTag(4, xiguaRelatedBarStruct.openUrl) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(xiguaRelatedBarStruct.type)) + protoAdapter.encodedSizeWithTag(6, xiguaRelatedBarStruct.openAppSchema) + protoAdapter.encodedSizeWithTag(7, xiguaRelatedBarStruct.rightDesc) + protoAdapter.encodedSizeWithTag(8, xiguaRelatedBarStruct.jumpConfirmTitle);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(9, Long.valueOf(xiguaRelatedBarStruct.groupId)) + protoAdapter2.encodedSizeWithTag(10, Long.valueOf(xiguaRelatedBarStruct.userId)) + protoAdapter2.encodedSizeWithTag(11, Long.valueOf(xiguaRelatedBarStruct.dyGroupId)) + protoAdapter2.encodedSizeWithTag(12, Long.valueOf(xiguaRelatedBarStruct.dyUserId)) + protoAdapter.encodedSizeWithTag(13, xiguaRelatedBarStruct.videoType) + JumpConfirmParam.ADAPTER.encodedSizeWithTag(14, xiguaRelatedBarStruct.jumpConfirmParam) + xiguaRelatedBarStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, XiguaRelatedBarStruct xiguaRelatedBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, xiguaRelatedBarStruct.id);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, xiguaRelatedBarStruct.icon);
            protoAdapter.encodeWithTag(protoWriter, 3, xiguaRelatedBarStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 4, xiguaRelatedBarStruct.openUrl);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(xiguaRelatedBarStruct.type));
            protoAdapter.encodeWithTag(protoWriter, 6, xiguaRelatedBarStruct.openAppSchema);
            protoAdapter.encodeWithTag(protoWriter, 7, xiguaRelatedBarStruct.rightDesc);
            protoAdapter.encodeWithTag(protoWriter, 8, xiguaRelatedBarStruct.jumpConfirmTitle);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 9, Long.valueOf(xiguaRelatedBarStruct.groupId));
            protoAdapter2.encodeWithTag(protoWriter, 10, Long.valueOf(xiguaRelatedBarStruct.userId));
            protoAdapter2.encodeWithTag(protoWriter, 11, Long.valueOf(xiguaRelatedBarStruct.dyGroupId));
            protoAdapter2.encodeWithTag(protoWriter, 12, Long.valueOf(xiguaRelatedBarStruct.dyUserId));
            protoAdapter.encodeWithTag(protoWriter, 13, xiguaRelatedBarStruct.videoType);
            JumpConfirmParam.ADAPTER.encodeWithTag(protoWriter, 14, xiguaRelatedBarStruct.jumpConfirmParam);
            protoWriter.writeBytes(xiguaRelatedBarStruct.unknownFields());
        }
    }

    public XiguaRelatedBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<XiguaRelatedBarStruct, Builder> {
        public long dy_group_id;
        public long dy_user_id;
        public long group_id;
        public UrlModel icon;
        public String id;
        public JumpConfirmParam jump_confirm_param;
        public String jump_confirm_title;
        public String open_app_schema;
        public String open_url;
        public String right_desc;
        public String title;
        public int type;
        public long user_id;
        public String video_type;

        @Override // com.squareup.wire.Message.Builder
        public XiguaRelatedBarStruct build() {
            return new XiguaRelatedBarStruct(this.id, this.icon, this.title, this.open_url, Integer.valueOf(this.type), this.open_app_schema, this.right_desc, this.jump_confirm_title, Long.valueOf(this.group_id), Long.valueOf(this.user_id), Long.valueOf(this.dy_group_id), Long.valueOf(this.dy_user_id), this.video_type, this.jump_confirm_param, buildUnknownFields());
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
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

        public Builder open_app_schema(String str) {
            this.open_app_schema = str;
            return this;
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }

        public Builder right_desc(String str) {
            this.right_desc = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder video_type(String str) {
            this.video_type = str;
            return this;
        }

        public Builder dy_group_id(Long l) {
            if (l == null) {
                return this;
            }
            this.dy_group_id = l.longValue();
            return this;
        }

        public Builder dy_user_id(Long l) {
            if (l == null) {
                return this;
            }
            this.dy_user_id = l.longValue();
            return this;
        }

        public Builder group_id(Long l) {
            if (l == null) {
                return this;
            }
            this.group_id = l.longValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }

        public Builder user_id(Long l) {
            if (l == null) {
                return this;
            }
            this.user_id = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.icon, this.title, this.openUrl, Integer.valueOf(this.type), this.openAppSchema, this.rightDesc, this.jumpConfirmTitle, Long.valueOf(this.groupId), Long.valueOf(this.userId), Long.valueOf(this.dyGroupId), Long.valueOf(this.dyUserId), this.videoType, this.jumpConfirmParam);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.icon = this.icon;
        builder.title = this.title;
        builder.open_url = this.openUrl;
        builder.type = this.type;
        builder.open_app_schema = this.openAppSchema;
        builder.right_desc = this.rightDesc;
        builder.jump_confirm_title = this.jumpConfirmTitle;
        builder.group_id = this.groupId;
        builder.user_id = this.userId;
        builder.dy_group_id = this.dyGroupId;
        builder.dy_user_id = this.dyUserId;
        builder.video_type = this.videoType;
        builder.jump_confirm_param = this.jumpConfirmParam;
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
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.openUrl != null) {
            sb.append(", open_url=");
            sb.append(this.openUrl);
        }
        sb.append(", type=");
        sb.append(this.type);
        if (this.openAppSchema != null) {
            sb.append(", open_app_schema=");
            sb.append(this.openAppSchema);
        }
        if (this.rightDesc != null) {
            sb.append(", right_desc=");
            sb.append(this.rightDesc);
        }
        if (this.jumpConfirmTitle != null) {
            sb.append(", jump_confirm_title=");
            sb.append(this.jumpConfirmTitle);
        }
        sb.append(", group_id=");
        sb.append(this.groupId);
        sb.append(", user_id=");
        sb.append(this.userId);
        sb.append(", dy_group_id=");
        sb.append(this.dyGroupId);
        sb.append(", dy_user_id=");
        sb.append(this.dyUserId);
        if (this.videoType != null) {
            sb.append(", video_type=");
            sb.append(this.videoType);
        }
        if (this.jumpConfirmParam != null) {
            sb.append(", jump_confirm_param=");
            sb.append(this.jumpConfirmParam);
        }
        sb.replace(0, 2, "XiguaRelatedBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public XiguaRelatedBarStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.openUrl = parcel.readString();
        this.type = parcel.readInt();
        this.openAppSchema = parcel.readString();
        this.rightDesc = parcel.readString();
        this.jumpConfirmTitle = parcel.readString();
        this.groupId = parcel.readLong();
        this.userId = parcel.readLong();
        this.dyGroupId = parcel.readLong();
        this.dyUserId = parcel.readLong();
        this.videoType = parcel.readString();
        this.jumpConfirmParam = (JumpConfirmParam) parcel.readParcelable(JumpConfirmParam.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof XiguaRelatedBarStruct)) {
            return false;
        }
        XiguaRelatedBarStruct xiguaRelatedBarStruct = (XiguaRelatedBarStruct) obj;
        if (unknownFields().equals(xiguaRelatedBarStruct.unknownFields()) && Internal.equals(this.id, xiguaRelatedBarStruct.id) && Internal.equals(this.icon, xiguaRelatedBarStruct.icon) && Internal.equals(this.title, xiguaRelatedBarStruct.title) && Internal.equals(this.openUrl, xiguaRelatedBarStruct.openUrl) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(xiguaRelatedBarStruct.type)) && Internal.equals(this.openAppSchema, xiguaRelatedBarStruct.openAppSchema) && Internal.equals(this.rightDesc, xiguaRelatedBarStruct.rightDesc) && Internal.equals(this.jumpConfirmTitle, xiguaRelatedBarStruct.jumpConfirmTitle) && Internal.equals(Long.valueOf(this.groupId), Long.valueOf(xiguaRelatedBarStruct.groupId)) && Internal.equals(Long.valueOf(this.userId), Long.valueOf(xiguaRelatedBarStruct.userId)) && Internal.equals(Long.valueOf(this.dyGroupId), Long.valueOf(xiguaRelatedBarStruct.dyGroupId)) && Internal.equals(Long.valueOf(this.dyUserId), Long.valueOf(xiguaRelatedBarStruct.dyUserId)) && Internal.equals(this.videoType, xiguaRelatedBarStruct.videoType) && Internal.equals(this.jumpConfirmParam, xiguaRelatedBarStruct.jumpConfirmParam)) {
            return true;
        }
        return false;
    }

    public XiguaRelatedBarStruct(String str, UrlModel urlModel, String str2, String str3, Integer num, String str4, String str5, String str6, Long l, Long l2, Long l3, Long l4, String str7, JumpConfirmParam jumpConfirmParam) {
        this(str, urlModel, str2, str3, num, str4, str5, str6, l, l2, l3, l4, str7, jumpConfirmParam, ByteString.EMPTY);
    }

    public XiguaRelatedBarStruct(String str, UrlModel urlModel, String str2, String str3, Integer num, String str4, String str5, String str6, Long l, Long l2, Long l3, Long l4, String str7, JumpConfirmParam jumpConfirmParam, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.icon = urlModel;
        this.title = str2;
        this.openUrl = str3;
        this.type = num.intValue();
        this.openAppSchema = str4;
        this.rightDesc = str5;
        this.jumpConfirmTitle = str6;
        this.groupId = l.longValue();
        this.userId = l2.longValue();
        this.dyGroupId = l3.longValue();
        this.dyUserId = l4.longValue();
        this.videoType = str7;
        this.jumpConfirmParam = jumpConfirmParam;
    }
}
