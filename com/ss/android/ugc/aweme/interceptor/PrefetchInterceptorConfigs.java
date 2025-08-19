package com.ss.android.ugc.aweme.interceptor;

import X.C446601hl;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class PrefetchInterceptorConfigs {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("intercept_all")
    public final boolean LIZIZ;

    @SerializedName("intercept_others")
    public final boolean LJI;

    @SerializedName("black_list")
    public final List<String> LIZJ = new ArrayList();

    @SerializedName("white_list")
    public final List<String> LIZLLL = new ArrayList();

    @SerializedName("black_channel_list")
    public final List<String> LJ = new ArrayList();

    @SerializedName("strategy_config")
    public final Map<String, C446601hl> LJFF = MapsKt__MapsKt.emptyMap();
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, Pair<? extends String, ? extends Map<String, ? extends Object>>>>() { // from class: com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorConfigs$strategyChannelConfig$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, Pair<? extends String, ? extends Map<String, ? extends Object>>> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, C446601hl> mapLJFF = this.this$0.LJFF();
            ArrayList arrayList = new ArrayList(mapLJFF.size());
            for (Map.Entry<String, C446601hl> entry : mapLJFF.entrySet()) {
                Iterator<T> it = entry.getValue().LIZIZ().iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(it.next(), new Pair(entry.getKey(), entry.getValue().LIZ()));
                }
                arrayList.add(Unit.INSTANCE);
            }
            return linkedHashMap;
        }
    });

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final Map<String, C446601hl> LJFF() {
        return this.LJFF;
    }

    public final List<String> LJI() {
        return this.LIZLLL;
    }
}
