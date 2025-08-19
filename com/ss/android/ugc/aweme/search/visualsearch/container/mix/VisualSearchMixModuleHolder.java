package com.ss.android.ugc.aweme.search.visualsearch.container.mix;

import X.C0ZHN;
import X.C0ZJ2;
import X.C0ZJD;
import X.C1183850gns;
import X.C1190240gyB;
import X.C1194790h5W;
import X.C1194820h5Z;
import X.C1194840h5b;
import X.C1194870h5e;
import X.C1194910h5i;
import X.C1195240h6F;
import X.C1196770h8i;
import X.C837900WnB;
import X.C875990YHy;
import X.C879440YVf;
import X.C901330ZHk;
import X.C901340ZHl;
import X.C901350ZHm;
import X.C901390ZHq;
import X.InterfaceC1195040h5v;
import X.InterfaceC1195200h6B;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.ImageDiggModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment;
import com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionEventbusLeakExp;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class VisualSearchMixModuleHolder implements InterfaceC1195200h6B {
    public final String LIZ;
    public final C1194820h5Z LIZIZ;
    public final MixStatusViewModule LIZJ;
    public final C875990YHy LIZLLL;
    public final C879440YVf LJ;
    public final ImageDiggModule LJFF;
    public final Lazy LJI;
    public final MixCachalotViewModule LJII;
    public boolean LJIIIIZZ;
    public C901330ZHk LJIIIZ;
    public VisualSearchResultViewModel LJIIJ;
    public VisualSearchViewModel LJIIJJI;
    public final Lazy LJIIL;
    public LifecycleOwner LJIILIIL;
    public InterfaceC1195040h5v LJIILJJIL;
    public final Lazy LJIILL;
    public final C1194870h5e LJIILLIIL;

    public String LJIIIZ() {
        return "a1128.b4329";
    }

    public MixCachalotViewModule LJII() {
        return this.LJII;
    }

    public C1194820h5Z LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1195200h6B
    public final boolean isLoaded() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1195200h6B
    public final C0ZJD<?> LIZLLL() {
        return LJIIIIZZ().f3037m;
    }

    @Override // X.InterfaceC1195200h6B
    public final C1194820h5Z LJ() {
        return LJIIIIZZ();
    }

    @Override // X.InterfaceC1195200h6B
    public final C1195240h6F LIZIZ() {
        return (C1195240h6F) this.LJI.getValue();
    }

    @Override // X.InterfaceC1195200h6B
    public final void LIZJ() {
        LJIIIIZZ().Rx((C1183850gns) this.LJIIL.getValue());
        this.LJIIIIZZ = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    @Override // X.InterfaceC1195200h6B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "str"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0h5Z r1 = r5.LJIIIIZZ()
            r0 = 0
            if (r1 == 0) goto L83
            X.0gns r4 = r1.rK()
        L10:
            boolean r1 = r4 instanceof X.C1194840h5b
            if (r1 == 0) goto L85
            X.0h5b r4 = (X.C1194840h5b) r4
            if (r4 == 0) goto L85
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel r2 = r5.LJIIJ
            r3 = 1
            if (r2 == 0) goto L81
            r2.k = r3
            java.lang.String r1 = "vision_general"
            androidx.lifecycle.MutableLiveData r1 = r2.hl1(r1)
            if (r1 == 0) goto L81
            java.lang.Object r2 = r1.getValue()
            java.util.List r2 = (java.util.List) r2
        L2d:
            java.lang.String r1 = "0.1,0.1,0.9,0.9"
            r4.LJJJJJL(r1)
            r4.LJJJLL(r6)
            if (r2 == 0) goto L68
            boolean r1 = r2.isEmpty()
            r1 = r1 ^ 1
            if (r1 != r3) goto L68
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel r1 = r5.LJIIJJI
            if (r1 == 0) goto L4d
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r1.Zk1()
            if (r1 == 0) goto L4d
            java.lang.Object r0 = r1.getValue()
        L4d:
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState r2 = com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState.TEXT_SEARCH
            if (r0 != r2) goto L68
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel r1 = r5.LJIIJJI
            if (r1 == 0) goto L68
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r1.Zk1()
            java.lang.Object r0 = r0.getValue()
            if (r0 != r2) goto L68
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r1.Zk1()
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState r0 = com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState.NORMAL
            r1.setValue(r0)
        L68:
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel r0 = r5.LJIIJJI
            if (r0 == 0) goto L77
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.Zk1()
            if (r1 == 0) goto L77
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState r0 = com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState.OCR_SEARCH
            r1.setValue(r0)
        L77:
            X.0h5Z r0 = r5.LJIIIIZZ()
            r0.Rx(r4)
            r5.LJIIIIZZ = r3
            return
        L81:
            r2 = r0
            goto L2d
        L83:
            r4 = r0
            goto L10
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.container.mix.VisualSearchMixModuleHolder.LJFF(java.lang.String):void");
    }

    public VisualSearchMixModuleHolder(String tabType, String scanType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(scanType, "scanType");
        this.LIZ = tabType;
        this.LIZIZ = new C1194820h5Z();
        this.LIZJ = new MixStatusViewModule();
        C875990YHy c875990YHy = new C875990YHy();
        this.LIZLLL = c875990YHy;
        C879440YVf c879440YVf = new C879440YVf();
        this.LJ = c879440YVf;
        this.LJFF = new ImageDiggModule();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1032));
        this.LJII = new MixCachalotViewModule(c875990YHy, c879440YVf, scanType);
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1029));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1033));
        this.LJIILLIIL = new C1194870h5e(this);
    }

    @Override // X.InterfaceC1195200h6B
    public final void LIZ(LifecycleOwner lifecycleOwner, InterfaceC1195040h5v callBack) {
        C1194840h5b c1194840h5b;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!this.LJIIIIZZ) {
            this.LJIILIIL = lifecycleOwner;
            C1196770h8i<C0ZJ2> c1196770h8i = LJIIIIZZ().e;
            C1194870h5e observer = this.LJIILLIIL;
            c1196770h8i.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            c1196770h8i.LIZ.add(new C1194910h5i(lifecycleOwner, observer, c1196770h8i));
            this.LJIILJJIL = callBack;
            C1183850gns c1183850gns = (C1183850gns) this.LJIIL.getValue();
            if ((c1183850gns instanceof C1194840h5b) && (c1194840h5b = (C1194840h5b) c1183850gns) != null) {
                c1194840h5b.LJJJJL(0);
                c1194840h5b.LJJJLIIL(1);
            }
            if (C1190240gyB.LIZ(this.LJIIJJI) && Intrinsics.areEqual(this.LIZ, "vision_general")) {
                return;
            }
            LIZJ();
        }
    }

    @Override // X.InterfaceC1195200h6B
    public final void LJI(Context context, final FragmentActivity fragmentActivity, final VisualSearchModuleFragment visualSearchModuleFragment) {
        if (visualSearchModuleFragment == null) {
            return;
        }
        C901350ZHm c901350ZHm = new C901350ZHm(LJIIIIZZ(), this.LIZJ, LJII(), LJIIIZ(), this.LIZ, (List<? extends C0ZHN>) CollectionsKt__CollectionsKt.listOf(this.LJFF, this.LJI.getValue(), this.LJIILL.getValue()));
        ModuleFragment.D.getClass();
        C901340ZHl.LIZ(visualSearchModuleFragment, c901350ZHm);
        if (context == null || fragmentActivity == null) {
            return;
        }
        this.LJIIJ = C837900WnB.LIZ(fragmentActivity);
        this.LJIIJJI = C1194790h5W.LIZ(fragmentActivity);
        C901330ZHk c901330ZHk = new C901330ZHk(context, visualSearchModuleFragment, fragmentActivity, visualSearchModuleFragment, visualSearchModuleFragment, null, 2097120);
        LJIIIIZZ().LJIIJJI(c901330ZHk);
        this.LIZJ.LJIIJJI(c901330ZHk);
        LJII().LJIIJJI(c901330ZHk);
        this.LIZLLL.LJIIJJI(c901330ZHk);
        this.LJ.LJIIJJI(c901330ZHk);
        this.LJFF.LJIIJJI(c901330ZHk);
        ((C901390ZHq) this.LJI.getValue()).LJIIJJI(c901330ZHk);
        ((C901390ZHq) this.LJIILL.getValue()).LJIIJJI(c901330ZHk);
        this.LJIIIZ = c901330ZHk;
        if (((Boolean) SearchVisionEventbusLeakExp.LIZ.getValue()).booleanValue()) {
            fragmentActivity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0ZHr
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onActivityDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onActivityDestroy() {
                    visualSearchModuleFragment.GV();
                    fragmentActivity.getLifecycle().removeObserver(this);
                }
            });
        }
    }
}
