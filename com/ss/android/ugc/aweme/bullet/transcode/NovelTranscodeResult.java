package com.ss.android.ugc.aweme.bullet.transcode;

import X.C2217191BjO;
import X.C2218321BlD;
import X.C2218641Blj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class NovelTranscodeResult {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 180));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 182));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 184));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 181));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 179));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 183));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 178));

    public final C2217191BjO LIZIZ() {
        return (C2217191BjO) this.LJI.getValue();
    }

    public final String LIZJ() {
        return (String) this.LIZLLL.getValue();
    }

    public static JSONObject LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.NovelTranscodeResult", "gjob", "java/lang/Exception", ProfileManager.VERSION);
            C2218321BlD c2218321BlD = C2218321BlD.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NovelTranscodeResult.kt NovelTranscodeResult getJsonObject: exception ");
            sb.append(e.getMessage());
            C2218321BlD.LIZJ(c2218321BlD, StringBuilderCache.release(sb));
            C2218641Blj.LJIILLIIL(3205, "小说转码JSON解析出错");
            return null;
        }
    }

    public NovelTranscodeResult(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
