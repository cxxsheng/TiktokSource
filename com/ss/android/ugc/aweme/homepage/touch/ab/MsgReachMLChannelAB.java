package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("message_reach_ml_channel_enable")
/* loaded from: classes.dex */
public final class MsgReachMLChannelAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MsgReachMLChannelAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachMLChannelAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = MsgReachMLChannelAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("message_reach_ml_channel_enable", "com/ss/android/ugc/aweme/homepage/touch/ab/MsgReachMLChannelAB", "ExpGroup2", false));
        }
    });
}
