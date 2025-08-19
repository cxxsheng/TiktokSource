package com.ss.android.ugc.aweme.juggle.ab;

import X.C822060W6n;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("juggle_interruption_monitor_ab")
/* loaded from: classes14.dex */
public final class JuggleInterruptionAb {

    @Group(isDefault = true, value = "feed_colouring_ab_default")
    public static final JuggleInterruptionConfig LIZ = new JuggleInterruptionConfig(Long.MAX_VALUE, false, Long.MAX_VALUE, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(466));

    public static boolean LIZ() {
        if (!((Boolean) JuggleInterruptionEnable.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!C822060W6n.LIZ) {
            if (!C822060W6n.LIZIZ) {
                return false;
            }
            Iterator<Map.Entry<String, Boolean>> it = C822060W6n.LIZJ.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().booleanValue()) {
                }
            }
            return false;
        }
        return true;
    }
}
