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

@BeatId("close_widget_publish_trigger")
/* loaded from: classes44.dex */
public final class CloseFriendsWidgetPublishTriggerBeat extends AbsBeat {
    public static final CloseFriendsWidgetPublishTriggerBeat LJ;
    public static final Lazy LJFF;

    public CloseFriendsWidgetPublishTriggerBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        int publishTimes;
        CloseFriendsWidgetPublishTriggerBeat closeFriendsWidgetPublishTriggerBeat = new CloseFriendsWidgetPublishTriggerBeat();
        LJ = closeFriendsWidgetPublishTriggerBeat;
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            publishTimes = closeFriendsWidgetOptimizeConfigLIZ.getPublishTimes();
        } else {
            publishTimes = 2;
        }
        LJFF = RuleFactoryKt.LIZ(closeFriendsWidgetPublishTriggerBeat, "close_friends_widget_publish_trigger_rule", new C1D5N(publishTimes + 1), AFLambdaS407S0000000_48.get$arr$(10));
    }
}
