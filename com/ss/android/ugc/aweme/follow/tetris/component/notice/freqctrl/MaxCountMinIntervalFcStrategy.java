package com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl;

import X.C0LR3;
import X.C0LRW;
import com.bytedance.keva.Keva;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MaxCountMinIntervalFcStrategy implements C0LRW {
    public final int LIZ;
    public final C0LR3 LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C0LRW
    public final void onClick() {
    }

    @Override // X.C0LRW
    public final void onDegrade() {
    }

    public final List<String> LIZ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // X.C0LRW
    public final void onShow() {
        LIZ().add(String.valueOf(System.currentTimeMillis()));
        ((Keva) this.LIZJ.getValue()).storeStringArray("notice_show_time_records", (String[]) LIZ().toArray(new String[0]));
    }

    @Override // X.C0LRW
    public final boolean canShow() throws NumberFormatException {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (LIZ().size() == 0) {
            return true;
        }
        boolean z = false;
        for (int size = LIZ().size() - 1; -1 < size; size--) {
            if (jCurrentTimeMillis - Long.parseLong(LIZ().get(size)) > this.LIZIZ.LIZLLL() * 1000) {
                LIZ().remove(size);
                z = true;
            }
        }
        if (z) {
            ((Keva) this.LIZJ.getValue()).storeStringArray("notice_show_time_records", (String[]) LIZ().toArray(new String[0]));
        }
        long jLIZ = this.LIZIZ.LIZ();
        long jLIZIZ = this.LIZIZ.LIZIZ();
        if (jLIZ > 0 && LIZ().size() > jLIZ) {
            return false;
        }
        String str = (String) CollectionsKt___CollectionsKt.lastOrNull((List) LIZ());
        if (str != null) {
            j = Long.parseLong(str);
        } else {
            j = 0;
        }
        if (jLIZIZ <= 0 || LIZ().size() <= 0 || jCurrentTimeMillis - j > jLIZIZ * 1000) {
            return true;
        }
        return false;
    }

    public MaxCountMinIntervalFcStrategy(int i, C0LR3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = i;
        this.LIZIZ = config;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 278));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 279));
    }
}
