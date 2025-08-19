package com.bytedance.android.monitorV2.lynx.impl;

import X.C1901340zT7;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.lynx.tasm.LynxView;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class LynxProxy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(87));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(85));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(86));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(84));

    public static void LIZ(LynxView lynxView) {
        if (lynxView != null) {
            Lazy lazy = LIZ;
            if (((C1901340zT7) lazy.getValue()).LIZ() != null) {
                Map<String, Object> singleMap = ContainerDataCache.INSTANCE.getContainerInfoByView(lynxView).toSingleMap();
                MonitorLog.i("setExtraTiming_containerInfoData", singleMap.toString());
                C1901340zT7 c1901340zT7 = (C1901340zT7) lazy.getValue();
                c1901340zT7.getClass();
                c1901340zT7.LJ = new WeakReference<>(lynxView);
                Object[] objArr = new Object[1];
                String[] strArr = {"open_time", "container_init_start", "container_init_end", "prepare_template_start", "prepare_template_end"};
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i = 0;
                do {
                    String str = strArr[i];
                    if (singleMap.containsKey(str)) {
                        linkedHashMap.put(str, singleMap.get(str));
                    }
                    i++;
                } while (i < 5);
                objArr[0] = linkedHashMap;
                c1901340zT7.LIZIZ(objArr);
            }
        }
    }
}
