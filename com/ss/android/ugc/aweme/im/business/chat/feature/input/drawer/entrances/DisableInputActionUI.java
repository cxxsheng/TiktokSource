package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.C0K0C;
import X.C970100bF7;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class DisableInputActionUI extends NestedRipsUI<DisableInputActionLogic, C970100bF7> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final boolean isSilent;
    public final ReadOnlyProperty panelApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ae9;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DisableInputActionUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void doCheck() {
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0C(new ALambdaS918S0100000_34(this, 285)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C970100bF7 initialState() {
        boolean zBooleanValue;
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return new C970100bF7(Boolean.valueOf(ImBanInfoManager.LIZIZ()), Boolean.valueOf(zBooleanValue), 4);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C970100bF7 provideInitialState() {
        boolean zBooleanValue;
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return new C970100bF7(Boolean.valueOf(ImBanInfoManager.LIZIZ()), Boolean.valueOf(zBooleanValue), 4);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        doCheck();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreatedOpt(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreatedOpt(myView);
        doCheck();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisableInputActionUI(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.panelApi$delegate = getInjectionAware().LJI(this, PanelApi.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "isSilent");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.isSilent = zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if ((this.isSilent || zBooleanValue) && viewOnCreateView != null) {
            viewOnCreateView.setVisibility(8);
        }
        return viewOnCreateView;
    }
}
