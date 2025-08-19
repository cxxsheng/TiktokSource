package com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl;

import X.C0LRU;
import X.C0LRW;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.DateUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NaturalDayCountFcStrategy implements C0LRW {
    public final int LIZ;
    public final C0LRU LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C0LRW
    public final void onClick() {
    }

    @Override // X.C0LRW
    public final void onDegrade() {
    }

    public final Keva LIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.C0LRW
    public final boolean canShow() {
        long j = LIZ().getLong("last_show_time", 0L);
        int i = LIZ().getInt("show_count_today", 0);
        long jLIZ = this.LIZIZ.LIZ();
        if (DateUtils.LJI(j, System.currentTimeMillis())) {
            if (i >= jLIZ) {
                return false;
            }
        } else {
            LIZ().storeInt("show_count_today", 0);
            if (jLIZ <= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C0LRW
    public final void onShow() {
        LIZ().storeInt("show_count_today", LIZ().getInt("show_count_today", 0) + 1);
        LIZ().storeLong("last_show_time", System.currentTimeMillis());
    }

    public NaturalDayCountFcStrategy(int i, C0LRU config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = i;
        this.LIZIZ = config;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 280));
    }
}
