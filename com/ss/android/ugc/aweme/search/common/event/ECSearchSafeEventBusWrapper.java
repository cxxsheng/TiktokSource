package com.ss.android.ugc.aweme.search.common.event;

import X.InterfaceC891690Yrk;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class ECSearchSafeEventBusWrapper {
    public static final ECSearchSafeEventBusWrapper LIZ = new ECSearchSafeEventBusWrapper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(473));

    public static void LIZ(InterfaceC891690Yrk eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Iterator it = ((List) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(eventListener, ((Reference) it.next()).get())) {
                return;
            }
        }
        ((List) LIZIZ.getValue()).add(new WeakReference(eventListener));
    }

    @Subscribe
    public final void onReceiveEvent(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (Reference reference : (List) LIZIZ.getValue()) {
            InterfaceC891690Yrk interfaceC891690Yrk = (InterfaceC891690Yrk) reference.get();
            if (interfaceC891690Yrk == null) {
                ((List) LIZIZ.getValue()).remove(reference);
            } else if (Intrinsics.areEqual(interfaceC891690Yrk.LIZ(), event.getClass())) {
                interfaceC891690Yrk.onReceiveEvent(event);
            }
        }
    }
}
