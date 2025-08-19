package com.bytedance.android.shopping.anchorv3.utils.purchaseV2;

import X.C337020D2z;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.sku.SkuRestoreStateUpdateEvent;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes53.dex */
public final class ECVideoPurchaseCallback {
    public static final ECVideoPurchaseCallback LIZ = new ECVideoPurchaseCallback();
    public static final ConcurrentHashMap<String, Function1<Long, Unit>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Function1<SkuShowAndDismissState, Unit>> LIZJ = new ConcurrentHashMap<>();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static String LJ = "";
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(274));

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveSkuRestoreStateUpdateEvent(SkuRestoreStateUpdateEvent event) {
        SkuRestoreState skuRestoreState;
        Function1<SkuShowAndDismissState, Unit> function1;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getSkuSessionId().length() > 0 && Intrinsics.areEqual(event.getSkuSessionId(), LJ) && (skuRestoreState = event.getSkuRestoreState()) != null && (function1 = LIZJ.get(LJ)) != null) {
            function1.invoke(new SkuShowAndDismissState(false, skuRestoreState, new SkuPageState()));
        }
    }

    public final void LIZ(String skuSessionId, Function1<? super Long, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12) {
        Intrinsics.checkNotNullParameter(skuSessionId, "skuSessionId");
        LJ = skuSessionId;
        LIZIZ.put(skuSessionId, function1);
        LIZJ.put(skuSessionId, function12);
        if (LIZLLL.compareAndSet(false, true)) {
            EventBusWrapper.register(this);
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.buynow", (C337020D2z) LJFF.getValue());
        }
    }
}
