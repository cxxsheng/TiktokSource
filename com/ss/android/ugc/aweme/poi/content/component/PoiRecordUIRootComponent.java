package com.ss.android.ugc.aweme.poi.content.component;

import X.AbstractActivityC706820RhF;
import X.InterfaceC383470Ety;
import X.InterfaceC680200QfP;
import X.InterfaceC682630QjK;
import X.InterfaceC684500QmL;
import android.app.Activity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PoiRecordUIRootComponent extends UIRootComponent<InterfaceC682630QjK> implements InterfaceC682630QjK {
    public ObjectContainer objectContainer;
    public final LiveData<Boolean> recordFirstFrameDone;

    @Override // com.bytedance.als.LogicComponent
    public InterfaceC682630QjK getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.UIRootComponent
    public int layoutId() {
        return R.layout.__res_0x7f0d2092;
    }

    @Override // com.bytedance.als.UIRootComponent
    public int viewId() {
        return R.id.vo4;
    }

    public LiveData<Boolean> getRecordFirstFrameDone() {
        return this.recordFirstFrameDone;
    }

    @Override // com.bytedance.als.LogicComponent
    public /* bridge */ /* synthetic */ InterfaceC383470Ety getApiComponent() {
        getApiComponent();
        return this;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        open();
    }

    private final InterfaceC684500QmL getPlanCUIApiComponent() {
        ObjectContainer objectContainer = getObjectContainer();
        if (objectContainer == null) {
            return null;
        }
        return (InterfaceC684500QmL) objectContainer.LJIILIIL(null, InterfaceC684500QmL.class);
    }

    public ObjectContainer getObjectContainer() {
        if (this.objectContainer == null && isUIRootContainerGroupSceneInitialized()) {
            this.objectContainer = AlsDSLKt.LIZLLL(getContainerGroupScene()).LJFF();
        }
        return this.objectContainer;
    }

    @Override // com.bytedance.als.UIRootComponent
    public void buildUIComponents() {
        Object service = ServiceManager.get().getService(InterfaceC680200QfP.class);
        Intrinsics.checkNotNull(service);
        ((InterfaceC680200QfP) service).LIZ(this);
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(getContainerGroupScene()).LJFF();
        Intrinsics.checkNotNull(objectContainerLJFF);
        this.objectContainer = objectContainerLJFF;
        Activity activityRequireActivity = getContainerGroupScene().requireActivity();
        if ((activityRequireActivity instanceof AbstractActivityC706820RhF) && activityRequireActivity != null) {
            ((AbstractActivityC706820RhF) activityRequireActivity).yc0();
        }
    }

    public void setTopMargin(boolean z) {
        InterfaceC684500QmL planCUIApiComponent = getPlanCUIApiComponent();
        if (planCUIApiComponent != null) {
            planCUIApiComponent.jw0(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRecordUIRootComponent(ObjectContainer diContainer) {
        super(diContainer, null);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.recordFirstFrameDone = new MutableLiveData();
    }

    public void relayoutBottomLayout(boolean z, boolean z2) {
        InterfaceC684500QmL planCUIApiComponent = getPlanCUIApiComponent();
        if (planCUIApiComponent != null) {
            planCUIApiComponent.sh1(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
        }
    }
}
