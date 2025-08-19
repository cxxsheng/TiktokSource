package com.bytedance.creationmodel.lite;

import X.C717750Rys;
import X.C764100TrR;
import X.C764110TrS;
import X.InterfaceC383470Ety;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationmodel.lite.b;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class DataComponent<T extends InterfaceC383470Ety, SUB_MODEL extends b> extends LogicComponent<T> {
    public final Class<SUB_MODEL> a;
    public final Lazy b;
    public final Lazy c;

    public abstract C717750Rys s0();

    public DataComponent(Class<SUB_MODEL> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        this.a = modelClass;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((DataComponent) this, 51));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((DataComponent) this, 52));
    }

    public final void t0(String packUUID, Function1<? super SUB_MODEL, ? extends SUB_MODEL> block) {
        C764100TrR c764100TrRBuild;
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
        Intrinsics.checkNotNullParameter(block, "block");
        if (packUUID.length() == 0) {
            c764100TrRBuild = s0().LIZ;
        } else {
            C717750Rys c717750RysS0 = s0();
            c717750RysS0.getClass();
            Reference reference = (Reference) ((HashMap) c717750RysS0.LIZJ).get(packUUID);
            if (reference == null || (c764100TrRBuild = (C764100TrR) reference.get()) == null) {
                c764100TrRBuild = c717750RysS0.LIZIZ.build(packUUID);
                ((HashMap) c717750RysS0.LIZJ).put(packUUID, new WeakReference(c764100TrRBuild));
            }
        }
        Class<SUB_MODEL> clazz = this.a;
        c764100TrRBuild.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((HashMap) c764100TrRBuild.LIZ).get(clazz);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.creationmodel.lite.ModelContainer<T of com.bytedance.creationmodel.lite.ModelContainerFlow.getModelContainer>");
        C764110TrS c764110TrS = (C764110TrS) obj;
        c764110TrS.LIZJ.invoke(block.invoke((Object) c764110TrS.LIZIZ.invoke()));
    }
}
