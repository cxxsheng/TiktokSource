package com.bytedance.forest.model;

import X.C1531190pq6;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class GeckoConfig {
    public File LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public boolean LJII;
    public static final C1531190pq6 LJIIIZ = new Object() { // from class: X.0pq6
    };
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(109));

    public final String getAccessKey() {
        return this.LIZIZ;
    }

    public final String getOfflineDir() {
        return this.LIZJ;
    }

    public final boolean isRelativePath() {
        return this.LJII;
    }

    public final void setRelativePath(boolean z) {
        this.LJII = z;
    }

    public final File LIZ(Context context) {
        if (!this.LJII) {
            return new File(this.LIZJ);
        }
        if (this.LIZ == null) {
            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        }
        try {
            File file = new File(this.LIZ, this.LIZJ);
            if (file.exists()) {
                return file;
            }
            file.mkdirs();
            return file;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.for2.mo.GeckoConfig", "ggecxoffroodirfiwitacc2k", "java/lang/Exception", ProfileManager.VERSION);
            return new File(this.LIZJ);
        }
    }

    public GeckoConfig(long j, String str, String str2, String str3, String str4, String str5, boolean z) {
        this(str, str2, j, str3, str4, str5, z, false);
    }

    public GeckoConfig(String str, String str2, long j, String str3, String str4, String str5, boolean z, boolean z2) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = z;
    }
}
