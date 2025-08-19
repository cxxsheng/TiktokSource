package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.C0SPH;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.InterfaceC680210QfQ;
import X.InterfaceC738050SqW;
import X.InterfaceC738070SqY;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAdvanceEditorApiDelegate implements InterfaceC738070SqY, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC738070SqY
    public final BaseSticker F9() {
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            return c0sphLIZJ.F9();
        }
        return null;
    }

    @Override // X.InterfaceC738070SqY
    public final void Ji() {
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            c0sphLIZJ.Ji();
        }
    }

    @Override // X.InterfaceC738070SqY
    public final C689040Qtf<Boolean> LIZ() {
        return (C689040Qtf) this.c.getValue();
    }

    public final C0SPH LIZJ() {
        return (C0SPH) this.b.getValue(this, d[0]);
    }

    @Override // X.InterfaceC738070SqY
    public final int Oe() {
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            return c0sphLIZJ.Oe();
        }
        return 0;
    }

    @Override // X.InterfaceC738070SqY
    public final int dc() {
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            return c0sphLIZJ.dc();
        }
        return 0;
    }

    @Override // X.InterfaceC738070SqY
    public final void f0() {
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            c0sphLIZJ.f0();
        }
    }

    @Override // X.InterfaceC738070SqY
    public final void pause() {
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            c0sphLIZJ.pause();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAdvanceEditorApiDelegate.class, "advanceApi", "getAdvanceApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC738070SqY
    public final boolean LIZIZ() {
        C692300Qyv c692300QyvY6;
        Boolean bool;
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null && (c692300QyvY6 = c0sphLIZJ.Y6()) != null && (bool = (Boolean) c692300QyvY6.getValue()) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC738070SqY
    public final void Hc(String str) {
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            c0sphLIZJ.Hc(str);
        }
    }

    @Override // X.InterfaceC738070SqY
    public final void Sc(InterfaceC738050SqW sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            c0sphLIZJ.Sc(sticker);
        }
    }

    @Override // X.InterfaceC738070SqY
    public final void h2(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C0SPH c0sphLIZJ = LIZJ();
        if (c0sphLIZJ != null) {
            c0sphLIZJ.h2(sticker);
        }
    }

    public InfiniAdvanceEditorApiDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 694));
    }
}
