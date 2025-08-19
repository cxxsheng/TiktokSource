package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class QuickStoryModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<QuickStoryModel> CREATOR = new Parcelable.Creator<QuickStoryModel>() { // from class: X.0T8n
        @Override // android.os.Parcelable.Creator
        public final QuickStoryModel[] newArray(int i) {
            return new QuickStoryModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final QuickStoryModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Integer numValueOf5 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf5 = Integer.valueOf(parcel.readInt());
            }
            return new QuickStoryModel(i, z, boolValueOf, numValueOf, arrayListCreateStringArrayList, numValueOf2, numValueOf3, string, string2, string3, string4, numValueOf4, numValueOf5);
        }
    };

    @SerializedName("dont_share_uid_list")
    public List<String> dontShareUidList;

    @SerializedName("download_type")
    public String downloadType;

    @SerializedName("is_24_story")
    public Boolean is24Story;

    @SerializedName("is_friend_panel")
    public Integer isFriendPanel;

    @SerializedName("is_need_use_story_permission")
    public boolean isNeedUseStoryPermission;

    @SerializedName("is_permission_refactor")
    public Integer isPermissionRefactor;

    @SerializedName("item_duet")
    public String itemDuet;

    @SerializedName("item_share")
    public String itemShare;

    @SerializedName("new_story_publish_from")
    public String newStoryPublishFrom;

    @SerializedName("special_enter_24_story_type")
    public Integer specialEnter24StoryType;

    @SerializedName("story_aweme_type")
    public Integer storyAwemeType;

    @SerializedName("story_permission")
    public Integer storyPermission;

    @SerializedName("story_ttl_minute")
    public int storyTtlMinute;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.storyTtlMinute);
        dest.writeInt(this.isNeedUseStoryPermission ? 1 : 0);
        Boolean bool = this.is24Story;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.specialEnter24StoryType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeStringList(this.dontShareUidList);
        Integer num2 = this.storyPermission;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.isFriendPanel;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.newStoryPublishFrom);
        dest.writeString(this.downloadType);
        dest.writeString(this.itemDuet);
        dest.writeString(this.itemShare);
        Integer num4 = this.isPermissionRefactor;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Integer num5 = this.storyAwemeType;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
    }

    public final List<String> getDontShareUidList() {
        return this.dontShareUidList;
    }

    public final String getDownloadType() {
        return this.downloadType;
    }

    public final String getItemDuet() {
        return this.itemDuet;
    }

    public final String getItemShare() {
        return this.itemShare;
    }

    public final String getNewStoryPublishFrom() {
        return this.newStoryPublishFrom;
    }

    public final Integer getSpecialEnter24StoryType() {
        return this.specialEnter24StoryType;
    }

    public final Integer getStoryAwemeType() {
        return this.storyAwemeType;
    }

    public final Integer getStoryPermission() {
        return this.storyPermission;
    }

    public final int getStoryTtlMinute() {
        return this.storyTtlMinute;
    }

    public final Boolean is24Story() {
        return this.is24Story;
    }

    public final Integer isFriendPanel() {
        return this.isFriendPanel;
    }

    public final boolean isNeedUseStoryPermission() {
        return this.isNeedUseStoryPermission;
    }

    public final Integer isPermissionRefactor() {
        return this.isPermissionRefactor;
    }

    public QuickStoryModel() {
        this(0, false, null, null, new ArrayList(), null, null, null, null, null, null, null, null);
    }

    public final void set24Story(Boolean bool) {
        this.is24Story = bool;
    }

    public final void setDownloadType(String str) {
        this.downloadType = str;
    }

    public final void setFriendPanel(Integer num) {
        this.isFriendPanel = num;
    }

    public final void setItemDuet(String str) {
        this.itemDuet = str;
    }

    public final void setItemShare(String str) {
        this.itemShare = str;
    }

    public final void setNeedUseStoryPermission(boolean z) {
        this.isNeedUseStoryPermission = z;
    }

    public final void setNewStoryPublishFrom(String str) {
        this.newStoryPublishFrom = str;
    }

    public final void setPermissionRefactor(Integer num) {
        this.isPermissionRefactor = num;
    }

    public final void setSpecialEnter24StoryType(Integer num) {
        this.specialEnter24StoryType = num;
    }

    public final void setStoryAwemeType(Integer num) {
        this.storyAwemeType = num;
    }

    public final void setStoryPermission(Integer num) {
        this.storyPermission = num;
    }

    public final void setStoryTtlMinute(int i) {
        this.storyTtlMinute = i;
    }

    public final void setDontShareUidList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dontShareUidList = list;
    }

    public QuickStoryModel(int i, boolean z, Boolean bool, Integer num, List<String> dontShareUidList, Integer num2, Integer num3, String str, String str2, String str3, String str4, Integer num4, Integer num5) {
        Intrinsics.checkNotNullParameter(dontShareUidList, "dontShareUidList");
        this.storyTtlMinute = i;
        this.isNeedUseStoryPermission = z;
        this.is24Story = bool;
        this.specialEnter24StoryType = num;
        this.dontShareUidList = dontShareUidList;
        this.storyPermission = num2;
        this.isFriendPanel = num3;
        this.newStoryPublishFrom = str;
        this.downloadType = str2;
        this.itemDuet = str3;
        this.itemShare = str4;
        this.isPermissionRefactor = num4;
        this.storyAwemeType = num5;
    }
}
