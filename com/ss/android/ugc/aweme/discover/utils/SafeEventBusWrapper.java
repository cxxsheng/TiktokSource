package com.ss.android.ugc.aweme.discover.utils;

import X.InterfaceC888300YmH;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public class SafeEventBusWrapper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(353));
    public int LIZIZ;

    public final List<WeakReference<InterfaceC888300YmH<?>>> LIZIZ() {
        return (List) this.LIZ.getValue();
    }

    public final void LIZJ() {
        int i = this.LIZIZ - 1;
        this.LIZIZ = i;
        if (i <= 0) {
            EventBusWrapper.unregister(this);
            LIZIZ().clear();
            this.LIZIZ = 0;
        }
    }

    public final void LIZ(InterfaceC888300YmH<?> eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Iterator<WeakReference<InterfaceC888300YmH<?>>> it = LIZIZ().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(eventListener, it.next().get())) {
                return;
            }
        }
        LIZIZ().add(new WeakReference<>(eventListener));
    }

    public final void LIZLLL(InterfaceC888300YmH<?> eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Iterator<WeakReference<InterfaceC888300YmH<?>>> it = LIZIZ().iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC888300YmH<?>> next = it.next();
            if (eventListener == next.get() || next.get() == null) {
                it.remove();
            }
        }
    }

    @Subscribe
    public final void onReceiveEvent(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (WeakReference<InterfaceC888300YmH<?>> weakReference : LIZIZ()) {
            InterfaceC888300YmH<?> interfaceC888300YmH = weakReference.get();
            if (interfaceC888300YmH == null) {
                LIZIZ().remove(weakReference);
            } else if (Intrinsics.areEqual(interfaceC888300YmH.LIZ(), event.getClass())) {
                interfaceC888300YmH.onReceiveVideoEvent(event);
            }
        }
    }
}
