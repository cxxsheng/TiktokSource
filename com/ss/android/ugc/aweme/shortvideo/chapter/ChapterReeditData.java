package com.ss.android.ugc.aweme.shortvideo.chapter;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChapterReeditData implements Serializable {
    public final String aid;
    public final String chapterAbstract;
    public List<ChapterBarColorInfo> chapterBarColor;
    public final List<ChapterInfo> chapterList;
    public final String chapterSource;
    public int chapterType;
    public final UrlModel coverDownloadUrl;
    public final Integer isReEdit;
    public final boolean isSmart;
    public final PaymentReeditData paymentReeditData;
    public final UrlModel videoDownloadUrl;

    public final ChapterReeditData copy(String str, UrlModel urlModel, UrlModel urlModel2, PaymentReeditData paymentReeditData, List<ChapterInfo> chapterList, String chapterAbstract, int i, List<ChapterBarColorInfo> list, boolean z, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(paymentReeditData, "paymentReeditData");
        Intrinsics.checkNotNullParameter(chapterList, "chapterList");
        Intrinsics.checkNotNullParameter(chapterAbstract, "chapterAbstract");
        return new ChapterReeditData(str, urlModel, urlModel2, paymentReeditData, chapterList, chapterAbstract, i, list, z, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChapterReeditData)) {
            return false;
        }
        ChapterReeditData chapterReeditData = (ChapterReeditData) obj;
        return Intrinsics.areEqual(this.aid, chapterReeditData.aid) && Intrinsics.areEqual(this.videoDownloadUrl, chapterReeditData.videoDownloadUrl) && Intrinsics.areEqual(this.coverDownloadUrl, chapterReeditData.coverDownloadUrl) && Intrinsics.areEqual(this.paymentReeditData, chapterReeditData.paymentReeditData) && Intrinsics.areEqual(this.chapterList, chapterReeditData.chapterList) && Intrinsics.areEqual(this.chapterAbstract, chapterReeditData.chapterAbstract) && this.chapterType == chapterReeditData.chapterType && Intrinsics.areEqual(this.chapterBarColor, chapterReeditData.chapterBarColor) && this.isSmart == chapterReeditData.isSmart && Intrinsics.areEqual(this.isReEdit, chapterReeditData.isReEdit) && Intrinsics.areEqual(this.chapterSource, chapterReeditData.chapterSource);
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.videoDownloadUrl;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.coverDownloadUrl;
        int iHashCode3 = (((((((((iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31) + this.paymentReeditData.hashCode()) * 31) + this.chapterList.hashCode()) * 31) + this.chapterAbstract.hashCode()) * 31) + this.chapterType) * 31;
        List<ChapterBarColorInfo> list = this.chapterBarColor;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + (this.isSmart ? 1231 : 1237)) * 31;
        Integer num = this.isReEdit;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.chapterSource;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ChapterReeditData(aid=" + this.aid + ", videoDownloadUrl=" + this.videoDownloadUrl + ", coverDownloadUrl=" + this.coverDownloadUrl + ", paymentReeditData=" + this.paymentReeditData + ", chapterList=" + this.chapterList + ", chapterAbstract=" + this.chapterAbstract + ", chapterType=" + this.chapterType + ", chapterBarColor=" + this.chapterBarColor + ", isSmart=" + this.isSmart + ", isReEdit=" + this.isReEdit + ", chapterSource=" + this.chapterSource + ')';
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getChapterAbstract() {
        return this.chapterAbstract;
    }

    public final List<ChapterBarColorInfo> getChapterBarColor() {
        return this.chapterBarColor;
    }

    public final List<ChapterInfo> getChapterList() {
        return this.chapterList;
    }

    public final String getChapterSource() {
        return this.chapterSource;
    }

    public final int getChapterType() {
        return this.chapterType;
    }

    public final UrlModel getCoverDownloadUrl() {
        return this.coverDownloadUrl;
    }

    public final PaymentReeditData getPaymentReeditData() {
        return this.paymentReeditData;
    }

    public final UrlModel getVideoDownloadUrl() {
        return this.videoDownloadUrl;
    }

    public final Integer isReEdit() {
        return this.isReEdit;
    }

    public final boolean isSmart() {
        return this.isSmart;
    }

    public final void setChapterBarColor(List<ChapterBarColorInfo> list) {
        this.chapterBarColor = list;
    }

    public final void setChapterType(int i) {
        this.chapterType = i;
    }

    public ChapterReeditData(String str, UrlModel urlModel, UrlModel urlModel2, PaymentReeditData paymentReeditData, List<ChapterInfo> chapterList, String chapterAbstract, int i, List<ChapterBarColorInfo> list, boolean z, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(paymentReeditData, "paymentReeditData");
        Intrinsics.checkNotNullParameter(chapterList, "chapterList");
        Intrinsics.checkNotNullParameter(chapterAbstract, "chapterAbstract");
        this.aid = str;
        this.videoDownloadUrl = urlModel;
        this.coverDownloadUrl = urlModel2;
        this.paymentReeditData = paymentReeditData;
        this.chapterList = chapterList;
        this.chapterAbstract = chapterAbstract;
        this.chapterType = i;
        this.chapterBarColor = list;
        this.isSmart = z;
        this.isReEdit = num;
        this.chapterSource = str2;
    }
}
