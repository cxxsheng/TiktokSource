package com.ss.android.ugc.aweme.social.relation.privatetab.timedrequest;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("private_tab_data_timed_request")
/* loaded from: classes44.dex */
public final class PrivateTabDataTimedRequestBeat extends AbsBeat {
    public static final PrivateTabDataTimedRequestBeat LJ;
    public static final int LJFF;
    public static final Lazy LJI;

    public PrivateTabDataTimedRequestBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJI.getValue();
    }

    static {
        int intValue;
        PrivateTabDataTimedRequestBeat privateTabDataTimedRequestBeat = new PrivateTabDataTimedRequestBeat();
        LJ = privateTabDataTimedRequestBeat;
        if (SettingsManager.getInstance().getIntValue("private_tab_data_cache_expired", 0) <= 0) {
            intValue = 7;
        } else {
            intValue = SettingsManager.getInstance().getIntValue("private_tab_data_cache_expired", 0);
        }
        LJFF = intValue;
        LJI = RuleFactoryKt.LIZ(privateTabDataTimedRequestBeat, "timed_request_rule", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(151));
    }
}
