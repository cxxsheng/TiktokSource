package com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm;

import X.AbstractC384490Evc;
import X.C384330EvM;
import X.C384470Eva;
import Y.AObserverS240S0100000_8;
import com.bytedance.kmp.live.bean.live_tab.skylight.AppointmentData;
import com.bytedance.kmp.live.bean.live_tab.skylight.AppointmentItem;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class SkyLightAppointmentViewModel extends AbstractC384490Evc {
    public boolean LIZIZ;
    public boolean LIZJ;
    public final AObserverS240S0100000_8 LIZLLL;
    public final C384470Eva LJ;
    public final MutableStateFlow<C384330EvM> LJFF;

    @Override // X.AbstractC384500Evd
    public final String LIZ() {
        return "Appointments";
    }

    @Override // X.AbstractC384490Evc
    public final void LIZJ() {
        this.LJ.LJ.removeObserver(this.LIZLLL);
    }

    public final void LJI() {
        if (!Intrinsics.areEqual(this.LJ.LJ.getValue(), Boolean.FALSE) || this.LJFF.getValue().LIZ.isEmpty()) {
            return;
        }
        KMPLiveTabMobHelper.LJII("my_program_live_cover");
    }

    @Override // X.AbstractC384490Evc
    public final void LJ(boolean z) {
        if (z) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
            } else {
                LJI();
            }
        }
    }

    public final void LJII(String str) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SkyLightAppointmentViewModel$onAppointClick$1(str, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightAppointmentViewModel(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = true;
        this.LIZJ = true;
        AObserverS240S0100000_8 aObserverS240S0100000_8 = new AObserverS240S0100000_8(this, 0);
        this.LIZLLL = aObserverS240S0100000_8;
        this.LJ = context;
        this.LJFF = StateFlowKt.MutableStateFlow(new C384330EvM(0));
        context.LJ.observeForever(aObserverS240S0100000_8);
    }

    public final void LJIIIIZZ(AppointmentData appointmentData) {
        C384330EvM value;
        List<AppointmentItem> itemList;
        String str;
        String str2;
        MutableStateFlow<C384330EvM> mutableStateFlow = this.LJFF;
        do {
            value = mutableStateFlow.getValue();
            C384330EvM value2 = this.LJFF.getValue();
            itemList = appointmentData.LIZ;
            if (itemList == null) {
                itemList = CollectionsKt__CollectionsKt.emptyList();
            }
            str = appointmentData.LIZIZ;
            str2 = appointmentData.LIZJ;
            value2.getClass();
            Intrinsics.checkNotNullParameter(itemList, "itemList");
        } while (!mutableStateFlow.compareAndSet(value, new C384330EvM(itemList, str, str2)));
    }
}
