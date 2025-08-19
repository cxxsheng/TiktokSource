package com.ss.android.ugc.aweme.payment.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PaidVideoVerifyManagerService implements IPaidVideoVerifyManager {
    public static volatile PaidVideoVerifyManagerService LIZ;

    public static PaidVideoVerifyManagerService LIZJ() {
        if (LIZ == null) {
            synchronized (PaidVideoVerifyManagerService.class) {
                if (LIZ == null) {
                    LIZ = new PaidVideoVerifyManagerService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager
    public final void LIZ(Aweme aweme, long j) {
        PaidVideoVerifyManager.INSTANCE.onPlayProgressChanged(aweme, j);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidVideoVerifyManager
    public final boolean LIZIZ(Aweme aweme, Function1<? super Aweme, Boolean> inPaidCase) {
        Intrinsics.checkNotNullParameter(inPaidCase, "inPaidCase");
        return PaidVideoVerifyManager.INSTANCE.checkVerifyPaidVideo(aweme, inPaidCase);
    }
}
