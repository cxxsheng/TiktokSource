package com.ss.android.ugc.aweme.hotsoon.draft.api;

import X.C2213231Bd0;
import X.InterfaceC2252291Cyu;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class HotsoonDraftServiceDefault implements IHotsoonDraftService {
    public final C2213231Bd0 LIZ = new InterfaceC2252291Cyu() { // from class: X.1Bd0
        @Override // X.InterfaceC2252291Cyu
        public final void LIZ(InterfaceC2213241Bd1 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC2252291Cyu
        public final void LIZIZ(InterfaceC2213241Bd1 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
        }
    };
    public final ExecutorService LIZIZ;

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final int LIZIZ() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final void LIZJ(int i) {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final void LIZLLL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final void LJ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.draft.api.IHotsoonDraftService
    public final InterfaceC2252291Cyu getDataWatcher() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Bd0] */
    public HotsoonDraftServiceDefault() {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.LIZIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
    }
}
