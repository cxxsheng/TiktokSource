package com.ss.android.ugc.aweme.logger;

import X.C1053060dOv;
import X.InterfaceC1053030dOs;
import X.InterfaceC1240890iHs;
import com.ss.android.ugc.aweme.comment.logger.LoggerLevel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLoggerHunterEngine implements InterfaceC1053030dOs {
    public static final CommentLoggerHunterEngine LIZ = new CommentLoggerHunterEngine();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1292));

    @Override // X.InterfaceC1053030dOs
    public final void LIZ(LoggerLevel level, String str, String str2, String str3, Map<String, String> map, Throwable th) {
        Intrinsics.checkNotNullParameter(level, "level");
        int i = C1053060dOv.LIZ[level.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((InterfaceC1240890iHs) LIZIZ.getValue()).LJII(str, str2, map, th);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ((InterfaceC1240890iHs) LIZIZ.getValue()).LJII(str, str2, map, th);
            return;
        }
        ((InterfaceC1240890iHs) LIZIZ.getValue()).i(str, str2, map);
    }
}
