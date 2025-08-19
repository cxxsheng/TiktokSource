package com.ss.android.ugc.aweme.xiaoyi;

import X.C463330HzU;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class HwSDKInitRegisterImpl implements HwSDKInitRegister {
    public static volatile HwSDKInitRegisterImpl LIZ;

    public static HwSDKInitRegisterImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (HwSDKInitRegisterImpl.class) {
                if (LIZ == null) {
                    LIZ = new HwSDKInitRegisterImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.xiaoyi.HwSDKInitRegister
    public final void LIZ(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (C463330HzU.LIZ) {
            if (C463330HzU.LIZIZ) {
                task.invoke();
            } else {
                ((ArrayList) C463330HzU.LIZJ).add(task);
            }
        }
    }
}
