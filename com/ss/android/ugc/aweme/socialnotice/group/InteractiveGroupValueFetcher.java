package com.ss.android.ugc.aweme.socialnotice.group;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class InteractiveGroupValueFetcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((InteractiveGroupValueFetcher$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueFetcher$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("interactive_general_group");
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    public static int LIZ() {
        if (LIZIZ("5") != -1) {
            return LIZIZ("5");
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 456;
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    public static int LIZIZ(String str) {
        int i = -1;
        try {
            i = ((Keva) LIZ.getValue()).getInt(str, -1);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.gr.int104", "gkeva", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }
}
