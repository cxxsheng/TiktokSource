package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class NewFaceStickerStruct extends Message<NewFaceStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar_large")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 16)
    public UrlModel avatarLarge;

    @SerializedName("avatar_medium")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 15)
    public UrlModel avatarMedium;

    @SerializedName("avatar_thumb")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 14)
    public UrlModel avatarThumb;

    @SerializedName("children")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> children;

    @SerializedName("commerce_sticker")
    @WireField(adapter = "com.ss.ugc.aweme.CommerceStickerStruct#ADAPTER", tag = 12)
    public CommerceStickerStruct commerceSticker;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String desc;

    @SerializedName("effect_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String effectId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public String extra;

    @SerializedName("icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel iconUrl;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("is_favorite")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public boolean isFavorite;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;

    @SerializedName("owner_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String ownerId;

    @SerializedName("owner_nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String ownerNickname;

    @SerializedName("sec_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 19)
    public String secUid;

    @SerializedName("share_info")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.share.ShareInfo#ADAPTER", tag = 10)
    public ShareInfo shareInfo;

    @SerializedName("tags")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public List<String> tags;

    @SerializedName("user_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int userCount;

    @SerializedName("vv_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = MotionEventCompat.AXIS_LTRIGGER)
    public long vvCount;
    public static final Parcelable.Creator<NewFaceStickerStruct> CREATOR = new C445510HSg(NewFaceStickerStruct.class);
    public static final ProtoAdapter<NewFaceStickerStruct> ADAPTER = new ProtoAdapter_NewFaceStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeStringList(this.children);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.ownerId);
        parcel.writeString(this.ownerNickname);
        parcel.writeInt(this.userCount);
        parcel.writeString(this.desc);
        parcel.writeString(this.effectId);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeByte(this.isFavorite ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.commerceSticker, i);
        parcel.writeStringList(this.tags);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeParcelable(this.avatarMedium, i);
        parcel.writeParcelable(this.avatarLarge, i);
        parcel.writeLong(this.vvCount);
        parcel.writeString(this.extra);
        parcel.writeString(this.secUid);
    }

    public static final class ProtoAdapter_NewFaceStickerStruct extends ProtoAdapter<NewFaceStickerStruct> {
        public ProtoAdapter_NewFaceStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, NewFaceStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NewFaceStickerStruct newFaceStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, newFaceStickerStruct.id) + protoAdapter.encodedSizeWithTag(2, newFaceStickerStruct.name) + protoAdapter.asRepeated().encodedSizeWithTag(3, newFaceStickerStruct.children);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, newFaceStickerStruct.iconUrl) + protoAdapter.encodedSizeWithTag(5, newFaceStickerStruct.ownerId) + protoAdapter.encodedSizeWithTag(6, newFaceStickerStruct.ownerNickname) + ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(newFaceStickerStruct.userCount)) + protoAdapter.encodedSizeWithTag(8, newFaceStickerStruct.desc) + protoAdapter.encodedSizeWithTag(9, newFaceStickerStruct.effectId) + ShareInfo.ADAPTER.encodedSizeWithTag(10, newFaceStickerStruct.shareInfo) + ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(newFaceStickerStruct.isFavorite)) + CommerceStickerStruct.ADAPTER.encodedSizeWithTag(12, newFaceStickerStruct.commerceSticker) + protoAdapter.asRepeated().encodedSizeWithTag(13, newFaceStickerStruct.tags) + protoAdapter2.encodedSizeWithTag(14, newFaceStickerStruct.avatarThumb) + protoAdapter2.encodedSizeWithTag(15, newFaceStickerStruct.avatarMedium) + protoAdapter2.encodedSizeWithTag(16, newFaceStickerStruct.avatarLarge) + ProtoAdapter.INT64.encodedSizeWithTag(17, Long.valueOf(newFaceStickerStruct.vvCount)) + protoAdapter.encodedSizeWithTag(18, newFaceStickerStruct.extra) + protoAdapter.encodedSizeWithTag(19, newFaceStickerStruct.secUid) + newFaceStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NewFaceStickerStruct decode(ProtoReader protoReader) {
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
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.children.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.icon_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.owner_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.owner_nickname(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.user_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.effect_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.share_info(ShareInfo.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.is_favorite(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 12:
                            builder.commerce_sticker(CommerceStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 13:
                            builder.tags.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.avatar_thumb(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 15:
                            builder.avatar_medium(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 16:
                            builder.avatar_large(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.vv_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 18:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 19:
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, NewFaceStickerStruct newFaceStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, newFaceStickerStruct.id);
            protoAdapter.encodeWithTag(protoWriter, 2, newFaceStickerStruct.name);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, newFaceStickerStruct.children);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 4, newFaceStickerStruct.iconUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, newFaceStickerStruct.ownerId);
            protoAdapter.encodeWithTag(protoWriter, 6, newFaceStickerStruct.ownerNickname);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(newFaceStickerStruct.userCount));
            protoAdapter.encodeWithTag(protoWriter, 8, newFaceStickerStruct.desc);
            protoAdapter.encodeWithTag(protoWriter, 9, newFaceStickerStruct.effectId);
            ShareInfo.ADAPTER.encodeWithTag(protoWriter, 10, newFaceStickerStruct.shareInfo);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(newFaceStickerStruct.isFavorite));
            CommerceStickerStruct.ADAPTER.encodeWithTag(protoWriter, 12, newFaceStickerStruct.commerceSticker);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 13, newFaceStickerStruct.tags);
            protoAdapter2.encodeWithTag(protoWriter, 14, newFaceStickerStruct.avatarThumb);
            protoAdapter2.encodeWithTag(protoWriter, 15, newFaceStickerStruct.avatarMedium);
            protoAdapter2.encodeWithTag(protoWriter, 16, newFaceStickerStruct.avatarLarge);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 17, Long.valueOf(newFaceStickerStruct.vvCount));
            protoAdapter.encodeWithTag(protoWriter, 18, newFaceStickerStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 19, newFaceStickerStruct.secUid);
            protoWriter.writeBytes(newFaceStickerStruct.unknownFields());
        }
    }

    public NewFaceStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<NewFaceStickerStruct, Builder> {
        public UrlModel avatar_large;
        public UrlModel avatar_medium;
        public UrlModel avatar_thumb;
        public CommerceStickerStruct commerce_sticker;
        public String desc;
        public String effect_id;
        public String extra;
        public UrlModel icon_url;
        public String id;
        public boolean is_favorite;
        public String name;
        public String owner_id;
        public String owner_nickname;
        public String sec_uid;
        public ShareInfo share_info;
        public int user_count;
        public long vv_count;
        public List<String> children = Internal.newMutableList();
        public List<String> tags = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public NewFaceStickerStruct build() {
            return new NewFaceStickerStruct(this, buildUnknownFields());
        }

        public Builder avatar_large(UrlModel urlModel) {
            this.avatar_large = urlModel;
            return this;
        }

        public Builder avatar_medium(UrlModel urlModel) {
            this.avatar_medium = urlModel;
            return this;
        }

        public Builder avatar_thumb(UrlModel urlModel) {
            this.avatar_thumb = urlModel;
            return this;
        }

        public Builder commerce_sticker(CommerceStickerStruct commerceStickerStruct) {
            this.commerce_sticker = commerceStickerStruct;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder effect_id(String str) {
            this.effect_id = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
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

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder owner_id(String str) {
            this.owner_id = str;
            return this;
        }

        public Builder owner_nickname(String str) {
            this.owner_nickname = str;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder share_info(ShareInfo shareInfo) {
            this.share_info = shareInfo;
            return this;
        }

        public Builder children(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.children = list;
            return this;
        }

        public Builder tags(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.tags = list;
            return this;
        }

        public Builder is_favorite(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_favorite = bool.booleanValue();
            return this;
        }

        public Builder user_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.user_count = num.intValue();
            return this;
        }

        public Builder vv_count(Long l) {
            if (l == null) {
                return this;
            }
            this.vv_count = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.name = this.name;
        builder.children = Internal.copyOf("children", this.children);
        builder.icon_url = this.iconUrl;
        builder.owner_id = this.ownerId;
        builder.owner_nickname = this.ownerNickname;
        builder.user_count = this.userCount;
        builder.desc = this.desc;
        builder.effect_id = this.effectId;
        builder.share_info = this.shareInfo;
        builder.is_favorite = this.isFavorite;
        builder.commerce_sticker = this.commerceSticker;
        builder.tags = Internal.copyOf("tags", this.tags);
        builder.avatar_thumb = this.avatarThumb;
        builder.avatar_medium = this.avatarMedium;
        builder.avatar_large = this.avatarLarge;
        builder.vv_count = this.vvCount;
        builder.extra = this.extra;
        builder.sec_uid = this.secUid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.name, this.children, this.iconUrl, this.ownerId, this.ownerNickname, Integer.valueOf(this.userCount), this.desc, this.effectId, this.shareInfo, Boolean.valueOf(this.isFavorite), this.commerceSticker, this.tags, this.avatarThumb, this.avatarMedium, this.avatarLarge, Long.valueOf(this.vvCount), this.extra, this.secUid);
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
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        List<String> list = this.children;
        if (list != null && !list.isEmpty()) {
            sb.append(", children=");
            sb.append(this.children);
        }
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        if (this.ownerId != null) {
            sb.append(", owner_id=");
            sb.append(this.ownerId);
        }
        if (this.ownerNickname != null) {
            sb.append(", owner_nickname=");
            sb.append(this.ownerNickname);
        }
        sb.append(", user_count=");
        sb.append(this.userCount);
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.effectId != null) {
            sb.append(", effect_id=");
            sb.append(this.effectId);
        }
        if (this.shareInfo != null) {
            sb.append(", share_info=");
            sb.append(this.shareInfo);
        }
        sb.append(", is_favorite=");
        sb.append(this.isFavorite);
        if (this.commerceSticker != null) {
            sb.append(", commerce_sticker=");
            sb.append(this.commerceSticker);
        }
        List<String> list2 = this.tags;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        if (this.avatarThumb != null) {
            sb.append(", avatar_thumb=");
            sb.append(this.avatarThumb);
        }
        if (this.avatarMedium != null) {
            sb.append(", avatar_medium=");
            sb.append(this.avatarMedium);
        }
        if (this.avatarLarge != null) {
            sb.append(", avatar_large=");
            sb.append(this.avatarLarge);
        }
        sb.append(", vv_count=");
        sb.append(this.vvCount);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.secUid != null) {
            sb.append(", sec_uid=");
            sb.append(this.secUid);
        }
        sb.replace(0, 2, "NewFaceStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public NewFaceStickerStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.children = parcel.createStringArrayList();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.ownerId = parcel.readString();
        this.ownerNickname = parcel.readString();
        this.userCount = parcel.readInt();
        this.desc = parcel.readString();
        this.effectId = parcel.readString();
        this.shareInfo = (ShareInfo) parcel.readParcelable(ShareInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isFavorite = z;
        this.commerceSticker = (CommerceStickerStruct) parcel.readParcelable(CommerceStickerStruct.class.getClassLoader());
        this.tags = parcel.createStringArrayList();
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarLarge = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.vvCount = parcel.readLong();
        this.extra = parcel.readString();
        this.secUid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NewFaceStickerStruct)) {
            return false;
        }
        NewFaceStickerStruct newFaceStickerStruct = (NewFaceStickerStruct) obj;
        if (unknownFields().equals(newFaceStickerStruct.unknownFields()) && Internal.equals(this.id, newFaceStickerStruct.id) && Internal.equals(this.name, newFaceStickerStruct.name) && Internal.equals(this.children, newFaceStickerStruct.children) && Internal.equals(this.iconUrl, newFaceStickerStruct.iconUrl) && Internal.equals(this.ownerId, newFaceStickerStruct.ownerId) && Internal.equals(this.ownerNickname, newFaceStickerStruct.ownerNickname) && Internal.equals(Integer.valueOf(this.userCount), Integer.valueOf(newFaceStickerStruct.userCount)) && Internal.equals(this.desc, newFaceStickerStruct.desc) && Internal.equals(this.effectId, newFaceStickerStruct.effectId) && Internal.equals(this.shareInfo, newFaceStickerStruct.shareInfo) && Internal.equals(Boolean.valueOf(this.isFavorite), Boolean.valueOf(newFaceStickerStruct.isFavorite)) && Internal.equals(this.commerceSticker, newFaceStickerStruct.commerceSticker) && Internal.equals(this.tags, newFaceStickerStruct.tags) && Internal.equals(this.avatarThumb, newFaceStickerStruct.avatarThumb) && Internal.equals(this.avatarMedium, newFaceStickerStruct.avatarMedium) && Internal.equals(this.avatarLarge, newFaceStickerStruct.avatarLarge) && Internal.equals(Long.valueOf(this.vvCount), Long.valueOf(newFaceStickerStruct.vvCount)) && Internal.equals(this.extra, newFaceStickerStruct.extra) && Internal.equals(this.secUid, newFaceStickerStruct.secUid)) {
            return true;
        }
        return false;
    }

    public NewFaceStickerStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = builder.id;
        this.name = builder.name;
        this.children = Internal.immutableCopyOf("children", builder.children);
        this.iconUrl = builder.icon_url;
        this.ownerId = builder.owner_id;
        this.ownerNickname = builder.owner_nickname;
        this.userCount = builder.user_count;
        this.desc = builder.desc;
        this.effectId = builder.effect_id;
        this.shareInfo = builder.share_info;
        this.isFavorite = builder.is_favorite;
        this.commerceSticker = builder.commerce_sticker;
        this.tags = Internal.immutableCopyOf("tags", builder.tags);
        this.avatarThumb = builder.avatar_thumb;
        this.avatarMedium = builder.avatar_medium;
        this.avatarLarge = builder.avatar_large;
        this.vvCount = builder.vv_count;
        this.extra = builder.extra;
        this.secUid = builder.sec_uid;
    }
}
