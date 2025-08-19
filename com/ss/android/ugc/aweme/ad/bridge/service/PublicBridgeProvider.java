package com.ss.android.ugc.aweme.ad.bridge.service;

import android.util.LongSparseArray;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.ad.bridge.api.annotation.AdBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class PublicBridgeProvider {
    public static final LongSparseArray<ArrayList<Function1<ContextProviderFactory, IBridgeMethod>>> LIZ = new LongSparseArray<>();
    public static final HashMap<String, Function1<ContextProviderFactory, IBridgeMethod>> LIZIZ = new HashMap<>();
    public static final Lazy LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String strName;
        long[] jArrGroup;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(222));
        LIZJ = lazy;
        List list = (List) lazy.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Pair) obj).getFirst() != null) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AdBridge adBridge = (AdBridge) pair.getFirst();
            if (adBridge != null && (jArrGroup = adBridge.group()) != null) {
                for (long j : jArrGroup) {
                    LongSparseArray<ArrayList<Function1<ContextProviderFactory, IBridgeMethod>>> longSparseArray = LIZ;
                    if (longSparseArray.get(j) == null) {
                        longSparseArray.put(j, new ArrayList<>());
                    }
                    ArrayList arrayList2 = longSparseArray.get(j);
                    if (arrayList2 != null) {
                        arrayList2.add(pair.getSecond());
                    }
                }
            }
            AdBridge adBridge2 = (AdBridge) pair.getFirst();
            if (adBridge2 != null && (strName = adBridge2.name()) != null) {
                LIZIZ.put(strName, pair.getSecond());
            }
        }
    }

    public static AdBridge LIZ(Class cls) {
        return (AdBridge) cls.getAnnotation(AdBridge.class);
    }
}
