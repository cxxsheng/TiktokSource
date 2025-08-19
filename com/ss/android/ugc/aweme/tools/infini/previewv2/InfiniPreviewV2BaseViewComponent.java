package com.ss.android.ugc.aweme.tools.infini.previewv2;

import X.AbstractC2274651Dts;
import X.C0S08;
import X.C0S0D;
import X.C680150QfK;
import X.C680170QfM;
import X.C853520XTn;
import X.InterfaceC717860Rz3;
import android.view.View;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPreviewPageV2Scene;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPreviewV2BaseViewComponent extends UIGroupLogicComponent<InterfaceC717860Rz3> implements C0S0D {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final C680150QfK j;
    public final C680150QfK k;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d2e72;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPreviewV2BaseViewComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPreviewPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPreviewV2BaseViewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, new ALambdaS901S0100000_17(this, 636));
        UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(this, childComponentsContainer, 366));
        View view = childComponentsContainer.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        C853520XTn.LIZ(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPreviewV2BaseViewComponent(InfiniPreviewPageV2Scene parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = C680170QfM.LIZ(this.b, C0S08.class);
        this.k = C680170QfM.LIZ(this.b, CreationData.class);
    }
}
