package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ChapterToolsInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ChapterToolsInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChapterToolsInfo> CREATOR = new Parcelable.Creator<ChapterToolsInfo>() { // from class: X.0Ffz
        @Override // android.os.Parcelable.Creator
        public final ChapterToolsInfo[] newArray(int i) {
            return new ChapterToolsInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterToolsInfo createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(ChapterToolsInfo.class.getClassLoader()));
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ChapterToolsInfo(string, arrayList, string2, string3, numValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("chapter_recommend_abstract")
    public String chapterRecommendAbstract;

    @SerializedName("chapter_recommend_detail")
    public List<ChapterDetail> chapterRecommendDetail;

    @SerializedName("chapter_recommend_type")
    public String chapterRecommendType;

    @SerializedName("create_date")
    public Integer createDate;

    @SerializedName("is_pc")
    public String isPc;

    @SerializedName("is_pre_generated")
    public String isPreGenerated;

    @SerializedName("is_syn")
    public String isSyn;

    @SerializedName("sync_token")
    public String syncToken;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.chapterRecommendType);
        List<ChapterDetail> list = this.chapterRecommendDetail;
        dest.writeInt(list.size());
        Iterator<ChapterDetail> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.syncToken);
        dest.writeString(this.chapterRecommendAbstract);
        Integer num = this.createDate;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.isPc);
        dest.writeString(this.isPreGenerated);
        dest.writeString(this.isSyn);
    }

    public final String getChapterRecommendAbstract() {
        return this.chapterRecommendAbstract;
    }

    public final List<ChapterDetail> getChapterRecommendDetail() {
        return this.chapterRecommendDetail;
    }

    public final String getChapterRecommendType() {
        return this.chapterRecommendType;
    }

    public final Integer getCreateDate() {
        return this.createDate;
    }

    public final String getSyncToken() {
        return this.syncToken;
    }

    public final String isPc() {
        return this.isPc;
    }

    public final String isPreGenerated() {
        return this.isPreGenerated;
    }

    public final String isSyn() {
        return this.isSyn;
    }

    public ChapterToolsInfo() {
        this(null, new ArrayList(), null, null, null, null, null, null);
    }

    public final void setChapterRecommendAbstract(String str) {
        this.chapterRecommendAbstract = str;
    }

    public final void setChapterRecommendType(String str) {
        this.chapterRecommendType = str;
    }

    public final void setCreateDate(Integer num) {
        this.createDate = num;
    }

    public final void setPc(String str) {
        this.isPc = str;
    }

    public final void setPreGenerated(String str) {
        this.isPreGenerated = str;
    }

    public final void setSyn(String str) {
        this.isSyn = str;
    }

    public final void setSyncToken(String str) {
        this.syncToken = str;
    }

    public final void setChapterRecommendDetail(List<ChapterDetail> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.chapterRecommendDetail = list;
    }

    public ChapterToolsInfo(String str, List<ChapterDetail> chapterRecommendDetail, String str2, String str3, Integer num, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(chapterRecommendDetail, "chapterRecommendDetail");
        this.chapterRecommendType = str;
        this.chapterRecommendDetail = chapterRecommendDetail;
        this.syncToken = str2;
        this.chapterRecommendAbstract = str3;
        this.createDate = num;
        this.isPc = str4;
        this.isPreGenerated = str5;
        this.isSyn = str6;
    }
}
