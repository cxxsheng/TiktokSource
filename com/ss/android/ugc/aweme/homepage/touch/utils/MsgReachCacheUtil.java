package com.ss.android.ugc.aweme.homepage.touch.utils;

import X.C1007780cDt;
import X.C1013470cN4;
import X.C1021060cZJ;
import X.C1021350cZm;
import X.C1021520ca3;
import X.C1021540ca5;
import X.C1021570ca8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes17.dex */
public final class MsgReachCacheUtil {
    public static final Lazy<Keva> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(631));
    public final String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(660));

    public final Keva LIZIZ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final Sequence<String> LIZ() {
        Sequence<String> sequenceFilter;
        if (!MsgReachFrameConfigAB.LIZ()) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence((Set) MsgReachFrameConfigAB.LJ.getValue());
        if (sequenceAsSequence == null || (sequenceFilter = SequencesKt___SequencesKt.filter(sequenceAsSequence, new ALambdaS907S0100000_23(this, 406))) == null) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        return sequenceFilter;
    }

    public MsgReachCacheUtil(String str) {
        this.LIZ = str;
    }

    public final String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachEntity:");
        sb.append(this.LIZ);
        sb.append(':');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(String tabId, C1021060cZJ c1021060cZJ) {
        int iLIZIZ;
        long jLIZJ;
        String str;
        C1013470cN4 c1013470cN4;
        C1021540ca5 c1021540ca5LIZ;
        C1021540ca5 c1021540ca5LIZ2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (c1021060cZJ != null) {
            C1021350cZm c1021350cZm = c1021060cZJ.LJFF;
            boolean z = false;
            if (c1021350cZm != null && (c1021540ca5LIZ2 = c1021350cZm.LIZ()) != null) {
                iLIZIZ = c1021540ca5LIZ2.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            C1021350cZm c1021350cZm2 = c1021060cZJ.LJFF;
            if (c1021350cZm2 != null && (c1021540ca5LIZ = c1021350cZm2.LIZ()) != null) {
                jLIZJ = c1021540ca5LIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            if (iLIZIZ > 0 || jLIZJ > 0) {
                C1021350cZm c1021350cZm3 = c1021060cZJ.LJFF;
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                String str2 = c1021060cZJ.LIZLLL;
                String strLIZ = c1021060cZJ.LJI.LIZ();
                MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021060cZJ);
                if (msgReachGlobalContextLIZ != null && (c1013470cN4 = msgReachGlobalContextLIZ.LIZIZ) != null) {
                    str = c1013470cN4.LJIIIZ;
                } else {
                    str = null;
                }
                C1021520ca3 c1021520ca3 = new C1021520ca3(jCurrentTimeMillis, tabId, str2, c1021350cZm3, strLIZ, str);
                if (c1021060cZJ.LJFF.LJIIJ() == 0) {
                    z = true;
                }
                if (z) {
                    Keva kevaLIZIZ = LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(kevaLIZIZ, "<get-keva>(...)");
                    String strLIZJ = LIZJ(tabId);
                    try {
                        kevaLIZIZ.storeString(strLIZJ, GsonUtil.toJson(c1021520ca3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.ut.msg12", "sacaent4", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("can storeGsonObject ");
                        sb.append(C1021520ca3.class.getSimpleName());
                        sb.append(", key=");
                        sb.append(strLIZJ);
                        ALog.w("CommonKevaUtils", StringBuilderCache.release(sb), e);
                    }
                    C1021570ca8.LIZIZ().erase(tabId);
                    return;
                }
                Keva kevaLIZIZ2 = C1021570ca8.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(kevaLIZIZ2, "access$getDidKeva(...)");
                try {
                    kevaLIZIZ2.storeString(tabId, GsonUtil.toJson(c1021520ca3));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tou.ut.msg12", "sacaent4", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can storeGsonObject ");
                    sb2.append(C1021520ca3.class.getSimpleName());
                    sb2.append(", key=");
                    sb2.append(tabId);
                    ALog.w("CommonKevaUtils", StringBuilderCache.release(sb2), e2);
                }
                LIZIZ().erase(LIZJ(tabId));
                return;
            }
        }
        LIZIZ().erase(LIZJ(tabId));
        C1021570ca8.LIZIZ().erase(tabId);
    }
}
