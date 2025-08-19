package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecommendSearchWordsModel implements Serializable {
    public List<EffectNameModel> effects;
    public String impr_id;
    public String search_tips;

    public final RecommendSearchWordsModel copy(String str, String str2, List<EffectNameModel> list) {
        return new RecommendSearchWordsModel(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendSearchWordsModel)) {
            return false;
        }
        RecommendSearchWordsModel recommendSearchWordsModel = (RecommendSearchWordsModel) obj;
        return Intrinsics.areEqual(this.search_tips, recommendSearchWordsModel.search_tips) && Intrinsics.areEqual(this.impr_id, recommendSearchWordsModel.impr_id) && Intrinsics.areEqual(this.effects, recommendSearchWordsModel.effects);
    }

    public int hashCode() {
        String str = this.search_tips;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.impr_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<EffectNameModel> list = this.effects;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendSearchWordsModel(search_tips=");
        sb.append((Object) this.search_tips);
        sb.append(", impr_id=");
        sb.append((Object) this.impr_id);
        sb.append(", effects=");
        sb.append(this.effects);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<EffectNameModel> getEffects() {
        return this.effects;
    }

    public final String getImpr_id() {
        return this.impr_id;
    }

    public final String getSearch_tips() {
        return this.search_tips;
    }

    public RecommendSearchWordsModel() {
        this(null, null, null);
    }

    public final void setEffects(List<EffectNameModel> list) {
        this.effects = list;
    }

    public final void setImpr_id(String str) {
        this.impr_id = str;
    }

    public final void setSearch_tips(String str) {
        this.search_tips = str;
    }

    public RecommendSearchWordsModel(String str, String str2, List<EffectNameModel> list) {
        this.search_tips = str;
        this.impr_id = str2;
        this.effects = list;
    }
}
