package com.ss.android.ugc.aweme.utils;

import X.C385001Uv;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS19S1001000_33;
import kotlin.jvm.internal.ALambdaS84S1000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class SocialLog {
    public static final SocialLog LIZ = new SocialLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SocialLog$useAlog$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.utils.SocialLog$useAlog$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (!C385001Uv.LJ("ab_repo_cold_boot").LIZ("familiar_alog_ability", "com/ss/android/ugc/aweme/utils/FamiliarAlogSetting", "ExpGroup2", true)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(522));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS331S0000000_33.get$arr$(790));

    public static ALog.LogInstance LIZJ() {
        return (ALog.LogInstance) LIZLLL.getValue();
    }

    public static void LJFF(String str, Function1 function1) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            function1.invoke(str);
        }
    }

    public final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJ(3, tag, str, null);
    }

    public final void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJ(6, tag, str, null);
    }

    public final void LIZLLL(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJ(4, tag, str, null);
    }

    public static void LJ(final int i, final String str, final String str2, final Throwable th) {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            ((ExecutorService) LIZJ.getValue()).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.utils.SocialLog$log$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    if (i2 != 6) {
                                        SocialLog socialLog = SocialLog.LIZ;
                                        SocialLog.LJFF(str2, new ALambdaS84S1000000_33(str, 6));
                                        Throwable th2 = th;
                                        if (th2 != null) {
                                            String str3 = str;
                                            ALog.LogInstance logInstanceLIZJ = SocialLog.LIZJ();
                                            if (logInstanceLIZJ != null) {
                                                logInstanceLIZJ.LIZIZ(2, str3, th2);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    SocialLog socialLog2 = SocialLog.LIZ;
                                    SocialLog.LJFF(str2, new ALambdaS84S1000000_33(str, 11));
                                    Throwable th3 = th;
                                    if (th3 == null) {
                                        return;
                                    }
                                    String str4 = str;
                                    ALog.LogInstance logInstanceLIZJ2 = SocialLog.LIZJ();
                                    if (logInstanceLIZJ2 == null) {
                                        return;
                                    }
                                    logInstanceLIZJ2.LIZIZ(6, str4, th3);
                                    return;
                                }
                                SocialLog socialLog3 = SocialLog.LIZ;
                                SocialLog.LJFF(str2, new ALambdaS84S1000000_33(str, 10));
                                Throwable th4 = th;
                                if (th4 == null) {
                                    return;
                                }
                                String str5 = str;
                                ALog.LogInstance logInstanceLIZJ3 = SocialLog.LIZJ();
                                if (logInstanceLIZJ3 == null) {
                                    return;
                                }
                                logInstanceLIZJ3.LIZIZ(5, str5, th4);
                                return;
                            }
                            SocialLog socialLog4 = SocialLog.LIZ;
                            SocialLog.LJFF(str2, new ALambdaS84S1000000_33(str, 9));
                            Throwable th5 = th;
                            if (th5 == null) {
                                return;
                            }
                            String str6 = str;
                            ALog.LogInstance logInstanceLIZJ4 = SocialLog.LIZJ();
                            if (logInstanceLIZJ4 == null) {
                                return;
                            }
                            logInstanceLIZJ4.LIZIZ(4, str6, th5);
                            return;
                        }
                        SocialLog socialLog5 = SocialLog.LIZ;
                        SocialLog.LJFF(str2, new ALambdaS84S1000000_33(str, 8));
                        Throwable th6 = th;
                        if (th6 == null) {
                            return;
                        }
                        String str7 = str;
                        ALog.LogInstance logInstanceLIZJ5 = SocialLog.LIZJ();
                        if (logInstanceLIZJ5 == null) {
                            return;
                        }
                        logInstanceLIZJ5.LIZIZ(3, str7, th6);
                        return;
                    }
                    SocialLog socialLog6 = SocialLog.LIZ;
                    SocialLog.LJFF(str2, new ALambdaS84S1000000_33(str, 7));
                    Throwable th7 = th;
                    if (th7 == null) {
                        return;
                    }
                    String str8 = str;
                    ALog.LogInstance logInstanceLIZJ6 = SocialLog.LIZJ();
                    if (logInstanceLIZJ6 == null) {
                        return;
                    }
                    logInstanceLIZJ6.LIZIZ(2, str8, th7);
                }
            });
        } else {
            if (th != null) {
                return;
            }
            LJFF(str2, new ALambdaS19S1001000_33(i, str, 1));
        }
    }
}
