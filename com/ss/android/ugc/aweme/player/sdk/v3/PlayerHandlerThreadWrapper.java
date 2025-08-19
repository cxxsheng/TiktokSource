package com.ss.android.ugc.aweme.player.sdk.v3;

import X.C1I0R;
import X.InterfaceC20110413ff;
import android.os.Looper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PlayerHandlerThreadWrapper implements InterfaceC20110413ff {
    public static int e;
    public final String a;
    public int b;
    public final int c;
    public C1I0R d;

    @Override // X.InterfaceC20110413ff
    public final void LIZ() {
        this.d.LIZ();
    }

    @Override // X.InterfaceC20110413ff
    public final Looper LIZIZ() {
        return this.d.LIZIZ();
    }

    @Override // X.InterfaceC20110413ff
    public final void LIZJ() {
        this.d.LIZJ();
    }

    @Override // X.InterfaceC20110413ff
    public final void exit() {
        this.d.exit();
    }

    @Override // X.InterfaceC20110413ff
    public final String getName() {
        return this.d.getName();
    }

    @Override // X.InterfaceC20110413ff
    public final int getThreadId() {
        return this.d.getThreadId();
    }

    @Override // X.InterfaceC20110413ff
    public final boolean isAlive() {
        return ThreadMethodProxy.isAlive(this.d);
    }

    public final C1I0R LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play_thread_");
        sb.append(this.c);
        sb.append('_');
        sb.append(this.a);
        sb.append('_');
        sb.append(this.b);
        return new C1I0R(StringBuilderCache.release(sb), new ALambdaS883S0100000_52(this, 178));
    }

    public PlayerHandlerThreadWrapper(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = desc;
        int i = e;
        e = i + 1;
        this.c = i;
        this.d = LIZLLL();
    }
}
