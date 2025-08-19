package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget;

import X.C14P3;
import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("photos_detail_widget_once_per_day")
/* loaded from: classes44.dex */
public final class OncePerDayBeat extends AbsBeat {
    public static final OncePerDayBeat LJ;
    public static final Lazy LJFF;

    public OncePerDayBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        OncePerDayBeat oncePerDayBeat = new OncePerDayBeat();
        LJ = oncePerDayBeat;
        LJFF = RuleFactoryKt.LIZ(oncePerDayBeat, "photos_detail_widget_once_per_day", new C1D5N(C14P3.LIZ().LIZIZ()), AFLambdaS407S0000000_48.get$arr$(1));
    }
}
