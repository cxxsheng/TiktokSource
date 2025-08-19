package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class PostUnreadNoticeInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PostUnreadNoticeInfo> CREATOR = new C445510HSg(PostUnreadNoticeInfo.class);

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("unread_comment_count")
    public Integer unreadCommentCount;

    @SerializedName("unread_comment_user_list")
    public List<PostUnreadUserInfo> unreadCommentUserList;

    @SerializedName("unread_digg_count")
    public Integer unreadDiggCount;

    @SerializedName("unread_digg_user_list")
    public List<PostUnreadUserInfo> unreadDiggUserList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.itemId);
        if (this.unreadCommentCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.unreadCommentCount.intValue());
        }
        if (this.unreadDiggCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.unreadDiggCount.intValue());
        }
        parcel.writeTypedList(this.unreadCommentUserList);
        parcel.writeTypedList(this.unreadDiggUserList);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getUnreadCommentCount() {
        return this.unreadCommentCount;
    }

    public final List<PostUnreadUserInfo> getUnreadCommentUserList() {
        return this.unreadCommentUserList;
    }

    public final Integer getUnreadDiggCount() {
        return this.unreadDiggCount;
    }

    public final List<PostUnreadUserInfo> getUnreadDiggUserList() {
        return this.unreadDiggUserList;
    }

    public PostUnreadNoticeInfo() {
        this.unreadCommentCount = 0;
        this.unreadDiggCount = 0;
    }

    public final void setUnreadCommentCount(Integer num) {
        this.unreadCommentCount = num;
    }

    public final void setUnreadCommentUserList(List<PostUnreadUserInfo> list) {
        this.unreadCommentUserList = list;
    }

    public final void setUnreadDiggCount(Integer num) {
        this.unreadDiggCount = num;
    }

    public final void setUnreadDiggUserList(List<PostUnreadUserInfo> list) {
        this.unreadDiggUserList = list;
    }

    public PostUnreadNoticeInfo(Parcel parcel) {
        this.unreadCommentCount = 0;
        this.unreadDiggCount = 0;
        this.itemId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.unreadCommentCount = null;
        } else {
            this.unreadCommentCount = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.unreadDiggCount = null;
        } else {
            this.unreadDiggCount = Integer.valueOf(parcel.readInt());
        }
        Parcelable.Creator<PostUnreadUserInfo> creator = PostUnreadUserInfo.CREATOR;
        this.unreadCommentUserList = parcel.createTypedArrayList(creator);
        this.unreadDiggUserList = parcel.createTypedArrayList(creator);
    }
}
