package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChapterToolsInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class Chapter implements Parcelable, Serializable {
    public static final Parcelable.Creator<Chapter> CREATOR = new Parcelable.Creator<Chapter>() { // from class: X.0FgG
        @Override // android.os.Parcelable.Creator
        public final Chapter[] newArray(int i) {
            return new Chapter[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Chapter createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(Chapter.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            ChapterToolsInfo chapterToolsInfo = (ChapterToolsInfo) parcel.readParcelable(Chapter.class.getClassLoader());
            String string = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(Chapter.class.getClassLoader()));
            }
            return new Chapter(arrayList, numValueOf, chapterToolsInfo, string, arrayList2);
        }
    };

    @SerializedName("chapter_abstract")
    public String chapterAbstract;

    @SerializedName("chapter_bar_color")
    public List<ChapterBarColorModel> chapterBarColor;

    @SerializedName("chapter_details")
    public List<ChapterDetail> chapterDetails;

    @SerializedName("chapter_tools_info")
    public ChapterToolsInfo chapterToolsInfo;

    @SerializedName("chapter_type")
    public Integer chapterType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<ChapterDetail> list = this.chapterDetails;
        dest.writeInt(list.size());
        Iterator<ChapterDetail> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        Integer num = this.chapterType;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeParcelable(this.chapterToolsInfo, i);
        dest.writeString(this.chapterAbstract);
        List<ChapterBarColorModel> list2 = this.chapterBarColor;
        dest.writeInt(list2.size());
        Iterator<ChapterBarColorModel> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
    }

    public final String getChapterAbstract() {
        return this.chapterAbstract;
    }

    public final List<ChapterBarColorModel> getChapterBarColor() {
        return this.chapterBarColor;
    }

    public final List<ChapterDetail> getChapterDetails() {
        return this.chapterDetails;
    }

    public final ChapterToolsInfo getChapterToolsInfo() {
        return this.chapterToolsInfo;
    }

    public final Integer getChapterType() {
        return this.chapterType;
    }

    public Chapter() {
        this(new ArrayList(), null, null, null, new ArrayList());
    }

    public final void setChapterAbstract(String str) {
        this.chapterAbstract = str;
    }

    public final void setChapterToolsInfo(ChapterToolsInfo chapterToolsInfo) {
        this.chapterToolsInfo = chapterToolsInfo;
    }

    public final void setChapterType(Integer num) {
        this.chapterType = num;
    }

    public final void setChapterBarColor(List<ChapterBarColorModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.chapterBarColor = list;
    }

    public final void setChapterDetails(List<ChapterDetail> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.chapterDetails = list;
    }

    public Chapter(List<ChapterDetail> chapterDetails, Integer num, ChapterToolsInfo chapterToolsInfo, String str, List<ChapterBarColorModel> chapterBarColor) {
        Intrinsics.checkNotNullParameter(chapterDetails, "chapterDetails");
        Intrinsics.checkNotNullParameter(chapterBarColor, "chapterBarColor");
        this.chapterDetails = chapterDetails;
        this.chapterType = num;
        this.chapterToolsInfo = chapterToolsInfo;
        this.chapterAbstract = str;
        this.chapterBarColor = chapterBarColor;
    }
}
