package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils;

import X.C036U;
import X.C03RD;
import X.C03RK;
import X.C917820Zsn;
import X.InterfaceC888203Sj;
import X.InterfaceC888303Sk;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceProviderBlockList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.SequenceItemProviderWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonSequenceHandler;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SequenceStatisticsCenter implements C03RD {
    public static final SequenceStatisticsCenter a = new SequenceStatisticsCenter();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(448));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(449));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(447));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(450));
    public static final ConcurrentHashMap<String, C036U> f;
    public static final Lazy g;

    public static Map LIZJ() {
        return (Map) b.getValue();
    }

    @Override // X.C03RD
    public final boolean LJIL() {
        Iterator it = LIZJ().values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((InterfaceC888303Sk) it.next()).LIZIZ().iterator();
            while (it2.hasNext()) {
                ((InterfaceC888203Sj) it2.next()).LIZ();
            }
        }
        return false;
    }

    static {
        ConcurrentHashMap<String, C036U> concurrentHashMap = new ConcurrentHashMap<>();
        GifImageSpanUtilsKt.tryCatch(new ALambdaS832S0100000_1(concurrentHashMap, (ConcurrentHashMap<String, C036U>) 229), AFLambdaS353S0000000_1.get$arr$(280));
        f = concurrentHashMap;
        g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(446));
    }

    public final JSONArray LIZIZ(String key) {
        JSONArray jSONArrayLIZLLL;
        Intrinsics.checkNotNullParameter(key, "key");
        for (CommonSequenceHandler commonSequenceHandler : (List) g.getValue()) {
            commonSequenceHandler.getClass();
            if (commonSequenceHandler.LJIIIIZZ().get(key) != null && (jSONArrayLIZLLL = commonSequenceHandler.LIZLLL(key)) != null) {
                return jSONArrayLIZLLL;
            }
        }
        return null;
    }

    @Override // X.C03RD
    public void onMiscEvent(String str, JSONObject jSONObject) {
        C03RK.onMiscEvent(this, str, jSONObject);
    }

    public final void LIZ(String itemName, C917820Zsn provider) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (ArraysKt___ArraysKt.contains((String[]) SequenceProviderBlockList.LIZIZ.getValue(), itemName)) {
            return;
        }
        f.put(itemName, new SequenceItemProviderWrapper(provider));
    }

    @Override // X.C03RD
    public final boolean LJJLIIIIJ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = LIZJ().values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((InterfaceC888303Sk) it.next()).LIZIZ().iterator();
            while (it2.hasNext()) {
                if (((InterfaceC888203Sj) it2.next()).LIZLLL(event, jSONObject)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C03RD
    public final void onEventV3(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!StringsKt__StringsKt.isBlank(event) && jSONObject != null) {
            Iterator it = LIZJ().values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((InterfaceC888303Sk) it.next()).LIZIZ().iterator();
                while (it2.hasNext()) {
                    ((InterfaceC888203Sj) it2.next()).LIZJ(event, jSONObject);
                }
            }
        }
    }

    @Override // X.C03RD
    public void onEvent(String str, String str2, String str3, long j, long j2, String str4) {
        C03RK.onEvent(this, str, str2, str3, j, j2, str4);
    }
}
