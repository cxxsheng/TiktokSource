package com.ss.android.ugc.gamora.recorder.inspire;

import X.AbstractC2274651Dts;
import X.C1265504qY;
import X.C1389400m9P;
import X.C1389420m9R;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC685780QoP;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InspireBottomAICreationEntranceComponent extends UIStateComponent<InterfaceC685780QoP, C1389420m9R, C1265504qY> implements InterfaceC680210QfQ, InterfaceC685780QoP {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C680150QfK d;
    public final Function0<C1389420m9R> e;
    public final Function0<C1265504qY> f;
    public final Lazy g;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1389420m9R> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1265504qY> getSceneActions() {
        return this.f;
    }

    public final C1389400m9P s0() {
        return (C1389400m9P) this.g.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InspireBottomAICreationEntranceComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public InspireBottomAICreationEntranceComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.vom;
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = new ALambdaS860S0100000_29(this, 1256);
        this.f = new ALambdaS860S0100000_29(this, 1258);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1257));
    }

    @Override // X.InterfaceC685780QoP
    public final void zq0(boolean z, Triple<Integer, Integer, Integer> triple) throws Resources.NotFoundException {
        if (z) {
            if (!this.b.isAdded(s0())) {
                attachStateAndAction(s0());
                this.b.add(this.c, s0(), "InspireBottomAICreationEntranceComponent");
            }
            this.b.show(s0());
        } else if (this.b.isAdded(s0())) {
            this.b.hide(s0());
        }
        setState(new ALambdaS98S0110000_29(z, (boolean) triple, (Triple<Integer, Integer, Integer>) 11));
    }
}
