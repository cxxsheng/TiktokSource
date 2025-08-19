package com.bytedance.android.shopping.feed.cardlist.framework.model;

import X.C344260DUv;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class InflowListItem {

    @SerializedName("feed_id")
    public final String LIZ;

    @SerializedName("feed_type")
    public final Integer LIZIZ;

    @SerializedName("lynx_data")
    public final C344260DUv LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 560));
    public final Map<String, Object> LJ = new LinkedHashMap();

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final C344260DUv LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return (String) this.LIZLLL.getValue();
    }
}
