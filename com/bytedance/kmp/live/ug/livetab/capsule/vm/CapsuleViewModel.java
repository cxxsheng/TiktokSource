package com.bytedance.kmp.live.ug.livetab.capsule.vm;

import O.O;
import X.C370440EXn;
import X.C372670EcY;
import X.C384140Ev3;
import X.C384150Ev4;
import X.C384450EvY;
import X.InterfaceC384160Ev5;
import X.InterfaceC384180Ev7;
import X.InterfaceC384630Evq;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.capsule.feedup.FeedFollowUpVisitData;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class CapsuleViewModel implements InterfaceC384630Evq {
    public final C384450EvY LIZ;
    public final SkylightTabsViewModel LIZIZ;
    public final String LIZJ;
    public final MutableStateFlow<C384150Ev4> LIZLLL;
    public final CoroutineScope LJ;
    public final C372670EcY LJFF;
    public final MutableStateFlow<Boolean> LJI;
    public boolean LJII;
    public Job LJIIIIZZ;

    @Override // X.InterfaceC384630Evq
    public final boolean LJ() {
        return this.LJI.getValue().booleanValue();
    }

    @Override // X.InterfaceC384630Evq
    public final void LJI() {
        LJFF();
        C370440EXn.LIZJ(this.LIZJ, "start show feed up in capsule");
        this.LJIIIIZZ = BuildersKt__Builders_commonKt.launch$default(this.LJ, null, null, new CapsuleViewModel$showFeedUp$1(this, null), 3, null);
    }

    @Override // X.InterfaceC384630Evq
    public final void LIZLLL() {
        try {
            LJIIIIZZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.ug.liv254.capsule.vm.CapsuleViewModel", "cancelFeedUpShow", "java/lang/Exception", ProfileManager.VERSION);
            C370440EXn.LIZJ(this.LIZJ, O.C("exception: ", e.getMessage()));
            LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC384630Evq
    public final void LJFF() {
        Job job;
        try {
            Job job2 = this.LJIIIIZZ;
            if (job2 != null && job2.isActive() && (job = this.LJIIIIZZ) != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.ug.liv254.capsule.vm.CapsuleViewModel", "cancelFeedUpRequest", "java/lang/Exception", ProfileManager.VERSION);
            C370440EXn.LIZIZ(this.LIZJ, O.C("cancelFeedUp: ", e.getMessage()));
        }
    }

    public final void LJIIIIZZ() {
        C384150Ev4 value;
        String title;
        if (this.LIZLLL.getValue().LIZIZ != null) {
            MutableStateFlow<C384150Ev4> mutableStateFlow = this.LIZLLL;
            do {
                value = mutableStateFlow.getValue();
                title = this.LIZLLL.getValue().LIZ;
                Intrinsics.checkNotNullParameter(title, "title");
            } while (!mutableStateFlow.compareAndSet(value, new C384150Ev4(title, null)));
            C370440EXn.LIZJ(this.LIZJ, "cancelFeedUpShow");
        }
    }

    public final void LJII() {
        List<FeedItem> list;
        String str;
        FeedFollowUpVisitData feedFollowUpVisitData = this.LIZLLL.getValue().LIZIZ;
        String str2 = null;
        if (feedFollowUpVisitData != null && (list = feedFollowUpVisitData.LIZ) != null && (!list.isEmpty())) {
            InterfaceC384180Ev7 interfaceC384180Ev7 = (InterfaceC384180Ev7) C384140Ev3.LIZIZ.LIZ(Reflection.getOrCreateKotlinClass(InterfaceC384180Ev7.class));
            if (interfaceC384180Ev7 != null) {
                FeedFollowUpVisitData feedFollowUpVisitData2 = this.LIZLLL.getValue().LIZIZ;
                if (feedFollowUpVisitData2 != null) {
                    str = feedFollowUpVisitData2.LJ;
                } else {
                    str = null;
                }
                FeedFollowUpVisitData feedFollowUpVisitData3 = this.LIZLLL.getValue().LIZIZ;
                if (feedFollowUpVisitData3 != null) {
                    str2 = feedFollowUpVisitData3.LIZLLL;
                }
                interfaceC384180Ev7.LIZ(str, str2, list);
            }
            LIZLLL();
        }
        InterfaceC384160Ev5 interfaceC384160Ev5 = this.LIZ.LIZIZ;
        if (interfaceC384160Ev5 != null) {
            interfaceC384160Ev5.LIZ();
        }
        FeedFollowUpVisitData feedFollowUpVisitData4 = this.LIZLLL.getValue().LIZIZ;
        if (feedFollowUpVisitData4 != null) {
            int i = feedFollowUpVisitData4.LIZJ;
            HashMap map = new HashMap();
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() >= 0) {
                map.put("revisit_type", String.valueOf(numValueOf.intValue()));
            }
            KMPLiveTabMobHelper.LJIIJ("livesdk_tablive_guide_components_show", map);
        }
    }

    @Override // X.InterfaceC384630Evq
    public final void LIZJ(boolean z) {
        this.LJII = z;
    }

    @Override // X.InterfaceC384630Evq
    public final void LIZIZ(boolean z) {
        if (this.LJII) {
            this.LJI.setValue(Boolean.valueOf(z));
        }
    }

    public CapsuleViewModel(C384450EvY c384450EvY) {
        SkylightTabsViewModel skylightTabsViewModelLJIIIZ;
        ISkylightViewModel iSkylightViewModel = c384450EvY.LJ;
        if (iSkylightViewModel != null) {
            skylightTabsViewModelLJIIIZ = iSkylightViewModel.LJIIIZ();
        } else {
            skylightTabsViewModelLJIIIZ = null;
        }
        this.LIZ = c384450EvY;
        this.LIZIZ = skylightTabsViewModelLJIIIZ;
        this.LIZJ = "CapsuleViewModel";
        C384140Ev3 c384140Ev3 = C384140Ev3.LIZIZ;
        KClass<?> kClass = Reflection.getOrCreateKotlinClass(InterfaceC384630Evq.class);
        c384140Ev3.getClass();
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        synchronized (C384140Ev3.LIZJ) {
            c384140Ev3.LIZ.put(kClass, this);
        }
        this.LIZLLL = StateFlowKt.MutableStateFlow(new C384150Ev4(0));
        this.LJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
        this.LJFF = new C372670EcY();
        this.LJI = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }
}
