package com.ss.ugc.effectplatform.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class RankingCategoryListModel implements Serializable {
    public List<? extends RankingCategoryModel> category;

    public List<RankingCategoryModel> getCategory() {
        return this.category;
    }

    public RankingCategoryListModel() {
        this(new ArrayList());
    }

    public void setCategory(List<? extends RankingCategoryModel> list) {
        this.category = list;
    }

    public RankingCategoryListModel(List<? extends RankingCategoryModel> list) {
        this.category = list;
    }
}
