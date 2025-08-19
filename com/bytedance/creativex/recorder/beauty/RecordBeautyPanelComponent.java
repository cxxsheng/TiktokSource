package com.bytedance.creativex.recorder.beauty;

import X.AbstractC2274651Dts;
import X.C08I5;
import X.C0GY5;
import X.C0R03;
import X.C1389700m9t;
import X.C1392790mEs;
import X.C2268861DkX;
import X.C680160QfL;
import X.C680170QfM;
import X.C690770QwS;
import X.C690950Qwk;
import X.C703150RbK;
import X.InterfaceC1393240mFb;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC686490QpY;
import X.InterfaceC690940Qwj;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class RecordBeautyPanelComponent extends LogicComponent<InterfaceC686490QpY> implements InterfaceC686490QpY, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final RecordBeautyPanelComponent c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Lazy g;
    public final C690950Qwk h;
    public final MutableLiveData<Boolean> i;

    @Override // X.InterfaceC686490QpY
    public final MutableLiveData LLLIL() {
        return this.i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final InterfaceC690940Qwj t0() {
        return (InterfaceC690940Qwj) this.e.getValue(this, j[1]);
    }

    public final Context u0() {
        return (Context) this.f.getValue(this, j[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordBeautyPanelComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordBeautyPanelComponent.class, "beautyApiComponent", "getBeautyApiComponent()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordBeautyPanelComponent.class, "contextMayNull", "getContextMayNull()Landroid/content/Context;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC686490QpY
    public final boolean LJJII() {
        NavigationScene navigationSceneLIZ;
        if (Intrinsics.areEqual(this.i.getValue(), Boolean.TRUE) || ((navigationSceneLIZ = C0GY5.LIZ(this.a)) != null && C703150RbK.LIZ(navigationSceneLIZ, (Scene) this.g.getValue()))) {
            return true;
        }
        return false;
    }

    public C1392790mEs s0(ObjectContainer objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        return new C1392790mEs(this.h.LIZ, objectContainer);
    }

    @Override // X.InterfaceC686490QpY
    public final void b31(boolean z) {
        boolean z2;
        InterfaceC690940Qwj interfaceC690940QwjT0;
        boolean z3;
        InterfaceC1393240mFb interfaceC1393240mFbZ5;
        BeautyFilterConfig beautyFilterConfigLJJJJIZL;
        InterfaceC1393240mFb interfaceC1393240mFbZ52;
        BeautyFilterConfig beautyFilterConfigLJJJJIZL2;
        String string;
        InterfaceC1393240mFb interfaceC1393240mFbZ53;
        BeautyFilterConfig beautyFilterConfigLJJJJIZL3;
        InterfaceC690940Qwj interfaceC690940QwjT02;
        InterfaceC1393240mFb interfaceC1393240mFbZ54;
        BeautyFilterConfig beautyFilterConfigLJJJJIZL4;
        InterfaceC1393240mFb interfaceC1393240mFbZ55;
        BeautyFilterConfig beautyFilterConfigLJJJJIZL5;
        InterfaceC690940Qwj interfaceC690940QwjT03 = t0();
        if (interfaceC690940QwjT03 != null && (interfaceC1393240mFbZ55 = interfaceC690940QwjT03.z5()) != null && (beautyFilterConfigLJJJJIZL5 = interfaceC1393240mFbZ55.LJJJJIZL()) != null && beautyFilterConfigLJJJJIZL5.getBeautyOptimizeEffectChange() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z2 || ((interfaceC690940QwjT02 = t0()) != null && (interfaceC1393240mFbZ54 = interfaceC690940QwjT02.z5()) != null && (beautyFilterConfigLJJJJIZL4 = interfaceC1393240mFbZ54.LJJJJIZL()) != null && beautyFilterConfigLJJJJIZL4.getBeautyOptimizeEffectChange() == 2)) && u0() != null && (interfaceC690940QwjT0 = t0()) != null) {
            if (NetUtils.LIZJ(u0())) {
                if (!(!interfaceC690940QwjT0.z5().LJJIIZ().isEmpty())) {
                    InterfaceC690940Qwj interfaceC690940QwjT04 = t0();
                    if (interfaceC690940QwjT04 == null || (interfaceC1393240mFbZ53 = interfaceC690940QwjT04.z5()) == null || (beautyFilterConfigLJJJJIZL3 = interfaceC1393240mFbZ53.LJJJJIZL()) == null || (string = Integer.valueOf(beautyFilterConfigLJJJJIZL3.getBeautyOptimizeEffectChange()).toString()) == null) {
                        string = "0";
                    }
                    C1389700m9t.LIZ("0", string, "0");
                    Function2<Context, String, Unit> function2An = interfaceC690940QwjT0.an();
                    if (function2An != null) {
                        Context contextU0 = u0();
                        Intrinsics.checkNotNull(contextU0);
                        function2An.invoke(contextU0, "资源加载中");
                    }
                    if (!interfaceC690940QwjT0.xN0()) {
                        interfaceC690940QwjT0.C61();
                        return;
                    }
                    return;
                }
            } else {
                InterfaceC690940Qwj interfaceC690940QwjT05 = t0();
                if (interfaceC690940QwjT05 != null && (interfaceC1393240mFbZ52 = interfaceC690940QwjT05.z5()) != null && (beautyFilterConfigLJJJJIZL2 = interfaceC1393240mFbZ52.LJJJJIZL()) != null && beautyFilterConfigLJJJJIZL2.getBeautyOptimizeEffectChange() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    C1389700m9t.LIZ(ProfileManager.VERSION, ProfileManager.VERSION, ProfileManager.VERSION);
                    Function2<Context, String, Unit> function2An2 = interfaceC690940QwjT0.an();
                    if (function2An2 == null) {
                        return;
                    }
                    Context contextU02 = u0();
                    Intrinsics.checkNotNull(contextU02);
                    function2An2.invoke(contextU02, "网络错误，请检查后重试");
                    return;
                }
                InterfaceC690940Qwj interfaceC690940QwjT06 = t0();
                if (interfaceC690940QwjT06 != null && (interfaceC1393240mFbZ5 = interfaceC690940QwjT06.z5()) != null && (beautyFilterConfigLJJJJIZL = interfaceC1393240mFbZ5.LJJJJIZL()) != null && beautyFilterConfigLJJJJIZL.getBeautyOptimizeEffectChange() == 2 && !(!interfaceC690940QwjT0.z5().LJJIIZ().isEmpty())) {
                    C1389700m9t.LIZ(ProfileManager.VERSION, "2", ProfileManager.VERSION);
                    Function2<Context, String, Unit> function2An3 = interfaceC690940QwjT0.an();
                    if (function2An3 == null) {
                        return;
                    }
                    Context contextU03 = u0();
                    Intrinsics.checkNotNull(contextU03);
                    function2An3.invoke(contextU03, "网络错误，请检查后重试");
                    return;
                }
            }
        }
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        Intrinsics.checkNotNull(navigationSceneLIZ);
        if (z && !C703150RbK.LIZ(navigationSceneLIZ, (Scene) this.g.getValue())) {
            this.i.setValue(Boolean.TRUE);
            C0R03 c0r03 = (C0R03) this.d.getValue(this, j[0]);
            if (c0r03 != null) {
                C690770QwS.LIZ(c0r03, true);
            }
            ((C1392790mEs) this.g.getValue()).e = new RecordBeautyPanelComponent$beautyPanelShow$1(this);
            Scene scene = (Scene) this.g.getValue();
            C2268861DkX c2268861DkX = new C2268861DkX();
            c2268861DkX.LIZ = true;
            c2268861DkX.LIZJ = new C08I5() { // from class: X.0Qwl
            };
            navigationSceneLIZ.LLLILZLLLI(scene, c2268861DkX.LIZ());
            return;
        }
        if (!C703150RbK.LIZ(navigationSceneLIZ, (Scene) this.g.getValue())) {
            return;
        }
        navigationSceneLIZ.onBackPressed();
    }

    public RecordBeautyPanelComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZIZ(diContainer, C0R03.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC690940Qwj.class);
        this.f = C680170QfM.LIZIZ(diContainer, Context.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 43));
        this.h = new C690950Qwk(0);
        this.i = new MutableLiveData<>();
    }
}
