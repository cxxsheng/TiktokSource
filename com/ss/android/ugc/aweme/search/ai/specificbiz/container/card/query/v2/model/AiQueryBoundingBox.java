package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class AiQueryBoundingBox implements Serializable {
    public transient boolean b;

    @SerializedName("mmod_list")
    public List<MMod> mmodList;

    @SerializedName("index")
    public int defaultIndex;
    public transient int a = this.defaultIndex;

    public final int getDefaultIndex() {
        return this.defaultIndex;
    }

    public final List<MMod> getMmodList() {
        return this.mmodList;
    }

    public final boolean getNeedRectAnimation() {
        return this.b;
    }

    public final int getSelectedIndex() {
        return this.a;
    }

    public final void setDefaultIndex(int i) {
        this.defaultIndex = i;
    }

    public final void setMmodList(List<MMod> list) {
        this.mmodList = list;
    }

    public final void setNeedRectAnimation(boolean z) {
        this.b = z;
    }

    public final void setSelectedIndex(int i) {
        this.a = i;
    }
}
