package com.ss.android.ugc.aweme.closefriends.entrance;

import X.AbstractC2274651Dts;
import X.C0GY5;
import X.C0QR0;
import X.C2268861DkX;
import X.C2268891Dka;
import X.C703150RbK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CloseFriendsInviteLogicComponent extends LogicComponent<C0QR0> implements C0QR0, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final CloseFriendsInviteLogicComponent c;
    public final Lazy d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0QR0
    public final void show() {
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.b);
        if (navigationSceneLIZ != null && C703150RbK.LIZ(navigationSceneLIZ, (Scene) this.d.getValue())) {
            return;
        }
        C2268861DkX c2268861DkX = new C2268861DkX();
        c2268861DkX.LIZ = true;
        C2268891Dka c2268891DkaLIZ = c2268861DkX.LIZ();
        Intrinsics.checkNotNullExpressionValue(c2268891DkaLIZ, "build(...)");
        NavigationScene navigationSceneLIZ2 = C0GY5.LIZ(this.b);
        if (navigationSceneLIZ2 == null) {
            return;
        }
        navigationSceneLIZ2.LLLILZLLLI((Scene) this.d.getValue(), c2268891DkaLIZ);
    }

    public CloseFriendsInviteLogicComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = this;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 246));
    }
}
