package com.ss.android.ugc.aweme.feed.experiment;

import X.C1D5L;
import X.C1D5N;
import X.C1D5O;
import X.C1D5P;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.api.BeatTimeUnit;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("common_feed_video_size_replay")
/* loaded from: classes44.dex */
public final class FeedVideoSizeErrorReplay extends AbsBeat {
    public static final FeedVideoSizeErrorReplay LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public FeedVideoSizeErrorReplay() {
        super(C1D6T.LIZ(false));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ((C1D69) LJFF.getValue(), (C1D5L) LJI.getValue());
    }

    static {
        FeedVideoSizeErrorReplay feedVideoSizeErrorReplay = new FeedVideoSizeErrorReplay();
        LJ = feedVideoSizeErrorReplay;
        LJFF = RuleFactoryKt.LIZ(feedVideoSizeErrorReplay, "r1", new C1D5P(FeedSurfaceSizeMonitorSettings.LIZ().getReplayLimit(), BeatTimeUnit.DAYS), AFLambdaS407S0000000_48.get$arr$(41));
        LJI = RuleFactoryKt.LIZ(feedVideoSizeErrorReplay, "r2", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(40));
    }
}
