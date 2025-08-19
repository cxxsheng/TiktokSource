package com.ss.android.ugc.aweme.homepage.touch.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@ABKey("message_reach_track_disable_list")
/* loaded from: classes.dex */
public final class MsgReachTrackBlackList {

    @Group(isDefault = true, value = "默认配置为空")
    public static final Set<String> LIZ = SetsKt__SetsKt.emptySet();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MsgReachTrackBlackList$mBlackList$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachTrackBlackList$mBlackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            try {
                return (Set) ABManager.getInstance().getValueSafely(true, "message_reach_track_disable_list", 31744, Set.class, MsgReachTrackBlackList.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.mob.MsgReachTrackBlackList$mBlackList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Set<String> set = MsgReachTrackBlackList.LIZ;
                return MsgReachTrackBlackList.LIZ;
            }
        }
    });

    public static boolean LIZ(String str) {
        boolean z;
        Set set = (Set) LIZIZ.getValue();
        if (set != null && set.contains(str)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
