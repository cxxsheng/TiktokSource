package com.ss.android.ugc.aweme.marketing.impl;

import O.O;
import X.C1113160exr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WidgetDataStore {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(357));
    public static final ArrayList<C1113160exr> LIZIZ = new ArrayList<>();

    public static Keva LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ() {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.marketing.impl.WidgetDataStore.LIZ():java.util.List");
    }

    public static void LIZJ(String str, List list) {
        if (list != null && !list.isEmpty()) {
            Keva kevaLIZIZ = LIZIZ();
            try {
                if (list == null) {
                    kevaLIZIZ.erase(str);
                    return;
                } else {
                    kevaLIZIZ.storeString(str, GsonUtil.toJson(list));
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.wid4", "saorera", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("CommonKevaUtils", O.C("can storeGsonObject ", List.class.getSimpleName(), ", key=", str), e);
                return;
            }
        }
        LIZIZ().erase(str);
    }
}
