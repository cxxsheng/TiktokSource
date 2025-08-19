package com.ss.android.ugc.aweme.im.rips.priority;

import X.C0K1Z;
import X.InterfaceC1713160uZb;
import X.InterfaceC1713170uZc;
import X.InterfaceC1728110uxi;
import X.InterfaceC2279671E4s;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public abstract class PriorityOptionalUI<Logic extends PriorityOptionalLogic<State>, State extends InterfaceC1713170uZc> extends RipsUI<Logic, State> implements InterfaceC2279671E4s {
    public InterfaceC1713160uZb optionalAnim;

    public abstract void initView();

    public abstract InterfaceC1713160uZb onCreateAnim();

    public void onHide() {
    }

    public abstract void onShow();

    @Override // X.InterfaceC2279671E4s
    public void onShowAnimUpdate() {
    }

    public void onShowDone() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final InterfaceC1713160uZb ensureOptionalAnim() {
        InterfaceC1713160uZb interfaceC1713160uZb = this.optionalAnim;
        if (interfaceC1713160uZb == null) {
            InterfaceC1713160uZb interfaceC1713160uZbOnCreateAnim = onCreateAnim();
            interfaceC1713160uZbOnCreateAnim.LIZIZ(this);
            this.optionalAnim = interfaceC1713160uZbOnCreateAnim;
            return interfaceC1713160uZbOnCreateAnim;
        }
        return interfaceC1713160uZb;
    }

    private final LiveData<InterfaceC1713170uZc> getRefinedUiState() {
        LiveData<State> uiState = getUiState();
        Intrinsics.checkNotNull(uiState, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalState>");
        return uiState;
    }

    @Override // X.InterfaceC2279671E4s
    public void onHideDone() {
        getLogic().onHideDone();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        InterfaceC1713160uZb interfaceC1713160uZb = this.optionalAnim;
        if (interfaceC1713160uZb != null) {
            interfaceC1713160uZb.LJLJJI();
        }
    }

    public final State getRequireState() {
        State value = getUiState().getValue();
        if (value != null) {
            return value;
        }
        throw new RuntimeException("state is required");
    }

    public void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getRefinedUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC1713170uZc) obj).LIZJ();
            }
        }).observe(getLifecycleOwner(), new C0K1Z(new ALambdaS918S0100000_34(this, 767)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        if (getDisplayTiming() == DisplayTiming.Lazy) {
            RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getRefinedUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI.onAttach.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((InterfaceC1713170uZc) obj).LIZJ();
                }
            }), AFLambdaS392S0000000_34.get$arr$(235)).observe(getLifecycleOwner(), new C0K1Z(new ALambdaS918S0100000_34(this, CameraPositionConfigMaxFrameSize.DEFAULT)));
        }
    }

    public final <T extends View> T findViewById(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final void hide(boolean z) {
        onHide();
        InterfaceC1713160uZb interfaceC1713160uZb = this.optionalAnim;
        if (interfaceC1713160uZb != null) {
            interfaceC1713160uZb.hide(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        viewOnCreateView.setVisibility(8);
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        observeUIState();
    }

    public final void show(boolean z) {
        onShow();
        ensureOptionalAnim().LIZ(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriorityOptionalUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
    }
}
