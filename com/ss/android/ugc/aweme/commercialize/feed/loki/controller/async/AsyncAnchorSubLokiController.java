package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import X.AbstractC1673680tXv;
import X.C146D;
import X.C1673790tY6;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AsyncAnchorSubLokiController extends AbstractC1673680tXv {
    @Override // X.AbstractC1673680tXv
    public final void LJFF(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, BuildConfig.VERSION_CODE));
    }

    @Override // X.AbstractC1673680tXv
    public final boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Map<String, Object> hostData = lokiComponent.LJIIIZ().getHostData();
        if (hostData != null && Intrinsics.areEqual(hostData.get("is_anchor"), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1673680tXv
    public final void LIZJ(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LIZJ(lokiComponent, error);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 189));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncAnchorSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        super(provider, lokiProvider, isEnterClearedProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
    }
}
