package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C981370bXI;
import X.C981390bXK;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import X.RunnableC981380bXJ;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2FpsComponent extends AbstractC981210bX2 {
    public final Lazy i;
    public final RunnableC981380bXJ j;
    public final C981370bXI k;
    public final C981390bXK l;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LIZ(this.k.d);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ2 = this.a.LIZ();
        if (interfaceC981650bXkLIZ2 != null) {
            interfaceC981650bXkLIZ2.LIZIZ(this.k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bXJ] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0bXI] */
    public NearbyC2FpsComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = LazyKt__LazyJVMKt.lazy((NearbyC2FpsComponent$handler$2) new Function0<Handler>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2FpsComponent$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NearbyC2FpsComponent$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.j = new Runnable() { // from class: X.0bXJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C981390bXK c981390bXK = this.a.l;
                if (c981390bXK.LIZIZ) {
                    c981390bXK.LIZ.stop();
                    c981390bXK.LIZIZ = false;
                }
            }
        };
        final NearbyC2HomepageScrollListener.ScrollType scrollType = NearbyC2HomepageScrollListener.ScrollType.PAGE_SCROLL;
        this.k = new NearbyC2HomepageScrollListener(scrollType) { // from class: X.0bXI
            @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener
            public final void LLJJJIL(RecyclerView recyclerView, int i) {
                Integer numValueOf;
                if (i == 0) {
                    return;
                }
                C981390bXK c981390bXK = this.e.l;
                if (!c981390bXK.LIZIZ) {
                    FpsMonitor fpsMonitor = c981390bXK.LIZ;
                    InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(c981390bXK.LIZJ.getLifecycleOwner());
                    if (interfaceC975880bORLIZ != null) {
                        numValueOf = Integer.valueOf(interfaceC975880bORLIZ.HC0());
                    } else {
                        numValueOf = null;
                    }
                    fpsMonitor.LIZ(numValueOf, "tab_id");
                    c981390bXK.LIZ.start();
                    c981390bXK.LIZIZ = true;
                }
                QmiHandler.removeCallbacks2((Handler) this.e.i.getValue(), this.e.j);
                if (this.c == AppBarStateChangeListener.State.COLLAPSED && recyclerView != null && recyclerView.getScrollState() == 0) {
                    ((Handler) this.e.i.getValue()).postDelayed(this.e.j, 100L);
                } else {
                    ((Handler) this.e.i.getValue()).postDelayed(this.e.j, 200L);
                }
            }
        };
        this.l = new C981390bXK(nearbyC2Context);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LJIIIIZZ(this.k.d);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ2 = this.a.LIZ();
        if (interfaceC981650bXkLIZ2 != null) {
            interfaceC981650bXkLIZ2.LIZLLL(this.k);
        }
    }
}
