package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("push_banner_opt_once_per_day")
/* loaded from: classes44.dex */
public final class OptOncePerDayBeat extends AbsBeat {
    public static final OptOncePerDayBeat LJ;
    public static final Lazy LJFF;

    public OptOncePerDayBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        OptOncePerDayBeat optOncePerDayBeat = new OptOncePerDayBeat();
        LJ = optOncePerDayBeat;
        LJFF = RuleFactoryKt.LIZ(optOncePerDayBeat, "push_banner_opt_once_per_day", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(75));
    }
}
