package com.ss.android.ugc.aweme.commercialize.feed.loki.controller;

import X.AbstractC1673700tXx;
import X.C146D;
import X.C1673790tY6;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AnchorSubLokiController extends AbstractC1673700tXx {
    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJILLIZJL(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 186));
    }

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Map<String, Object> hostData = lokiComponent.LJIIIZ().getHostData();
        if (hostData != null && Intrinsics.areEqual(hostData.get("is_anchor"), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LJJLI(lokiComponent, error);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 185));
    }
}
