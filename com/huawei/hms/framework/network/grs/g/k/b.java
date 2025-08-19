package com.huawei.hms.framework.network.grs.g.k;

import android.os.SystemClock;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public class b {
    public final Future<com.huawei.hms.framework.network.grs.g.d> a;
    public final long b = SystemClock.elapsedRealtime();

    public b(Future<com.huawei.hms.framework.network.grs.g.d> future) {
        this.a = future;
    }

    public Future<com.huawei.hms.framework.network.grs.g.d> a() {
        return this.a;
    }

    public boolean b() {
        return SystemClock.elapsedRealtime() - this.b <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }
}
