package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.model.hubble.SearchQueryImageInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes20.dex */
public class SearchHistory {

    @SerializedName("deep_think")
    public int deepThink;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public SearchHistoryExtra extra;

    @SerializedName("image_info")
    public SearchQueryImageInfo imageInfo;

    @SerializedName("is_frequent_hist")
    public boolean isFrequentHist;

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("life_recent_source")
    public List<String> lifeRecentSource;

    @SerializedName("scene_type")
    public int sceneType;
    public String sourceType;

    @SerializedName("int")
    public int type;

    @SerializedName("uid")
    public String uid;

    @SerializedName("when")
    public long when;

    @SerializedName("word_reason")
    public String wordReason;

    @SerializedName("word_type")
    public String wordType;

    public final int LIZ() {
        return this.deepThink;
    }

    public final SearchHistoryExtra LIZIZ() {
        return this.extra;
    }

    public final SearchQueryImageInfo LIZJ() {
        return this.imageInfo;
    }

    public final String LIZLLL() {
        return this.keyword;
    }

    public final List<String> LJ() {
        return this.lifeRecentSource;
    }

    public final int LJFF() {
        return this.sceneType;
    }

    public final String LJII() {
        return this.sourceType;
    }

    public final int LJIIIIZZ() {
        return this.type;
    }

    public final String LJIIIZ() {
        return this.uid;
    }

    public final long LJIIJ() {
        return this.when;
    }

    public final String LJIIJJI() {
        return this.wordReason;
    }

    public final String LJIIL() {
        return this.wordType;
    }

    public final boolean LJIILIIL() {
        return this.isFrequentHist;
    }

    public SearchHistory() {
        this.lifeRecentSource = new ArrayList();
        this.isFrequentHist = false;
    }

    public final String LJI() {
        List<String> list = this.lifeRecentSource;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.lifeRecentSource.get(0);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.keyword, this.uid});
    }

    public final void LJIILJJIL(int i) {
        this.deepThink = i;
    }

    public final void LJIILL(SearchHistoryExtra searchHistoryExtra) {
        this.extra = searchHistoryExtra;
    }

    public final void LJIILLIIL(boolean z) {
        this.isFrequentHist = z;
    }

    public final void LJIIZILJ(SearchQueryImageInfo searchQueryImageInfo) {
        this.imageInfo = searchQueryImageInfo;
    }

    public final void LJIJ(String str) {
        this.keyword = str;
    }

    public final void LJIJI(List<String> list) {
        this.lifeRecentSource = list;
    }

    public final void LJIJJ(int i) {
        this.sceneType = i;
    }

    public final void LJIJJLI(String str) {
        this.sourceType = str;
    }

    public final void LJIL(String str) {
        this.uid = str;
    }

    public final void LJJ(long j) {
        this.when = j;
    }

    public final void LJJI(String str) {
        this.wordReason = str;
    }

    public final void LJJIFFI(String str) {
        this.wordType = str;
    }

    public SearchHistory(String str) {
        this.lifeRecentSource = new ArrayList();
        this.isFrequentHist = false;
        this.keyword = str;
        this.type = 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchHistory searchHistory = (SearchHistory) obj;
        String str = this.keyword;
        if (str != null) {
            if (!str.equals(searchHistory.keyword)) {
                return false;
            }
        } else if (searchHistory.keyword != null) {
            return false;
        }
        String str2 = this.uid;
        if (str2 != null) {
            if (str2.equals(searchHistory.uid)) {
                return true;
            }
            return false;
        }
        if (searchHistory.uid == null) {
            return true;
        }
        return false;
    }

    public SearchHistory(String str, int i) {
        this.lifeRecentSource = new ArrayList();
        this.isFrequentHist = false;
        this.keyword = str;
        this.type = i;
    }

    public SearchHistory(String str, int i, String str2) {
        this.lifeRecentSource = new ArrayList();
        this.isFrequentHist = false;
        this.keyword = str;
        this.type = i;
        this.uid = str2;
    }
}
