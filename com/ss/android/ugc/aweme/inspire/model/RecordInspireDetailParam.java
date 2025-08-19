package com.ss.android.ugc.aweme.inspire.model;

import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecordInspireDetailParam {
    public final ICategory LIZ;
    public final List<MaterialDetail> LIZIZ;
    public final int LIZJ;
    public final View LIZLLL;
    public final UrlModel LJ;
    public final Aweme LJFF;
    public final List<String> LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final CreativeRecommendEffectMobModel LJIIIZ;
    public final AiPortraitModelListResponse LJIIJ;
    public final String LJIIJJI;
    public Function1<? super Integer, Unit> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordInspireDetailParam)) {
            return false;
        }
        RecordInspireDetailParam recordInspireDetailParam = (RecordInspireDetailParam) obj;
        return Intrinsics.areEqual(this.LIZ, recordInspireDetailParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, recordInspireDetailParam.LIZIZ) && this.LIZJ == recordInspireDetailParam.LIZJ && Intrinsics.areEqual(this.LIZLLL, recordInspireDetailParam.LIZLLL) && Intrinsics.areEqual(this.LJ, recordInspireDetailParam.LJ) && Intrinsics.areEqual(this.LJFF, recordInspireDetailParam.LJFF) && Intrinsics.areEqual(this.LJI, recordInspireDetailParam.LJI) && Intrinsics.areEqual(this.LJII, recordInspireDetailParam.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, recordInspireDetailParam.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, recordInspireDetailParam.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, recordInspireDetailParam.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, recordInspireDetailParam.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        View view = this.LIZLLL;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Aweme aweme = this.LJFF;
        int iHashCode4 = (iHashCode3 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode5 = (((((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        CreativeRecommendEffectMobModel creativeRecommendEffectMobModel = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (creativeRecommendEffectMobModel == null ? 0 : creativeRecommendEffectMobModel.hashCode())) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        String str = this.LJIIJJI;
        return iHashCode7 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "RecordInspireDetailParam(category=" + this.LIZ + ", dataList=" + this.LIZIZ + ", selectedPosition=" + this.LIZJ + ", selectedCoverView=" + this.LIZLLL + ", selectedCoverUrlModel=" + this.LJ + ", selectedAweme=" + this.LJFF + ", loraUgcPortraitUrlList=" + this.LJI + ", aiEnterFrom=" + this.LJII + ", aiCreatePage=" + this.LJIIIIZZ + ", effectRecommendMobModel=" + this.LJIIIZ + ", loraUgcMultiPortraitListResp=" + this.LJIIJ + ", searchTabName=" + this.LJIIJJI + ')';
    }

    public final String getAiEnterFrom() {
        return this.LJII;
    }

    public final ICategory getCategory() {
        return this.LIZ;
    }

    public final List<MaterialDetail> getDataList() {
        return this.LIZIZ;
    }

    public final Function1<Integer, Unit> getExitDetailCallback() {
        return this.LJIIL;
    }

    public final Aweme getSelectedAweme() {
        return this.LJFF;
    }

    public final UrlModel getSelectedCoverUrlModel() {
        return this.LJ;
    }

    public final View getSelectedCoverView() {
        return this.LIZLLL;
    }

    public final void setExitDetailCallback(Function1<? super Integer, Unit> function1) {
        this.LJIIL = function1;
    }

    public RecordInspireDetailParam(ICategory category, List dataList, int i, SmartImageView smartImageView, UrlModel urlModel, Aweme aweme, List list, String aiEnterFrom, String aiCreatePage, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel, AiPortraitModelListResponse aiPortraitModelListResponse, String str) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(aiCreatePage, "aiCreatePage");
        this.LIZ = category;
        this.LIZIZ = dataList;
        this.LIZJ = i;
        this.LIZLLL = smartImageView;
        this.LJ = urlModel;
        this.LJFF = aweme;
        this.LJI = list;
        this.LJII = aiEnterFrom;
        this.LJIIIIZZ = aiCreatePage;
        this.LJIIIZ = creativeRecommendEffectMobModel;
        this.LJIIJ = aiPortraitModelListResponse;
        this.LJIIJJI = str;
    }
}
