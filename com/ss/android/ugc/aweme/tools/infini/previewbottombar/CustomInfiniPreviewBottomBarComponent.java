package com.ss.android.ugc.aweme.tools.infini.previewbottombar;

import X.AbstractC2274651Dts;
import X.C0S08;
import X.C1239904mQ;
import X.C1283804tV;
import X.C680150QfK;
import X.C680170QfM;
import X.C745360T5n;
import X.C745370T5o;
import X.C748930TJg;
import X.InterfaceC680210QfQ;
import X.InterfaceC715750Rve;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CustomInfiniPreviewBottomBarComponent extends UISlotComponent<InterfaceC715750Rve, CustomInfiniPreviewBottomBarScene, C1283804tV, C1239904mQ> implements InterfaceC715750Rve, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final Lazy b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Function0<C1283804tV> e;
    public final Function0<C1239904mQ> f;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1283804tV> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1239904mQ> getSceneActions() {
        return this.f;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, g[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CustomInfiniPreviewBottomBarComponent.class, "params", "getParams()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPreviewPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CustomInfiniPreviewBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean s0() {
        CreationData creationData = getCreationData();
        QuickStoryModel quickStoryModel = creationData.getQuickStoryModel();
        C745370T5o consumerInfo = CreationReviewerExtKt.E0(creationData);
        Intrinsics.checkNotNullParameter(quickStoryModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        return !PrivacyPermissionService.LIZIZ.LJIIZILJ(C748930TJg.LJFF(new C745360T5n(AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, consumerInfo.LIZ), quickStoryModel));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomInfiniPreviewBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 671));
        this.c = C680170QfM.LIZ(diContainer, C0S08.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = new ALambdaS848S0100000_17(this, 669);
        this.f = new ALambdaS848S0100000_17(this, 670);
    }
}
