package com.bytedance.android.sif.container.loader;

import X.AbstractC1545270qCo;
import X.C1541770q7A;
import X.C1545310qCs;
import X.InterfaceC1541730q76;
import X.InterfaceC1541840q7H;
import X.InterfaceC1542230q7u;
import X.InterfaceC1553110qPS;
import android.util.SparseArray;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.container.SifContainerView;
import com.bytedance.android.sif.container.loader.SifContainerViewByDynamicAddLoader;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.utils.SifLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SifContainerViewByDynamicAddLoader implements InterfaceC1542230q7u {
    public static final String LIZ = SifContainerViewByDynamicAddLoader.class.getSimpleName();
    public static final Lazy<SparseArray<WeakReference<SifContainerView>>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(85));

    @Override // X.InterfaceC1542230q7u
    public final InterfaceC1553110qPS load(SifLoaderBuilder sifLoaderBuilder) {
        AbstractC1545270qCo abstractC1545270qCo;
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
        if ((interfaceC1541730q76 instanceof AbstractC1545270qCo) && (abstractC1545270qCo = (AbstractC1545270qCo) interfaceC1541730q76) != null) {
            ViewGroup viewGroupLIZ = abstractC1545270qCo.LIZ();
            final int iHashCode = viewGroupLIZ.hashCode();
            SifContainerView sifContainerView = new SifContainerView(abstractC1545270qCo.getContext(), null, 6, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLIZ);
            if (viewGroupLIZ.indexOfChild(sifContainerView) == -1) {
                viewGroupLIZ.addView(sifContainerView);
            }
            return C1541770q7A.LIZ.LIZ(abstractC1545270qCo.getContext(), !(abstractC1545270qCo instanceof C1545310qCs), sifContainerView, sifLoaderBuilder, new InterfaceC1541840q7H() { // from class: X.0qCr
                @Override // X.InterfaceC1541840q7H
                public final void onRelease() {
                    String str = SifContainerViewByDynamicAddLoader.LIZ;
                    int i = iHashCode;
                    Lazy<SparseArray<WeakReference<SifContainerView>>> lazy = SifContainerViewByDynamicAddLoader.LIZIZ;
                    synchronized (lazy.getValue()) {
                        lazy.getValue().remove(i);
                    }
                }
            });
        }
        String TAG = LIZ;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        SifLogger.e(TAG, "containerStrategy is not ContainerViewStrategy", null);
        return null;
    }
}
