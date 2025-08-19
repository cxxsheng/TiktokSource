package com.ss.ugc.effectplatform.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class RankingDesignerInfoConvertModel implements Serializable {
    public List<? extends RankingDesignerInfoModel> data;
    public int total;

    public List<RankingDesignerInfoModel> getData() {
        return this.data;
    }

    public int getTotal() {
        return this.total;
    }

    public RankingDesignerInfoConvertModel() {
        this(null, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankingDesignerInfoConvertModel(data=");
        sb.append(getData());
        sb.append(", total=");
        sb.append(getTotal());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void setData(List<? extends RankingDesignerInfoModel> list) {
        this.data = list;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public RankingDesignerInfoConvertModel(List<? extends RankingDesignerInfoModel> list, int i) {
        this.data = list;
        this.total = i;
    }
}
