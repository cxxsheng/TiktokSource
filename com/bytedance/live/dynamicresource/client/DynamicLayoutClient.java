package com.bytedance.live.dynamicresource.client;

import X.C17G3;
import X.C212677184q;
import Y.AObjectS133S0000000_42;
import Y.AObjectS204S0200000_43;
import com.bytedance.live.dynamicresource.producer.GeckoResProducer;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS119S0400000_43;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS6S0501000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DynamicLayoutClient<EntranceModel, LayoutConfig, RouterKey> {
    public final ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> LIZ;
    public final Map<RouterKey, Integer> LIZIZ;

    public DynamicLayoutClient(ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<LayoutConfig, Disposable> LIZIZ(RouterKey routerKey, Function1<? super LayoutConfig, Unit> onGeckoUpdate) {
        Intrinsics.checkNotNullParameter(routerKey, "routerKey");
        Intrinsics.checkNotNullParameter(onGeckoUpdate, "onGeckoUpdate");
        Iterator it = ((ArrayList) this.LIZ.LJIIIIZZ).iterator();
        Object obj = null;
        Disposable disposableLIZ = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C17G3 c17g3 = (C17G3) it.next();
            Object objLIZJ = c17g3.LIZJ(routerKey, this.LIZ);
            if (objLIZJ != null) {
                Iterator it2 = ((ArrayList) this.LIZ.LJIIIIZZ).iterator();
                while (it2.hasNext()) {
                    ((C17G3) it2.next()).LIZIZ(routerKey, this.LIZ, objLIZJ);
                }
                obj = objLIZJ;
            } else if (c17g3 instanceof GeckoResProducer) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
                Object obj2 = linkedHashMap.get(routerKey);
                if (obj2 == null) {
                    obj2 = 0;
                    linkedHashMap.put(routerKey, obj2);
                }
                int iIntValue = ((Number) obj2).intValue();
                if (iIntValue <= this.LIZ.LJFF) {
                    this.LIZIZ.put(routerKey, Integer.valueOf(iIntValue + 1));
                    disposableLIZ = c17g3.LIZ(routerKey, this.LIZ, onGeckoUpdate, AFLambdaS377S0000000_19.get$arr$(115));
                }
            }
        }
        return TuplesKt.to(obj, disposableLIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Disposable LIZJ(C212677184q routerKey, AObjectS204S0200000_43 onSuccess, AObjectS133S0000000_42 onFail) {
        Intrinsics.checkNotNullParameter(routerKey, "routerKey");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Disposable disposableFromAction = Disposables.INSTANCE.fromAction(AFLambdaS341S0000000_43.get$arr$(87));
        LIZ(routerKey, 0, this.LIZ, new ALambdaS119S0400000_43(disposableFromAction, (Disposable) this, (DynamicLayoutClient<Object, Object, Object>) onSuccess, (Function1<Object, Unit>) routerKey, (Object) 7), new ALambdaS474S0200000_1(disposableFromAction, (Disposable) onFail, (Function1<? super Throwable, Unit>) 9));
        return disposableFromAction;
    }

    public final void LIZ(RouterKey routerkey, int i, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> resourceClientContext, Function1<? super LayoutConfig, Unit> function1, Function1<? super Throwable, Unit> function12) {
        if (i < 0 || i >= ((ArrayList) this.LIZ.LJIIIIZZ).size()) {
            function12.invoke(new Error("index out of bound"));
        }
        ((C17G3) ((ArrayList) this.LIZ.LJIIIIZZ).get(i)).LIZ(routerkey, resourceClientContext, function1, new ALambdaS6S0501000_43((DynamicLayoutClient) this, (DynamicLayoutClient<EntranceModel, LayoutConfig, int>) routerkey, i, (int) resourceClientContext, (ResourceClientContext<EntranceModel, LayoutConfig, int>) function1, (Function1) function12, (Function1<? super Throwable, Unit>) 1));
    }
}
