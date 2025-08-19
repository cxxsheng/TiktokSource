package com.ss.android.ugc.aweme.ml.video.channel.dislike.config;

import O.O;
import X.C1AUC;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLChannelLongPressPanelTexts {

    @SerializedName("btn_advertising")
    public final String btnAdvertising;

    @SerializedName("btn_author")
    public final String btnAuthor;

    @SerializedName("btn_category")
    public final String btnCategory;

    @SerializedName("btn_content_category")
    public final String btnContentCategory;

    @SerializedName("btn_has_watched")
    public final String btnHasWatched;

    @SerializedName("btn_lowqua")
    public final String btnLowQuality;

    @SerializedName("btn_sex")
    public final String btnSex;

    @SerializedName("btn_similar")
    public final String btnSimilar;

    @SerializedName("btn_violence")
    public final String btnViolence;

    @SerializedName("title_dislike")
    public final String titleDisLike;

    @SerializedName("title_feedback")
    public final String titleFeedback;

    public MLChannelLongPressPanelTexts() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public final MLChannelLongPressPanelTexts copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        return new MLChannelLongPressPanelTexts(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MLChannelLongPressPanelTexts)) {
            return false;
        }
        MLChannelLongPressPanelTexts mLChannelLongPressPanelTexts = (MLChannelLongPressPanelTexts) obj;
        return Intrinsics.areEqual(this.titleDisLike, mLChannelLongPressPanelTexts.titleDisLike) && Intrinsics.areEqual(this.btnCategory, mLChannelLongPressPanelTexts.btnCategory) && Intrinsics.areEqual(this.btnAuthor, mLChannelLongPressPanelTexts.btnAuthor) && Intrinsics.areEqual(this.titleFeedback, mLChannelLongPressPanelTexts.titleFeedback) && Intrinsics.areEqual(this.btnAdvertising, mLChannelLongPressPanelTexts.btnAdvertising) && Intrinsics.areEqual(this.btnSimilar, mLChannelLongPressPanelTexts.btnSimilar) && Intrinsics.areEqual(this.btnSex, mLChannelLongPressPanelTexts.btnSex) && Intrinsics.areEqual(this.btnHasWatched, mLChannelLongPressPanelTexts.btnHasWatched) && Intrinsics.areEqual(this.btnContentCategory, mLChannelLongPressPanelTexts.btnContentCategory) && Intrinsics.areEqual(this.btnLowQuality, mLChannelLongPressPanelTexts.btnLowQuality) && Intrinsics.areEqual(this.btnViolence, mLChannelLongPressPanelTexts.btnViolence);
    }

    public int hashCode() {
        String str = this.titleDisLike;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.btnCategory;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.btnAuthor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.titleFeedback;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.btnAdvertising;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.btnSimilar;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.btnSex;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.btnHasWatched;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.btnContentCategory;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.btnLowQuality;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.btnViolence;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return O.C("MLChannelLongPressPanelTexts(titleDisLike=", this.titleDisLike, ", btnCategory=", this.btnCategory, ", btnAuthor=", this.btnAuthor, ", titleFeedback=", this.titleFeedback, ", btnAdvertising=", this.btnAdvertising, ", btnSimilar=", this.btnSimilar, ", btnSex=", this.btnSex, ", btnHasWatched=", this.btnHasWatched, ", btnContentCategory=", this.btnContentCategory, ", btnLowQuality=", this.btnLowQuality, ", btnViolence=", this.btnViolence, ')');
    }

    public final String getBtnAdvertising() {
        return this.btnAdvertising;
    }

    public final String getBtnAuthor() {
        return this.btnAuthor;
    }

    public final String getBtnCategory() {
        return this.btnCategory;
    }

    public final String getBtnContentCategory() {
        return this.btnContentCategory;
    }

    public final String getBtnHasWatched() {
        return this.btnHasWatched;
    }

    public final String getBtnLowQuality() {
        return this.btnLowQuality;
    }

    public final String getBtnSex() {
        return this.btnSex;
    }

    public final String getBtnSimilar() {
        return this.btnSimilar;
    }

    public final String getBtnViolence() {
        return this.btnViolence;
    }

    public final String getTitleDisLike() {
        return this.titleDisLike;
    }

    public final String getTitleFeedback() {
        return this.titleFeedback;
    }

    public MLChannelLongPressPanelTexts(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.titleDisLike = str;
        this.btnCategory = str2;
        this.btnAuthor = str3;
        this.titleFeedback = str4;
        this.btnAdvertising = str5;
        this.btnSimilar = str6;
        this.btnSex = str7;
        this.btnHasWatched = str8;
        this.btnContentCategory = str9;
        this.btnLowQuality = str10;
        this.btnViolence = str11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MLChannelLongPressPanelTexts(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            String str12 = C1AUC.LIZ;
            str = C1AUC.LIZ;
        }
        if ((i & 2) != 0) {
            String str13 = C1AUC.LIZ;
            str2 = C1AUC.LIZIZ;
        }
        if ((i & 4) != 0) {
            String str14 = C1AUC.LIZ;
            str3 = C1AUC.LIZJ;
        }
        if ((i & 8) != 0) {
            String str15 = C1AUC.LIZ;
            str4 = C1AUC.LIZLLL;
        }
        if ((i & 16) != 0) {
            String str16 = C1AUC.LIZ;
            str5 = C1AUC.LJ;
        }
        if ((i & 32) != 0) {
            String str17 = C1AUC.LIZ;
            str6 = C1AUC.LJFF;
        }
        if ((i & 64) != 0) {
            String str18 = C1AUC.LIZ;
            str7 = C1AUC.LJI;
        }
        if ((i & 128) != 0) {
            String str19 = C1AUC.LIZ;
            str8 = C1AUC.LJII;
        }
        if ((i & 256) != 0) {
            String str20 = C1AUC.LIZ;
            str9 = C1AUC.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            String str21 = C1AUC.LIZ;
            str10 = C1AUC.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            String str22 = C1AUC.LIZ;
            str11 = C1AUC.LJIIJ;
        }
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }
}
