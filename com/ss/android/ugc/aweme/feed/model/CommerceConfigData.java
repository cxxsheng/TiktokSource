package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.ugc.aweme.StickerPendantStruct;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class CommerceConfigData implements Serializable, Parcelable {

    @SerializedName("data")
    public String data;
    public ItemCommentEggGroup itemCommentEggGroup;

    @SerializedName("item_like_egg")
    public ItemLikeEggData itemLikeEggData;

    @SerializedName("priority")
    public Integer priority;

    @SerializedName("sticker_pendant")
    public StickerPendantStruct stickerPendant;

    @SerializedName("type")
    public int type;
    public static final Parcelable.Creator<CommerceConfigData> CREATOR = new C445510HSg(CommerceConfigData.class);
    public static final ProtoAdapter<CommerceConfigData> ADAPTER = new ProtobufCommerceConfigDataV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.itemLikeEggData, i);
        parcel.writeString(this.data);
        parcel.writeParcelable(this.itemCommentEggGroup, i);
        if (this.priority == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.priority.intValue());
        }
        parcel.writeParcelable(this.stickerPendant, i);
    }

    public CommerceConfigData() {
    }

    public String getData() {
        return this.data;
    }

    public ItemLikeEggData getItemLikeEggData() {
        return this.itemLikeEggData;
    }

    public int getType() {
        return this.type;
    }

    public ItemCommentEggGroup getItemCommentEggGroup() {
        if (this.itemCommentEggGroup == null && this.type == 4) {
            this.itemCommentEggGroup = (ItemCommentEggGroup) getData(ItemCommentEggGroup.class);
        }
        return this.itemCommentEggGroup;
    }

    public void setItemCommentEggGroup(ItemCommentEggGroup itemCommentEggGroup) {
        this.itemCommentEggGroup = itemCommentEggGroup;
    }

    public void setItemLikeEggData(ItemLikeEggData itemLikeEggData) {
        this.itemLikeEggData = itemLikeEggData;
    }

    public void setType(int i) {
        this.type = i;
    }

    public <T> T getData(Class<T> cls) {
        if (this.data == null) {
            return null;
        }
        return (T) GsonProtectorUtils.fromJson(new Gson(), this.data, (Class) cls);
    }

    public CommerceConfigData(Parcel parcel) {
        Integer numValueOf;
        this.type = parcel.readInt();
        this.itemLikeEggData = (ItemLikeEggData) parcel.readParcelable(ItemLikeEggData.class.getClassLoader());
        this.data = parcel.readString();
        this.itemCommentEggGroup = (ItemCommentEggGroup) parcel.readParcelable(ItemCommentEggGroup.class.getClassLoader());
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.priority = numValueOf;
        this.stickerPendant = (StickerPendantStruct) parcel.readParcelable(StickerPendantStruct.class.getClassLoader());
    }
}
