package com.ss.android.ugc.aweme.feed.model;

import java.util.List;

/* loaded from: classes2.dex */
public final class PageDataParam {
    public List<Aweme> awemeList;
    public Boolean isClear;
    public Integer queryType;

    public final List<Aweme> LIZ() {
        return this.awemeList;
    }

    public final Integer LIZIZ() {
        return this.queryType;
    }

    public final Boolean LIZJ() {
        return this.isClear;
    }

    public final void LIZLLL(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void LJ(Boolean bool) {
        this.isClear = bool;
    }

    public final void LJFF(Integer num) {
        this.queryType = num;
    }
}
