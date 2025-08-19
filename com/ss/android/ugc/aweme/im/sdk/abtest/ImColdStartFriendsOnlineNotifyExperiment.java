package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C2245621Co9;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("enable_notify_online_friends")
/* loaded from: classes44.dex */
public final class ImColdStartFriendsOnlineNotifyExperiment {
    public static final ImColdStartFriendsOnlineNotifyExperiment LIZ = new ImColdStartFriendsOnlineNotifyExperiment();

    @Group(isDefault = true, value = "默认配置")
    public static final C2245621Co9 LIZIZ;
    public static final Lazy LIZJ;

    static {
        C2245621Co9 c2245621Co9 = new C2245621Co9();
        c2245621Co9.LJFF(1);
        c2245621Co9.LJ(2);
        LIZIZ = c2245621Co9;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(250));
    }
}
