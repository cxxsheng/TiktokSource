package com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm;

import X.AbstractC384490Evc;
import X.C2316908vk;
import X.C384470Eva;
import X.C384590Evm;
import X.InterfaceC371120Ea3;
import X.InterfaceC384620Evp;
import Y.AObserverS240S0100000_8;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.experiment.LiveTabSkyLightTopLabelSetting;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class SkyLightOftenWatchViewModel extends AbstractC384490Evc {
    public boolean LIZIZ;
    public final AObserverS240S0100000_8 LIZJ;
    public InterfaceC371120Ea3 LIZLLL;
    public final C2316908vk LJ;
    public final C384470Eva LJFF;
    public boolean LJI;
    public final SkyLightHistoryViewModel LJII;
    public final MutableStateFlow<C384590Evm> LJIIIIZZ;

    @Override // X.AbstractC384500Evd
    public final String LIZ() {
        return "OftenWatch";
    }

    @Override // X.AbstractC384490Evc
    public final void LJFF() {
        this.LJFF.LIZ(false);
    }

    @Override // X.AbstractC384490Evc
    public final void LIZLLL() {
        this.LJFF.LIZ(true);
        LJII();
    }

    public final void LJII() {
        this.LJ.LIZ(new ALambdaS839S0100000_8(this, 109));
    }

    @Override // X.AbstractC384490Evc
    public final void LIZJ() {
        this.LJFF.LJ.removeObserver(this.LIZJ);
        SkyLightHistoryViewModel skyLightHistoryViewModel = this.LJII;
        if (skyLightHistoryViewModel != null) {
            skyLightHistoryViewModel.LIZJ();
        }
    }

    public final boolean LJI() {
        LazyListState lazyListState;
        InterfaceC384620Evp interfaceC384620Evp;
        if (LiveTabSkyLightTopLabelSetting.LIZ().LIZ || (lazyListState = this.LJIIIIZZ.getValue().LIZLLL) == null || (interfaceC384620Evp = (InterfaceC384620Evp) CollectionsKt___CollectionsKt.lastOrNull((List) lazyListState.LJIIIIZZ().LIZ())) == null || interfaceC384620Evp.getIndex() != lazyListState.LJIIIIZZ().LIZIZ() - 1) {
            return false;
        }
        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) lazyListState.LJIIIIZZ().LIZ());
        Intrinsics.checkNotNull(objLastOrNull);
        int offset = ((InterfaceC384620Evp) objLastOrNull).getOffset();
        Object objLastOrNull2 = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) lazyListState.LJIIIIZZ().LIZ());
        Intrinsics.checkNotNull(objLastOrNull2);
        int size = ((InterfaceC384620Evp) objLastOrNull2).getSize();
        int iLIZJ = lazyListState.LJIIIIZZ().LIZJ();
        InterfaceC371120Ea3 interfaceC371120Ea3 = this.LIZLLL;
        if (interfaceC371120Ea3 == null) {
            return false;
        }
        Intrinsics.checkNotNull(interfaceC371120Ea3);
        Float fValueOf = Float.valueOf(-interfaceC371120Ea3.LJJLIIIJJIZ(60));
        if (fValueOf == null || (iLIZJ - size) - offset <= fValueOf.floatValue()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC384490Evc
    public final void LJ(boolean z) {
        if (z) {
            if (this.LJI) {
                this.LJI = false;
                return;
            }
            LJII();
            if (LJI()) {
                this.LJIIIIZZ.getValue().LJ = true;
                KMPLiveTabMobHelper.LJII("my_history_live_cover");
            }
        }
    }

    public final void LJIIIIZZ(List<FeedItem> list) {
        C384590Evm value;
        C384590Evm value2;
        List<FeedItem> listEmptyList;
        MutableStateFlow<C384590Evm> mutableStateFlow = this.LJIIIIZZ;
        do {
            value = mutableStateFlow.getValue();
            value2 = this.LJIIIIZZ.getValue();
            if (list == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
        } while (!mutableStateFlow.compareAndSet(value, C384590Evm.LIZ(value2, listEmptyList, false, 30)));
        this.LJFF.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightOftenWatchViewModel(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = true;
        AObserverS240S0100000_8 aObserverS240S0100000_8 = new AObserverS240S0100000_8(this, 2);
        this.LIZJ = aObserverS240S0100000_8;
        this.LJ = new C2316908vk();
        this.LJI = true;
        this.LJIIIIZZ = StateFlowKt.MutableStateFlow(new C384590Evm(0));
        this.LJFF = context;
        if (!LiveTabSkyLightTopLabelSetting.LIZ().LIZ) {
            this.LJII = new SkyLightHistoryViewModel(context);
        } else {
            this.LJII = null;
        }
        context.LJ.observeForever(aObserverS240S0100000_8);
    }
}
