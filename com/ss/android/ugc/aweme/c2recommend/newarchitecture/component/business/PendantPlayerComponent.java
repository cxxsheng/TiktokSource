package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B63;
import X.C1B8J;
import X.InterfaceC1137700fbR;
import X.InterfaceC1231840i3H;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PendantComponentCrashSettings;
import com.ss.android.ugc.luckybird.pendant.feature.photoflow.PhotoFlowPlayerComponent;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PendantPlayerComponent extends C1B8J implements InterfaceC1231840i3H {
    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        InterfaceC1137700fbR interfaceC1137700fbR = (InterfaceC1137700fbR) GoldPendantService.INSTANCE.query(InterfaceC1137700fbR.class);
        if (interfaceC1137700fbR != null) {
            interfaceC1137700fbR.LJIIL("feed_double_column", true);
        }
        PhotoFlowPlayerComponent.LIZ().LJIIL("feed_double_column", true);
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        C1B63 c1b63;
        ALog.i("C2FeedPendantPlayerComponent", "handleResumeP");
        InterfaceC1137700fbR interfaceC1137700fbR = (InterfaceC1137700fbR) GoldPendantService.INSTANCE.query(InterfaceC1137700fbR.class);
        if (interfaceC1137700fbR != null) {
            interfaceC1137700fbR.LJJIII(String.valueOf(System.currentTimeMillis()));
        }
        PhotoFlowPlayerComponent.LIZ().LJJIII(String.valueOf(System.currentTimeMillis()));
        if ((!((Boolean) C2PendantComponentCrashSettings.LIZ.getValue()).booleanValue() || LJIILIIL().y31().LIZLLL()) && (c1b63 = LJIILIIL().getViewContext().LIZ) != null) {
            c1b63.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.14FF
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i);
                    if (i == 1) {
                        InterfaceC1137700fbR interfaceC1137700fbR2 = (InterfaceC1137700fbR) GoldPendantService.INSTANCE.query(InterfaceC1137700fbR.class);
                        if (interfaceC1137700fbR2 != null) {
                            interfaceC1137700fbR2.LJJIII(String.valueOf(System.currentTimeMillis()));
                        }
                        PhotoFlowPlayerComponent.LIZ().LJJIII(String.valueOf(System.currentTimeMillis()));
                    }
                    InterfaceC1690730tzQ interfaceC1690730tzQ = (InterfaceC1690730tzQ) GoldPendantService.INSTANCE.query(InterfaceC1690730tzQ.class);
                    if (interfaceC1690730tzQ != null) {
                        interfaceC1690730tzQ.onScrollStateChanged(i);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, i, i2);
                }
            });
        }
    }
}
