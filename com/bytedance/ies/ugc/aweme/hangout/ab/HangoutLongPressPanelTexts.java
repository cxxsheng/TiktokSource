package com.bytedance.ies.ugc.aweme.hangout.ab;

import X.C1ANA;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HangoutLongPressPanelTexts {

    @SerializedName("btn_advertising")
    public final String btnAdvertising;

    @SerializedName("btn_author")
    public final String btnAuthor;

    @SerializedName("btn_item")
    public final String btnItem;

    @SerializedName("btn_sex")
    public final String btnSex;

    @SerializedName("btn_similar")
    public final String btnSimilar;

    @SerializedName("btn_uncomfortable")
    public final String btnUncomfortable;

    @SerializedName("title_dislike")
    public final String titleDisLike;

    @SerializedName("title_feedback")
    public final String titleFeedback;

    public HangoutLongPressPanelTexts() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public final HangoutLongPressPanelTexts copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new HangoutLongPressPanelTexts(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HangoutLongPressPanelTexts)) {
            return false;
        }
        HangoutLongPressPanelTexts hangoutLongPressPanelTexts = (HangoutLongPressPanelTexts) obj;
        return Intrinsics.areEqual(this.titleDisLike, hangoutLongPressPanelTexts.titleDisLike) && Intrinsics.areEqual(this.btnItem, hangoutLongPressPanelTexts.btnItem) && Intrinsics.areEqual(this.btnAuthor, hangoutLongPressPanelTexts.btnAuthor) && Intrinsics.areEqual(this.titleFeedback, hangoutLongPressPanelTexts.titleFeedback) && Intrinsics.areEqual(this.btnAdvertising, hangoutLongPressPanelTexts.btnAdvertising) && Intrinsics.areEqual(this.btnSimilar, hangoutLongPressPanelTexts.btnSimilar) && Intrinsics.areEqual(this.btnSex, hangoutLongPressPanelTexts.btnSex) && Intrinsics.areEqual(this.btnUncomfortable, hangoutLongPressPanelTexts.btnUncomfortable);
    }

    public int hashCode() {
        String str = this.titleDisLike;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.btnItem;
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
        String str8 = this.btnUncomfortable;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HangoutLongPressPanelTexts(titleDisLike=");
        sb.append(this.titleDisLike);
        sb.append(", btnItem=");
        sb.append(this.btnItem);
        sb.append(", btnAuthor=");
        sb.append(this.btnAuthor);
        sb.append(", titleFeedback=");
        sb.append(this.titleFeedback);
        sb.append(", btnAdvertising=");
        sb.append(this.btnAdvertising);
        sb.append(", btnSimilar=");
        sb.append(this.btnSimilar);
        sb.append(", btnSex=");
        sb.append(this.btnSex);
        sb.append(", btnUncomfortable=");
        sb.append(this.btnUncomfortable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnAdvertising() {
        return this.btnAdvertising;
    }

    public final String getBtnAuthor() {
        return this.btnAuthor;
    }

    public final String getBtnItem() {
        return this.btnItem;
    }

    public final String getBtnSex() {
        return this.btnSex;
    }

    public final String getBtnSimilar() {
        return this.btnSimilar;
    }

    public final String getBtnUncomfortable() {
        return this.btnUncomfortable;
    }

    public final String getTitleDisLike() {
        return this.titleDisLike;
    }

    public final String getTitleFeedback() {
        return this.titleFeedback;
    }

    public HangoutLongPressPanelTexts(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.titleDisLike = str;
        this.btnItem = str2;
        this.btnAuthor = str3;
        this.titleFeedback = str4;
        this.btnAdvertising = str5;
        this.btnSimilar = str6;
        this.btnSex = str7;
        this.btnUncomfortable = str8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HangoutLongPressPanelTexts(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            String str9 = C1ANA.LIZ;
            str = C1ANA.LIZ;
        }
        if ((i & 2) != 0) {
            String str10 = C1ANA.LIZ;
            str2 = C1ANA.LIZIZ;
        }
        if ((i & 4) != 0) {
            String str11 = C1ANA.LIZ;
            str3 = C1ANA.LIZJ;
        }
        if ((i & 8) != 0) {
            String str12 = C1ANA.LIZ;
            str4 = C1ANA.LIZLLL;
        }
        if ((i & 16) != 0) {
            String str13 = C1ANA.LIZ;
            str5 = C1ANA.LJ;
        }
        if ((i & 32) != 0) {
            String str14 = C1ANA.LIZ;
            str6 = C1ANA.LJFF;
        }
        if ((i & 64) != 0) {
            String str15 = C1ANA.LIZ;
            str7 = C1ANA.LJI;
        }
        if ((i & 128) != 0) {
            String str16 = C1ANA.LIZ;
            str8 = C1ANA.LJII;
        }
        this(str, str2, str3, str4, str5, str6, str7, str8);
    }
}
