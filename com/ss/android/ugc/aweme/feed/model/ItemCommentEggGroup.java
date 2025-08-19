package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes30.dex */
public class ItemCommentEggGroup implements Serializable, Parcelable {
    public static final Parcelable.Creator<ItemCommentEggGroup> CREATOR = new C445510HSg(ItemCommentEggGroup.class);

    @SerializedName("item_comment_eggs")
    public List<ItemCommentEggData> commentEggData;

    @SerializedName("comment_eggs_regex")
    public String commentEggsRegex;

    @SerializedName("comment_eggs_type")
    public int commentEggsType;

    @SerializedName("edit_hint_list")
    public List<EditHint> editintist;

    @SerializedName("random_hint")
    public boolean isRandomHint;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.editintist);
        parcel.writeTypedList(this.commentEggData);
        parcel.writeByte(this.isRandomHint ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.commentEggsType);
        parcel.writeString(this.commentEggsRegex);
    }

    public ItemCommentEggGroup() {
    }

    public List<ItemCommentEggData> getCommentEggData() {
        return this.commentEggData;
    }

    public String getCommentEggsRegex() {
        return this.commentEggsRegex;
    }

    public int getCommentEggsType() {
        return this.commentEggsType;
    }

    public List<EditHint> getEditintist() {
        return this.editintist;
    }

    public boolean isRandomHint() {
        return this.isRandomHint;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemCommentEggGroup{editintist=");
        sb.append(this.editintist);
        sb.append(", commentEggData=");
        sb.append(this.commentEggData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCommentEggData(List<ItemCommentEggData> list) {
        this.commentEggData = list;
    }

    public void setCommentEggsRegex(String str) {
        this.commentEggsRegex = str;
    }

    public void setCommentEggsType(int i) {
        this.commentEggsType = i;
    }

    public void setEditintist(List<EditHint> list) {
        this.editintist = list;
    }

    public void setRandomHint(boolean z) {
        this.isRandomHint = z;
    }

    public ItemCommentEggGroup(Parcel parcel) {
        boolean z;
        this.editintist = parcel.createTypedArrayList(EditHint.CREATOR);
        this.commentEggData = parcel.createTypedArrayList(ItemCommentEggData.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isRandomHint = z;
        this.commentEggsType = parcel.readInt();
        this.commentEggsRegex = parcel.readString();
    }
}
