package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C02HD;
import X.C02HE;
import X.C1B63;
import X.C1B8J;
import X.InterfaceC1231840i3H;
import Y.AConsumerS99S0100000_12;
import Y.ASListenerS10S0000000_46;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes42.dex */
public final class TheFirstRefreshComponent extends C1B8J implements InterfaceC1231840i3H {
    public static int i;
    public boolean b;
    public boolean e;
    public boolean f;
    public volatile boolean g;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(467));
    public final DataFilterManager d = new DataFilterManager("0", true);
    public final ASListenerS10S0000000_46 h = new ASListenerS10S0000000_46(1);

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void LJJIIJZLJL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void LJJIJ() {
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TheFirstRefreshComponent$tryRefresh$1(this, null), 2, null);
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJIIJ(this.h);
        }
    }

    @Override // X.C1B8J
    public final void onResume() {
        Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJII(FirstScreenCoverDisplayManager.LJII);
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        FirstScreenCoverDisplayManager.LJIIJ(FirstScreenCoverDisplayManager.StopRecordType.Pause);
        if (c1b63 != null) {
            c1b63.LIZIZ(FirstScreenCoverDisplayManager.LJII);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.addOnScrollListener(this.h);
        }
        C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
        if (c1b632 != null && (recyclerView = c1b632.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(new ASListenerS32S0100000_46(this, 13));
        }
        LJIILIIL().y31().LJIIIZ(new ALambdaS930S0100000_46(this, 638));
        if (!C02HD.LIZ) {
            ((CopyOnWriteArrayList) C02HD.LJFF).add(new C02HE() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent$onViewCreated$3
                /* JADX WARN: Type inference failed for: r0v5, types: [T, io.reactivex.disposables.Disposable] */
                @Override // X.C02HE
                public final void onInit() {
                    C02HD.LIZ(this);
                    if (!TextUtils.isEmpty(DeviceRegisterManager.getDeviceId())) {
                        this.LIZ.LJJIJ();
                    } else {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(this.LIZ, (TheFirstRefreshComponent) objectRef, (Ref.ObjectRef<Disposable>) 184), 69));
                    }
                }
            });
        } else {
            LJJIJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v49, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v50, types: [T, com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIZI(com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse r22, com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams r23, kotlin.coroutines.Continuation<? super java.lang.Boolean> r24) {
        /*
            Method dump skipped, instructions count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent.LJJIIZI(com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse, com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
