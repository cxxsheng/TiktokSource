package com.ss.android.ugc.aweme.tools.draftui.drafttrans;

import X.C2268221DjV;
import X.C706770RhA;
import X.C765970TuS;
import X.C765980TuT;
import X.InterfaceC1382320lxz;
import X.InterfaceC1382460lyD;
import android.app.Application;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DraftTransManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(507));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(483));
    public static String LIZJ;
    public static String LIZLLL;

    public static InterfaceC1382320lxz LIZ() {
        return (InterfaceC1382320lxz) LIZ.getValue();
    }

    public static InterfaceC1382460lyD LIZIZ() {
        return (InterfaceC1382460lyD) LIZIZ.getValue();
    }

    public static void LIZJ(String draftDir, String tempDir) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        LIZJ = FileExtKt.LIZ(tempDir);
        LIZLLL = FileExtKt.LIZ(draftDir);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
        C765980TuT log = C765980TuT.LIZ;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(log, "log");
        C765970TuS.LIZ = applicationLIZIZ;
        C765970TuS.LIZIZ = gson;
        C765970TuS.LIZJ = log;
        C765970TuS.LIZLLL = C706770RhA.LJIIIZ(applicationLIZIZ);
        C765970TuS.LJ = C706770RhA.LJI(applicationLIZIZ);
    }
}
