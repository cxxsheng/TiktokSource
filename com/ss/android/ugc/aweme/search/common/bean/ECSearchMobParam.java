package com.ss.android.ugc.aweme.search.common.bean;

import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchMobParam {
    public int LIZIZ;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public boolean LJIJJ;
    public String LIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public LogPbBean LJFF = new LogPbBean();
    public String LJI = "";
    public int LJII = -1;
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public int LJIILJJIL = 7;
    public String LJIILL = "";
    public String LJIJ = "";
    public int LJIJI = 73;
    public List<String> LJIJJLI = new ArrayList();

    public final ECSearchMobParam setEnterFromSecond(String str) {
        return this;
    }

    public final ECSearchMobParam setInMixSearch(boolean z) {
        return this;
    }

    public final ECSearchMobParam setLogPbBeanStr(String logPbStr) {
        Intrinsics.checkNotNullParameter(logPbStr, "logPbStr");
        return this;
    }

    public final String getEcomSceneId() {
        return this.LJIILLIIL;
    }

    public final String getEcommerceSubTabName() {
        return this.LJIIZILJ;
    }

    public final String getSearchLabel() {
        return this.LJIJ;
    }

    public final String getSearchTypeStr() {
        return this.LJIILL;
    }

    public final int getTabIndex() {
        return this.LIZIZ;
    }

    public final ECSearchMobParam setEcomSceneId(String str) {
        this.LJIILLIIL = str;
        return this;
    }

    public final ECSearchMobParam setEcommerceSubTabName(String str) {
        this.LJIIZILJ = str;
        return this;
    }

    public final ECSearchMobParam setSearchType(int i) {
        this.LJIILJJIL = i;
        return this;
    }

    public final ECSearchMobParam setTabIndex(int i) {
        this.LIZIZ = i;
        return this;
    }

    public final ECSearchMobParam setSearchKeywordList(List<String> keywordList) {
        Intrinsics.checkNotNullParameter(keywordList, "keywordList");
        this.LJIJJLI = keywordList;
        return this;
    }

    public final ECSearchMobParam setSearchLabel(String searchLabel) {
        Intrinsics.checkNotNullParameter(searchLabel, "searchLabel");
        this.LJIJ = searchLabel;
        return this;
    }

    public final ECSearchMobParam setSearchTypeStr(String searchTypeStr) {
        Intrinsics.checkNotNullParameter(searchTypeStr, "searchTypeStr");
        this.LJIILL = searchTypeStr;
        return this;
    }
}
