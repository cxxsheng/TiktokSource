package com.ss.android.ugc.aweme.feed.alien_card.ab;

import X.InterfaceC1675590tb0;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("other_feed_card_control_configs")
/* loaded from: classes13.dex */
public final class OtherFeedAlienCardControlSetting implements InterfaceC1675590tb0 {
    public static final OtherFeedAlienCardControlSetting LIZ = new OtherFeedAlienCardControlSetting();

    @Group(isDefault = true, value = "默认配置")
    public static final OtherFeedAlienCardControlConfig[] LIZIZ = {new OtherFeedAlienCardControlConfig("homepage_follow", 5, 0.5f, 1)};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(519));

    @Override // X.InterfaceC1675590tb0
    public final int LIZLLL(String str) {
        OtherFeedAlienCardControlConfig otherFeedAlienCardControlConfigLJI = LJI(str);
        if (otherFeedAlienCardControlConfigLJI == null) {
            return 0;
        }
        return otherFeedAlienCardControlConfigLJI.getTimeHoursLimitCounter();
    }

    public static OtherFeedAlienCardControlConfig LJI(String str) {
        OtherFeedAlienCardControlConfig[] otherFeedAlienCardControlConfigArr;
        if (!LocalTest.get().isCloseAlienCardControl() && (otherFeedAlienCardControlConfigArr = (OtherFeedAlienCardControlConfig[]) LIZJ.getValue()) != null) {
            for (OtherFeedAlienCardControlConfig otherFeedAlienCardControlConfig : otherFeedAlienCardControlConfigArr) {
                if (Intrinsics.areEqual(otherFeedAlienCardControlConfig.getPage(), str)) {
                    return otherFeedAlienCardControlConfig;
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC1675590tb0
    public final float LIZIZ(String str, String str2) {
        OtherFeedAlienCardControlConfig otherFeedAlienCardControlConfigLJI = LJI(str);
        if (otherFeedAlienCardControlConfigLJI == null) {
            return 0.0f;
        }
        return otherFeedAlienCardControlConfigLJI.getTimeHoursLimit();
    }

    @Override // X.InterfaceC1675590tb0
    public final int LIZJ(String str, String str2) {
        OtherFeedAlienCardControlConfig otherFeedAlienCardControlConfigLJI = LJI(str);
        if (otherFeedAlienCardControlConfigLJI == null) {
            return 0;
        }
        return otherFeedAlienCardControlConfigLJI.getVvLimit();
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LJFF(String str, String str2) {
        OtherFeedAlienCardControlConfig otherFeedAlienCardControlConfigLJI = LJI(str);
        if (otherFeedAlienCardControlConfigLJI == null || otherFeedAlienCardControlConfigLJI.getVvLimit() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LIZ(String str, String str2) {
        OtherFeedAlienCardControlConfig otherFeedAlienCardControlConfigLJI = LJI(str);
        if (otherFeedAlienCardControlConfigLJI == null || otherFeedAlienCardControlConfigLJI.getTimeHoursLimit() <= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LJ(String str, String str2) {
        OtherFeedAlienCardControlConfig otherFeedAlienCardControlConfigLJI = LJI(str);
        if (otherFeedAlienCardControlConfigLJI == null) {
            return false;
        }
        if (otherFeedAlienCardControlConfigLJI.getVvLimit() <= 0 && otherFeedAlienCardControlConfigLJI.getTimeHoursLimit() <= 0.0f) {
            return false;
        }
        return true;
    }
}
