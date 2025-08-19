package com.bytedance.android.shopping.store.lifecycle;

import android.view.WindowManager;
import com.bytedance.android.ec.store.api.IShopEventListener;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopEventListenCenter implements IShopEventListener {
    public static final ShopEventListenCenter LIZ = new ShopEventListenCenter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(414));

    public static ConcurrentHashMap LIZ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    @Override // com.bytedance.android.ec.store.api.IShopEventListener
    public final void onDestroy() {
        Collection collectionValues = LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((IShopEventListener) it.next()).onDestroy();
        }
    }

    @Override // com.bytedance.android.ec.store.api.IShopEventListener
    public final void onPause(String str) {
        Collection collectionValues = LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((IShopEventListener) it.next()).onPause(str);
        }
    }

    @Override // com.bytedance.android.ec.store.api.IShopEventListener
    public final void onResume(String str) {
        Collection collectionValues = LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((IShopEventListener) it.next()).onResume(str);
        }
    }

    @Override // com.bytedance.android.ec.store.api.IShopEventListener
    public final void onShow(WindowManager windowManager) {
        Collection collectionValues = LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((IShopEventListener) it.next()).onShow(windowManager);
        }
    }
}
