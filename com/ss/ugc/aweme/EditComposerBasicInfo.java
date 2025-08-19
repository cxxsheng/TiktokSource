package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.EditType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditComposerBasicInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditComposerBasicInfo> CREATOR = new Parcelable.Creator<EditComposerBasicInfo>() { // from class: X.0GqO
        @Override // android.os.Parcelable.Creator
        public final EditComposerBasicInfo[] newArray(int i) {
            return new EditComposerBasicInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditComposerBasicInfo createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            EditType editTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z2 = true;
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                editTypeValueOf = null;
            } else {
                editTypeValueOf = EditType.valueOf(parcel.readString());
            }
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new EditComposerBasicInfo(string, string2, boolValueOf, string3, boolValueOf2, editTypeValueOf, numValueOf);
        }
    };

    @SerializedName("cover")
    public String cover;

    @SerializedName("creation_id")
    public String creationId;

    @SerializedName("edit_type")
    public EditType editType;

    @SerializedName("is_story")
    public Boolean isStory;

    @SerializedName("not_save_draft")
    public Boolean notSaveDraft;

    @SerializedName("story_permission")
    public Integer storyPermission;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.creationId);
        dest.writeString(this.title);
        Boolean bool = this.isStory;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.cover);
        Boolean bool2 = this.notSaveDraft;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        EditType editType = this.editType;
        if (editType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(editType.name());
        }
        Integer num = this.storyPermission;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final EditType getEditType() {
        return this.editType;
    }

    public final Boolean getNotSaveDraft() {
        return this.notSaveDraft;
    }

    public final Integer getStoryPermission() {
        return this.storyPermission;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean isStory() {
        return this.isStory;
    }

    public EditComposerBasicInfo() {
        this(null, null, null, null, null, EditType.EDIT_TYPE_VIDEO, null);
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setEditType(EditType editType) {
        this.editType = editType;
    }

    public final void setNotSaveDraft(Boolean bool) {
        this.notSaveDraft = bool;
    }

    public final void setStory(Boolean bool) {
        this.isStory = bool;
    }

    public final void setStoryPermission(Integer num) {
        this.storyPermission = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public EditComposerBasicInfo(String str, String str2, Boolean bool, String str3, Boolean bool2, EditType editType, Integer num) {
        this.creationId = str;
        this.title = str2;
        this.isStory = bool;
        this.cover = str3;
        this.notSaveDraft = bool2;
        this.editType = editType;
        this.storyPermission = num;
    }
}
