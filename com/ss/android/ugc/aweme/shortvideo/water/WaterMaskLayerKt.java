package com.ss.android.ugc.aweme.shortvideo.water;

import X.C0I86;
import X.C2317371Fga;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class WaterMaskLayerKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(260));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(261));

    public static final String LIZ(boolean z) {
        String str;
        boolean zLIZIZ;
        if (z) {
            str = "av_ic_water_mark_9_16.png";
        } else {
            str = "av_ic_water_mark_16_9.png";
        }
        Application application = C2317371Fga.LIZ;
        File file = new File((String) LIZIZ.getValue());
        if (file.exists() || file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getAbsoluteFile());
            sb.append("/");
            sb.append(str);
            File file2 = new File(StringBuilderCache.release(sb));
            if (file2.exists()) {
                return file2.getAbsolutePath();
            }
            try {
                zLIZIZ = C0I86.LIZIZ(application.getAssets().open(str), new FileOutputStream(file2));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.wat5.fil19", "trcopfi", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                zLIZIZ = false;
            }
            if (zLIZIZ) {
                return file2.getAbsolutePath();
            }
        }
        return null;
    }
}
