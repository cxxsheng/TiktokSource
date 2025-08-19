package com.ss.android.ugc.aweme.app.launch;

import Y.AConsumerS112S0100000_25;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.internal.schedulers.SingleScheduler;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;

/* loaded from: classes19.dex */
public final class ProcessBindCoreManager {
    public static int LIZIZ;
    public static volatile boolean LIZJ;
    public static int LIZ = UserPublishActiveness.INVALID_VALUE;
    public static final Set<Integer> LIZLLL = new LinkedHashSet();

    public static void LIZ() {
        if (LIZJ(1)) {
            LIZIZ();
        }
        if (LIZJ(4)) {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(new SingleScheduler()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(262), 27));
        }
    }

    public static void LIZIZ() {
        Set set;
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        Set<Integer> set2 = LIZLLL;
        synchronized (set2) {
            set = CollectionsKt___CollectionsKt.toSet(set2);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (LIZJ(8)) {
                JatoXL.bindLittleCore(iIntValue);
            }
            int i = LIZ;
            if (i != Integer.MAX_VALUE) {
                JatoXL.setPriority(iIntValue, i);
            }
        }
    }

    public static boolean LIZJ(int i) {
        if ((i & LIZIZ) > 0) {
            return true;
        }
        return false;
    }
}
