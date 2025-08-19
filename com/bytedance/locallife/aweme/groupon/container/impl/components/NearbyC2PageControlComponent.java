package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1002140c4n;
import X.C1007020cCf;
import X.C1009660cGv;
import X.C1905980zab;
import X.C507220Jo5;
import X.C847503Cs;
import X.C975920bOV;
import X.C976230bP0;
import X.C976240bP1;
import X.C977960bRn;
import X.C978060bRx;
import X.C980830bWQ;
import X.C980850bWS;
import X.C980950bWc;
import X.C989900bl3;
import X.C995430bty;
import X.InterfaceC972900bJd;
import X.InterfaceC973680bKt;
import X.InterfaceC978810bTA;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC983760bb9;
import X.InterfaceC983770bbA;
import X.InterfaceC987890bho;
import X.InterfaceC988490bim;
import X.RunnableC977690bRM;
import X.RunnableC977700bRN;
import X.RunnableC980880bWV;
import X.RunnableC980910bWY;
import Y.ASListenerS14S0100000_23;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GuessLikeInsertData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.ScrollControlInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PageControlComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyAutoScrollDelaySetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyAutoScrollExposeCardSetting;
import com.ss.android.ugc.aweme.container.common.NearbyC2ContainerKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyC2PageControlComponent extends AbstractC981210bX2 implements InterfaceC972900bJd {
    public static final /* synthetic */ int s = 0;
    public Runnable i;
    public C980850bWS j;
    public boolean k;
    public C978060bRx l;

    /* renamed from: m, reason: collision with root package name */
    public Pair<Integer, Integer> f7949m;
    public final Lazy n;
    public NearbyDiamondVM o;
    public boolean p;
    public final RunnableC980910bWY q;
    public final ASListenerS14S0100000_23 r;

    public final InterfaceC980900bWX LJIJJLI() {
        return this.b.Qy();
    }

    @Override // X.InterfaceC972900bJd
    public final void dD() {
        this.j = null;
        this.l = null;
    }

    public final void LJIJ() {
        Runnable runnable = this.i;
        if (runnable != null) {
            runnable.run();
        }
        this.i = null;
    }

    public final Handler LJIL() {
        return (Handler) this.n.getValue();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroyView() {
        super.onDestroyView();
        C1009660cGv.LIZJ(this);
        InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
        if (interfaceC980900bWXQy != null) {
            interfaceC980900bWXQy.removeScrollListener(this.r);
        }
    }

    public final boolean LJIIZILJ() {
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ;
        InterfaceC978810bTA interfaceC978810bTAUj;
        NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ;
        MutableLiveData<Boolean> mutableLiveData;
        if (C989900bl3.LJIIIZ(this.e) != null || (((nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.e)) != null && nearbyOpenSubPageHandlerLJIIJ.LJ) || ((interfaceC978810bTAUj = this.b.uj()) != null && (nearbyC2DialogHelperLIZIZ = interfaceC978810bTAUj.LIZIZ()) != null && (mutableLiveData = nearbyC2DialogHelperLIZIZ.LJI) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)))) {
            return false;
        }
        return true;
    }

    public final void LJJ() {
        C1007020cCf c1007020cCfMO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel bubble: ");
        sb.append("auto_scroll");
        CrashlyticsWrapper.log("NearbyC2PageControl", StringBuilderCache.release(sb));
        InterfaceC980940bWb interfaceC980940bWb = this.b;
        if (interfaceC980940bWb != null && (c1007020cCfMO = interfaceC980940bWb.mO()) != null) {
            ((PriorityQueue) c1007020cCfMO.b).clear();
            QmiHandler.removeCallbacksAndMessages2(c1007020cCfMO.d, null);
        }
    }

    @Override // X.InterfaceC972900bJd
    public final void uy() {
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.e);
        if (nearbyOpenSubPageHandlerLJIIJ != null && nearbyOpenSubPageHandlerLJIIJ.LJ) {
            nearbyOpenSubPageHandlerLJIIJ.LJ = false;
            C978060bRx c978060bRx = this.l;
            if (c978060bRx != null) {
                Intrinsics.checkNotNull(c978060bRx);
                LJIL().postDelayed(new RunnableC977700bRN(this, c978060bRx), 400L);
                return;
            }
            C980850bWS c980850bWS = this.j;
            if (c980850bWS == null) {
                return;
            }
            Intrinsics.checkNotNull(c980850bWS);
            LJIL().postDelayed(new RunnableC980880bWV(this, c980850bWS), 400L);
        }
    }

    @Subscribe
    public final void onGoodsDialogEvent(C1905980zab event) {
        InterfaceC987890bho interfaceC987890bhoLIZ;
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZIZ && (interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.d)) != null && (nearbyHalfDialogManagerFj = interfaceC987890bhoLIZ.fj()) != null) {
            nearbyHalfDialogManagerFj.LJIILIIL();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPoiHalfContainerStateChanged(C995430bty event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C980830bWQ.LIZ() && event.LIZ == PoiState.CLOSE) {
            uy();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (C980830bWQ.LIZ() && !StringsKt__StringsJVMKt.endsWith$default(str, "DitoPoiDetailActivity", false, 2, null) && event.LIZIZ == GoodsDialogState.CLOSE) {
            uy();
        }
    }

    public final void LJJIFFI(Integer num) {
        int iIntValue;
        int iKk;
        InterfaceC980900bWX interfaceC980900bWXLJIJJLI;
        int iLIZ;
        InterfaceC988490bim interfaceC988490bimRt;
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        MutableLiveData<Integer> setAppbarLayoutOffset;
        if (num != null && num.intValue() >= 0 && (iIntValue = num.intValue()) >= 0) {
            if (C975920bOV.LIZ(this.e)) {
                InterfaceC980940bWb interfaceC980940bWb = this.b;
                if (interfaceC980940bWb != null && (interfaceC988490bimRt = interfaceC980940bWb.rt()) != null) {
                    int iDp0 = interfaceC988490bimRt.Dp0(iIntValue) - NearbyC2ContainerKt.LIZ();
                    InterfaceC973680bKt interfaceC973680bKt = this.a;
                    if (interfaceC973680bKt != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (setAppbarLayoutOffset = nearbyContainerViewModelLJII.getSetAppbarLayoutOffset()) != null) {
                        setAppbarLayoutOffset.setValue(Integer.valueOf(-iDp0));
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC980900bWX interfaceC980900bWXLJIJJLI2 = LJIJJLI();
            if (interfaceC980900bWXLJIJJLI2 == null || (iKk = interfaceC980900bWXLJIJJLI2.kk(iIntValue)) < 0 || (interfaceC980900bWXLJIJJLI = LJIJJLI()) == null) {
                return;
            }
            Integer numValueOf = Integer.valueOf(iKk);
            if (iKk == 0) {
                iLIZ = 0;
            } else {
                iLIZ = NearbyC2ContainerKt.LIZ();
            }
            interfaceC980900bWXLJIJJLI.TO0(numValueOf, true, iLIZ, 0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGrouponSubFullPageClose(C1002140c4n event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Pair<Integer, Integer> pair = this.f7949m;
        if (pair == null) {
            return;
        }
        Integer first = pair.getFirst();
        Integer second = pair.getSecond();
        if (first != null) {
            first.intValue();
            if (second != null) {
                second.intValue();
                int iIntValue = first.intValue();
                int iIntValue2 = second.intValue();
                InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
                if (interfaceC980900bWXQy != null) {
                    interfaceC980900bWXQy.TO0(Integer.valueOf(iIntValue), true, 0, iIntValue2);
                }
                this.i = new RunnableC977690bRM(true, this, iIntValue, iIntValue2);
                QmiHandler.removeCallbacks2(LJIL(), this.q);
                LJIL().postDelayed(this.q, 200L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bWY] */
    public NearbyC2PageControlComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.n = LazyKt__LazyJVMKt.lazy((NearbyC2PageControlComponent$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PageControlComponent$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NearbyC2PageControlComponent$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.q = new Runnable() { // from class: X.0bWY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJ();
            }
        };
        this.r = new ASListenerS14S0100000_23(this, 6);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<GuessLikeInsertData> mutableLiveData;
        MutableLiveData<ScrollControlInfo> mutableLiveData2;
        NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ;
        MutableLiveData<Boolean> mutableLiveData3;
        NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ2;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<C980850bWS> mutableLiveData5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1009660cGv.LIZIZ(this);
        InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
        if (interfaceC980900bWXQy != null) {
            interfaceC980900bWXQy.LJLZ(this.r);
        }
        NearbyDiamondVM nearbyDiamondVMLIZ = C976240bP1.LIZ(this.c);
        this.o = nearbyDiamondVMLIZ;
        if (nearbyDiamondVMLIZ != null && (mutableLiveData5 = nearbyDiamondVMLIZ.f7928O) != null) {
            mutableLiveData5.observe(this.a.getLifecycleOwner(), new C507220Jo5(new ALambdaS907S0100000_23(this, 134)));
        }
        InterfaceC978810bTA interfaceC978810bTAUj = this.b.uj();
        if (interfaceC978810bTAUj != null && (nearbyC2DialogHelperLIZIZ2 = interfaceC978810bTAUj.LIZIZ()) != null && (mutableLiveData4 = nearbyC2DialogHelperLIZIZ2.LJI) != null) {
            mutableLiveData4.observe(this.a.getLifecycleOwner(), new C507220Jo5(new ALambdaS907S0100000_23(this, 135)));
        }
        InterfaceC980900bWX interfaceC980900bWXLJIJJLI = LJIJJLI();
        if (interfaceC980900bWXLJIJJLI != null) {
            interfaceC980900bWXLJIJJLI.WP0(new InterfaceC983760bb9() { // from class: X.0bSr
                @Override // X.InterfaceC983760bb9
                public final void LIZ(int i) {
                    InterfaceC983250baK interfaceC983250baKVi1;
                    InterfaceC983730bb6 interfaceC983730bb6O4;
                    C978060bRx c978060bRxTa;
                    MutableLiveData<C973460bKX> mutableLiveData6;
                    C973460bKX value;
                    List<? extends NearbyC2CardData> list;
                    InterfaceC983250baK interfaceC983250baKVi12;
                    InterfaceC983730bb6 interfaceC983730bb6O42;
                    C978060bRx c978060bRxTa2;
                    InterfaceC980900bWX interfaceC980900bWXLJIJJLI2 = this.LIZ.LJIJJLI();
                    if (interfaceC980900bWXLJIJJLI2 != null && (interfaceC983250baKVi1 = interfaceC980900bWXLJIJJLI2.vi1(i)) != null && (interfaceC983730bb6O4 = interfaceC983250baKVi1.o4()) != null && (c978060bRxTa = interfaceC983730bb6O4.ta()) != null) {
                        boolean z = true;
                        if (c978060bRxTa.LIZLLL() >= 0) {
                            InterfaceC980900bWX interfaceC980900bWXLJIJJLI3 = this.LIZ.LJIJJLI();
                            if (interfaceC980900bWXLJIJJLI3 != null && (interfaceC983250baKVi12 = interfaceC980900bWXLJIJJLI3.vi1(i)) != null && (interfaceC983730bb6O42 = interfaceC983250baKVi12.o4()) != null && (c978060bRxTa2 = interfaceC983730bb6O42.ta()) != null) {
                                this.LIZ.l = c978060bRxTa2;
                                c978060bRxTa2.LJI = i;
                                CrashlyticsWrapper.log("try scroll top triggered by feed update");
                            }
                            NearbyC2PageControlComponent nearbyC2PageControlComponent = this.LIZ;
                            nearbyC2PageControlComponent.getClass();
                            NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModelLIZ = C981910bYA.LIZ(nearbyC2PageControlComponent.c, nearbyC2PageControlComponent.e);
                            if (nearbyC2HomepageRequestViewModelLIZ == null || (mutableLiveData6 = nearbyC2HomepageRequestViewModelLIZ.i) == null || (value = mutableLiveData6.getValue()) == null || (list = value.i) == null || ((list instanceof Collection) && list.isEmpty())) {
                                z = false;
                            } else {
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    if (NearbyExtensionUtils.LIZ.LIZIZ((NearbyC2CardData) it.next())) {
                                        break;
                                    }
                                }
                                z = false;
                            }
                            nearbyC2PageControlComponent.k = z;
                        }
                    }
                }
            });
        }
        InterfaceC980900bWX interfaceC980900bWXLJIJJLI2 = LJIJJLI();
        if (interfaceC980900bWXLJIJJLI2 != null) {
            interfaceC980900bWXLJIJJLI2.aO(new InterfaceC983770bbA() { // from class: X.0bSs
                @Override // X.InterfaceC983770bbA
                public final void LIZ(int i) {
                    final NearbyC2PageControlComponent nearbyC2PageControlComponent = this.LIZ;
                    nearbyC2PageControlComponent.getClass();
                    Runnable runnable = new Runnable() { // from class: X.0bSt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C979050bTY c979050bTYLIZ = C976360bPD.LIZ(nearbyC2PageControlComponent.c);
                            if (c979050bTYLIZ != null) {
                                c979050bTYLIZ.cl1(new InterfaceC978700bSz<C979280bTv>() { // from class: X.0bSw
                                    @Override // X.InterfaceC978700bSz
                                    public final TriggerType triggerType() {
                                        return TriggerType.onFinishLoad;
                                    }
                                }, null);
                            }
                        }
                    };
                    if (nearbyC2PageControlComponent.p) {
                        runnable.run();
                    } else {
                        nearbyC2PageControlComponent.p = true;
                        nearbyC2PageControlComponent.LJIL().postDelayed(runnable, 500L);
                    }
                    NearbyC2PageControlComponent nearbyC2PageControlComponent2 = this.LIZ;
                    C978060bRx c978060bRx = nearbyC2PageControlComponent2.l;
                    if (c978060bRx != null && c978060bRx.LJI == i) {
                        if (nearbyC2PageControlComponent2.LJIIZILJ()) {
                            if (nearbyC2PageControlComponent2.k && ((Boolean) NearbyAutoScrollExposeCardSetting.LIZ.getValue()).booleanValue()) {
                                nearbyC2PageControlComponent2.LJIL().postDelayed(new RunnableC977700bRN(nearbyC2PageControlComponent2, c978060bRx), 500L);
                            } else {
                                nearbyC2PageControlComponent2.LJIL().postDelayed(new RunnableC977700bRN(nearbyC2PageControlComponent2, c978060bRx), ((Number) NearbyAutoScrollDelaySetting.LIZ.getValue()).longValue());
                            }
                        }
                        nearbyC2PageControlComponent2.LJJ();
                    }
                }
            });
        }
        InterfaceC978810bTA interfaceC978810bTAUj2 = this.b.uj();
        if (interfaceC978810bTAUj2 != null && (nearbyC2DialogHelperLIZIZ = interfaceC978810bTAUj2.LIZIZ()) != null && (mutableLiveData3 = nearbyC2DialogHelperLIZIZ.LJI) != null) {
            mutableLiveData3.observe(this.c, new C507220Jo5(new ALambdaS907S0100000_23(this, 136)));
        }
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(this.c);
        if (c977960bRnLIZ != null && (mutableLiveData2 = c977960bRnLIZ.a) != null) {
            mutableLiveData2.observe(this.d, new C507220Jo5(new ALambdaS907S0100000_23(this, 137)));
        }
        C977960bRn c977960bRnLIZ2 = C976230bP0.LIZ(this.c);
        if (c977960bRnLIZ2 != null && (mutableLiveData = c977960bRnLIZ2.f2758m) != null) {
            mutableLiveData.observe(this.c, new C507220Jo5(new ALambdaS907S0100000_23(this, 138)));
        }
    }
}
