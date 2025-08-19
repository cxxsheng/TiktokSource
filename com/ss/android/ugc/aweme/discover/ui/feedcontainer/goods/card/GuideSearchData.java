package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.CommodityUIInfo;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GuideSearchDataBindConfig;
import java.util.List;

/* loaded from: classes15.dex */
public final class GuideSearchData {

    @SerializedName("guide_search_words")
    public List<GuideSearchWord> LIZ;

    @SerializedName("guide_search_wordsv2")
    public GuideSearchWordsV2 LIZIZ;

    @SerializedName("guide_search_words_extra")
    public GuideSearchWordsExtra LIZJ;

    @SerializedName("guide_search_info")
    public GuideSearchDataBindConfig LIZLLL;

    @SerializedName("hide_guide_search_words")
    public String LJ;

    @SerializedName("ui_info")
    public CommodityUIInfo LJFF;
    public Boolean LJI = Boolean.FALSE;

    public final void setResultFrom(Integer num) {
    }

    public final GuideSearchWordsExtra LIZ() {
        return this.LIZJ;
    }

    public final GuideSearchWordsV2 LIZIZ() {
        return this.LIZIZ;
    }

    public final GuideSearchDataBindConfig LIZJ() {
        return this.LIZLLL;
    }

    public final List<GuideSearchWord> LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final Boolean isPreBindData() {
        return this.LJI;
    }

    public final void LJFF(GuideSearchWordsV2 guideSearchWordsV2) {
        this.LIZIZ = guideSearchWordsV2;
    }

    public final void LJI(GuideSearchDataBindConfig guideSearchDataBindConfig) {
        this.LIZLLL = guideSearchDataBindConfig;
    }

    public final void LJII(List<GuideSearchWord> list) {
        this.LIZ = list;
    }

    public final void LJIIIIZZ(String str) {
        this.LJ = str;
    }

    public final void setPreBindData(Boolean bool) {
        this.LJI = bool;
    }
}
