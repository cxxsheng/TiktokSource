package com.ss.android.ugc.aweme.pad_impl.performance.base;

import X.C786830Un0;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0000100_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class NetworkRecorder {
    public static final List<C786830Un0> LIZ;
    public static final NetworkRecorder$updateRunnable$1 LIZIZ;
    public static boolean LIZJ;

    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.pad_impl.performance.base.NetworkRecorder$updateRunnable$1] */
    static {
        String[] stringArray = ((Keva) ExtensionsKt.LIZJ.getValue()).getStringArray("network_record", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String value : stringArray) {
            Intrinsics.checkNotNull(value);
            Intrinsics.checkNotNullParameter(value, "value");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            arrayList.add(new C786830Un0(Integer.parseInt((String) listSplit$default.get(0)), Long.parseLong((String) listSplit$default.get(1)), Long.parseLong((String) listSplit$default.get(2))));
        }
        LIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        LIZIZ = new Runnable() { // from class: com.ss.android.ugc.aweme.pad_impl.performance.base.NetworkRecorder$updateRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<C786830Un0> list = NetworkRecorder.LIZ;
                C786830Un0 c786830Un0 = (C786830Un0) CollectionsKt__MutableCollectionsKt.removeLastOrNull(list);
                if (c786830Un0 != null) {
                    list.add(new C786830Un0(c786830Un0.LIZ, c786830Un0.LIZIZ, jCurrentTimeMillis));
                }
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new ALambdaS24S0000100_19(jCurrentTimeMillis, 9));
                Keva keva = (Keva) ExtensionsKt.LIZJ.getValue();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C786830Un0) it.next()).toString());
                }
                keva.storeStringArray("network_record", (String[]) arrayList2.toArray(new String[0]));
                ExtensionsKt.LIZ("network_record").postDelayed(this, 60000L);
                if (!NetworkRecorder.LIZJ) {
                    NetworkRecorder.LIZJ = true;
                    HashMap map = new HashMap();
                    int i = -1;
                    do {
                        map.put("level_" + i, String.valueOf(NetworkRecorder.LIZ(i)));
                        i++;
                    } while (i < 9);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_network_quality", map, "com.ss.android.ugc.aweme.pad_impl.performance.base.NetworkRecorder", "com.ss.android.ugc.aweme.pad_impl.performance.base.NetworkRecorder", "report", "()V", "0");
                }
            }
        };
    }

    public static float LIZ(int i) {
        long j = 0;
        long j2 = 0;
        for (C786830Un0 c786830Un0 : LIZ) {
            j2 += c786830Un0.LIZJ - c786830Un0.LIZIZ;
        }
        if (j2 <= 60000) {
            return 1.0f;
        }
        List<C786830Un0> list = LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C786830Un0) obj).LIZ >= i) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C786830Un0 c786830Un02 = (C786830Un0) it.next();
            j += c786830Un02.LIZJ - c786830Un02.LIZIZ;
        }
        return j / j2;
    }
}
