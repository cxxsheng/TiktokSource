package com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl;

import X.C0LR2;
import X.C0LRW;
import com.bytedance.keva.Keva;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NoClickFcStrategy implements C0LRW {
    public final int LIZ;
    public final C0LR2 LIZIZ;
    public final Lazy LIZJ;
    public long LIZLLL;
    public final Lazy LJ;

    @Override // X.C0LRW
    public final void onDegrade() {
    }

    public final List<String> LIZ() {
        return (List) this.LJ.getValue();
    }

    @Override // X.C0LRW
    public final boolean canShow() {
        if (System.currentTimeMillis() - this.LIZLLL > this.LIZIZ.LIZ() * 1000) {
            return true;
        }
        return false;
    }

    @Override // X.C0LRW
    public final void onClick() {
        LIZ().clear();
        ((Keva) this.LIZJ.getValue()).storeStringArray("show_timestamp_list", (String[]) LIZ().toArray(new String[0]));
    }

    @Override // X.C0LRW
    public final void onShow() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<String> it = LIZ().iterator();
        while (it.hasNext()) {
            if (jCurrentTimeMillis - Long.parseLong(it.next()) > this.LIZIZ.LIZLLL() * 1000) {
                it.remove();
            }
        }
        LIZ().add(String.valueOf(jCurrentTimeMillis));
        ((Keva) this.LIZJ.getValue()).storeStringArray("show_timestamp_list", (String[]) LIZ().toArray(new String[0]));
        if (LIZ().size() >= this.LIZIZ.LIZIZ()) {
            this.LIZLLL = jCurrentTimeMillis;
            ((Keva) this.LIZJ.getValue()).storeLong("exit_start_time", this.LIZLLL);
        }
    }

    public NoClickFcStrategy(int i, C0LR2 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = i;
        this.LIZIZ = config;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 282));
        this.LIZJ = lazy;
        this.LIZLLL = ((Keva) lazy.getValue()).getLong("exit_start_time", 0L);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 281));
    }
}
