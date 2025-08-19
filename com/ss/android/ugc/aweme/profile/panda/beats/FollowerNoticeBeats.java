package com.ss.android.ugc.aweme.profile.panda.beats;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("profile_follower_notice_beats")
/* loaded from: classes44.dex */
public final class FollowerNoticeBeats extends AbsBeat {
    public static final FollowerNoticeBeats LJ;
    public static final Lazy LJFF;

    public FollowerNoticeBeats() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        FollowerNoticeBeats followerNoticeBeats = new FollowerNoticeBeats();
        LJ = followerNoticeBeats;
        LJFF = RuleFactoryKt.LIZ(followerNoticeBeats, "profile_follower_notice_beats_rule", new C1D5N(SettingsManager.getInstance().getIntValue("new_fans_count_show_not_click_count", 7)), AFLambdaS407S0000000_48.get$arr$(133));
    }
}
