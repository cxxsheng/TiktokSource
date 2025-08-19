package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController;

/* loaded from: classes21.dex */
public interface IDredgeAbility extends IAdaptiveController {
    boolean dredge();

    long interval(boolean z);

    boolean prepare();
}
