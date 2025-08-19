package com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeConfig;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeSettings;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("close_widget_color_ring_trigger")
/* loaded from: classes44.dex */
public final class CloseFriendsColorRingTriggerBeat extends AbsBeat {
    public static final CloseFriendsColorRingTriggerBeat LJ;
    public static final Lazy LJFF;

    public CloseFriendsColorRingTriggerBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        int colorRingClickTimes;
        CloseFriendsColorRingTriggerBeat closeFriendsColorRingTriggerBeat = new CloseFriendsColorRingTriggerBeat();
        LJ = closeFriendsColorRingTriggerBeat;
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            colorRingClickTimes = closeFriendsWidgetOptimizeConfigLIZ.getColorRingClickTimes();
        } else {
            colorRingClickTimes = 3;
        }
        LJFF = RuleFactoryKt.LIZ(closeFriendsColorRingTriggerBeat, "close_widget_color_ring_click_rule", new C1D5N(colorRingClickTimes + 1), AFLambdaS407S0000000_48.get$arr$(6));
    }
}
