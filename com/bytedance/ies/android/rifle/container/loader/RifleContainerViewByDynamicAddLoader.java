package com.bytedance.ies.android.rifle.container.loader;

import X.C1542480q8J;
import X.InterfaceC1540880q5j;
import X.InterfaceC1540970q5s;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.YieldError;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class RifleContainerViewByDynamicAddLoader implements InterfaceC1540880q5j {
    public static final C1542480q8J LIZIZ = new C1542480q8J();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(131));

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    @Override // X.InterfaceC1540880q5j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.android.rifle.loader.IRifleContainerHandler load(com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder r10) {
        /*
            r9 = this;
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r2 = r10.LJ
            java.lang.Class<X.0q99> r1 = X.C1543000q99.class
            X.0q7U r0 = X.C1543000q99.LJJIIJ
            java.lang.String r5 = r10.LJJJ
            java.lang.String r7 = r10.LJJIIJZLJL
            r0.getClass()
            X.0q99 r3 = new X.0q99
            java.lang.String r4 = X.C1541970q7U.LIZ()
            java.lang.String r6 = "view"
            r8 = 1
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.String r0 = "init"
            r3.LIZIZ(r0)
            r2.registerHolder(r1, r3)
            com.bytedance.ies.android.rifle.container.ILoadContainerStrategy r5 = r10.LJJJI
            if (r5 == 0) goto L9d
            com.bytedance.ies.android.rifle.container.ContainerViewStrategy r5 = (com.bytedance.ies.android.rifle.container.ContainerViewStrategy) r5
            android.view.ViewGroup r6 = r5.getContainerView()
            int r4 = r6.hashCode()
            boolean r0 = r5.useCache()
            r7 = 0
            if (r0 == 0) goto L5a
            X.0q8J r0 = com.bytedance.ies.android.rifle.container.loader.RifleContainerViewByDynamicAddLoader.LIZIZ
            r0.getClass()
            android.util.SparseArray r1 = X.C1542480q8J.LIZIZ()
            monitor-enter(r1)
            android.util.SparseArray r0 = X.C1542480q8J.LIZIZ()     // Catch: java.lang.Throwable -> L53
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L53
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L56
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Throwable -> L53
            com.bytedance.ies.android.rifle.container.RifleContainerView r3 = (com.bytedance.ies.android.rifle.container.RifleContainerView) r3     // Catch: java.lang.Throwable -> L53
            goto L57
        L53:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L56:
            r3 = r7
        L57:
            monitor-exit(r1)
            if (r3 != 0) goto L73
        L5a:
            com.bytedance.ies.android.rifle.container.RifleContainerView r3 = new com.bytedance.ies.android.rifle.container.RifleContainerView
            android.content.Context r2 = r5.getContext()
            r1 = 6
            r0 = 0
            r3.<init>(r2, r7, r1, r0)
            boolean r0 = r5.useCache()
            if (r0 == 0) goto L99
            X.0q8J r0 = com.bytedance.ies.android.rifle.container.loader.RifleContainerViewByDynamicAddLoader.LIZIZ
            r0.getClass()
            X.C1542480q8J.LIZ(r4, r3)
        L73:
            int r1 = r6.indexOfChild(r3)
            r0 = -1
            if (r1 != r0) goto L83
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            if (r0 == 0) goto L95
            r6.addView(r3, r0)
        L83:
            android.content.Context r2 = r5.getContext()
            boolean r1 = r5.needAutoReleaseWhenDetached()
            X.0q8N r0 = new X.0q8N
            r0.<init>()
            X.0q6h r0 = X.C1540990q5u.LIZ(r2, r1, r3, r10, r0)
            return r0
        L95:
            r6.addView(r3)
            goto L83
        L99:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r6)
            goto L73
        L9d:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.android.rifle.container.ContainerViewStrategy"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.rifle.container.loader.RifleContainerViewByDynamicAddLoader.load(com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder):com.bytedance.ies.android.rifle.loader.IRifleContainerHandler");
    }

    @Override // X.InterfaceC1540880q5j
    public final IRiflePreRenderHandler preRender(RifleLoaderBuilder rifleLoaderBuilder, IPreRenderCallback iPreRenderCallback, InterfaceC1540970q5s interfaceC1540970q5s) {
        throw new YieldError("not support preRender right now");
    }
}
