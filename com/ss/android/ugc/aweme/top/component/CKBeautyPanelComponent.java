package com.ss.android.ugc.aweme.top.component;

import X.AbstractC2274651Dts;
import X.C08I5;
import X.C0GY5;
import X.C0RFL;
import X.C0RFM;
import X.C0TM4;
import X.C1391680mD5;
import X.C1773190w8Q;
import X.C2268861DkX;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C703150RbK;
import X.InterfaceC680210QfQ;
import X.InterfaceC686530Qpc;
import X.InterfaceC690860Qwb;
import X.InterfaceC691050Qwu;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.api.FetchDataState;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public abstract class CKBeautyPanelComponent<API extends InterfaceC686530Qpc> extends LogicComponent<API> implements InterfaceC686530Qpc, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680160QfL c;
    public final MutableLiveData<Boolean> d;
    public final C680150QfK e;
    public final Lazy f;
    public String g;
    public final Lazy h;
    public final MutableLiveData i;

    public void A0() {
    }

    public void B0() {
    }

    @Override // X.InterfaceC686530Qpc
    public final MutableLiveData LLLIL() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    private final Context t0() {
        return (Context) this.c.getValue(this, j[0]);
    }

    @Override // X.InterfaceC686530Qpc
    public final boolean pg() {
        return Intrinsics.areEqual(this.d.getValue(), Boolean.TRUE);
    }

    public final InterfaceC690860Qwb s0() {
        return (InterfaceC690860Qwb) this.e.getValue(this, j[1]);
    }

    public final C1391680mD5 u0() {
        C0RFM c0rfm = z0().e;
        if (c0rfm != null) {
            return c0rfm.getCurrentTab();
        }
        return null;
    }

    public final InterfaceC691050Qwu x0() {
        return (InterfaceC691050Qwu) this.f.getValue();
    }

    public final C0RFL z0() {
        return (C0RFL) this.h.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CKBeautyPanelComponent.class, "contextMayNull", "getContextMayNull()Landroid/content/Context;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CKBeautyPanelComponent.class, "cKBeautyApiComponent", "getCKBeautyApiComponent()Lcom/ss/android/ugc/aweme/top/component/CKBeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public CKBeautyPanelComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = C680170QfM.LIZIZ(diContainer, Context.class);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC690860Qwb.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((CKBeautyPanelComponent) this, 1100));
        this.g = "";
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((CKBeautyPanelComponent) this, 1101));
        this.i = mutableLiveData;
    }

    @Override // X.InterfaceC686530Qpc
    public final void E3(boolean z, boolean z2) {
        List list;
        if (z) {
            if (z2 && ((s0().Fh().LJIIIZ == 1 || s0().Fh().LJIIIZ == 2) && t0() != null)) {
                InterfaceC690860Qwb interfaceC690860QwbS0 = s0();
                if (NetUtils.LIZJ(t0())) {
                    if (((List) interfaceC690860QwbS0.oW().LIZIZ().getValue()) == null || !(!r0.isEmpty())) {
                        interfaceC690860QwbS0.rZ0().LIZIZ.LJIIIZ("0", String.valueOf(s0().Fh().LJIIIZ), "0");
                        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                        Context contextT0 = t0();
                        Intrinsics.checkNotNull(contextT0);
                        C1773190w8Q.LIZJ(c1773190w8Q, contextT0, "资源加载中").LIZ();
                        if (interfaceC690860QwbS0.Yr0().Bg() != FetchDataState.NO_FETCH && interfaceC690860QwbS0.Yr0().Bg() != FetchDataState.FETCH_ERROR) {
                            return;
                        }
                        interfaceC690860QwbS0.Yr0().LJJIIJZLJL();
                        return;
                    }
                } else if (s0().Fh().LJIIIZ == 2 && ((list = (List) interfaceC690860QwbS0.oW().LIZIZ().getValue()) == null || !(!list.isEmpty()))) {
                    C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
                    Context contextT02 = t0();
                    Intrinsics.checkNotNull(contextT02);
                    C1773190w8Q.LIZJ(c1773190w8Q2, contextT02, "网络错误，请检查后重试").LIZ();
                    interfaceC690860QwbS0.rZ0().LIZIZ.LJIIIZ(ProfileManager.VERSION, "2", ProfileManager.VERSION);
                    return;
                }
            }
            NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
            Intrinsics.checkNotNull(navigationSceneLIZ);
            if (!C703150RbK.LIZ(navigationSceneLIZ, z0())) {
                NavigationScene navigationSceneLIZ2 = C0GY5.LIZ(this.a);
                Intrinsics.checkNotNull(navigationSceneLIZ2);
                C0RFL c0rflZ0 = z0();
                C2268861DkX c2268861DkX = new C2268861DkX();
                c2268861DkX.LIZ = true;
                c2268861DkX.LIZJ = new C08I5() { // from class: X.0Qwi
                };
                navigationSceneLIZ2.LLLILZLLLI(c0rflZ0, c2268861DkX.LIZ());
                this.d.setValue(Boolean.TRUE);
                x0().LIZ();
                this.g = s0().ri().toString();
                return;
            }
            return;
        }
        NavigationScene navigationSceneLIZ3 = C0GY5.LIZ(this.a);
        Intrinsics.checkNotNull(navigationSceneLIZ3);
        if (!C703150RbK.LIZ(navigationSceneLIZ3, z0())) {
            return;
        }
        NavigationScene navigationSceneLIZ4 = C0GY5.LIZ(this.a);
        Intrinsics.checkNotNull(navigationSceneLIZ4);
        navigationSceneLIZ4.onBackPressed();
        s0().J8(null);
        s0().r9();
        x0().LJIIL(!Intrinsics.areEqual(this.g, s0().ri().toString()), C0TM4.LIZ(s0().ri()));
        this.d.setValue(Boolean.FALSE);
    }
}
