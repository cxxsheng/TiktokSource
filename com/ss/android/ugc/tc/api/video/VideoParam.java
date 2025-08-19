package com.ss.android.ugc.tc.api.video;

import X.C20283014Hx;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class VideoParam {
    public static final /* synthetic */ int LJIILLIIL = 0;

    @SerializedName("video_type")
    public final int LIZ;

    @SerializedName("local_video_uri")
    public final String LIZIZ;

    @SerializedName("local_video_cover")
    public final String LIZJ;

    @SerializedName("online_video_url")
    public final String LIZLLL;

    @SerializedName("online_video_covers")
    public final String LJ;

    @SerializedName("source")
    public final String LJFF;

    @SerializedName("task_token")
    public final String LJI;

    @SerializedName("countdown_seconds")
    public final Integer LJII;

    @SerializedName("show_sponsor_card")
    public final boolean LJIIIIZZ;

    @SerializedName("show_sponsor_card_timing")
    public final Integer LJIIIZ;

    @SerializedName("hide_sponsor_card_timing")
    public final Integer LJIIJ;

    @SerializedName("sponsor_card_picture")
    public final String LJIIJJI;

    @SerializedName("sponsor_card_title")
    public final String LJIIL;

    @SerializedName("sponsor_card_desc")
    public final String LJIILIIL;

    @SerializedName("sponsor_card_jump_url")
    public final String LJIILJJIL;

    @SerializedName("commerce_extra_data")
    public final C20283014Hx LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoParam)) {
            return false;
        }
        VideoParam videoParam = (VideoParam) obj;
        return this.LIZ == videoParam.LIZ && Intrinsics.areEqual(this.LIZIZ, videoParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, videoParam.LIZJ) && Intrinsics.areEqual(this.LIZLLL, videoParam.LIZLLL) && Intrinsics.areEqual(this.LJ, videoParam.LJ) && Intrinsics.areEqual(this.LJFF, videoParam.LJFF) && Intrinsics.areEqual(this.LJI, videoParam.LJI) && Intrinsics.areEqual(this.LJII, videoParam.LJII) && this.LJIIIIZZ == videoParam.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, videoParam.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, videoParam.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, videoParam.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, videoParam.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, videoParam.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, videoParam.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, videoParam.LJIILL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode7 = (((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Integer num2 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C20283014Hx c20283014Hx = this.LJIILL;
        return iHashCode13 + (c20283014Hx != null ? c20283014Hx.hashCode() : 0);
    }

    public final String toString() {
        return "VideoParam(videoType=" + this.LIZ + ", localVideoUri=" + this.LIZIZ + ", localVideoCover=" + this.LIZJ + ", onlineVideoUrl=" + this.LIZLLL + ", onlineVideoCovers=" + this.LJ + ", source=" + this.LJFF + ", taskToken=" + this.LJI + ", countdownSeconds=" + this.LJII + ", showSponsorCard=" + this.LJIIIIZZ + ", showSponsorCardTiming=" + this.LJIIIZ + ", hideSponsorCardTiming=" + this.LJIIJ + ", sponsorCardPicture=" + this.LJIIJJI + ", sponsorCardTitle=" + this.LJIIL + ", sponsorCardDesc=" + this.LJIILIIL + ", sponsorCardJumpUrl=" + this.LJIILJJIL + ", commerceExtraData=" + this.LJIILL + ')';
    }

    public final C20283014Hx LIZ() {
        return this.LJIILL;
    }

    public final Integer LIZIZ() {
        return this.LJII;
    }

    public final Integer LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final Integer LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final String LJIIIZ() {
        return this.LJIILJJIL;
    }

    public final String LJIIJ() {
        return this.LJIIJJI;
    }

    public final String LJIIJJI() {
        return this.LJIIL;
    }

    public final String LJIIL() {
        return this.LJI;
    }

    public final int LJIILIIL() {
        return this.LIZ;
    }

    public VideoParam() {
        this(1, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null);
    }

    public VideoParam(int i, String str, String str2, String str3, String str4, String str5, String str6, Integer num, boolean z, Integer num2, Integer num3, String str7, String str8, String str9, String str10, C20283014Hx c20283014Hx) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = num;
        this.LJIIIIZZ = z;
        this.LJIIIZ = num2;
        this.LJIIJ = num3;
        this.LJIIJJI = str7;
        this.LJIIL = str8;
        this.LJIILIIL = str9;
        this.LJIILJJIL = str10;
        this.LJIILL = c20283014Hx;
    }
}
