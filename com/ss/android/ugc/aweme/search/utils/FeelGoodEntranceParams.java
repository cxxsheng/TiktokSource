package com.ss.android.ugc.aweme.search.utils;

import X.C970430bFe;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeedbackEntranceIconStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchSurveyTask;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeelGoodEntranceParams {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Map<String, String> LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final FeedbackEntranceIconStruct LJIIJ;
    public Map<String, String> LJIIJJI;
    public final Map<String, String> LJIIL;
    public final String LJIILIIL;
    public final Integer LJIILJJIL;
    public final SearchSurveyTask LJIILL;
    public final String LJIILLIIL;
    public final C970430bFe LJIIZILJ;
    public int LJIJ;

    public FeelGoodEntranceParams() {
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeelGoodEntranceParams(int i, String taskId, String eventId, int i2, String str, String str2, Map map, int i3, long j, long j2, FeedbackEntranceIconStruct feedbackEntranceIconStruct) {
        this(i, taskId, eventId, i2, str, str2, map, i3, j, j2, feedbackEntranceIconStruct, null, null, null, null, null, null, null, 520192);
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeelGoodEntranceParams(int i, String taskId, String eventId, int i2, String str, String str2, Map<String, String> map, int i3, long j, long j2, FeedbackEntranceIconStruct feedbackEntranceIconStruct, Map<String, String> map2, Map<String, String> map3, String str3) {
        this(i, taskId, eventId, i2, str, str2, map, i3, j, j2, feedbackEntranceIconStruct, map2, map3, str3, null, null, null, null, 507904);
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeelGoodEntranceParams)) {
            return false;
        }
        FeelGoodEntranceParams feelGoodEntranceParams = (FeelGoodEntranceParams) obj;
        return this.LIZ == feelGoodEntranceParams.LIZ && Intrinsics.areEqual(this.LIZIZ, feelGoodEntranceParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, feelGoodEntranceParams.LIZJ) && this.LIZLLL == feelGoodEntranceParams.LIZLLL && Intrinsics.areEqual(this.LJ, feelGoodEntranceParams.LJ) && Intrinsics.areEqual(this.LJFF, feelGoodEntranceParams.LJFF) && Intrinsics.areEqual(this.LJI, feelGoodEntranceParams.LJI) && this.LJII == feelGoodEntranceParams.LJII && this.LJIIIIZZ == feelGoodEntranceParams.LJIIIIZZ && this.LJIIIZ == feelGoodEntranceParams.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, feelGoodEntranceParams.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, feelGoodEntranceParams.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, feelGoodEntranceParams.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, feelGoodEntranceParams.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, feelGoodEntranceParams.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, feelGoodEntranceParams.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, feelGoodEntranceParams.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, feelGoodEntranceParams.LJIIZILJ) && this.LJIJ == feelGoodEntranceParams.LJIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + this.LJII) * 31;
        long j = this.LJIIIIZZ;
        int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        FeedbackEntranceIconStruct feedbackEntranceIconStruct = this.LJIIJ;
        int iHashCode5 = (i2 + (feedbackEntranceIconStruct == null ? 0 : feedbackEntranceIconStruct.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str3 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        SearchSurveyTask searchSurveyTask = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (searchSurveyTask == null ? 0 : searchSurveyTask.hashCode())) * 31;
        String str4 = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C970430bFe c970430bFe = this.LJIIZILJ;
        return ((iHashCode11 + (c970430bFe != null ? c970430bFe.hashCode() : 0)) * 31) + this.LJIJ;
    }

    public final String toString() {
        return "FeelGoodEntranceParams(viewStyle=" + this.LIZ + ", taskId=" + this.LIZIZ + ", eventId=" + this.LIZJ + ", surveyType=" + this.LIZLLL + ", hintTitle=" + this.LJ + ", hintSubTitle=" + this.LJFF + ", paramsFromServer=" + this.LJI + ", feedbackEntranceShowTipsType=" + this.LJII + ", feedbackEntranceShowTipsStartDelay=" + this.LJIIIIZZ + ", feedbackEntranceShowTipsDuration=" + this.LJIIIZ + ", feedbackEntranceIcon=" + this.LJIIJ + ", paramsToFeelgood=" + this.LJIIJJI + ", extraMobParams=" + this.LJIIL + ", enterFrom=" + this.LJIILIIL + ", uiMode=" + this.LJIILJJIL + ", surveyTask=" + this.LJIILL + ", surveyStyleType=" + this.LJIILLIIL + ", responseData=" + this.LJIIZILJ + ", maxScanDepth=" + this.LJIJ + ')';
    }

    public final String getEnterFrom() {
        return this.LJIILIIL;
    }

    public FeelGoodEntranceParams(int i, String taskId, String eventId, int i2, String str, String str2, Map map, int i3, long j, long j2, FeedbackEntranceIconStruct feedbackEntranceIconStruct, Map map2, Map map3, String str3, Integer num, SearchSurveyTask searchSurveyTask, String str4, C970430bFe c970430bFe, int i4) {
        int i5;
        long j3 = j2;
        long j4 = j;
        FeedbackEntranceIconStruct feedbackEntranceIconStruct2 = feedbackEntranceIconStruct;
        C970430bFe c970430bFe2 = c970430bFe;
        String str5 = str4;
        SearchSurveyTask searchSurveyTask2 = searchSurveyTask;
        Integer num2 = num;
        String str6 = str3;
        Map map4 = map3;
        Map map5 = map2;
        int i6 = (i4 & 128) != 0 ? 0 : i3;
        j4 = (i4 & 256) != 0 ? 0L : j4;
        j3 = (i4 & 512) != 0 ? 5000L : j3;
        feedbackEntranceIconStruct2 = (i4 & 1024) != 0 ? null : feedbackEntranceIconStruct2;
        map5 = (i4 & 2048) != 0 ? null : map5;
        map4 = (i4 & 4096) != 0 ? null : map4;
        str6 = (i4 & 8192) != 0 ? null : str6;
        num2 = (i4 & 16384) != 0 ? null : num2;
        searchSurveyTask2 = (32768 & i4) != 0 ? null : searchSurveyTask2;
        str5 = (65536 & i4) != 0 ? null : str5;
        c970430bFe2 = (131072 & i4) != 0 ? null : c970430bFe2;
        if ((i4 & 262144) != 0) {
            i5 = -1;
        } else {
            i5 = 0;
        }
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        this.LIZ = i;
        this.LIZIZ = taskId;
        this.LIZJ = eventId;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = map;
        this.LJII = i6;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = j3;
        this.LJIIJ = feedbackEntranceIconStruct2;
        this.LJIIJJI = map5;
        this.LJIIL = map4;
        this.LJIILIIL = str6;
        this.LJIILJJIL = num2;
        this.LJIILL = searchSurveyTask2;
        this.LJIILLIIL = str5;
        this.LJIIZILJ = c970430bFe2;
        this.LJIJ = i5;
    }
}
