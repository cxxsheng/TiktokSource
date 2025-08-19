package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("push_banner_opt_show_times")
/* loaded from: classes44.dex */
public final class OptShowNoClickTimesBeat extends AbsBeat {
    public static final OptShowNoClickTimesBeat LJ;
    public static final Lazy LJFF;

    public OptShowNoClickTimesBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        OptShowNoClickTimesBeat optShowNoClickTimesBeat = new OptShowNoClickTimesBeat();
        LJ = optShowNoClickTimesBeat;
        LJFF = RuleFactoryKt.LIZ(optShowNoClickTimesBeat, "push_banner_opt_show_times", new C1D5N(3), AFLambdaS407S0000000_48.get$arr$(76));
    }
}
