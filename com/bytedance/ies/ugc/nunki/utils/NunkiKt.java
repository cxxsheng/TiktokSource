package com.bytedance.ies.ugc.nunki.utils;

import X.C1277010jE8;
import X.C800620VMb;
import X.C818850VxY;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NunkiKt {
    public static final void LIZ(Function0 originLogic) {
        Intrinsics.checkNotNullParameter(originLogic, "originLogic");
        C818850VxY.LIZ.LIZIZ().LIZIZ(originLogic);
    }

    public static final <R> void LIZJ(String key, Function0<? extends R> originBlock) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(originBlock, "originBlock");
        Nunki nunki = C818850VxY.LIZ;
        if (nunki.LJIIIIZZ && nunki.LJII) {
            C1277010jE8.LIZLLL(originBlock, new ALambdaS203S1100000_27(key, (String) originBlock, 2));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nunki is not working!!!hasInit:");
        sb.append(nunki.LJII);
        NunkiLog.LIZIZ(StringBuilderCache.release(sb));
        originBlock.invoke();
    }

    public static final Object LJ(QUIModule t2, String key) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(key, "key");
        Nunki nunki = C818850VxY.LIZ;
        if (!nunki.LJIIIIZZ && !nunki.LJII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            return t2;
        }
        return C1277010jE8.LIZ(nunki.LIZIZ().LIZLLL(t2, key), t2);
    }

    public static final <R> void LIZIZ(String key, Function0<? extends R> originLogic) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(originLogic, "originLogic");
        Nunki nunki = C818850VxY.LIZ;
        if (nunki.LJIIIIZZ && nunki.LJII) {
            if (!C800620VMb.LIZ()) {
                originLogic.invoke();
                return;
            } else {
                C1277010jE8.LIZLLL(originLogic, new ALambdaS203S1100000_27(key, (String) originLogic, 1));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nunki is not working!!!hasInit:");
        sb.append(nunki.LJII);
        NunkiLog.LIZIZ(StringBuilderCache.release(sb));
        originLogic.invoke();
    }

    public static final void LIZLLL(String key, Function0 nunkiBlock, Function0 originBlock) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(nunkiBlock, "nunkiBlock");
        Intrinsics.checkNotNullParameter(originBlock, "originBlock");
        Nunki nunki = C818850VxY.LIZ;
        if (nunki.LJIIIIZZ && nunki.LJII) {
            Object objLIZJ = nunki.LIZIZ().LIZJ(key, nunkiBlock, originBlock);
            Intrinsics.checkNotNull(objLIZJ);
            C1277010jE8.LIZIZ(objLIZJ, originBlock);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            originBlock.invoke();
        }
    }
}
