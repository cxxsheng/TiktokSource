package com.bytedance.android.livesdk.livecommerce.utils;

import X.C625110OXa;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveBstReport implements IBstReporter {
    public final Function0<Map<String, String>> LIZ;
    public final Function2<String, Map<String, String>, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public LiveBstReport(Function0<? extends Map<String, String>> originParams, Function2<? super String, ? super Map<String, String>, Unit> function2) {
        Intrinsics.checkNotNullParameter(originParams, "originParams");
        this.LIZ = originParams;
        this.LIZIZ = function2;
    }

    @Override // com.bytedance.android.bst.api.IBstReporter
    public final void report(String eventName, Map<Object, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
            ThreadUtilKt.LIZIZ(new ALambdaS143S1200000_14(this, (LiveBstReport) eventName, (String) params, (Map<Object, ? extends Object>) 9));
        } else {
            LIZ(eventName, params);
        }
    }

    public final void LIZ(String str, Map<Object, ? extends Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ.invoke());
        linkedHashMap.put("bst_group_type", "live");
        for (Map.Entry<Object, ? extends Object> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(key.toString(), value.toString());
            }
        }
        Function2<String, Map<String, String>, Unit> function2 = this.LIZIZ;
        if (function2 != null) {
            function2.invoke(str, linkedHashMap);
        } else {
            C625110OXa.LJ(str, linkedHashMap);
        }
    }
}
