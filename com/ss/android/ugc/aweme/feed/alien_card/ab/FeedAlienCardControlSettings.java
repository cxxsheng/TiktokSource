package com.ss.android.ugc.aweme.feed.alien_card.ab;

import X.InterfaceC1675590tb0;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_hot_card_manager_config")
/* loaded from: classes13.dex */
public final class FeedAlienCardControlSettings implements InterfaceC1675590tb0 {
    public static final FeedAlienCardControlSettings LIZ = new FeedAlienCardControlSettings();

    @Group(isDefault = true, value = "default")
    public static final FeedAlienCardControlConfig LIZIZ = new FeedAlienCardControlConfig(0, 0.0f, 0);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(518));

    public static FeedAlienCardControlConfig LJI() {
        if (LocalTest.get().isCloseAlienCardControl()) {
            return LIZIZ;
        }
        return (FeedAlienCardControlConfig) LIZJ.getValue();
    }

    @Override // X.InterfaceC1675590tb0
    public final int LIZLLL(String str) {
        return LJI().getTimeHoursLimitCounter();
    }

    @Override // X.InterfaceC1675590tb0
    public final float LIZIZ(String str, String str2) {
        return LJI().getTimeHoursLimit();
    }

    @Override // X.InterfaceC1675590tb0
    public final int LIZJ(String str, String str2) {
        return LJI().getVvLimit();
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LJFF(String str, String str2) {
        if (LJI().getVvLimit() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LIZ(String str, String str2) {
        if (LJI().getTimeHoursLimit() > 0.0f) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LJ(String str, String str2) {
        if (!LJFF(str, null) && !LIZ(str, null)) {
            return false;
        }
        return true;
    }
}
