package com.ss.android.ugc.aweme.search.sse;

import X.C1181130gjU;
import X.C1189940gxh;
import X.C1196770h8i;
import X.C1219820hjt;
import X.C1219840hjv;
import X.C500380Jd3;
import X.InterfaceC1219890hk0;
import Y.AObjectS164S0100000_26;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.sse.model.LoadState;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SseNetworkManager {
    public static final Lazy<Map<String, WeakReference<SseNetworkManager>>> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(809));
    public final C1189940gxh LIZ;
    public InterfaceC1219890hk0 LIZIZ;
    public final C1219820hjt LIZJ;
    public String LIZLLL;
    public long LJ;

    public final void LIZIZ() {
        String str = this.LIZLLL;
        if (str != null) {
            LJFF.getValue().remove(str);
            this.LIZLLL = null;
        }
    }

    public final void LIZ() {
        C1219820hjt c1219820hjt = this.LIZJ;
        if (c1219820hjt.LIZLLL != null && (!r0.LIZIZ())) {
            C1196770h8i.LJ(c1219820hjt.LJII, new C1219840hjv(LoadState.CANCEL, null, null, null, 0L, 0L, 62));
            c1219820hjt.LJIJJ();
        }
    }

    public SseNetworkManager(LifecycleOwner lifecycleOwner, C1189940gxh config) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        C1219820hjt c1219820hjt = new C1219820hjt(config.LIZ, config.LIZIZ, config.LIZJ);
        this.LIZJ = c1219820hjt;
        AObjectS164S0100000_26 aObjectS164S0100000_26 = new AObjectS164S0100000_26(this, 169);
        c1219820hjt.LJI.LIZ(lifecycleOwner, new AObjectS164S0100000_26(this, 170));
        c1219820hjt.LJII.LIZ(lifecycleOwner, aObjectS164S0100000_26);
        this.LJ = -1L;
    }

    public final void LIZJ(Map<String, Object> params, InterfaceC1219890hk0 callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ();
        this.LIZIZ = callback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request, path: ");
        sb.append(this.LIZ.LIZ);
        C1181130gjU.LIZ("SseNetworkManager", StringBuilderCache.release(sb));
        String strLIZ = C500380Jd3.LIZ();
        LJFF.getValue().put(strLIZ, new WeakReference<>(this));
        callback.LLJJJ(strLIZ);
        this.LIZLLL = strLIZ;
        this.LJ = System.currentTimeMillis();
        this.LIZJ.LIZ(params, false);
    }
}
