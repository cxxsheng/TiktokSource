package com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy;

import X.C1D5L;
import X.C1D5N;
import X.C1D5O;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeConfig;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeSettings;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("close_friends_widget_icon_red_dot")
/* loaded from: classes44.dex */
public final class CloseFriendsWidgetIconRedDotBeat extends AbsBeat {
    public static final CloseFriendsWidgetIconRedDotBeat LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public CloseFriendsWidgetIconRedDotBeat() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ((C1D69) LJFF.getValue(), (C1D5L) LJI.getValue());
    }

    static {
        int widgetRedDotTimes;
        CloseFriendsWidgetIconRedDotBeat closeFriendsWidgetIconRedDotBeat = new CloseFriendsWidgetIconRedDotBeat();
        LJ = closeFriendsWidgetIconRedDotBeat;
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            widgetRedDotTimes = closeFriendsWidgetOptimizeConfigLIZ.getWidgetRedDotTimes();
        } else {
            widgetRedDotTimes = 1;
        }
        LJFF = RuleFactoryKt.LIZ(closeFriendsWidgetIconRedDotBeat, "close_friends_widget_icon_red_dot_rule", new C1D5N(widgetRedDotTimes), AFLambdaS407S0000000_48.get$arr$(8));
        LJI = RuleFactoryKt.LIZ(closeFriendsWidgetIconRedDotBeat, "close_friends_widget_install_success_rule", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(9));
    }
}
