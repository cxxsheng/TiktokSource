package com.ss.android.ugc.aweme.shortvideo.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MemoriesMobModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<MemoriesMobModel> CREATOR = new Parcelable.Creator<MemoriesMobModel>() { // from class: X.0Fl7
        @Override // android.os.Parcelable.Creator
        public final MemoriesMobModel[] newArray(int i) {
            return new MemoriesMobModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MemoriesMobModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf2;
            Long lValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf3 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z3 = true;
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
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() != 0) {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            return new MemoriesMobModel(numValueOf, string, string2, string3, string4, string5, boolValueOf, numValueOf2, lValueOf, boolValueOf2, boolValueOf3, numValueOf3, parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("activity_title")
    public String activityTitle;

    @SerializedName("aweme_memento_count")
    public Integer awemeMementoCount;

    @SerializedName("contains_specific_review")
    public Boolean containSpecificReview;

    @SerializedName("enter_creative_method")
    public String enterMethod;

    @SerializedName("enter_theme_video_adjust_page")
    public Boolean enterThemeVideoAdjustPage;

    @SerializedName("entrance_story_categories")
    public String entranceStoryCategory;

    @SerializedName("is_memories_recall")
    public Boolean isMemoriesRecall;

    @SerializedName("local_memento_count")
    public Integer localMementoCount;

    @SerializedName("memories_scene")
    public String memoriesScene;

    @SerializedName("select_entrance_title")
    public List<String> selectEntranceTitle;

    @SerializedName("select_story_categories")
    public List<String> selectStoryCategory;

    @SerializedName("theme")
    public String theme;

    @SerializedName("past_memory_topic_id")
    public String topicId;

    @SerializedName("type")
    public Integer type;

    @SerializedName("version")
    public Long version;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.awemeMementoCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.memoriesScene);
        dest.writeString(this.enterMethod);
        dest.writeString(this.activityTitle);
        dest.writeString(this.topicId);
        dest.writeString(this.theme);
        Boolean bool = this.isMemoriesRecall;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.type;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Long l = this.version;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Boolean bool2 = this.containSpecificReview;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.enterThemeVideoAdjustPage;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num3 = this.localMementoCount;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.entranceStoryCategory);
        dest.writeStringList(this.selectStoryCategory);
        dest.writeStringList(this.selectEntranceTitle);
    }

    public final String getActivityTitle() {
        return this.activityTitle;
    }

    public final Integer getAwemeMementoCount() {
        return this.awemeMementoCount;
    }

    public final Boolean getContainSpecificReview() {
        return this.containSpecificReview;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Boolean getEnterThemeVideoAdjustPage() {
        return this.enterThemeVideoAdjustPage;
    }

    public final String getEntranceStoryCategory() {
        return this.entranceStoryCategory;
    }

    public final Integer getLocalMementoCount() {
        return this.localMementoCount;
    }

    public final String getMemoriesScene() {
        return this.memoriesScene;
    }

    public final List<String> getSelectEntranceTitle() {
        return this.selectEntranceTitle;
    }

    public final List<String> getSelectStoryCategory() {
        return this.selectStoryCategory;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Long getVersion() {
        return this.version;
    }

    public final Boolean isMemoriesRecall() {
        return this.isMemoriesRecall;
    }

    public MemoriesMobModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setActivityTitle(String str) {
        this.activityTitle = str;
    }

    public final void setAwemeMementoCount(Integer num) {
        this.awemeMementoCount = num;
    }

    public final void setContainSpecificReview(Boolean bool) {
        this.containSpecificReview = bool;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterThemeVideoAdjustPage(Boolean bool) {
        this.enterThemeVideoAdjustPage = bool;
    }

    public final void setEntranceStoryCategory(String str) {
        this.entranceStoryCategory = str;
    }

    public final void setLocalMementoCount(Integer num) {
        this.localMementoCount = num;
    }

    public final void setMemoriesRecall(Boolean bool) {
        this.isMemoriesRecall = bool;
    }

    public final void setMemoriesScene(String str) {
        this.memoriesScene = str;
    }

    public final void setSelectEntranceTitle(List<String> list) {
        this.selectEntranceTitle = list;
    }

    public final void setSelectStoryCategory(List<String> list) {
        this.selectStoryCategory = list;
    }

    public final void setTheme(String str) {
        this.theme = str;
    }

    public final void setTopicId(String str) {
        this.topicId = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setVersion(Long l) {
        this.version = l;
    }

    public MemoriesMobModel(Integer num, String str, String str2, String str3, String str4, String str5, Boolean bool, Integer num2, Long l, Boolean bool2, Boolean bool3, Integer num3, String str6, List<String> list, List<String> list2) {
        this.awemeMementoCount = num;
        this.memoriesScene = str;
        this.enterMethod = str2;
        this.activityTitle = str3;
        this.topicId = str4;
        this.theme = str5;
        this.isMemoriesRecall = bool;
        this.type = num2;
        this.version = l;
        this.containSpecificReview = bool2;
        this.enterThemeVideoAdjustPage = bool3;
        this.localMementoCount = num3;
        this.entranceStoryCategory = str6;
        this.selectStoryCategory = list;
        this.selectEntranceTitle = list2;
    }
}
