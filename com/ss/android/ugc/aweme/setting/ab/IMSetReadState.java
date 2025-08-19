package com.ss.android.ugc.aweme.setting.ab;

import X.C0W5X;
import X.InterfaceC821540W4n;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMSetReadState implements C0W5X {
    public static final IMSetReadState a = new IMSetReadState();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(580));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(581));

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        LIZ(settings.R6, -1L);
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        int iLJIIL;
        InterfaceC821540W4n spService;
        Intrinsics.checkNotNullParameter(e, "e");
        IIMService iIMService = (IIMService) b.getValue();
        if (iIMService != null && (spService = iIMService.getSpService()) != null) {
            iLJIIL = spService.LJIIL();
        } else {
            iLJIIL = 0;
        }
        LIZ(iLJIIL, -1L);
    }

    public final void LIZ(int i, long j) {
        IExternalExperimentService experimentService;
        IExternalExperimentService experimentService2;
        if (j == -1) {
            IIMService iIMService = (IIMService) b.getValue();
            if (iIMService != null && (experimentService2 = iIMService.getExperimentService()) != null) {
                experimentService2.LJL(i, -1L);
                return;
            }
            return;
        }
        IIMService iIMService2 = (IIMService) b.getValue();
        if (iIMService2 == null || (experimentService = iIMService2.getExperimentService()) == null) {
            return;
        }
        experimentService.LJL(i, j);
    }
}
