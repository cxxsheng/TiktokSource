package com.ss.android.ugc.aweme.trade.goods.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SettingData {

    @SerializedName("match_urls")
    public final List<String> matchUrls;

    public final SettingData copy(List<String> list) {
        return new SettingData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SettingData) && Intrinsics.areEqual(this.matchUrls, ((SettingData) obj).matchUrls);
    }

    public int hashCode() {
        List<String> list = this.matchUrls;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingData(matchUrls=");
        sb.append(this.matchUrls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getMatchUrls() {
        return this.matchUrls;
    }

    public SettingData() {
        this(CollectionsKt__CollectionsJVMKt.listOf("detail_pay_footer/template.js"));
    }

    public SettingData(List<String> list) {
        this.matchUrls = list;
    }
}
