package com.ss.android.ugc.aweme.im.sdk.core.init;

import X.C1740710vI2;
import X.C20437814rN;
import X.C568800MCl;
import bolts.Continuation;
import bolts.Task;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class IMInitTaskManager$delayFetchIMConfig$1<TTaskResult, TContinuationResult> implements Continuation {
    public static final IMInitTaskManager$delayFetchIMConfig$1<TTaskResult, TContinuationResult> a = new IMInitTaskManager$delayFetchIMConfig$1<>();

    @Override // bolts.Continuation
    public final Object then(Task<Void> task) {
        if (C568800MCl.LJ()) {
            C20437814rN.LJI();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getApplication().isAppBackground()) {
                platformAbility.getAwemeMain().g0(AFLambdaS334S0000000_36.get$arr$(529));
                return null;
            }
            if (!ToolUtils.isMainProcess(C1740710vI2.LIZJ())) {
                return null;
            }
            IMInitTaskManager.LIZ();
            return null;
        }
        return null;
    }
}
