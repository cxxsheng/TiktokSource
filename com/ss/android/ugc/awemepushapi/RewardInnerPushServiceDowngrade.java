package com.ss.android.ugc.awemepushapi;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RewardInnerPushServiceDowngrade implements IRewardInnerPushService {
    @Override // com.ss.android.ugc.awemepushapi.IRewardInnerPushService
    public void showPushNotification(Object obj, String taskName, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
    }
}
