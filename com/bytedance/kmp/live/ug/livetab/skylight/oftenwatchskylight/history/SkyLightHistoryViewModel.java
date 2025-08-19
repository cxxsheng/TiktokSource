package com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history;

import X.AbstractC384490Evc;
import X.C384470Eva;
import X.C384530Evg;
import Y.AObserverS240S0100000_8;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class SkyLightHistoryViewModel extends AbstractC384490Evc {
    public boolean LIZIZ;
    public boolean LIZJ;
    public final AObserverS240S0100000_8 LIZLLL;
    public final C384470Eva LJ;
    public final MutableStateFlow<C384530Evg> LJFF;

    @Override // X.AbstractC384500Evd
    public final String LIZ() {
        return "history";
    }

    @Override // X.AbstractC384490Evc
    public final void LIZJ() {
        this.LJ.LJ.removeObserver(this.LIZLLL);
    }

    public final void LJI() {
        if (!Intrinsics.areEqual(this.LJ.LJ.getValue(), Boolean.FALSE)) {
            return;
        }
        String str = this.LJFF.getValue().LIZIZ;
        if (str != null && str.length() > 0) {
            return;
        }
        KMPLiveTabMobHelper.LJII("my_history_live_cover");
    }

    @Override // X.AbstractC384490Evc
    public final void LJ(boolean z) {
        if (z) {
            if (this.LIZJ) {
                this.LIZJ = false;
            } else {
                LJI();
            }
        }
    }

    public final void LJII(String str) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SkyLightHistoryViewModel$onHistoryClick$1(str, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightHistoryViewModel(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = true;
        this.LIZJ = true;
        AObserverS240S0100000_8 aObserverS240S0100000_8 = new AObserverS240S0100000_8(this, 1);
        this.LIZLLL = aObserverS240S0100000_8;
        this.LJFF = StateFlowKt.MutableStateFlow(new C384530Evg(0));
        this.LJ = context;
        context.LJ.observeForever(aObserverS240S0100000_8);
    }
}
