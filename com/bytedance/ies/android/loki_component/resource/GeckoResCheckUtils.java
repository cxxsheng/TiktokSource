package com.bytedance.ies.android.loki_component.resource;

import X.C1519230pWo;
import X.C1540640q5L;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public final class GeckoResCheckUtils {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 140));
    public final Context LIZIZ;
    public final String LIZJ;

    public GeckoResCheckUtils(Context context, String str) {
        this.LIZIZ = context;
        this.LIZJ = str;
    }

    public final boolean LIZ(String str, String str2) {
        Object objCreateFailure;
        boolean zLIZ = false;
        if (str == null || str2 == null) {
            return false;
        }
        try {
            C1540640q5L c1540640q5L = (C1540640q5L) this.LIZ.getValue();
            if (c1540640q5L != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('/');
                sb.append(str2);
                zLIZ = c1540640q5L.LIZ(StringBuilderCache.release(sb));
            }
            objCreateFailure = Boolean.valueOf(zLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.res2.GeckoResCheckUtils", "checkIsExists", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1519230pWo.LIZ(28, "gecko_file_check", thM1869exceptionOrNullimpl.toString(), null, null, null);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public final File LIZIZ(String str, String str2) {
        Object objCreateFailure;
        String strLIZIZ;
        Object obj = null;
        if (str == null || str2 == null) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            C1540640q5L c1540640q5L = (C1540640q5L) this.LIZ.getValue();
            if (c1540640q5L != null && (strLIZIZ = c1540640q5L.LIZIZ(strRelease)) != null) {
                objCreateFailure = new File(strLIZIZ);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.res2.GeckoResCheckUtils", "getGeckoFile", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1519230pWo.LIZ(28, "gecko_file_check", thM1869exceptionOrNullimpl.toString(), null, null, null);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (File) obj;
    }
}
