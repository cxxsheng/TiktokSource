package com.ss.android.ugc.aweme.tools.infini.cover;

import X.AbstractC2274651Dts;
import X.C0SKJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C736560So7;
import X.C738060SqX;
import X.InterfaceC1372670liQ;
import X.InterfaceC383470Ety;
import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CoverEditBusinessRootComponent extends UIGroupLogicComponent<InterfaceC1372670liQ> implements InterfaceC1372670liQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final int j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13239m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final Lazy q;
    public C736560So7 r;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.j;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.l.getValue(this, s[1]);
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        getCreationData().getEditorData().getTimeStamp().recordUICreateStart(System.currentTimeMillis());
        super.onCreate();
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C736560So7 c736560So7 = this.r;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZIZ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C736560So7 c736560So7 = this.r;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZJ();
        getCreationData().getEditorData().getTimeStamp().recordComponentCreateEnd();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C736560So7 c736560So7 = this.r;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZLLL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverEditBusinessRootComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverEditBusinessRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverEditBusinessRootComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CoverEditBusinessRootComponent.class, "textStickerKeva", "getTextStickerKeva()Lcom/ss/android/ugc/aweme/editSticker/TextStickerKeva;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CoverEditBusinessRootComponent.class, "groupScene", "getGroupScene()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverEditGroupScene;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CoverEditBusinessRootComponent.class, "coverEditData", "getCoverEditData()Lcom/ss/android/ugc/aweme/shortvideo/newcover/InfiniCoverEditData;", 0);
        Reflection.property1(propertyReference1Impl6);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC1372670liQ
    public final void Dc0(boolean z) {
        Scene scene = (Scene) this.o.getValue(this, s[4]);
        if (scene.getView().getTranslationY() != 0.0f) {
            scene.getView().setTranslationY(0.0f);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scene.getView(), R.id.anp);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scene.getView(), R.id.u_6_res_0x7f0a8bd1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scene.getView(), R.id.wtm);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            if (z) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC1372670liQ
    public final void se0(boolean z) {
        int height;
        Scene scene = (Scene) this.o.getValue(this, s[4]);
        if (scene.getView().getTranslationY() == 0.0f) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scene.getView(), R.id.anp);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scene.getView(), R.id.u_6_res_0x7f0a8bd1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(scene.getView(), R.id.wtm);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                View view = scene.getView();
                if (z) {
                    height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight();
                }
                view.setTranslationY(height * (-1.0f));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        Activity activity = childComponentsContainer.getActivity();
        Intrinsics.checkNotNull(activity);
        CreationData creationData = getCreationData();
        C680150QfK c680150QfK = this.f13239m;
        KProperty<?>[] kPropertyArr = s;
        this.r = new C736560So7(activity, creationData, (InfiniScenario) c680150QfK.getValue(this, kPropertyArr[2]), false, new ALambdaS901S0100000_17(childComponentsContainer, 433));
        UIGroupLogicComponent.x0(this, new ALambdaS490S0200000_17(this, new NewCoverMob((InfiniCoverEditData) this.p.getValue(this, kPropertyArr[5])), 277));
        AlsComponentBuilder alsComponentBuilderT0 = UIGroupLogicComponent.t0(this, new ALambdaS491S0200000_18(childComponentsContainer, this, 201));
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.k.getValue(this, kPropertyArr[0]);
        List<LogicComponent<?>> listLIZLLL = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (obj instanceof C0SKJ) {
                arrayList.add(obj);
            }
        }
        infiniWindowsPreviewApi.jr0(arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverEditBusinessRootComponent(CoverEditGroupScene parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = R.layout.__res_0x7f0d2d91;
        this.k = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.l = C680170QfM.LIZ(this.b, CreationData.class);
        this.f13239m = C680170QfM.LIZ(this.b, InfiniScenario.class);
        this.n = C680170QfM.LIZ(this.b, C738060SqX.class);
        this.o = C680170QfM.LIZ(this.b, CoverEditGroupScene.class);
        this.p = C680170QfM.LIZ(this.b, InfiniCoverEditData.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 526));
    }
}
