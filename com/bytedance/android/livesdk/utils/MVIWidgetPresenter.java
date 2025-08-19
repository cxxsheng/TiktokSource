package com.bytedance.android.livesdk.utils;

import X.AbstractC1614720s0p;
import X.AbstractC1614940s1B;
import X.C1614870s14;
import X.C1614880s15;
import X.C1614930s1A;
import X.C1614950s1C;
import X.C1615010s1I;
import X.C1615020s1J;
import X.C1615030s1K;
import X.C1615040s1L;
import X.C1615060s1N;
import X.C1627510sLS;
import X.InterfaceC1615110s1S;
import X.InterfaceC1615120s1T;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class MVIWidgetPresenter<INTENT, STATE extends AbstractC1614720s0p> implements InterfaceC1615110s1S<INTENT, STATE> {
    public final String LIZ = "MVIWidget";
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public InterfaceC1615120s1T<? extends C1627510sLS> LIZJ;
    public DataCenter LIZLLL;

    public final void LIZIZ(C1615010s1I mviContext) {
        Intrinsics.checkNotNullParameter(mviContext, "mviContext");
        this.LIZJ = mviContext;
        this.LIZLLL = mviContext.LIZ.dataCenter;
    }

    @Override // X.InterfaceC1615110s1S
    public final void LIZ(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ((C1614930s1A) ((TopRightBannerPresenter) this).LJIIL.getValue()).postValue(state);
    }

    public final void LIZJ(ActivityTopBannerViewIntent intent) {
        AbstractC1614940s1B abstractC1614940s1B;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(intent, "intent");
        TopRightBannerPresenter topRightBannerPresenter = (TopRightBannerPresenter) this;
        if (intent instanceof C1615060s1N) {
            abstractC1614940s1B = (AbstractC1614940s1B) topRightBannerPresenter.LJIIIZ.getValue();
        } else if (intent instanceof C1614870s14) {
            abstractC1614940s1B = (AbstractC1614940s1B) topRightBannerPresenter.LJIIJ.getValue();
        } else {
            if (!(intent instanceof C1615030s1K) && !(intent instanceof C1614880s15) && !(intent instanceof C1614950s1C) && !(intent instanceof C1615020s1J) && !(intent instanceof C1615040s1L)) {
                throw new NoWhenBranchMatchedException();
            }
            abstractC1614940s1B = (AbstractC1614940s1B) topRightBannerPresenter.LJIIJJI.getValue();
        }
        if (abstractC1614940s1B != null) {
            Intrinsics.checkNotNullParameter(this, "model");
            if (abstractC1614940s1B.LIZJ == null) {
                abstractC1614940s1B.LIZJ = this;
            }
            InterfaceC1615120s1T<? extends C1627510sLS> interfaceC1615120s1T = this.LIZJ;
            if (abstractC1614940s1B.LIZ == null) {
                abstractC1614940s1B.LIZ = interfaceC1615120s1T;
                if (interfaceC1615120s1T != null) {
                    dataCenter = interfaceC1615120s1T.getDataCenter();
                } else {
                    dataCenter = null;
                }
                abstractC1614940s1B.LIZIZ = dataCenter;
            }
            abstractC1614940s1B.LIZ(intent);
        }
    }

    public final <T> void LIZLLL(Class<T> classT, Function1<? super T, Unit> consumer) {
        Intrinsics.checkNotNullParameter(classT, "classT");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZIZ.add(RxBus.LIZJ().LIZIZ(classT).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS893S0100000_9((Function1) consumer, 19), 427), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((MVIWidgetPresenter) this, 969), 427)));
    }
}
