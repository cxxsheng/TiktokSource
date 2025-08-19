package com.ss.android.ugc.aweme.homepage.touch.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@ABKey("message_reach_bottom_scenes")
/* loaded from: classes.dex */
public final class MsgReachBottomBarScenesAB {

    @Group(isDefault = true, value = "不开启")
    public static final Set<String> LIZ = SetsKt__SetsKt.emptySet();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MsgReachBottomBarScenesAB$enableTabs$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBottomBarScenesAB$enableTabs$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Set<String> set = MsgReachBottomBarScenesAB.LIZ;
            Set<? extends String> set2 = (Set) aBManager.getValueSafely(true, "message_reach_bottom_scenes", 31744, Set.class, set);
            if (set2 != null) {
                return set2;
            }
            return set;
        }
    });
}
