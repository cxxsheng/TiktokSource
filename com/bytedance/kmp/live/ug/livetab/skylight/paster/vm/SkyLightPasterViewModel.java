package com.bytedance.kmp.live.ug.livetab.skylight.paster.vm;

import X.AbstractC384490Evc;
import X.C384340EvN;
import X.C384470Eva;
import Y.AObserverS240S0100000_8;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class SkyLightPasterViewModel extends AbstractC384490Evc {
    public boolean LIZIZ;
    public final AObserverS240S0100000_8 LIZJ;
    public final C384470Eva LIZLLL;
    public final MutableStateFlow<C384340EvN> LJ;
    public boolean LJFF;

    @Override // X.AbstractC384500Evd
    public final String LIZ() {
        return "paster";
    }

    @Override // X.AbstractC384490Evc
    public final void LIZJ() {
        MutableLiveData<Boolean> mutableLiveData;
        C384470Eva c384470Eva = this.LIZLLL;
        if (c384470Eva != null && (mutableLiveData = c384470Eva.LJ) != null) {
            mutableLiveData.removeObserver(this.LIZJ);
        }
    }

    public final void LJI() {
        List<LiveTabPasterData> list;
        if (Intrinsics.areEqual(this.LIZLLL.LJ.getValue(), Boolean.FALSE) && (list = this.LJ.getValue().LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                KMPLiveTabMobHelper.LIZLLL((LiveTabPasterData) it.next());
            }
        }
    }

    @Override // X.AbstractC384490Evc
    public final void LJ(boolean z) {
        if (z) {
            if (this.LJFF) {
                this.LJFF = false;
            } else {
                LJI();
            }
        }
    }

    public final void LJII(LiveTabPasterData info) {
        Intrinsics.checkNotNullParameter(info, "info");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SkyLightPasterViewModel$onPasterClick$1(info, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightPasterViewModel(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = true;
        AObserverS240S0100000_8 aObserverS240S0100000_8 = new AObserverS240S0100000_8(this, 4);
        this.LIZJ = aObserverS240S0100000_8;
        this.LJ = StateFlowKt.MutableStateFlow(new C384340EvN(null));
        this.LJFF = true;
        this.LIZLLL = context;
        context.LJ.observeForever(aObserverS240S0100000_8);
    }
}
