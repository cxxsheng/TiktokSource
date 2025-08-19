package com.ss.android.ugc.aweme.following.reminder.setting;

import X.C1104720ekF;
import Y.AConsumerS100S0100000_13;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.following.reminder.FollowSetUpdateApi;
import com.ss.android.ugc.aweme.following.reminder.bean.FollowBellPushListResp;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;

/* loaded from: classes6.dex */
public final class FollowVideoUpdateSettingCacheManager {
    public static FollowBellPushListResp LIZ;
    public static FollowBellPushListResp LIZIZ;
    public static Disposable LIZJ;
    public static Disposable LIZLLL;

    public static void LIZ() {
        Disposable disposable;
        Disposable disposable2;
        LIZ = null;
        LIZIZ = null;
        Disposable disposable3 = LIZJ;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = LIZJ) != null) {
            disposable2.dispose();
        }
        Disposable disposable4 = LIZLLL;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable = LIZLLL) != null) {
            disposable.dispose();
        }
        FollowSetUpdateApi.LIZ.getClass();
        LIZJ = RxExtKt.LIZ(C1104720ekF.LIZ().getBellPushList(0L, ProfileManager.VERSION, 2, 30)).subscribe(new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(79), 31), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(80), 31));
        LIZLLL = RxExtKt.LIZ(C1104720ekF.LIZ().getBellPushList(0L, "3", 2, 30)).subscribe(new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(81), 31), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(82), 31));
    }
}
