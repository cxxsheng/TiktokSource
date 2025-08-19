package com.ss.android.ugc.gamora.recorder.progress.root;

import X.C0R1F;
import X.C0R4O;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685010QnA;
import X.InterfaceC685820QoT;
import X.InterfaceC690670QwI;
import X.InterfaceC690730QwO;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordControlProgressRootComponent extends LogicComponent<InterfaceC690730QwO> implements InterfaceC690730QwO, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final MutableLiveData<Integer> g;
    public final RecordControlProgressRootComponent h;

    @Override // X.InterfaceC690730QwO
    public final MutableLiveData Ev0() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC690730QwO
    public final InterfaceC685010QnA Cl0() {
        return (InterfaceC685010QnA) this.c.getValue();
    }

    @Override // X.InterfaceC690730QwO
    public final InterfaceC685820QoT Hj1() {
        return (InterfaceC685820QoT) this.f.getValue();
    }

    @Override // X.InterfaceC690730QwO
    public final Integer LIZJ() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            return c0r1fS0.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC690730QwO
    public final void Lg() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Lg();
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Nc() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Nc();
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void T8() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.T8();
        }
    }

    @Override // X.InterfaceC690730QwO
    public final CameraShootSource Wb() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            return c0r1fS0.Wb();
        }
        return null;
    }

    @Override // X.InterfaceC690730QwO
    public final C0R4O Wt() {
        return (C0R4O) this.d.getValue();
    }

    @Override // X.InterfaceC690730QwO
    public final InterfaceC690670QwI dW() {
        return (InterfaceC690670QwI) this.e.getValue();
    }

    @Override // X.InterfaceC690730QwO
    public final void fb() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.fb();
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void jf() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.jf();
        }
    }

    public final C0R1F s0() {
        return (C0R1F) this.b.getValue(this, i[0]);
    }

    @Override // X.InterfaceC690730QwO
    public final void ti() {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.ti();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordControlProgressRootComponent.class, "controlProgressApiComponent", "getControlProgressApiComponent()Lcom/ss/android/ugc/gamora/recorder/progress/ControlProgressApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC690730QwO
    public final void Bh(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Bh(z);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Ic(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Ic(z);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void LLLZL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.LLLZL(tag);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void LLZLI(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.LLZLI(true);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Pi(int i2) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Pi(i2);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Qb(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Qb(z);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Tc(int i2) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Tc(i2);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Tv0(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Cw(z, StudioCreateCameraSpecificationsRecord.LIZ());
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Uf(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Uf(text);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void Ve(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.Ve(z);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void X7(int i2) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.X7(0);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void dd(RetakeVideoContext value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.dd(value);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void eD(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.wh0(z);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void fa(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.fa(scene);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void gk(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.sJ0(z, StudioCreateCameraSpecificationsRecord.LIZ());
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void h9(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.h9(z);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void j6(int i2) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.j6(i2);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void nh(int i2) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.nh(i2);
        }
    }

    @Override // X.InterfaceC690730QwO
    public final void s9(boolean z) {
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.s9(z);
        }
    }

    public RecordControlProgressRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0R1F.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1268));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1267));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1270));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1269));
        this.g = new MutableLiveData<>();
        this.h = this;
    }

    @Override // X.InterfaceC690730QwO
    public final void R7(int i2, boolean z) {
        this.g.postValue(Integer.valueOf(i2));
        C0R1F c0r1fS0 = s0();
        if (c0r1fS0 != null) {
            c0r1fS0.R7(i2, z);
        }
    }
}
