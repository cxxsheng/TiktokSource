package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1002590c5W;
import X.C1690660tzJ;
import X.C1905980zab;
import X.C507170Jo0;
import X.C788130Up6;
import X.C972550bJ4;
import X.C980830bWQ;
import X.C980950bWc;
import X.C981180bWz;
import X.C981190bX0;
import X.C995430bty;
import X.InterfaceC972900bJd;
import X.InterfaceC973680bKt;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import X.InterfaceC987890bho;
import X.RunnableC987840bhj;
import Y.ASListenerS14S0100000_23;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyC2HalfScreenComponent extends AbstractC981210bX2 {
    public final Lazy i;
    public final Lazy j;
    public final C981180bWz k;
    public final ASListenerS14S0100000_23 l;

    /* renamed from: m, reason: collision with root package name */
    public int f7945m;
    public final C981190bX0 n;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onResume() {
        super.onResume();
    }

    public final NearbyC2DialogHelper LJIIZILJ() {
        return (NearbyC2DialogHelper) this.j.getValue();
    }

    public final NearbyHalfDialogManager fj() {
        return (NearbyHalfDialogManager) this.i.getValue();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        NearbyHalfDialogManager nearbyHalfDialogManagerFj = fj();
        if (nearbyHalfDialogManagerFj != null) {
            nearbyHalfDialogManagerFj.LJII(NearbyDiamondVM.class, this.c);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroyView() {
        super.onDestroyView();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C981180bWz c981180bWz = this.k;
        c788130Up6.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC987890bho.class, c981180bWz);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onPause() {
        super.onPause();
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIZILJ = LJIIZILJ();
        if (nearbyC2DialogHelperLJIIZILJ != null) {
            nearbyC2DialogHelperLJIIZILJ.LJIIIIZZ();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        NearbyHalfDialogManager nearbyHalfDialogManagerFj = fj();
        if (nearbyHalfDialogManagerFj != null) {
            nearbyHalfDialogManagerFj.onDestroy();
        }
        InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
        if (interfaceC980900bWXQy != null) {
            interfaceC980900bWXQy.removeScrollListener(this.l);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LIZ(this.n);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
    }

    @Subscribe
    public final void onGoodsDialogEvent(C1905980zab event) {
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZIZ && (nearbyHalfDialogManagerFj = fj()) != null) {
            nearbyHalfDialogManagerFj.LJIILIIL();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPoiHalfContainerStateChanged(C995430bty event) {
        InterfaceC972900bJd interfaceC972900bJdLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C980830bWQ.LIZ() && event.LIZ == PoiState.CLOSE && (interfaceC972900bJdLIZ = C972550bJ4.LIZIZ.LIZ(this.a)) != null) {
            interfaceC972900bJdLIZ.uy();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIZILJ;
        super.handlePauseP(c1690660tzJ);
        if (c1690660tzJ != null && ((c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4 || c1690660tzJ.LIZ == 5 || c1690660tzJ.LIZ == 8) && (nearbyC2DialogHelperLJIIZILJ = LJIIZILJ()) != null)) {
            RunnableC987840bhj runnableC987840bhj = nearbyC2DialogHelperLJIIZILJ.LJ;
            if (runnableC987840bhj != null) {
                runnableC987840bhj.run();
            }
            nearbyC2DialogHelperLJIIZILJ.LJ = null;
        }
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIZILJ2 = LJIIZILJ();
        if (nearbyC2DialogHelperLJIIZILJ2 != null) {
            nearbyC2DialogHelperLJIIZILJ2.LJIIIIZZ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
        InterfaceC972900bJd interfaceC972900bJdLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (C980830bWQ.LIZ() && !StringsKt__StringsJVMKt.endsWith$default(str, "DitoPoiDetailActivity", false, 2, null) && event.LIZIZ == GoodsDialogState.CLOSE && (interfaceC972900bJdLIZ = C972550bJ4.LIZIZ.LIZ(this.a)) != null) {
            interfaceC972900bJdLIZ.uy();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0bWz] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0bX0] */
    public NearbyC2HalfScreenComponent(final InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(pageAbility, 120));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(pageAbility, 119));
        this.k = new InterfaceC987890bho() { // from class: X.0bWz
            @Override // X.InterfaceC987890bho
            public final NearbyC2DialogHelper OY() {
                return this.a.LJIIZILJ();
            }

            @Override // X.InterfaceC987890bho
            public final NearbyHalfDialogManager fj() {
                return this.a.fj();
            }

            @Override // X.InterfaceC987890bho
            public final void Ks0() {
                NearbyC2DialogHelper nearbyC2DialogHelperLJIIZILJ = this.a.LJIIZILJ();
                if (nearbyC2DialogHelperLJIIZILJ != null) {
                    nearbyC2DialogHelperLJIIZILJ.LJIIIIZZ();
                }
            }

            @Override // X.InterfaceC987890bho
            public final NearbyBottomDialogStruct g40() {
                NearbyHalfDialogManager nearbyHalfDialogManagerFj = this.a.fj();
                if (nearbyHalfDialogManagerFj != null) {
                    return nearbyHalfDialogManagerFj.LIZLLL();
                }
                return null;
            }

            @Override // X.InterfaceC987890bho
            public final void gz(NearbyDiamondVM nearbyDiamondVM) {
                NearbyC2DialogHelper nearbyC2DialogHelperLJIIZILJ = this.a.LJIIZILJ();
                if (nearbyC2DialogHelperLJIIZILJ != null) {
                    nearbyC2DialogHelperLJIIZILJ.LIZJ(nearbyC2Context, nearbyDiamondVM);
                }
            }
        };
        this.l = new ASListenerS14S0100000_23(this, 5);
        this.n = new AppBarStateChangeListener() { // from class: X.0bX0
            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
            public final void LIZ(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i) {
                int height;
                Intrinsics.checkNotNullParameter(state, "state");
                this.b.f7945m = Math.abs(i);
                NearbyHalfDialogManager nearbyHalfDialogManagerFj = this.b.fj();
                if (nearbyHalfDialogManagerFj != null) {
                    if (appBarLayout != null) {
                        height = appBarLayout.getHeight();
                    } else {
                        height = 0;
                    }
                    nearbyHalfDialogManagerFj.LJIIIIZZ(height, Math.abs(i));
                }
            }
        };
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> onEnterNearby;
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.b.Ok(InterfaceC987890bho.class, this.k);
        C1002590c5W.LIZ(this.e).register(this);
        if (this.c.getUserVisibleHintCompat() && (nearbyHalfDialogManagerFj = fj()) != null) {
            nearbyHalfDialogManagerFj.LJIIJ();
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (onEnterNearby = nearbyContainerViewModelLJII.getOnEnterNearby()) != null) {
            onEnterNearby.observe(this.c, new C507170Jo0(new ALambdaS907S0100000_23(this, 123)));
        }
        InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
        if (interfaceC980900bWXQy != null) {
            interfaceC980900bWXQy.LJLZ(this.l);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LJIIIIZZ(this.n);
        }
    }
}
