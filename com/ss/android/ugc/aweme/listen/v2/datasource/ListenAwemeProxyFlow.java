package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.AbstractC1231240i2J;
import X.AbstractC20195513tO;
import X.C20140813kZ;
import X.C20193913t8;
import X.C554320Lhr;
import X.C554370Lhw;
import X.InterfaceC1678850tgG;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeProxyFlow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ListenAwemeProxyFlow extends AbstractC20195513tO {
    public final AbstractC1231240i2J x;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<C20140813kZ> ql1() {
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(64);
        return new C554370Lhw<C20140813kZ>(aFLambdaS384S0000000_26) { // from class: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeProxyFlow$initDataSet$1
            @Override // X.C554370Lhw
            public final void LIZ(C20140813kZ c20140813kZ) {
                C20140813kZ item = c20140813kZ;
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZLLL.Hl1(item);
            }

            @Override // X.C554370Lhw
            public final void LIZLLL(List<C20140813kZ> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS384S0000000_26.get$arr$(63));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        this.x.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        this.x.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeProxyFlow(final AbstractC1231240i2J proxy, Fragment fragment, boolean z) {
        List listLIZIZ;
        super(new C554320Lhr(proxy.LJ(), false, false, false, 26));
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = proxy;
        ArrayList arrayList = new ArrayList();
        List<Aweme> listLIZ = proxy.LIZ();
        if (listLIZ != null && (listLIZIZ = C20193913t8.LIZIZ(0, listLIZ, false)) != null) {
            arrayList.addAll(listLIZIZ);
        }
        Gl1(arrayList, z, false);
        InterfaceC1678850tgG interfaceC1678850tgG = new InterfaceC1678850tgG() { // from class: X.0i2H
            public final ListenAwemeProxyFlow LIZ;

            {
                this.LIZ = this.LIZIZ;
            }

            @Override // X.InterfaceC1678850tgG
            public final void Fh(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.LIZIZ.xl1();
            }

            @Override // X.InterfaceC1678850tgG
            public final void Dh(List<? extends Aweme> list, boolean z2) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZIZ.yl1(C20193913t8.LIZIZ(0, list, false), z2);
            }

            @Override // X.InterfaceC1678850tgG
            public final void Eh(List<? extends Aweme> list, boolean z2) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZ.Dl1(C20193913t8.LIZIZ(0, list, false), z2, false);
            }
        };
        Lifecycle lifecycle = fragment.getLifecycle();
        proxy.LIZ = interfaceC1678850tgG;
        if (lifecycle != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0i2I
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    proxy.LIZ = null;
                }
            });
        }
    }
}
