package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.C1341200ktf;
import X.C1341400ktz;
import X.C1341410ku0;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341310ktq;
import Y.AObjectS110S1100000_28;
import Y.AObjectS165S0100000_28;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class CollectEventManager<T extends InterfaceC1340790kt0> implements ICollectEventManager<T> {
    public final QLiveData<C1341400ktz<T>> LIZ = new QLiveData<>();
    public final QLiveData<C1341410ku0<T>> LIZIZ = new QLiveData<>();
    public final TransmitHandler LIZJ;

    public CollectEventManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CollectEventManager_<init>_manHandler");
        this.LIZJ = transmitHandler;
    }

    public final void LJFF(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            this.LIZJ.post(new Runnable(function0) { // from class: X.0ku1
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public final void LIZLLL(List collectDataList, ICollectEventManager.CollectEventReason reason) {
        Intrinsics.checkNotNullParameter(collectDataList, "collectDataList");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZIZ.postValue(new C1341410ku0<>(collectDataList, reason));
    }

    public final Function0<Unit> LJ(InterfaceC1341310ktq<T> listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(listener, 97);
        LJFF(new ALambdaS302S0300000_28(lifecycleOwner, (LifecycleOwner) this, (CollectEventManager<InterfaceC1340790kt0>) aObjectS165S0100000_28, (Observer<C1341410ku0<InterfaceC1340790kt0>>) 11));
        return new ALambdaS553S0200000_28(this, (CollectEventManager<InterfaceC1340790kt0>) aObjectS165S0100000_28, (Observer<C1341410ku0<InterfaceC1340790kt0>>) 65);
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager
    public final Function0<Unit> LIZ(final String id, final InterfaceC1341310ktq<T> listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return LJ(new InterfaceC1341310ktq() { // from class: X.0ktt
            @Override // X.InterfaceC1341310ktq
            public final void LIZ(T collectData, ICollectEventManager.CollectEventReason reason, String from) {
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(from, "from");
                if (Intrinsics.areEqual(collectData.id(), id)) {
                    listener.LIZ(collectData, reason, from);
                }
            }
        }, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager
    public void LIZIZ(T collectData, ICollectEventManager.CollectEventReason reason, String from) {
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ.postValue(new C1341400ktz<>(collectData, reason, from));
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager
    public final Function0 LIZJ(String id, C1341200ktf listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AObjectS110S1100000_28 aObjectS110S1100000_28 = new AObjectS110S1100000_28(listener, id, 1);
        LJFF(new ALambdaS302S0300000_28(lifecycleOwner, (LifecycleOwner) this, (CollectEventManager<InterfaceC1340790kt0>) aObjectS110S1100000_28, (Observer<C1341410ku0<InterfaceC1340790kt0>>) 10));
        return new ALambdaS553S0200000_28(this, (CollectEventManager<InterfaceC1340790kt0>) aObjectS110S1100000_28, (Observer<C1341410ku0<InterfaceC1340790kt0>>) 63);
    }
}
