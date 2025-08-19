package com.ss.android.ecom.pigeon.base.monitor;

import X.C1100850ee0;
import X.InterfaceC1100100ecn;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class PigeonChainMonitor {
    public static final Lazy<PigeonChainMonitor> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(144));
    public final Type LIZ = new TypeToken<Map<String, ? extends String>>() { // from class: X.01mK
    }.getType();

    public static long LIZ(long j, long j2) {
        if (j != 0 && j2 != 0) {
            return Math.max(-100000L, j2 - j);
        }
        return -100001L;
    }

    public static long LIZIZ(long j, String str, Map map) {
        Double doubleOrNull;
        String str2 = null;
        if (map != null) {
            str2 = (String) map.get(str);
        }
        if (str2 == null || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str2)) == null) {
            return 0L;
        }
        Long lValueOf = Long.valueOf(MathKt__MathJVMKt.roundToLong(doubleOrNull.doubleValue()) + j);
        if (lValueOf.longValue() <= 0) {
            return 0L;
        }
        return lValueOf.longValue();
    }

    public final void LIZJ(IMessageModel message, int i, C1100850ee0 extra, InterfaceC1100100ecn depContext) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, PigeonDispatchers.INSTANCE.getDefault(), null, new PigeonChainMonitor$reportChain$1(this, message, i, extra, depContext, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x030a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ecom.pigeon.message.model.IMessageModel r58, int r59, X.C1100850ee0 r60, X.InterfaceC1100100ecn r61) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.base.monitor.PigeonChainMonitor.LIZLLL(com.ss.android.ecom.pigeon.message.model.IMessageModel, int, X.0ee0, X.0ecn):void");
    }
}
