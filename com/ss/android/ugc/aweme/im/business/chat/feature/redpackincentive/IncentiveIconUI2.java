package com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive;

import X.C1721070umM;
import X.C1855070yGU;
import X.C1855680yHT;
import X.C1855720yHX;
import X.C1881420ywz;
import X.C908430Zde;
import X.InterfaceC1728110uxi;
import X.InterfaceC1854760yFz;
import X.InterfaceC1855730yHY;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveIconUI2 extends RipsUI<IncentiveIconLogical2, C1855720yHX> {
    public final C1721070umM actionParam;
    public InterfaceC1855730yHY hunterIndicatorContainer;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1d23;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1721070umM getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1855720yHX initialState() {
        return new C1855720yHX(null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        InterfaceC1855730yHY interfaceC1855730yHY = this.hunterIndicatorContainer;
        if (interfaceC1855730yHY != null) {
            interfaceC1855730yHY.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public IncentiveIconLogical2 provideLogic() {
        return new IncentiveIconLogical2(getInjectionAware(), getActionParam());
    }

    public final InterfaceC1855730yHY ensureDynamicIndicatorView(String str) {
        InterfaceC1855730yHY interfaceC1855730yHY = this.hunterIndicatorContainer;
        if (interfaceC1855730yHY == null) {
            InterfaceC1854760yFz interfaceC1854760yFzUi = C1855070yGU.LIZIZ.ui();
            View myView = getMyView();
            Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewStub");
            C1855680yHT c1855680yHTLJI = interfaceC1854760yFzUi.LJI((ViewStub) myView, this.sessionInfo);
            this.hunterIndicatorContainer = c1855680yHTLJI;
            return c1855680yHTLJI;
        }
        return interfaceC1855730yHY;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        LiveData<C1855720yHX> unSticky = getUiState();
        Intrinsics.checkNotNullParameter(unSticky, "$this$unSticky");
        new C908430Zde(unSticky).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881420ywz(new ALambdaS920S0100000_36(this, 129)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveIconUI2(InterfaceC1728110uxi ripsContext, C1721070umM actionParam) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(actionParam, "actionParam");
        this.actionParam = actionParam;
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
