package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RecommendCardData implements Serializable {
    public final List<LiveGoodsShelvesCard> card_list;
    public final String city_name;
    public final String closest;
    public final String explain_title;
    public final long total;

    public final RecommendCardData copy(List<LiveGoodsShelvesCard> list, long j, String city_name, String explain_title, String closest) {
        Intrinsics.checkNotNullParameter(city_name, "city_name");
        Intrinsics.checkNotNullParameter(explain_title, "explain_title");
        Intrinsics.checkNotNullParameter(closest, "closest");
        return new RecommendCardData(list, j, city_name, explain_title, closest);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendCardData)) {
            return false;
        }
        RecommendCardData recommendCardData = (RecommendCardData) obj;
        return Intrinsics.areEqual(this.card_list, recommendCardData.card_list) && this.total == recommendCardData.total && Intrinsics.areEqual(this.city_name, recommendCardData.city_name) && Intrinsics.areEqual(this.explain_title, recommendCardData.explain_title) && Intrinsics.areEqual(this.closest, recommendCardData.closest);
    }

    public int hashCode() {
        List<LiveGoodsShelvesCard> list = this.card_list;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.total;
        return (((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.city_name.hashCode()) * 31) + this.explain_title.hashCode()) * 31) + this.closest.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendCardData(card_list=");
        sb.append(this.card_list);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(", city_name=");
        sb.append(this.city_name);
        sb.append(", explain_title=");
        sb.append(this.explain_title);
        sb.append(", closest=");
        sb.append(this.closest);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<LiveGoodsShelvesCard> getCard_list() {
        return this.card_list;
    }

    public final String getCity_name() {
        return this.city_name;
    }

    public final String getClosest() {
        return this.closest;
    }

    public final String getExplain_title() {
        return this.explain_title;
    }

    public final long getTotal() {
        return this.total;
    }

    public RecommendCardData() {
        this(null, 0L, "", "", "");
    }

    public RecommendCardData(List<LiveGoodsShelvesCard> list, long j, String city_name, String explain_title, String closest) {
        Intrinsics.checkNotNullParameter(city_name, "city_name");
        Intrinsics.checkNotNullParameter(explain_title, "explain_title");
        Intrinsics.checkNotNullParameter(closest, "closest");
        this.card_list = list;
        this.total = j;
        this.city_name = city_name;
        this.explain_title = explain_title;
        this.closest = closest;
    }
}
